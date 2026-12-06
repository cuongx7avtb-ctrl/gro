/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.Graphics;
import gro.mImage;
import gro.vdtt_cz;
import gro.vdtt_es;

public final class vdtt_br
extends vdtt_es {
    private final float J = 0.7f;
    private final float K = 1.0f;
    private float L = 0.7f;
    private int M;
    private boolean N = false;
    private mImage O;
    private mImage P;
    private static vdtt_br Q;

    private vdtt_br() {
        super(0, 0, 0);
    }

    public static vdtt_br gI() {
        if (Q == null) {
            Q = new vdtt_br();
        }
        return Q;
    }

    public final vdtt_br b(int var1, int var2) {
        this.setXY(var1, var2);
        this.l = (byte)3;
        return Q;
    }

    @Override
    public final void paintTop(Graphics var1) {
        if (!this.q()) {
            this.P = vdtt_cz.d(856);
            this.O = vdtt_cz.d(855);
            if (this.P != null && this.O != null) {
                boolean var2;
                if (this.H != 0) {
                    var1.c((float)this.H);
                    this.M = 0;
                    this.n();
                }
                var1.a(this.O, 0, 0, this.O.c, this.O.d, 0, this.cx - 3, this.cy - 3, 6 * DataCenter.gI().r, 6 * DataCenter.gI().r, 0);
                var1.k = var2 = true;
                var1.a(this.P, 0, 0, this.P.c, this.P.d, this.M, this.cx - (int)(28.0f * this.L), this.cy - (int)(28.0f * this.L), (int)(56.0f * this.L * (float)DataCenter.gI().r), (int)(56.0f * this.L * (float)DataCenter.gI().r), 0, 0, 0);
                var1.k = var2 = false;
                if (this.H != 0) {
                    var1.r();
                }
            }
        }
    }

    @Override
    public final void n() {
        if (!this.q()) {
            this.M += 15;
            if (this.M > 360) {
                this.M = 0;
            }
            if (this.N && this.L <= 0.7f || !this.N && this.L >= 1.0f) {
                this.l = (byte)(this.l - 1);
                this.N = !this.N;
            }
            this.L = !this.N ? (float)((double)this.L + 0.03) : (float)((double)this.L - 0.03);
        }
    }
}

