/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Item;
import gro.Message;
import java.io.IOException;

public final class Thu {
    public int a;
    public String b = "";
    public String c = "";
    public String d = "";
    public Item e;
    public int f;
    public int g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public int l;

    public final void a(Message var1) throws IOException {
        this.a = var1.readShort();
        this.k = var1.readBoolean();
        this.b = var1.reader.readUTF();
        this.c = var1.reader.readUTF();
        this.d = var1.reader.readUTF();
        this.f = var1.readInt();
        this.g = var1.readInt();
        this.h = var1.readInt();
        this.i = var1.readInt();
        this.j = var1.readLong();
        this.l = var1.readInt();
        if (this.h > 0 && this.j == (long)this.h) {
            this.j = 0L;
        }
        Item var2 = new Item();
        var2.a(var1);
        if (var2.id >= 0) {
            this.e = var2;
        }
    }

    private long b() {
        if (this.f > 0) {
            return this.f;
        }
        if (this.g > 0) {
            return this.g;
        }
        if (this.h > 0) {
            return this.h;
        }
        if (this.i > 0) {
            return this.i;
        }
        return this.j > 0L ? this.j : 0L;
    }

    public final boolean a() {
        return this.e != null || this.b() > 0L;
    }
}

