/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.vdtt_dd;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class Reader {
    public DataInputStream dis = null;

    public Reader(DataInputStream var1) {
        this.dis = var1;
    }

    public Reader(InputStream var1) {
        this.dis = new DataInputStream(var1);
    }

    public Reader(byte[] var1) {
        this.dis = new DataInputStream(new ByteArrayInputStream(var1));
    }

    public final short readUnsignedByte() throws IOException {
        return (short)this.dis.readUnsignedByte();
    }

    public final byte[] read(byte[] var1, int var2, int var3) throws IOException {
        this.readLoop(var1, var2, var3);
        return var1;
    }

    public final byte[] read() throws IOException {
        byte[] var1 = new byte[this.dis.readInt()];
        this.readLoop(var1, 0, var1.length);
        return var1;
    }

    public final byte[] readFully() throws IOException {
        int var4;
        int var1 = this.dis.available();
        ByteArrayOutputStream var2 = new ByteArrayOutputStream(var1 > 0 ? var1 : 8192);
        byte[] var3 = new byte[8192];
        while ((var4 = this.dis.read(var3, 0, var3.length)) != -1) {
            var2.write(var3, 0, var4);
        }
        return var2.toByteArray();
    }

    private void readLoop(byte[] var1, int var2, int var3) throws IOException {
        int var5;
        for (int var4 = 0; var4 < var3 && (var5 = this.dis.read(var1, var2 + var4, var3 - var4)) >= 0; var4 += var5) {
        }
    }

    public final String readUTF() throws IOException {
        int var1 = this.dis.readUnsignedByte();
        if (var1 == 0) {
            return this.dis.readUTF();
        }
        String var2 = "";
        for (int var3 = 0; var3 < var1; ++var3) {
            var2 = var2 + vdtt_dd.m.charAt(this.dis.readUnsignedByte());
        }
        return var2;
    }

    public final void close() {
        try {
            if (this.dis != null) {
                this.dis.close();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

