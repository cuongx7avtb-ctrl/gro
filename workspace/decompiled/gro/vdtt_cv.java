/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.GameSrc;
import gro.vdtt_y;

final class vdtt_cv
implements Runnable {
    final GameSrc a;

    vdtt_cv(GameSrc var1) {
        this.a = var1;
    }

    @Override
    public final void run() {
        GameSrc.M = vdtt_y.e(String.valueOf(DataCenter.k() ? 101 : 100));
    }
}

