/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Application$ApplicationType
 *  com.badlogic.gdx.Gdx
 */
package gro;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import core.listener.LoginCallback;
import gro.AppListener;
import gro.DataCenter;
import gro.GameSrc;
import gro.vdtt_cs;

final class vdtt_g
implements LoginCallback {
    final AppListener a;

    vdtt_g(AppListener var1) {
        this.a = var1;
    }

    @Override
    public final void a(String var1, String var2, String var3) {
        DataCenter.gI().currentScreen.h();
        DataCenter.gI();
        if (DataCenter.c(var1)) {
            DataCenter.gI().r();
        }
        this.a.i = var3;
        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            vdtt_cs.v();
        }
    }

    @Override
    public final void a(String var1) {
        DataCenter.gI().currentScreen.h();
        if (var1 != null && !var1.isEmpty()) {
            if (!var1.toLowerCase().contains("json")) {
                DataCenter.gI().currentScreen.c(var1, -65536);
                return;
            }
            if (DataCenter.gI().currentScreen instanceof GameSrc) {
                AppListener.gI();
                AppListener.p();
            }
        }
    }
}

