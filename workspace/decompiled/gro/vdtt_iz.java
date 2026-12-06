/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Entity;
import gro.Graphics;
import gro.vdtt_cz;

public final class vdtt_iz
extends Entity {
    public int k;
    public int l;

    @Override
    public final void paintTop(Graphics var1) {
        var1.d(this.k);
        vdtt_cz.b(var1, this.l, 0, this.cx, this.cy, 3);
        var1.m = 1.0f;
    }

    @Override
    public final int minX() {
        return 0;
    }

    @Override
    public final int maxX() {
        return 0;
    }

    @Override
    public final int minY() {
        return 0;
    }

    @Override
    public final int maxY() {
        return 0;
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
        return 4;
    }
}

