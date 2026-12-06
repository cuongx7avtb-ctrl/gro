/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.Utlis;
import gro.vdtt_fi;

final class vdtt_fj {
    double a;
    double b;
    double c;
    double d;
    private double j;
    private double k;
    double e;
    private double l;
    private double m;
    int f;
    boolean g;
    int h;
    final vdtt_fi i;

    public vdtt_fj(vdtt_fi var1, double var2) {
        this.i = var1;
        this.l = 2.0;
        this.e = var2;
        this.m = var2 / 360.0;
        if (Utlis.b()) {
            this.b(Utlis.a(DataCenter.gI().n), Utlis.b() ? -vdtt_fi.a(var1) : DataCenter.gI().o + vdtt_fi.a(var1));
        } else {
            this.b(Utlis.b() ? -vdtt_fi.a(var1) : DataCenter.gI().n + vdtt_fi.a(var1), Utlis.a(DataCenter.gI().o));
        }
    }

    public final void a(int var1, int var2) {
        this.c = var1;
        this.d = var2;
    }

    public final void b(int var1, int var2) {
        this.a = var1;
        this.b = var2;
        if (this.j == 0.0) {
            this.j = var1;
            this.k = var2;
        }
    }

    public final boolean a() {
        if (Utlis.b((int)(this.c - this.a)) <= 0 && Utlis.b((int)(this.d - this.b)) <= 0) {
            this.f = 1;
        }
        return this.f == 0;
    }

    public final void b() {
        if (this.a()) {
            this.a += (this.c - this.a) / 3.0;
            this.b += (this.d - this.b) / 3.0;
        } else if (this.f == 2) {
            this.l = vdtt_fi.b(this.i) > 50 ? (double)0.05f : (double)0.02f;
            this.a = (double)this.i.cx + (double)vdtt_fi.b(this.i) * Math.cos(this.e);
            this.b = (double)this.i.cy + (double)vdtt_fi.b(this.i) * Math.sin(this.e);
            this.m += this.l;
            if (this.m > 1.0) {
                this.m = 0.0;
            }
            this.e = this.m * 2.0 * Math.PI;
        }
    }
}

