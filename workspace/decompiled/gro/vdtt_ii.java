/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Utlis;

public final class vdtt_ii {
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public String j;
    public String k;

    public final boolean a() {
        return this.a == 1 || this.a == 29 || this.a == 2 || this.a == 12 || this.a == 10 || this.a == 49;
    }

    public final int b() {
        try {
            if (this.a == 12 || this.a == 10) {
                return Integer.parseInt(this.k);
            }
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
        return this.c;
    }
}

