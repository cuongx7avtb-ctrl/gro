/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.GameSrc;
import gro.Utlis;
import gro.vdtt_aq;
import gro.vdtt_ar;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

final class vdtt_cx
implements Runnable {
    final String a;
    final GameSrc b;

    vdtt_cx(GameSrc var1, String var2) {
        this.b = var1;
        this.a = var2;
    }

    @Override
    public final void run() {
        try {
            byte[] var1 = Utlis.k(this.a);
            if (var1 != null) {
                short[] var2 = new short[var1.length / 2];
                ByteBuffer.wrap(var1).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(var2);
                vdtt_aq var3 = new vdtt_aq(var2);
                new Thread(new vdtt_ar(var3)).start();
            }
        }
        catch (Exception var4) {
            Utlis.a(var4);
        }
    }
}

