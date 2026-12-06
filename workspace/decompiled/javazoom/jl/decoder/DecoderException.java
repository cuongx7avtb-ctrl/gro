/*
 * Decompiled with CFR 0.152.
 */
package javazoom.jl.decoder;

import javazoom.jl.decoder.JavaLayerException;

public class DecoderException
extends JavaLayerException {
    private int errorcode = 512;

    public DecoderException(String var1, Throwable var2) {
        super(var1, var2);
    }

    public DecoderException(int var1, Throwable var2) {
        this(DecoderException.getErrorString(var1), var2);
        this.errorcode = var1;
    }

    public int getErrorCode() {
        return this.errorcode;
    }

    public static String getErrorString(int var0) {
        return "Decoder errorcode " + Integer.toHexString(var0);
    }
}

