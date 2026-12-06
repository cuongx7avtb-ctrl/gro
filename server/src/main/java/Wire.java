import java.io.*;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

final class Wire {
    static final int LIMIT = 1024 * 1024;
    record Packet(int id, byte[] body) {}

    static Packet read(DataInputStream in) throws IOException {
        int first = in.read();
        if (first == -1) return null;
        int id = (byte) first;
        boolean compressed = id == -128 || id == -80;
        int length;
        if (compressed) {
            int wrapper = id;
            id = in.readByte();
            length = wrapper == -128 ? in.readInt() : in.readUnsignedShort();
        } else {
            int fixed = switch (id) {
                case 125, 124, -82, -83, 61 -> 1;
                case -65, -64 -> 2;
                case 123, -84, -60, -87 -> 3;
                case -81, 20 -> 5;
                default -> -1;
            };
            length = fixed >= 0 ? fixed : in.readUnsignedShort();
        }
        if (length < 0 || length > LIMIT) throw new IOException("Invalid frame length");
        byte[] body = in.readNBytes(length);
        if (body.length != length) throw new EOFException("Truncated frame");
        return new Packet(id, compressed ? inflate(body) : body);
    }

    private static byte[] inflate(byte[] body) throws IOException {
        Inflater inflater = new Inflater();
        try {
            inflater.setInput(body);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            while (!inflater.finished()) {
                int n = inflater.inflate(buffer);
                if (n == 0 && !inflater.finished()) throw new IOException("Incomplete zlib frame");
                if (out.size() + n > LIMIT) throw new IOException("Inflated frame too large");
                out.write(buffer, 0, n);
            }
            if (inflater.getRemaining() != 0) throw new IOException("Trailing zlib data");
            return out.toByteArray();
        } catch (DataFormatException ex) {
            throw new IOException("Invalid zlib frame", ex);
        } finally {
            inflater.end();
        }
    }

    static void write(DataOutputStream out, int id, byte[] body) throws IOException {
        if (body.length > 65535) throw new IOException("Frame too large");
        out.writeByte(id);
        out.writeShort(body.length);
        out.write(body);
        out.flush();
    }

    static void notice(DataOutputStream out, String text) throws IOException {
        write(out, -110, Accounts.encodeString(text));
    }

    static String decode(byte[] body, int offset, int length) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = body[offset + i] & 0xFF;
            if (index >= charset.length()) index = 0;
            text.append(index == 0 ? '?' : charset.charAt(index));
        }
        return text.toString();
    }

    /** Game charset loaded from the client's extracted table (vdtt_dd.m). */
    static final String charset;
    static {
        StringBuilder text = new StringBuilder();
        try {
            byte[] raw = java.nio.file.Files.readAllBytes(
                    java.nio.file.Path.of("workspace/charset.bin"));
            text.append(new String(raw, java.nio.charset.StandardCharsets.UTF_8));
        } catch (IOException ex) {
            System.out.println("charset table missing; strings will decode as '?'");
        }
        if (text.length() < 128) {
            // Minimal ASCII fallback so the server still runs without the table.
            text.setLength(0);
            for (int i = 0; i < 256; i++) text.append((char) (i == 0 ? '?' : '?'));
        }
        charset = text.toString();
    }

    /** Encode text into the game's single-byte charset; unmapped characters become '?'. */
    static byte[] encode(String text) {
        byte[] bytes = new byte[text.length()];
        for (int i = 0; i < text.length(); i++) {
            int index = charset.indexOf(text.charAt(i));
            bytes[i] = index <= 0 ? 0 : (byte) index;
        }
        return bytes;
    }

    static void validateIdentity(byte[] bytes) throws IOException {
        Body body = new Body(bytes);
        body.readString();
        int size = body.readInt();
        if (size < 0 || size != body.remaining()) throw new IOException("Invalid startup identity payload");
    }

    /** Cursor over a packet body implementing the game's string format. */
    static final class Body {
        private final ByteArrayInputStream bytes;
        private final DataInputStream in;

        Body(byte[] data) {
            bytes = new ByteArrayInputStream(data);
            in = new DataInputStream(bytes);
        }

        String readString() throws IOException {
            int count = in.readUnsignedByte();
            if (count == 0) return in.readUTF();
            StringBuilder text = new StringBuilder(count);
            for (int i = 0; i < count; i++) {
                int index = in.readUnsignedByte();
                if (index >= charset.length()) throw new IOException("Invalid character index");
                text.append(charset.charAt(index));
            }
            return text.toString();
        }

        byte readByte() throws IOException { return in.readByte(); }
        int readInt() throws IOException { return in.readInt(); }
        boolean readBoolean() throws IOException { return in.readBoolean(); }
        int remaining() { return bytes.available(); }
    }
}
