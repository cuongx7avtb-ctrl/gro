/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Binary;
import gro.Caption;
import gro.CheckVersionScreen;
import gro.DataCenter;
import gro.EntityPanel;
import gro.GameSrc;
import gro.SettingsTab;
import gro.vdtt_aa;
import gro.vdtt_cz;
import gro.vdtt_ek;
import java.util.Vector;

final class vdtt_af
implements Runnable {
    vdtt_af() {
    }

    @Override
    public final void run() {
        try {
            Vector var1 = CheckVersionScreen.v();
            for (int var2 = 0; var2 < var1.size(); ++var2) {
                byte[] var4;
                vdtt_ek var3 = (vdtt_ek)var1.get(var2);
                if (var3.a()) {
                    var4 = Binary.c(DataCenter.gI().URL_SERVER_ASSET + var3.d);
                    if (var4 == null) {
                        return;
                    }
                    if (!Binary.g("arr_savemap")) {
                        Binary.a(var3.e, var4);
                    }
                    Binary.b("arr_check_" + var3.a, var4.length);
                    continue;
                }
                StringBuilder var5 = new StringBuilder().append(DataCenter.gI().URL_SERVER).append(DataCenter.gI().URL_IMG_IOS);
                DataCenter.gI();
                var4 = Binary.c(var5.append(DataCenter.a(var3.d) + 1).append("/").append(var3.d).toString());
                if (var4 == null) {
                    return;
                }
                Binary.a(var4, false);
                Binary.b("arr_check_" + var3.a, var4.length);
                if (!var3.d.toLowerCase().contains("client") && !var3.d.toLowerCase().contains("char")) continue;
                vdtt_cz.b();
                DataCenter.gI().a(false);
                SettingsTab.L();
                GameSrc.gI();
                DataCenter.gI().aQ = false;
                GameSrc.gI().z();
            }
            vdtt_cz.b();
            DataCenter.gI().a(false);
            DataCenter.aT = 1;
            Caption.a();
            SettingsTab.L();
            GameSrc.gI();
            DataCenter.gI().aQ = false;
            GameSrc.gI().z();
            EntityPanel.z = false;
            vdtt_aa.gI().a();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

