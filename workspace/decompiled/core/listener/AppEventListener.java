/*
 * Decompiled with CFR 0.152.
 */
package core.listener;

import core.listener.SaveScreenShotListener;
import core.listener.VoiceRecordPermission;

public interface AppEventListener {
    public void a();

    public void a(VoiceRecordPermission var1);

    public boolean b();

    public void a(byte[] var1);

    public boolean c();

    public void a(String var1, SaveScreenShotListener var2);
}

