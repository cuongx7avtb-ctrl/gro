import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.Properties;
import java.util.concurrent.*;

public final class Main {
    private static final InetAddress LOOPBACK;
    static {
        try { LOOPBACK = InetAddress.getByAddress(new byte[]{127, 0, 0, 1}); }
        catch (UnknownHostException ex) { throw new AssertionError(ex); }
    }

    public static void main(String[] args) throws IOException {
        Properties config = new Properties();
        Path file = Path.of(args.length == 0 ? "server/server.properties" : args[0]);
        try (InputStream in = Files.newInputStream(file)) { config.load(in); }
        accounts = new Accounts(Path.of(config.getProperty("accounts", Accounts.DEFAULT_FILE)));
        try (ServerSocket listener = listen(Integer.parseInt(config.getProperty("port", "2907")))) {
            serve(listener);
        }
    }

    static ServerSocket listen(int port) throws IOException {
        if (accounts == null) {
            accounts = new Accounts(Path.of(Accounts.DEFAULT_FILE));
        }
        return new ServerSocket(port, 16, LOOPBACK);
    }

    static void serve(ServerSocket listener) throws IOException {
        System.out.println("Listening on " + listener.getLocalSocketAddress());
        try (ExecutorService workers = new ThreadPoolExecutor(0, 8, 30, TimeUnit.SECONDS,
                new SynchronousQueue<>())) {
            while (!listener.isClosed()) {
                Socket peer;
                try { peer = listener.accept(); }
                catch (SocketException ex) { if (listener.isClosed()) break; throw ex; }
                try { workers.execute(() -> handle(peer)); }
                catch (RejectedExecutionException ex) { peer.close(); }
            }
        }
    }

    private static Accounts accounts;
    private static final boolean ALLOW_REGISTRATION = false; // set true to auto-create accounts

    private static void handle(Socket peer) {
        try (peer) {
            peer.setSoTimeout(30_000);  // Tăng từ 10s lên 30s
            DataInputStream in = new DataInputStream(new BufferedInputStream(peer.getInputStream()));
            DataOutputStream out = new DataOutputStream(new BufferedOutputStream(peer.getOutputStream()));
            Wire.Packet startup = Wire.read(in);
            if (startup == null) return;
            if (startup.id() != -127) throw new IOException("Expected startup identity");
            Wire.validateIdentity(startup.body());
            Wire.Packet info = Wire.read(in);
            if (info == null) return;
            if (info.id() != -113 || info.body().length != 9) throw new IOException("Expected client type");
            System.out.println("Accepted startup (-127, -113)");
            // Bỏ notice: Wire.notice(out, "May chu test noi bo. Server chua ho tro vao the gioi.");

            Wire.Packet packet;
            while ((packet = Wire.read(in)) != null) {
                if (packet.id() != -123) {
                    System.out.println("Ignoring unsupported packet id " + packet.id());
                    continue;
                }
                Wire.Body body = new Wire.Body(packet.body());
                byte sub = body.readByte();
                if (sub == -127) {
                    login(body, out);
                } else {
                    System.out.println("Ignoring login-family sub id " + sub);
                }
            }
        } catch (IOException ex) {
            System.out.println("Session ended: " + ex.getMessage());
        }
    }

    private static void login(Wire.Body body, DataOutputStream out) throws IOException {
        String user = body.readString();
        String password = body.readString();
        body.readInt(); // ver1
        body.readString(); // client token
        body.readBoolean(); // remember flag
        System.out.println("Login attempt for user '" + user + "'");
        boolean ok = accounts.verify(user, password);
        if (!ok && ALLOW_REGISTRATION && user.matches("[A-Za-z0-9_]{3,20}")) {
            accounts.create(user, password);
            ok = true;
            System.out.println("Auto-registered new account '" + user + "'");
        }
        if (ok) {
            sendProfile(out, user);
        } else {
            sendDialog(out, "Sai tai khoan hoac mat khau.");
        }
    }

    private static void sendProfile(DataOutputStream out, String username) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        DataOutputStream body = new DataOutputStream(buffer);
        body.writeByte(-127);                              // sub-ID for full profile
        
        // Game string username (modified UTF: 0 marker + Java modified UTF)
        byte[] userBytes = Accounts.encodeString(username);
        body.write(userBytes);
        
        // i32 entity ID (use username hash for consistency)
        body.writeInt(username.hashCode() & 0x7FFFFFFF);
        
        // Game string name (character name)
        byte[] nameBytes = Accounts.encodeString(username);
        body.write(nameBytes);
        
        // Six i8: gioiTinh, idCharSys, he, sys, m, l
        body.writeByte(0);  // gioiTinh (gender 0=male)
        body.writeByte(1);  // idCharSys (class 1)
        body.writeByte(0);  // he (element)
        body.writeByte(0);  // sys
        body.writeByte(0);  // m
        body.writeByte(0);  // l
        
        // i32 an
        body.writeInt(0);
        
        // i16 typePk (multiply by 100 for protocol)
        body.writeShort(0);
        
        // Four i32: hp, hpFull, mp, mpFull
        body.writeInt(100);  // hp
        body.writeInt(100);  // hpFull
        body.writeInt(50);   // mp
        body.writeInt(50);   // mpFull
        
        // i64 exp
        body.writeLong(0);
        
        // Four i32: bac, bacKhoa, vang, vangKhoa (currencies)
        body.writeInt(100000); // bac (gold)
        body.writeInt(0);      // bacKhoa (locked)
        body.writeInt(1000);   // vang (secondary currency)
        body.writeInt(0);      // vangKhoa (locked)
        
        // Task info: i16 idTask, i8 idStep, u16 numStepDone, i32 mocNap, i32 timeChatColor
        body.writeShort(0);    // idTask
        body.writeByte(0);     // idStep
        body.writeShort(0);    // numStepDone
        body.writeInt(0);      // mocNap
        body.writeInt(0);      // timeChatColor
        
        // arrItemExtra (10 items) - i8 count
        body.writeByte(0);     // 0 items in extra
        
        // arrItemBody (16 slots) - i8 count
        body.writeByte(0);     // 0 equipped items
        
        // arrItemBody2 (16 slots) - i8 count
        body.writeByte(0);     // 0 items
        
        // arrItemBag (inventory) - i16 count
        body.writeShort(0);    // 0 items in bag
        
        // Effects - i8 count
        body.writeByte(0);     // 0 effects
        
        // Thu list - i16 count
        body.writeShort(0);    // 0 thu
        
        // Friend list - i16 count
        body.writeShort(0);    // 0 friends
        
        // Enemy list - i16 count
        body.writeShort(0);    // 0 enemies
        
        // d(Message) - Skill data (cf, bG, current skill ID, skill count, [skills])
        body.writeLong(0);     // cf (skill cooldown)
        body.writeShort(0);    // bG (last used skill?)
        body.writeShort(0);    // current skill ID
        body.writeShort(0);    // number of skills
        
        // e(Message) - speedup info
        body.writeUTF("");     // empty speedup name = no speedup
        
        // f(Message) - titles/ranks (i8 count)
        body.writeByte(0);     // 0 titles
        
        // selectDanhHieu (byte +1 on client)
        body.writeByte(0);     // -> becomes 1 on client
        
        // Additional fields
        body.writeInt(0);      // di
        body.writeByte(0);     // rank
        body.writeByte(0);     // bp
        body.writeByte(0);     // capCayTao
        body.writeInt(0);      // timeCayTao
        body.writeInt(0);      // cW
        body.writeInt(0);      // cX
        body.writeLong(0);     // dk
        body.writeByte(0);     // cY
        body.writeInt(0);      // ar
        body.writeInt(0);      // ap
        body.writeInt(0);      // as
        body.writeInt(0);      // aq
        body.writeByte(0);     // ao
        body.writeByte(0);     // az
        body.writeByte(0);     // aA
        
        Wire.write(out, -122, buffer.toByteArray());
        System.out.println("Sent profile for user '" + username + "' (" + buffer.size() + " bytes)");
    }

    private static void sendDialog(DataOutputStream out, String message) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        DataOutputStream body = new DataOutputStream(buffer);
        body.writeByte(-123);                       // Controller.d case -123 shows a dialog
        byte[] text = Accounts.encodeString(message);
        body.write(text);
        Wire.write(out, -123, buffer.toByteArray());
    }
}
