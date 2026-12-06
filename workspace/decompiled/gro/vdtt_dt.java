/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.vdtt_ds;
import java.util.Comparator;

final class vdtt_dt
implements Comparator {
    vdtt_dt() {
    }

    public final int compare(Object var1, Object var2) {
        return ((vdtt_ds)var1).b - ((vdtt_ds)var2).b;
    }
}

