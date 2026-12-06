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
import gro.AppListener;
import gro.Binary;
import gro.Caption;
import gro.Char;
import gro.DataCenter;
import gro.EntityPanel;
import gro.GameSrc;
import gro.IMessageHandler;
import gro.InputCanvas;
import gro.LoginPCScreen;
import gro.MainScreen;
import gro.Message;
import gro.SelectCharScreen;
import gro.Session;
import gro.SettingsTab;
import gro.Utlis;
import gro.vdtt_as;
import gro.vdtt_bb;
import gro.vdtt_cd;
import gro.vdtt_cs;
import gro.vdtt_go;
import gro.vdtt_gq;
import gro.vdtt_gs;
import gro.vdtt_gt;
import gro.vdtt_ja;
import gro.vdtt_jv;
import gro.vdtt_jy;
import gro.vdtt_kf;
import gro.vdtt_ko;
import gro.vdtt_kq;
import gro.vdtt_lx;
import gro.vdtt_mk;
import gro.vdtt_mq;
import gro.vdtt_ms;
import gro.vdtt_nj;
import gro.vdtt_w;

public final class Controller
implements IMessageHandler {
    public static Controller a;
    private vdtt_ko b = new vdtt_ko();
    private static boolean c;
    private long d;

    @Override
    public final void b() {
        if (c) {
            AppListener.gI();
            AppListener.i();
        }
        MainScreen var1 = DataCenter.gI().currentScreen;
        Session.gI().vecMessage.clear();
        if (var1 instanceof GameSrc) {
            vdtt_go.gI().b();
            vdtt_gq.gI().a();
            vdtt_gs.gI().b();
            vdtt_gt.gI().b();
        }
        if (!DataCenter.ak && !var1.b.contains(this.b)) {
            this.b.a(Caption.p, var1);
            var1.a(this.b);
        }
    }

    @Override
    public final void c() {
        if (c) {
            AppListener.gI();
            AppListener.i();
        }
        MainScreen var1 = DataCenter.gI().currentScreen;
        Session.gI().vecMessage.clear();
        if (var1 instanceof GameSrc) {
            vdtt_go.gI().b();
            vdtt_gq.gI().a();
            vdtt_gs.gI().b();
            vdtt_gt.gI().b();
        }
        GameSrc.gI().mapID = 0;
        if (!DataCenter.ak) {
            if (GameSrc.gI().bq != null) {
                GameSrc.gI().bq.vMember.clear();
            }
            if (DataCenter.gI().ay) {
                DataCenter.gI().ay = false;
                return;
            }
            if (Char.gI().idEntity > 0) {
                DataCenter.aD = 1;
                if (!(var1 instanceof LoginPCScreen) && !(var1 instanceof vdtt_cs)) {
                    DataCenter var2 = DataCenter.gI();
                    vdtt_cd var3 = LoginPCScreen.w();
                    var2.currentScreen = var3;
                    return;
                }
            } else if (!(var1 instanceof LoginPCScreen || var1 instanceof vdtt_cs || var1.b.contains(this.b))) {
                this.b.a(Caption.d, var1);
                var1.a(this.b);
            }
        }
    }

    @Override
    public final void a() {
        if (DataCenter.ak) {
            DataCenter.ak = false;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public final void a(Message var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 29[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static void b(Message var0) {
        try {
            switch (var0.cmd) {
                case -128: {
                    DataCenter.gI().f = true;
                    DataCenter.gI().currentScreen.a(Binary.a(var0.reader.read()));
                    break;
                }
                case -126: {
                    DataCenter.gI().currentScreen.a(4);
                }
                default: {
                    return;
                }
            }
        }
        catch (Exception var2) {
            Utlis.a(var2, "cons: " + var0.cmd);
        }
    }

    private static void c(Message var0) {
        try {
            switch (var0.cmd) {
                case -128: {
                    DataCenter.gI().aE = DataCenter.gI().server.id;
                    DataCenter.gI().aF = Char.gI().idEntity;
                    Char.gI();
                    int var1 = Char.gI().w();
                    try {
                        DataCenter.gI().aE = var0.readByte();
                        DataCenter.gI().aF = var0.readInt();
                        var0.reader.readUTF();
                        var1 = var0.readInt();
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    if (AppListener.gI().g == null) break;
                    AppListener.gI();
                    new StringBuilder().append(DataCenter.gI().aE);
                    new StringBuilder().append(DataCenter.gI().aF);
                    new StringBuilder().append(var1);
                }
            }
        }
        catch (Exception var4) {
            Utlis.a(var4, "cons: " + var0.cmd);
        }
    }

    private void d(Message var1) {
        try {
            System.out.println("msg: " + var1.cmd);
            switch (var1.cmd) {
                case -128: {
                    ((LoginPCScreen)DataCenter.gI().currentScreen).a(vdtt_lx.w().a, vdtt_lx.w().b, true);
                    return;
                }
                default: {
                    break;
                }
                case -126: {
                    vdtt_cd var2 = LoginPCScreen.v();
                    var2.b(1000);
                    DataCenter.gI().currentScreen = var2;
                    return;
                }
                case -124: {
                    ((LoginPCScreen)DataCenter.gI().currentScreen).a(vdtt_jv.w().a, vdtt_jv.w().b, true);
                    return;
                }
                case -123: {
                    DataCenter.gI().currentScreen.a(new vdtt_ja(var1.readUTF(), DataCenter.gI().currentScreen));
                    return;
                }
                case -122: {
                    Binary.b();
                    return;
                }
                case -121: {
                    AppListener.openExternal(var1.reader.readUTF());
                    return;
                }
                case -119: {
                    GameSrc.gI().c(var1);
                    return;
                }
                case -116: {
                    DataCenter.gI().c(var1.readBoolean());
                    return;
                }
                case -113: {
                    DataCenter.gI().currentScreen.h();
                    return;
                }
                case -109: {
                    if (DataCenter.gI().currentScreen.c instanceof vdtt_jy) {
                        boolean var8;
                        vdtt_bb var7 = ((vdtt_jy)DataCenter.gI().currentScreen.c).W;
                        var7.m = var8 = var1.readBoolean();
                        return;
                    }
                    break;
                }
                case -107: {
                    GameSrc.gI().ci = var1.readByte();
                    return;
                }
                case -105: {
                    GameSrc.gI().aR(var1);
                    return;
                }
                case -104: {
                    GameSrc.gI().aQ(var1);
                    return;
                }
                case -86: {
                    GameSrc.gI().ce(var1);
                    return;
                }
                case -85: {
                    Controller.e(var1);
                    return;
                }
                case -80: {
                    GameSrc.gI().bR = var1.readLong();
                    GameSrc.gI().bS = var1.readInt();
                    GameSrc.gI().bZ = var1.readBoolean();
                    try {
                        GameSrc.gI().cs = var1.readByte();
                    }
                    catch (Exception var7) {
                        // empty catch block
                    }
                    if (GameSrc.gI().getMapTemplate().type == 8 && GameSrc.gI().cs > 3) {
                        GameSrc.gI().a(true);
                        return;
                    }
                    break;
                }
                case -79: {
                    GameSrc.gI().ca = var1.readBoolean();
                    return;
                }
                case -78: {
                    Utlis.a = var1.readLong() - System.currentTimeMillis();
                    return;
                }
                case -77: {
                    GameSrc.gI().M();
                    return;
                }
                case -76: {
                    AppListener.gI();
                    AppListener.p();
                    return;
                }
                case -75: {
                    GameSrc.gI().bO(var1);
                    return;
                }
                case -73: {
                    GameSrc.gI();
                    GameSrc.af(var1);
                    return;
                }
                case -72: {
                    GameSrc.gI().bP(var1);
                    return;
                }
                case -70: {
                    GameSrc.gI();
                    GameSrc.bQ(var1);
                    return;
                }
                case -69: {
                    GameSrc.gI();
                    return;
                }
                case -67: {
                    Char.gI().az = var1.readByte();
                    vdtt_w var3 = GameSrc.gI().c;
                    if (var3 instanceof vdtt_jy) {
                        vdtt_jy var4 = (vdtt_jy)var3;
                        ((vdtt_jy)var3).as = null;
                        return;
                    }
                    break;
                }
                case -65: {
                    Char.gI().az2 = var1.readByte();
                    vdtt_w var3p = GameSrc.gI().c;
                    if (var3p instanceof vdtt_jy) {
                        ((vdtt_jy)var3p).as2 = null;
                        return;
                    }
                    break;
                }
                case -61: {
                    GameSrc.gI();
                    GameSrc.bR(var1);
                    return;
                }
                case -60: {
                    GameSrc.gI();
                    GameSrc.bS(var1);
                    return;
                }
                case -59: {
                    GameSrc.gI().bT(var1);
                    return;
                }
                case -58: {
                    GameSrc.gI().bp(var1);
                    return;
                }
                case -57: {
                    if (DataCenter.gI().currentScreen.c instanceof vdtt_ms) {
                        ((vdtt_ms)DataCenter.gI().currentScreen.c).b(var1);
                        return;
                    }
                    break;
                }
                case -56: {
                    GameSrc.gI().bU(var1);
                    return;
                }
                case -55: {
                    if (DataCenter.gI().currentScreen.c instanceof vdtt_mk) {
                        ((vdtt_mk)DataCenter.gI().currentScreen.c).b(var1);
                        return;
                    }
                    break;
                }
                case -47: {
                    GameSrc.gI().ch(var1);
                    return;
                }
                case -46: {
                    GameSrc.gI().bX(var1);
                    return;
                }
                case -45: {
                    GameSrc.gI().cd(var1);
                    return;
                }
                case -44: {
                    GameSrc.gI().cf(var1);
                    return;
                }
                case -43: {
                    GameSrc.gI().A(var1);
                    return;
                }
                case -42: {
                    GameSrc.gI().bY(var1);
                    return;
                }
                case -41: {
                    GameSrc.gI().cc(var1);
                    return;
                }
                case -40: {
                    GameSrc.gI().bZ(var1);
                    return;
                }
                case -39: {
                    GameSrc.gI().s(var1);
                    return;
                }
                case -37: {
                    Char.gI().c(var1.readShort(), var1.readShort());
                    return;
                }
                case -36: {
                    GameSrc.gI().timeChatColor = var1.readInt();
                    if (Utlis.c() > GameSrc.gI().timeChatColor) {
                        GameSrc.gI().cJ = -1;
                        GameSrc.gI().cK = "";
                        return;
                    }
                    break;
                }
                case -35: {
                    GameSrc.gI();
                    GameSrc.cb(var1);
                    return;
                }
                case -33: {
                    GameSrc.gI().ca(var1);
                    return;
                }
                case -31: {
                    DataCenter.gI().aP = true;
                    return;
                }
                case -30: {
                    vdtt_as.a(var1.readBoolean(), var1.reader.readUTF());
                    return;
                }
                case -29: {
                    GameSrc.gI().cj(var1);
                    return;
                }
                case -28: {
                    GameSrc.gI().ci(var1);
                    return;
                }
                case -27: {
                    GameSrc.gI().timeCayTao = var1.readInt();
                    return;
                }
                case -26: {
                    GameSrc.gI().capCayTao = var1.readByte();
                    return;
                }
                case -25: {
                    GameSrc.gI().w(var1);
                    return;
                }
                case -24: {
                    GameSrc.gI().cW = var1.readInt();
                    GameSrc.gI().cX = var1.readInt();
                    return;
                }
                case -22: {
                    GameSrc.gI().k(var1);
                    return;
                }
                case -21: {
                    GameSrc.gI().ck(var1);
                    return;
                }
                case -19: {
                    GameSrc.gI().aj(var1);
                    return;
                }
                case -17: {
                    GameSrc.gI().dk = var1.readLong();
                    GameSrc.gI().ab();
                    return;
                }
                case -16: {
                    GameSrc.gI().cl(var1);
                    return;
                }
                case -14: {
                    GameSrc.gI().f(var1);
                    return;
                }
                case -13: {
                    GameSrc.gI().e(var1);
                    return;
                }
                case -10: {
                    if (GameSrc.gI().c instanceof vdtt_kf) {
                        GameSrc.gI().a(new vdtt_mq(GameSrc.gI()));
                        return;
                    }
                    break;
                }
                case -8: {
                    AppListener.gI();
                    AppListener.i();
                    return;
                }
                case -6: {
                    GameSrc.gI().dj = var1.readByte();
                    return;
                }
                case -5: {
                    GameSrc.gI().aT(var1);
                    return;
                }
                case -2: {
                    GameSrc.gI().aS(var1);
                    return;
                }
                case -1: {
                    if (System.currentTimeMillis() - this.d < 2000L) {
                        return;
                    }
                    this.d = System.currentTimeMillis();
                    DataCenter.gI().currentScreen.c(Caption.wc, -2560);
                    return;
                }
                case 0: {
                    if (System.currentTimeMillis() - this.d < 2000L) {
                        return;
                    }
                    this.d = System.currentTimeMillis();
                    DataCenter.gI().currentScreen.c(Utlis.a(Caption.wd, (long)var1.readUnsignedShort()), -1);
                    return;
                }
                case 1: {
                    if (System.currentTimeMillis() - this.d < 2000L) {
                        return;
                    }
                    this.d = System.currentTimeMillis();
                    GameSrc.gI().cm(var1);
                    return;
                }
                case 2: {
                    if (System.currentTimeMillis() - this.d < 2000L) {
                        return;
                    }
                    this.d = System.currentTimeMillis();
                    GameSrc.gI();
                    GameSrc.cn(var1);
                    return;
                }
                case 3: {
                    GameSrc.gI().aC(var1);
                    return;
                }
                case 4: {
                    GameSrc.gI().co(var1);
                    return;
                }
                case 6: {
                    GameSrc.gI().cp(var1);
                    return;
                }
                case 7: {
                    GameSrc.gI().cq(var1);
                    return;
                }
                case 9: {
                    GameSrc.gI().cr(var1);
                    return;
                }
                case 16: {
                    DataCenter.gI();
                    MainScreen.a(var1.reader.readUTF(), var1.reader.read(), var1.cmd);
                    return;
                }
                case 17: {
                    GameSrc.gI().ag();
                    return;
                }
                case 19: {
                    GameSrc.gI().cs(var1);
                    break;
                }
                case 20: {
                    GameSrc.gI();
                    GameSrc.ct(var1);
                    return;
                }
                case 22: {
                    GameSrc.gI();
                    GameSrc.h(var1);
                    return;
                }
                case 23: {
                    GameSrc.gI().cu(var1);
                    return;
                }
                case 25: {
                    Char.gI().bH = var1.readShort();
                    return;
                }
            }
        }
        catch (Exception var6) {
            Utlis.a(var6, "cons: " + var1.cmd);
        }
    }

    private static void e(Message var0) {
        try {
            short var1 = var0.readShort();
            int var2 = var0.readInt();
            vdtt_w var3 = DataCenter.gI().currentScreen.c;
            if (var3 instanceof vdtt_kq) {
                vdtt_kq var4 = (vdtt_kq)var3;
                var4.b((int)var1, var2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void f(Message var1) {
        try {
            switch (var1.cmd) {
                case -128: {
                    if (vdtt_nj.d != null) {
                        vdtt_nj.d.close();
                        vdtt_nj.d = null;
                    }
                    Controller.g(var1);
                    DataCenter.ak = false;
                    return;
                }
                case -127: {
                    GameSrc var3 = GameSrc.gI();
                    Object var2 = null;
                    var3.da = null;
                    vdtt_cd.d.clear();
                    Char.gI().c(var1);
                    GameSrc.gI().A();
                    SettingsTab.L();
                    InputCanvas.a = System.currentTimeMillis();
                    return;
                }
                case -126: {
                    AppListener.openExternal(var1.readUTF());
                    if (!AppListener.isIOS()) {
                        AppListener.i();
                    }
                    return;
                }
                default: {
                    break;
                }
                case -124: {
                    Controller.a(var1.readUTF());
                    break;
                }
                case -119: {
                    DataCenter.gI().aE = DataCenter.gI().server.id;
                    DataCenter.gI().aF = Char.gI().idEntity;
                    Char.gI();
                    int var4 = Char.gI().w();
                    try {
                        DataCenter.gI().aE = var1.readInt();
                        DataCenter.gI().aF = var1.readInt();
                        var1.reader.readUTF();
                        var4 = var1.readInt();
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    if (AppListener.gI().g != null) {
                        AppListener.gI();
                        new StringBuilder().append(DataCenter.gI().aE);
                        new StringBuilder().append(DataCenter.gI().server.name);
                        new StringBuilder().append(DataCenter.gI().aF);
                        new StringBuilder().append(var4);
                    }
                    if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                        String var2;
                        AppListener var5 = AppListener.gI();
                        var5.k = var2 = LoginPCScreen.y().I.i();
                        var5 = AppListener.gI();
                        var5.l = var2 = LoginPCScreen.y().J.i();
                        return;
                    }
                    break;
                }
                case -117: {
                    DataCenter.ak = true;
                    return;
                }
                case -116: {
                    EntityPanel.a(var1);
                    return;
                }
                case -115: {
                    if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                        AppListener.gI();
                        AppListener.i();
                        return;
                    }
                    break;
                }
                case -114: {
                    if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                        c = true;
                        return;
                    }
                    break;
                }
                case -113: {
                    DataCenter.gI().readArrDataGame2(var1);
                    return;
                }
                case -112: {
                    GameSrc.gI().bQ = var1.readByte();
                    GameSrc.gI().z();
                    DataCenter.gI().aQ = false;
                    return;
                }
                case -111: {
                    Caption.loadFormReader(var1.reader);
                    break;
                }
            }
        }
        catch (Exception var7) {
            Utlis.a(var7, "cons: " + var1.cmd);
        }
    }

    private static void a(String var0) {
        if (DataCenter.gI().currentScreen instanceof LoginPCScreen) {
            ((LoginPCScreen)DataCenter.gI().currentScreen).d(var0);
        }
    }

    private static void g(Message var0) {
        try {
            SelectCharScreen var1 = new SelectCharScreen();
            var1.b(var0);
            DataCenter.gI().currentScreen = var1;
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
    }
}

