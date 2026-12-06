/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Caption;
import gro.Graphics;
import gro.MainScreen;
import gro.Message;
import gro.vdtt_ap;
import gro.vdtt_bd;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_hm;
import gro.vdtt_kf;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_mq
extends vdtt_ap {
    private vdtt_bd a;
    private vdtt_bd b;
    private vdtt_kf c;

    public vdtt_mq(MainScreen var1) {
        int var4;
        this.c = (vdtt_kf)var1.c;
        this.e = (byte)2;
        this.H = var1;
        this.J = false;
        this.a(220, 110);
        this.a(Caption.bi, 100);
        short[] var2 = new short[24];
        String[] var3 = new String[24];
        for (var4 = 0; var4 < 24; var4 = (int)((short)(var4 + 1))) {
            var3[var4] = "" + var4;
            int n = var4;
            int n2 = var4;
            var2[n] = n2;
        }
        this.a = this.a(24, 40, 50, 5, new vdtt_hm(100, var2, var3), this, 0);
        if (this.c.ah >= 0) {
            this.a.a(this.c.ah);
        }
        var2 = new short[12];
        var3 = new String[12];
        for (var4 = 0; var4 < 12; var4 = (int)((short)(var4 + 1))) {
            var2[var4] = (short)(var4 * 5);
            var3[var4] = "" + var2[var4];
        }
        this.b = this.a(114, 40, 50, 5, new vdtt_hm(101, var2, var3), this, 0);
        if (this.c.ai >= 0) {
            this.b.a(this.c.ai / 5);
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
        vdtt_dd.b(vdtt_dd.d, var1, Caption.va, 10, 20, 0, -1, -16777216);
        vdtt_dd.b(vdtt_dd.d, var1, Caption.vb, this.a.cx + this.a.width + 5, this.b.cy + 8, 0, -1, -16777216);
        vdtt_dd.b(vdtt_dd.d, var1, Caption.vc, this.b.cx + this.b.width + 5, this.b.cy + 8, 0, -1, -16777216);
    }

    @Override
    public final void a_() {
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        var1.addElement(new vdtt_hi(0, 0, 0, this.width, this.height, this.I, this));
        return var1;
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        try {
            switch (var1.b) {
                case 100: {
                    vdtt_mq var4 = this;
                    try {
                        Message var5 = Message.c((byte)-9);
                        var5.writeByte(var4.a.n.b);
                        var5.writeByte(var4.b.n.b);
                        var5.send();
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    this.k();
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

