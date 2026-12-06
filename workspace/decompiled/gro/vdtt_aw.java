/*
 * Decompiled with CFR 0.152.
 */
package gro;

import core.listener.VoiceRecordCallback;
import gro.vdtt_av;
import gro.vdtt_ax;

final class vdtt_aw
implements VoiceRecordCallback {
    final vdtt_av a;

    vdtt_aw(vdtt_av var1) {
        this.a = var1;
    }

    @Override
    public final void a(short[] var1) {
        if (var1 != null) {
            new Thread(new vdtt_ax(this, var1)).start();
        }
    }
}

