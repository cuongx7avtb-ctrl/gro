/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.GameSrc;
import gro.Graphics;
import gro.Utlis;
import gro.vdtt_cz;
import gro.vdtt_es;
import gro.vdtt_fj;
import gro.vdtt_hf;

public final class vdtt_fi
extends vdtt_es {
    private int L = 0;
    private int M;
    private float N;
    private vdtt_fj[] O;
    private int P = 100;
    private int Q = 20;
    public boolean J;
    public int K;

    public vdtt_fi() {
        super(0, DataCenter.gI().n / 2, DataCenter.gI().o / 2);
        int var3;
        DataCenter.gI();
        DataCenter.gI();
        this.O = new vdtt_fj[7];
        this.P = 100;
        int var1 = 663;
        boolean var2 = false;
        for (var3 = 0; var3 < GameSrc.gI().av.size(); ++var3) {
            vdtt_hf var4 = (vdtt_hf)GameSrc.gI().av.get(var3);
            if (var4.k == 449) {
                var1 = 573;
                break;
            }
            if (var4.k == 450) {
                var1 = 235;
                break;
            }
            if (var4.k == 478) {
                var2 = true;
                var1 = 277;
                break;
            }
            if (var4.k != 479) continue;
            var1 = 1007;
            break;
        }
        for (var3 = 0; var3 < GameSrc.gI().au.size(); ++var3) {
            vdtt_es var6 = (vdtt_es)GameSrc.gI().au.get(var3);
            if (var6.k == 591) {
                var1 = 573;
                break;
            }
            if (var6.k == 592) {
                var1 = 235;
                break;
            }
            if (var6.k == 619) {
                var2 = true;
                var1 = 277;
                break;
            }
            if (var6.k != 621) continue;
            var1 = 1007;
            break;
        }
        if (var2) {
            this.O = new vdtt_fj[2];
        }
        for (var3 = 0; var3 < this.O.length; ++var3) {
            int var5;
            this.O[var3] = new vdtt_fj(this, (double)var3 * (360.0 / (double)this.O.length));
            this.O[var3].a(Utlis.a(this.cx - 70, this.cx + 70), Utlis.a(this.cy - 70, this.cy + 70));
            vdtt_fj var7 = this.O[var3];
            var7.h = var5 = var1 + var3;
        }
    }

    @Override
    public final int minX() {
        return this.cx;
    }

    @Override
    public final int maxX() {
        return this.cx;
    }

    @Override
    public final int minY() {
        return this.cy;
    }

    @Override
    public final int maxY() {
        return this.cy;
    }

    @Override
    public final boolean q() {
        return this.M == 4;
    }

    @Override
    public final void n() {
        this.N = (float)this.L * 2.0f / 30.0f;
        switch (this.M) {
            case 0: {
                boolean var2 = true;
                for (int var3 = 0; var3 < this.O.length; ++var3) {
                    this.O[var3].b();
                    if (this.O[var3].a()) continue;
                    var2 = false;
                }
                if (var2) {
                    this.M = 1;
                    this.L = 0;
                }
                return;
            }
            case 1: {
                boolean var4;
                vdtt_fj var1;
                for (int var5 = 0; var5 < this.O.length; ++var5) {
                    this.O[var5].b();
                    var1 = this.O[var5];
                    var1.g = var4 = this.L % 5 > 2;
                    this.O[var5].b((int)this.O[var5].a + Utlis.a(-3, 3), (int)this.O[var5].b + Utlis.a(-3, 3));
                }
                this.L += 2;
                if (this.L < 40) break;
                boolean var2 = true;
                for (int var3 = 0; var3 < this.O.length; ++var3) {
                    this.O[var3].b();
                    var1 = this.O[var3];
                    var1.g = var4 = false;
                    vdtt_fj var8 = this.O[var3];
                    this.O[var3].c = (double)var8.i.cx + (double)var8.i.P * Math.cos(var8.e);
                    var8.d = (double)var8.i.cy + (double)var8.i.P * Math.sin(var8.e);
                    var8.f = 0;
                    if (this.O[var3].a()) continue;
                    var2 = false;
                }
                if (var2) {
                    this.M = 2;
                    this.L = 0;
                }
                return;
            }
            case 2: {
                for (int var5 = 0; var5 < this.O.length; ++var5) {
                    int var6;
                    this.O[var5].b();
                    vdtt_fj var1 = this.O[var5];
                    var1.f = var6 = 2;
                }
                if (this.P > 50) {
                    this.P -= 4;
                }
                if (this.P <= 50) {
                    this.L += 2;
                }
                if (this.L <= 40) break;
                if (this.P > 0) {
                    this.P -= 2;
                    return;
                }
                this.L = 0;
                this.M = 3;
                return;
            }
            case 3: {
                if (this.L < 30) {
                    this.L += 2;
                    for (int var5 = 0; var5 < this.O.length; ++var5) {
                        boolean var4;
                        vdtt_fj var1 = this.O[var5];
                        var1.g = var4 = this.L % 5 > 2;
                    }
                    return;
                }
                if (!this.J) break;
                boolean var2 = true;
                for (int var3 = 0; var3 < this.O.length; ++var3) {
                    int var7;
                    boolean var4;
                    vdtt_fj var1 = this.O[var3];
                    var1.g = var4 = false;
                    if (this.O[var3].f == 2) {
                        int var6;
                        var1 = this.O[var3];
                        var1.f = var6 = 0;
                        switch (var3) {
                            case 0: {
                                this.O[var3].a(-this.Q, -this.Q);
                                break;
                            }
                            case 1: {
                                this.O[var3].a(DataCenter.gI().n + this.Q, DataCenter.gI().o + this.Q);
                                break;
                            }
                            case 2: {
                                this.O[var3].a(DataCenter.gI().n + this.Q, -this.Q);
                                break;
                            }
                            case 3: {
                                this.O[var3].a(-this.Q, DataCenter.gI().o / 2);
                                break;
                            }
                            case 4: {
                                this.O[var3].a(this.Q, DataCenter.gI().o + this.Q);
                                break;
                            }
                            case 5: {
                                this.O[var3].a(DataCenter.gI().n / 2, -this.Q);
                                break;
                            }
                            case 6: {
                                this.O[var3].a(DataCenter.gI().n / 2, DataCenter.gI().o + this.Q);
                            }
                        }
                    }
                    this.O[var3].b();
                    if (this.K != 2 && this.K != 4) {
                        var1 = this.O[var3];
                        var1.h = var7 = 662;
                    } else {
                        var1 = this.O[var3];
                        var1.h = var7 = 969;
                    }
                    if (this.O[var3].f == 1) continue;
                    var2 = false;
                }
                if (!var2) break;
                this.M = 4;
            }
        }
    }

    public final boolean m() {
        return this.M == 3 && this.L >= 30 && !this.J;
    }

    @Override
    public final void paintTop(Graphics var1) {
        for (int var2 = 0; var2 < this.O.length; ++var2) {
            vdtt_fj var3 = this.O[var2];
            if (var3.i.m()) continue;
            int var4 = var1.e;
            int var5 = var1.f;
            int var6 = var1.k();
            int var7 = var1.l();
            int var8 = var1.h;
            int var9 = var1.i;
            var1.o();
            var1.d(0, 0, DataCenter.gI().n, DataCenter.gI().o);
            if (var3.g) {
                var1.a(1.2f, 0.5f);
            }
            vdtt_cz.a(var1, var3.h, 0, (int)var3.a, (int)var3.b, 3);
            if (var3.g) {
                var1.r();
            }
            var3.i.a(var1, var4, var5);
            var1.d(var6, var7, var8, var9);
        }
    }

    static int a(vdtt_fi var0) {
        return var0.Q;
    }

    static int b(vdtt_fi var0) {
        return var0.P;
    }
}

