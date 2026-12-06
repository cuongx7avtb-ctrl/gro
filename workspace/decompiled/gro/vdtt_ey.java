/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Entity;
import gro.Graphics;

public final class vdtt_ey
extends Entity {
    public boolean k = true;

    public vdtt_ey(int var1, int var2) {
        this.setXY(var1, var2);
    }

    public vdtt_ey(int var1, int var2, boolean var3) {
        this.setXY(var1, var2);
        this.k = var3;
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
        return this.cy - this.height / 2;
    }

    @Override
    public final int maxY() {
        return this.cy + this.height / 2;
    }

    @Override
    public final void paintTop(Graphics var1) {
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
        return 2;
    }
}

