package gro;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

/**
 * Local-redirect shim placed ahead of the original core JAR on the classpath.
 * It keeps the original behavior but rewrites every game connection to the
 * loopback test server. Nothing else in the client is modified.
 */
public class mSocket {
    public static final String REDIRECT_HOST = "127.0.0.1";
    public static final int REDIRECT_PORT = 2907;

    public Socket socket = new Socket();
    public InputStream is;

    public mSocket(String host, int port) throws IOException {
        System.out.println("[local-redirect] " + host + ":" + port + " -> " + REDIRECT_HOST + ":" + REDIRECT_PORT);
        this.socket.connect(new InetSocketAddress(REDIRECT_HOST, REDIRECT_PORT), 30000);
        this.socket.setKeepAlive(true);
        this.socket.setTcpNoDelay(true);
        this.socket.setSoTimeout(90000);
    }

    public DataOutputStream getWriter() throws IOException {
        return new DataOutputStream(this.socket.getOutputStream());
    }

    public DataInputStream getReader() throws IOException {
        this.is = this.socket.getInputStream();
        return new DataInputStream(this.is);
    }

    public void c() {
        try {
            if (this.socket != null) this.socket.close();
            if (this.is != null) this.is.close();
        } catch (Exception ignored) { }
    }

    public void a() {
        c();
    }
}
