/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Utlis;
import gro.vdtt_ca;
import gro.vdtt_hp;

final class vdtt_cb
implements Runnable {
    final String a;
    final vdtt_ca b;

    vdtt_cb(vdtt_ca var1, String var2) {
        this.b = var1;
        this.a = var2;
    }

    @Override
    public final void run() {
        try {
            String[] var1 = this.a.split("\r\n");
            vdtt_ca.a(this.b).clear();
            for (int var2 = 0; var2 < var1.length; ++var2) {
                vdtt_ca.a(this.b).addElement(var1[var2]);
            }
            vdtt_ca.a(this.b, new vdtt_hp(1, 5, 30, this.b.width - 10, 120, 12, vdtt_ca.a(this.b).size()));
            vdtt_ca.b(this.b, new vdtt_hp(1, vdtt_ca.b((vdtt_ca)this.b).cx, vdtt_ca.b((vdtt_ca)this.b).cy, vdtt_ca.b((vdtt_ca)this.b).width, vdtt_ca.b((vdtt_ca)this.b).height, vdtt_ca.b((vdtt_ca)this.b).height, 1));
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }
}

