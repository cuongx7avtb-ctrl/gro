/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Canvas;
import gro.Utlis;

final class vdtt_q
implements Runnable {
    final Canvas a;

    vdtt_q(Canvas var1) {
        this.a = var1;
    }

    @Override
    public final void run() {
        try {
            while (Canvas.a(this.a)) {
                Canvas.a(this.a, false);
            }
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
    }
}

