/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.ItemOption;
import gro.Utlis;

public final class SkillClan {
    public int a;
    public String b;
    public String c;
    public int d;
    public String e;
    public int f;
    public int g;
    public int h;

    public final ItemOption[] a() {
        if (this.e != null && this.e.length() > 0) {
            String[] var1 = Utlis.a(this.e, ";");
            ItemOption[] var2 = new ItemOption[var1.length];
            for (int var3 = 0; var3 < var1.length; ++var3) {
                var2[var3] = new ItemOption(var1[var3]);
            }
            return var2;
        }
        return null;
    }

    public final String b() {
        return Utlis.f((long)this.h * 1000L);
    }
}

