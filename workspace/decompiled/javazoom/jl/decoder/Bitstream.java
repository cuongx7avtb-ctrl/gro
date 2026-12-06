/*
 * Decompiled with CFR 0.152.
 */
package javazoom.jl.decoder;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.io.UnsupportedEncodingException;
import javazoom.jl.decoder.BitstreamException;
import javazoom.jl.decoder.Crc16;
import javazoom.jl.decoder.Header;

public final class Bitstream {
    static byte INITIAL_SYNC = 0;
    static byte STRICT_SYNC = 1;
    private static final int BUFFER_INT_SIZE = 433;
    private final int[] framebuffer = new int[433];
    private int framesize;
    private byte[] frame_bytes = new byte[1732];
    private int wordpointer;
    private int bitindex;
    private int syncword;
    private int header_pos = 0;
    private Float replayGainScale;
    private boolean single_ch_mode;
    private final int[] bitmask = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, Short.MAX_VALUE, 65535, 131071};
    private final PushbackInputStream source;
    private final Header header = new Header();
    private final byte[] syncbuf = new byte[4];
    private Crc16[] crc = new Crc16[1];
    private byte[] rawid3v2 = null;
    private boolean firstframe = true;
    public static final int BITSTREAM_ERROR = 256;
    public static final int UNKNOWN_ERROR = 256;
    public static final int UNKNOWN_SAMPLE_RATE = 257;
    public static final int STREAM_ERROR = 258;
    public static final int UNEXPECTED_EOF = 259;
    public static final int STREAM_EOF = 260;
    public static final int INVALIDFRAME = 261;
    public static final int BITSTREAM_LAST = 511;

    public Bitstream(InputStream var1) {
        if (var1 == null) {
            throw new NullPointerException("in");
        }
        BufferedInputStream var2 = new BufferedInputStream(var1);
        this.loadID3v2(var2);
        this.firstframe = true;
        this.source = new PushbackInputStream(var2, 1732);
        this.closeFrame();
    }

    public int header_pos() {
        return this.header_pos;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void loadID3v2(InputStream var1) {
        int var2 = -1;
        try {
            var1.mark(10);
            this.header_pos = var2 = this.readID3v2Header(var1);
        }
        catch (Exception exception) {
        }
        finally {
            try {
                var1.reset();
            }
            catch (IOException iOException) {}
        }
        try {
            if (var2 > 0) {
                this.rawid3v2 = new byte[var2];
                var1.read(this.rawid3v2, 0, this.rawid3v2.length);
                this.parseID3v2Frames(this.rawid3v2);
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private int readID3v2Header(InputStream var1) throws IOException {
        byte[] var2 = new byte[4];
        int var3 = -10;
        var1.read(var2, 0, 3);
        if (var2[0] == 73 && var2[1] == 68 && var2[2] == 51) {
            var1.read(var2, 0, 3);
            var1.read(var2, 0, 4);
            var3 = (var2[0] << 21) + (var2[1] << 14) + (var2[2] << 7) + var2[3];
        }
        return var3 + 10;
    }

    public InputStream getRawID3v2() {
        if (this.rawid3v2 == null) {
            return null;
        }
        ByteArrayInputStream var1 = new ByteArrayInputStream(this.rawid3v2);
        return var1;
    }

    private void parseID3v2Frames(byte[] var1) {
        int var2;
        if (var1 != null && "ID3".equals(new String(var1, 0, 3)) && (var2 = var1[3] & 0xFF) >= 2 && var2 <= 4) {
            try {
                int var5;
                Float var3 = null;
                Float var4 = null;
                String var6 = null;
                for (int var7 = 10; var7 < var1.length && var1[var7] > 0; var7 += var5) {
                    String var10;
                    String[] var9;
                    String var8;
                    if (var2 != 3 && var2 != 4) {
                        var8 = new String(var1, var7, 3);
                        var5 = 0 + (var1[var7 + 3] << 16) + (var1[var7 + 4] << 8) + var1[var7 + 5];
                        if (!var8.equals("TXXX") || (var9 = (var6 = this.parseText(var1, var7 += 6, var5, 1)).split("\u0000")).length != 2) continue;
                        var10 = var9[0];
                        var6 = var9[1];
                        if (var10.equals("replaygain_track_peak")) {
                            var4 = Float.valueOf(Float.parseFloat(var6));
                            if (var3 == null) continue;
                            break;
                        }
                        if (!var10.equals("replaygain_track_gain")) continue;
                        var3 = Float.valueOf(Float.parseFloat(var6.replace(" dB", "")) + 3.0f);
                        if (var4 == null) continue;
                        break;
                    }
                    var8 = new String(var1, var7, 4);
                    var5 = var1[var7 + 4] << 24 & 0xFF000000 | var1[var7 + 5] << 16 & 0xFF0000 | var1[var7 + 6] << 8 & 0xFF00 | var1[var7 + 7] & 0xFF;
                    if (!var8.equals("TXXX") || (var9 = (var6 = this.parseText(var1, var7 += 10, var5, 1)).split("\u0000")).length != 2) continue;
                    var10 = var9[0];
                    var6 = var9[1];
                    if (var10.equals("replaygain_track_peak")) {
                        var4 = Float.valueOf(Float.parseFloat(var6));
                        if (var3 == null) continue;
                        break;
                    }
                    if (!var10.equals("replaygain_track_gain")) continue;
                    var3 = Float.valueOf(Float.parseFloat(var6.replace(" dB", "")) + 3.0f);
                    if (var4 != null) break;
                }
                if (var3 != null && var4 != null) {
                    this.replayGainScale = Float.valueOf((float)Math.pow(10.0, var3.floatValue() / 20.0f));
                    this.replayGainScale = Float.valueOf(Math.min(1.0f / var4.floatValue(), this.replayGainScale.floatValue()));
                }
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
        }
    }

    private String parseText(byte[] var1, int var2, int var3, int var4) {
        String var5 = null;
        try {
            String[] var6 = new String[]{"ISO-8859-1", "UTF16", "UTF-16BE", "UTF-8"};
            var5 = new String(var1, var2 + var4, var3 - var4, var6[var1[var2]]);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            // empty catch block
        }
        return var5;
    }

    public Float getReplayGainScale() {
        return this.replayGainScale;
    }

    public void close() throws BitstreamException {
        try {
            this.source.close();
        }
        catch (IOException var2) {
            throw this.newBitstreamException(258, var2);
        }
    }

    public Header readFrame() throws BitstreamException {
        Header var1 = null;
        var1 = this.readNextFrame();
        if (this.firstframe) {
            var1.parseVBR(this.frame_bytes);
            this.firstframe = false;
        }
        return var1;
    }

    private Header readNextFrame() throws BitstreamException {
        if (this.framesize == -1) {
            this.nextFrame();
        }
        return this.header;
    }

    private void nextFrame() throws BitstreamException {
        this.header.read_header(this, this.crc);
    }

    public void unreadFrame() throws BitstreamException {
        if (this.wordpointer == -1 && this.bitindex == -1 && this.framesize > 0) {
            try {
                this.source.unread(this.frame_bytes, 0, this.framesize);
            }
            catch (IOException var2) {
                throw this.newBitstreamException(258);
            }
        }
    }

    public void closeFrame() {
        this.framesize = -1;
        this.wordpointer = -1;
        this.bitindex = -1;
    }

    public boolean isSyncCurrentPosition(int var1) throws BitstreamException {
        int var2 = this.readBytes(this.syncbuf, 0, 4);
        int var3 = this.syncbuf[0] << 24 & 0xFF000000 | this.syncbuf[1] << 16 & 0xFF0000 | this.syncbuf[2] << 8 & 0xFF00 | this.syncbuf[3] << 0 & 0xFF;
        try {
            this.source.unread(this.syncbuf, 0, var2);
        }
        catch (IOException iOException) {
            // empty catch block
        }
        boolean var4 = false;
        switch (var2) {
            case 0: {
                var4 = true;
                break;
            }
            case 4: {
                var4 = this.isSyncMark(var3, var1, this.syncword);
            }
        }
        return var4;
    }

    public int readBits(int var1) {
        return this.get_bits(var1);
    }

    public int readCheckedBits(int var1) {
        return this.get_bits(var1);
    }

    protected BitstreamException newBitstreamException(int var1) {
        return new BitstreamException(var1, (Throwable)null);
    }

    protected BitstreamException newBitstreamException(int var1, Throwable var2) {
        return new BitstreamException(var1, var2);
    }

    int syncHeader(byte var1) throws BitstreamException {
        boolean var2;
        int var4 = this.readBytes(this.syncbuf, 0, 3);
        if (var4 != 3) {
            throw this.newBitstreamException(260, null);
        }
        int var3 = this.syncbuf[0] << 16 & 0xFF0000 | this.syncbuf[1] << 8 & 0xFF00 | this.syncbuf[2] << 0 & 0xFF;
        do {
            var3 <<= 8;
            if (this.readBytes(this.syncbuf, 3, 1) == 1) continue;
            throw this.newBitstreamException(260, null);
        } while (!(var2 = this.isSyncMark(var3 |= this.syncbuf[3] & 0xFF, var1, this.syncword)));
        return var3;
    }

    public boolean isSyncMark(int var1, int var2, int var3) {
        boolean var4 = false;
        if (var2 == INITIAL_SYNC) {
            var4 = (var1 & 0xFFE00000) == -2097152;
        } else {
            boolean bl = (var1 & 0xFFF80C00) == var3 && (var1 & 0xC0) == 192 == this.single_ch_mode ? true : (var4 = false);
        }
        if (var4) {
            boolean bl = var4 = (var1 >>> 10 & 3) != 3;
        }
        if (var4) {
            boolean bl = var4 = (var1 >>> 17 & 3) != 0;
        }
        if (var4) {
            var4 = (var1 >>> 19 & 3) != 1;
        }
        return var4;
    }

    int read_frame_data(int var1) throws BitstreamException {
        boolean var2 = false;
        int var3 = this.readFully(this.frame_bytes, 0, var1);
        this.framesize = var1;
        this.wordpointer = -1;
        this.bitindex = -1;
        return var3;
    }

    void parse_frame() {
        int var1 = 0;
        byte[] var2 = this.frame_bytes;
        int var3 = this.framesize;
        for (int var4 = 0; var4 < var3; var4 += 4) {
            boolean var5 = false;
            byte var6 = 0;
            byte var7 = 0;
            byte var8 = 0;
            byte var9 = var2[var4];
            if (var4 + 1 < var3) {
                var6 = var2[var4 + 1];
            }
            if (var4 + 2 < var3) {
                var7 = var2[var4 + 2];
            }
            if (var4 + 3 < var3) {
                var8 = var2[var4 + 3];
            }
            this.framebuffer[var1++] = var9 << 24 & 0xFF000000 | var6 << 16 & 0xFF0000 | var7 << 8 & 0xFF00 | var8 & 0xFF;
        }
        this.wordpointer = 0;
        this.bitindex = 0;
    }

    public int get_bits(int var1) {
        boolean var2 = false;
        int var3 = this.bitindex + var1;
        if (this.wordpointer < 0) {
            this.wordpointer = 0;
        }
        if (var3 <= 32) {
            int var6 = this.framebuffer[this.wordpointer] >>> 32 - var3 & this.bitmask[var1];
            if ((this.bitindex += var1) == 32) {
                this.bitindex = 0;
                ++this.wordpointer;
            }
            return var6;
        }
        int var4 = this.framebuffer[this.wordpointer] & 0xFFFF;
        ++this.wordpointer;
        int var5 = this.framebuffer[this.wordpointer] & 0xFFFF0000;
        int var6 = var4 << 16 & 0xFFFF0000 | var5 >>> 16 & 0xFFFF;
        var6 >>>= 48 - var3;
        this.bitindex = var3 - 32;
        return var6 &= this.bitmask[var1];
    }

    void set_syncword(int var1) throws BitstreamException {
        this.syncword = var1 & 0xFFFFFF3F;
        this.single_ch_mode = (var1 & 0xC0) == 192;
    }

    private int readFully(byte[] var1, int var2, int var3) throws BitstreamException {
        int var4 = 0;
        try {
            while (var3 > 0) {
                int var5 = this.source.read(var1, var2, var3);
                if (var5 == -1) {
                    while (var3-- > 0) {
                        var1[var2++] = 0;
                    }
                    return var4;
                }
                var4 += var5;
                var2 += var5;
                var3 -= var5;
            }
            return var4;
        }
        catch (IOException var6) {
            throw this.newBitstreamException(258, var6);
        }
    }

    private int readBytes(byte[] var1, int var2, int var3) throws BitstreamException {
        int var4 = 0;
        try {
            int var5;
            while (var3 > 0 && (var5 = this.source.read(var1, var2, var3)) != -1) {
                var4 += var5;
                var2 += var5;
                var3 -= var5;
            }
            return var4;
        }
        catch (IOException var6) {
            throw this.newBitstreamException(258, var6);
        }
    }
}

