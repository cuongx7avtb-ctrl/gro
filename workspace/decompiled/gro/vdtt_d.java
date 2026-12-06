/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.AppListener;
import gro.Utlis;
import gro.mImage;
import gro.vdtt_y;

final class vdtt_d
implements Runnable {
    vdtt_d() {
    }

    @Override
    public final void run() {
        for (int var1 = 100; var1 < 125; ++var1) {
            try {
                mImage var2 = vdtt_y.f(String.valueOf(var1));
                if (var2 == null) continue;
                AppListener.e.put(var1 - 100, var2);
                continue;
            }
            catch (Exception var3) {
                Utlis.a(var3);
            }
        }
    }
}

