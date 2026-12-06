/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Caption;
import gro.DataCenter;
import gro.Graphics;
import gro.MainScreen;
import gro.Message;
import gro.vdtt_ap;
import gro.vdtt_bz;
import gro.vdtt_dd;
import gro.vdtt_hi;
import gro.vdtt_x;
import java.util.Vector;

public final class vdtt_ls
extends vdtt_ap {
    private vdtt_bz a;
    private String b;

    public vdtt_ls(MainScreen var1, String var2) {
        int var3;
        this.b = var2;
        this.e = (byte)2;
        this.H = var1;
        this.J = false;
        this.a(220, 125);
        this.a = new vdtt_bz(85, 50, 100, "", this, 0, 2, 0);
        this.a.l = var3 = 12;
        this.a(this.a);
        this.a(Caption.bi, 100);
    }

    @Override
    public final void b(int var1, Object var2, vdtt_x var3) {
    }

    @Override
    public final void b(int var1, Object var2) {
    }

    @Override
    public final void b(Graphics var1) {
        this.e(var1);
        vdtt_dd.b(vdtt_dd.d, var1, Caption.jx, 80, 20, 1, -1, -16777216);
        vdtt_dd.b(vdtt_dd.d, var1, this.b, 85, 20, 0, -1, -16777216);
        vdtt_dd.b(vdtt_dd.d, var1, Caption.ho, 80, 38, 1, -1, -16777216);
        vdtt_dd.b(vdtt_dd.d, var1, "1%", 85, 38, 0, -3089954, -16777216);
        vdtt_ls.a(var1, 85, 38, "1%", (byte)0);
        vdtt_dd.b(vdtt_dd.d, var1, Caption.jy, 80, 56, 1, -1, -16777216);
    }

    @Override
    public final void a_() {
    }

    @Override
    public final Vector g() {
        Vector var1 = super.g();
        var1.addElement(new vdtt_hi(0, 0, 0, this.width, this.height, this.I, this));
        return var1;
    }

    @Override
    public final void a(vdtt_hi var1, int var2, int var3) {
        super.a(var1, var2, var3);
        try {
            switch (var1.b) {
                case 100: {
                    vdtt_ls var4 = this;
                    try {
                        Message var5 = Message.c((byte)-98);
                        var5.writeUTF(var4.b);
                        var5.writeInt(var4.a.h());
                        var5.send();
                        break;
                    }
                    catch (Exception var6) {
                        DataCenter.gI().currentScreen.c(Caption.jz, -1);
                    }
                }
                default: {
                    return;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

