/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.GameSrc;
import gro.Graphics;
import gro.MainScreen;
import gro.Message;
import gro.Utlis;
import gro.vdtt_aa;
import gro.vdtt_ap;
import gro.vdtt_ay;
import gro.vdtt_dd;
import gro.vdtt_es;
import gro.vdtt_fi;
import gro.vdtt_hf;
import gro.vdtt_hi;
import gro.vdtt_ma;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_kv
extends vdtt_ap {
    private vdtt_ay[] b;
    private vdtt_ma c;
    private Vector d;
    private int M;
    public vdtt_fi a;
    private String[] N;
    private String O;
    private boolean P;
    private int Q = -1;
    private int R;

    public vdtt_kv(MainScreen var1, String[] var2, String var3) {
        this.H = var1;
        this.N = var2;
        this.O = var3;
        this.j();
        this.a = new vdtt_fi();
        vdtt_aa var4 = vdtt_aa.gI();
        if (!var4.a) {
            var4.a(var4.b[68], 1.0f);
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
        this.a.K = this.R;
        this.a.paintTop(var1);
        if (this.a.m()) {
            this.c.a(var1);
            for (int var2 = 0; var2 < this.d.size(); ++var2) {
                vdtt_dd.b(vdtt_dd.d, var1, (String)this.d.get(var2), this.c.cx + this.c.width / 2, this.c.cy + var2 * 12 + 18, 2, -2560, -10275328);
            }
        }
    }

    @Override
    public final void a_() {
        this.a.n();
        if (this.a.m() && !this.P) {
            int var13;
            int var3;
            int var2;
            this.P = true;
            vdtt_kv var1 = this;
            this.a(DataCenter.gI().n, Utlis.n(48));
            this.a(3, (int)this.cx, DataCenter.gI().o - this.height, 10);
            this.b = new vdtt_ay[this.N.length];
            for (var2 = 0; var2 < var1.N.length; ++var2) {
                String var4 = "";
                String[] var5 = vdtt_dd.d(vdtt_dd.d, var1.N[var2], 60);
                for (var3 = 0; var3 < var5.length; ++var3) {
                    var4 = var4 + var5[var3];
                    if (var3 >= var5.length - 1) continue;
                    var4 = var4 + "\n";
                }
                var1.b[var2] = var1.a(0, 11, var4, var1, 100 + var2, -36);
            }
            DataCenter.gI();
            int var12 = var1.b.length <= 5 ? DataCenter.gI().n / 2 - 70 * var1.b.length / 2 : DataCenter.gI().n / 2 - 140;
            for (var13 = 0; var13 < var1.b.length; ++var13) {
                if (var1.b.length <= 5) {
                    var1.b[var13].setXY(var12 + 70 * var13, var1.height / 2 - Utlis.n(13));
                    continue;
                }
                var1.b[var13].setSize(var1.b[var13].width, 17);
                if (var13 >= 4) {
                    var1.b[var13].setXY(var12 + 70 * (var13 - 4), var1.height / 2);
                    continue;
                }
                var1.b[var13].setXY(var12 + 70 * var13, var1.height / 2 - Utlis.n(22));
            }
            var13 = 20;
            var2 = var1.width - 40;
            var1.d = vdtt_dd.a(vdtt_dd.d, var1.O, var2);
            var1.M = (var1.d.size() + 1) * 12 + 6;
            if (var1.M < 40) {
                var1.M = 40;
            }
            var3 = -var1.M + 5;
            if (var1.b.length > 5) {
                var3 -= 8;
            }
            if (var2 > 400) {
                var2 = 400;
                var13 = DataCenter.gI().n / 2 - 200;
            }
            var1.c = new vdtt_ma();
            var1.c.setSize(var2, var1.M);
            var1.c.setXY(var13, var3);
            var1.j();
        }
        try {
            int var8;
            for (var8 = 0; var8 < GameSrc.gI().av.size(); ++var8) {
                vdtt_hf var10 = (vdtt_hf)GameSrc.gI().av.get(var8);
                if (var10.k == 449) {
                    this.R = 1;
                    break;
                }
                if (var10.k == 450) {
                    this.R = 2;
                    break;
                }
                if (var10.k == 478) {
                    this.R = 3;
                    break;
                }
                if (var10.k != 479) continue;
                this.R = 4;
                break;
            }
            for (var8 = 0; var8 < GameSrc.gI().au.size(); ++var8) {
                vdtt_es var11 = (vdtt_es)GameSrc.gI().au.get(var8);
                if (var11.k == 591) {
                    this.R = 1;
                } else if (var11.k == 592) {
                    this.R = 2;
                } else if (var11.k == 619) {
                    this.R = 3;
                } else {
                    if (var11.k != 621) continue;
                    this.R = 4;
                }
                break;
            }
        }
        catch (Exception var8) {
            // empty catch block
        }
        if (this.a.q()) {
            try {
                Message var9 = this.R == 4 ? Message.c((byte)26) : (this.R == 3 ? Message.c((byte)24) : (this.R == 2 ? Message.c((byte)10) : (this.R == 1 ? Message.c((byte)5) : Message.c((byte)4))));
                var9.writeByte(this.Q);
                var9.send();
                this.k();
                return;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    @Override
    public final void d() {
        super.d();
    }

    @Override
    public final Vector g() {
        Vector var1 = new Vector();
        DataCenter.gI().pointHelper.b();
        return var1;
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        if (this.l == null && var1.b >= 100 && var1.b < 108) {
            this.Q = var1.b - 100;
            this.a(3, (int)this.cx, DataCenter.gI().o + 20 + this.M + 5);
            this.a.J = true;
            vdtt_aa var4 = vdtt_aa.gI();
            if (!var4.a) {
                var4.a(var4.b[69], 1.0f);
            }
        }
    }
}

