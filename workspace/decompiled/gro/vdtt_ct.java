/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.AppListener;
import gro.DataCenter;
import gro.Message;
import gro.Utlis;

final class vdtt_ct
implements Runnable {
    vdtt_ct() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void run() {
        Message var1;
        block7: {
            var1 = null;
            boolean var2 = false;
            try {
                var2 = true;
                var1 = Message.c((byte)-76);
                var1.writeUTF(AppListener.gI().i);
                var1.writeInt(DataCenter.gI().ver1);
                var1.writeInt(DataCenter.gI().ver2);
                var1.k();
                var2 = false;
                break block7;
            }
            catch (Exception var7) {
                Utlis.a(var7);
                var2 = false;
            }
            finally {
                if (var2 && var1 != null) {
                    var1.close();
                }
            }
            if (var1 != null) {
                var1.close();
                return;
            }
            return;
        }
        var1.close();
    }
}

