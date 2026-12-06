/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.vdtt_gk;
import java.util.Comparator;

final class vdtt_gl
implements Comparator {
    vdtt_gl() {
    }

    public final int compare(Object var1, Object var2) {
        return ((vdtt_gk)var1).d - ((vdtt_gk)var2).d;
    }
}

