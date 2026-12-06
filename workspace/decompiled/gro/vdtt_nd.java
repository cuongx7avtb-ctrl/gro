/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Caption;
import gro.Char;
import gro.DataCenter;
import gro.Graphics;
import gro.Item;
import gro.MainScreen;
import gro.Message;
import gro.SettingsTab;
import gro.Utlis;
import gro.mConfig;
import gro.vdtt_ay;
import gro.vdtt_bd;
import gro.vdtt_bs;
import gro.vdtt_cz;
import gro.vdtt_dd;
import gro.vdtt_hf;
import gro.vdtt_hi;
import gro.vdtt_hl;
import gro.vdtt_hm;
import gro.vdtt_hp;
import gro.vdtt_hq;
import gro.vdtt_jo;
import gro.vdtt_w;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_nd
extends vdtt_jo {
    public Item N;
    public Item[] O = new Item[20];
    private vdtt_hq[] S = new vdtt_hq[2];
    private vdtt_ay T;
    private vdtt_ay U;
    private long V = 0L;
    private int W = 0;
    private int X = 0;
    private vdtt_bs[] Y = new vdtt_bs[2];
    private vdtt_hl Z;
    public int[] P = new int[2];
    public vdtt_hf Q;
    public vdtt_bd R;

    public vdtt_nd(MainScreen var1) {
        super(var1, new String[]{Caption.yT[0]});
        this.S[0] = new vdtt_hq(1, 193, this.f() + 19, 30, 30, 30, 1, 1);
        this.S[1] = new vdtt_hq(1, 14, this.f() + 19, 128, 160, 32, 5, 4);
        this.T = this.a(this.width - 70, this.height - 33, Caption.bF, this, 0, -8);
        this.a(this.T, 0);
        this.U = this.a(109, this.height - 33, Caption.lh, this, 2002, -8);
        this.a(this.U, 0);
        vdtt_hm var2 = new vdtt_hm(2000, Caption.zB);
        int var3 = var2.c.length;
        this.R = this.a(14, this.height - 32, 90, var3, var2, this, 1);
        this.R.a(mConfig.gI().b(7));
        this.a(this.R, 0);
        this.Z = new vdtt_hl(0, 1);
        this.Y[0] = this.a(149, this.f() + 58, Caption.bP, (vdtt_w)this, this.Z);
        this.Y[1] = this.a(149, this.f() + 78, Caption.bQ, (vdtt_w)this, this.Z);
        this.a(this.Y[0], 0);
        this.a(this.Y[1], 0);
        if (SettingsTab.P) {
            SettingsTab.P = false;
            this.C();
        }
    }

    @Override
    public final void a(Item[] var1) {
        for (int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null || !var1[var2].p()) continue;
            this.aj.add(var1[var2]);
        }
    }

    private void C() {
        if (this.N != null) {
            this.i(this.N.index);
        }
        this.N = null;
        int var1 = this.R.n.b;
        int var2 = 0;
        boolean var3 = this.Z.b != 0;
        for (int var4 = 0; var4 < Char.gI().arrItemBag.length && var2 < this.O.length; ++var4) {
            if (Char.gI().arrItemBag[var4] == null || Char.gI().arrItemBag[var4].isLock != var3 || !Char.gI().arrItemBag[var4].p() || Char.gI().arrItemBag[var4].getItemTemplate().id > var1) continue;
            this.b(Char.gI().arrItemBag[var4]);
            ++var2;
        }
        this.a_();
    }

    private void b(Item var1) {
        try {
            for (int var2 = 0; var2 < this.O.length; ++var2) {
                if (this.O[var2] != null) continue;
                this.O[var2] = var1;
                break;
            }
            Char.gI().arrItemBag[var1.index] = null;
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    @Override
    public final void f(int var1) {
        super.f(var1);
        if (var1 == 1) {
            if (this.N != null) {
                this.i(this.N.index);
            }
            this.N = null;
        }
    }

    @Override
    public final void a_() {
        try {
            int var1;
            super.a_();
            if (this.a.b != 0) {
                this.B();
            } else {
                this.X = 0;
                this.W = 0;
                this.V = 0L;
                for (var1 = 0; var1 < this.O.length; ++var1) {
                    if (this.O[var1] == null) continue;
                    ++this.X;
                    Item var2 = this.O[var1];
                    this.V += DataCenter.gI().as[var2.id];
                }
                if (this.V > 0L) {
                    this.W = DataCenter.gI().as.length - 1;
                    while (this.W >= 0 && this.V <= DataCenter.gI().as[this.W]) {
                        --this.W;
                    }
                }
                for (var1 = 0; var1 < this.S.length; ++var1) {
                    this.S[var1].a();
                }
            }
            if (this.Q != null) {
                this.Q.o();
                if (this.Q.p()) {
                    this.Q = null;
                }
            }
            for (var1 = 0; var1 < this.P.length; ++var1) {
                if (this.P[var1] <= 0) continue;
                int n = var1;
                this.P[n] = this.P[n] - 1;
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    @Override
    public final void b(Graphics var1) {
        try {
            if (this.w() <= 0) {
                this.a(var1, (int)this.cx, (int)this.cy, (int)this.width, (int)this.height, Caption.y, (byte)2, this.J);
            } else {
                super.b(var1);
            }
            if (this.a.b == 0) {
                if (this.P[1] == 0 || this.P[1] % 12 > 5) {
                    vdtt_dd.b(vdtt_dd.d, var1, Caption.bE, 14, this.f() + 11, 0, -10831436, -16777216);
                }
                vdtt_nd.b(var1, this.S[0].cx, this.S[0].cy, this.N, this.S[0].k >= 0, Caption.Q);
                vdtt_cz.a(var1, 95, 0, 158 - DataCenter.gI().h / 3 % 3, this.f() + 25, 20);
                if (this.V > 0L && this.X > 1) {
                    if (this.W + 1 >= DataCenter.gI().as.length) {
                        if (this.P[0] == 0 || this.P[0] % 10 > 5) {
                            vdtt_dd.b(vdtt_dd.d, var1, Caption.bM, 149, this.f() + 108, 0, -6488, -16777216);
                        }
                    } else {
                        vdtt_dd.b(vdtt_dd.d, var1, Caption.bK + " " + (this.W + 2), 149, this.f() + 108, 0, -1, -16777216);
                        vdtt_dd.b(vdtt_dd.d, var1, Caption.bt + " " + this.V * 100L / DataCenter.gI().as[this.W + 1] + "%", 149, this.f() + 124, 0, -1, -16777216);
                        if (this.Z.b == 0) {
                            vdtt_dd.b(vdtt_dd.d, var1, Utlis.b(Caption.pj, Utlis.c(DataCenter.gI().an[this.W + 1] / 3)), 149, this.f() + 140, 0, -1, -16777216);
                        } else {
                            vdtt_dd.b(vdtt_dd.d, var1, Utlis.b(Caption.bv, Utlis.c(DataCenter.gI().an[this.W + 1])), 149, this.f() + 140, 0, -1, -16777216);
                        }
                    }
                }
                this.a(var1, this.S[1]);
                int var2 = 0;
                for (int var3 = 0; var3 < this.S[1].i; ++var3) {
                    for (int var4 = 0; var4 < this.S[1].O; ++var4) {
                        vdtt_nd.b(var1, var4 * this.S[1].h, var3 * this.S[1].h, this.O[var3 * this.S[1].O + var4], var2 == this.S[1].k, "");
                        ++var2;
                    }
                }
                this.a(var1);
                if (this.Q != null) {
                    this.Q.b(var1, this.S[0].cx + this.S[0].h / 2, this.S[0].cy + this.S[0].h / 2);
                }
            }
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        if (this.a.b == 0) {
            for (int var2 = 0; var2 < this.S.length; ++var2) {
                var1.addElement(this.S[var2].a(1001 + var2, (vdtt_x)this));
            }
        }
        return var1;
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
        if (var1 == 2000) {
            mConfig.gI().a(7, this.R.n.b);
        }
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        if (this.a.b == this.w() && var1.b == 0) {
            this.d();
        }
        super.a(var1, var2, var3);
        if (this.a.b == 0) {
            switch (var1.b) {
                case 0: {
                    this.a(true);
                    return;
                }
                case 1001: {
                    this.a(var1.j, var1.j.k);
                    this.k = vdtt_nd.a(var1, this, this.N);
                    if (this.N != null) break;
                    this.f(1);
                    DataCenter.gI().currentScreen.c(Caption.nR, -1);
                    return;
                }
                case 1002: {
                    try {
                        this.a(var1.j, var1.j.k);
                        this.k = vdtt_nd.a(var1, this, this.O[var1.j.k]);
                        return;
                    }
                    catch (Exception var5) {
                        return;
                    }
                }
                case 2001: {
                    this.a(false);
                    return;
                }
                case 2002: {
                    this.C();
                }
            }
        }
    }

    private void a(vdtt_hp var1, int var2) {
        for (int var3 = 0; var3 < this.S.length; ++var3) {
            this.S[var3].k = -1;
        }
        var1.k = var2;
    }

    @Override
    public final void d() {
        super.d();
        for (int var1 = 0; var1 < this.O.length; ++var1) {
            if (this.O[var1] == null) continue;
            int var2 = this.O[var1].index;
            Char.gI().arrItemBag[var2] = this.O[var1];
            this.O[var1] = null;
        }
    }

    private void a(boolean var1) {
        block12: {
            try {
                int var3;
                if (this.X < 2) {
                    this.P[1] = 50;
                    break block12;
                }
                if (this.W + 1 >= DataCenter.gI().as.length) {
                    this.P[0] = 50;
                    break block12;
                }
                boolean var2 = false;
                if (this.Z.b == 0) {
                    for (var3 = 0; var3 < this.O.length; ++var3) {
                        if (this.O[var3] == null || !this.O[var3].isLock) continue;
                        var2 = true;
                        break;
                    }
                } else {
                    for (var3 = 0; var3 < this.O.length; ++var3) {
                        if (this.O[var3] == null || this.O[var3].isLock) continue;
                        var2 = true;
                        break;
                    }
                }
                if (var1 && var2) {
                    DataCenter.gI().currentScreen.a(Caption.bO, 2001, (vdtt_x)this);
                } else {
                    int var6;
                    Message var4 = new Message(108);
                    var4.writeBoolean(this.Z.b != 0);
                    int var5 = 0;
                    for (var6 = 0; var6 < this.O.length; ++var6) {
                        if (this.O[var6] == null) continue;
                        ++var5;
                    }
                    var4.writeByte(var5);
                    for (var6 = 0; var6 < this.O.length; ++var6) {
                        if (this.O[var6] == null) continue;
                        var4.writeShort(this.O[var6].index);
                    }
                    var4.send();
                }
            }
            catch (Exception var7) {
                Utlis.a(var7);
            }
        }
    }
}

