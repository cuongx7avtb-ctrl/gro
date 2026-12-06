/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.DataCenter;
import gro.Entity;
import gro.GameSrc;
import gro.Graphics;
import gro.Item;
import gro.Utlis;
import gro.vdtt_cz;
import gro.vdtt_dd;
import gro.vdtt_y;

public final class ItemMap
extends Entity {
    public Item item;
    public short l;
    public short m;
    public short n;
    public short o;
    public boolean p;
    private byte J = (byte)70;
    private int[] K = new int[]{41, 42, 43};
    private int L = 0;
    public int H = 0;
    public int I;

    public ItemMap() {
        this.setSize(25, 25);
        this.height = (short)17;
    }

    public final void a(int var1, int var2, int var3, int var4) {
        this.l = (short)var1;
        this.m = (short)var2;
        this.setXY(var3, var4);
        var1 = Utlis.b(var1 - var3);
        var2 = Utlis.b(var2 - var4);
        this.n = (short)(var1 / 6);
        this.o = (short)(var2 / 6);
        if (this.n <= 0) {
            this.n = 1;
        }
        if (this.o <= 0) {
            this.o = 1;
        }
    }

    @Override
    public final int minX() {
        return this.cx - this.width / 2;
    }

    @Override
    public final int maxX() {
        return this.cx + this.width / 2;
    }

    @Override
    public final int minY() {
        return this.cy - this.height;
    }

    @Override
    public final int maxY() {
        return this.cy;
    }

    public final void m() {
        if (this.H > 0) {
            --this.H;
            if (this.H == 1) {
                GameSrc.gI().vItemMap.remove(this);
            }
        }
        if (this.cx != this.l) {
            this.cx = Utlis.b(this.cx - this.l) < this.n ? this.l : (this.cx > this.l ? (short)(this.cx - this.n) : (short)(this.cx + this.n));
        }
        if (this.cy != this.m) {
            this.cy = Utlis.b(this.cy - this.m) < this.o ? this.m : (this.cy > this.m ? (short)(this.cy - this.o) : (short)(this.cy + this.o));
        }
        if (this.p) {
            if (this.cx == this.l && this.cy == this.m) {
                GameSrc.gI().vItemMap.remove(this);
            } else {
                this.J = (byte)(this.J + 5);
                if (this.J > 100) {
                    this.J = (byte)100;
                }
            }
        }
        if (this.item != null && this.item.getItemTemplate().id == 224 && DataCenter.gI().h % 3 == 0) {
            ++this.L;
            if (this.L >= this.K.length) {
                this.L = 0;
            }
        }
    }

    @Override
    public final void paintTop(Graphics var1) {
        if (this.item.id == 725 || this.item.id == 726) {
            this.J = (byte)80;
        }
        vdtt_y.a(var1, (int)this.item.an(), 0, (int)this.cx, (int)this.cy, (int)this.J, (byte)33);
        if (this.item.getItemTemplate().id == 224) {
            vdtt_cz.a(var1, this.K[this.L], 0, this.cx, this.cy, 33);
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
        if (GameSrc.gI().focusEntity != null && GameSrc.gI().focusEntity.equals(this)) {
            vdtt_dd.b(vdtt_dd.d, var1, this.item.getItemTemplate().name, this.cx, this.cy - this.height - 8, 2, -271475, -10275328);
            int var2 = this.cy - this.height;
            GameSrc.gI().bn.setXY(this.cx, var2 - 20);
            GameSrc.gI().bn.paintTop(var1);
        }
    }

    @Override
    public final int prioritize() {
        return 3;
    }
}

