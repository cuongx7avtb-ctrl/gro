/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.AppListener;
import gro.Session;
import gro.Utlis;
import java.net.SocketTimeoutException;

final class TRecvMessage
extends Thread {
    final Session a;

    TRecvMessage(Session var1) {
        this.a = var1;
    }

    @Override
    public final void run() {
        while (this.a.isConnected) {
            try {
                if (this.a.reader != null) {
                    boolean var1 = false;
                    this.a.waitThreadRecv = false;
                    Session.a(this.a, this.a.reader, false);
                    continue;
                }
                Utlis.a(500L);
            }
            catch (SocketTimeoutException var1) {
            }
            catch (Exception var2) {
                AppListener.logExit("TRecvMessage: mat ket noi voi server (" + var2 + ")", var2);
                this.a.close();
                Thread.currentThread().interrupt();
            }
        }
    }
}

