/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.EntityPanel;
import gro.Utlis;
import gro.vdtt_ek;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

final class vdtt_ae
implements Runnable {
    private static final int WORKERS = 8;
    private static final ExecutorService POOL = Executors.newFixedThreadPool(8, new ThreadFactory(){

        @Override
        public Thread newThread(Runnable var1) {
            Thread var2 = new Thread(var1, "img-download");
            var2.setDaemon(true);
            return var2;
        }
    });

    vdtt_ae() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void run() {
        while (true) {
            try {
                block10: while (true) {
                    Object object = EntityPanel.w;
                    synchronized (object) {
                        try {
                            EntityPanel.w.wait(3600000L);
                        }
                        catch (Exception var4) {
                            Utlis.a(var4);
                        }
                    }
                    while (true) {
                        vdtt_ek var1;
                        if (EntityPanel.y.size() <= 0) continue block10;
                        try {
                            var1 = (vdtt_ek)EntityPanel.y.remove(0);
                        }
                        catch (Exception var3) {
                            continue block10;
                        }
                        POOL.execute(new Runnable(){
                            final /* synthetic */ vdtt_ae this$0;
                            {
                                this.this$0 = this$0;
                            }

                            @Override
                            public void run() {
                                try {
                                    EntityPanel.b(var1);
                                }
                                catch (Throwable var1x) {
                                    Utlis.a(new Exception(var1x));
                                }
                            }
                        });
                    }
                    break;
                }
            }
            catch (Exception var6) {
                Utlis.a(var6);
                continue;
            }
            break;
        }
    }
}

