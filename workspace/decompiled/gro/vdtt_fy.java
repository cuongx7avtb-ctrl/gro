/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.vdtt_fw;
import java.util.Comparator;

final class vdtt_fy
implements Comparator {
    vdtt_fy() {
    }

    public final int compare(Object var1, Object var2) {
        return ((vdtt_fw)var1).d[0].cx - ((vdtt_fw)var2).d[0].cx;
    }
}

