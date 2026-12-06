/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.vdtt_aq;

public final class vdtt_ar
implements Runnable {
    final vdtt_aq a;

    public vdtt_ar(vdtt_aq var1) {
        this.a = var1;
    }

    @Override
    public final void run() {
        if (vdtt_aq.a(this.a) != null) {
            try {
                vdtt_aq.b(this.a).setVolume(1.0f);
                vdtt_aq.a(true);
                vdtt_aq.b(this.a).writeSamples(vdtt_aq.a(this.a), 0, vdtt_aq.a(this.a).length);
                this.a.dispose();
                return;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }
}

