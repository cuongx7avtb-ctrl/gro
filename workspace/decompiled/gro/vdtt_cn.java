/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.CheckVersionScreen;

final class vdtt_cn
implements Runnable {
    final CheckVersionScreen a;

    vdtt_cn(CheckVersionScreen var1) {
        this.a = var1;
    }

    @Override
    public final void run() {
        CheckVersionScreen.c(this.a);
    }
}

