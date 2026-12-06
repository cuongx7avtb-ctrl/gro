/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Session;
import gro.Utlis;
import gro.Writer;

final class RSendMessage
implements Runnable {
    final Session a;

    RSendMessage(Session var1) {
        this.a = var1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void run() {
        while (this.a.isConnected) {
            try {
                boolean var1 = false;
                this.a.waitThreadSend = false;
                while (this.a.vecMessage.size() > 0) {
                    byte[] var3 = (byte[])this.a.vecMessage.firstElement();
                    this.a.vecMessage.removeElement(var3);
                    byte[] var4 = var3;
                    Writer var5 = this.a.writer;
                    for (int var6 = 0; var6 < var4.length; ++var6) {
                        var5.dos.writeByte(var4[var6]);
                    }
                    this.a.writer.dos.flush();
                    Session var2 = this.a;
                    var2.k += var3.length;
                }
                Object object = this.a.lockSendMessage;
                synchronized (object) {
                    try {
                        this.a.lockSendMessage.wait(30000L);
                    }
                    catch (Exception var8) {
                        Utlis.a(var8);
                    }
                }
            }
            catch (Exception var10) {
                this.a.close();
                Thread.currentThread().interrupt();
            }
        }
    }
}

