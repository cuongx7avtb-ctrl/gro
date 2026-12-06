/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Application$ApplicationType
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.InputProcessor
 */
package gro;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import gro.Binary;
import gro.Canvas;
import gro.DataCenter;
import gro.GameSrc;
import gro.LoginPCScreen;
import gro.PointHelper;
import gro.SelectCharScreen;
import gro.Utlis;
import gro.vdtt_aa;
import gro.vdtt_ak;
import gro.vdtt_bg;
import gro.vdtt_bh;
import gro.vdtt_by;
import gro.vdtt_dd;
import gro.vdtt_gf;
import gro.vdtt_hi;
import gro.vdtt_hp;
import gro.vdtt_k;
import gro.vdtt_kb;
import gro.vdtt_kv;
import gro.vdtt_w;
import gro.vdtt_y;
import java.util.Hashtable;
import java.util.Vector;
import vn.system.DialogText;

public final class mInputProcessor
implements InputProcessor {
    private static Hashtable c = new Hashtable();
    private static Hashtable d = new Hashtable();
    Canvas canvas;
    int lastMouse;
    private int e;
    private int f;

    public static void a() {
        c.clear();
        c.put(61, -15);
        c.put(66, -16);
        c.put(67, 8);
        c.put(62, 32);
        c.put(3, 3);
        c.put(132, 132);
        mInputProcessor.a(Binary.a());
        d.put(8, 8);
        d.put(22, 22);
        d.put(127, 127);
        for (int var0 = 0; var0 < vdtt_dd.m.length(); ++var0) {
            char var1 = vdtt_dd.m.charAt(var0);
            d.put(Integer.valueOf(var1), Integer.valueOf(var1));
        }
    }

    public mInputProcessor(Canvas var1, int var2, int var3) {
        this.canvas = var1;
        this.e = 0;
        this.f = 0;
        Gdx.input.setCatchBackKey(true);
    }

    public static void a(short[] var0) {
        c.put(Integer.valueOf(var0[0]), -1);
        c.put(Integer.valueOf(var0[1]), -2);
        c.put(Integer.valueOf(var0[2]), -3);
        c.put(Integer.valueOf(var0[3]), -4);
        c.put(Integer.valueOf(var0[4]), 15);
        c.put(Integer.valueOf(var0[5]), 16);
        c.put(Integer.valueOf(var0[6]), 17);
        c.put(Integer.valueOf(var0[7]), 18);
        c.put(Integer.valueOf(var0[8]), 19);
        c.put(Integer.valueOf(var0[9]), 20);
        c.put(Integer.valueOf(var0[10]), 21);
        c.put(Integer.valueOf(var0[11]), 22);
        c.put(Integer.valueOf(var0[12]), 23);
        c.put(Integer.valueOf(var0[13]), 24);
    }

    public final boolean keyDown(int var1) {
        if ((var1 != 4 || Gdx.app.getType() == Application.ApplicationType.Android) && var1 != 67) {
            switch (var1) {
                case 4: 
                case 131: {
                    if (DialogText.a(false)) {
                        return false;
                    }
                    vdtt_w var2 = DataCenter.gI().currentScreen.c;
                    if (var2 == null) break;
                    if (var2 instanceof vdtt_bg || var2 instanceof vdtt_bh || var2 instanceof vdtt_kv) {
                        return false;
                    }
                    if (var2.k != null) {
                        var2.b(var2.k);
                        vdtt_aa.gI().x();
                        return true;
                    }
                    if (var2.f.size() <= 0) break;
                    if (var2 instanceof vdtt_gf) {
                        ((vdtt_gf)var2).w();
                        return true;
                    }
                    if (var2 instanceof vdtt_ak) {
                        ((vdtt_ak)var2).k();
                        return true;
                    }
                    DataCenter.gI().currentScreen.k();
                    break;
                }
                case 61: {
                    boolean var3;
                    int var12;
                    vdtt_w var2;
                    if (vdtt_y.a != null) {
                        vdtt_y.a.k();
                    }
                    if ((var2 = DataCenter.gI().currentScreen.c) == null) break;
                    Vector<vdtt_by> var10 = new Vector<vdtt_by>();
                    vdtt_by var11 = null;
                    for (var12 = 0; var12 < var2.f.size(); ++var12) {
                        vdtt_k var7 = (vdtt_k)var2.f.elementAt(var12);
                        if (!(var7 instanceof vdtt_by)) continue;
                        vdtt_by var8 = (vdtt_by)var7;
                        var10.add(var8);
                        if (!var8.b) continue;
                        var11 = var8;
                    }
                    if (var10.size() <= 1) break;
                    var12 = 0;
                    if (var11 != null) {
                        var11.b = var3 = false;
                        var12 = var10.indexOf(var11);
                        if (++var12 >= var10.size()) {
                            var12 = 0;
                        }
                    }
                    vdtt_by var13 = (vdtt_by)var10.get(var12);
                    var13.b = var3 = true;
                    ((vdtt_by)var10.get(var12)).a(new vdtt_hi(-1001, 0, 0, 0, 0, new vdtt_hp(0, 0, 0, 0, 0, 0, 0), var2), 0, 0);
                    break;
                }
                case 66: {
                    vdtt_w var2;
                    if (DialogText.a(true)) {
                        return false;
                    }
                    if (vdtt_y.a != null) {
                        vdtt_y.a.k();
                    }
                    if ((var2 = DataCenter.gI().currentScreen.c) == null) break;
                    if (!(var2 instanceof vdtt_kb) && !(var2 instanceof GameSrc)) {
                        if (var2 instanceof LoginPCScreen) {
                            boolean var3;
                            LoginPCScreen var9 = (LoginPCScreen)var2;
                            if (var9.I.b) {
                                if (var9.J.i().length() <= 0) {
                                    boolean var32;
                                    var9.I.b = var32 = false;
                                    var9.J.b = var32 = true;
                                    break;
                                }
                                if (var9.I.i().length() != 0) {
                                    var9.A();
                                    break;
                                }
                            } else if (var9.I.i().length() > 0) {
                                if (var9.J.i().length() == 0) {
                                    boolean var33;
                                    var9.I.b = var33 = false;
                                    var9.J.b = var33 = true;
                                    break;
                                }
                                var9.A();
                                break;
                            }
                            var9.I.b = var3 = true;
                            var9.J.b = var3 = false;
                            break;
                        }
                        if (!(var2 instanceof SelectCharScreen)) break;
                        ((SelectCharScreen)var2).v();
                        break;
                    }
                    for (int var4 = 0; var4 < var2.f.size(); ++var4) {
                        vdtt_k var5 = (vdtt_k)var2.f.elementAt(var4);
                        if (!(var5 instanceof vdtt_by)) continue;
                        vdtt_by var6 = (vdtt_by)var5;
                        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                            boolean var3;
                            var6.b = var3 = false;
                            if (GameSrc.gI().aQ != null && GameSrc.gI().aQ.equals(var6)) {
                                var6.setXY(-200, -200);
                                var6.b(true);
                            }
                        }
                        if (!var6.T) continue;
                        GameSrc.gI().a(var6);
                        for (var1 = 0; var1 < DataCenter.gI().currentScreen.f.size(); ++var1) {
                            ((vdtt_k)DataCenter.gI().currentScreen.f.elementAt((int)var1)).b = false;
                        }
                        return true;
                    }
                    break;
                }
            }
            this.canvas.keyDown(mInputProcessor.c(var1));
            return true;
        }
        return false;
    }

    public final boolean keyUp(int var1) {
        this.canvas.keyUp(mInputProcessor.c(var1));
        return false;
    }

    public final boolean keyTyped(char var1) {
        if (d.get(var1) != null) {
            this.canvas.keyTyped(var1);
        }
        return false;
    }

    private int a(int var1) {
        return (var1 + this.e) / DataCenter.gI().p;
    }

    private int b(int var1) {
        return (var1 + this.f) / DataCenter.gI().p;
    }

    public final boolean touchDown(int n, int n2, int n3, int n4) {
        this.lastMouse = n3;
        if (DataCenter.gI().pointHelper != null && DataCenter.gI().pointHelper.a()) {
            PointHelper pointHelper = DataCenter.gI().pointHelper;
            if (Utlis.a(pointHelper.c, pointHelper.d, pointHelper.c + 50, pointHelper.d + 50, n / DataCenter.gI().r + 25, n2 / DataCenter.gI().r + 25)) {
                pointHelper.f = false;
            } else if (pointHelper.a()) {
                pointHelper.f = true;
                pointHelper.g = pointHelper.a;
                pointHelper.e = 2;
                pointHelper.h = 0.0f;
            }
        }
        this.canvas.touchDown(this.a(n), this.b(n2));
        return true;
    }

    public final boolean touchUp(int var1, int var2, int var3, int var4) {
        if (this.lastMouse != var3) {
            return false;
        }
        this.canvas.touchUp(this.a(var1), this.b(var2));
        return true;
    }

    public boolean touchCancelled(int var1, int var2, int var3, int var4) {
        return false;
    }

    public final boolean touchDragged(int var1, int var2, int var3) {
        if (this.lastMouse != var3) {
            return false;
        }
        this.canvas.touchDragged(this.a(var1), this.b(var2));
        return true;
    }

    public final boolean mouseMoved(int var1, int var2) {
        return false;
    }

    public boolean scrolled(float var1, float var2) {
        return false;
    }

    public final boolean scrolled(int var1) {
        return false;
    }

    private static int c(int var0) {
        Integer var1 = (Integer)c.get(var0);
        return var1 == null ? Integer.MIN_VALUE : var1;
    }

    static {
        mInputProcessor.a();
    }
}

