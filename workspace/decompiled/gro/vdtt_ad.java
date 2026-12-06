/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.EntityPanel;
import gro.Utlis;
import gro.vdtt_ek;

final class vdtt_ad
implements Runnable {
    vdtt_ad() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void run() {
        while (true) {
            try {
                while (true) {
                    Object object = EntityPanel.v;
                    synchronized (object) {
                        try {
                            EntityPanel.v.wait(3600000L);
                        }
                        catch (Exception var6) {
                            Utlis.a(var6);
                        }
                    }
                    while (EntityPanel.x.size() > 0) {
                        EntityPanel.a((vdtt_ek)EntityPanel.x.remove(0));
                    }
                    object = EntityPanel.w;
                    synchronized (object) {
                        EntityPanel.w.notify();
                    }
                }
            }
            catch (Exception var8) {
                Utlis.a(var8);
                continue;
            }
            break;
        }
    }
}

