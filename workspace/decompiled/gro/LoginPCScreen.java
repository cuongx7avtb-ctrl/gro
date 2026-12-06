/*
 * Decompiled with CFR 0.152.
 */
package gro;

import core.listener.LoginCallback;
import gro.AppListener;
import gro.Binary;
import gro.Caption;
import gro.Char;
import gro.DataCenter;
import gro.EntityPanel;
import gro.Graphics;
import gro.Message;
import gro.Reader;
import gro.Server;
import gro.Session;
import gro.SettingsTab;
import gro.Utlis;
import gro.Writer;
import gro.vdtt_aa;
import gro.vdtt_ay;
import gro.vdtt_by;
import gro.vdtt_cd;
import gro.vdtt_cp;
import gro.vdtt_cq;
import gro.vdtt_cr;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_hm;
import gro.vdtt_jc;
import gro.vdtt_jv;
import gro.vdtt_lb;
import gro.vdtt_lc;
import gro.vdtt_lm;
import gro.vdtt_ln;
import gro.vdtt_mc;
import gro.vdtt_x;
import gro.vdtt_y;
import java.io.IOException;
import java.util.Vector;

public final class LoginPCScreen
extends vdtt_cd
implements LoginCallback {
    public vdtt_cr I;
    public vdtt_by J;
    private vdtt_ay L;
    private vdtt_ay M;
    private int N;
    private int O;
    private int P = 0;
    private int Q;
    private int R;
    Vector K;
    private Vector S;
    private static LoginPCScreen T;
    private long U;
    private vdtt_cq V;
    private int W;
    private int X;
    private vdtt_ay Y;
    private vdtt_ay Z;
    private int aa;
    private boolean ab;
    private static String[] ac;

    public static vdtt_cd v() {
        if (Session.gI().isConnected()) {
            Session.gI().close();
        }
        return LoginPCScreen.w();
    }

    public static vdtt_cd w() {
        try {
            return new LoginPCScreen();
        }
        catch (IOException e) {
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    LoginPCScreen() throws IOException {
        try {
            int var1;
            T = this;
            this.N = this.width / 2;
            this.O = this.height / 2;
            this.Q = this.N - 60;
            this.R = this.O - 20;
            if (DataCenter.gI().o <= 240) {
                this.aa = -10;
            }
            this.R += this.aa;
            this.I = new vdtt_cr(this, this.Q, this.O - 27 + 25 + this.aa, 122, Caption.ye[1], this, -11, 0);
            this.a(this.I);
            this.I.l = var1 = 50;
            this.J = this.a(this.Q, this.O - 27 + 50 + this.aa, 122, Caption.yf[1], this, 1);
            this.J.l = var1 = 50;
            LoginPCScreen var2 = this;
            this.K = new Vector();
            try (Reader var3 = null;){
                var3 = Binary.a("arr_acc");
                if (var3 != null) {
                    int var4 = var3.dis.readShort();
                    for (int var5 = 0; var5 < var4; ++var5) {
                        String[] stringArray = new String[2];
                        String[] var6 = stringArray;
                        stringArray[0] = Utlis.e(var3.readUTF());
                        var6[1] = Utlis.e(var3.readUTF());
                        var2.K.add(var6);
                    }
                }
            }
            if (ac != null || this.K.size() > 0) {
                this.a(this.I.cx + this.I.width + 2, this.I.cy + 3, "", this, 1013, 12);
            }
            String var14 = null;
            if (ac != null && ac.length > 0 && !Utlis.j(ac[0])) {
                var14 = ac[0];
            } else if (this.K.size() > 0) {
                var14 = ((String[])this.K.lastElement())[0];
            }
            if (var14 != null && this.I.i().trim().length() == 0) {
                this.I.a(var14);
            }
            if (!Utlis.j(AppListener.gI().k) && !Utlis.j(AppListener.gI().l)) {
                String var13;
                this.I.a(AppListener.gI().k);
                this.J.a(AppListener.gI().l);
                AppListener var12 = AppListener.gI();
                var12.k = var13 = "";
                var12 = AppListener.gI();
                var12.l = var13 = "";
            }
            this.Y = this.a(this.I.cx + 10, this.O - 25 + 80 + this.aa, Caption.aa, this, 1001, 7);
            this.Y.setSize(90, this.Y.height);
            this.Y.setXY(this.I.cx + this.I.width / 2 - this.Y.width / 2, this.Y.cy);
            this.L = this.a(this.Q, this.O - 25 - 2 + this.aa, "", this, 1004, -10);
            this.L.setSize(this.L.width + 20, this.L.height);
            this.M = this.a(this.L.cx + this.L.width + 2, this.O - 25 + 1 + this.aa, "", this, 1004, 12);
            this.Z = this.a(this.I.cx + 26, this.Y.cy + 25, Caption.qc, this, 2002, -29);
            this.Z.setSize(90, this.Z.height);
            this.Z.setXY(this.I.cx + this.I.width / 2 - this.Z.width / 2, this.Z.cy);
            this.a(this.width - Utlis.n(40 + AppListener.gI().m / 2), this.height - Utlis.n(30), Caption.Aw[1], this, 1011, 681);
            this.a(this.width - Utlis.n(40 + AppListener.gI().m / 2), this.height - Utlis.n(60), Caption.Aw[2], this, 1007, 680);
            DataCenter.gI().i();
            this.B();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(String[] var1) {
        if (var1 == null) {
            this.I.a("");
            this.J.a("");
        } else {
            if (this.K.remove(var1)) {
                this.K.add(var1);
            }
            this.I.a(var1[0]);
            this.J.a(var1[1]);
        }
    }

    public final String[] x() {
        if (ac != null) {
            return ac;
        }
        ac = !Utlis.j(AppListener.gI().k) && !Utlis.j(AppListener.gI().l) ? new String[]{AppListener.gI().k, AppListener.gI().l} : (!this.K.isEmpty() ? (String[])this.K.lastElement() : new String[]{this.I.i().trim(), this.J.i().trim()});
        return ac;
    }

    public static LoginPCScreen y() {
        return T;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void a_() {
        String var2;
        super.a_();
        if (this.X > 0) {
            --this.X;
            if (this.X == 0) {
                this.B();
            }
        }
        vdtt_ay var1 = this.L;
        var1.l = var2 = DataCenter.gI().server.b();
        long var3 = System.currentTimeMillis();
        if (!DataCenter.gI().aP && !DataCenter.gI().f) {
            if (this.V != null) {
                if (var3 - this.U > 5000L) {
                    this.U = var3;
                    Char.gI().name = this.V.c;
                    DataCenter.aD = 1;
                    SettingsTab.d = this.V.d;
                    SettingsTab.M = this.V.e;
                    SettingsTab.N = this.V.f;
                    this.I.a(this.V.a);
                    this.J.a(this.V.b);
                    this.A();
                    this.b(Caption.sk);
                    ++this.W;
                    if (this.W > 10) {
                        this.V = null;
                        return;
                    }
                }
            } else if (DataCenter.aD > 0) {
                if (var3 - this.U > 15000L) {
                    this.U = var3;
                    this.A();
                    return;
                }
                if (((var3 - this.U) / 1000L + 2L) % 5L == 0L) {
                    this.a(Caption.qw, (int)(16L - (var3 - this.U) / 1000L));
                }
            }
        }
    }

    @Override
    public final void k() {
        this.a(Caption.jB, 2002, (vdtt_x)this);
    }

    @Override
    public final void c() {
    }

    @Override
    public final void b(Graphics var1) {
        if (AppListener.gI().f > 0) {
            --AppListener.gI().f;
            if (AppListener.gI().f == 0) {
                DataCenter.gI().g();
                return;
            }
        }
        super.b(var1);
        var1.a(this.cx, this.cy);
        LoginPCScreen.b(var1, this.I.cx + this.I.width / 2 - 15, this.O - 45 + this.aa / 2);
        if (DataCenter.aj && !AppListener.g()) {
            this.L.b(true);
            this.M.b(true);
        } else {
            vdtt_dd.b(vdtt_dd.e, var1, Caption.yf[2], this.I.cx - 10, this.R + vdtt_dd.a(vdtt_dd.e) / 2 - 3, 1, -6488, -10275328);
        }
        vdtt_dd.b(vdtt_dd.e, var1, Caption.ye[0], this.I.cx - 10, this.R + vdtt_dd.a(vdtt_dd.e) / 2 - 3 + 25, 1, -6488, -10275328);
        vdtt_dd.b(vdtt_dd.e, var1, Caption.yf[0], this.I.cx - 10, this.R + 25 + vdtt_dd.a(vdtt_dd.e) / 2 - 3 + 25, 1, -6488, -10275328);
        if (!DataCenter.k()) {
            vdtt_dd.a(var1, Caption.fL + Utlis.e(DataCenter.gI().ver2), this.width - 8 - AppListener.gI().m / 2, 8, 1, -1);
        }
        if (this.P == 2) {
            for (int var2 = 0; var2 < this.S.size(); ++var2) {
                vdtt_ay var3 = (vdtt_ay)this.S.elementAt(var2);
                if (var3.d()) {
                    vdtt_dd.b(vdtt_dd.d, var1, Caption.zy[var2], var3.cx - 4, var3.cy + 9, 1, -6488, -10275328);
                    continue;
                }
                vdtt_dd.b(vdtt_dd.d, var1, Caption.zy[var2], var3.cx - 5, var3.cy + 8, 1, -6488, -10275328);
            }
        }
        vdtt_aa.gI().a(-1);
        if (EntityPanel.z) {
            vdtt_dd.a(vdtt_dd.e, var1, Caption.uM, DataCenter.gI().n / 2, DataCenter.gI().o - Utlis.n(45), 2, -2560, 2, 1);
        }
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        var1.add(new vdtt_hi(2000, 0, 0, this.width, this.height, null, this));
        return var1;
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
        if (var1 != 1010) {
            this.P = -1;
        }
        switch (var1) {
            case 1001: {
                String var4 = this.I.i().trim().toLowerCase();
                String var5 = this.J.i().trim();
                this.a(var4, var5, true);
                this.ab = false;
                DataCenter.gI().aP = false;
                this.A();
                return;
            }
            case 1002: {
                short[] var6 = DataCenter.aj ? new short[]{1, 2} : new short[]{1, 2, 3, 4};
                String[] var7 = new String[var6.length];
                for (int var8 = 0; var8 < var7.length; ++var8) {
                    var7[var8] = Caption.Ai[var6[var8]];
                }
                this.a(new vdtt_ln(this, new vdtt_hm(0, var6, var7), 0));
                return;
            }
            case 1004: {
                this.a(new vdtt_mc(DataCenter.gI().server, this, 1005));
                return;
            }
            case 1005: {
                if (Session.gI().isConnected()) {
                    DataCenter.gI().ay = true;
                    Session.gI().close();
                }
                DataCenter.gI().a((Server)var2);
                return;
            }
            case 1006: {
                this.a(new vdtt_jv(this));
                return;
            }
            case 1007: {
                this.a(new vdtt_lm(this));
                return;
            }
            case 1008: {
                this.a(new vdtt_lc(this));
                return;
            }
            case 1009: {
                try {
                    Message.c((byte)-121).k();
                    break;
                }
                catch (Exception var9) {
                    Utlis.a(var9);
                    return;
                }
            }
            case 1010: {
                if (this.P > 0) {
                    this.P = -1;
                    return;
                }
                this.P = 1;
                return;
            }
            case 1011: {
                DataCenter.gI().currentScreen.a(Caption.cs, 2001, (vdtt_x)this);
                return;
            }
            case 1012: {
                this.a(new vdtt_lb(this));
                return;
            }
            case 1013: {
                this.a(new vdtt_jc(this.K, this, 1014, this.I.i()));
                return;
            }
            case 1014: {
                this.a((String[])var2);
                return;
            }
            case 2002: {
                AppListener.openExternal("https://goirongonline.duckdns.org/");
                break;
            }
            case 9001: {
                Utlis.g();
                AppListener.gI().g.a(this);
                return;
            }
        }
    }

    @Override
    public final void b(int var1, Object var2) {
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        switch (var1.b) {
            case 2000: {
                this.P = -1;
                return;
            }
            case 2001: {
                Binary.b();
                return;
            }
            case 2002: {
                AppListener.gI();
                AppListener.i();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B() {
        if (DataCenter.gI().aP != false) return;
        var1 = null;
        var1 = Binary.a("arr_reset");
        if (var1 == null) {
            if (var1 == null) return;
            var1.close();
            return;
        }
        {
            catch (Exception var14) {
                Utlis.a(var14);
                return;
            }
            catch (Throwable var7_11) {
                throw var7_11;
            }
            {
                var2 = new vdtt_cq(this, null);
                new vdtt_cq(this, null).a = Utlis.e(var1.readUTF());
                var2.b = Utlis.e(var1.readUTF());
                var2.c = Utlis.e(var1.readUTF());
                var2.g = var1.readUTF();
                var2.h = var1.dis.readShort();
                var2.d = var1.dis.readInt();
                var2.e = var1.dis.readInt();
                var2.f = var1.dis.readInt();
                var3 = var1.dis.readShort();
                this.ab = false;
                if (var3 != 0) ** GOTO lbl-1000
                Binary.k("arr_reset" + vdtt_y.a());
                this.V = var2;
                try {
                    if (var1.dis.readShort() > 0) {
                        var16 = new Server();
                        new Server().ipServer = var2.g;
                        var16.portServer = var2.h;
                        var16.name = var1.readUTF();
                        DataCenter.gI().a(var16);
                        if (var1 == null) return;
                        var1.close();
                        return;
                    }
                }
                catch (Exception var16) {
                    // empty catch block
                }
            }
            try {
                for (var4 = 0; var4 < DataCenter.gI().arrayServer.length; ++var4) {
                    for (var5 = 0; var5 < DataCenter.gI().arrayServer[var4].server.length; ++var5) {
                        var6 = DataCenter.gI().arrayServer[var4].server[var5];
                        if (!var6.ipServer.toLowerCase().equals(var2.g.toLowerCase()) || var6.portServer != var2.h) continue;
                        DataCenter.gI().a(var6);
                        if (var1 == null) return;
                        var1.close();
                        return;
                    }
                }
            }
            catch (Exception var13) {}
            if (var1 == null) return;
            var1.close();
            return;
            if (var1 == null) return;
            var1.close();
            return;
        }
lbl-1000:
        // 1 sources

        {
            this.X = 20;
            return;
        }
    }

    public final void a(String var1, String var2, boolean var3) {
        try {
            if (var1.length() > 0 && var2.length() > 0) {
                var3 = false;
                for (int var4 = 0; var4 < this.K.size(); ++var4) {
                    String[] var5 = (String[])this.K.elementAt(var4);
                    if (!var5[0].equals(var1)) continue;
                    this.K.removeElementAt(var4);
                    var5[0] = var1;
                    var5[1] = var2;
                    this.K.add(var5);
                    ac = var5;
                    var3 = true;
                    break;
                }
                if (!var3) {
                    ac = new String[]{var1, var2};
                    this.K.add(ac);
                }
            }
        }
        catch (Exception var6) {
            Utlis.a(var6);
        }
        this.C();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void C() {
        Writer var1;
        block8: {
            var1 = null;
            boolean var2 = false;
            try {
                var2 = true;
                var1 = new Writer();
                var1.writeShort(this.K.size());
                for (int var3 = 0; var3 < this.K.size(); ++var3) {
                    String[] var4 = (String[])this.K.elementAt(var3);
                    var1.writeUTF(Utlis.d(var4[0]));
                    var1.writeUTF(Utlis.d(var4[1]));
                }
                var1.close("arr_acc");
                var2 = false;
                break block8;
            }
            catch (Exception var8) {
                Utlis.a(var8);
                var2 = false;
            }
            finally {
                if (var2 && var1 != null) {
                    var1.close();
                }
            }
            if (var1 != null) {
                var1.close();
                return;
            }
            return;
        }
        var1.close();
    }

    public static void z() {
    }

    public final void A() {
        if (this.I.i().trim().length() == 0) {
            boolean var1;
            this.I.b = var1 = true;
            DataCenter.gI().currentScreen.c(Caption.vp, -1);
        } else if (this.J.i().trim().length() == 0) {
            boolean var1;
            this.J.b = var1 = true;
            DataCenter.gI().currentScreen.c(Caption.vp, -1);
        } else {
            this.i();
            new Thread(new vdtt_cp(this)).start();
        }
    }

    public final void d(String var1) {
        this.I.a(var1);
        Utlis.a(1000L);
        this.J.a("");
    }

    @Override
    public final void a(String var1, String var2, String var3) {
        AppListener.gI().i = var3;
        DataCenter var4 = DataCenter.gI();
        vdtt_cd var5 = LoginPCScreen.w();
        var4.currentScreen = var5;
    }

    @Override
    public final void a(String var1) {
    }

    static vdtt_cr a(LoginPCScreen var0) {
        return var0.I;
    }

    static vdtt_by b(LoginPCScreen var0) {
        return var0.J;
    }

    static boolean c(LoginPCScreen var0) {
        return var0.ab;
    }
}

