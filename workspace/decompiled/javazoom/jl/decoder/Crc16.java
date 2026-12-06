/*
 * Decompiled with CFR 0.152.
 */
package javazoom.jl.decoder;

public final class Crc16 {
    private static short polynomial = (short)-32763;
    private short crc = (short)-1;

    public void add_bits(int var1, int var2) {
        int var3 = 1 << var2 - 1;
        do {
            if ((this.crc & 0x8000) == 0 ^ (var1 & var3) == 0) {
                this.crc = (short)(this.crc << 1);
                this.crc = (short)(this.crc ^ polynomial);
                continue;
            }
            this.crc = (short)(this.crc << 1);
        } while ((var3 >>>= 1) != 0);
    }

    public short checksum() {
        short var1 = this.crc;
        this.crc = (short)-1;
        return var1;
    }
}

