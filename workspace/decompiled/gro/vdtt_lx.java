/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Caption;
import gro.DataCenter;
import gro.Graphics;
import gro.LoginPCScreen;
import gro.Message;
import gro.Utlis;
import gro.vdtt_ap;
import gro.vdtt_bb;
import gro.vdtt_by;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_nj;
import gro.vdtt_x;

public final class vdtt_lx
extends vdtt_ap {
    private vdtt_by c;
    private vdtt_by d;
    private vdtt_by M;
    private vdtt_bb N;
    private int O;
    public String a;
    public String b;
    private static vdtt_lx P;

    public static vdtt_lx w() {
        return P;
    }

    @Override
    public final void b(int var1, Object var2) {
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        switch (var1.b) {
            case 1002: {
                if (!this.N.m) {
                    DataCenter.gI().currentScreen.c(Caption.au, -1);
                    return;
                }
                this.H.i();
                vdtt_lx var4 = this;
                this.H.i();
                this.a = this.c.i();
                this.b = this.d.i();
                LoginPCScreen.z();
                try (Message var5 = null;){
                    vdtt_nj.d = var4.x();
                    var5 = var4.x();
                    var5.send();
                    return;
                }
                return;
            }
            case 1003: {
                this.k = vdtt_lx.a(Caption.X, Caption.ao, this, this.width / 2 - 100, this.height / 2 - 75);
                return;
            }
        }
    }

    @Override
    public final void b(Graphics var1) {
        this.a(var1, (int)this.cx, (int)this.cy, (int)this.width, (int)this.height, Caption.ai, (byte)2, true);
        vdtt_dd.a(vdtt_dd.d, var1, Caption.ye[0], 15, this.O + 10, 0, -1);
        vdtt_dd.a(vdtt_dd.d, var1, Caption.yf[0], 15, this.O + 25 + 10, 0, -1);
        vdtt_dd.a(vdtt_dd.d, var1, Caption.an, 15, this.O + 50 + 10, 0, -1);
    }

    @Override
    public final void a_() {
    }

    private Message x() {
        Message var1 = null;
        try {
            var1 = Message.c((byte)-128);
            var1.writeUTF(this.a);
            var1.writeUTF(this.b);
            var1.writeUTF(this.M.i());
            var1.writeUTF(DataCenter.gI().s);
            var1.writeByte(DataCenter.gI().t);
            var1.writeInt(DataCenter.gI().ver1);
            var1.writeInt(DataCenter.gI().ver2);
        }
        catch (Exception var3) {
            Utlis.a(var3);
        }
        return var1;
    }
}

