/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Graphics;
import gro.Utlis;
import gro.vdtt_al;
import gro.vdtt_cz;
import gro.vdtt_hi;
import gro.vdtt_hq;
import gro.vdtt_ik;
import gro.vdtt_w;
import java.util.Vector;

public final class vdtt_bj
extends vdtt_al {
    private int l;
    private int m = 20;
    private vdtt_hq n;
    private int H;
    private int I = 35;

    public vdtt_bj(int var1, int var2, int var3, vdtt_w var4) {
        this.l = var3;
        this.a = var4;
        this.setXY(var1, var2);
        this.setSize(100, 80);
        this.n = new vdtt_hq(1, 0, 0, (int)this.width, (int)this.height, this.m, Utlis.c(this.I, 5), 5);
    }

    @Override
    public final void b(Graphics var1) {
        this.a(var1, -6, -6, this.width + 12, this.height + 12, 61, 22, 23, 1, 1);
        this.a(var1, this.n);
        int var2 = 0;
        int var3 = 0;
        for (int var4 = 0; var4 < this.I; ++var4) {
            if (this.n.c(var3)) {
                if (var4 == this.n.M) {
                    vdtt_cz.a(var1, vdtt_ik.g[var4].c, 0, var2 + 2 + 1, var3 + 16 + 1, 36);
                } else {
                    vdtt_cz.a(var1, vdtt_ik.g[var4].c, 0, var2 + 2, var3 + 16, 36);
                }
            }
            if ((var2 += 20) <= this.width - 20) continue;
            var2 = 0;
            var3 += 20;
        }
        this.a(var1);
    }

    @Override
    public final void a_() {
        this.n.a();
        if (this.H > 0) {
            --this.H;
            if (this.H == 0) {
                this.a.a(this.l, vdtt_ik.g[this.n.k].d, this);
                this.a.b(this);
            }
        }
    }

    @Override
    public final Vector g() {
        Vector<vdtt_hi> var1 = new Vector<vdtt_hi>();
        var1.addElement(new vdtt_hi(-1002, this.n.cx, this.n.cy, this.n.cx + this.n.width, this.n.cy + this.n.height, this.n, this));
        return var1;
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        if (this.H <= 0 && this.n.k >= 0 && this.n.k < this.I) {
            this.H = 4;
        }
    }
}

