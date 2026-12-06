/*
 * Decompiled with CFR 0.152.
 */
package javazoom.jl.decoder;

public class OutputBuffer {
    public static final int BUFFERSIZE = 2304;
    private static final int MAXCHANNELS = 2;
    private Float replayGainScale;
    private int channels;
    private byte[] buffer;
    private int[] channelPointer;
    private boolean isBigEndian;

    public OutputBuffer(int var1, boolean var2) {
        this.channels = var1;
        this.isBigEndian = var2;
        this.buffer = new byte[2304 * var1];
        this.channelPointer = new int[var1];
        this.reset();
    }

    private void append(int var1, short var2) {
        byte var4;
        byte var3;
        if (this.isBigEndian) {
            var3 = (byte)(var2 >>> 8 & 0xFF);
            var4 = (byte)(var2 & 0xFF);
        } else {
            var3 = (byte)(var2 & 0xFF);
            var4 = (byte)(var2 >>> 8 & 0xFF);
        }
        this.buffer[this.channelPointer[var1]] = var3;
        this.buffer[this.channelPointer[var1] + 1] = var4;
        int[] var10000 = this.channelPointer;
        int n = var1;
        var10000[n] = var10000[n] + this.channels * 2;
    }

    public void appendSamples(int var1, float[] var2) {
        if (this.replayGainScale != null) {
            int var4 = 0;
            while (var4 < 32) {
                short var3 = this.clip(var2[var4++] * this.replayGainScale.floatValue());
                this.append(var1, var3);
            }
        } else {
            int var4 = 0;
            while (var4 < 32) {
                short var3 = this.clip(var2[var4++]);
                this.append(var1, var3);
            }
        }
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int reset() {
        int var2;
        block7: {
            boolean var7 = false;
            try {
                var7 = true;
                int var1 = this.channels - 1;
                var2 = this.channelPointer[var1] - var1 * 2;
                var7 = false;
                if (!var7) break block7;
            }
            catch (Throwable throwable) {
                if (var7) {
                    for (int var5 = 0; var5 < this.channels; ++var5) {
                        this.channelPointer[var5] = var5 * 2;
                    }
                }
                throw throwable;
            }
            for (int var5 = 0; var5 < this.channels; ++var5) {
                this.channelPointer[var5] = var5 * 2;
            }
        }
        int var3 = 0;
        while (var3 < this.channels) {
            this.channelPointer[var3] = var3 * 2;
            ++var3;
        }
        return var2;
    }

    public void setReplayGainScale(Float var1) {
        this.replayGainScale = var1;
    }

    public boolean isStereo() {
        return this.channelPointer[1] == 2;
    }

    private final short clip(float var1) {
        return (short)(var1 > 32767.0f ? Short.MAX_VALUE : (short)(var1 < -32768.0f ? Short.MIN_VALUE : (short)var1));
    }
}

