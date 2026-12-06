/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.Input$TextInputListener
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Pixmap
 *  com.badlogic.gdx.graphics.Pixmap$Blending
 */
package gro;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import gro.Binary;
import gro.DataCenter;
import gro.Graphics;
import gro.MainScreen;
import gro.Reader;
import gro.Utlis;
import gro.mConfig;
import gro.mImage;
import gro.vdtt_by;
import gro.vdtt_cz;
import gro.vdtt_v;
import gro.vdtt_z;
import java.util.Hashtable;
import java.util.Vector;

public final class vdtt_y {
    private static final int[] c = new int[]{768, 769, 771, 777, 803};
    private static final char[] d = new char[]{'a', '\u0103', '\u00e2', 'e', '\u00ea', 'i', 'y', 'o', '\u00f4', '\u01a1', 'u', '\u01b0'};
    private static final char[][] e = new char[][]{{'\u00e0', '\u00e1', '\u00e3', '\u1ea3', '\u1ea1'}, {'\u1eb1', '\u1eaf', '\u1eb5', '\u1eb3', '\u1eb7'}, {'\u1ea7', '\u1ea5', '\u1eab', '\u1ea9', '\u1ead'}, {'\u00e8', '\u00e9', '\u1ebd', '\u1ebb', '\u1eb9'}, {'\u1ec1', '\u1ebf', '\u1ec5', '\u1ec3', '\u1ec7'}, {'\u00ec', '\u00ed', '\u0129', '\u1ec9', '\u1ecb'}, {'\u1ef3', '\u00fd', '\u1ef9', '\u1ef7', '\u1ef5'}, {'\u00f2', '\u00f3', '\u00f5', '\u1ecf', '\u1ecd'}, {'\u1ed3', '\u1ed1', '\u1ed7', '\u1ed5', '\u1ed9'}, {'\u1edd', '\u1edb', '\u1ee1', '\u1edf', '\u1ee3'}, {'\u00f9', '\u00fa', '\u0169', '\u1ee7', '\u1ee5'}, {'\u1eeb', '\u1ee9', '\u1eef', '\u1eed', '\u1ef1'}};
    public static vdtt_v a;
    private static boolean f;
    private static Object g;
    public static boolean b;

    public static String a() {
        return "";
    }

    public static String a(String var0) {
        var0 = vdtt_y.b(var0);
        return Binary.a + var0;
    }

    public static String b(String var0) {
        if (var0.startsWith("char_icon_")) {
            var0 = "ca" + var0.substring(10);
        } else if (var0.startsWith("client_icon_")) {
            var0 = "ci" + var0.substring(12);
        } else if (var0.startsWith("mapmini_")) {
            var0 = "mi" + var0.substring(8);
        } else if (var0.startsWith("mapsmall_")) {
            var0 = "ms" + var0.substring(9);
        } else if (var0.startsWith("tree_")) {
            var0 = "tr" + var0.substring(5);
        } else if (var0.startsWith("arr_check_")) {
            var0 = "ar" + var0.substring(10);
        } else if (var0.startsWith("arr_acc")) {
            var0 = "aa" + var0.substring(7);
        } else if (var0.startsWith("arr_binary")) {
            var0 = "ab" + var0.substring(10);
        } else if (var0.startsWith("arr_config")) {
            var0 = "ac" + var0.substring(10);
        } else if (var0.startsWith("arr_data_game")) {
            var0 = "gad" + var0.substring(13);
        } else if (var0.startsWith("arr_map_")) {
            var0 = "am" + var0.substring(8);
        } else if (var0.startsWith("arr_server")) {
            var0 = "as" + var0.substring(10);
        } else if (var0.startsWith("arr_auto")) {
            var0 = "at" + var0.substring(8);
        } else if (var0.startsWith("arr_skill_")) {
            var0 = "al" + var0.substring(10);
        } else if (var0.startsWith("shortcutItem")) {
            var0 = "st" + var0.substring(12);
        }
        return var0;
    }

    public static Reader c(String var0) {
        var0 = var0.substring(1);
        return new Reader(Utlis.h(var0).read());
    }

    private static mImage a(mImage var0, int var1) {
        var0 = mImage.a(var0, 0, 0, var0.c, var0.d, 0);
        if (var1 == -1) {
            return var0;
        }
        Color var2 = new Color();
        Color var3 = new Color();
        Color.argb8888ToColor((Color)var2, (int)var1);
        for (var1 = 0; var1 < var0.d; ++var1) {
            for (int var4 = 0; var4 < var0.c; ++var4) {
                Color.rgba8888ToColor((Color)var3, (int)var0.b.getPixel(var4, var1));
                if (!(var3.a > 0.0f)) continue;
                var2.a = var3.a;
                vdtt_y.a(var0, var4, var1, Color.rgba8888((Color)var2));
            }
        }
        return var0;
    }

    public static mImage a(mImage var0, int var1, int var2) {
        if (var2 == 0) {
            mImage var3 = Binary.a(var0.c, var0.d);
            mImage var4 = vdtt_y.a(var0, var1);
            vdtt_y.a(var3.b, var4, 0, 0, Pixmap.Blending.SourceOver);
            var4.a();
            return var3;
        }
        mImage var3 = Binary.a(var0.c + 2, var0.d + 2);
        mImage var4 = vdtt_y.a(var0, var2);
        var0 = vdtt_y.a(var0, var1);
        Pixmap var5 = var3.b;
        vdtt_y.a(var5, var4, 1, 0, Pixmap.Blending.SourceOver);
        vdtt_y.a(var5, var4, 0, 1, Pixmap.Blending.SourceOver);
        vdtt_y.a(var5, var4, 1, 2, Pixmap.Blending.SourceOver);
        vdtt_y.a(var5, var4, 2, 1, Pixmap.Blending.SourceOver);
        vdtt_y.a(var5, var0, 1, 1, Pixmap.Blending.SourceOver);
        var4.a();
        var0.a();
        return var3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static mImage b(mImage var0, int var1, int var2) {
        try {
            mImage var5;
            mImage var3 = Binary.a(var1, var2);
            vdtt_y.a(var3.b, var0, 0, 0, var0.c, var0.d, 0, 0, var1, var2, Pixmap.Blending.None);
            mImage mImage2 = var5 = var3;
            return mImage2;
        }
        catch (Exception exception) {
        }
        finally {
            var0.a();
        }
        return null;
    }

    public static void a(Graphics var0, mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12, int var13, boolean var14) {
        var6 = var4;
        var4 = DataCenter.gI().r;
        if (var14) {
            DataCenter.gI();
            var4 = DataCenter.j();
        }
        var7 = var5 * var4;
        var0.a(var1, var2, var3, var6 *= var4, var7, var8, var9, var10, var11, var12, var13);
    }

    public static void a(Graphics var0, mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11) {
        vdtt_y.a(var0, var1, 0, 0, var4, 25, 0, 0, 0, 2, 2, var9, var10, 20, false);
    }

    public static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        vdtt_cz.a(var0, var1, var2, var3, var4, var5 * DataCenter.gI().r, var6 * DataCenter.gI().r, 0, 0, 0, 0, 20);
    }

    public static void b(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        vdtt_cz.a(var0, var1, var2, var3, var4, var5 * DataCenter.gI().r, var6 * DataCenter.gI().r, 0, 0, 0, 0, 20);
    }

    public static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
        vdtt_cz.a(var0, var1, var2, var3, var4, var5, 20);
    }

    public static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, byte var6) {
        vdtt_cz.a(var0, var1, var2, var3, var4, var5, var6);
    }

    public static int[] b(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
        return vdtt_cz.c(var0, var1, var2, var3, var4, var5 * DataCenter.gI().r, 0, 0, 0, 0, 0, 20);
    }

    public static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, float var6, int var7) {
        vdtt_cz.a(var0, var1, 0, var3, var4, var5, var6, 3);
    }

    public static void c(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
        vdtt_cz.a(var0, 208, 0, var3, var4, 90, Graphics.s(), 20);
    }

    public static void c(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        vdtt_cz.a(var0, var1, var2, var3, var4, var5, Graphics.s(), 33);
    }

    public static void a(vdtt_by var0, String var1, String var2, int var3, int var4, boolean var5) {
        if (mConfig.gI().b(9) == 1) {
            if (!f) {
                f = true;
                Gdx.input.getTextInput((Input.TextInputListener)new vdtt_z(var0), var2, var1, "");
            }
        } else if (mConfig.gI().b(9) == 0) {
            if (DataCenter.gI().currentScreen.c instanceof vdtt_v) {
                return;
            }
            a = new vdtt_v(DataCenter.gI().currentScreen, var0, false, true);
            DataCenter.gI().currentScreen.a(a);
            f = false;
        }
    }

    public static void a(vdtt_by var0, String var1, String var2, int var3, int var4) {
        a = new vdtt_v(DataCenter.gI().currentScreen, var0, false, false);
        DataCenter.gI().currentScreen.a(a);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static byte[] d(String var0) {
        byte[] var3;
        Reader var1;
        block18: {
            var1 = null;
            boolean var2 = false;
            try {
                var2 = true;
                var1 = vdtt_y.c("/" + var0);
                var3 = var1.readFully();
                var2 = false;
                break block18;
            }
            catch (Exception var17) {
                Utlis.b("not found: " + var0);
                var2 = false;
            }
            finally {
                if (var2) {
                    try {
                        if (var1 != null) {
                            var1.close();
                        }
                    }
                    catch (Exception var15) {
                        Utlis.a(var15);
                    }
                }
            }
            try {
                if (var1 != null) {
                    var1.close();
                }
            }
            catch (Exception var14) {
                Utlis.a(var14);
            }
            return null;
        }
        try {
            var1.close();
        }
        catch (Exception var16) {
            Utlis.a(var16);
        }
        return var3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static byte[] e(String var0) {
        byte[] var3;
        Reader var1;
        block18: {
            var1 = null;
            boolean var2 = false;
            try {
                var2 = true;
                var1 = vdtt_y.c("/" + var0);
                var3 = Utlis.a(var1.readFully());
                var2 = false;
                break block18;
            }
            catch (Exception var17) {
                Utlis.b("not found: " + var0);
                var2 = false;
            }
            finally {
                if (var2) {
                    try {
                        if (var1 != null) {
                            var1.close();
                        }
                    }
                    catch (Exception var14) {
                        Utlis.a(var14);
                    }
                }
            }
            try {
                if (var1 != null) {
                    var1.close();
                }
            }
            catch (Exception var15) {
                Utlis.a(var15);
            }
            return null;
        }
        try {
            var1.close();
        }
        catch (Exception var16) {
            Utlis.a(var16);
        }
        return var3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static mImage f(String var0) {
        mImage var3;
        Reader var1;
        block18: {
            var1 = null;
            boolean var2 = false;
            try {
                var2 = true;
                var1 = vdtt_y.c("/" + var0);
                byte[] var4 = var1.readFully();
                Utlis.a(var4);
                var3 = Binary.a(var4);
                MainScreen.a.addElement(var3);
                var2 = false;
                break block18;
            }
            catch (Exception var18) {
                var2 = false;
            }
            finally {
                if (var2) {
                    try {
                        if (var1 != null) {
                            var1.close();
                        }
                    }
                    catch (Exception var15) {
                        Utlis.a(var15);
                    }
                }
            }
            try {
                if (var1 != null) {
                    var1.close();
                }
            }
            catch (Exception var16) {
                Utlis.a(var16);
            }
            return null;
        }
        try {
            var1.close();
        }
        catch (Exception var17) {
            Utlis.a(var17);
        }
        return var3;
    }

    public static void a(Vector var0) {
        try {
            for (int var1 = 0; var1 < var0.size(); ++var1) {
                try {
                    mImage var2 = (mImage)var0.get(var1);
                    if (var2 == null) continue;
                    var2.a();
                    continue;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            var0.clear();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void a(Hashtable var0) {
        try {
            for (Object var2 : var0.keySet()) {
                try {
                    mImage var3 = (mImage)var0.get(var2);
                    if (var3 == null) continue;
                    var3.a();
                }
                catch (Exception exception) {}
            }
            var0.clear();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(mImage var0, int var1, int var2, int var3) {
        if (var0 != null && var0.b != null) {
            if (!b) {
                Object object = g;
                synchronized (object) {
                    var0.b.setBlending(Pixmap.Blending.None);
                    var0.b.drawPixel(var1, var2, var3);
                }
            } else {
                var0.b.drawPixel(var1, var2, var3);
            }
        }
    }

    public static void a(mImage var0, mImage var1, int var2, int var3, int var4, int var5) {
        Pixmap var6;
        if (var1 != null && var0 != null && (var6 = var1.b) != null && !var6.isDisposed()) {
            int var7 = var6.getWidth();
            int var8 = var6.getHeight();
            int var9 = (int)((float)var7 * (float)var4 / 100.0f);
            var4 = (int)((float)var8 * (float)var4 / 100.0f);
            if (0 + var7 > var6.getWidth()) {
                var7 = var6.getWidth() - 0;
            }
            if (0 + var8 > var6.getHeight()) {
                var8 = var6.getHeight() - 0;
            }
            if ((var5 & 2) != 0) {
                var3 -= var9 / 2;
            } else if ((var5 & 0x20) != 0) {
                var3 -= var4;
            }
            if ((var5 & 8) != 0) {
                var2 -= var9;
            } else if ((var5 & 1) != 0) {
                var2 -= var4 / 2;
            }
            vdtt_y.a(var0.b, var1, 0, 0, var7, var8, var2, var3, var9, var4, Pixmap.Blending.SourceOver);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(Pixmap var0, mImage var1, int var2, int var3, Pixmap.Blending var4) {
        Pixmap var5;
        if (var0 != null && !var0.isDisposed() && var1 != null && (var5 = var1.b) != null && !var5.isDisposed()) {
            if (!b) {
                Object object = g;
                synchronized (object) {
                    var0.setBlending(var4);
                    var0.drawPixmap(var5, var2, var3, 0, 0, var5.getWidth(), var5.getHeight());
                }
            } else {
                var0.drawPixmap(var5, var2, var3, 0, 0, var5.getWidth(), var5.getHeight());
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(Pixmap var0, mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, Pixmap.Blending var8) {
        Pixmap var9;
        if (var0 != null && !var0.isDisposed() && var1 != null && (var9 = var1.b) != null && !var9.isDisposed()) {
            if (var4 + var6 > var9.getWidth()) {
                var6 = var9.getWidth() - var4;
            }
            if (var5 + var7 > var9.getHeight()) {
                var7 = var9.getHeight() - var5;
            }
            if (!b) {
                Object object = g;
                synchronized (object) {
                    var0.setBlending(var8);
                    var0.drawPixmap(var9, var2, var3, var4, var5, var6, var7);
                }
            } else {
                var0.drawPixmap(var9, var2, var3, var4, var5, var6, var7);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(Pixmap var0, mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, Pixmap.Blending var10) {
        Pixmap var11;
        if (var0 != null && !var0.isDisposed() && var1 != null && (var11 = var1.b) != null && !var11.isDisposed()) {
            if (0 + var4 > var11.getWidth()) {
                var4 = var11.getWidth() - 0;
            }
            if (0 + var5 > var11.getHeight()) {
                var5 = var11.getHeight() - 0;
            }
            if (!b) {
                Object object = g;
                synchronized (object) {
                    var0.setBlending(var10);
                    var0.drawPixmap(var11, 0, 0, var4, var5, var6, var7, var8, var9);
                }
            } else {
                var0.drawPixmap(var11, 0, 0, var4, var5, var6, var7, var8, var9);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void b(Pixmap var0, mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, Pixmap.Blending var10) {
        Pixmap var11;
        if (var0 != null && !var0.isDisposed() && var1 != null && (var11 = var1.b) != null && !var11.isDisposed()) {
            if (0 + var4 > var11.getWidth()) {
                var4 = var11.getWidth() - 0;
            }
            if (0 + var5 > var11.getHeight()) {
                var5 = var11.getHeight() - 0;
            }
            if (!b) {
                Object object = g;
                synchronized (object) {
                    var0.setBlending(var10);
                    var0.drawPixmap(var11, 0, 0, var4, var5, var6, var7, var8, var9);
                }
            } else {
                var0.drawPixmap(var11, 0, 0, var4, var5, var6, var7, var8, var9);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(Pixmap var0, Pixmap var1, int var2, int var3, int var4, int var5, Pixmap.Blending var6) {
        block18: {
            if (var0 != null && !var0.isDisposed() && var1 != null && !var1.isDisposed()) {
                if (!b) {
                    Object object = g;
                    synchronized (object) {
                        var0.setBlending(var6);
                        if (var4 == 0) {
                            for (int var8 = var3; var8 < var5 + var3; var8 += var1.getHeight()) {
                                if (var8 + var1.getHeight() >= var5 + var3) {
                                    var8 = var5 + var3 - var1.getHeight();
                                    var0.drawPixmap(var1, var2, var8);
                                    break;
                                }
                                var0.drawPixmap(var1, var2, var8);
                            }
                        } else {
                            for (int var8 = var2; var8 < var4 + var2; var8 += var1.getWidth()) {
                                if (var8 + var1.getWidth() >= var4 + var2) {
                                    var8 = var4 + var2 - var1.getWidth();
                                    var0.drawPixmap(var1, var8, var3);
                                    break;
                                }
                                var0.drawPixmap(var1, var8, var3);
                            }
                        }
                    }
                }
                if (var4 == 0) {
                    int var7 = var3;
                    while (true) {
                        if (var7 >= var5 + var3) {
                            return;
                        }
                        if (var7 + var1.getHeight() >= var5 + var3) {
                            var7 = var5 + var3 - var1.getHeight();
                            var0.drawPixmap(var1, var2, var7);
                            break block18;
                        }
                        var0.drawPixmap(var1, var2, var7);
                        var7 += var1.getHeight();
                    }
                }
                for (int var7 = var2; var7 < var4 + var2; var7 += var1.getWidth()) {
                    if (var7 + var1.getWidth() >= var4 + var2) {
                        var7 = var4 + var2 - var1.getWidth();
                        var0.drawPixmap(var1, var7, var3);
                        return;
                    }
                    var0.drawPixmap(var1, var7, var3);
                }
            }
        }
    }

    static boolean a(boolean var0) {
        f = false;
        return false;
    }

    static char[] b() {
        return d;
    }

    static int[] c() {
        return c;
    }

    static char[][] d() {
        return e;
    }

    static {
        g = new Object();
    }
}

