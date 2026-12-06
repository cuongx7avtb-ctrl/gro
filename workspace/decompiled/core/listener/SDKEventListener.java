/*
 * Decompiled with CFR 0.152.
 */
package core.listener;

import core.listener.LoginCallback;
import core.listener.LogoutCallback;

public interface SDKEventListener {
    public void a(LoginCallback var1);

    public void a(LogoutCallback var1);

    public void a(String var1, String var2);
}

