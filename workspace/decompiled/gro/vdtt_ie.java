/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Char;
import gro.Entity;
import gro.Skill;
import gro.Utlis;
import gro.vdtt_gj;
import gro.vdtt_if;

public final class vdtt_ie {
    public Char a;
    public Entity b;
    public Skill c;

    public final boolean a() {
        if (Utlis.b((int)this.a.cx, (int)this.a.cy, (int)this.b.cx, (int)this.b.cy) <= 50) {
            vdtt_if var3;
            this.a.j();
            this.a.status = (byte)3;
            this.a.setDir(this.b);
            Char var1 = this.a;
            var1.aU = var3 = new vdtt_if(this.c, this.a, this.b);
            this.a.aw = (byte)-1;
            return false;
        }
        this.a.status = (byte)2;
        if (this.a.pointMove == null) {
            vdtt_gj var2;
            Char var1 = this.a;
            var1.pointMove = var2 = new vdtt_gj(this.b.cx, this.b.cy, 1);
        }
        this.a.pointMove.cx = this.b.cx;
        this.a.pointMove.cy = this.b.cy;
        Utlis.b((int)this.a.cx, (int)this.b.cx);
        Utlis.b((int)this.a.cy, (int)this.b.cy);
        return true;
    }
}

