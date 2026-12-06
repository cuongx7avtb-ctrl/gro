/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Caption;
import gro.Graphics;
import gro.MainScreen;
import gro.Message;
import gro.Utlis;
import gro.vdtt_ap;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_hp;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_mo
extends vdtt_ap {
    public int a = 0;
    public String[] b;
    private vdtt_hp c;

    public vdtt_mo(MainScreen var1, Message var2) {
        try {
            this.e = (byte)2;
            this.H = var1;
            this.a(280, 160);
            this.a(Caption.eB, 1000);
            this.a = var2.readInt();
            this.b = vdtt_dd.c(vdtt_dd.d, Caption.ly, this.width - 35);
            this.c = new vdtt_hp(1, 15, 14, this.width - 35, 112, 14, this.b.length);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
    }

    @Override
    public final void b(int var1, Object var2) {
    }

    @Override
    public final void b(Graphics var1) {
        this.e(var1);
        this.a(var1, this.c);
        for (int var2 = 0; var2 < this.b.length; ++var2) {
            if (!this.c.b(var2)) continue;
            if (var2 == 0) {
                vdtt_dd.a(vdtt_dd.d, var1, Utlis.b(this.b[var2], Utlis.c(this.a)), 0, 5 + var2 * 14, 0, -1);
                continue;
            }
            vdtt_dd.a(vdtt_dd.d, var1, this.b[var2], 0, 5 + var2 * 14, 0, -1);
        }
        this.a(var1);
    }

    @Override
    public final void a_() {
        this.c.a();
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        switch (var1.b) {
            case 1000: {
                try {
                    Message.c((byte)-83).send();
                    return;
                }
                catch (Exception var5) {
                    Utlis.a(var5);
                }
            }
        }
    }

    @Override
    public final Vector g() {
        Vector<vdtt_hi> var1 = new Vector<vdtt_hi>();
        var1.addElement(this.c.a(1010, (vdtt_x)this));
        return var1;
    }
}

