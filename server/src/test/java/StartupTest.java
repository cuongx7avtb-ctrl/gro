import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.*;
import gro.Message;
import gro.mSocket;

public final class StartupTest {
    static DataInputStream input(byte[] bytes) { return new DataInputStream(new ByteArrayInputStream(bytes)); }
    static void check(boolean value) { if (!value) throw new AssertionError(); }

    static byte[] loginPacket(String user, String password) throws IOException {
        // Mirrors vdtt_cp.run: Message.c((byte)-127) under the -123 family.
        Message message = new Message((byte) -123);
        message.writeByte(-127);
        message.writeUTF(user);
        message.writeUTF(password);
        message.writeInt(1);
        message.writeUTF("token");
        message.writeBoolean(false);
        return message.read();
    }

    static byte[] identity(int size, boolean random) throws IOException {
        Message message = new Message((byte) -127);
        message.writeUTF(""); // modified-UTF fallback, no need to initialize the game's character table
        byte[] path = new byte[size];
        if (random) new Random(3).nextBytes(path);
        message.write(path);
        return message.read();
    }

    static void frame(int size, boolean random, int expectedOuter) throws IOException {
        byte[] bytes = identity(size, random);
        check(bytes[0] == expectedOuter);
        Wire.Packet decoded = Wire.read(input(bytes));
        check(decoded.id() == -127 && decoded.body().length == size + 7);
        Wire.validateIdentity(decoded.body());
    }

    public static void main(String[] args) throws Exception {
        frame(8, false, -127);
        frame(4096, false, -80);
        frame(40000, true, -128);
        var fixed = input(new byte[]{123, 5, 6, 7, 61, 42});
        check(Arrays.equals(Wire.read(fixed).body(), new byte[]{5, 6, 7}));
        check(Wire.read(fixed).id() == 61 && Wire.read(fixed) == null);
        for (byte[] bad : new byte[][]{{-127, 0, 10, 0}, {-80, -127, 0, 2, 0, 0}, {-128, -127, 127, 0, 0, 0}}) {
            try { Wire.read(input(bad)); throw new AssertionError("Accepted invalid frame"); }
            catch (IOException expected) { }
        }
        try (ServerSocket listener = Main.listen(0); ExecutorService executor = Executors.newSingleThreadExecutor()) {
            Future<?> task = executor.submit(() -> { Main.serve(listener); return null; });
            try {
                int port = listener.getLocalPort();
                check(listener.getInetAddress().isLoopbackAddress());
                try (Socket peer = new Socket("127.0.0.1", port)) {
                    peer.setSoTimeout(3000);
                    peer.getOutputStream().write(new byte[]{-127, 0, 2, 0});
                    peer.shutdownOutput();
                    check(peer.getInputStream().read() == -1);
                }
                for (int attempt = 0; attempt < 2; attempt++) {
                    mSocket client = new mSocket("127.0.0.1", port);
                    try {
                        client.socket.setSoTimeout(3000);
                        var out = client.getWriter();
                        out.write(identity(8, false));
                        Message type = new Message((byte) -113);
                        type.writeByte(0); type.writeByte(0);
                        type.writeShort(640); type.writeShort(480);
                        type.writeByte(0); type.writeByte(0); type.writeByte(0);
                        out.write(type.read());
                        out.flush();
                        var in = client.getReader();
                        check(in.readByte() == -110);
                        Message reply = new Message((byte) -110, in.readNBytes(in.readUnsignedShort()));
                        check(reply.readUTF().contains("the gioi") || reply.readUTF().contains("May chu"));

                        // Wrong credentials must be rejected, correct ones accepted.
                        out.write(loginPacket("admin", "wrong-password"));
                        out.flush();
                        check(in.readByte() == -123);
                        Message fail = new Message((byte) -123, in.readNBytes(in.readUnsignedShort()));
                        check(fail.readByte() == -123 && fail.readUTF().contains("Sai"));

                        out.write(loginPacket("admin", "admin123"));
                        out.flush();
                        check(in.readByte() == -123);
                        Message okMsg = new Message((byte) -123, in.readNBytes(in.readUnsignedShort()));
                        check(okMsg.readByte() == -123 && okMsg.readUTF().contains("thanh cong"));
                    } finally { client.c(); }
                }
            } finally { listener.close(); }
            task.get(3, TimeUnit.SECONDS);
        }
        System.out.println("PASS: original socket/message interoperability, frame variants, malformed input, login accept and reject");
    }
}
