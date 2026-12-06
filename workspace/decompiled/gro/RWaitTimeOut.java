/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Session;

final class RWaitTimeOut
implements Runnable {
    final Session a;

    RWaitTimeOut(Session var1) {
        this.a = var1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void run() {
        try {
            Object object = this.a.lockTimeOut;
            synchronized (object) {
                try {
                    this.a.lockTimeOut.wait(20000L);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (this.a.isConnecting) {
                this.a.close();
            }
        }
        catch (Exception var6) {
            Thread.currentThread().interrupt();
        }
    }
}

