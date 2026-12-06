/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Application$ApplicationType
 *  com.badlogic.gdx.Gdx
 */
package gro;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import gro.Caption;
import gro.Graphics;
import gro.LoginPCScreen;
import gro.MainScreen;
import gro.Utlis;
import gro.Writer;
import gro.vdtt_ap;
import gro.vdtt_ay;
import gro.vdtt_by;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_hp;
import gro.vdtt_hu;
import gro.vdtt_jd;
import gro.vdtt_x;
import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;

public final class vdtt_jc
extends vdtt_ap {
    public vdtt_ay[] a;
    private vdtt_hp[] c;
    private int d;
    private vdtt_hp M;
    private Vector N;
    private int O;
    private vdtt_by P;
    private vdtt_ay Q;
    private boolean R;
    public static final Comparator b = new vdtt_jd();
    private int S = 0;

    public vdtt_jc(Vector var1, MainScreen var2, int var3, String var4) {
        this.H = var2;
        this.d = 1014;
        this.J = false;
        this.a(220, 200);
        this.N = var1;
        Collections.sort(this.N, b);
        if (Gdx.app.getType() != Application.ApplicationType.Desktop) {
            this.M = new vdtt_hp(1, 10, this.f() + 5, this.width - 18, 156, 26, var1.size());
        } else {
            int var5;
            this.M = new vdtt_hp(1, 10, this.f() + 31, this.width - 18, 130, 26, var1.size());
            this.P = this.a(10, this.f() + 5, this.width - 58, Caption.vW, this, 0);
            this.P.S = var5 = 32;
            this.P.a(var4);
            this.Q = this.a(4 + (this.width - 8) - 39, this.f() + 6, Caption.km, this, 1003, -8);
            this.Q.setSize(35, this.Q.height);
        }
        this.a = new vdtt_ay[this.N.size()];
        this.c = new vdtt_hp[this.N.size()];
        for (int var6 = 0; var6 < this.a.length; ++var6) {
            this.a[var6] = new vdtt_ay(this.width - 40, var6 * this.M.h + 4, 0, 0, "", this, 3000 + var6, -27);
            this.c[var6] = new vdtt_hu(1, (int)this.a[var6].cx, (int)this.a[var6].cy, (int)this.a[var6].width, (int)this.a[var6].height, (int)this.a[var6].height, 1, this.M);
        }
    }

    @Override
    public final void d() {
        super.d();
        if (this.R) {
            this.H.a(1014, this.N.get(this.d), (vdtt_x)this);
        }
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        for (int var2 = 0; var2 < this.a.length; ++var2) {
            int var3 = this.M.cx + this.a[var2].cx;
            int var4 = this.M.cy + this.a[var2].cy - this.M.f;
            if (!Utlis.a(this.M.cx, this.M.cy, this.M.cx + this.M.width, this.M.cy + this.M.height, var3, var4) || !Utlis.a(this.M.cx, this.M.cy, this.M.cx + this.M.width, this.M.cy + this.M.height, var3 + this.a[var2].width, var4 + this.a[var2].height)) continue;
            this.c[var2].cx = (short)var3;
            this.c[var2].cy = (short)var4;
            var1.addElement(new vdtt_hi(3000 + var2, this.c[var2].cx, this.c[var2].cy, this.c[var2].cx + this.c[var2].width, this.c[var2].cy + this.c[var2].height, this.c[var2], this));
        }
        var1.addElement(this.M.a(1002, (vdtt_x)this));
        return var1;
    }

    @Override
    public final void b(Graphics var1) {
        this.a(var1, (int)this.cx, (int)this.cy, (int)this.width, (int)this.height, Caption.pU, (byte)2, this.J);
        this.a(var1, this.M);
        int var2 = var1.e;
        int var3 = var1.f;
        for (int var4 = 0; var4 < this.M.i; ++var4) {
            if (!this.M.b(var4)) continue;
            try {
                String[] var8;
                String[] var5 = (String[])this.N.elementAt(var4);
                this.a(var1, 0, var4 * this.M.h + 1, this.M.width, 24, 46, 22, 23, 1, 1);
                if (this.M.k == var4) {
                    var1.d(30);
                    var1.f(-11184811);
                    var1.c(0, var4 * this.M.h + 1, this.M.width - 1, 23);
                    var1.m = 1.0f;
                    var1.d(50);
                    var1.f(-1);
                    var1.b(0, var4 * this.M.h + 1, this.M.width - 1, 23);
                    var1.m = 1.0f;
                }
                int var6 = 8;
                int var7 = var4 * this.M.h + 12;
                if (var4 == this.M.l) {
                    ++var6;
                    ++var7;
                }
                if (!(var8 = vdtt_dd.c(vdtt_dd.d, var5[0], this.M.width - 60))[0].equals(var5[0])) {
                    vdtt_dd.a(vdtt_dd.d, var1, var8[0] + "...", var6, var7, 0, -1);
                } else {
                    vdtt_dd.a(vdtt_dd.d, var1, var8[0], var6, var7, 0, -1);
                }
                this.a(var1, var2 + this.a[var4].cx, var3 + this.a[var4].cy);
                this.a[var4].b(var1);
                this.a(var1, var2, var3);
                continue;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.a(var1);
        this.M.b(var1, this);
    }

    @Override
    public final void a_() {
        int var1;
        this.M.a();
        if (this.O > 0) {
            --this.O;
            if (this.O == 0) {
                this.k();
                if (this.d == -1) {
                    this.H.a(1014, null, (vdtt_x)this);
                } else {
                    this.H.a(1014, this.N.get(this.d), (vdtt_x)this);
                }
            }
        }
        if ((var1 = this.P.i().length()) != this.S) {
            this.w();
        }
        this.S = var1;
        for (var1 = 0; var1 < this.a.length; ++var1) {
            this.a[var1].a_();
            this.a[var1].a_();
            this.a[var1].M = this.c[var1].l != -1;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        block19: {
            block20: {
                String[] var4;
                block21: {
                    Writer var6;
                    block17: {
                        if (this.O > 0) break block19;
                        super.a(var1, var2, var3);
                        if (!(var1.b >= 3000 & var1.b < 4000)) break block20;
                        this.d = var1.b - 3000;
                        var4 = (String[])this.N.get(this.d);
                        this.N.remove(var1.b - 3000);
                        vdtt_jc var5 = this;
                        var6 = null;
                        boolean var7 = false;
                        try {
                            var7 = true;
                            var6 = new Writer();
                            var6.writeShort(var5.N.size());
                            for (int var8 = 0; var8 < var5.N.size(); ++var8) {
                                String[] var9 = (String[])var5.N.elementAt(var8);
                                var6.writeUTF(Utlis.d(var9[0]));
                                var6.writeUTF(Utlis.d(var9[1]));
                            }
                            var6.close("arr_acc");
                            var7 = false;
                            break block17;
                        }
                        catch (Exception var13) {
                            Utlis.a(var13);
                            var7 = false;
                        }
                        finally {
                            if (var7 && var6 != null) {
                                var6.close();
                            }
                        }
                        if (var6 != null) {
                            var6.close();
                        }
                        break block21;
                    }
                    var6.close();
                }
                this.R = false;
                if (this.N.size() == 0) {
                    this.O = 4;
                    this.d = -1;
                } else if (((LoginPCScreen)this.H).I.i().equals(var4[0])) {
                    this.R = true;
                    --this.d;
                    if (this.d < 0) {
                        this.d = 0;
                    }
                }
                break block19;
            }
            switch (var1.b) {
                case 1002: {
                    if (var1.j.k >= 0) {
                        this.O = 4;
                        this.d = var1.j.k;
                        this.R = false;
                    }
                }
                case 1003: {
                    this.w();
                }
            }
        }
    }

    private void w() {
        String var1 = this.P.i().trim().toLowerCase();
        int var2 = this.M.k;
        boolean var3 = false;
        ++var2;
        while (var2 < this.N.size()) {
            if (((String[])this.N.get(var2))[0].toLowerCase().contains(var1)) {
                this.M.k = var2;
                this.M.a(var2);
                var3 = true;
                break;
            }
            ++var2;
        }
        if (!var3) {
            for (var2 = 0; var2 < this.N.size(); ++var2) {
                if (!((String[])this.N.get(var2))[0].toLowerCase().contains(var1)) continue;
                this.M.k = var2;
                this.M.a(var2);
                return;
            }
        }
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
    }

    @Override
    public final void b(int var1, Object var2) {
    }
}

