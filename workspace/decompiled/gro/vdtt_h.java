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
import core.listener.SaveScreenShotListener;
import gro.AppListener;
import gro.Caption;
import gro.vdtt_dd;
import gro.vdtt_gq;

public final class vdtt_h
implements SaveScreenShotListener {
    final AppListener a;

    public vdtt_h(AppListener var1) {
        this.a = var1;
    }

    @Override
    public final void a() {
        String var1 = Gdx.app.getType() == Application.ApplicationType.Android ? Caption.vG : (Gdx.app.getType() == Application.ApplicationType.iOS ? Caption.vF : Caption.vH);
        vdtt_gq.gI().a(var1, vdtt_dd.d, -2560);
    }

    @Override
    public final void b() {
        vdtt_gq.gI().a(Caption.vI, vdtt_dd.d, -65536);
    }
}

