/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Camera
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Pixmap
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.Texture$TextureFilter
 *  com.badlogic.gdx.graphics.g2d.Batch
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.GlyphLayout
 *  com.badlogic.gdx.graphics.g2d.GlyphLayout$GlyphRun
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator
 *  com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator$FreeTypeFontParameter
 *  com.badlogic.gdx.graphics.glutils.ShaderProgram
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  com.badlogic.gdx.math.MathUtils
 *  com.badlogic.gdx.math.Matrix4
 *  com.badlogic.gdx.math.Rectangle
 *  com.badlogic.gdx.scenes.scene2d.utils.ScissorStack
 */
package gro;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import gro.Binary;
import gro.Canvas;
import gro.Caption;
import gro.DataCenter;
import gro.Utlis;
import gro.mConfig;
import gro.mImage;
import gro.vdtt_am;
import gro.vdtt_an;
import gro.vdtt_dd;
import java.util.Hashtable;
import java.util.Vector;

public final class Graphics {
    private static int r = 100;
    private static Hashtable s = new Hashtable();
    public Rectangle a = new Rectangle();
    public SpriteBatch b;
    ShapeRenderer c;
    Rectangle d;
    public int e = 0;
    public int f = 0;
    Canvas g;
    private int t;
    private int u;
    private int v;
    private int w;
    public int h;
    public int i;
    boolean j;
    public boolean k;
    public boolean l;
    private boolean x = true;
    private int y;
    private Color z = Color.CLEAR;
    public float m = 1.0f;
    private static boolean A = false;
    public static int n = -1;
    private static GlyphLayout B = new GlyphLayout();
    private static Vector C = new Vector();
    private static Vector D = new Vector();
    public static Hashtable o = new Hashtable();
    private static BitmapFont E;
    private static BitmapFont F;
    private static BitmapFont G;
    private static BitmapFont H;
    private static BitmapFont I;
    private static BitmapFont J;
    private static BitmapFont[] K;
    public static String p;
    public static boolean q;

    public Graphics(Canvas var1) {
        try {
            this.g = var1;
            this.c();
            this.c = new ShapeRenderer();
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    public static void a() {
        try {
            if (A) {
                A = false;
                Graphics.w();
                vdtt_dd.b();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static BitmapFont a(int var0) {
        BitmapFont var1 = F;
        switch (var0) {
            case 0: {
                return Graphics.c(var1);
            }
            case 1: {
                return Graphics.d(var1);
            }
            case 2: {
                return Graphics.b();
            }
            case 3: {
                return Graphics.u();
            }
            case 4: {
                return Graphics.t();
            }
            case 5: {
                return Graphics.a(var1);
            }
            case 6: {
                return Graphics.b(var1);
            }
            case 7: {
                return Graphics.v();
            }
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: {
                return Graphics.g(var0 - 8);
            }
        }
        return Graphics.c(var1);
    }

    private static void a(BitmapFont var0, float var1, float var2) {
        if (DataCenter.gI().r == 1) {
            var0.getData().setScale(1.0f, 1.0f);
        } else {
            byte var3 = mConfig.gI().b(25);
            if (var3 == 1) {
                var0.getData().setScale(var1 * 90.0f / 100.0f, var2);
            } else if (var3 == 5) {
                var0.getData().setScale(var1 * 96.0f / 100.0f, var2);
            } else {
                var0.getData().setScale(var1, var2);
            }
        }
    }

    public static BitmapFont b(int var0) {
        BitmapFont var1 = F;
        switch (DataCenter.gI().r) {
            case 1: {
                Graphics.a(var1, (float)var0 / 100.0f, (float)var0 / 100.0f);
                break;
            }
            case 2: {
                Graphics.a(var1, (float)var0 / 100.0f, (float)var0 / 100.0f);
                break;
            }
            case 3: {
                Graphics.a(var1, (float)var0 / 100.0f, (float)var0 / 100.0f);
                break;
            }
            case 4: {
                Graphics.a(var1, (float)var0 / 100.0f, (float)var0 / 100.0f);
            }
        }
        return var1;
    }

    private static BitmapFont a(BitmapFont var0) {
        switch (DataCenter.gI().r) {
            case 1: {
                Graphics.a(var0, 0.88f, 0.88f);
                break;
            }
            case 2: {
                Graphics.a(var0, 0.88f, 0.88f);
                break;
            }
            case 3: {
                Graphics.a(var0, 0.88f, 0.88f);
                break;
            }
            case 4: {
                Graphics.a(var0, 0.88f, 0.88f);
            }
        }
        return var0;
    }

    private static BitmapFont b(BitmapFont var0) {
        switch (DataCenter.gI().r) {
            case 1: {
                Graphics.a(var0, 0.88f, 0.88f);
                break;
            }
            case 2: {
                Graphics.a(var0, 0.88f, 0.88f);
                break;
            }
            case 3: {
                Graphics.a(var0, 0.88f, 0.88f);
                break;
            }
            case 4: {
                Graphics.a(var0, 0.88f, 0.88f);
            }
        }
        return var0;
    }

    private static BitmapFont c(BitmapFont var0) {
        mConfig.gI().b(25);
        switch (DataCenter.gI().r) {
            case 1: {
                Graphics.a(var0, 0.975f, 0.975f);
                break;
            }
            case 2: {
                Graphics.a(var0, 0.975f, 0.975f);
                break;
            }
            case 3: {
                Graphics.a(var0, 0.975f, 0.975f);
                break;
            }
            case 4: {
                Graphics.a(var0, 0.975f, 0.975f);
            }
        }
        return var0;
    }

    private static BitmapFont d(BitmapFont var0) {
        switch (DataCenter.gI().r) {
            case 1: {
                Graphics.a(var0, 1.16f, 1.2f);
                break;
            }
            case 2: {
                Graphics.a(var0, 1.16f, 1.2f);
                break;
            }
            case 3: {
                Graphics.a(var0, 1.16f, 1.2f);
                break;
            }
            case 4: {
                Graphics.a(var0, 1.16f, 1.2f);
            }
        }
        return var0;
    }

    public static BitmapFont b() {
        if (DataCenter.k()) {
            return Graphics.a(0);
        }
        switch (DataCenter.gI().r) {
            case 1: {
                G.getData().setScale(0.25f, 0.25f);
                break;
            }
            case 2: {
                G.getData().setScale(0.5f, 0.5f);
                break;
            }
            case 3: {
                G.getData().setScale(0.5f, 0.5f);
                break;
            }
            case 4: {
                G.getData().setScale(0.5f, 0.5f);
            }
        }
        return G;
    }

    public static BitmapFont a(float var0) {
        switch (DataCenter.gI().r) {
            case 1: 
            case 2: 
            case 3: {
                G.getData().setScale(0.78f * var0, 0.78f * var0);
                break;
            }
            case 4: {
                G.getData().setScale(0.88f * var0, 0.88f * var0);
            }
        }
        return G;
    }

    private static BitmapFont t() {
        switch (DataCenter.gI().r) {
            case 1: {
                H.getData().setScale(0.25f, 0.25f);
                break;
            }
            case 2: {
                H.getData().setScale(0.5f, 0.5f);
                break;
            }
            case 3: {
                H.getData().setScale(0.75f, 0.75f);
                break;
            }
            case 4: {
                H.getData().setScale(1.0f, 1.0f);
            }
        }
        return H;
    }

    private static BitmapFont u() {
        switch (DataCenter.gI().r) {
            case 1: {
                I.getData().setScale(0.25f, 0.25f);
                break;
            }
            case 2: {
                I.getData().setScale(0.5f, 0.5f);
                break;
            }
            case 3: {
                I.getData().setScale(0.75f, 0.75f);
                break;
            }
            case 4: {
                I.getData().setScale(1.0f, 1.0f);
            }
        }
        return I;
    }

    public static BitmapFont b(float var0) {
        I.getData().setScale(var0 * (float)DataCenter.gI().r / 100.0f, var0 * (float)DataCenter.gI().r / 100.0f);
        return I;
    }

    private static BitmapFont v() {
        switch (DataCenter.gI().r) {
            case 1: {
                J.getData().setScale(0.25f, 0.25f);
                break;
            }
            case 2: {
                J.getData().setScale(0.5f, 0.5f);
                break;
            }
            case 3: {
                J.getData().setScale(0.75f, 0.75f);
                break;
            }
            case 4: {
                J.getData().setScale(1.0f, 1.0f);
            }
        }
        return J;
    }

    private static BitmapFont g(int var0) {
        switch (DataCenter.gI().r) {
            case 1: {
                K[var0].getData().setScale(0.25f, 0.25f);
                break;
            }
            case 2: {
                K[var0].getData().setScale(0.5f, 0.5f);
                break;
            }
            case 3: {
                K[var0].getData().setScale(0.75f, 0.75f);
                break;
            }
            case 4: {
                K[var0].getData().setScale(1.0f, 1.0f);
            }
        }
        return K[var0];
    }

    public static int a(int var0, String var1) {
        try {
            BitmapFont var3;
            BitmapFont var2 = E;
            switch (var0) {
                case 0: {
                    var3 = Graphics.c(var2);
                    break;
                }
                case 1: {
                    var3 = Graphics.d(var2);
                    break;
                }
                case 2: {
                    var3 = Graphics.b();
                    break;
                }
                case 3: {
                    var3 = Graphics.u();
                    break;
                }
                case 4: {
                    var3 = Graphics.t();
                    break;
                }
                case 5: {
                    var3 = Graphics.a(var2);
                    break;
                }
                case 6: {
                    var3 = Graphics.b(var2);
                    break;
                }
                case 7: {
                    var3 = Graphics.v();
                    break;
                }
                case 8: 
                case 9: 
                case 10: 
                case 11: 
                case 12: 
                case 13: 
                case 14: {
                    var3 = Graphics.g(var0 - 8);
                    break;
                }
                default: {
                    var3 = Graphics.c(var2);
                }
            }
            return (int)Graphics.a((int)var0, (BitmapFont)var3, (String)var1).width;
        }
        catch (Exception var4) {
            return 0;
        }
    }

    public static int b(int var0, String var1) {
        try {
            return (int)Graphics.a((int)var0, (BitmapFont)Graphics.a((int)var0), (String)var1).height;
        }
        catch (Exception var3) {
            return 0;
        }
    }

    private static String a(String var0) {
        String var1 = "";
        for (int var2 = 0; var2 < var0.length(); ++var2) {
            if (p.indexOf(var0.charAt(var2)) < 0) continue;
            var1 = var1 + var0.charAt(var2);
        }
        if (o.size() > 5000) {
            o.clear();
        }
        o.put(var0, var1);
        return var1;
    }

    public static GlyphLayout a(int var0, BitmapFont var1, String var2) {
        return Graphics.a(var0, var1, var2, Graphics.j(var0));
    }

    private static GlyphLayout a(int var0, BitmapFont var1, String var2, Vector var3) {
        String var4 = (String)o.get(var2);
        if (var4 != null) {
            var2 = var4;
        }
        if (var2.length() == 0) {
            return B;
        }
        while (true) {
            GlyphLayout var5;
            block11: {
                var5 = null;
                try {
                    if (var3.size() == 0) {
                        var5 = new GlyphLayout();
                    } else {
                        var5 = (GlyphLayout)var3.remove(0);
                        var5.reset();
                    }
                    var5.setText(var1, (CharSequence)var2);
                    String var6 = ((GlyphLayout.GlyphRun)var5.runs.get(0)).toString();
                    if (var6.length() > var2.length()) {
                        if (var6.substring(0, var2.length()).equals(var2)) {
                            var3.add(var5);
                            for (int var7 = var3.size(); var7 < 5; ++var7) {
                                var3.add(new GlyphLayout());
                            }
                            return var5;
                        }
                        if (var4 == null && (var2 = Graphics.a(var2)).length() == 0) {
                            return B;
                        }
                    }
                }
                catch (Exception var8) {
                    if (var4 != null || (var2 = Graphics.a(var2)).length() != 0) break block11;
                    return B;
                }
            }
            if (var5 == null) continue;
            var5.reset();
        }
    }

    public final SpriteBatch c() {
        try {
            if (this.b == null) {
                this.b = new SpriteBatch();
            }
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
        return this.b;
    }

    private static void w() {
        try {
            if (E != null) {
                E.dispose();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (F != null) {
                F.dispose();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (G != null) {
                G.dispose();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (I != null) {
                I.dispose();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (J != null) {
                J.dispose();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (H != null) {
                H.dispose();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        J = null;
        H = null;
        I = null;
        F = null;
        E = null;
        if (K != null) {
            for (int var0 = 0; var0 < K.length; ++var0) {
                try {
                    if (K[var0] != null) {
                        K[var0].dispose();
                    }
                    Graphics.K[var0] = null;
                    continue;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    public static void d() {
        try {
            vdtt_dd.b();
            Graphics.w();
            Graphics.e();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void a(Vector var0) {
        int var1;
        for (var1 = 0; var1 < var0.size(); ++var1) {
            for (int var2 = 0; var2 < ((Vector)var0.get(var1)).size(); ++var2) {
                ((GlyphLayout)((Vector)var0.get(var1)).get(var2)).reset();
            }
        }
        var0.clear();
        for (var1 = 0; var1 < 8; ++var1) {
            Vector<GlyphLayout> var4 = new Vector<GlyphLayout>();
            for (int var3 = 0; var3 < 5; ++var3) {
                var4.add(new GlyphLayout());
            }
            var0.add(var4);
        }
    }

    public static void e() {
        if (n != DataCenter.gI().r) {
            Graphics.w();
        }
        if (F == null || G == null || I == null || J == null || H == null || K == null) {
            Graphics.a(C);
            Graphics.a(D);
            n = DataCenter.gI().r;
            FreeTypeFontGenerator.FreeTypeFontParameter var0 = new FreeTypeFontGenerator.FreeTypeFontParameter();
            new FreeTypeFontGenerator.FreeTypeFontParameter().characters = p;
            var0.flip = true;
            var0.borderColor = Utlis.b(-10275328L);
            var0.borderWidth = 0.0f;
            var0.spaceX = 0;
            var0.color = Color.WHITE;
            var0.borderColor = Utlis.b(-14013910L);
            var0.size = 8 * DataCenter.gI().r;
            var0.borderWidth = 0.0f;
            var0.shadowColor = Utlis.b(-16708448L);
            var0.shadowOffsetX = 1;
            var0.shadowOffsetY = 1;
            FreeTypeFontGenerator var1 = null;
            if (DataCenter.k()) {
                var1 = new FreeTypeFontGenerator(Utlis.g("tffdata"));
                E = G = var1.generateFont(var0);
                F = G;
                var0.size = 30 * DataCenter.gI().r;
                I = J = var1.generateFont(var0);
                H = J;
                return;
            }
            if (DataCenter.gI().r == 1) {
                var1 = new FreeTypeFontGenerator(Utlis.g("tff6"));
                var0.size = 9;
            } else {
                byte var2 = mConfig.gI().b(25);
                switch (var2) {
                    case 0: {
                        var1 = new FreeTypeFontGenerator(Utlis.g("tff3"));
                        break;
                    }
                    case 1: {
                        var1 = new FreeTypeFontGenerator(Utlis.g("tff1"));
                        break;
                    }
                    case 2: {
                        var1 = new FreeTypeFontGenerator(Utlis.g("tff2"));
                        break;
                    }
                    case 3: {
                        var1 = new FreeTypeFontGenerator(Utlis.g("tff4"));
                        break;
                    }
                    case 4: {
                        var1 = new FreeTypeFontGenerator(Utlis.g("tff6"));
                        break;
                    }
                    case 5: {
                        var1 = new FreeTypeFontGenerator(Utlis.g("tff5"));
                    }
                }
                var0.size = DataCenter.gI().r * 8;
                if (var2 == 4) {
                    var0.size += DataCenter.gI().r / 2;
                }
            }
            F = var1.generateFont(var0);
            E = var1.generateFont(var0);
            var0.size = 21 * DataCenter.gI().r;
            var0.borderWidth = 0.0f;
            var0.shadowOffsetX = 0;
            var0.shadowOffsetY = 0;
            var1 = new FreeTypeFontGenerator(Utlis.g("tff3"));
            G = var1.generateFont(var0);
            var1.dispose();
            BitmapFont[] bitmapFontArray = new BitmapFont[7];
            K = bitmapFontArray;
            bitmapFontArray[0] = H = new BitmapFont(Utlis.g("font1"), true);
            Graphics.K[1] = I = new BitmapFont(Utlis.g("font3"), true);
            Graphics.K[2] = J = new BitmapFont(Utlis.g("font5"), true);
            Graphics.K[3] = new BitmapFont(Utlis.h("font7"), true);
            Graphics.K[4] = new BitmapFont(Utlis.h("font9"), true);
            Graphics.K[5] = new BitmapFont(Utlis.h("font5"), true);
            Graphics.K[6] = new BitmapFont(Utlis.h("font5"), true);
            for (int var3 = 0; var3 < vdtt_dd.k.length; ++var3) {
                vdtt_dd.k[var3].b();
            }
        }
    }

    public final void c(int var1) {
        this.z = Utlis.b((long)var1);
    }

    public final void f() {
        try {
            this.z = Color.CLEAR;
            this.c().setColor(Color.WHITE);
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
    }

    public final void d(int var1) {
        this.m = var1 > 100 ? 1.0f : (float)var1 / 100.0f;
    }

    public final void g() {
        this.m = 1.0f;
    }

    public final void e(int var1) {
        try {
            if (DataCenter.gI().s()) {
                this.c(-6645094);
                return;
            }
            ((vdtt_am)this.c()).a(30);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public final void h() {
        try {
            if (DataCenter.gI().s()) {
                this.f();
                return;
            }
            ((vdtt_am)this.c()).a();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static boolean i() {
        return q;
    }

    public final boolean j() {
        if (Graphics.i()) {
            return true;
        }
        return this.h == 0 || this.i == 0;
    }

    private void x() {
        try {
            ScissorStack.calculateScissors((Camera)this.g.camera, (Matrix4)this.c().getTransformMatrix(), (Rectangle)this.d, (Rectangle)this.a);
            ScissorStack.pushScissors((Rectangle)this.a);
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
    }

    private void y() {
        try {
            if (!this.j()) {
                this.c().flush();
                ScissorStack.popScissors();
            }
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
    }

    public final void a(int var1, int var2, int var3, int var4) {
        try {
            this.x = false;
            if (!this.j()) {
                mImage var5 = Graphics.h(this.y);
                if (var1 == var3) {
                    this.a(var5, 0, 0, 1, 1, 0, var1, var2, DataCenter.gI().r, (var4 - var2) * DataCenter.gI().r, 0);
                } else {
                    this.a(var5, 0, 0, 1, 1, 0, var1, var2, (var3 - var1) * DataCenter.gI().r, DataCenter.gI().r, 0);
                }
                this.x = true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static mImage h(int var0) {
        mImage var1 = null;
        try {
            var1 = (mImage)s.get(var0);
            if (var1 == null) {
                var1 = Binary.a(1, 1);
                Pixmap var2 = var1.b;
                var2.setColor(Utlis.b((long)var0));
                var2.fill();
                var1.c();
                s.put(var0, var1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return var1;
    }

    public final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        this.x = false;
        switch (var2) {
            case -39: {
                var3 = -1560281088;
                break;
            }
            default: {
                var3 = var2;
                break;
            }
            case -30: {
                var3 = -398256362;
                break;
            }
            case -29: {
                var3 = -1275058924;
                break;
            }
            case -28: {
                var3 = -13355973;
                break;
            }
            case -27: {
                var3 = -1769577835;
                break;
            }
            case -26: {
                var3 = -595765745;
                break;
            }
            case -25: {
                var3 = -1442245870;
                break;
            }
            case -24: {
                var3 = -14399156;
                break;
            }
            case -23: {
                var3 = -1427649639;
                break;
            }
            case -22: {
                var3 = -1278446549;
                break;
            }
            case -21: {
                var3 = -851931;
                break;
            }
            case -20: {
                var3 = -11456235;
                break;
            }
            case -19: {
                var3 = -6200792;
                break;
            }
            case -18: {
                var3 = -429507045;
                break;
            }
            case -17: {
                var3 = -3640790;
                break;
            }
            case -16: {
                var3 = -10076645;
                break;
            }
            case -15: {
                var3 = -7978471;
                break;
            }
            case -14: {
                var3 = -435612910;
                break;
            }
            case -13: {
                var3 = 1526368273;
                break;
            }
            case -12: {
                var3 = -1;
                break;
            }
            case -11: 
            case 80: {
                var3 = -5332328;
                break;
            }
            case -10: {
                var3 = -518501300;
                break;
            }
            case -9: {
                var3 = -11197433;
                break;
            }
            case -8: {
                var3 = -15323092;
                break;
            }
            case -7: 
            case -5: {
                var3 = 0x64000000;
                break;
            }
            case -6: {
                var3 = -1290201339;
                break;
            }
            case -4: {
                var3 = -868916617;
                break;
            }
            case -3: {
                var3 = -934343646;
                break;
            }
            case -2: {
                var3 = -1290123955;
                break;
            }
            case -1: {
                var3 = 0;
            }
        }
        if (var3 == var2) {
            var1.f();
        }
        mImage var8 = Graphics.h(var3);
        this.a(var8, 0, 0, 1, 1, 0, var4, var5, var6, var7, 0);
        this.x = true;
    }

    public final void b(int var1, int var2, int var3, int var4) {
        if (!this.j() && var3 != 0 && var4 != 0) {
            this.x = false;
            int var5 = var3;
            int var6 = var4;
            mImage var7 = Graphics.h(this.y);
            this.a(var7, 0, 0, 1, 1, 0, var1, var2, var3 *= DataCenter.gI().r, DataCenter.gI().r, 0);
            this.a(var7, 0, 0, 1, 1, 0, var1, var2, DataCenter.gI().r, var4 *= DataCenter.gI().r, 0);
            this.a(var7, 0, 0, 1, 1, 0, var1, var2 + var6, var3 + DataCenter.gI().r, DataCenter.gI().r, 0);
            this.a(var7, 0, 0, 1, 1, 0, var1 + var5, var2, DataCenter.gI().r, var4 + DataCenter.gI().r, 0);
            this.x = true;
        }
    }

    public final void c(int var1, int var2, int var3, int var4) {
        if (!this.j() && var3 != 0 && var4 != 0) {
            try {
                this.x = false;
                mImage var5 = Graphics.h(this.y);
                this.a(var5, 0, 0, 1, 1, 0, var1, var2, var3 *= DataCenter.gI().r, var4 *= DataCenter.gI().r, 0);
                this.x = true;
            }
            catch (Exception var6) {
                Utlis.a(var6);
            }
        }
    }

    public final void a(mImage var1, int var2, int var3) {
        if (var1 != null) {
            this.a(var1, 0, 0, var1.c, var1.d, 0, var2, var3, 0);
        }
    }

    public final void a(mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        this.a(var1, var2, var3, var4, var5, var6, var7, var8, var4, var5, var9);
    }

    public final void a(mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11) {
        try {
            if (var1 == null || this.j()) {
                return;
            }
            var7 += this.e;
            var8 += this.f;
            var7 *= DataCenter.gI().r;
            var8 *= DataCenter.gI().r;
            if (var4 > 1 && var5 > 1) {
                var2 *= DataCenter.gI().r;
                var3 *= DataCenter.gI().r;
            }
            if ((var11 & 2) != 0) {
                var8 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var8 -= var9 / 2) : (var8 -= var10 / 2);
            } else if ((var11 & 0x20) != 0) {
                var8 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var8 -= var9) : (var8 -= var10);
            }
            if ((var11 & 8) != 0) {
                var7 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var7 -= var10) : (var7 -= var9);
            } else if ((var11 & 1) != 0) {
                var7 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var7 -= var10 / 2) : (var7 -= var9 / 2);
            }
            var9 = var9 == 0 ? var4 : var9;
            var10 = var10 == 0 ? var5 : var10;
            Texture var12 = var1.b();
            if (var12 == null) {
                return;
            }
            if (this.k) {
                if (var12 != null) {
                    Color var13 = this.c().getColor();
                    this.c().setColor(var13.r, var13.g, var13.b, this.m);
                    if (!this.z.equals((Object)Color.CLEAR)) {
                        this.c().setColor(this.z.r, this.z.g, this.z.b, this.z.a);
                    }
                    if (this.x) {
                        Texture.TextureFilter var14 = Texture.TextureFilter.Linear;
                        var12.setFilter(var14, var14);
                    }
                    this.c().draw(var12, (float)var7, (float)var8, (float)(var9 / 2), (float)(var10 / 2), (float)var9, (float)var10, 1.0f, 1.0f, (float)var6, var2, var3, var4, var5, var6 < 0, true);
                }
                return;
            }
            if (var6 != 180 && var6 != -180) {
                if (var6 == 270) {
                    var8 += var9;
                } else if (var6 == -90) {
                    if (var1.c == this.i(var9) && var1.d == this.i(var10)) {
                        var8 += var9;
                    } else {
                        int var15 = var9;
                        var9 = var10;
                        var10 = var15;
                        var8 += var9;
                    }
                } else if (var6 == 90) {
                    if (var1.c == this.i(var9) && var1.d == this.i(var10)) {
                        var7 += var10;
                    } else {
                        int var15 = var9;
                        var9 = var10;
                        var10 = var15;
                        var7 += var15;
                    }
                } else if (var6 == -270) {
                    if (var1.c == this.i(var9) && var1.d == this.i(var10)) {
                        var7 += var10;
                    } else {
                        int var15 = var9;
                        var9 = var10;
                        var10 = var15;
                        var7 += var15;
                    }
                }
            } else {
                var7 += var9;
                var8 += var10;
            }
            Color var13 = this.c().getColor();
            this.c().setColor(var13.r, var13.g, var13.b, this.m);
            if (!this.z.equals((Object)Color.CLEAR)) {
                this.c().setColor(this.z.r, this.z.g, this.z.b, this.z.a);
            }
            if (var12 != null) {
                if (this.x) {
                    Texture.TextureFilter var14 = Texture.TextureFilter.Linear;
                    var12.setFilter(var14, var14);
                }
                this.c().draw(var12, (float)var7, (float)var8, 0.0f, 0.0f, (float)var9, (float)var10, 1.0f, 1.0f, (float)var6, var2, var3, var4, var5, var6 < 0, true);
            }
        }
        catch (Exception var16) {
            Utlis.a(var16);
        }
    }

    public final void a(mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12, int var13) {
        try {
            if (var1 != null && !this.j()) {
                var7 += this.e;
                var8 += this.f;
                var7 *= DataCenter.gI().r;
                var8 *= DataCenter.gI().r;
                if (var4 > 1 && var5 > 1) {
                    var2 = 0 * DataCenter.gI().r;
                    var3 *= DataCenter.gI().r;
                }
                if ((var13 & 2) != 0) {
                    var8 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var8 -= var9 / 2) : (var8 -= var10 / 2);
                } else if ((var13 & 0x20) != 0) {
                    var8 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var8 -= var9) : (var8 -= var10);
                }
                if ((var13 & 8) != 0) {
                    var7 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var7 -= var10) : (var7 -= var9);
                } else if ((var13 & 1) != 0) {
                    var7 = !(this.k || var6 != 90 && var6 != 270 && var6 != -270 && var6 != -90) ? (var7 -= var10 / 2) : (var7 -= var9 / 2);
                }
                var9 = var9 == 0 ? var4 : var9;
                var10 = var10 == 0 ? var5 : var10;
                Texture var14 = var1.b();
                if (var14 != null) {
                    Color var15 = this.c().getColor();
                    this.c().setColor(var15.r, var15.g, var15.b, this.m);
                    if (!this.z.equals((Object)Color.CLEAR)) {
                        this.c().setColor(this.z.r, this.z.g, this.z.b, this.z.a);
                    }
                    Texture.TextureFilter var16 = Texture.TextureFilter.Linear;
                    var14.setFilter(var16, var16);
                    if (var11 == 0) {
                        var11 = var9 / 2;
                    }
                    if (var12 == 0) {
                        var12 = var10 / 2;
                    }
                    this.c().draw(var14, (float)var7, (float)var8, (float)var11, (float)var12, (float)var9, (float)var10, 1.0f, 1.0f, (float)(180 + var6), var2, var3, var4, var5, false, false);
                }
            }
        }
        catch (Exception var17) {
            Utlis.a(var17);
        }
    }

    public final int[] b(mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11) {
        try {
            if (var1 == null || this.j()) {
                return null;
            }
            var7 += this.e;
            var8 += this.f;
            var7 *= DataCenter.gI().r;
            var8 *= DataCenter.gI().r;
            if (var4 > 1 && var5 > 1) {
                var2 *= DataCenter.gI().r;
                var3 *= DataCenter.gI().r;
            }
            var9 = var9 == 0 ? var4 : var9;
            var10 = var10 == 0 ? var5 : var10;
            Texture var12 = var1.b();
            if (var12 != null) {
                float var29;
                float var22;
                Color var13 = this.c().getColor();
                this.c().setColor(var13.r, var13.g, var13.b, this.m);
                if (!this.z.equals((Object)Color.CLEAR)) {
                    this.c().setColor(this.z.r, this.z.g, this.z.b, this.z.a);
                }
                Texture.TextureFilter var14 = Texture.TextureFilter.Linear;
                var12.setFilter(var14, var14);
                this.c().draw(var12, (float)var7, (float)(var8 - var10 / 2), 0.0f, (float)(var10 / 2), (float)var9, (float)var10, 1.0f, 1.0f, (float)(180 + var6), var2, var3, var4, var5, false, false);
                float var15 = var7;
                float var16 = var8 - var10 / 2;
                float var17 = var10 / 2;
                float var18 = var9;
                float var19 = var10;
                float var20 = 180 + var6;
                float var21 = 1.0f;
                var21 = 1.0f;
                var21 = 0.0f;
                float var26 = var15 + 0.0f;
                float var25 = var16 + var17;
                float var27 = -var17;
                float var23 = var18 - 0.0f;
                float var24 = var19 - var17;
                float var28 = var23;
                if (var20 != 0.0f) {
                    float var30 = MathUtils.cosDeg((float)var20);
                    float var31 = MathUtils.sinDeg((float)var20);
                    var23 = var30 * -0.0f - var31 * var27;
                    var22 = var31 * -0.0f + var30 * var27;
                    var20 = var30 * -0.0f - var31 * var24;
                    var27 = var31 * -0.0f + var30 * var24;
                    var29 = var30 * var28 - var31 * var24;
                    var24 = var31 * var28 + var30 * var24;
                    var23 += var29 - var20;
                    var22 = var24 - (var27 - var22);
                } else {
                    var29 = var23;
                    var22 = var27;
                }
                var29 += var26;
                var24 += var25;
                var23 += var26;
                var22 += var25;
                DataCenter.gI();
                DataCenter.gI();
                var29 /= (float)DataCenter.gI().r;
                var23 /= (float)DataCenter.gI().r;
                DataCenter.gI();
                DataCenter.gI();
                var24 /= (float)DataCenter.gI().r;
                var22 /= (float)DataCenter.gI().r;
                return new int[]{(int)((var29 -= (float)this.e) + ((var23 -= (float)this.e) - var29) / 2.0f), (int)((var24 -= (float)this.f) + ((var22 -= (float)this.f) - var24) / 2.0f)};
            }
        }
        catch (Exception var32) {
            Utlis.a(var32);
        }
        return null;
    }

    private int i(int var1) {
        return this.l ? var1 : (int)((float)var1 * (1.0f / DataCenter.gI().w));
    }

    public final void b(mImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        try {
            if (var1 != null && !this.j()) {
                Texture var11;
                var7 += this.e * DataCenter.gI().r;
                var8 = 0 + this.f * DataCenter.gI().r - var5 / 2;
                Color var10 = this.c().getColor();
                this.c().setColor(var10.r, var10.g, var10.b, this.m);
                if (!this.z.equals((Object)Color.CLEAR)) {
                    this.c().setColor(this.z.r, this.z.g, this.z.b, this.z.a);
                }
                if ((var11 = var1.b()) != null) {
                    Texture.TextureFilter var12 = Texture.TextureFilter.Linear;
                    var11.setFilter(var12, var12);
                    this.c().draw(var11, (float)var7, (float)var8, 0.0f, 0.0f, (float)var4, (float)var5, 1.0f, 1.0f, 0.0f, 0, 0, var4, var5, false, true);
                }
            }
        }
        catch (Exception var13) {
            Utlis.a(var13);
        }
    }

    public final void a(int var1, BitmapFont var2, String var3, float var4, float var5, int var6, int var7, float var8) {
        block15: {
            try {
                if (this.j()) break block15;
                if ((var3 = Caption.a(var3)) == null) {
                    var3 = "";
                }
                var3 = var3.replaceAll("\n", "").trim();
                if (var7 == Color.BLACK.toIntBits()) {
                    Graphics var9 = this;
                    try {
                        ShaderProgram var10 = vdtt_an.c();
                        if (var10.isCompiled()) {
                            var9.c().end();
                            var9.c().setShader(var10);
                            var9.c().begin();
                        }
                    }
                    catch (Exception var10) {}
                } else {
                    var2.setColor(Utlis.b((long)var7));
                }
                int var16 = var1;
                if (var1 >= D.size()) {
                    var16 = 0;
                }
                GlyphLayout var17 = Graphics.a(var1, var2, var3, (Vector)D.get(var16));
                int var11 = (int)var17.width;
                var16 = (int)var17.height;
                var4 = (var4 + (float)this.e) * (float)DataCenter.gI().r;
                var5 = (var5 + (float)this.f) * (float)DataCenter.gI().r;
                if (var6 == 1) {
                    var4 -= (float)var11;
                } else if (var6 == 2) {
                    var4 -= (float)(var11 / 2);
                }
                var5 -= (float)(var16 / 2);
                if (var7 != Color.BLACK.toIntBits()) {
                    var2.setColor(Utlis.b((long)var7));
                    Color var12 = this.c().getColor();
                    this.c().setColor(var12.r, var12.g, var12.b, this.m);
                    if (!this.z.equals((Object)Color.CLEAR)) {
                        this.c().setColor(this.z.r, this.z.g, this.z.b, this.z.a);
                    }
                }
                Texture var18 = var2.getRegion().getTexture();
                Texture.TextureFilter var13 = Texture.TextureFilter.Linear;
                var18.setFilter(var13, var13);
                var2.draw((Batch)this.c(), var17, var4 + var8, var5);
                if (var7 == Color.BLACK.toIntBits()) {
                    this.r();
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public final int k() {
        return this.v + this.t;
    }

    public final int l() {
        return this.w + this.u;
    }

    public final int m() {
        return this.e;
    }

    public final int n() {
        return this.f;
    }

    public final void d(int var1, int var2, int var3, int var4) {
        try {
            this.t = var1 + this.e;
            this.u = var2 + this.f;
            this.v = var1;
            this.w = var2;
            var1 += this.e;
            var2 += this.f;
            this.h = var3;
            this.i = var4;
            this.d = new Rectangle((float)(var1 *= DataCenter.gI().r), (float)(var2 *= DataCenter.gI().r), (float)(var3 *= DataCenter.gI().r), (float)(var4 *= DataCenter.gI().r));
            if (this.j) {
                this.y();
            }
            this.x();
            this.j = true;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public final void f(int var1) {
        this.y = 0xFF000000 | var1;
    }

    public final void a(int var1, int var2) {
        this.e += var1;
        this.f += var2;
        this.v = -var1;
        this.w = -var2;
    }

    public final void o() {
        this.e = 0;
        this.f = 0;
    }

    public final void c(float var1) {
        try {
            ShaderProgram var2;
            if (!mConfig.gI().a(36) && (var2 = var1 >= 1000.0f ? vdtt_an.p() : vdtt_an.d()).isCompiled()) {
                this.c().end();
                var2.begin();
                if (var1 < 1000.0f) {
                    var2.setUniformf("hue", var1);
                }
                var2.end();
                this.c().setShader(var2);
                this.c().begin();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public final void p() {
        try {
            ShaderProgram var1 = vdtt_an.e();
            if (var1.isCompiled()) {
                this.c().end();
                this.c().setShader(var1);
                this.c().begin();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public final void a(float var1, float var2) {
        try {
            ShaderProgram var3;
            if (!mConfig.gI().a(36) && (var3 = vdtt_an.b()).isCompiled()) {
                this.c().end();
                var3.begin();
                var3.setUniformf("contrast", var1);
                var3.setUniformf("brightness", var2);
                var3.end();
                this.c().setShader(var3);
                this.c().begin();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public final void q() {
        try {
            ShaderProgram var1;
            if (!mConfig.gI().a(36) && (var1 = vdtt_an.f()).isCompiled()) {
                this.c().end();
                this.c().setShader(var1);
                this.c().begin();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public final void r() {
        this.c().end();
        this.c().setShader((ShaderProgram)null);
        this.c().begin();
    }

    public static float s() {
        float var0 = 1.0f;
        if (DataCenter.gI().r == 2 && DataCenter.gI().p == 3 && (mConfig.gI().b(2) == 0 || mConfig.gI().b(2) == 3)) {
            var0 = 1.0f;
        } else if (DataCenter.gI().r == 2 && mConfig.gI().b(2) != 1 || (DataCenter.gI().r == 3 || DataCenter.gI().r == 4) && mConfig.gI().b(2) == 1) {
            var0 = (float)DataCenter.gI().r / ((float)DataCenter.gI().r - 1.0f);
        }
        return var0;
    }

    private static Vector j(int var0) {
        if (var0 >= C.size()) {
            var0 = 0;
        }
        return (Vector)C.get(var0);
    }

    static {
        p = " 0123456789+-*='\"\\/_?.,~:;|<>[]{}!@#$%^&()a\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e2\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u0103\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7bcd\u0111e\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00ea\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7fghi\u00ed\u00ec\u1ec9\u0129\u1ecbjklmno\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00f4\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u01a1\u1edb\u1edd\u1edf\u1ee1\u1ee3pqrstu\u00fa\u00f9\u1ee7\u0169\u1ee5\u01b0\u1ee9\u1eeb\u1eed\u1eef\u1ef1vxy\u00fd\u1ef3\u1ef7\u1ef9\u1ef5zwA\u00c1\u00c0\u1ea2\u00c3\u1ea0\u00c2\u1ea4\u1ea6\u1ea8\u1eaa\u1eac\u0102\u1eae\u1eb0\u1eb2\u1eb4\u1eb6BCD\u0110E\u00c9\u00c8\u1eba\u1ebc\u1eb8\u00ca\u1ebe\u1ec0\u1ec2\u1ec4\u1ec6FGHI\u00cd\u00cc\u1ec8\u0128\u1ecaJKLMNO\u00d3\u00d2\u1ece\u00d5\u1ecc\u00d4\u1ed0\u1ed2\u1ed4\u1ed6\u1ed8\u01a0\u1eda\u1edc\u1ede\u1ee0\u1ee2PQRSTU\u00da\u00d9\u1ee6\u0168\u1ee4\u01af\u1ee8\u1eea\u1eec\u1eee\u1ef0VXY\u00dd\u1ef2\u1ef6\u1ef8\u1ef4ZW";
    }
}

