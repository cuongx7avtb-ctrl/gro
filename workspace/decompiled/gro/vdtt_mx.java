/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Caption;
import gro.Char;
import gro.DataCenter;
import gro.Graphics;
import gro.Item;
import gro.ItemOption;
import gro.MainScreen;
import gro.Message;
import gro.Utlis;
import gro.vdtt_ay;
import gro.vdtt_cz;
import gro.vdtt_dd;
import gro.vdtt_hf;
import gro.vdtt_hi;
import gro.vdtt_hp;
import gro.vdtt_hq;
import gro.vdtt_jx;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_mx
extends vdtt_jx {
    public Item[] N = new Item[2];
    public Item[] O = new Item[6];
    private vdtt_hq[] V = new vdtt_hq[3];
    private vdtt_ay W;
    public int P;
    public int Q = 0;
    public vdtt_hf R;
    public boolean S;

    public vdtt_mx(MainScreen var1) {
        super(var1, new String[]{Caption.qg, Caption.P});
        this.V[0] = new vdtt_hq(1, 124, this.f() + 20, 30, 30, 30, 1, 1);
        this.V[1] = new vdtt_hq(1, 14, this.f() + 20, 64, 96, 32, 3, 2);
        this.V[2] = new vdtt_hq(1, 204, this.f() + 20, 30, 30, 30, 1, 1);
        this.W = this.a(this.width - 70, this.height - 33, Caption.bG, this, 0, -8);
        this.a(this.W, 0);
    }

    @Override
    public final void a(Item[] var1) {
        for (int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null || !var1[var2].K()) continue;
            this.aj.add(var1[var2]);
        }
    }

    @Override
    public final void a_() {
        super.a_();
        if (this.a.b == 0) {
            if (!this.S) {
                if (this.N[0] == null) {
                    this.N[1] = null;
                } else {
                    this.N[1] = this.N[0].a();
                    byte var1 = this.N[1].level;
                    this.N[1].a(0);
                    this.N[1].isLock = true;
                    ItemOption[] var2 = this.N[0].L();
                    Vector<ItemOption> var3 = new Vector<ItemOption>();
                    String[] var4 = null;
                    if (this.N[1].getItemTemplate().type == 0) {
                        var4 = new String[]{"256,4,-1", "173,20,-1", "253,1000,-1", "164,0,-1"};
                    } else if (this.N[1].getItemTemplate().type == 4) {
                        var4 = new String[]{"257,4,-1", "173,20,-1", "253,1000,-1", "164,0,-1"};
                    } else if (this.N[1].getItemTemplate().type == 3) {
                        var4 = new String[]{"258,25,-1", "173,20,-1", "253,1000,-1", "164,0,-1"};
                    }
                    boolean var5 = false;
                    boolean var6 = false;
                    for (int var7 = 0; var7 < var2.length; ++var7) {
                        if (var2[var7].option[0] == 148) continue;
                        if (var2[var7].getItemOptionTemplate().type == 2 && !var5) {
                            var3.add(new ItemOption(var4[0]));
                            var3.add(new ItemOption(var4[1]));
                            var5 = true;
                        }
                        var3.add(var2[var7]);
                        if (var2[var7].getItemOptionTemplate().type != 7 || var6) continue;
                        var3.add(new ItemOption(var4[2]));
                        var6 = true;
                    }
                    var3.add(new ItemOption(var4[3]));
                    this.N[1].strData = Item.a(var3);
                    this.N[1].a(var1);
                }
            }
            for (int var8 = 0; var8 < this.V.length; ++var8) {
                this.V[var8].a();
            }
        } else {
            this.B();
        }
        if (this.R != null) {
            this.R.o();
            if (this.R.p()) {
                this.R = null;
            }
        }
        if (this.Q > 0) {
            --this.Q;
        }
    }

    @Override
    public final void f(int var1) {
        super.f(var1);
        if (var1 != 0 && this.S) {
            this.S = false;
        }
    }

    @Override
    public final void b(Graphics var1) {
        if (this.w() <= 0) {
            this.a(var1, (int)this.cx, (int)this.cy, (int)this.width, (int)this.height, Caption.y, (byte)2, this.J);
        } else {
            super.b(var1);
        }
        if (this.a.b == 0) {
            vdtt_dd.b(vdtt_dd.d, var1, Caption.lD + DataCenter.gI().itemTemplate[567].name, 14, this.f() + 11, 0, -10831436, -16777216);
            vdtt_dd.b(vdtt_dd.d, var1, Caption.lB + DataCenter.gI().itemTemplate[567].name, 89, this.f() + 65, 0, -10831436, -16777216);
            vdtt_dd.b(vdtt_dd.d, var1, Caption.qk, 89, this.f() + 80, 0, -10831436, -16777216);
            vdtt_dd.b(vdtt_dd.d, var1, Utlis.b(Caption.pY, Utlis.c(20000000)), 89, this.f() + 95, 0, -10831436, -16777216);
            vdtt_mx.a(var1, (int)this.V[0].cx, (int)this.V[0].cy, this.N[0], this.V[0].k >= 0, Caption.P);
            vdtt_mx.a(var1, (int)this.V[2].cx, (int)this.V[0].cy, this.N[1], this.V[2].k >= 0, Caption.Q);
            vdtt_cz.a(var1, 95, 0, 170 - DataCenter.gI().h / 3 % 3, this.f() + 25, 20);
            if (this.Q > 0 && this.Q % 14 > 2) {
                vdtt_dd.b(vdtt_dd.d, var1, Caption.lZ + DataCenter.gI().itemOptionTemplate[164].text, 14, this.f() + 125, 0, -2560, -16777216);
            }
            this.a(var1, this.V[1]);
            int var2 = 0;
            for (int var3 = 0; var3 < this.V[1].i; ++var3) {
                for (int var4 = 0; var4 < this.V[1].O; ++var4) {
                    vdtt_mx.b(var1, var4 * this.V[1].h, var3 * this.V[1].h, this.O[var3 * this.V[1].O + var4], var2 == this.V[1].k, Caption.AT[var4]);
                    ++var2;
                }
            }
            this.a(var1);
            if (this.R != null) {
                this.R.b(var1, this.V[2].cx + this.V[2].h / 2, this.V[2].cy + this.V[2].h / 2);
            }
        }
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        if (this.a.b == 0) {
            for (int var2 = 0; var2 < this.V.length; ++var2) {
                var1.addElement(this.V[var2].a(1001 + var2, (vdtt_x)this));
            }
        }
        return var1;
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
                    vdtt_mx var4 = this;
                    try {
                        var2 = 0;
                        for (var3 = 0; var3 < var4.O.length; ++var3) {
                            if (var4.O[var3] == null) continue;
                            ++var2;
                        }
                        if (var4.N[0] != null && var2 != 0) {
                            Message var5 = new Message(-35);
                            var5.writeByte(var4.N[0].w);
                            var5.writeShort(var4.N[0].index);
                            var5.writeByte(var2);
                            for (var2 = 0; var2 < var4.O.length; ++var2) {
                                if (var4.O[var2] == null) continue;
                                var5.writeShort(var4.O[var2].index);
                            }
                            var5.send();
                            break;
                        }
                        DataCenter.gI().currentScreen.c(Caption.lD + DataCenter.gI().itemTemplate[567].name, -65536);
                        break;
                    }
                    catch (Exception var6) {
                        Utlis.a(var6);
                        return;
                    }
                }
                case 1001: {
                    this.P = 1;
                    this.a(var1.j, var1.j.k);
                    this.k = vdtt_mx.a(var1, this, this.N[0]);
                    return;
                }
                case 1002: {
                    this.P = 2;
                    this.a(var1.j, var1.j.k);
                    this.k = vdtt_mx.a(var1, this, this.O[var1.j.k]);
                    return;
                }
                case 1003: {
                    this.P = 3;
                    this.a(var1.j, var1.j.k);
                    this.k = vdtt_mx.a(var1, this, this.N[1]);
                }
            }
        }
    }

    private void a(vdtt_hp var1, int var2) {
        for (int var3 = 0; var3 < this.V.length; ++var3) {
            this.V[var3].k = -1;
        }
        var1.k = var2;
    }

    @Override
    public final void d() {
        super.d();
        if (this.N[0] != null) {
            Char.gI().i((int)this.N[0].w)[this.N[0].index] = this.N[0];
            this.N[0] = null;
        }
        for (int var1 = 0; var1 < this.O.length; ++var1) {
            if (this.O[var1] == null) continue;
            int var2 = this.O[var1].index;
            Char.gI().arrItemBag[var2] = this.O[var1];
            this.O[var1] = null;
        }
    }
}

