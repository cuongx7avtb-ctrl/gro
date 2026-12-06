/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Binary;
import gro.Caption;
import gro.Graphics;
import gro.MainScreen;
import gro.SettingsTab;
import gro.Utlis;
import gro.mConfig;
import gro.vdtt_aa;
import gro.vdtt_ap;
import gro.vdtt_ay;
import gro.vdtt_ba;
import gro.vdtt_bb;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_jz
extends vdtt_ap {
    public static byte[] a;
    private static vdtt_bb[] b;

    public vdtt_jz(int var1, MainScreen var2) {
        this.e = (byte)2;
        this.H = var2;
        this.J = false;
        this.a(240, 196);
        vdtt_ay var3 = this.a(Caption.u, 2001);
        var3.setXY(var3.cx, var3.cy - 5);
        b = new vdtt_bb[14];
        block4: for (var1 = 0; var1 < 7; ++var1) {
            switch (var1) {
                case 3: {
                    vdtt_jz.b[4 + var1] = this.a(135, 25 + var1 * 18, Caption.zq[var1], 4 + var1);
                    vdtt_jz.b[var1] = this.a(20, 25 + var1 * 18, Caption.zq[4 + var1], var1);
                    continue block4;
                }
                case 4: 
                case 5: 
                case 6: {
                    boolean var5;
                    vdtt_bb var4;
                    vdtt_jz.b[var1 * 2] = this.a(20, 44 + var1 * 18, Caption.zq[var1 * 2], var1 * 2);
                    vdtt_jz.b[var1 * 2 + 1] = var1 * 2 + 1 != 11 && var1 * 2 + 1 != 13 ? this.a(135, 44 + var1 * 18, Caption.zq[var1 * 2 + 1], var1 * 2 + 1) : this.a(135, 44 + (var1 - 1) * 18, Caption.zq[var1 * 2 + 1], var1 * 2 + 1);
                    if (var1 * 2 + 1 == 9) {
                        var4 = b[var1 * 2 + 1];
                        var4.d = var5 = true;
                        continue block4;
                    }
                    if (var1 * 2 != 12) continue block4;
                    var4 = b[var1 * 2];
                    var4.d = var5 = true;
                    continue block4;
                }
                default: {
                    vdtt_jz.b[var1] = this.a(20, 25 + var1 * 18, Caption.zq[var1], var1);
                    vdtt_jz.b[4 + var1] = this.a(135, 25 + var1 * 18, Caption.zq[4 + var1], 4 + var1);
                }
            }
        }
        vdtt_jz.w();
    }

    @Override
    public final void b(int var1, Object var2) {
    }

    @Override
    public final void b(Graphics var1) {
        this.e(var1);
        vdtt_dd.a(vdtt_dd.d, var1, Caption.s, 20, 15, 0, -1);
        vdtt_dd.a(vdtt_dd.d, var1, Caption.sO, 20, 105, 0, -1);
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        switch (var1.b) {
            case 2001: {
                mConfig.gI().a(8, true);
                mConfig.gI().a(16, false);
                mConfig.gI().a(23, false);
                mConfig.gI().a(24, false);
                vdtt_jz.x();
                vdtt_jz.A();
            }
        }
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
        if (var1 < 8) {
            vdtt_ba.m[var1] = (byte)(vdtt_jz.b[var1].m ? var1 : -1);
        } else if (var1 == 8) {
            mConfig.gI().a(8, vdtt_jz.b[var1].m);
        } else if (var1 == 10) {
            mConfig.gI().a(24, vdtt_jz.b[var1].m);
        } else if (var1 == 12) {
            mConfig.gI().a(23, vdtt_jz.b[var1].m);
        } else if (var1 == 9) {
            mConfig.gI().a(16, vdtt_jz.b[var1].m);
        } else if (var1 == 11) {
            mConfig.gI().a(1, vdtt_jz.b[var1].m);
            SettingsTab.K().x();
            vdtt_aa.gI().c(vdtt_jz.b[var1].m);
        } else if (var1 == 13) {
            mConfig.gI().a(0, vdtt_jz.b[var1].m);
            SettingsTab.K().x();
            vdtt_aa.gI().b(vdtt_jz.b[var1].m);
        }
        vdtt_jz.z();
        vdtt_jz.A();
    }

    public static void w() {
        try {
            vdtt_jz.x();
            byte[] var0 = Binary.d("chanels");
            if (var0 != null && var0.length == vdtt_ba.m.length) {
                for (int var1 = 0; var1 < var0.length; ++var1) {
                    vdtt_ba.m[var1] = var0[var1];
                }
            }
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
        vdtt_jz.z();
    }

    private static void x() {
        a = new byte[]{0, 1, 6, 9, 3, 4, 5, 2};
        vdtt_ba.m = new byte[]{0, 1, 2, -1, -1, -1, -1, -1};
        vdtt_jz.z();
    }

    private static void z() {
        try {
            if (b != null) {
                boolean var1;
                vdtt_bb var0;
                for (int var2 = 0; var2 < vdtt_ba.m.length; ++var2) {
                    if (b[var2] == null) continue;
                    var0 = b[var2];
                    var0.m = var1 = vdtt_ba.m[var2] >= 0;
                }
                var0 = b[8];
                var0.m = var1 = mConfig.gI().a(8);
                var0 = b[10];
                var0.m = var1 = mConfig.gI().a(24);
                var0 = b[12];
                var0.m = var1 = mConfig.gI().a(23);
                var0 = b[9];
                var0.m = var1 = mConfig.gI().a(16);
                var0 = b[11];
                var0.m = var1 = mConfig.gI().a(1);
                var0 = b[13];
                var0.m = var1 = mConfig.gI().a(0);
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    private static void A() {
        Binary.a("chanels", vdtt_ba.m);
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
}

