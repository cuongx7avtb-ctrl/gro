/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.ArrayServer;
import gro.Caption;
import gro.Server;
import gro.Utlis;
import gro.vdtt_mc;

final class vdtt_md
implements Runnable {
    final vdtt_mc a;

    vdtt_md(vdtt_mc var1) {
        this.a = var1;
    }

    @Override
    public final void run() {
        ArrayServer var1 = vdtt_mc.a(this.a)[vdtt_mc.b((vdtt_mc)this.a).b.b];
        for (int var2 = 0; var2 < var1.server.length; ++var2) {
            Server var3 = var1.server[var2];
            var3.strSttaus = Utlis.b(var3.ipServer, (int)var3.portServer) ? Caption.nJ : Caption.nI;
        }
    }
}

