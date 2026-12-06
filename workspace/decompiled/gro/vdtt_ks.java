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

public final class vdtt_ks
extends vdtt_jx {
    public Item[] N = new Item[1];
    public Item[] O = new Item[25];
    private vdtt_hq[] X = new vdtt_hq[3];
    private vdtt_ay Y;
    public int P;
    public vdtt_hf Q;
    public Item R;
    public boolean S;
    public int V;
    public int[] W = new int[2];
    private boolean tt;
    public boolean ts;

    public vdtt_ks(MainScreen var1) {
        this(var1, false, false);
    }

    public vdtt_ks(MainScreen var1, boolean var2) {
        this(var1, var2, false);
    }

    public vdtt_ks(MainScreen var1, boolean var2, boolean var3) {
        super(var1, new String[]{var3 ? "\u0110\u1ed5i \u0111\u1ed3 thi\u00ean s\u1ee9" : (var2 ? "Gh\u00e9p th\u1eddi trang" : Caption.yT[6]), Caption.P});
        this.tt = var2;
        this.ts = var3;
        this.X[0] = new vdtt_hq(1, 222, this.f() + 20, 30, 30, 30, 1, 1);
        this.X[1] = new vdtt_hq(1, 242, this.f() + 20, 30, 30, 30, 1, 1);
        this.X[2] = new vdtt_hq(0, 14, this.f() + 20, 160, 160, 32, 5, 5);
        this.Y = this.a(this.width - 70, this.height - 33, Caption.bF, this, 0, -8);
        this.a(this.Y, 0);
        if (this.tt || this.ts) {
            this.B();
        }
    }

    @Override
    public final void a(Item[] var1) {
        for (int var2 = 0; var2 < var1.length; ++var2) {
            if (this.ts) {
                if (var1[var2] == null || (var1[var2].id < 923 || var1[var2].id > 926) && var1[var2].id != 353) continue;
                this.aj.add(var1[var2]);
                continue;
            }
            if (var1[var2] == null || !var1[var2].q() || var1[var2].getItemTemplate().type == 15 != this.tt) continue;
            this.aj.add(var1[var2]);
        }
    }

    public final int maxGhep() {
        return this.tt ? 8 : 22;
    }

    public final boolean tsOk(Item var1) {
        return var1 != null && (var1.id >= 923 && var1.id <= 926 || var1.id == 353);
    }

    public final void tsRefresh() {
        this.R = null;
        this.V = 0;
        for (int var1 = 0; var1 < this.O.length; ++var1) {
            if (this.O[var1] == null || this.O[var1].id < 923 || this.O[var1].id > 926) continue;
            this.R = new Item(609 + (this.O[var1].id - 923) * 15);
            this.R.isLock = true;
            return;
        }
    }

    public final boolean tsAdd(Item var1) {
        for (int var2 = 0; var2 < this.O.length; ++var2) {
            if (this.O[var2] != null) continue;
            this.O[var2] = var1;
            this.tsRefresh();
            return true;
        }
        return false;
    }

    private void tsSend() {
        try {
            int var1 = 0;
            int var2 = 0;
            int var3 = 0;
            for (int var4 = 0; var4 < this.O.length; ++var4) {
                if (this.O[var4] == null) continue;
                if (this.O[var4].id == 353) {
                    var3 += this.O[var4].amount;
                } else {
                    ++var1;
                }
                ++var2;
            }
            if (var1 != 4 || var3 < 1000) {
                DataCenter.gI().currentScreen.c("C\u1ea7n \u0111\u00fang 4 \u0111\u1ed3 th\u1ea7n linh v\u00e0 1.000 \u0111\u00e1 linh h\u1ed3n", -65536);
                return;
            }
            Message var5 = new Message(-45);
            var5.writeByte(var2);
            for (int var6 = 0; var6 < this.O.length; ++var6) {
                if (this.O[var6] == null) continue;
                var5.writeByte(this.O[var6].w);
                var5.writeShort(this.O[var6].index);
            }
            var5.send();
            for (int var7 = 0; var7 < this.O.length; ++var7) {
                if (this.O[var7] == null) continue;
                Char.gI().i((int)this.O[var7].w)[this.O[var7].index] = this.O[var7];
                this.O[var7] = null;
            }
            this.R = null;
            this.V = 0;
        }
        catch (Exception var8) {
            Utlis.a(var8);
        }
    }

    @Override
    public final void f(int var1) {
        super.f(var1);
        if (this.S) {
            this.S = false;
            this.R = null;
        }
    }

    @Override
    public final void a_() {
        int var1;
        super.a_();
        if (this.a.b == 0) {
            for (var1 = 0; var1 < this.X.length; ++var1) {
                this.X[var1].a();
            }
        } else {
            this.B();
        }
        if (this.Q != null) {
            this.Q.o();
            if (this.Q.p()) {
                this.Q = null;
            }
        }
        for (var1 = 0; var1 < this.W.length; ++var1) {
            if (this.W[var1] <= 0) continue;
            int n = var1;
            this.W[n] = this.W[n] - 1;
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
            if (this.W[1] == 0 || this.W[1] % 12 > 5) {
                vdtt_dd.b(vdtt_dd.d, var1, this.ts ? "\u0110\u1eb7t 4 \u0111\u1ed3 th\u1ea7n linh v\u00e0 1.000 \u0111\u00e1 linh h\u1ed3n" : (this.tt ? "\u0110\u1eb7t v\u00e0o \u00edt nh\u1ea5t 2 th\u1eddi trang kh\u00e1c lo\u1ea1i" : Caption.ph), 14, this.f() + 11, 0, -10831436, -16777216);
            }
            if (this.ts) {
                vdtt_dd.b(vdtt_dd.d, var1, "Ph\u00ed: 5.000 Zeni", 179, this.f() + 108, 0, -3089954, -16777216);
                vdtt_dd.b(vdtt_dd.b, var1, "T\u1ec9 l\u1ec7 ng\u1eabu nhi\u00ean 30-100%", 179, this.f() + 122, 0, -2560, -16777216);
            }
            vdtt_cz.a(var1, 95, 0, this.X[0].cx - 35 - DataCenter.gI().h / 3 % 3, this.f() + 25, 20);
            if (this.S) {
                if (this.W[0] == 0 || this.W[0] % 12 > 5) {
                    vdtt_dd.b(vdtt_dd.d, var1, Caption.pl, 179, this.f() + 108, 0, -2560, -16777216);
                }
            } else if (this.R != null && this.V > 0 && (this.W[0] == 0 || this.W[0] % 12 > 5)) {
                if (Char.gI().bac < this.V) {
                    vdtt_dd.b(vdtt_dd.d, var1, Utlis.b(Caption.pj, Utlis.c(this.V)), 179, this.f() + 108, 0, -65536, -16777216);
                } else {
                    vdtt_dd.b(vdtt_dd.d, var1, Utlis.b(Caption.pj, Utlis.c(this.V)), 179, this.f() + 108, 0, -3089954, -16777216);
                }
            }
            vdtt_dd.b(vdtt_dd.b, var1, this.ts ? "- Th\u1ea5t b\u1ea1i ch\u1ec9 m\u1ea5t 5.000 Zeni" : (this.tt ? "- 2 th\u1eddi trang c\u00f9ng lo\u1ea1i s\u1ebd kh\u00f4ng \u0111\u01b0\u1ee3c c\u1ed9ng d\u1ed3n ch\u1ec9 s\u1ed1" : Caption.pm), this.X[2].cx, this.f() + 185, 0, -6488, -16777216);
            vdtt_dd.b(vdtt_dd.b, var1, this.ts ? "- Th\u00e0nh c\u00f4ng m\u1ea5t 4 \u0111\u1ed3, 1.000 \u0111\u00e1, 5.000 Zeni" : (this.tt ? "- Ch\u1ec9 \u0111\u01b0\u1ee3c gh\u00e9p t\u1ed1i \u0111a 8 th\u1eddi trang (8 sao)" : Caption.xt), this.X[2].cx, this.f() + 196, 0, -6488, -16777216);
            vdtt_ks.a(var1, (int)this.X[0].cx, (int)this.X[0].cy, this.R, this.X[0].k >= 0, Caption.Q);
            this.a(var1, this.X[2]);
            for (int var2 = 0; var2 < this.X[2].i; ++var2) {
                for (int var3 = 0; var3 < this.X[2].O; ++var3) {
                    vdtt_ks.b(var1, var3 * this.X[2].h, var2 * this.X[2].h, this.O[var2 * this.X[2].O + var3], var2 * this.X[2].i + var3 == this.X[2].k, "");
                }
            }
            this.a(var1);
            if (this.Q != null) {
                this.Q.b(var1, this.X[0].cx + this.X[0].h / 2, this.X[0].cy + this.X[0].h / 2);
            }
        }
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        if (this.a.b == 0) {
            for (int var2 = 0; var2 < this.X.length; ++var2) {
                if (var2 == 1) continue;
                var1.addElement(this.X[var2].a(1001 + var2, (vdtt_x)this));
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
                    this.a(false);
                    return;
                }
                case 1001: {
                    if (this.ts) {
                        if (this.R != null) {
                            this.P = 1;
                            this.a(var1.j, var1.j.k);
                            this.k = vdtt_ks.a(var1, this, this.R);
                        }
                        return;
                    }
                    if (this.N[0] == null) {
                        this.f(2);
                        DataCenter.gI().currentScreen.c(Caption.ph, -1);
                        return;
                    }
                    this.P = 1;
                    this.a(var1.j, var1.j.k);
                    this.k = vdtt_ks.a(var1, this, this.R);
                    return;
                }
                case 1002: {
                    this.P = 0;
                    this.a(var1.j, var1.j.k);
                    this.k = vdtt_ks.a(var1, this, this.N[1]);
                    return;
                }
                case 1003: {
                    try {
                        this.P = 0;
                        this.a(var1.j, var1.j.k);
                        var2 = var1.j.k / 4;
                        var3 = var1.j.k % 4;
                        this.k = vdtt_ks.b(var1, this, this.O[var2 * 4 + var3]);
                        return;
                    }
                    catch (Exception var5) {
                        return;
                    }
                }
                case 2001: {
                    this.a(false);
                }
            }
        }
    }

    private void a(vdtt_hp var1, int var2) {
        for (int var3 = 0; var3 < this.X.length; ++var3) {
            this.X[var3].k = -1;
        }
        var1.k = var2;
    }

    @Override
    public final void d() {
        super.d();
        for (int var1 = 0; var1 < this.O.length; ++var1) {
            if (this.O[var1] == null) continue;
            Char.gI().i((int)this.O[var1].w)[this.O[var1].index] = this.O[var1];
            this.O[var1] = null;
        }
    }

    private void a(boolean var1) {
        if (this.ts) {
            this.tsSend();
            return;
        }
        try {
            if (!this.S && Char.gI().bac >= this.V) {
                if (this.N[0] != null && this.V > 0) {
                    if (this.R == null) {
                        DataCenter.gI().currentScreen.c(Caption.ph, -65536);
                    } else {
                        Vector<Item> var2 = new Vector<Item>();
                        for (int var3 = 0; var3 < this.O.length; ++var3) {
                            if (this.O[var3] == null) continue;
                            if (this.O[var3].id == this.R.id) {
                                var2.insertElementAt(this.O[var3], 0);
                                continue;
                            }
                            var2.add(this.O[var3]);
                        }
                        if (var2.size() < 2) {
                            DataCenter.gI().currentScreen.c(Caption.ph, -65536);
                        } else {
                            Message var6 = new Message(-50);
                            var6.writeByte(var2.size());
                            for (int var4 = 0; var4 < var2.size(); ++var4) {
                                var6.writeByte(((Item)var2.get((int)var4)).w);
                                var6.writeShort(((Item)var2.get((int)var4)).index);
                            }
                            var6.send();
                        }
                    }
                } else {
                    this.W[1] = 50;
                }
            } else {
                this.W[0] = 50;
            }
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    public final void b(Item var1) {
        this.N[0] = var1;
        if (this.N[0] == null) {
            this.R = null;
            this.V = 0;
        } else {
            this.R = this.N[0].a();
            this.R.level = 0;
            Vector<ItemOption> var2 = new Vector<ItemOption>();
            Vector<ItemOption> var3 = new Vector<ItemOption>();
            long var4 = -1L;
            for (int var6 = 0; var6 < this.O.length; ++var6) {
                int var8;
                ItemOption[] var7;
                if (this.O[var6] == null) continue;
                if (this.O[var6].h > var4) {
                    var4 = this.O[var6].h;
                }
                if ((var7 = this.O[var6].L()) == null) continue;
                if (!this.O[var6].equals(this.N[0])) {
                    for (var8 = 0; var8 < DataCenter.gI().itemOptionTemplate.length; ++var8) {
                        if (!DataCenter.gI().itemOptionTemplate[var8].text.trim().toLowerCase().equals(this.O[var6].getItemTemplate().name.trim().toLowerCase())) continue;
                        var3.add(new ItemOption(DataCenter.gI().itemOptionTemplate[var8].id + ",0,0"));
                        break;
                    }
                }
                for (var8 = 0; var8 < var7.length; ++var8) {
                    boolean var9 = true;
                    for (int var10 = 0; var10 < var2.size(); ++var10) {
                        if (((ItemOption)var2.get((int)var10)).option[0] != var7[var8].option[0]) continue;
                        ((ItemOption)var2.get(var10)).c(((ItemOption)var2.get((int)var10)).option[1] + var7[var8].option[1]);
                        var9 = false;
                        break;
                    }
                    if (!var9) continue;
                    var2.add(var7[var8]);
                }
            }
            var2.addAll(var3);
            this.R.strData = Item.a(var2);
            this.R.isLock = true;
            this.R.h = var4;
        }
    }

    public final void C() {
        try {
            Vector<Item> var1 = new Vector<Item>();
            for (int var2 = 0; var2 < this.O.length; ++var2) {
                if (this.O[var2] == null) continue;
                if (this.R != null && this.O[var2].id == this.R.id) {
                    var1.insertElementAt(this.O[var2], 0);
                    continue;
                }
                var1.add(this.O[var2]);
            }
            if (var1.size() <= 0) {
                this.R = null;
                this.V = 0;
                return;
            }
            Message var5 = Message.c((byte)-47);
            var5.writeByte(var1.size());
            for (int var3 = 0; var3 < var1.size(); ++var3) {
                var5.writeByte(((Item)var1.get((int)var3)).w);
                var5.writeShort(((Item)var1.get((int)var3)).index);
            }
            var5.send();
        }
        catch (Exception var4) {
            Utlis.a(var4);
        }
    }
}

