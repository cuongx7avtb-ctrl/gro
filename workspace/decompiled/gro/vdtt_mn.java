/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Binary;
import gro.Caption;
import gro.Char;
import gro.DataCenter;
import gro.Enemy;
import gro.Friend;
import gro.GameSrc;
import gro.Graphics;
import gro.MainScreen;
import gro.Member;
import gro.Message;
import gro.Utlis;
import gro.mConfig;
import gro.mParty;
import gro.vdtt_ay;
import gro.vdtt_bb;
import gro.vdtt_cz;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_hm;
import gro.vdtt_hp;
import gro.vdtt_hu;
import gro.vdtt_in;
import gro.vdtt_ir;
import gro.vdtt_jg;
import gro.vdtt_ka;
import gro.vdtt_w;
import gro.vdtt_x;
import gro.vdtt_y;
import java.util.Collections;
import java.util.Vector;

public final class vdtt_mn
extends vdtt_ka {
    private static int ad;
    private final vdtt_ay ae;
    private final vdtt_ay af;
    public vdtt_ay S;
    public vdtt_ay T;
    public vdtt_ay U;
    public vdtt_bb V;
    public vdtt_bb W;
    public vdtt_bb X;
    public Vector Y = new Vector();
    public Vector Z = new Vector();
    public Vector aa = new Vector();
    public Vector ab = new Vector();
    private vdtt_hp[][] ag;
    private vdtt_in ah;
    private String[] ai = Caption.zR;
    private boolean aj = true;
    private boolean ak;
    private vdtt_bb al;
    private vdtt_bb am;
    private vdtt_bb[][] an;
    private vdtt_hp[][] ao;
    private int ap;
    private Vector aq;
    private int ar = 28;
    public static int ac;

    public vdtt_mn(MainScreen var1) {
        super(var1, 4, Caption.zN);
        boolean var5;
        this.H = var1;
        this.J = false;
        this.a(300, 220);
        this.ah = new vdtt_in(new vdtt_hm(1001, this.ai), this);
        this.ah.c = this.h() - 12;
        int var2 = this.width - 8 - 57;
        int var3 = this.f() + this.h() - 25;
        this.S = this.a(var2, var3, Caption.zc[2], this, 101, 15);
        this.S.setSize(54, 20);
        this.T = this.a(this.S.cx - 57, (int)this.S.cy, Caption.kj, this, 102, 15);
        this.T.setSize(this.S.width, this.S.height);
        this.V = this.a(10, this.f() + this.h() - 21, Caption.kk, (vdtt_w)this, 104);
        vdtt_bb var4 = this.W = this.a(80, this.f() + this.h() - 21, Caption.kl, (vdtt_w)this, 105);
        var4.m = var5 = GameSrc.gI().cb;
        var4 = this.X = this.a(10, this.f() + this.h() - 21, Caption.dz, (vdtt_w)this, 106);
        var4.m = var5 = mConfig.gI().a(38);
        vdtt_ay var6 = this.a((int)this.S.cx, (int)this.S.cy, Caption.km, this, 103, 15);
        var6.setSize(this.S.width, this.S.height);
        this.ah.a(this.S, 0);
        this.ah.a(this.T, 0);
        this.ah.a(this.V, 0);
        this.ah.a(this.W, 0);
        this.ah.a(this.X, 1);
        this.ah.a(var6, 1);
        this.ag = new vdtt_hp[3][];
        this.ag[0] = new vdtt_hp[3];
        var5 = false;
        this.ah.a(this.b[0]);
        this.D();
        this.U = this.a(this.S.cx - 114, (int)this.S.cy, Caption.sC, this, 1002, 7);
        this.U.setSize(this.S.width, this.S.height);
        this.a(this.U, 1);
        this.af = this.a((int)this.S.cx, (int)this.S.cy, Caption.hv, this, 1004, 7);
        this.af.setSize(this.S.width, this.S.height);
        this.a(this.af, 1);
        this.a(this.af, 2);
        this.ae = this.a(this.S.cx - 57, (int)this.S.cy, Caption.qS, this, 1005, 7);
        this.ae.setSize(this.S.width, this.S.height);
        this.a(this.ae, 1);
        var4 = this.al = this.a((int)this.V.cx, (int)this.V.cy, Caption.gX, 100);
        var4.m = var5 = Binary.g("friend" + Char.gI().idEntity);
        this.a(this.al, 1);
        var4 = this.am = this.a((int)this.V.cx, (int)this.V.cy, Caption.gX, 101);
        var4.m = var5 = Binary.g("enermy" + Char.gI().idEntity);
        this.a(this.am, 2);
        this.an = new vdtt_bb[2][];
        this.ao = new vdtt_hp[2][];
        this.ag[1] = new vdtt_hp[1];
        this.ag[2] = new vdtt_hp[1];
        this.B();
        this.C();
        this.f(ac);
        new Message(43).send();
    }

    public final void B() {
        int var1;
        this.aa.clear();
        if (this.al.m) {
            for (var1 = 0; var1 < GameSrc.gI().vFriend.size(); ++var1) {
                Friend var2 = (Friend)GameSrc.gI().vFriend.elementAt(var1);
                if (!var2.isOnline) continue;
                this.aa.add(var2);
            }
        } else {
            this.aa.addAll(GameSrc.gI().vFriend);
        }
        Collections.sort(this.aa, Friend.a);
        this.ap = 21;
        this.ag[1][0] = new vdtt_hp(1, 7, this.f() + 5, this.width - 8 - 6, this.ap * 8, this.ap, this.aa.size());
        this.an[0] = new vdtt_bb[GameSrc.gI().vFriend.size()];
        this.ao[0] = new vdtt_hp[GameSrc.gI().vFriend.size()];
        for (var1 = 0; var1 < GameSrc.gI().vFriend.size(); ++var1) {
            this.an[0][var1] = new vdtt_bb(3, 2 + var1 * this.ag[1][0].h, "", this, 0);
            this.ao[0][var1] = new vdtt_hu(1, 0, 0, (int)this.an[0][var1].width, (int)this.an[0][var1].height, (int)this.an[0][var1].height, 1, this.ag[1][0]);
        }
    }

    public final void C() {
        int var1;
        this.ab.clear();
        if (this.am.m) {
            for (var1 = 0; var1 < GameSrc.gI().vEnemy.size(); ++var1) {
                Enemy var2 = (Enemy)GameSrc.gI().vEnemy.elementAt(var1);
                if (!var2.isOnline) continue;
                this.ab.add(var2);
            }
        } else {
            this.ab.addAll(GameSrc.gI().vEnemy);
        }
        Collections.sort(this.ab, Enemy.a);
        this.ap = 21;
        this.ag[2][0] = new vdtt_hp(1, 7, this.f() + 5, this.width - 8 - 6, this.ap * 8, this.ap, this.ab.size());
        this.an[1] = new vdtt_bb[GameSrc.gI().vEnemy.size()];
        this.ao[1] = new vdtt_hp[GameSrc.gI().vEnemy.size()];
        for (var1 = 0; var1 < GameSrc.gI().vEnemy.size(); ++var1) {
            this.an[1][var1] = new vdtt_bb(3, 2 + var1 * this.ag[2][0].h, "", this, 0);
            this.ao[1][var1] = new vdtt_hu(1, 0, 0, (int)this.an[1][var1].width, (int)this.an[1][var1].height, (int)this.an[1][var1].height, 1, this.ag[2][0]);
        }
    }

    private void E() {
        boolean var2;
        this.ag[0][0] = new vdtt_hp(1, 8, this.f() + 35, this.width - 18, this.ar * 5, this.ar, GameSrc.gI().bq.vMember.size());
        vdtt_bb var1 = this.V;
        var1.m = var2 = GameSrc.gI().bq.c;
    }

    private void F() {
        this.ag[0][1] = new vdtt_hp(1, 8, this.f() + 35, this.width - 18, this.ar * 5, this.ar, this.Y.size());
    }

    private void G() {
        this.Z.clear();
        this.Z.add(Char.gI());
        this.Z.addAll(GameSrc.gI().vChar);
        this.ag[0][2] = new vdtt_hp(1, 8, this.f() + 35, this.width - 8 - 10, this.ar * 5, this.ar, this.Z.size());
    }

    public final void D() {
        this.E();
        this.F();
        this.G();
        if (this.ak && this.Y.size() == 0) {
            this.H.c(Caption.cz, -1);
            this.ak = false;
        }
    }

    private void H() {
        int var1 = 0;
        int var2 = this.a.b == 1 ? 0 : 1;
        for (int var3 = 0; var3 < this.an[var2].length; ++var3) {
            if (!this.an[var2][var3].m) continue;
            this.g(var3);
            ++var1;
        }
        if (var1 == 0) {
            DataCenter.gI().currentScreen.c(Caption.qa, -65536);
        }
    }

    private void g(int var1) {
        try {
            if (this.a.b != 1) {
                if (this.a.b == 2) {
                    Message var2 = new Message(-18);
                    var2.writeUTF(this.h(var1));
                    var2.send();
                }
                return;
            }
            Message var2 = new Message(76);
            var2.writeUTF(this.h(var1));
            var2.send();
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
    }

    private String h(int var1) {
        try {
            if (this.a.b == 1) {
                return ((Friend)this.aq.elementAt((int)var1)).name;
            }
            if (this.a.b == 2) {
                return ((Enemy)this.aq.elementAt((int)var1)).name;
            }
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
        return "";
    }

    @Override
    public final void d() {
        super.d();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
        super.b(var1, var2, var3);
        if (this.a.b >= this.w()) return;
        this.c(var1, var2);
        switch (var1) {
            case 55: {
                vdtt_hm var5 = (vdtt_hm)var2;
                vdtt_mn var4 = this;
                try {
                    Member var8 = var4.i(var5.a);
                    GameSrc.gI();
                    GameSrc.i(var8.name);
                    return;
                }
                catch (Exception var18) {
                    Utlis.a(var18);
                    return;
                }
            }
            case 56: {
                vdtt_hm var5 = (vdtt_hm)var2;
                vdtt_mn var4 = this;
                try {
                    Member var8 = var4.i(var5.a);
                    Message var6 = new Message(46);
                    var6.writeUTF(var8.name);
                    var6.send();
                    return;
                }
                catch (Exception var17) {
                    Utlis.a(var17);
                    return;
                }
            }
            case 57: {
                vdtt_hm var5 = (vdtt_hm)var2;
                vdtt_mn var4 = this;
                try {
                    Member var8 = var4.i(var5.a);
                    Message var6 = new Message(47);
                    var6.writeUTF(var8.name);
                    var6.send();
                    return;
                }
                catch (Exception var16) {
                    Utlis.a(var16);
                    return;
                }
            }
            case 100: {
                Binary.a("friend" + Char.gI().idEntity, this.al.m);
                this.B();
                return;
            }
            case 101: {
                Binary.a("enermy" + Char.gI().idEntity, this.am.m);
                this.C();
                return;
            }
            case 104: {
                try {
                    new Message(42).send();
                    return;
                }
                catch (Exception var15) {
                    Utlis.a(var15);
                    return;
                }
            }
            case 105: {
                boolean var9;
                GameSrc.gI().cb = this.W.m = (var9 = this.W.m);
                return;
            }
            case 106: {
                mConfig.gI().a(38, this.X.m);
                return;
            }
            case 2000: {
                GameSrc.gI();
                vdtt_hm var10 = (vdtt_hm)var2;
                GameSrc.g(var10.f);
                return;
            }
            case 2001: {
                vdtt_hm var5 = (vdtt_hm)var2;
                vdtt_mn var4 = this;
                try {
                    if (var4.a.b == 1) {
                        Message var7 = new Message(76);
                        var7.writeUTF(var4.h(var5.a));
                        var7.send();
                        return;
                    }
                    if (var4.a.b != 2) return;
                    Message var7 = new Message(-18);
                    var7.writeUTF(var4.h(var5.a));
                    var7.send();
                    return;
                }
                catch (Exception var14) {
                    Utlis.a(var14);
                    return;
                }
            }
            case 2005: {
                vdtt_hm var5 = (vdtt_hm)var2;
                vdtt_mn var4 = this;
                try {
                    if (var4.a.b == 0) {
                        Char var21 = (Char)var4.Z.elementAt(var5.a);
                        GameSrc.gI();
                        GameSrc.e(var21.name);
                        return;
                    }
                    try {
                        GameSrc.gI();
                        GameSrc.e(var4.h(var5.a));
                        return;
                    }
                    catch (Exception var19) {
                        Utlis.a(var19);
                        return;
                    }
                }
                catch (Exception var20) {
                    Utlis.a(var20);
                }
                return;
            }
            case 2006: {
                vdtt_hm var11 = (vdtt_hm)var2;
                try {
                    Message var7 = Message.c((byte)15);
                    var7.writeUTF(var11.f);
                    var7.send();
                    return;
                }
                catch (Exception var13) {
                    Utlis.a(var13);
                    return;
                }
            }
        }
    }

    @Override
    public final void b(int var1, Object var2) {
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        if (this.a.b < this.w()) {
            if (var1.b >= 8000 && var1.b < 9000) {
                boolean var11;
                int var4 = var1.b - 8000;
                if (this.a.b == 1) {
                    boolean var112;
                    vdtt_bb var14 = this.an[0][var4];
                    var14.m = var112 = !this.an[0][var4].m;
                    return;
                }
                vdtt_bb var14 = this.an[1][var4];
                var14.m = var11 = !this.an[1][var4].m;
                return;
            }
            switch (var1.b) {
                case 101: {
                    if (GameSrc.gI().bq != null && !GameSrc.gI().bq.isEmpty()) {
                        this.aj = true;
                        this.A();
                        this.f(this.w());
                        this.P.n.b = 4;
                        this.O.a(3);
                        this.z();
                        return;
                    }
                    try {
                        new Message(41).send();
                        break;
                    }
                    catch (Exception var10) {
                        Utlis.a(var10);
                        return;
                    }
                }
                case 102: {
                    try {
                        new Message(44).send();
                        break;
                    }
                    catch (Exception var9) {
                        Utlis.a(var9);
                        return;
                    }
                }
                case 103: {
                    this.ak = true;
                    vdtt_mn.K();
                    return;
                }
                case 1001: {
                    if (var1.j.k < 0) break;
                    ad = var1.j.k;
                    this.ah.a(var1.j.k);
                    this.J();
                    return;
                }
                case 1002: {
                    this.H.a(new vdtt_jg(this.H, this));
                    return;
                }
                case 1003: {
                    if (var1.j.k < 0) break;
                    int var4 = var3;
                    var3 = var2;
                    var2 = var1.j.k;
                    Vector<vdtt_ir> var5 = new Vector<vdtt_ir>();
                    String var6 = "";
                    if (this.a.b == 0) {
                        if (this.ah.h() == 2) {
                            Char var7 = (Char)this.Z.elementAt(var2);
                            if (!var7.equals(Char.gI())) {
                                if (GameSrc.gI().bq != null && !GameSrc.gI().bq.isEmpty()) {
                                    if (GameSrc.gI().bq.isLeader() && !GameSrc.gI().bq.isMember(var7.name)) {
                                        var5.addElement(new vdtt_ir(2005, Caption.ex));
                                    }
                                } else {
                                    var5.addElement(new vdtt_ir(2005, Caption.cj));
                                }
                                var6 = vdtt_mn.a(var5, var7.name);
                            }
                        } else {
                            Member var12 = this.i(var2);
                            if (!var12.name.equals(Char.gI().name)) {
                                mParty var8;
                                if (this.ah.h() == 0 && GameSrc.gI().bq != null && GameSrc.gI().bq.isLeader()) {
                                    var5.addElement(new vdtt_ir(56, Caption.kt));
                                    var5.addElement(new vdtt_ir(57, Caption.ku));
                                }
                                var6 = vdtt_mn.a(var5, var12.name);
                                if (!(this.ah.h() != 1 || GameSrc.gI().bq != null && !GameSrc.gI().bq.isEmpty() || (var8 = (mParty)this.Y.elementAt(var2)).d() || var8.c)) {
                                    var5.addElement(new vdtt_ir(55, Caption.kv));
                                }
                            }
                        }
                    } else if (this.a.b == 1) {
                        Friend var13 = (Friend)this.aa.elementAt(var2);
                        if (var13.type == 2) {
                            var5.addElement(new vdtt_ir(2000, Caption.ha));
                            var5.addElement(new vdtt_ir(2001, Caption.hb));
                        }
                        if (var13.type < 2) {
                            var5.addElement(new vdtt_ir(2001, Caption.hc));
                        }
                        if (GameSrc.gI().bq != null && !GameSrc.gI().bq.isEmpty()) {
                            if (GameSrc.gI().bq.isLeader() && !GameSrc.gI().bq.isMember(var13.name)) {
                                var5.addElement(new vdtt_ir(2005, Caption.ex));
                            }
                        } else {
                            var5.addElement(new vdtt_ir(2005, Caption.ew));
                        }
                        var5.addElement(new vdtt_ir(2006, Caption.xl));
                        var6 = vdtt_mn.a(var5, var13.name);
                    } else if (this.a.b == 2) {
                        Enemy var15 = (Enemy)this.aq.elementAt(var2);
                        var5.addElement(new vdtt_ir(2001, Caption.hd));
                        if (GameSrc.gI().bq != null && !GameSrc.gI().bq.isEmpty()) {
                            if (GameSrc.gI().bq.isLeader() && !GameSrc.gI().bq.isMember(var15.name)) {
                                var5.addElement(new vdtt_ir(2005, Caption.ex));
                            }
                        } else {
                            var5.addElement(new vdtt_ir(2005, Caption.cj));
                        }
                        var6 = vdtt_mn.a(var5, var15.name);
                    }
                    this.a(var5, var6, var2, var3, var4);
                    return;
                }
                case 1004: {
                    this.H();
                    return;
                }
                case 1005: {
                    this.I();
                }
            }
        }
    }

    private void I() {
        int var1 = 0;
        for (int var2 = 0; var2 < this.aa.size(); ++var2) {
            if (((Friend)this.aa.get((int)var2)).type != 2) continue;
            this.g(var2);
            ++var1;
        }
        if (var1 > 0) {
            DataCenter.gI().currentScreen.c(Utlis.b(Caption.qT, String.valueOf(var1)), -1);
        }
    }

    @Override
    public final void f(int var1) {
        super.f(var1);
        ac = var1;
        if (this.ah != null) {
            if (this.a.b == 0) {
                this.ah.a(ad);
                this.J();
                return;
            }
            if (this.a.b == this.w()) {
                this.O.a(3);
                this.z();
                return;
            }
            if (this.a.b == 1) {
                this.aq = this.aa;
                return;
            }
            if (this.a.b == 2) {
                this.aq = this.ab;
            }
        }
    }

    private void J() {
        if (this.ah != null) {
            switch (this.ah.h()) {
                case 1: {
                    vdtt_mn.K();
                }
            }
        }
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        if (!this.aj) {
            var1.removeElementAt(0);
        }
        if (this.a.b == 0) {
            var1.addElement(this.ah.f());
            var1.addElement(this.ag[0][this.ah.h()].a(1003, (vdtt_x)this));
        } else if (this.a.b == 1) {
            for (int var4 = 0; var4 < this.ao[0].length; ++var4) {
                int var2 = this.ag[1][0].cx + this.an[0][var4].cx;
                int var3 = this.ag[1][0].cy + this.an[0][var4].cy - this.ag[1][0].f;
                if (!Utlis.a(this.ag[1][0].cx, this.ag[1][0].cy, this.ag[1][0].cx + this.ag[1][0].width, this.ag[1][0].cy + this.ag[1][0].height, var2, var3) || !Utlis.a(this.ag[1][0].cx, this.ag[1][0].cy, this.ag[1][0].cx + this.ag[1][0].width, this.ag[1][0].cy + this.ag[1][0].height, var2 + this.an[0][var4].width, var3 + this.an[0][var4].height)) continue;
                this.ao[0][var4].cx = (short)var2;
                this.ao[0][var4].cy = (short)var3;
                var1.addElement(this.ao[0][var4].a(8000 + var4, (vdtt_x)this));
            }
            var1.addElement(this.ag[1][0].a(1003, (vdtt_x)this));
        } else if (this.a.b == 2) {
            for (int var4 = 0; var4 < this.ao[1].length; ++var4) {
                int var2 = this.ag[2][0].cx + this.an[1][var4].cx;
                int var3 = this.ag[2][0].cy + this.an[1][var4].cy - this.ag[2][0].f;
                if (!Utlis.a(this.ag[2][0].cx, this.ag[2][0].cy, this.ag[2][0].cx + this.ag[2][0].width, this.ag[2][0].cy + this.ag[2][0].height, var2, var3) || !Utlis.a(this.ag[2][0].cx, this.ag[2][0].cy, this.ag[2][0].cx + this.ag[2][0].width, this.ag[2][0].cy + this.ag[2][0].height, var2 + this.an[1][var4].width, var3 + this.an[1][var4].height)) continue;
                this.ao[1][var4].cx = (short)var2;
                this.ao[1][var4].cy = (short)var3;
                var1.addElement(this.ao[1][var4].a(8000 + var4, (vdtt_x)this));
            }
            var1.addElement(this.ag[2][0].a(1003, (vdtt_x)this));
        }
        return var1;
    }

    @Override
    public final void b(Graphics var1) {
        if (this.aj) {
            super.b(var1);
        } else {
            this.a(var1, (int)this.cx, (int)this.cy, (int)this.width, (int)this.height, Caption.cj, (byte)2, this.J);
        }
        if (this.a.b == 0) {
            this.ah.a(var1);
            this.a(var1, this.cx + 4, this.cy + this.f() + 22);
            this.a(var1, this.ag[0][this.ah.h()]);
            switch (this.ah.h()) {
                case 0: {
                    Graphics var4 = var1;
                    vdtt_mn var3 = this;
                    for (int var7 = 0; var7 < var3.ag[0][var3.ah.h()].i; ++var7) {
                        if (!var3.ag[0][var3.ah.h()].b(var7)) continue;
                        try {
                            int var5;
                            Member var8 = (Member)GameSrc.gI().bq.vMember.elementAt(var7);
                            var3.a(var4, 2, var7 * var3.ag[0][var3.ah.h()].h, var3.ag[0][var3.ah.h()].width - 2, var3.ag[0][var3.ah.h()].h - 2, 46, 22, 23, 1, 1);
                            if (var7 == var3.ag[0][var3.ah.h()].k) {
                                vdtt_cz.a(var4, 3, 1 + var7 * var3.ag[0][var3.ah.h()].h, var3.ag[0][var3.ah.h()].width - 4, var3.ag[0][var3.ah.h()].h - 3);
                            }
                            int var6 = 32;
                            int var2 = var7 * var3.ag[0][var3.ah.h()].h + 8;
                            vdtt_y.a(var4, var8.a(), 0, 5, var2 - 5, 100);
                            int n = var5 = var7 == var3.ag[0][var3.ah.h()].k ? -2560 : -1;
                            if (var7 == var3.ag[0][var3.ah.h()].l && !var8.name.equals(Char.gI().name)) {
                                ++var6;
                                ++var2;
                            }
                            vdtt_dd.a(vdtt_dd.d, var4, Caption.zc[3] + " " + var8.name, var6, var2, 0, var5);
                            vdtt_dd var9 = vdtt_dd.d;
                            StringBuilder var10 = new StringBuilder().append(Caption.zc[5]).append(" ").append(DataCenter.gI().a(var8.d));
                            DataCenter.gI();
                            vdtt_dd.a(var9, var4, var10.append(DataCenter.b(var8.d)).toString(), var6, var2 + 10, 0, var5);
                            if (var7 != 0) continue;
                            vdtt_dd.a(vdtt_dd.d, var4, "(" + Caption.kq + ")", var3.width - 8 - 15, var2 + var3.ag[0][var3.ah.h()].h / 2 - 15, 1, -7812062);
                            if (!GameSrc.gI().bq.c) continue;
                            vdtt_cz.a(var4, 44, 0, var3.width - 8 - 28, var2 + var3.ag[0][var3.ah.h()].h / 2 - 9, 0);
                            continue;
                        }
                        catch (Exception var8) {
                            // empty catch block
                        }
                    }
                    break;
                }
                case 1: {
                    this.f(var1);
                    break;
                }
                case 2: {
                    this.g(var1);
                }
            }
            this.a(var1);
            this.a(var1, this.cx + 4, this.cy + this.f());
            if (this.ah.h() == 2) {
                vdtt_dd.a(vdtt_dd.d, var1, Caption.gY + this.Z.size(), 10, this.h() - 10, 0, -1);
            }
            this.ag[0][this.ah.h()].b(var1, this);
        } else if (this.a.b == 1) {
            this.a(var1, this.cx + 4, this.cy + this.f());
            this.a(var1, this.ag[1][0]);
            for (int var2 = 0; var2 < this.ag[1][0].i; ++var2) {
                if (!this.ag[1][0].b(var2)) continue;
                if (var2 == this.ag[1][0].k) {
                    vdtt_cz.a(var1, 0, var2 * this.ag[1][0].h, this.ag[1][0].width, this.ag[1][0].h - 1);
                }
                Friend var13 = (Friend)this.aq.elementAt(var2);
                int var5 = var2;
                Graphics var4 = var1;
                vdtt_mn var3 = this;
                try {
                    if (var13.isOnline) {
                        vdtt_cz.a(var4, 302, 0, 24, 6 + var5 * var3.ag[1][0].h, 20);
                    } else if (var13.type == 1) {
                        vdtt_cz.a(var4, 304, 0, 24, 6 + var5 * var3.ag[1][0].h, 20);
                    } else {
                        vdtt_cz.a(var4, 303, 0, 24, 6 + var5 * var3.ag[1][0].h, 20);
                    }
                    if (var5 == var3.ag[1][0].l) {
                        vdtt_dd.b(vdtt_dd.d, var4, var13.name + (var13.type == 2 ? Caption.gZ : ""), 37, 11 + var5 * var3.ag[1][0].h, 0, -3089954, -16777216);
                    } else {
                        vdtt_dd.b(vdtt_dd.d, var4, var13.name + (var13.type == 2 ? Caption.gZ : ""), 36, 10 + var5 * var3.ag[1][0].h, 0, -3089954, -16777216);
                    }
                    int var7 = var4.e;
                    int var6 = var4.f;
                    var3.a(var4, var7 + var3.an[0][var5].cx, var6 + var3.an[0][var5].cy);
                    var3.an[0][var5].b(var4);
                    var3.a(var4, var7, var6);
                    continue;
                }
                catch (Exception var11) {
                    Utlis.a(var11);
                }
            }
            this.a(var1);
            vdtt_dd.a(vdtt_dd.b, var1, Caption.pH + this.aq.size(), this.V.cx, this.V.cy - 6, 0, -1);
            this.ag[1][0].b(var1, this);
        } else if (this.a.b == 2) {
            this.a(var1, this.cx + 4, this.cy + this.f());
            this.a(var1, this.ag[2][0]);
            for (int var2 = 0; var2 < this.ag[2][0].i; ++var2) {
                if (!this.ag[2][0].b(var2)) continue;
                if (var2 == this.ag[2][0].k) {
                    vdtt_cz.a(var1, 0, var2 * this.ag[2][0].h, this.ag[2][0].width, this.ag[2][0].h - 1);
                }
                Enemy var14 = (Enemy)this.aq.elementAt(var2);
                if (var14.isOnline) {
                    vdtt_cz.a(var1, 302, 0, 24, 6 + var2 * this.ag[2][0].h, 20);
                } else {
                    vdtt_cz.a(var1, 304, 0, 24, 6 + var2 * this.ag[2][0].h, 20);
                }
                if (var2 == this.ag[2][0].l) {
                    vdtt_dd.b(vdtt_dd.d, var1, var14.name, 37, 11 + var2 * this.ag[2][0].h, 0, -1, -16777216);
                } else {
                    vdtt_dd.b(vdtt_dd.d, var1, var14.name, 36, 10 + var2 * this.ag[2][0].h, 0, -1, -16777216);
                }
                int var7 = var1.e;
                int var6 = var1.f;
                this.a(var1, var7 + this.an[1][var2].cx, var6 + this.an[1][var2].cy);
                this.an[1][var2].b(var1);
                this.a(var1, var7, var6);
            }
            this.a(var1);
            vdtt_dd.a(vdtt_dd.b, var1, Caption.pH + this.aq.size(), this.V.cx, this.V.cy - 6, 0, -1);
            this.ag[2][0].b(var1, this);
        }
    }

    private void f(Graphics var1) {
        for (int var2 = 0; var2 < this.ag[0][this.ah.h()].i; ++var2) {
            if (!this.ag[0][this.ah.h()].b(var2)) continue;
            try {
                int var7;
                mParty var3 = (mParty)this.Y.elementAt(var2);
                Member var4 = (Member)var3.vMember.firstElement();
                this.a(var1, 2, var2 * this.ag[0][this.ah.h()].h, this.ag[0][this.ah.h()].width - 2, this.ag[0][this.ah.h()].h - 2, 46, 22, 23, 1, 1);
                if (var2 == this.ag[0][this.ah.h()].k) {
                    vdtt_cz.a(var1, 3, 1 + var2 * this.ag[0][this.ah.h()].h, this.ag[0][this.ah.h()].width - 4, this.ag[0][this.ah.h()].h - 3);
                }
                int var5 = 32;
                int var6 = var2 * this.ag[0][this.ah.h()].h + 8;
                vdtt_y.a(var1, var4.a(), 0, 5, var6 - 5, 100);
                int n = var7 = var2 == this.ag[0][this.ah.h()].k ? -2560 : -1;
                if (var2 == this.ag[0][this.ah.h()].l && !var4.name.equals(Char.gI().name)) {
                    ++var5;
                    ++var6;
                }
                vdtt_dd.a(vdtt_dd.d, var1, Caption.zc[3] + " " + var4.name, var5, var6, 0, var7);
                if (var3.c) {
                    vdtt_cz.a(var1, 44, 0, this.width - 8 - 28, var6 + this.ag[0][this.ah.h()].h / 2 - 9, 0);
                }
                vdtt_dd var8 = vdtt_dd.d;
                StringBuilder var9 = new StringBuilder().append(Caption.zc[5]).append(" ").append(DataCenter.gI().a(var4.d));
                DataCenter.gI();
                vdtt_dd.a(var8, var1, var9.append(DataCenter.b(var4.d)).toString(), var5, var6 + 10, 0, var7);
                if (var3.d()) {
                    vdtt_dd.a(vdtt_dd.d, var1, Caption.kr, this.width - 8 - 15, var6 + this.ag[0][this.ah.h()].h / 2 - 15, 1, -65536);
                    continue;
                }
                vdtt_dd.a(vdtt_dd.d, var1, "(" + var3.d + Caption.ks, this.width - 8 - 15, var6 + this.ag[0][this.ah.h()].h / 2 - 15, 1, -7812062);
                continue;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private void g(Graphics var1) {
        try {
            for (int var2 = 0; var2 < this.ag[0][this.ah.h()].i; ++var2) {
                int var6;
                if (!this.ag[0][this.ah.h()].b(var2)) continue;
                Char var3 = (Char)this.Z.get(var2);
                this.a(var1, 2, var2 * this.ag[0][this.ah.h()].h, this.ag[0][this.ah.h()].width - 2, this.ag[0][this.ah.h()].h - 2, 46, 22, 23, 1, 1);
                if (var2 == this.ag[0][this.ah.h()].k) {
                    vdtt_cz.a(var1, 3, 1 + var2 * this.ag[0][this.ah.h()].h, this.ag[0][this.ah.h()].width - 4, this.ag[0][this.ah.h()].h - 3);
                }
                int var4 = 32;
                int var5 = var2 * this.ag[0][this.ah.h()].h + 8;
                vdtt_y.a(var1, var3.ag(), 0, 5, var5 - 5, 100);
                int n = var6 = var2 == this.ag[0][this.ah.h()].k ? -2560 : -1;
                if (var2 == this.ag[0][this.ah.h()].l && !var3.name.equals(Char.gI().name)) {
                    ++var4;
                    ++var5;
                }
                vdtt_dd.a(vdtt_dd.d, var1, Caption.zc[3] + " " + var3.name, var4, var5, 0, var6);
                vdtt_dd var7 = vdtt_dd.d;
                StringBuilder var8 = new StringBuilder().append(Caption.zc[5]).append(" ").append(DataCenter.gI().a(var3.w()));
                DataCenter.gI();
                vdtt_dd.a(var7, var1, var8.append(DataCenter.b(var3.w())).toString(), var4, var5 + 10, 0, var6);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public final void a_() {
        boolean var2;
        super.a_();
        if (this.a.b == 0) {
            String var3;
            this.ah.e();
            for (int var1 = 0; var1 < this.ag[0].length; ++var1) {
                this.ag[0][this.ah.h()].a();
            }
            if (GameSrc.gI().bq != null && !GameSrc.gI().bq.isEmpty()) {
                this.aj = true;
                if (GameSrc.gI().bq.isLeader()) {
                    this.V.d = var2 = false;
                    this.W.d = var2 = false;
                } else {
                    this.V.d = var2 = true;
                    this.W.d = var2 = true;
                }
            } else {
                this.V.d = var2 = true;
                this.W.d = var2 = true;
            }
            if (GameSrc.gI().bq != null && !GameSrc.gI().bq.isEmpty()) {
                this.T.l = GameSrc.gI().bq.vMember.size() == 1 ? (var3 = Caption.ko) : (var3 = Caption.kj);
                this.T.b(false);
                this.S.l = var3 = Caption.kp;
            } else {
                this.T.b(true);
                this.S.l = var3 = Caption.kn;
            }
        } else if (this.a.b == 1) {
            int var4;
            this.ag[1][0].a();
            int var1 = 0;
            for (var4 = 0; var4 < this.aa.size(); ++var4) {
                if (((Friend)this.aa.get((int)var4)).type != 2) continue;
                ++var1;
            }
            this.ae.a(var1 == 0);
            var1 = 0;
            for (var4 = 0; var4 < this.an[0].length; ++var4) {
                if (!this.an[0][var4].m) continue;
                ++var1;
            }
            this.af.a(var1 == 0);
        } else if (this.a.b == 2) {
            this.ag[2][0].a();
            int var1 = 0;
            for (int var4 = 0; var4 < this.an[1].length; ++var4) {
                if (!this.an[1][var4].m) continue;
                ++var1;
            }
            this.af.a(var1 == 0);
        }
        if (GameSrc.gI().idTask == 5 && GameSrc.gI().idStep == 2) {
            this.y();
        }
        vdtt_bb var5 = this.W;
        var5.m = var2 = GameSrc.gI().cb;
    }

    private Member i(int var1) {
        Member var2 = null;
        if (var1 >= 0) {
            var2 = this.ah.h() == 1 ? (Member)((mParty)this.Y.elementAt((int)var1)).vMember.firstElement() : (Member)GameSrc.gI().bq.vMember.elementAt(var1);
        }
        return var2;
    }

    private static void K() {
        try {
            new Message(45).send();
        }
        catch (Exception var1) {
            Utlis.a(var1);
        }
    }
}

