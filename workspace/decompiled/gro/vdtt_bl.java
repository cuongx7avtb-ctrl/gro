/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.AppListener;
import gro.Caption;
import gro.Char;
import gro.DataCenter;
import gro.GameSrc;
import gro.Graphics;
import gro.Item;
import gro.ItemCho;
import gro.ItemOption;
import gro.Message;
import gro.PhucLoiScreen;
import gro.SettingsTab;
import gro.Utlis;
import gro.vdtt_al;
import gro.vdtt_ao;
import gro.vdtt_ay;
import gro.vdtt_bm;
import gro.vdtt_bn;
import gro.vdtt_cz;
import gro.vdtt_dd;
import gro.vdtt_ft;
import gro.vdtt_hi;
import gro.vdtt_hm;
import gro.vdtt_hp;
import gro.vdtt_jh;
import gro.vdtt_jo;
import gro.vdtt_jr;
import gro.vdtt_js;
import gro.vdtt_jt;
import gro.vdtt_ju;
import gro.vdtt_jw;
import gro.vdtt_jx;
import gro.vdtt_jy;
import gro.vdtt_kf;
import gro.vdtt_kj;
import gro.vdtt_kk;
import gro.vdtt_kl;
import gro.vdtt_km;
import gro.vdtt_kp;
import gro.vdtt_kr;
import gro.vdtt_ks;
import gro.vdtt_ky;
import gro.vdtt_le;
import gro.vdtt_lj;
import gro.vdtt_ll;
import gro.vdtt_lo;
import gro.vdtt_lq;
import gro.vdtt_ly;
import gro.vdtt_me;
import gro.vdtt_mg;
import gro.vdtt_mh;
import gro.vdtt_mi;
import gro.vdtt_mj;
import gro.vdtt_mk;
import gro.vdtt_ml;
import gro.vdtt_mm;
import gro.vdtt_ms;
import gro.vdtt_mt;
import gro.vdtt_mu;
import gro.vdtt_mv;
import gro.vdtt_mw;
import gro.vdtt_mx;
import gro.vdtt_my;
import gro.vdtt_mz;
import gro.vdtt_na;
import gro.vdtt_nb;
import gro.vdtt_nc;
import gro.vdtt_nd;
import gro.vdtt_ne;
import gro.vdtt_w;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_bl
extends vdtt_al {
    public vdtt_bm l;
    private int K;
    vdtt_ay[] m;
    vdtt_hp[] n;
    private vdtt_hp L;
    public Item H;
    private ItemCho M;
    private Vector N = new Vector();
    private boolean O;
    private int P = -1;
    private vdtt_ay Q;
    public boolean I;
    public static String J = null;

    public vdtt_bl(int var1, int var2, int var3, vdtt_w var4, Item var5) {
        this.a(var1, var2, 1044, var4, var5);
    }

    public vdtt_bl(int var1, int var2, int var3, vdtt_w var4, ItemCho var5) {
        this.M = var5;
        this.a(var1, var2, 1044, var4, var5.item);
    }

    public final void d() {
        this.N.clear();
        this.a(this.cx, this.cy, this.K, this.a, this.H);
    }

    private void a(int var1, int var2, int var3, vdtt_w var4, Item var5) {
        Vector var6 = new Vector();
        if (var5 != null) {
            try {
                String var56;
                this.K = var3;
                this.a = var4;
                this.H = var5;
                this.setXY(var1, var2);
                this.setSize(250, 142);
                Vector<vdtt_ay> var7 = new Vector<vdtt_ay>();
                var7.add(new vdtt_ay(0, 3, 0, 0, "", var4, 100, 52));
                if (var4 instanceof vdtt_jo) {
                    vdtt_jo var8 = (vdtt_jo)var4;
                    if (var8.x() == var8.w()) {
                        this.a(var7, var4, var8);
                    } else if (var8.x() == 0 && var8.ac > 0 && var8.ac < 5) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 164, 15));
                    }
                }
                if (var4 instanceof vdtt_me) {
                    vdtt_me var18 = (vdtt_me)var4;
                    if (var18.x() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.aL, var4, 101, 15));
                    } else if (var18.z() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.aK, var4, 103, 15));
                    }
                } else if (var4 instanceof vdtt_jy) {
                    vdtt_jy var19 = (vdtt_jy)var4;
                    if (var19.D() == 0 && var19.E() == 0 && (var5.i() || var5.id == 435) && var19.U.p()) {
                        if (var19.X == 0) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bk, var4, 105, 15));
                            if (var5.getItemTemplate().type == 10) {
                                if (var5.al()) {
                                    var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bG, var4, 170, 15));
                                } else {
                                    var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.tN, var4, 170, 15));
                                }
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.xg, var4, 171, 15));
                            } else if (var5.id == 345 || var5.id == 1090) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.tN, var4, 170, 15));
                            }
                            if (var5.r()) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.tK, var4, 168, 15));
                            }
                        } else if (var19.X == 1) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bk, var4, 128, 15));
                            if (var5.r()) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.tK, var4, 169, 15));
                            }
                        }
                    }
                    if (var19.D() == 1 && var5.i() && var19.U.p()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bk, var4, 105, 15));
                    }
                } else if (var4 instanceof vdtt_jr) {
                    vdtt_jr var20 = (vdtt_jr)var4;
                    if (var20.C() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 107, 15));
                    } else if (var20.z() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bm, var4, 106, 15));
                    }
                } else if (var4 instanceof vdtt_mu) {
                    vdtt_mu var21 = (vdtt_mu)var4;
                    if (var21.N == 0) {
                        if (var21.C() == 0) {
                            if (var21.V == 1) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 126, 15));
                            }
                        } else if (var21.z() == 0 && !var5.isLock) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 125, 15));
                        }
                    }
                } else if (var4 instanceof vdtt_nd) {
                    vdtt_nd var23 = (vdtt_nd)var4;
                    if (var23.x() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 111, 15));
                    } else if (var23.z() == 0 && var5.p()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 110, 15));
                    }
                } else if (var4 instanceof vdtt_na) {
                    vdtt_na var24 = (vdtt_na)var4;
                    if (var24.x() == 0) {
                        if (var24.P == 1 || var24.P == 3 || var24.P == 4) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 113, 15));
                        }
                    } else if (var24.z() == 0 && var5.t()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 112, 15));
                    }
                } else if (var4 instanceof vdtt_mj) {
                    vdtt_mj var26 = (vdtt_mj)var4;
                    if (var26.x() == 0) {
                        if (var26.P == 1) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 115, 15));
                        }
                    } else if (var26.z() == 0 && var5.B()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 114, 15));
                    }
                } else if (var4 instanceof vdtt_kj) {
                    vdtt_kj var28 = (vdtt_kj)var4;
                    if (var28.x() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 117, 15));
                    } else if (var28.z() == 0 && var5.E()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 116, 15));
                    }
                } else if (var4 instanceof vdtt_nb) {
                    vdtt_nb var30 = (vdtt_nb)var4;
                    if (var30.x() == 0) {
                        if (var30.P == 1 || var30.P == 2) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 119, 15));
                        }
                    } else if (var30.z() == 0 && var5.G()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 118, 15));
                    }
                } else if (var4 instanceof vdtt_ky) {
                    vdtt_ky var32 = (vdtt_ky)var4;
                    if (var32.x() == 0) {
                        if (var32.P == 1 || var32.P == 3) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 167, 15));
                        }
                    } else if (var32.z() == 0 && var5.y() && var5.level >= 14) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 166, 15));
                    }
                } else if (var4 instanceof vdtt_lo) {
                    vdtt_lo var33 = (vdtt_lo)var4;
                    if (var33.x() == 0) {
                        if (var33.P == 1 || var33.P == 3) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 146, 15));
                        }
                    } else if (var33.z() == 0 && var5.A()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 145, 15));
                    }
                } else if (var4 instanceof vdtt_mw) {
                    vdtt_mw var34 = (vdtt_mw)var4;
                    if (var34.x() == 0) {
                        if (var34.P == 1 || var34.P == 2) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 144, 15));
                        }
                    } else if (var34.z() == 0 && var5.H()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 143, 15));
                    }
                } else if (var4 instanceof vdtt_mv) {
                    vdtt_mv var36 = (vdtt_mv)var4;
                    if (var36.x() == 0) {
                        if (var36.P == 1 || var36.P == 2) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 158, 15));
                        }
                    } else if (var36.z() == 0 && var5.I()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 157, 15));
                    }
                } else if (var4 instanceof vdtt_my) {
                    vdtt_my var37 = (vdtt_my)var4;
                    if (var37.x() == 0) {
                        if (var37.P == 1 || var37.P == 2) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 160, 15));
                        }
                    } else if (var37.z() == 0 && var5.J()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 159, 15));
                    }
                } else if (var4 instanceof vdtt_mx) {
                    vdtt_mx var38 = (vdtt_mx)var4;
                    if (var38.x() == 0) {
                        if (var38.P == 1 || var38.P == 2) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 162, 15));
                        }
                    } else if (var38.z() == 0 && var5.K()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 161, 15));
                    }
                } else if (var4 instanceof vdtt_ll) {
                    vdtt_ll var39 = (vdtt_ll)var4;
                    if (var39.x() < 2) {
                        if (var39.P != 1 && var39.P != 2) {
                            if (var39.P == 3) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 121, 15));
                            }
                        } else {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.aL, var4, 122, 15));
                            if (var39.E() == 1) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.gr, var4, 132, 15));
                            }
                        }
                    } else if (var39.x() == 2) {
                        vdtt_ll var9 = (vdtt_ll)var4;
                        if (!var9.J()) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.aL, var4, 101, 15));
                        }
                    } else if (var39.x() == var39.w() && var39.z() == 0 && var5.ac()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 120, 15));
                    }
                } else if (var4 instanceof vdtt_lj) {
                    vdtt_lj var40 = (vdtt_lj)var4;
                    if (var40.x() == 1) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 124, 15));
                    } else if (var40.x() == var40.w() && var40.z() == 0 && !var5.isLock) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 123, 15));
                    }
                } else if (var4 instanceof vdtt_ml) {
                    vdtt_ml var41 = (vdtt_ml)var4;
                    if (var41.x() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 130, 15));
                    } else if (var41.z() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 129, 15));
                    }
                } else if (var4 instanceof vdtt_le) {
                    vdtt_le var42 = (vdtt_le)var4;
                    if (var42.x() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 156, 15));
                    } else if (var42.z() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 155, 15));
                    }
                } else if (var4 instanceof vdtt_jw) {
                    vdtt_jw var43 = (vdtt_jw)var4;
                    if (var43.x() == 0) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 136, 15));
                    } else if ((var43.O == 61 || var43.O == 69) && var43.z() == 0 && var5.P() || (var43.O == 60 || var43.O == 68) && var43.z() == 0 && var5.Q() || (var43.O == 62 || var43.O == 71) && var43.z() == 0 && var5.R() || (var43.O == 63 || var43.O == 70) && var43.z() == 0 && var5.S()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 135, 15));
                    }
                } else if (var4 instanceof vdtt_ks) {
                    vdtt_ks var44 = (vdtt_ks)var4;
                    if (var44.x() == 0) {
                        if (var44.P == 0) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 151, 15));
                            if (!var44.ts) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.u, var4, 152, 15));
                            }
                        }
                    } else if (var44.z() == 0 && (var44.ts ? var44.tsOk(var5) : var5.q())) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 150, 15));
                    }
                } else if (var4 instanceof vdtt_mh) {
                    vdtt_mh var45 = (vdtt_mh)var4;
                    if (var45.x() == 0) {
                        if (var45.Q == 1) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bn, var4, 154, 15));
                        }
                    } else if (var45.z() == 0 && var5.s()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 153, 15));
                    }
                } else if (var4 instanceof vdtt_mz) {
                    vdtt_mz var46 = (vdtt_mz)var4;
                    if (var46.x() != 0 && var46.z() == 0 && var5.F()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 163, 15));
                    }
                } else if (var4 instanceof vdtt_kl) {
                    vdtt_kl var47 = (vdtt_kl)var4;
                    if (var47.x() != 0 && var47.z() == 0 && var5.id == 683) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 163, 15));
                    }
                } else if (var4 instanceof vdtt_kp) {
                    vdtt_kp var48 = (vdtt_kp)var4;
                    if (var48.x() != 0 && var48.z() == 0 && var5.id == 310) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 163, 15));
                    }
                } else if (var4 instanceof vdtt_kk) {
                    vdtt_kk var49 = (vdtt_kk)var4;
                    if (var49.x() != 0 && var49.z() == 0 && var5.D()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 165, 15));
                    }
                } else if (var4 instanceof vdtt_km) {
                    vdtt_km var50 = (vdtt_km)var4;
                    if (var50.x() != 0 && var50.z() == 0 && var5.ab()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 163, 15));
                    }
                } else if (var4 instanceof vdtt_mi) {
                    vdtt_mi var51 = (vdtt_mi)var4;
                    if (var51.x() != 0 && var51.z() == 0 && var5.C()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 163, 15));
                    }
                } else if (var4 instanceof vdtt_ly) {
                    vdtt_ly var52 = (vdtt_ly)var4;
                    if (var52.x() != 0 && var52.z() == 0 && var5.getItemTemplate().type == 12 && var5.h != -1L) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 163, 15));
                    }
                } else if (!(var4 instanceof vdtt_kr)) {
                    vdtt_jh var55;
                    if (var4 instanceof vdtt_kf) {
                        vdtt_kf var53 = (vdtt_kf)var4;
                        if (var53.U == 5 && var53.B() == 0) {
                            if (var53.C() == 4) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.aL, var4, 141, 15));
                            } else if (var53.C() == 3 && var5.id != 160) {
                                var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.gs, var4, 140, 15));
                            }
                        }
                    } else if (var4 instanceof vdtt_nc) {
                        vdtt_nc var54 = (vdtt_nc)var4;
                        if (var54.x() != 0 && var54.z() == 0 && var5.n()) {
                            var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 138, 15));
                        }
                    } else if (var4 instanceof vdtt_jh && (var55 = (vdtt_jh)var4).x() != 0 && var55.z() == 0 && var5.o()) {
                        var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.bI, var4, 139, 15));
                    }
                }
                if (this.M != null) {
                    var7.add(new vdtt_ay(this.width - 51, this.height - 26, 100, 0, Caption.aL, var4, 134, 15));
                }
                if (var7.size() > 6 && this.Q != null) {
                    var7.remove(this.Q);
                }
                this.m = new vdtt_ay[var7.size()];
                for (var2 = 0; var2 < var7.size(); ++var2) {
                    this.m[var2] = (vdtt_ay)var7.elementAt(var2);
                    if (var2 <= 0) continue;
                    this.m[var2].setSize(42, 22);
                    this.m[var2].setXY(this.width - 3 - 47 * var2, this.height - 26);
                }
                if (var4 instanceof vdtt_jt || this.m.length <= 1 && !var5.i()) {
                    this.setSize(220, 120);
                }
                this.m[0].setXY(this.width - 17, 3);
                this.n = vdtt_bl.a(this.m);
                if (var5.i() || var5.level > 0) {
                    this.N.addElement(new vdtt_ft("", -1, -16777216));
                }
                if (var5.h >= 0L) {
                    vdtt_jo var22;
                    var56 = Caption.gt;
                    if (var5.id == 655) {
                        var56 = Caption.qP;
                    }
                    if (var4 instanceof vdtt_me) {
                        var22 = (vdtt_jo)var4;
                        if (var22.x() == 0) {
                            this.N.addElement(new vdtt_ft(var56 + var5.N(), -2560, -16777216));
                        } else {
                            this.N.addElement(new vdtt_ft(var56 + var5.O(), -2560, -16777216));
                        }
                    } else if (var4 instanceof vdtt_ll) {
                        var22 = (vdtt_jo)var4;
                        if (var22.x() == 2) {
                            this.N.addElement(new vdtt_ft(var56 + var5.N(), -2560, -16777216));
                        } else {
                            this.N.addElement(new vdtt_ft(var56 + var5.O(), -2560, -16777216));
                        }
                    } else if (!(var4 instanceof vdtt_jt || var4 instanceof vdtt_js || var4 instanceof vdtt_lq || var4 instanceof PhucLoiScreen || var4 instanceof vdtt_ms || var4 instanceof vdtt_mm || var4 instanceof vdtt_mt || var4 instanceof vdtt_mk)) {
                        if (var4 instanceof vdtt_kf) {
                            vdtt_kf var10 = (vdtt_kf)var4;
                            if (var10.C() == 4) {
                                this.N.addElement(new vdtt_ft(var56 + var5.N(), -2560, -16777216));
                            } else {
                                this.N.addElement(new vdtt_ft(var56 + var5.O(), -2560, -16777216));
                            }
                        } else {
                            this.N.addElement(new vdtt_ft(var56 + var5.O(), -2560, -16777216));
                        }
                    } else {
                        this.N.addElement(new vdtt_ft(var56 + var5.N(), -2560, -16777216));
                    }
                }
                if (var5.getItemTemplate().typeChar > 0 && var5.getItemTemplate().typeChar != Char.gI().sys) {
                    this.N.addElement(new vdtt_ft(Caption.gu + DataCenter.gI().dataNameChar[var5.getItemTemplate().typeChar].name, -65536, -16777216));
                }
                if (var5.getItemTemplate().levelNeed > 1 && !var5.aa()) {
                    if (Char.gI().w() < var5.getItemTemplate().levelNeed) {
                        this.N.addElement(new vdtt_ft(Caption.bu + DataCenter.gI().a(var5.getItemTemplate().levelNeed), -65536, -16777216));
                    } else {
                        this.N.addElement(new vdtt_ft(Caption.bu + DataCenter.gI().a(var5.getItemTemplate().levelNeed), -1, -16777216));
                    }
                }
                if (var5.getItemTemplate().phamChatNeed > 0) {
                    if (Char.gI().an < var5.getItemTemplate().phamChatNeed) {
                        this.N.addElement(new vdtt_ft(Caption.gx + var5.getItemTemplate().phamChatNeed, -65536, -16777216));
                    } else {
                        this.N.addElement(new vdtt_ft(Caption.gx + var5.getItemTemplate().phamChatNeed, -1, -16777216));
                    }
                }
                if (var5.getItemTemplate().gioiTinh < 2 && var5.getItemTemplate().gioiTinh != Char.gI().gioiTinh) {
                    this.N.addElement(new vdtt_ft(Caption.gy + Caption.yN[var5.getItemTemplate().gioiTinh], -65536, -16777216));
                }
                if (!var5.aa()) {
                    if (var5.isLock) {
                        this.N.addElement(new vdtt_ft(Caption.gA, -1, -16777216));
                    } else {
                        this.N.addElement(new vdtt_ft(Caption.gB, -1, -16777216));
                    }
                    if (var5.getItemTemplate().isXepChong && var5.h == -1L) {
                        this.N.addElement(new vdtt_ft(Caption.gE, -1, -16777216));
                    } else if (!var5.i()) {
                        this.N.addElement(new vdtt_ft(Caption.qU, -9942667, -16777216));
                    }
                }
                if (var5.r > 0) {
                    var56 = "";
                    if (var4 instanceof vdtt_jt) {
                        vdtt_jt var27 = (vdtt_jt)var4;
                        boolean var25 = true;
                        switch (var27.a) {
                            case 18: {
                                var56 = Caption.lF;
                                break;
                            }
                            case 32: {
                                var56 = Caption.lH;
                                break;
                            }
                            case 33: {
                                var56 = Caption.lI;
                                break;
                            }
                            case 35: {
                                var56 = Caption.xa;
                                break;
                            }
                            case 36: {
                                var56 = Caption.lG;
                                break;
                            }
                            case 38: {
                                var56 = Caption.lJ;
                                break;
                            }
                            default: {
                                var25 = false;
                            }
                        }
                        if (var25) {
                            this.N.addElement(new vdtt_ft(Utlis.b(var56, Utlis.c(var5.r)), -16711681, -16777216));
                        }
                    } else if (var4 instanceof vdtt_me) {
                        vdtt_me var29 = (vdtt_me)var4;
                        boolean var25 = true;
                        switch (var29.O) {
                            case 18: {
                                var56 = Caption.lF;
                                break;
                            }
                            default: {
                                var25 = false;
                                break;
                            }
                            case 30: {
                                var56 = Caption.xR;
                                break;
                            }
                            case 32: {
                                var56 = Caption.lH;
                                break;
                            }
                            case 33: {
                                var56 = Caption.lI;
                                break;
                            }
                            case 35: {
                                var56 = Caption.xa;
                                break;
                            }
                            case 36: {
                                var56 = Caption.lG;
                                break;
                            }
                            case 38: {
                                var56 = Caption.lJ;
                            }
                        }
                        if (var25) {
                            this.N.addElement(new vdtt_ft(Utlis.b(var56, Utlis.c(var5.r)), -16711681, -16777216));
                        }
                    }
                }
                if (this.M != null) {
                    this.N.addElement(new vdtt_ft(Caption.gF + Utlis.c(this.M.bac), -2560, -16777216));
                } else if (var5.c() > 0) {
                    this.N.addElement(new vdtt_ft(Caption.gF + Utlis.c(var5.e()), -16711681, -16777216));
                } else {
                    this.N.addElement(new vdtt_ft(Caption.gG + var5.g(), -16711681, -16777216));
                }
                if (var5.getItemTemplate().detail.length() > 0) {
                    String[] var35 = var5.getItemTemplate().type == 34 ? vdtt_dd.c(vdtt_dd.d, Caption.nP + " " + var5.getItemTemplate().name, this.width - 30) : vdtt_dd.c(vdtt_dd.d, var5.getItemTemplate().detail, this.width - 30);
                    for (var3 = 0; var3 < var35.length; ++var3) {
                        this.N.addElement(new vdtt_ft(var35[var3], -1, -16777216));
                    }
                }
                if (var5.getItemTemplate().type == 15) {
                    this.N.addElement(new vdtt_ft(Caption.vD, -16751509, -16777216));
                }
                if (var5.nameCreate.length() > 0) {
                    this.N.addElement(new vdtt_ft(Caption.sx + " " + var5.nameCreate, -13139234, -16777216));
                }
                boolean var25 = false;
                Item var31 = Char.gI().arrItemBody[2];
                Item var11 = Char.gI().arrItemBody[4];
                Item var12 = Char.gI().arrItemBody[6];
                Item var13 = Char.gI().arrItemBody[8];
                if (!(var31 == null || var11 == null || var12 == null || var13 == null || var31.id != 923 && var31.id != 609 || var11.id != 924 && var11.id != 624 || var12.id != 925 && var12.id != 639 || var13.id != 926 && var13.id != 654)) {
                    for (var1 = 0; var1 < Char.gI().arrItemBody.length; ++var1) {
                        if (Char.gI().arrItemBody[var1] == null || !Char.gI().arrItemBody[var1].equals(var5)) continue;
                        var25 = true;
                        break;
                    }
                }
                ItemOption[] var14 = var5.L();
                this.a(var14, var6, var25);
                if (var5.id == 295 || var5.id == 296 || var5.id == 297 || var5.id == 771 || var5.id == 776 || var5.id == 781 || var5.id == 786 || var5.id == 1002) {
                    try {
                        Message var15 = Message.c((byte)20);
                        var15.writeShort(var5.id);
                        var15.send();
                        return;
                    }
                    catch (Exception exception) {}
                }
            }
            catch (Exception var17) {
                Utlis.a(var17);
            }
        }
    }

    public final void f() {
        this.O = true;
        if (this.H.getItemTemplate().type == 100) {
            this.setSize(220, 120);
        } else {
            this.setSize(250, 120);
        }
        this.L = new vdtt_hp(1, 4, 4, this.width - 22, 105, 15, 1 + this.N.size());
    }

    @Override
    public final void b(Graphics var1) {
        int var5;
        int var4;
        int var2 = var1.e;
        int var3 = var1.f;
        this.c(var1);
        this.a(var1, this.L);
        if (this.M != null) {
            vdtt_bl.b(var1, this.width - 58, 3, this.M.item, false);
        } else if (this.I) {
            vdtt_bl.b(var1, this.width - 58, 3, this.H, false);
        }
        this.b(var1, 5, 7);
        if (this.H.i() || this.H.level > 0) {
            var4 = 7;
            boolean cloudStars = this.H.halfStars();
            if (this.H.level >= 14) {
                var4 = cloudStars ? (this.H.level + 1) / 2 : this.H.level - 7;
            }
            int starStep = var4 > 9 ? Math.max(9, Math.min(20, (this.width - 16) / var4)) : 20;
            for (var5 = 0; var5 < var4; ++var5) {
                vdtt_cz.a(var1, 440, 0, 6 + var5 * starStep, 22, 6);
                if (this.H.level <= 0) continue;
                if (this.H.level >= 15 && !cloudStars) {
                    if (var5 == this.P) {
                        vdtt_cz.a(var1, 420, 0, 6 + var5 * starStep, 22, 6);
                        continue;
                    }
                    vdtt_cz.a(var1, 440, 0, 6 + var5 * starStep + 1, 23, 6);
                    var1.c(180.0f);
                    vdtt_cz.a(var1, 432 + DataCenter.gI().h / 8 % 4, 0, 6 + var5 * starStep, 22, 6);
                    var1.r();
                    continue;
                }
                if (this.H.level >= 2 && this.H.level / 2 > var5) {
                    if (var5 == this.P) {
                        vdtt_cz.a(var1, 420, 0, 6 + var5 * starStep, 22, 6);
                    } else if (this.H.level >= 14) {
                        vdtt_cz.a(var1, 432 + DataCenter.gI().h / 8 % 4, 0, 6 + var5 * starStep, 22, 6);
                    } else if (this.H.level >= 12) {
                        vdtt_cz.a(var1, 430, 0, 6 + var5 * starStep, 22, 6);
                    } else if (this.H.level >= 10) {
                        vdtt_cz.a(var1, 428, 0, 6 + var5 * starStep, 22, 6);
                    } else if (this.H.level >= 8) {
                        vdtt_cz.a(var1, 426, 0, 6 + var5 * starStep, 22, 6);
                    } else if (this.H.level >= 6) {
                        vdtt_cz.a(var1, 424, 0, 6 + var5 * starStep, 22, 6);
                    } else if (this.H.level >= 4) {
                        vdtt_cz.a(var1, 422, 0, 6 + var5 * starStep, 22, 6);
                    } else {
                        vdtt_cz.a(var1, 420, 0, 6 + var5 * starStep, 22, 6);
                    }
                }
                if (this.H.level % 2 <= 0 || this.H.level / 2 != var5) continue;
                if (var5 == this.P) {
                    vdtt_cz.a(var1, 421, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                if (this.H.level >= 16) {
                    vdtt_cz.a(var1, 433, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                if (this.H.level >= 14) {
                    vdtt_cz.a(var1, 433, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                if (this.H.level >= 12) {
                    vdtt_cz.a(var1, 431, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                if (this.H.level >= 10) {
                    vdtt_cz.a(var1, 429, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                if (this.H.level >= 8) {
                    vdtt_cz.a(var1, 427, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                if (this.H.level >= 6) {
                    vdtt_cz.a(var1, 425, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                if (this.H.level >= 4) {
                    vdtt_cz.a(var1, 423, 0, 6 + var5 * starStep, 22, 6);
                    continue;
                }
                vdtt_cz.a(var1, 421, 0, 6 + var5 * starStep, 22, 6);
            }
        }
        this.a(var1, 0, false);
        if (this.H.getItemTemplate().type == 99 && this.H.strData != null && this.H.strData.length() > 0) {
            ItemOption var6 = this.H.L()[0];
            if (var6.option != null && var6.option.length > 4) {
                vdtt_cz.a(var1, var6.option[4], 0, 40, (this.N.size() - 2) * this.L.h, 0);
            }
        }
        this.a(var1);
        this.a(var1, var2, var3);
        this.L.a(var1);
        this.a(var1, this.m, var2, var3);
        Graphics var7 = var1;
        vdtt_bl var8 = this;
        var3 = var1.e;
        var4 = var1.f;
        this.a(var1, (int)this.cx, (int)this.cy);
        var1.f(-65536);
        if (this.p != null) {
            for (var5 = 0; var5 < var8.p.a.length; ++var5) {
                if (var8.p.a[var5] == null) continue;
                var7.b(var8.p.a[var5].c, var8.p.a[var5].d, var8.p.a[var5].e - var8.p.a[var5].c, var8.p.a[var5].f - var8.p.a[var5].d);
            }
        }
        var8.a(var7, var3, var4);
    }

    public final void a(Graphics var1, int var2, boolean var3) {
        int var4 = this.L.h + 8;
        if (var2 > 0) {
            var4 = this.L.h + 12;
        }
        int var5 = 0;
        for (int var6 = 0; var6 < this.N.size(); ++var6) {
            if (this.L.b(var6)) {
                vdtt_ft var7 = (vdtt_ft)this.N.elementAt(var6);
                if (var2 > 0) {
                    if (var7.b == -1 || var7.a.startsWith(Caption.iL + " ") || var7.a.contains(Caption.qU)) continue;
                    if (var5 >= var2) {
                        return;
                    }
                }
                if (var3 && var7.a.toLowerCase().startsWith(Caption.uX) || !var3) {
                    ++var5;
                    if (var7.d) {
                        vdtt_dd.c(vdtt_dd.e, var1, var7.a, 5, var4, 0, var7.b, var7.c);
                    } else {
                        vdtt_dd.c(vdtt_dd.d, var1, var7.a, 5, var4, 0, var7.b, var7.c);
                    }
                    if (var3) {
                        var4 += this.L.h;
                    }
                }
            }
            if (var3) continue;
            var4 += this.L.h;
        }
    }

    private void a(Vector var1, vdtt_w var2, vdtt_jo var3) {
        block18: {
            block19: {
                block21: {
                    block20: {
                        if (this.H.getItemTemplate().levelNeed > Char.gI().w() || this.H.getItemTemplate().gioiTinh != 2 && this.H.getItemTemplate().gioiTinh != Char.gI().gioiTinh) break block18;
                        if (var3.z() != 0) break block19;
                        if (this.H.m() && Char.gI().an < this.H.getItemTemplate().phamChatNeed) break block18;
                        if (this.H.T()) {
                            if (this.H.getItemTemplate().type != 99 || this.H.strData != null && this.H.strData.length() != 0) {
                                if (this.H.z()) {
                                    var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.xS, var2, 174, 15));
                                } else if (!this.H.i() || !(var2 instanceof vdtt_jx)) {
                                    var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.z, var2, 104, 15));
                                }
                            } else {
                                var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.gM, var2, 131, 15));
                            }
                        }
                        if (this.H.y() || this.H.getItemTemplate().type == 12 || this.H.getItemTemplate().type == 13 || this.H.id == 1175) break block20;
                        byte var4 = this.H.getItemTemplate().type;
                        GameSrc.gI();
                        if (var4 == 14) break block20;
                        var4 = this.H.getItemTemplate().type;
                        GameSrc.gI();
                        if (var4 == 15) break block20;
                        var4 = this.H.getItemTemplate().type;
                        GameSrc.gI();
                        if (var4 != 10) break block21;
                    }
                    if (!this.H.x() && !(var2 instanceof vdtt_jx)) {
                        var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.gN, var2, 127, 15));
                    }
                }
                if ((this.H.id == 923 || this.H.id == 609) && Char.gI().arrItemBody[2] != null || (this.H.id == 924 || this.H.id == 624) && Char.gI().arrItemBody[4] != null || (this.H.id == 925 || this.H.id == 639) && Char.gI().arrItemBody[6] != null || (this.H.id == 926 || this.H.id == 654) && Char.gI().arrItemBody[8] != null) {
                    var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.hC, var2, 173, 15));
                }
                break block18;
            }
            if (var3.z() == 1) {
                var1.add(new vdtt_ay(this.width - 51, this.height - 26, 105, 0, Caption.bm, var2, 108, 15));
            }
        }
        if (!this.H.isLock) {
            var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.A, var2, 109, 15));
        }
        if (this.H.M() >= 2 && this.H.id != 826) {
            var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.B, var2, 102, 15));
        }
        if (this.H.T() && this.H.id != GameSrc.gI().bY) {
            this.Q = new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.cy_, var2, 137, 15);
            var1.add(this.Q);
        }
        if (this.H.id == 910 && this.H.isLock) {
            var1.add(new vdtt_ay(this.width - 51, this.height - 26, 0, 0, Caption.qC, var2, 172, 15));
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void a_() {
        block25: {
            if (this.O) {
                for (var1 = 1; var1 < this.m.length; ++var1) {
                    this.m[var1].b(true);
                }
            }
            vdtt_bl.a(this.m, this.n);
            this.L.a();
            if (DataCenter.gI().h % 5 == 0) {
                if (!(this.H.level >= 8 && this.H.level <= 11 || this.H.level >= 12 && this.H.level <= 16)) {
                    if (this.H.level >= 17) {
                        ++this.P;
                        if (this.P > this.H.level - 8) {
                            this.P = 0;
                        }
                    }
                } else {
                    ++this.P;
                    if (this.P > this.H.level / 2) {
                        this.P = 0;
                    }
                }
            }
            if (vdtt_bl.J != null) {
                var5 = new Item();
                new Item().strData = vdtt_bl.J;
                this.a(var5.L(), new Vector<E>(), true);
                vdtt_bl.J = null;
            }
            DataCenter.gI();
            if (DataCenter.b() || this.a instanceof vdtt_ao && ((vdtt_ao)this.a).a.b == 0 || !this.a.k.equals(this)) break block25;
            var6 = GameSrc.gI().T();
            var2 = this.a.cx + this.cx + this.width + AppListener.gI().m() / 2;
            var3 = this.a.cy + this.cy + this.height;
            switch (GameSrc.gI().idTask) {
                case 1: {
                    if (GameSrc.gI().idStep == 1 && this.H.id == 378) {
                        DataCenter.gI().pointHelper.a(var2 - 70, var3 - 12);
                        DataCenter.gI().pointHelper.b = true;
                        return;
                    }
                }
                default: {
                    break;
                }
                case 4: {
                    if (GameSrc.gI().idStep != 0) break;
                    DataCenter.gI().pointHelper.a(var2 - 70, var3 - 12);
                    DataCenter.gI().pointHelper.b = true;
                    return;
                }
                case 6: {
                    if (GameSrc.gI().idStep < 0 || this.H.id != 380 || var6 == null || Char.gI().cx != var6.g || Char.gI().cy != var6.h) break;
                    DataCenter.gI().pointHelper.a(var2 - 35, var3 - 12);
                    DataCenter.gI().pointHelper.b = true;
                    return;
                }
                case 8: {
                    var4 = Char.gI().C();
                    if (GameSrc.gI().idStep != 9 || var4 == null || this.H.id != var4.id) break;
                    DataCenter.gI().pointHelper.a(var2 - 35, var3 - 12);
                    DataCenter.gI().pointHelper.b = true;
                    return;
                }
                case 9: {
                    if (GameSrc.gI().idStep != 10 || !(this.a instanceof vdtt_na)) break;
                    if (((vdtt_na)this.a).a.b != ((vdtt_na)this.a).w()) ** GOTO lbl-1000
                    if (this.H.getItemTemplate().type != 1 && this.H.getItemTemplate().type != 21) ** GOTO lbl67
                    if (GameSrc.gI().bY == this.H.id) ** GOTO lbl-1000
                    if (this.H.T()) {
                        if (this.H.isLock) {
                            DataCenter.gI().pointHelper.a(var2 - 70, var3 - 12);
                        } else {
                            DataCenter.gI().pointHelper.a(var2 - 105, var3 - 12);
                        }
                    } else if (!this.H.isLock) {
                        DataCenter.gI().pointHelper.a(var2 - 70, var3 - 12);
                    } else lbl-1000:
                    // 3 sources

                    {
                        DataCenter.gI().pointHelper.a(var2 - 35, var3 - 12);
                    }
lbl67:
                    // 5 sources

                    DataCenter.gI().pointHelper.b = true;
                    return;
                }
                case 10: {
                    if (GameSrc.gI().idStep != 5 || !(this.a instanceof vdtt_ml)) break;
                    DataCenter.gI().pointHelper.a(var2 - 70, var3 - 12);
                    DataCenter.gI().pointHelper.b = true;
                    return;
                }
                case 11: {
                    if (!(this.a instanceof vdtt_jy)) break;
                    DataCenter.gI().pointHelper.a(var2 - 35, var3 - 12);
                    DataCenter.gI().pointHelper.b = true;
                }
            }
        }
    }

    @Override
    public final Vector g() {
        Vector<vdtt_hi> var1 = new Vector<vdtt_hi>();
        if (this.O) {
            var1.addElement(this.n[0].a(this.m[0].m, this));
        } else {
            for (int var2 = 0; var2 < this.n.length; ++var2) {
                var1.addElement(this.n[var2].a(this.m[var2].m, this));
            }
        }
        var1.addElement(new vdtt_hi(1010, this.L.cx, this.L.cy, this.L.cx + this.L.width, this.L.cy + this.L.height, this.L, this));
        var1.addElement(new vdtt_hi(1011, 0, 0, this.width, this.height, this.L, this));
        return var1;
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        switch (var1.b) {
            case 100: {
                this.n();
                break;
            }
            case 101: {
                this.n();
                if (this.a instanceof vdtt_me) {
                    vdtt_jo var12 = (vdtt_jo)this.a;
                    var12.H.a(new vdtt_jt(var12.H, this.H, ((vdtt_me)this.a).O));
                    break;
                }
                if (!(this.a instanceof vdtt_ll)) break;
                vdtt_ll var11 = (vdtt_ll)this.a;
                if (var11.a.b == 3) {
                    var11.H.a(new vdtt_jt(var11.H, this.H, 40));
                    break;
                }
                var11.H.a(new vdtt_jt(var11.H, this.H, 6));
                break;
            }
            case 102: {
                this.n();
                vdtt_jo var12 = (vdtt_jo)this.a;
                var12.H.a(new vdtt_mg(var12.H, this.H));
                break;
            }
            case 103: {
                this.n();
                if (this.H.level > 9 && this.H.y()) {
                    DataCenter.gI().currentScreen.c(Caption.bg, -65536);
                    break;
                }
                if (this.a instanceof vdtt_jo) {
                    vdtt_jo var44 = (vdtt_jo)this.a;
                    if (var44.ah != null && var44.ah.m) {
                        GameSrc.gI();
                        GameSrc.a(this.H, false);
                        break;
                    }
                }
                DataCenter.gI().currentScreen.a(Caption.bh, 2000, (vdtt_x)this);
                break;
            }
            case 104: {
                this.n();
                this.l();
                break;
            }
            case 105: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    Message var6 = new Message(113);
                    var6.writeByte(var5.H.id == 435 ? 16 : (int)var5.H.getItemTemplate().type);
                    var6.send();
                }
                catch (Exception var43) {
                    Utlis.a(var43);
                }
                break;
            }
            case 106: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    Message var6 = new Message(115);
                    var6.writeShort(var5.H.index);
                    var6.send();
                }
                catch (Exception var42) {
                    Utlis.a(var42);
                }
                break;
            }
            case 107: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    Message var6 = new Message(114);
                    var6.writeShort(var5.H.index);
                    var6.send();
                }
                catch (Exception var41) {
                    Utlis.a(var41);
                }
                break;
            }
            case 108: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    Message var6 = new Message(112);
                    var6.writeByte(var5.H.index);
                    var6.send();
                }
                catch (Exception var40) {
                    Utlis.a(var40);
                }
                break;
            }
            case 109: {
                this.n();
                Item var14 = this.H;
                if ((var14.id < 5 || var14.id > 11) && var14.id != 231 && var14.id != 176 && var14.id != 160 && var14.id != 161 && var14.id != 169 && var14.id != 170 && var14.id != 156 && var14.id != 157 && var14.id != 158 && var14.id != 159 && var14.id != 162 && var14.id != 823 && var14.id != 166 && var14.id != 168 && var14.id != 182 && var14.id != 183 && var14.id != 184 && var14.id != 177) {
                    this.m();
                    break;
                }
                DataCenter.gI().currentScreen.a(Caption.gO + this.H.getItemTemplate().name + Caption.eu, 2005, (vdtt_x)this);
                break;
            }
            case 110: {
                this.n();
                this.N();
                break;
            }
            case 111: {
                this.n();
                this.O();
                break;
            }
            case 112: {
                this.n();
                this.x();
                break;
            }
            case 113: {
                this.n();
                this.y();
                break;
            }
            case 114: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_mj var47 = (vdtt_mj)var5.a;
                    Item[] var7 = var47.a(var5.H);
                    vdtt_bl.a(var47.N[0]);
                    var47.N[0] = var5.H;
                    var7[var5.H.index] = null;
                }
                catch (Exception var39) {
                    Utlis.a(var39);
                }
                break;
            }
            case 115: {
                this.n();
                this.z();
                break;
            }
            case 116: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_kj var46 = (vdtt_kj)var5.a;
                    Item[] var7 = var46.a(var5.H);
                    if (var5.H.getItemTemplate().type == 25) {
                        vdtt_bl.a(var46.N[2]);
                        var46.N[2] = var5.H;
                        var7[var5.H.index] = null;
                        break;
                    }
                    if (var5.H.level > 0) {
                        vdtt_bl.a(var46.N[0]);
                        var46.N[0] = var5.H;
                        var7[var5.H.index] = null;
                        break;
                    }
                    vdtt_bl.a(var46.N[1]);
                    var46.N[1] = var5.H;
                    var7[var5.H.index] = null;
                }
                catch (Exception var38) {
                    Utlis.a(var38);
                }
                break;
            }
            case 117: {
                this.n();
                this.A();
                break;
            }
            case 118: {
                this.n();
                this.D();
                break;
            }
            case 119: {
                this.n();
                this.E();
                break;
            }
            case 120: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_ll var11 = (vdtt_ll)var5.a;
                    if (var11.N != null) {
                        Char.gI().arrItemBag[var11.N.index] = var11.N;
                    }
                    var11.N = var5.H;
                    Char.gI().arrItemBag[var5.H.index] = null;
                    boolean var9 = true;
                    var11.f(1);
                }
                catch (Exception var37) {
                    Utlis.a(var37);
                }
                break;
            }
            case 121: {
                this.n();
                vdtt_ll var11 = (vdtt_ll)this.a;
                Char.gI().arrItemBag[var11.N.index] = var11.N;
                var11.N = null;
                break;
            }
            case 122: {
                this.n();
                vdtt_ll var13 = (vdtt_ll)this.a;
                boolean var9 = true;
                var13.b(true, var13.V[var13.W]);
                break;
            }
            case 123: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_lj var10 = (vdtt_lj)var5.a;
                    if (var10.S != null) {
                        Char.gI().arrItemBag[var10.S.index] = var10.S;
                    }
                    var10.S = var5.H;
                    Char.gI().arrItemBag[var5.H.index] = null;
                }
                catch (Exception var36) {
                    Utlis.a(var36);
                }
                break;
            }
            case 124: {
                this.n();
                vdtt_lj var10 = (vdtt_lj)this.a;
                Char.gI().arrItemBag[var10.S.index] = var10.S;
                var10.S = null;
                break;
            }
            case 125: {
                this.n();
                this.P();
                break;
            }
            case 126: {
                this.n();
                this.Q();
                break;
            }
            case 127: {
                this.n();
                if (this.H.i() && !this.H.isLock) {
                    DataCenter.gI().currentScreen.a(Caption.ch, 2002, (vdtt_x)this);
                    break;
                }
                this.R();
                break;
            }
            case 128: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    Message var6 = new Message(37);
                    var6.writeByte(var5.H.id == 435 ? 16 : (int)var5.H.getItemTemplate().type);
                    var6.send();
                }
                catch (Exception var35) {
                    Utlis.a(var35);
                }
                break;
            }
            case 129: {
                this.n();
                this.S();
                break;
            }
            case 130: {
                this.n();
                this.U();
                break;
            }
            case 131: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    Message var6 = new Message(-3);
                    var6.writeShort(var5.H.index);
                    var6.send();
                }
                catch (Exception var34) {
                    Utlis.a(var34);
                }
                break;
            }
            case 132: {
                this.n();
                vdtt_ll var13 = (vdtt_ll)this.a;
                boolean var9 = true;
                var13.a(true, var13.V[var13.W]);
                break;
            }
            case 134: {
                this.n();
                DataCenter.gI().currentScreen.a(Caption.gQ + Utlis.c(this.M.bac) + Caption.eu, Caption.bY, 2003, 2004, this);
                break;
            }
            case 135: {
                this.n();
                this.T();
                break;
            }
            case 136: {
                this.n();
                this.V();
                break;
            }
            case 137: {
                this.n();
                GameSrc.gI().a(this.H.id, true);
                break;
            }
            case 138: {
                this.n();
                this.B();
                break;
            }
            case 139: {
                this.n();
                this.C();
                break;
            }
            case 140: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_kf var45 = (vdtt_kf)var5.a;
                    Message var4 = Message.c((byte)-90);
                    var4.writeShort(var45.X.indexOf(var5.H));
                    var4.send();
                }
                catch (Exception var45) {}
                break;
            }
            case 141: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    ((vdtt_kf)var5.a).a(var5.H);
                }
                catch (Exception var45) {}
                break;
            }
            case 143: {
                this.n();
                this.F();
                break;
            }
            case 144: {
                this.n();
                this.G();
                break;
            }
            case 145: {
                this.n();
                this.X();
                break;
            }
            case 146: {
                this.n();
                this.Y();
                break;
            }
            case 149: {
                this.n();
                this.l();
                break;
            }
            case 150: {
                this.n();
                this.o();
                break;
            }
            case 151: {
                this.n();
                this.p();
                break;
            }
            case 152: {
                this.n();
                vdtt_ks var15 = (vdtt_ks)this.a;
                var15.b(this.H);
                var15.C();
                break;
            }
            case 153: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_mh var50 = (vdtt_mh)var5.a;
                    Item[] var7 = var50.a(var5.H);
                    vdtt_bl.a(var50.N[0]);
                    var50.N[0] = var5.H;
                    var50.C();
                    var7[var5.H.index] = null;
                }
                catch (Exception var31) {
                    Utlis.a(var31);
                }
                break;
            }
            case 154: {
                this.n();
                this.q();
                break;
            }
            case 155: {
                this.n();
                this.Z();
                break;
            }
            case 156: {
                this.n();
                this.aa();
                break;
            }
            case 157: {
                this.n();
                this.H();
                break;
            }
            case 158: {
                this.n();
                this.I();
                break;
            }
            case 159: {
                this.n();
                this.J();
                break;
            }
            case 160: {
                this.n();
                this.K();
                break;
            }
            case 161: {
                this.n();
                this.L();
                break;
            }
            case 162: {
                this.n();
                this.M();
                break;
            }
            case 163: {
                this.n();
                this.v();
                break;
            }
            case 164: {
                this.n();
                this.w();
                break;
            }
            case 165: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_kk var49 = (vdtt_kk)var5.a;
                    Item[] var7 = var49.a(var5.H);
                    if (var5.H.id == 684) {
                        vdtt_bl.a(var49.aa[2]);
                        var49.aa[2] = var5.H;
                        var7[var5.H.index] = null;
                    } else if (var5.H.level > 0) {
                        vdtt_bl.a(var49.aa[0]);
                        var49.aa[0] = var5.H;
                    } else {
                        vdtt_bl.a(var49.aa[1]);
                        var49.aa[1] = var5.H;
                    }
                    var7[var5.H.index] = null;
                }
                catch (Exception var30) {
                    Utlis.a(var30);
                }
                break;
            }
            case 166: {
                this.n();
                vdtt_bl var5 = this;
                try {
                    vdtt_ky var48 = (vdtt_ky)var5.a;
                    Item[] var7 = var48.a(var5.H);
                    if (var5.H.y() && var5.H.level >= 14) {
                        if (var48.N[0] == null) {
                            var48.N[0] = var5.H;
                        } else if (var48.O[0] == null) {
                            var48.O[0] = var5.H;
                        } else {
                            Char.gI().i((int)var48.O[0].w)[var48.O[0].index] = var48.O[0];
                            var48.O[0] = var5.H;
                        }
                    }
                    var7[var5.H.index] = null;
                }
                catch (Exception var29) {
                    Utlis.a(var29);
                }
                break;
            }
            case 167: {
                this.n();
                this.W();
                break;
            }
            case 168: {
                this.H.w = 2;
                GameSrc.gI().a(new vdtt_ju(GameSrc.gI(), this.H));
                break;
            }
            case 169: {
                this.H.w = 3;
                GameSrc.gI().a(new vdtt_ju(GameSrc.gI(), this.H));
                break;
            }
            case 170: {
                this.n();
                if (this.H.id == 345 || this.H.id == 1090) {
                    int[] trainCost = vdtt_bl.trainingUpgradeCost(this.H.level);
                    if (trainCost == null) {
                        DataCenter.gI().currentScreen.c("\u0110\u00e3 \u0111\u1ea1t c\u1ea5p t\u1ed1i \u0111a", -2560);
                        return;
                    }
                    DataCenter.gI().currentScreen.a("N\u00e2ng c\u1ea5p " + this.H.getItemTemplate().name + " l\u00ean c\u1ea5p " + (this.H.level + 1) + " s\u1ebd ti\u00eau hao " + Utlis.k(trainCost[0]) + " zeni v\u00e0 " + Utlis.k(trainCost[1]) + " ballz, b\u1ea1n c\u00f3 mu\u1ed1n ti\u1ebfp t\u1ee5c kh\u00f4ng?", 2007, (vdtt_x)this);
                    return;
                }
                if (!this.H.al()) {
                    int[] cloudCost = vdtt_bl.cloudUpgradeCost(this.H.id);
                    if (cloudCost == null) {
                        DataCenter.gI().currentScreen.c(Caption.xf, -2560);
                        return;
                    }
                    DataCenter.gI().currentScreen.a("N\u00e2ng c\u1ea5p c\u00e2n \u0111\u1ea9u v\u00e2n s\u1ebd ti\u00eau hao " + Utlis.k(cloudCost[0]) + " zeni v\u00e0 " + Utlis.k(cloudCost[1]) + " Ki c\u00e2n \u0111\u1ea9u v\u00e2n, b\u1ea1n c\u00f3 mu\u1ed1n ti\u1ebfp t\u1ee5c kh\u00f4ng?", 2007, (vdtt_x)this);
                    return;
                }
                ItemOption[] var16 = this.H.L();
                for (var3 = 0; var3 < var16.length; ++var3) {
                    if (var16[var3].option[0] != 413 || var16[var3].option[1] == var16[var3].f()) continue;
                    DataCenter.gI().currentScreen.c(Caption.xd, -65536);
                    return;
                }
                int var17 = 0;
                switch (this.H.id) {
                    case 189: {
                        var17 = 150;
                        break;
                    }
                    case 276: {
                        var17 = 300;
                        break;
                    }
                    case 306: {
                        var17 = 450;
                        break;
                    }
                    case 476: {
                        var17 = 600;
                        break;
                    }
                    case 477: {
                        var17 = 800;
                        break;
                    }
                    case 478: {
                        var17 = 1000;
                        break;
                    }
                    case 479: {
                        var17 = 1200;
                        break;
                    }
                    case 480: {
                        var17 = 1400;
                        break;
                    }
                    case 481: {
                        var17 = 1600;
                        break;
                    }
                    case 482: {
                        var17 = 1800;
                        break;
                    }
                    case 483: {
                        var17 = 2000;
                        break;
                    }
                    case 484: {
                        DataCenter.gI().currentScreen.c(Caption.xf, -2560);
                        return;
                    }
                }
                DataCenter.gI().currentScreen.a(Utlis.b(Caption.xe, Utlis.k(var17)), 2007, (vdtt_x)this);
                break;
            }
            case 171: {
                this.n();
                try {
                    Message.c((byte)12).send();
                }
                catch (Exception exception) {}
                break;
            }
            case 172: {
                this.n();
                var2 = this.H.M() / 70;
                if (this.H.M() % 70 != 0) {
                    ++var2;
                }
                DataCenter.gI().currentScreen.a(Caption.qC + " " + this.H.M() + " " + this.H.getItemTemplate().name.toLowerCase() + " " + Utlis.b(Caption.xh, Utlis.c(var2)), 2001, (vdtt_x)this);
                break;
            }
            case 173: {
                this.n();
                DataCenter.gI().currentScreen.a(Caption.xi, 2008, (vdtt_x)this);
                break;
            }
            case 174: {
                Item var21;
                String var18 = "";
                ItemOption var19 = this.H.L()[0];
                for (int var20 = 0; var20 < Char.gI().arrItemBody.length; ++var20) {
                    ItemOption[] var22;
                    var21 = Char.gI().arrItemBody[var20];
                    if (var21 == null || var21.getItemTemplate().type != 2 && var21.getItemTemplate().type != 4 && var21.getItemTemplate().type != 6 && var21.getItemTemplate().type != 8 || (var22 = var21.L()) == null) continue;
                    String var23 = "";
                    for (int var24 = 0; var24 < var22.length; ++var24) {
                        if (var22[var24].getItemOptionTemplate().type != var19.getItemOptionTemplate().type) continue;
                        var23 = var23 + Caption.xT + " " + var22[var24].d() + ",";
                    }
                    if (var23.endsWith(",")) {
                        var23 = var23.substring(0, var23.length() - 1);
                    }
                    if (var23.length() <= 0) continue;
                    var18 = var18 + Caption.xT + " " + var21.getItemTemplate().name + "," + var23 + ";";
                }
                if (var18.endsWith(";")) {
                    var18 = var18.substring(0, var18.length() - 1);
                }
                if (var18.length() > 0) {
                    var21 = this.H;
                    this.n();
                    GameSrc var51 = GameSrc.gI();
                    vdtt_w var52 = var51.c;
                    if (!(var52 instanceof vdtt_jo)) break;
                    vdtt_jo var53 = (vdtt_jo)var52;
                    var53.a(var21, var18);
                    break;
                }
                this.n();
                DataCenter.gI().currentScreen.c(this.H.getItemTemplate().detail, -1);
                break;
            }
            case 2000: {
                GameSrc.gI();
                GameSrc.a(this.H, false);
                break;
            }
            case 2001: {
                GameSrc.gI().a(this.H);
                break;
            }
            case 2002: {
                this.R();
                break;
            }
            case 2003: {
                vdtt_bl var5 = this;
                try {
                    Message var6 = new Message(98);
                    var6.writeLong(var5.M.id);
                    var6.send();
                    break;
                }
                catch (Exception var27) {
                    Utlis.a(var27);
                }
            }
            default: {
                break;
            }
            case 2005: {
                this.m();
                break;
            }
            case 2006: {
                this.k();
                break;
            }
            case 2007: {
                try {
                    Message var27 = Message.c((byte)(this.H.id == 345 || this.H.id == 1090 ? 16 : 11));
                    var27.writeByte(1);
                    var27.send();
                }
                catch (Exception exception) {}
                break;
            }
            case 2008: {
                try {
                    Message var4 = new Message(104);
                    var4.writeShort(this.H.index);
                    var4.send();
                    break;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        if (var1.b == 1010 || var1.b == 1011) {
            // empty if block
        }
    }

    private void k() {
        if (!GameSrc.gI().ac()) {
            SettingsTab.K().b(false);
            try {
                Message var1 = new Message(111);
                var1.writeShort(this.H.index);
                var1.send();
            }
            catch (Exception var2) {
                Utlis.a(var2);
            }
        }
    }

    private static int[] trainingUpgradeCost(int level) {
        int[] nArray;
        int[] var1 = new int[]{750, 1500, 2250, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000, 12000, 18000, 20000, 25000, 30000};
        int[] var2 = new int[]{100000, 200000, 400000, 800000, 1500000, 2500000, 4000000, 6000000, 9000000, 13000000, 18000000, 25000000, 35000000, 50000000, 70000000, 100000000};
        if (level >= 0 && level < var1.length) {
            int[] nArray2 = new int[2];
            nArray2[0] = var1[level];
            nArray = nArray2;
            nArray2[1] = var2[level];
        } else {
            nArray = null;
        }
        return nArray;
    }

    private static int[] cloudUpgradeCost(int cloudId) {
        switch (cloudId) {
            case 189: {
                return new int[]{750, 200};
            }
            case 276: {
                return new int[]{1500, 500};
            }
            case 306: {
                return new int[]{2250, 1000};
            }
            case 476: {
                return new int[]{3000, 1500};
            }
            case 477: {
                return new int[]{4000, 2000};
            }
            case 478: {
                return new int[]{5000, 2500};
            }
            case 479: {
                return new int[]{6000, 3000};
            }
            case 480: {
                return new int[]{7000, 3500};
            }
            case 481: {
                return new int[]{8000, 4000};
            }
            case 482: {
                return new int[]{9000, 4500};
            }
            case 483: {
                return new int[]{10000, 5000};
            }
            case 484: {
                return new int[]{12000, 6500};
            }
            case 1171: {
                return new int[]{18000, 9000};
            }
            case 1172: {
                return new int[]{20000, 11000};
            }
            case 1173: {
                return new int[]{25000, 15000};
            }
        }
        return null;
    }

    public final void b(Graphics var1, int var2, int var3) {
        if (this.H.level > 0) {
            String var4 = this.H.getItemTemplate().name + " (" + this.H.ah() + ")";
            if (this.H.level >= 15) {
                vdtt_dd.a(vdtt_dd.f, var1, var4, var2 + 1, var3 + 1, 0, -16777216, 2, 1, 2, 1);
                vdtt_dd.a(vdtt_dd.f, var1, var4, var2, var3, 0, vdtt_bl.a(this.H.level), 2, 1, 2, 1);
            } else if (this.H.level == 14) {
                vdtt_dd.a(vdtt_dd.f, var1, var4, var2 + 1, var3, 0, -10026109, 2, 1, 0, 1);
                vdtt_dd.a(vdtt_dd.f, var1, var4, var2, var3, 0, vdtt_bl.a(this.H.level), 2, 0, 2, 1);
            } else if (this.H.level >= 12) {
                vdtt_dd.a(vdtt_dd.f, var1, var4, var2 + 1, var3, 0, -16702647, 2, 1, 0, 1);
                vdtt_dd.a(vdtt_dd.f, var1, var4, var2, var3, 0, vdtt_bl.a(this.H.level), 3, 0);
            } else {
                if (this.H.level < 8) {
                    vdtt_dd.b(vdtt_dd.f, var1, var4, var2, var3, 0, vdtt_bl.a(this.H.level), 0);
                    return;
                }
                vdtt_dd.a(vdtt_dd.f, var1, var4, var2, var3, 0, vdtt_bl.a(this.H.level), 3, 0);
            }
        } else {
            if (this.H.id == 826 && this.H.isLock) {
                vdtt_dd.b(vdtt_dd.f, var1, Utlis.b(Caption.vP, Utlis.c(this.H.M())), var2, var3, 0, -1, -16777216);
                return;
            }
            if (this.H.ae()) {
                vdtt_dd.b(vdtt_dd.f, var1, Utlis.c(this.H.M()) + " " + this.H.getItemTemplate().name, var2, var3, 0, -1, -16777216);
                return;
            }
            vdtt_dd.b(vdtt_dd.f, var1, this.H.getItemTemplate().name, var2, var3, 0, -1, -16777216);
        }
    }

    private static int a(int var0) {
        if (var0 >= 15) {
            return -8323328;
        }
        if (var0 >= 14) {
            return -2531077;
        }
        if (var0 >= 12) {
            return -10901507;
        }
        if (var0 >= 10) {
            return -59610;
        }
        if (var0 >= 8) {
            return -130396;
        }
        if (var0 >= 6) {
            return -1909717;
        }
        return var0 >= 4 ? -286419 : -1;
    }

    private static String a(int var0, int var1) {
        try {
            switch (var0) {
                case 0: {
                    return Caption.yM[3] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[4] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 1: {
                    return Caption.aJ + " (" + Caption.yJ[var1 - 1] + ") " + Caption.aP + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 2: {
                    return Caption.yM[7] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[8] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 3: {
                    return Caption.yM[0] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[4] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 4: {
                    return Caption.yM[0] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[3] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 5: {
                    return Caption.yM[6] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[9] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 6: {
                    return Caption.yM[5] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[9] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 7: {
                    return Caption.yM[2] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[8] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 8: {
                    return Caption.yM[2] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[7] + " (" + Caption.yJ[var1 - 1] + ")";
                }
                case 9: {
                    return Caption.yM[6] + " (" + Caption.yJ[var1 - 1] + "), " + Caption.yM[5] + " (" + Caption.yJ[var1 - 1] + ")";
                }
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
        return "";
    }

    private void l() {
        if (this.H.ad()) {
            vdtt_jo var1 = (vdtt_jo)this.a;
            var1.H.a(new vdtt_ne(var1.H, this.H));
        } else if (this.H.i() && !this.H.isLock) {
            DataCenter.gI().currentScreen.a(Caption.bl, 2001, (vdtt_x)this);
        } else if (this.H.getItemTemplate().type == 37) {
            Item var7 = Char.gI().arrItemBody[13];
            if (var7 == null) {
                DataCenter.gI().currentScreen.c(Caption.xW, -1);
                return;
            }
            int var2 = 0;
            switch (this.H.id) {
                case 1058: 
                case 1059: 
                case 1060: 
                case 1061: 
                case 1062: {
                    var2 = 465;
                    break;
                }
                case 1063: 
                case 1064: 
                case 1065: 
                case 1066: 
                case 1067: {
                    var2 = 466;
                    break;
                }
                case 1068: 
                case 1069: 
                case 1070: 
                case 1071: 
                case 1072: {
                    var2 = 467;
                    break;
                }
                case 1073: 
                case 1074: 
                case 1075: 
                case 1076: 
                case 1077: {
                    var2 = 468;
                }
            }
            ItemOption var3 = this.H.L()[0];
            ItemOption[] var4 = var7.L();
            ItemOption var5 = null;
            if (var4 != null) {
                for (int var6 = 0; var6 < var4.length; ++var6) {
                    if (var4[var6].option[0] != var2) continue;
                    var5 = var4[var6];
                    break;
                }
            }
            if (var5 == null || var3.option[0] == var5.f()) {
                GameSrc.gI().a(this.H);
                return;
            }
            String var8 = this.H.getItemTemplate().name.split(":")[0];
            DataCenter.gI().currentScreen.a(var8 + Utlis.b(Caption.xX, var8), 2001, (vdtt_x)this);
        } else {
            GameSrc.gI().a(this.H);
        }
    }

    private void m() {
        if (!SettingsTab.K().G()) {
            this.k();
        } else {
            DataCenter.gI().currentScreen.a(Caption.mT, 2006, 2004, this);
        }
    }

    private void n() {
        this.a.b(this);
        if (this.l != null) {
            this.a.b(this.l);
        }
    }

    private void o() {
        try {
            int var5;
            vdtt_ks var1 = (vdtt_ks)this.a;
            Item[] var2 = var1.a(this.H);
            if (var1.ts) {
                if (var1.tsAdd(this.H)) {
                    var2[this.H.index] = null;
                } else {
                    DataCenter.gI().currentScreen.c(Caption.qp, -65536);
                }
                return;
            }
            int var3 = 0;
            for (int var4 = 0; var4 < var1.O.length; ++var4) {
                if (var1.O[var4] == null) continue;
                ++var3;
                if (var1.O[var4].id != this.H.id) continue;
                DataCenter.gI().currentScreen.c(this.H.getItemTemplate().name + " " + Caption.pr, -65536);
                return;
            }
            boolean var7 = false;
            for (var5 = 0; var5 < var1.O.length; ++var5) {
                if (var1.O[var5] != null) continue;
                var7 = true;
                break;
            }
            if (var7 && var3 < var1.maxGhep()) {
                for (var5 = 0; var5 < var1.O.length; ++var5) {
                    if (var1.O[var5] != null) continue;
                    var1.O[var5] = this.H;
                    break;
                }
                var1.b(var1.N[0]);
                var1.C();
                var2[this.H.index] = null;
            } else {
                DataCenter.gI().currentScreen.c(Caption.qp, -65536);
            }
        }
        catch (Exception var6) {
            Utlis.a(var6);
        }
    }

    private void p() {
        vdtt_ks var1 = (vdtt_ks)this.a;
        Item[] var2 = var1.O;
        for (int var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        if (var1.ts) {
            var1.tsRefresh();
            return;
        }
        var1.b(var1.R);
        var1.C();
    }

    private void q() {
        Item[] var1 = ((vdtt_mh)this.a).N;
        for (int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null || !var1[var2].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var1[var2] = null;
            return;
        }
    }

    private void v() {
        try {
            int var3;
            Item[] var1;
            vdtt_jo var2;
            if (!(this.a instanceof vdtt_mz && this.H.getItemTemplate().type == 12 || this.a instanceof vdtt_mi && this.H.C())) {
                var2 = (vdtt_jo)this.a;
                var1 = var2.a(this.H);
                if (this.H.i()) {
                    vdtt_bl.a(var2.aa[0]);
                    var2.aa[0] = this.H;
                } else {
                    boolean var4 = false;
                    for (var3 = 0; var3 < var2.aa.length; ++var3) {
                        if (var2.aa[var3] != null) {
                            continue;
                        }
                        var2.aa[var3] = this.H;
                        var4 = true;
                        break;
                    }
                    if (!var4) {
                        DataCenter.gI().currentScreen.c(Caption.gR, -65536);
                        return;
                    }
                }
            } else {
                var2 = (vdtt_jo)this.a;
                var1 = var2.a(this.H);
                vdtt_bl.a(var2.ab[0]);
                var2.ab[0] = this.H;
            }
            var1[this.H.index] = null;
            if (!(this.a instanceof vdtt_ju)) {
                if (this.a instanceof vdtt_mi) {
                    vdtt_mi var12 = (vdtt_mi)this.a;
                    if (var12.ab[0] != null) {
                        int var9;
                        var12.R.clear();
                        Item var5 = var12.ab[0].a();
                        var5.a(0);
                        ItemOption[] var6 = var5.L();
                        Vector<String> var7 = new Vector<String>();
                        for (var3 = 0; var3 < var6.length; ++var3) {
                            if (!var6[var3].l()) continue;
                            var12.R.add(var6[var3]);
                            var7.add(DataCenter.gI().itemTemplate[var6[var3].h()].name);
                        }
                        String[] stringArray = new String[var7.size() + 1];
                        String[] var8 = stringArray;
                        stringArray[0] = Caption.ru;
                        for (var9 = 0; var9 < var7.size(); ++var9) {
                            var8[var9 + 1] = (String)var7.get(var9);
                        }
                        var9 = var8.length;
                        if (var9 > 8) {
                            var9 = 8;
                        }
                        vdtt_hm var10 = new vdtt_hm(1004, var8);
                        var12.Q.a(var10, var9);
                        var12.Q.a(0);
                        var12.Q.b(false);
                        return;
                    }
                    var12.Q.b(true);
                }
                return;
            }
            ((vdtt_ju)this.a).w();
        }
        catch (Exception var11) {
            Utlis.a(var11);
        }
    }

    private void w() {
        try {
            int var3;
            vdtt_jo var1 = (vdtt_jo)this.a;
            Item[] var2 = var1.aa;
            if (var1.aa != null) {
                for (var3 = 0; var3 < var2.length; ++var3) {
                    if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
                    Char.gI().i((int)this.H.w)[this.H.index] = this.H;
                    var2[var3] = null;
                    break;
                }
            }
            if (this.a instanceof vdtt_mz || this.a instanceof vdtt_mi) {
                var2 = var1.ab;
                for (var3 = 0; var3 < var2.length; ++var3) {
                    if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
                    Char.gI().i((int)this.H.w)[this.H.index] = this.H;
                    var2[var3] = null;
                    return;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void x() {
        try {
            vdtt_na var1 = (vdtt_na)this.a;
            Item[] var2 = var1.a(this.H);
            boolean var3 = false;
            if (this.H.id != 162 && this.H.id != 823) {
                if (this.H.i()) {
                    vdtt_bl.a(var1.N[0]);
                    var1.N[0] = this.H;
                } else {
                    for (int var4 = 0; var4 < var1.O.length; ++var4) {
                        if (var1.O[var4] != null) {
                            continue;
                        }
                        var1.O[var4] = this.H;
                        var3 = true;
                        break;
                    }
                    if (!var3) {
                        DataCenter.gI().currentScreen.c(Caption.bJ, -65536);
                        return;
                    }
                }
            } else {
                vdtt_bl.a(var1.N[2]);
                var1.N[2] = this.H;
            }
            var2[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void y() {
        int var3;
        vdtt_na var1 = (vdtt_na)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        var2 = var1.O;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().arrItemBag[this.H.index] = this.H;
            var2[var3] = null;
            return;
        }
    }

    private void z() {
        Item[] var1 = ((vdtt_mj)this.a).N;
        for (int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null || !var1[var2].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var1[var2] = null;
            return;
        }
    }

    private void A() {
        Item[] var1 = ((vdtt_kj)this.a).N;
        for (int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null || !var1[var2].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var1[var2] = null;
            return;
        }
    }

    private void B() {
        try {
            boolean var1 = false;
            vdtt_nc var2 = (vdtt_nc)this.a;
            Item[] var3 = var2.a(this.H);
            if (this.H.getItemTemplate().type == 11) {
                vdtt_bl.a(var2.aa[0]);
                var2.aa[0] = this.H;
                var3[this.H.index] = null;
            } else if (this.H.id == 310) {
                vdtt_bl.a(var2.aa[1]);
                var2.aa[1] = this.H;
                var3[this.H.index] = null;
            } else {
                int var4;
                for (var4 = 0; var4 < var2.aa.length; ++var4) {
                    if (var2.aa[var4] == null || var2.aa[var4].id != this.H.id) continue;
                    var3[var2.aa[var4].index] = var2.aa[var4];
                    var2.aa[var4] = this.H;
                    var3[this.H.index] = null;
                    return;
                }
                for (var4 = 0; var4 < var2.aa.length; ++var4) {
                    if (var2.aa[var4] != null) continue;
                    var2.aa[var4] = this.H;
                    var1 = true;
                    break;
                }
                if (!var1) {
                    DataCenter.gI().currentScreen.c(Caption.gP, -65536);
                } else {
                    var3[this.H.index] = null;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void C() {
        try {
            boolean var1 = false;
            vdtt_jh var2 = (vdtt_jh)this.a;
            Item[] var3 = var2.a(this.H);
            if (this.H.getItemTemplate().type == 13) {
                vdtt_bl.a(var2.aa[0]);
                var2.aa[0] = this.H;
                var3[this.H.index] = null;
            } else if (this.H.id == 685) {
                vdtt_bl.a(var2.aa[1]);
                var2.aa[1] = this.H;
                var3[this.H.index] = null;
            } else {
                int var4;
                for (var4 = 0; var4 < var2.aa.length; ++var4) {
                    if (var2.aa[var4] == null || var2.aa[var4].id != this.H.id) continue;
                    var3[var2.aa[var4].index] = var2.aa[var4];
                    var2.aa[var4] = this.H;
                    var3[this.H.index] = null;
                    return;
                }
                for (var4 = 0; var4 < var2.aa.length; ++var4) {
                    if (var2.aa[var4] != null) continue;
                    var2.aa[var4] = this.H;
                    var1 = true;
                    break;
                }
                if (!var1) {
                    DataCenter.gI().currentScreen.c(Caption.gP, -65536);
                } else {
                    var3[this.H.index] = null;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void D() {
        try {
            vdtt_nb var1 = (vdtt_nb)this.a;
            Item[] var2 = var1.a(this.H);
            if (this.H.getItemTemplate().type == 13) {
                vdtt_bl.a(var1.N[0]);
                var1.N[0] = this.H;
                var2[this.H.index] = null;
            } else {
                boolean var3 = false;
                for (int var4 = 0; var4 < var1.O.length; ++var4) {
                    if (var1.O[var4] != null) {
                        continue;
                    }
                    var1.O[var4] = this.H;
                    var3 = true;
                    break;
                }
                if (!var3) {
                    DataCenter.gI().currentScreen.c(Caption.bT, -65536);
                    return;
                }
            }
            var2[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void E() {
        int var3;
        vdtt_nb var1 = (vdtt_nb)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        var2 = var1.O;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().arrItemBag[this.H.index] = this.H;
            var2[var3] = null;
            return;
        }
    }

    private void F() {
        try {
            vdtt_mw var1 = (vdtt_mw)this.a;
            Item[] var2 = var1.a(this.H);
            if (this.H.i()) {
                vdtt_bl.a(var1.N[0]);
                var1.N[0] = this.H;
            } else {
                boolean var3 = false;
                for (int var4 = 0; var4 < var1.O.length; ++var4) {
                    if (var1.O[var4] != null) {
                        continue;
                    }
                    var1.O[var4] = this.H;
                    var3 = true;
                    break;
                }
                if (!var3) {
                    DataCenter.gI().currentScreen.c(Caption.qi, -65536);
                    return;
                }
            }
            var2[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void G() {
        int var3;
        vdtt_mw var1 = (vdtt_mw)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        var2 = var1.O;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().arrItemBag[this.H.index] = this.H;
            var2[var3] = null;
            return;
        }
    }

    private void H() {
        try {
            vdtt_mv var1 = (vdtt_mv)this.a;
            Item[] var2 = var1.a(this.H);
            if (this.H.i()) {
                vdtt_bl.a(var1.N[0]);
                var1.N[0] = this.H;
            } else {
                boolean var3 = false;
                for (int var4 = 0; var4 < var1.O.length; ++var4) {
                    if (var1.O[var4] != null) {
                        continue;
                    }
                    var1.O[var4] = this.H;
                    var3 = true;
                    break;
                }
                if (!var3) {
                    DataCenter.gI().currentScreen.c(Caption.qi, -65536);
                    return;
                }
            }
            var2[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void I() {
        int var3;
        vdtt_mv var1 = (vdtt_mv)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        var2 = var1.O;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().arrItemBag[this.H.index] = this.H;
            var2[var3] = null;
            return;
        }
    }

    private void J() {
        try {
            vdtt_my var1 = (vdtt_my)this.a;
            Item[] var2 = var1.a(this.H);
            if (this.H.i()) {
                vdtt_bl.a(var1.N[0]);
                var1.N[0] = this.H;
            } else {
                boolean var3 = false;
                for (int var4 = 0; var4 < var1.O.length; ++var4) {
                    if (var1.O[var4] != null) {
                        continue;
                    }
                    var1.O[var4] = this.H;
                    var3 = true;
                    break;
                }
                if (!var3) {
                    DataCenter.gI().currentScreen.c(Caption.qi, -65536);
                    return;
                }
            }
            var2[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void K() {
        int var3;
        vdtt_my var1 = (vdtt_my)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        var2 = var1.O;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().arrItemBag[this.H.index] = this.H;
            var2[var3] = null;
            return;
        }
    }

    private void L() {
        try {
            vdtt_mx var1 = (vdtt_mx)this.a;
            Item[] var2 = var1.a(this.H);
            if (this.H.i()) {
                vdtt_bl.a(var1.N[0]);
                var1.N[0] = this.H;
            } else {
                boolean var3 = false;
                for (int var4 = 0; var4 < var1.O.length; ++var4) {
                    if (var1.O[var4] != null) {
                        continue;
                    }
                    var1.O[var4] = this.H;
                    var3 = true;
                    break;
                }
                if (!var3) {
                    DataCenter.gI().currentScreen.c(Caption.qi, -65536);
                    return;
                }
            }
            var2[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void M() {
        int var3;
        vdtt_mx var1 = (vdtt_mx)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        var2 = var1.O;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().arrItemBag[this.H.index] = this.H;
            var2[var3] = null;
            return;
        }
    }

    private void N() {
        try {
            boolean var1 = false;
            vdtt_nd var2 = (vdtt_nd)this.a;
            for (int var3 = 0; var3 < var2.O.length; ++var3) {
                if (var2.O[var3] != null) continue;
                var2.O[var3] = this.H;
                var1 = true;
                break;
            }
            if (!var1) {
                DataCenter.gI().currentScreen.c(Caption.bJ, -65536);
            } else {
                Char.gI().arrItemBag[this.H.index] = null;
            }
        }
        catch (Exception var4) {
            Utlis.a(var4);
        }
    }

    private void O() {
        vdtt_nd var1 = (vdtt_nd)this.a;
        if (var1.N != null && this.H.equals(var1.N)) {
            var1.i(this.H.index);
            var1.N = null;
        } else {
            Item[] var2 = var1.O;
            for (int var3 = 0; var3 < var2.length; ++var3) {
                if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
                Char.gI().arrItemBag[this.H.index] = this.H;
                var2[var3] = null;
                return;
            }
        }
    }

    private void P() {
        try {
            boolean var1 = false;
            vdtt_mu var2 = (vdtt_mu)this.a;
            for (int var3 = 0; var3 < var2.R.length; ++var3) {
                if (var2.R[var3] != null) continue;
                var2.R[var3] = this.H;
                var1 = true;
                break;
            }
            if (!var1) {
                DataCenter.gI().currentScreen.c(Caption.cc, -65536);
            } else {
                Char.gI().arrItemBag[this.H.index] = null;
            }
        }
        catch (Exception var4) {
            Utlis.a(var4);
        }
    }

    private void Q() {
        Item[] var1 = ((vdtt_mu)this.a).R;
        for (int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null || !var1[var2].equals(this.H)) continue;
            Char.gI().arrItemBag[this.H.index] = this.H;
            var1[var2] = null;
            return;
        }
    }

    private void R() {
        try {
            Message var1 = new Message(36);
            var1.writeShort(this.H.index);
            var1.send();
        }
        catch (Exception var2) {
            Utlis.a(var2);
        }
    }

    private void S() {
        try {
            boolean var1 = false;
            vdtt_ml var2 = (vdtt_ml)this.a;
            for (int var3 = 0; var3 < var2.N.length; ++var3) {
                if (var2.N[var3] != null) continue;
                var2.N[var3] = this.H;
                var1 = true;
                break;
            }
            if (!var1) {
                DataCenter.gI().currentScreen.c(Caption.gR, -65536);
            } else {
                Char.gI().arrItemBag[this.H.index] = null;
            }
        }
        catch (Exception var4) {
            Utlis.a(var4);
        }
    }

    private void T() {
        try {
            boolean var1 = false;
            vdtt_jw var2 = (vdtt_jw)this.a;
            Item[] var3 = var2.a(this.H);
            if (var2.O != 68 && var2.O != 69 && var2.O != 70 && var2.O != 71) {
                for (int var4 = 0; var4 < var2.N.length; ++var4) {
                    if (var2.N[var4] != null) {
                        continue;
                    }
                    var2.N[var4] = this.H;
                    var1 = true;
                    break;
                }
                if (!var1) {
                    DataCenter.gI().currentScreen.c(Caption.gR, -65536);
                    return;
                }
            } else {
                vdtt_bl.a(var2.N[0]);
                var2.N[0] = this.H;
            }
            var3[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void U() {
        try {
            Item[] var1 = ((vdtt_ml)this.a).N;
            int var2 = 0;
            while (true) {
                if (var2 >= var1.length) {
                    return;
                }
                if (var1[var2] != null && var1[var2].equals(this.H)) {
                    Char.gI().arrItemBag[this.H.index] = this.H;
                    var1[var2] = null;
                    break;
                }
                ++var2;
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    private void V() {
        try {
            Item[] var1 = ((vdtt_jw)this.a).N;
            int var2 = 0;
            while (true) {
                if (var2 >= var1.length) {
                    return;
                }
                if (var1[var2] != null && var1[var2].equals(this.H)) {
                    Char.gI().i((int)this.H.w)[this.H.index] = this.H;
                    var1[var2] = null;
                    break;
                }
                ++var2;
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    private void W() {
        int var3;
        vdtt_ky var1 = (vdtt_ky)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        var2 = var1.O;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            return;
        }
    }

    private void X() {
        try {
            vdtt_lo var1 = (vdtt_lo)this.a;
            Item[] var2 = var1.a(this.H);
            if (this.H.y()) {
                vdtt_bl.a(var1.N[0]);
                var1.N[0] = this.H;
            } else if (this.H.getItemTemplate().type == 32 && var1.O[0] != null && var1.O[0].id == this.H.id && var1.O[0].isLock != this.H.isLock) {
                for (int var3 = 0; var3 < var1.O.length; ++var3) {
                    if (var1.O[var3] != null) continue;
                    var1.O[var3] = this.H;
                    break;
                }
            } else {
                int var3 = 0;
                while (true) {
                    if (var3 >= var1.O.length) {
                        var1.O[0] = this.H;
                        break;
                    }
                    if (var1.O[var3] != null) {
                        int var4 = var1.O[var3].index;
                        Char.gI().arrItemBag[var4] = var1.O[var3];
                        var1.O[var3] = null;
                    }
                    ++var3;
                }
            }
            var2[this.H.index] = null;
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
    }

    private void Y() {
        int var3;
        vdtt_lo var1 = (vdtt_lo)this.a;
        Item[] var2 = var1.N;
        for (var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null || !var2[var3].equals(this.H)) continue;
            Char.gI().i((int)this.H.w)[this.H.index] = this.H;
            var2[var3] = null;
            break;
        }
        for (var3 = 0; var3 < var1.O.length; ++var3) {
            if (var1.O[var3] == null) continue;
            int var4 = var1.O[var3].index;
            Char.gI().arrItemBag[var4] = var1.O[var3];
            var1.O[var3] = null;
        }
    }

    private void Z() {
        try {
            boolean var1 = false;
            vdtt_le var2 = (vdtt_le)this.a;
            for (int var3 = 0; var3 < var2.N.length; ++var3) {
                if (var2.N[var3] != null) continue;
                var2.N[var3] = this.H;
                var1 = true;
                break;
            }
            if (!var1) {
                DataCenter.gI().currentScreen.c(Caption.gR, -65536);
            } else {
                Char.gI().arrItemBag[this.H.index] = null;
            }
        }
        catch (Exception var4) {
            Utlis.a(var4);
        }
    }

    private void aa() {
        try {
            Item[] var1 = ((vdtt_le)this.a).N;
            int var2 = 0;
            while (true) {
                if (var2 >= var1.length) {
                    return;
                }
                if (var1[var2] != null && var1[var2].equals(this.H)) {
                    Char.gI().arrItemBag[this.H.index] = this.H;
                    var1[var2] = null;
                    break;
                }
                ++var2;
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    public final vdtt_ay h() {
        for (int var1 = 0; var1 < this.m.length; ++var1) {
            if (!this.m[var1].l.equals(Caption.bI) && !this.m[var1].l.equals(Caption.bm) && !this.m[var1].l.equals(Caption.bn)) continue;
            return this.m[var1];
        }
        return null;
    }

    public final vdtt_ay i() {
        for (int var1 = 0; var1 < this.m.length; ++var1) {
            if (!this.m[var1].l.equals(Caption.u) && !this.m[var1].l.equals(Caption.B)) continue;
            return this.m[var1];
        }
        return null;
    }

    public final vdtt_ay j() {
        for (int var1 = 0; var1 < this.m.length; ++var1) {
            if (!this.m[var1].l.equals(Caption.z)) continue;
            return this.m[var1];
        }
        return null;
    }

    private static void a(Item var0) {
        if (var0 != null) {
            Char.gI().i((int)var0.w)[var0.index] = var0;
        }
    }

    private void a(ItemOption[] var1, Vector var2, boolean var3) {
        if (var1 != null) {
            boolean var4 = false;
            int var5 = 1;
            for (int var6 = 0; var6 < var1.length; ++var6) {
                ItemOption var7;
                Vector var8;
                if (var1[var6].getItemOptionTemplate().text.length() == 0) {
                    try {
                        Message var16 = new Message(-68);
                        if (this.M != null) {
                            var16.writeByte(6);
                            var16.writeLong(this.M.id);
                        } else if (this.a instanceof vdtt_ll && this.H.equals(((vdtt_ll)this.a).I().item)) {
                            var16.writeByte(6);
                            var16.writeLong(((vdtt_ll)this.a).I().id);
                        } else if (this.a instanceof vdtt_lj && this.a.k instanceof vdtt_bn && this.H.equals(((vdtt_bn)this.a.k).l.e)) {
                            var16.writeByte(8);
                            var16.writeShort(((vdtt_bn)this.a.k).l.a);
                        } else if (this.H.c() > 0) {
                            var16.writeByte(7);
                            var16.writeShort(this.H.idBuy);
                        } else {
                            int var21;
                            vdtt_bl var17 = this;
                            int var19 = 0;
                            block3: while (true) {
                                if (var19 >= Char.gI().arrItemBody.length) {
                                    for (var19 = 0; var19 < Char.gI().arrItemBody2.length; ++var19) {
                                        if (Char.gI().arrItemBody2[var19] == null || !Char.gI().arrItemBody2[var19].equals(var17.H)) continue;
                                        var21 = 5;
                                        break block3;
                                    }
                                    for (var19 = 0; var19 < Char.gI().arrItemBag.length; ++var19) {
                                        if (Char.gI().arrItemBag[var19] == null || !Char.gI().arrItemBag[var19].equals(var17.H)) continue;
                                        var21 = 2;
                                        break block3;
                                    }
                                    if (Char.gI().arrItemBox != null) {
                                        for (var19 = 0; var19 < Char.gI().arrItemBox.length; ++var19) {
                                            if (Char.gI().arrItemBox[var19] == null || !Char.gI().arrItemBox[var19].equals(var17.H)) continue;
                                            var21 = 3;
                                            break block3;
                                        }
                                    }
                                    var21 = 9;
                                    break;
                                }
                                if (Char.gI().arrItemBody[var19] != null && Char.gI().arrItemBody[var19].equals(var17.H)) {
                                    var21 = 4;
                                    break;
                                }
                                ++var19;
                            }
                            var16.writeByte(var21);
                            if (var21 == 9) {
                                var16.writeShort(this.H.id);
                            } else {
                                var16.writeShort(this.H.index);
                            }
                        }
                        var16.send();
                    }
                    catch (Exception var16) {}
                    break;
                }
                if (var1[var6].j()) {
                    if (var1[var6].getItemOptionTemplate().type == 19 && this.H.level >= 2 || var1[var6].getItemOptionTemplate().type == 3 && this.H.level >= 4 || var1[var6].getItemOptionTemplate().type == 11 && this.H.level >= 6 || var1[var6].getItemOptionTemplate().type == 4 && this.H.level >= 8 || var1[var6].getItemOptionTemplate().type == 12 && this.H.level >= 10 || var1[var6].getItemOptionTemplate().type == 5 && this.H.level >= 12 || var1[var6].getItemOptionTemplate().type == 6 && this.H.level >= 14 || var1[var6].getItemOptionTemplate().type == 7 && this.H.level >= 15 || var1[var6].getItemOptionTemplate().type == 10 && this.H.level >= 17) {
                        this.N.addElement(new vdtt_ft(var1[var6].d() + var1[var6].starEp(), -29436, -16777216));
                        continue;
                    }
                    this.N.addElement(new vdtt_ft(var1[var6].d() + var1[var6].starEp(), -7631732, -16777216));
                    continue;
                }
                if (var1[var6].getItemOptionTemplate().type == 2) {
                    if (!var4) {
                        var4 = true;
                        this.N.addElement(new vdtt_ft((this.H.id == 609 || this.H.id == 624 || this.H.id == 639 || this.H.id == 654 ? "\u0110\u1ee7 b\u1ed9 thi\u00ean s\u1ee9: " : Caption.gJ) + vdtt_bl.a(this.H.getItemTemplate().type, this.H.g), -4654333, -11184811));
                    }
                    if (var3) {
                        this.N.addElement(new vdtt_ft(var1[var6].d(), -1, -16777216));
                        continue;
                    }
                    this.N.addElement(new vdtt_ft(var1[var6].d(), -7631732, -16777216));
                    continue;
                }
                if (var1[var6].getItemOptionTemplate().type == 8) {
                    this.N.addElement(new vdtt_ft("(" + DataCenter.gI().itemTemplate[var1[var6].h()].name + " " + Caption.ed + " " + var1[var6].i() + ") " + var1[var6].d(), -49561, -16777216));
                    continue;
                }
                if (var1[var6].getItemOptionTemplate().type == 17) {
                    String var12;
                    String[] var11;
                    var8 = this.N;
                    ItemOption var18 = var1[var6];
                    byte var20 = this.H.level;
                    if (var18.option[1] >= 0 && var18.f() >= 0 && var18.option[1] != var18.f()) {
                        var11 = var18.b();
                        var12 = var11 != null ? Utlis.b(DataCenter.gI().itemOptionTemplate[var18.option[0]].text, "(" + var11[0] + "-" + var11[1] + ")") : Utlis.b(DataCenter.gI().itemOptionTemplate[var18.option[0]].text, "(" + var18.option[1] + "-" + var18.f() + ")");
                    } else if (var18.option[1] >= 0) {
                        Item var13;
                        String var14;
                        var11 = var18.b();
                        if (var11 != null) {
                            var14 = Utlis.b(DataCenter.gI().itemOptionTemplate[var18.option[0]].text, var11[0]);
                            if (var20 > 0) {
                                var13 = new Item(314);
                                new Item(314).level = var20;
                                var13.strData = var18.g();
                                var13.a(0);
                                var7 = var13.L()[0];
                                var14 = var7.option[1] % 10 == 0 ? var14 + " (" + Caption.tJ + " +" + var7.option[1] / 10 + "%)" : var14 + " (" + Caption.tJ + " +" + (float)var7.option[1] / 10.0f + "%)";
                            }
                        } else {
                            var14 = Utlis.b(DataCenter.gI().itemOptionTemplate[var18.option[0]].text, "" + var18.option[1]);
                            if (var20 > 0) {
                                var13 = new Item(314);
                                new Item(314).level = var20;
                                var13.strData = var18.g();
                                var13.a(0);
                                var7 = var13.L()[0];
                                var14 = var14 + " (" + Caption.tJ + " +" + var7.option[1] + ")";
                            }
                        }
                        var12 = var14;
                    } else {
                        var12 = var18.f() >= 0 ? Utlis.b(DataCenter.gI().itemOptionTemplate[var18.option[0]].text, "" + var18.f()) : "";
                    }
                    vdtt_ft var22 = new vdtt_ft(var12, -6488, -16777216);
                    var8.addElement(var22);
                    continue;
                }
                if (var1[var6].getItemOptionTemplate().type == 14) {
                    this.N.addElement(new vdtt_ft(var5 + ". " + var1[var6].d(), -16742145, -16777216));
                    ++var5;
                    continue;
                }
                if (var1[var6].getItemOptionTemplate().type == 18) {
                    var2.addElement(new vdtt_ft(var1[var6].d(), -16711681, -16777216));
                    continue;
                }
                if (var1[var6].getItemOptionTemplate().type != 55 && var1[var6].getItemOptionTemplate().id != 399 && var1[var6].getItemOptionTemplate().id != 400 && var1[var6].getItemOptionTemplate().id != 403 && var1[var6].getItemOptionTemplate().id != 427) {
                    if (var1[var6].getItemOptionTemplate().id >= 53 && var1[var6].getItemOptionTemplate().id <= 62) {
                        this.N.addElement(new vdtt_ft(var1[var6].e(), -6488, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 128) {
                        this.N.addElement(new vdtt_ft(var1[var6].e(), -2560, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 285) {
                        var7 = var1[var6];
                        this.N.addElement(new vdtt_ft(Utlis.b(DataCenter.gI().itemOptionTemplate[var7.option[0]].text, Utlis.c(var7.option[1]) + " / " + DataCenter.gI().a(var7.f())), -2560, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 413) {
                        this.N.addElement(new vdtt_ft(var1[var6].e(), -2560, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 407) {
                        this.N.addElement(new vdtt_ft(var1[var6].e(), -6488, -16777216));
                        continue;
                    }
                    if (var1[var6].k()) {
                        this.N.addElement(new vdtt_ft(var1[var6].e(), -4654333, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 370) {
                        var2.addElement(new vdtt_ft(var1[var6].e(), -4654333, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 293) {
                        if (this.H.h != -1L && this.H.h - System.currentTimeMillis() < 864000000L) {
                            this.N.addElement(new vdtt_ft(var1[var6].d(), -7631732, -16777216));
                            continue;
                        }
                        this.N.addElement(new vdtt_ft(var1[var6].d(), -7812062, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 294) {
                        if (this.H.h != -1L && this.H.h - System.currentTimeMillis() < 2592000000L) {
                            this.N.addElement(new vdtt_ft(var1[var6].d(), -7631732, -16777216));
                            continue;
                        }
                        this.N.addElement(new vdtt_ft(var1[var6].d(), -7812062, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id == 469 || var1[var6].getItemOptionTemplate().id >= 465 && var1[var6].getItemOptionTemplate().id <= 468 && var1[var6].f() == 469) {
                        this.N.addElement(new vdtt_ft(var1[var6].d(), -16532489, -16777216));
                        continue;
                    }
                    if (var1[var6].getItemOptionTemplate().id != 470 && (var1[var6].getItemOptionTemplate().id < 465 || var1[var6].getItemOptionTemplate().id > 468 || var1[var6].f() != 470)) {
                        if (var1[var6].getItemOptionTemplate().id == 471 || var1[var6].getItemOptionTemplate().id >= 465 && var1[var6].getItemOptionTemplate().id <= 468 && var1[var6].f() == 471) {
                            this.N.addElement(new vdtt_ft(var1[var6].d(), -6085890, -16777216));
                            continue;
                        }
                        if (var1[var6].getItemOptionTemplate().id != 472 && (var1[var6].getItemOptionTemplate().id < 465 || var1[var6].getItemOptionTemplate().id > 468 || var1[var6].f() != 472)) {
                            if (var1[var6].getItemOptionTemplate().id == 473 || var1[var6].getItemOptionTemplate().id >= 465 && var1[var6].getItemOptionTemplate().id <= 468 && var1[var6].f() == 473) {
                                this.N.addElement(new vdtt_ft(var1[var6].d(), -243953, -16777216));
                                continue;
                            }
                            if (var1[var6].getItemOptionTemplate().id >= 481 && var1[var6].getItemOptionTemplate().id <= 485) {
                                this.N.addElement(new vdtt_ft(var1[var6].d(), -16712913, -16777216));
                                continue;
                            }
                            if (var1[var6].option[0] == 105) {
                                var8 = this.N;
                                StringBuilder var9 = new StringBuilder().append(Caption.gK).append("c#yellow");
                                int[] var10 = var1[var6].option;
                                var8.addElement(new vdtt_ft(var9.append(DataCenter.gI().mapTemplate[var10[1]].name).toString(), -1, -16777216));
                                this.N.addElement(new vdtt_ft(Caption.gL, -1, -16777216));
                                continue;
                            }
                            if (var1[var6].option[0] == 148) {
                                if (var1[var6].option[1] == 1) {
                                    this.N.addElement(new vdtt_ft("Trang b\u1ecb chi\u1ebfn binh", -14066190, -16777216));
                                    continue;
                                }
                                if (var1[var6].option[1] != 2) continue;
                                this.N.addElement(new vdtt_ft("Trang b\u1ecb si\u00eau c\u1ea5p", -196483, -16777216));
                                continue;
                            }
                            if (var1[var6].option[0] == 159) {
                                this.N.addElement(new vdtt_ft(var1[var6].d(), -196483, -16777216));
                                continue;
                            }
                            if (var1[var6].option[0] == 163) {
                                this.N.addElement(new vdtt_ft(var1[var6].d(), -48128, -16777216));
                                continue;
                            }
                            if (var1[var6].option[0] == 164) {
                                this.N.addElement(new vdtt_ft(var1[var6].d(), -4588032, -16777216));
                                continue;
                            }
                            if (var1[var6].option[0] == 165) {
                                this.N.addElement(new vdtt_ft(var1[var6].d(), -16712186, -16777216));
                                continue;
                            }
                            this.N.addElement(new vdtt_ft(var1[var6].d(), -6488, -16777216));
                            continue;
                        }
                        this.N.addElement(new vdtt_ft(var1[var6].d(), -14953132, -16777216));
                        continue;
                    }
                    this.N.addElement(new vdtt_ft(var1[var6].d(), -1788155, -16777216));
                    continue;
                }
                if (var1[var6].getItemOptionTemplate().type == 55 && this.H.x()) {
                    if (var1[var6].option[1] >= 0 && var1[var6].f() >= 0) {
                        this.N.addElement(new vdtt_ft(var1[var6].c(), -623877, -16777216));
                        continue;
                    }
                    this.N.addElement(new vdtt_ft(var1[var6].c(), -7631732, -16777216));
                    continue;
                }
                this.N.addElement(new vdtt_ft(var1[var6].d(), -623877, -16777216));
            }
        }
        this.N.addAll(var2);
        if (this.H.getItemTemplate().type == 99 && this.H.strData.length() > 0) {
            this.N.addElement(new vdtt_ft("", -6488, -16777216));
            this.N.addElement(new vdtt_ft("", -6488, -16777216));
        }
        this.L = new vdtt_hp(1, 4, 4, this.width - 22, 105, 15, 1 + this.N.size());
    }
}

