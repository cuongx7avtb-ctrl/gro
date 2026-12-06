/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.vdtt_as;
import gro.vdtt_at;

final class vdtt_au {
    final vdtt_at a;

    vdtt_au(vdtt_at var1) {
        this.a = var1;
    }

    public final void didFinishRecording(short[] var1, boolean var2) {
        vdtt_as.a(this.a.a, var1, var2);
    }
}

