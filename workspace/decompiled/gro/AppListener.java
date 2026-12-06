/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Application$ApplicationType
 *  com.badlogic.gdx.Game
 *  com.badlogic.gdx.Gdx
 */
package gro;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import core.listener.AppEventListener;
import core.listener.SDKEventListener;
import gro.Caption;
import gro.Controller;
import gro.DataCenter;
import gro.GameSrc;
import gro.InputCanvas;
import gro.MoveSmart;
import gro.Session;
import gro.Utlis;
import gro.vdtt_aa;
import gro.vdtt_c;
import gro.vdtt_d;
import gro.vdtt_e;
import gro.vdtt_f;
import gro.vdtt_x;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Date;
import java.util.Hashtable;
import java.util.Vector;
import vn.system.DialogText;

public class AppListener
extends Game {
    public InputCanvas inputcanvas;
    public static String b = new vdtt_c().toString();
    public static String c = "e9cc855dfdabaad44a69d3fa1f4837df";
    public static String d = "dbd8264c2628b783c4cd6c361d8e7057";
    private static AppListener r;
    public static Hashtable e;
    public int f;
    public SDKEventListener g;
    public AppEventListener h;
    public String i = null;
    public Vector j = new Vector();
    private static boolean s;
    public String k;
    public String l;
    public int m = 0;
    public static byte[] n;
    private int t = 3;
    private int u;
    private int v;
    public static boolean o;
    public boolean p;
    public static String q;
    public static volatile boolean inBackground;
    public static volatile long backgroundSince;
    public static final boolean IDLE_BLANK = true;
    public static final boolean BACKGROUND_THROTTLE = false;

    public AppListener() {
        AppListener.n[0] = 62;
        AppListener.n[1] = 21;
        AppListener.n[2] = -115;
        AppListener.n[3] = 72;
        AppListener.n[4] = 22;
        AppListener.n[5] = 5;
        AppListener.n[6] = 31;
        AppListener.n[7] = 10;
    }

    public final void b() {
        this.inputcanvas.setZoomLevel();
        this.inputcanvas.create();
        DataCenter.gI().createScreen(0, this.inputcanvas.getWidth(), this.inputcanvas.getHeight());
    }

    public final AppEventListener c() {
        return this.h;
    }

    public static void d() {
        if (e.size() == 0) {
            new Thread(new vdtt_d()).start();
        }
    }

    public static void e() {
        e.clear();
    }

    public static AppListener gI() {
        if (r == null) {
            r = new AppListener();
        }
        return r;
    }

    public void create() {
        if (Gdx.app.getGraphics().getGLVersion().getMajorVersion() < 2) {
            DialogText.a("Th\u00f4ng b\u00e1o", "R\u1ea5t ti\u1ebfc! M\u00e1y t\u00ednh c\u1ee7a b\u1ea1n c\u1ea7n h\u1ed5 tr\u1ee3 t\u1ed1i thi\u1ec3u phi\u00ean b\u1ea3n OpenGL 2.0 th\u00ec m\u1edbi c\u00f3 th\u1ec3 m\u1edf \u0111\u01b0\u1ee3c tr\u00f2 ch\u01a1i.");
            AppListener.gI();
            AppListener.i();
        } else {
            vdtt_aa.glThread = Thread.currentThread();
            MoveSmart.a();
            r = this;
            this.inputcanvas = new InputCanvas();
            if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                short[] var1 = Utlis.h();
                System.out.println("xy: " + Arrays.toString(var1));
                this.u = var1[0];
                this.v = var1[1];
                if (this.u != this.inputcanvas.getWidth() || this.v != this.inputcanvas.height || this.v <= 240) {
                    if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                        Gdx.graphics.setWindowedMode(this.u, this.v);
                    }
                    this.inputcanvas.setZoomLevel();
                    this.inputcanvas.create();
                }
            }
            DataCenter.gI().createScreen(0, this.inputcanvas.getWidth(), this.inputcanvas.getHeight());
            Session var3 = Session.gI();
            if (Controller.a == null) {
                Controller.a = new Controller();
            }
            Controller var2 = Controller.a;
            var3.handler = var2;
            this.setScreen(this.inputcanvas);
            this.m = 0;
        }
    }

    public static boolean g() {
        return true;
    }

    public static boolean isIOS() {
        return Gdx.app != null && Gdx.app.getType() == Application.ApplicationType.iOS;
    }

    public static void openExternal(String url) {
        if (AppListener.isIOS()) {
            return;
        }
        Gdx.net.openURI(url);
    }

    public final void h() {
        new Thread(new vdtt_e(this)).start();
    }

    public static void logExit(String why, Throwable cause) {
        try (PrintStream out = new PrintStream((OutputStream)new FileOutputStream("client_exit.log", true), true, "UTF-8");){
            out.println("==== " + new Date() + " | " + why);
            if (cause != null) {
                cause.printStackTrace(out);
            }
            new Throwable("noi goi").printStackTrace(out);
            out.println();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void i() {
        AppListener.logExit("AppListener.i() - thoat game", null);
        Gdx.app.exit();
        System.exit(0);
    }

    public final void j() {
        AppListener var1 = AppListener.gI();
        Object var2 = null;
        var1.i = var2;
        DataCenter.aD = 0;
        AppListener.gI().g.a(new vdtt_f(this));
    }

    public final void k() {
    }

    private boolean a() {
        return this.t == 4 && this.m > 0;
    }

    public final int l() {
        return this.m;
    }

    public final int m() {
        return this.a() ? 0 : this.m;
    }

    public final int n() {
        return !this.a() ? this.m / 2 : this.m;
    }

    public final void a(boolean var1) {
        if (var1) {
            GameSrc.gI();
            GameSrc.F();
        }
        if (this.h != null) {
            this.h.a();
        }
    }

    public final boolean o() {
        InputCanvas var1 = this.inputcanvas;
        return var1.width <= 800 || var1.height <= 320;
    }

    public static void a(String var0) {
        AppListener.gI().g.a(String.valueOf(DataCenter.gI().aF), var0);
    }

    public static void p() {
        AppListener.gI().j();
    }

    public static void q() {
        if (DataCenter.gI().currentScreen instanceof GameSrc && ((GameSrc)DataCenter.gI().currentScreen).V()) {
            DataCenter.gI().currentScreen.a(Caption.jB, 30000, (vdtt_x)DataCenter.gI().currentScreen);
        } else {
            AppListener.logExit("AppListener.q() - thoat game", null);
            System.exit(0);
        }
    }

    public void dispose() {
        AppListener.logExit("AppListener.dispose() - cua so game bi dong", null);
        super.dispose();
        Gdx.app.exit();
        System.exit(0);
    }

    static {
        e = new Hashtable();
        s = true;
        n = new byte[200];
        q = "id = V\u0169 tr\u1ee5\r\nV\u00f5 \u0110\u00e0i = 100:s1.vodaitoithuong.vn:3847:4848";
        inBackground = false;
        backgroundSince = 0L;
    }
}

