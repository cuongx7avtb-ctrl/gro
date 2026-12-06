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
import core.listener.LogoutCallback;
import gro.AppListener;
import gro.DataCenter;
import gro.LoginPCScreen;
import gro.vdtt_cd;

final class vdtt_f
implements LogoutCallback {
    final AppListener a;

    vdtt_f(AppListener var1) {
        this.a = var1;
    }

    @Override
    public final void a() {
        AppListener var1 = AppListener.gI();
        vdtt_cd var2 = null;
        var1.i = null;
        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            DataCenter var3 = DataCenter.gI();
            var2 = LoginPCScreen.w();
            var3.currentScreen = var2;
        } else {
            AppListener.gI().k();
        }
    }
}

