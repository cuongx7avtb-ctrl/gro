/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Application$ApplicationType
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.audio.Music
 *  com.badlogic.gdx.audio.Sound
 */
package gro;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import gro.Binary;
import gro.Char;
import gro.DataCenter;
import gro.Utlis;
import gro.mConfig;
import gro.vdtt_aq;

public final class vdtt_aa {
    private static vdtt_aa h;
    public boolean a = false;
    public Sound[] b = new Sound[72];
    private Music i;
    private Music j;
    public Music c;
    Music d;
    private int k = Integer.MIN_VALUE;
    public int e = -1;
    boolean f;
    private boolean l;
    public boolean g;
    static volatile Thread glThread;

    static void runOnGL(Runnable var0) {
        try {
            if (Gdx.app == null || glThread == null || Thread.currentThread() == glThread) {
                var0.run();
            } else {
                Gdx.app.postRunnable(var0);
            }
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
    }

    public vdtt_aa() {
        this.a();
    }

    public final void a() {
        this.b(mConfig.gI().a(0));
        this.c(mConfig.gI().a(1));
    }

    public static vdtt_aa gI() {
        if (h == null) {
            h = new vdtt_aa();
        }
        return h;
    }

    public final void a(boolean var1) {
        this.g = var1;
    }

    public final void c() {
        vdtt_aa.runOnGL(() -> {
            try {
                this.l = false;
                for (int var1 = 0; var1 < this.b.length; ++var1) {
                    if (this.b[var1] == null) continue;
                    this.b[var1].pause();
                }
                this.d();
                this.e();
                this.f();
                if (this.d != null) {
                    this.d.setVolume(0.0f);
                }
            }
            catch (Exception var2) {
                Utlis.a(var2);
            }
        });
    }

    public final void d() {
        vdtt_aa.runOnGL(() -> {
            if (this.i != null) {
                this.i.pause();
            }
        });
    }

    public final void e() {
        vdtt_aa.runOnGL(() -> {
            if (this.j != null && !this.l) {
                this.j.pause();
                this.f = false;
                this.l = true;
            }
        });
    }

    public final void f() {
        vdtt_aa.runOnGL(() -> {
            if (this.c != null) {
                this.c.pause();
            }
        });
    }

    public void a(Sound var1) {
        if (var1 != null) {
            vdtt_aa.runOnGL(() -> {
                try {
                    var1.setVolume(var1.play(), vdtt_aa.g());
                }
                catch (Exception var3) {
                    Utlis.a(var3);
                }
            });
        }
    }

    public void a(Sound var1, float var2) {
        if (var1 != null) {
            vdtt_aa.runOnGL(() -> {
                try {
                    var1.setVolume(var1.play(), vdtt_aa.g(var2));
                }
                catch (Exception var4) {
                    Utlis.a(var4);
                }
            });
        }
    }

    static float g() {
        if (vdtt_aq.a() != null) {
            vdtt_aq.a();
            if (vdtt_aq.b()) {
                return 0.4f;
            }
        }
        return 1.0f;
    }

    private static float g(float var0) {
        if (vdtt_aq.a() != null) {
            vdtt_aq.a();
            if (vdtt_aq.b()) {
                return 0.4f * var0;
            }
        }
        return var0;
    }

    void h() {
        vdtt_aa.runOnGL(() -> {
            try {
                for (int var1 = 0; var1 < this.b.length; ++var1) {
                    if (this.b[var1] == null) continue;
                    this.b[var1].dispose();
                    this.b[var1] = null;
                }
            }
            catch (Exception var2) {
                Utlis.a(var2);
            }
        });
    }

    void i() {
        vdtt_aa.runOnGL(() -> {
            try {
                if (this.i != null) {
                    this.i.dispose();
                    this.i = null;
                }
                if (this.j != null) {
                    this.j.dispose();
                    this.j = null;
                }
                this.j();
            }
            catch (Exception var2) {
                Utlis.a(var2);
            }
        });
    }

    public void j() {
        vdtt_aa.runOnGL(() -> {
            try {
                if (this.c != null) {
                    this.c.dispose();
                    this.c = null;
                }
            }
            catch (Exception var2) {
                Utlis.a(var2);
            }
        });
    }

    public final void a(int var1) {
        try {
            if (!this.a) {
                boolean var2 = this.k != var1;
                this.k = var1;
                if (!var2) {
                    this.k();
                    this.l = false;
                    this.f = false;
                } else {
                    this.c(mConfig.gI().a(1));
                }
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    public final void b(boolean var1) {
        if (!DataCenter.m()) {
            mConfig.gI().a(0, var1);
            vdtt_aa.runOnGL(() -> this.C(var1));
        }
    }

    private void C(boolean var1) {
        block11: {
            try {
                this.h();
                if (!var1) break block11;
                if (Gdx.app.getType() == Application.ApplicationType.iOS) {
                    byte[] var2;
                    try {
                        var2 = Utlis.b(Binary.d("music_35"));
                        Binary.a("music_temp_35.mp3", var2);
                        this.d = Gdx.audio.newMusic(Utlis.i(Binary.a + "/music_temp_35.mp3"));
                    }
                    catch (Exception var6) {
                        Utlis.a(var6);
                    }
                    for (int var3 = 0; var3 < this.b.length; ++var3) {
                        try {
                            var2 = Utlis.b(Binary.d("sound_" + var3));
                            Binary.a("sound_temp_" + var3 + ".mp3", var2);
                            this.b[var3] = Gdx.audio.newSound(Utlis.i(Binary.a + "/sound_temp_" + var3 + ".mp3"));
                            continue;
                        }
                        catch (Exception var5) {
                            Utlis.a(var5);
                        }
                    }
                    return;
                }
                byte[] var2 = Utlis.b(Utlis.h("music/35").readBytes());
                Binary.a("music35.mp3", var2);
                this.d = Gdx.audio.newMusic(Utlis.i(Binary.a + "/music35.mp3"));
                for (int var3 = 0; var3 < this.b.length; ++var3) {
                    try {
                        var2 = Utlis.b(Utlis.h("sound/" + var3).readBytes());
                        Binary.a("sound" + var3 + ".mp3", var2);
                        this.b[var3] = Gdx.audio.newSound(Utlis.i(Binary.a + "/sound" + var3 + ".mp3"));
                        continue;
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                Binary.k("sound");
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public final void c(boolean var1) {
        if (!DataCenter.m()) {
            mConfig.gI().a(1, var1);
            vdtt_aa.runOnGL(() -> this.D(var1));
        }
    }

    private void D(boolean var1) {
        try {
            this.e = -1;
            this.i();
            if (var1) {
                int var2;
                switch (this.k) {
                    case -1: {
                        var2 = 0;
                        break;
                    }
                    default: {
                        return;
                    }
                    case 16: 
                    case 17: 
                    case 18: 
                    case 19: {
                        var2 = 29;
                        break;
                    }
                    case 47: 
                    case 48: 
                    case 49: 
                    case 50: {
                        var2 = 31;
                        break;
                    }
                    case 53: 
                    case 67: {
                        var2 = 32;
                        break;
                    }
                    case 54: {
                        var2 = 33;
                        break;
                    }
                    case 55: {
                        var2 = 14;
                        break;
                    }
                    case 56: {
                        var2 = 30;
                        break;
                    }
                    case 57: 
                    case 75: 
                    case 82: 
                    case 83: {
                        var2 = 9;
                        break;
                    }
                    case 59: {
                        var2 = 12;
                        break;
                    }
                    case 60: {
                        var2 = 10;
                        break;
                    }
                    case 61: {
                        var2 = 17;
                        break;
                    }
                    case 62: {
                        var2 = 5;
                        break;
                    }
                    case 63: {
                        var2 = 5;
                        break;
                    }
                    case 64: 
                    case 74: {
                        var2 = 4;
                        break;
                    }
                    case 65: 
                    case 76: {
                        var2 = 7;
                        break;
                    }
                    case 66: {
                        var2 = 10;
                        break;
                    }
                    case 68: {
                        var2 = 8;
                        break;
                    }
                    case 69: {
                        var2 = 6;
                        break;
                    }
                    case 70: {
                        var2 = 19;
                        break;
                    }
                    case 71: 
                    case 84: {
                        var2 = 18;
                        break;
                    }
                    case 72: {
                        var2 = 19;
                        break;
                    }
                    case 73: 
                    case 88: {
                        var2 = 15;
                        break;
                    }
                    case 77: {
                        var2 = 4;
                        break;
                    }
                    case 78: {
                        var2 = 16;
                        break;
                    }
                    case 79: 
                    case 87: {
                        var2 = 17;
                        break;
                    }
                    case 80: 
                    case 81: {
                        var2 = 13;
                        break;
                    }
                    case 85: {
                        var2 = 1;
                        break;
                    }
                    case 86: {
                        var2 = DataCenter.gI().mapTemplate[this.k].typeArr == 3 ? 36 : 34;
                    }
                }
                if (Gdx.app.getType() == Application.ApplicationType.iOS) {
                    if (var2 >= 0) {
                        byte[] var3 = Utlis.b(Binary.d("music_" + var2));
                        Binary.a("music_temp_" + var2 + ".mp3", var3);
                        this.i = Gdx.audio.newMusic(Utlis.i(Binary.a + "/music_temp_" + var2 + ".mp3"));
                    }
                } else {
                    if (var2 >= 0) {
                        byte[] var3 = Utlis.b(Utlis.h("music/" + var2).readBytes());
                        Binary.a("music" + var2 + ".mp3", var3);
                        this.i = Gdx.audio.newMusic(Utlis.i(Binary.a + "/music" + var2 + ".mp3"));
                    }
                    Binary.k("music");
                }
                this.k();
            }
        }
        catch (Exception var4) {
            Utlis.a(var4);
        }
    }

    public final void k() {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.i != null) {
                        this.i.setVolume(vdtt_aa.g(0.7f));
                        this.i.setLooping(true);
                        this.i.play();
                    }
                }
                catch (Exception var2) {
                    Utlis.a(var2);
                }
            });
        }
    }

    public final void l() {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.c != null && !this.f) {
                        this.c.setVolume(vdtt_aa.g());
                        this.c.setLooping(true);
                        this.c.play();
                        this.f = true;
                        this.l = false;
                    }
                }
                catch (Exception var2) {
                    Utlis.a(var2);
                }
            });
        }
    }

    public final void m() {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.j != null && !this.f) {
                        if (this.k == 69) {
                            this.j.setVolume(vdtt_aa.g());
                        } else {
                            this.j.setVolume(vdtt_aa.g(0.6f));
                        }
                        this.j.setLooping(true);
                        this.j.play();
                        this.f = true;
                        this.l = false;
                    }
                }
                catch (Exception var2) {
                    Utlis.a(var2);
                }
            });
        }
    }

    public final void n() {
        if (!this.a) {
            this.a(this.b[16]);
        }
    }

    public final void a(int var1, int var2, boolean var3) {
        if (!this.a) {
            Sound var4;
            switch (var2) {
                case 0: {
                    var4 = this.b[26];
                    break;
                }
                default: {
                    var4 = this.b[8];
                    break;
                }
                case 2: {
                    var4 = this.b[34];
                    break;
                }
                case 3: {
                    var4 = this.b[35];
                    break;
                }
                case 4: {
                    var4 = this.b[43];
                    break;
                }
                case 5: {
                    var4 = this.b[29];
                    break;
                }
                case 6: {
                    var4 = this.b[23];
                    break;
                }
                case 8: 
                case 39: {
                    var4 = this.b[41];
                    break;
                }
                case 9: 
                case 26: {
                    var4 = this.b[4];
                    break;
                }
                case 10: 
                case 15: 
                case 21: 
                case 24: 
                case 40: 
                case 41: 
                case 46: 
                case 47: 
                case 48: {
                    var4 = this.b[50];
                    break;
                }
                case 11: {
                    var4 = this.b[42];
                    break;
                }
                case 12: {
                    var4 = this.b[44];
                    break;
                }
                case 14: {
                    var4 = this.b[46];
                    break;
                }
                case 17: {
                    var4 = this.b[45];
                    break;
                }
                case 18: {
                    var4 = this.b[47];
                    break;
                }
                case 20: {
                    var4 = this.b[48];
                    break;
                }
                case 22: {
                    var4 = this.b[49];
                    break;
                }
                case 23: {
                    var4 = this.b[52];
                    break;
                }
                case 27: 
                case 44: {
                    var4 = this.b[59];
                    break;
                }
                case 28: 
                case 71: {
                    var4 = this.b[27];
                    break;
                }
                case 29: {
                    var4 = this.b[1];
                    break;
                }
                case 31: 
                case 34: {
                    var4 = this.b[32];
                    break;
                }
                case 32: 
                case 35: 
                case 36: {
                    var4 = this.b[31];
                    break;
                }
                case 33: {
                    var4 = this.b[33];
                    break;
                }
                case 37: {
                    var4 = this.b[57];
                    break;
                }
                case 38: {
                    var4 = this.b[58];
                    break;
                }
                case 42: {
                    var4 = this.b[24];
                    break;
                }
                case 43: {
                    var4 = this.b[60];
                    break;
                }
                case 45: {
                    var4 = this.b[28];
                    break;
                }
                case 49: {
                    var4 = this.b[51];
                    break;
                }
                case 55: {
                    var4 = this.b[54];
                    break;
                }
                case 57: {
                    var4 = this.b[55];
                    break;
                }
                case 58: 
                case 87: {
                    var4 = this.b[61];
                    break;
                }
                case 59: {
                    var4 = this.b[56];
                }
            }
            try {
                if (var4 != null) {
                    if (var3) {
                        this.a(var4);
                        return;
                    }
                    this.a(var4, 0.3f);
                }
            }
            catch (Exception var6) {
                Utlis.a(var6);
            }
        }
    }

    public final void o() {
        if (!this.a) {
            this.a(this.b[0]);
        }
    }

    public final void p() {
        if (!this.a) {
            this.a(this.b[12]);
        }
    }

    public final void q() {
        if (!this.a) {
            this.a(this.b[2]);
        }
    }

    public final void r() {
        if (!this.a) {
            this.a(this.b[62]);
        }
    }

    public final void a(float var1) {
        if (!this.a) {
            vdtt_aa.gI().v();
            if (Char.gI().bt != null) {
                this.a(this.b[64], 0.7f);
            } else if (Char.gI().he == 5) {
                this.a(this.b[70], 0.4f);
            } else {
                this.a(this.b[3], 0.7f);
            }
        }
    }

    public final void s() {
        if (!this.a) {
            this.a(this.b[67], 0.2f);
        }
    }

    public final void a(float var1, boolean var2) {
        if (!this.a) {
            if (var2) {
                this.a(this.b[71], 0.2f);
            } else {
                this.a(this.b[13], 0.2f);
            }
        }
    }

    public final void b(float var1) {
        if (!this.a) {
            this.a(this.b[20], 0.5f);
        }
    }

    public final void t() {
        if (!this.a && !DataCenter.k()) {
            this.a(this.b[37]);
        }
    }

    public final void d(boolean var1) {
        if (!this.a && !DataCenter.k()) {
            this.u();
            if (!var1) {
                this.a(this.b[36]);
            }
        }
    }

    public final void u() {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.b[36] != null) {
                        this.b[36].stop();
                    }
                }
                catch (Exception var2) {
                    Utlis.a(var2);
                }
            });
        }
    }

    public final void c(float var1) {
        if (!this.a) {
            vdtt_aa.gI().v();
            if (Char.gI().bt != null) {
                this.a(this.b[64], 0.7f);
            } else {
                this.a(this.b[17], 0.7f);
            }
        }
    }

    public final void d(float var1) {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.b[38] != null) {
                        this.b[38].stop();
                    }
                }
                catch (Exception var3) {
                    Utlis.a(var3);
                }
                this.a(this.b[40], var1);
            });
        }
    }

    public final void e(float var1) {
        if (!this.a) {
            this.a(this.b[38], var1);
        }
    }

    public final void f(float var1) {
        if (!this.a) {
            this.a(this.b[39], var1);
        }
    }

    public final void v() {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.b[13] != null) {
                        this.b[13].stop();
                    }
                    if (this.b[71] != null) {
                        this.b[71].stop();
                    }
                }
                catch (Exception var2) {
                    Utlis.a(var2);
                }
            });
        }
    }

    public final void w() {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.b[5] != null) {
                        this.b[5].stop();
                    }
                    this.a(this.b[5]);
                }
                catch (Exception var2) {
                    Utlis.a(var2);
                }
            });
        }
    }

    public final void x() {
        if (!this.a) {
            this.a(this.b[18]);
        }
    }

    public final void y() {
        if (!this.a) {
            this.a(this.b[19]);
        }
    }

    public final void z() {
        if (!this.a) {
            this.a(this.b[7]);
        }
    }

    public final void A() {
        if (!this.a) {
            vdtt_aa.runOnGL(() -> {
                try {
                    if (this.d != null) {
                        this.d.setVolume(vdtt_aa.g());
                        this.d.setLooping(true);
                        this.d.play();
                    }
                }
                catch (Exception var2) {
                    Utlis.a(var2);
                }
            });
        }
    }

    public final void B() {
        vdtt_aa.runOnGL(() -> {
            try {
                if (this.d != null) {
                    this.d.stop();
                }
            }
            catch (Exception var2) {
                Utlis.a(var2);
            }
        });
    }
}

