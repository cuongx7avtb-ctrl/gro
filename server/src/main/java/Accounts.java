import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.security.spec.KeySpec;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** File-backed account store; passwords are stored as salted PBKDF2 hashes. */
final class Accounts {
    static final String DEFAULT_FILE = "server/accounts.properties";
    private final Path file;
    private final Map<String, String[]> users = new HashMap<>(); // user -> {saltHex, hashHex}

    Accounts(Path file) throws IOException {
        this.file = file;
        if (Files.exists(file)) {
            Properties props = new Properties();
            try (InputStream in = Files.newInputStream(file)) { props.load(in); }
            for (String name : props.stringPropertyNames()) {
                String[] parts = props.getProperty(name).split(":");
                if (parts.length == 2) users.put(name.toLowerCase(), parts);
            }
        }
        if (users.isEmpty()) {
            create("admin", "admin123");
            System.out.println("Created default account 'admin' with password 'admin123'");
        }
    }

    synchronized void create(String name, String password) throws IOException {
        if (!name.matches("[A-Za-z0-9_]{3,20}")) throw new IOException("Invalid username");
        if (users.containsKey(name.toLowerCase())) throw new IOException("Account exists");
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        users.put(name.toLowerCase(), new String[]{hex(salt), hex(hash(password, salt))});
        save();
    }

    synchronized boolean verify(String name, String password) {
        String[] entry = users.get(name.toLowerCase());
        if (entry == null) return false;
        byte[] salt = unhex(entry[0]);
        return MessageDigest.isEqual(hash(password, salt), unhex(entry[1]));
    }

    synchronized Set<String> names() { return users.keySet(); }

    private void save() throws IOException {
        Properties props = new Properties();
        users.forEach((name, parts) -> props.setProperty(name, parts[0] + ":" + parts[1]));
        Files.createDirectories(file.getParent());
        try (OutputStream out = Files.newOutputStream(file)) { props.store(out, "account hashes"); }
    }

    private static byte[] hash(String password, byte[] salt) {
        try {
            KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 256);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return factory.generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException(ex);
        }
    }

    private static String hex(byte[] bytes) {
        StringBuilder text = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) text.append(String.format("%02x", b));
        return text.toString();
    }

    private static byte[] unhex(String text) {
        byte[] bytes = new byte[text.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) Integer.parseInt(text.substring(i * 2, i * 2 + 2), 16);
        }
        return bytes;
    }

    /**
     * Encode text in the game string format the client's Reader.readUTF accepts:
     * a 0 marker byte followed by Java modified UTF (2-byte length + modified UTF bytes),
     * exactly what DataInputStream.readUTF on the client parses.
     */
    static byte[] encodeString(String text) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        DataOutputStream data = new DataOutputStream(out);
        try {
            data.writeByte(0);    // Reader.readUTF: 0 marker selects the modified-UTF fallback
            data.writeUTF(text);  // 2-byte length + modified UTF
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
        return out.toByteArray();
    }
}
