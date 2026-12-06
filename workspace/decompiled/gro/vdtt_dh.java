/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.vdtt_dd;

final class vdtt_dh
implements Runnable {
    final boolean a;
    final DataCenter b;

    vdtt_dh(DataCenter var1, boolean var2) {
        this.b = var1;
        this.a = var2;
    }

    @Override
    public final void run() {
        vdtt_dd.a();
        this.b.b(this.a);
    }
}

