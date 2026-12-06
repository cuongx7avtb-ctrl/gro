/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.SelectCharScreen;

final class vdtt_ci {
    public double a;
    public double b;
    int c;
    private int f;
    private int g;
    private float h;
    private double i;
    private double j;
    int d;
    final SelectCharScreen e;

    public vdtt_ci(SelectCharScreen var1, int var2, int var3, int var4) {
        this.e = var1;
        this.c = 1000;
        this.h = 200.0f;
        this.i = 0.0;
        this.j = 500.0;
        this.f = var2;
        this.g = var3;
        this.d = var4;
        switch (var4) {
            case 1: {
                this.j = 1000.0;
                this.h = 200.0f;
                return;
            }
            case 2: {
                this.j = 800.0;
                this.h = 240.0f;
                return;
            }
            case 3: {
                this.j = 700.0;
                this.h = 180.0f;
                return;
            }
            case 4: {
                this.j = 900.0;
                this.h = 220.0f;
            }
        }
    }

    public final void a() {
        this.a = (double)this.f + (double)this.h * Math.cos(this.i);
        this.b = (double)this.g + (double)this.h * Math.sin(this.i);
        ++this.c;
        double var1 = (double)this.c % this.j / this.j;
        this.i = var1 * 2.0 * Math.PI;
    }
}

