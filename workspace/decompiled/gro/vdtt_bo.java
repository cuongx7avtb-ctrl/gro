/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Caption;
import gro.Graphics;
import gro.MainScreen;
import gro.vdtt_ak;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_hm;
import gro.vdtt_hp;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_bo
extends vdtt_ak {
    private vdtt_hp a;
    private byte b;
    private vdtt_hm c;
    private int d;
    private vdtt_hi M;
    private boolean N;

    public vdtt_bo(vdtt_hm var1, MainScreen var2, byte var3, boolean var4) {
        this.H = var2;
        this.c = var1;
        this.b = 0;
        this.N = true;
        this.a(200, 200);
        this.a = new vdtt_hp(1, 3, 29, this.width - 6, this.height - 62, 35, var1.c.length);
    }

    @Override
    public final void b(Graphics var1) {
        this.a(var1, (int)this.cx, (int)this.cy, (int)this.width, (int)this.height, Caption.j, this.b, this.J);
        this.a(var1, this.a);
        for (int var2 = 0; var2 < this.c.c.length; ++var2) {
            if (var2 == this.a.k) {
                var1.f(7173754);
                var1.c(0, 2 + var2 * this.a.h, this.a.width, this.a.h - 2);
            }
            if (this.b == 2) {
                if (var2 == this.a.l) {
                    vdtt_dd.a(vdtt_dd.d, var1, this.c.c[var2], 1 + this.width / 2, 1 + var2 * this.a.h + this.a.h / 2, 2, -1);
                } else {
                    vdtt_dd.a(vdtt_dd.d, var1, this.c.c[var2], this.width / 2, var2 * this.a.h + this.a.h / 2, 2, -1);
                }
            } else if (this.b == 0) {
                if (var2 == this.a.l) {
                    vdtt_dd.a(vdtt_dd.d, var1, this.c.c[var2], 21, 1 + var2 * this.a.h + this.a.h / 2, 0, -1);
                } else {
                    vdtt_dd.a(vdtt_dd.d, var1, this.c.c[var2], 20, var2 * this.a.h + this.a.h / 2, 0, -1);
                }
            }
            var1.f(1585983);
            var1.c(15, var2 * this.a.h + this.a.h, this.a.width - 30, 1);
            var1.f(7173754);
            var1.c(15, var2 * this.a.h + this.a.h + 1, this.a.width - 30, 1);
        }
        this.a(var1);
    }

    @Override
    public final void a_() {
        this.a.a();
        if (this.d > 0) {
            --this.d;
            if (this.d == 0) {
                this.c.b = this.M.j.k;
                if (this.N) {
                    this.H.a(-7, this, (vdtt_x)this);
                    this.H.a(this.c.a, this.c, (vdtt_x)this);
                }
                this.M = null;
            }
        }
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        if (this.d <= 0) {
            try {
                switch (var1.b) {
                    case -1001: {
                        if (var1.j.k >= 0) {
                            this.d = 4;
                            this.M = var1;
                            return;
                        }
                        break;
                    }
                    case -1000: {
                        this.H.a(-7, this, (vdtt_x)this);
                        this.H.a(this.c.a, this.c, (vdtt_x)this);
                        return;
                    }
                    default: {
                        super.a(var1, var2, var3);
                        break;
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        var1.addElement(new vdtt_hi(-1001, this.a.cx, this.a.cy, this.a.cx + this.a.width, this.a.cy + this.a.height, this.a, this));
        return var1;
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
    }

    @Override
    public final void b(int var1, Object var2) {
    }
}

