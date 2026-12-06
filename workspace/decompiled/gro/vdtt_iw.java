/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.Entity;
import gro.GameSrc;
import gro.Graphics;
import gro.Mob;
import gro.Utlis;
import gro.vdtt_cz;
import gro.vdtt_hf;
import gro.vdtt_ix;

public final class vdtt_iw
extends Entity {
    public byte k;
    public short l;
    public short m;
    public short n;
    public vdtt_hf o;
    public Mob p;
    public int H;
    private int I;

    public final vdtt_ix m() {
        try {
            return GameSrc.gI().T == null ? null : GameSrc.gI().T[this.l];
        }
        catch (Exception var2) {
            return null;
        }
    }

    public vdtt_iw(int var1) {
        this.l = (short)var1;
        this.H = this.m().c;
    }

    @Override
    public final int minX() {
        return this.cx - this.m().a / 2;
    }

    @Override
    public final int maxX() {
        return this.cx + this.m().a / 2;
    }

    @Override
    public final int minY() {
        return this.cy - this.m().b;
    }

    @Override
    public final int maxY() {
        return this.cy;
    }

    public final void n() {
        try {
            if (this.m().e >= 0) {
                if (this.o == null) {
                    this.o = new vdtt_hf(this.m().e, this.cx, this.cy, -1);
                    this.o.p = this.k == 7;
                    this.o.H = true;
                }
            } else if (this.m().e < -1) {
                if (this.p == null) {
                    this.p = new Mob(-this.m().e);
                    this.p.hp = 1;
                    this.p.at = false;
                    this.p.c(this.cx, this.cy);
                    this.setSize(this.p.getMobTemplate().width, this.p.getMobTemplate().height);
                    this.p.rangeMove = this.p.getMobTemplate().speedMoveByte;
                    this.p.dir = (byte)(Utlis.b() ? 2 : 3);
                } else {
                    this.setXY(this.p.cx, this.p.cy);
                }
            }
            if (this.o != null) {
                if (this.I > 0) {
                    --this.I;
                    return;
                }
                this.o.n();
                if (this.o.m == 0 && this.m().d == 11 && this.I == 0 && Utlis.a(10) != 0) {
                    this.I = Utlis.a(10, 250);
                }
                this.width = this.o.width;
                this.height = this.o.height;
                if (this.o.p()) {
                    this.o = null;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public final void paintTop(Graphics var1) {
        DataCenter.n();
        if (!DataCenter.k() || this.H == 10 || this.H == 5 || this.H == 7) {
            long var2 = System.currentTimeMillis();
            boolean var4 = false;
            if (GameSrc.gI().dD > var2 && DataCenter.gI().currentScreen instanceof GameSrc) {
                if (this.m().c > 5) {
                    return;
                }
                var1.a(0.3f, 0.0f);
            } else if (GameSrc.gI().getMapTemplate().type == 15 && GameSrc.gI().cs == 52) {
                var1.a(0.04f, 0.0f);
                var4 = true;
            }
            if (this.I <= 0) {
                if (this.p != null) {
                    this.p.paintTop(var1);
                } else if (this.o != null) {
                    this.o.paintTop(var1);
                } else if (GameSrc.gI().getMapTemplate().type == 15 && this.l == 394) {
                    if (GameSrc.gI().cs == 140) {
                        vdtt_cz.a(var1, 397, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                    } else if (GameSrc.gI().cs >= 111) {
                        vdtt_cz.a(var1, 398, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                    } else if (GameSrc.gI().cs >= 91) {
                        vdtt_cz.a(var1, 397, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                    } else if (GameSrc.gI().cs >= 71) {
                        vdtt_cz.a(var1, 396, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                    } else if (GameSrc.gI().cs >= 51) {
                        if (GameSrc.gI().cs != 52) {
                            var1.c(-50.0f);
                        }
                        vdtt_cz.a(var1, 395, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                    } else if (GameSrc.gI().cs >= 31) {
                        vdtt_cz.a(var1, 395, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                    } else {
                        vdtt_cz.a(var1, (int)this.l, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                    }
                } else {
                    vdtt_cz.a(var1, (int)this.l, (int)Utlis.a(this.k), (int)this.cx, (int)this.cy, (int)this.m().a, this.m().b, 33);
                }
                if (GameSrc.gI().dD > var2 || GameSrc.gI().getMapTemplate().type == 15 && GameSrc.gI().cs > 20 || var4) {
                    var1.r();
                }
                DataCenter.n();
            }
        }
    }

    @Override
    public final String strTop() {
        return null;
    }

    @Override
    public final String strBottom() {
        return null;
    }

    @Override
    public final void paintBottom(Graphics var1) {
    }

    @Override
    public final int prioritize() {
        return this.H;
    }
}

