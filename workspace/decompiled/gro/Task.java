/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Char;
import gro.DataCenter;
import gro.GameSrc;
import gro.Item;
import gro.ItemTemplate;
import gro.Utlis;
import java.util.Vector;

public final class Task {
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public String h;
    public String i;
    public String j;
    public int k;
    public int l;
    public int m;
    public int n;
    public String o;
    public Vector p = new Vector();

    public final Item a() {
        try {
            if (this.o != null && this.o.length() > 0) {
                String[] var1 = this.o.split("@");
                Item var2 = new Item();
                new Item().id = Short.parseShort(var1[0]);
                var2.isLock = Boolean.parseBoolean(var1[1]);
                var2.h = Long.parseLong(var1[2]);
                var2.c(Integer.parseInt(var1[3]));
                var2.g = Byte.parseByte(var1[4]);
                var2.level = Byte.parseByte(var1[5]);
                if (var1.length > 6) {
                    var2.strData = var1[6];
                    if (var2.getItemTemplate().gioiTinh != 2 && var2.getItemTemplate().gioiTinh != Char.gI().gioiTinh) {
                        for (int var3 = 0; var3 < DataCenter.gI().itemTemplate.length; ++var3) {
                            ItemTemplate var4 = DataCenter.gI().itemTemplate[var3];
                            if (var4.gioiTinh != Char.gI().gioiTinh || var4.type != var2.getItemTemplate().type || var4.levelNeed != var2.getItemTemplate().levelNeed) continue;
                            var2.id = var4.id;
                            break;
                        }
                    }
                    if (var2.getItemTemplate().type == 13) {
                        var2.g = Char.gI().he;
                        switch (var2.g) {
                            case 1: {
                                var2.strData = "54,0,500;62,0,500";
                                break;
                            }
                            case 2: {
                                var2.strData = "55,0,500;58,0,500";
                                break;
                            }
                            case 3: {
                                var2.strData = "56,0,500;59,0,500";
                                break;
                            }
                            case 4: {
                                var2.strData = "57,0,500;60,0,500";
                                break;
                            }
                            case 5: {
                                var2.strData = "53,0,500;61,0,500";
                            }
                        }
                    }
                }
                return var2;
            }
        }
        catch (Exception var5) {
            Utlis.a(var5);
        }
        return null;
    }

    public final boolean b() {
        return GameSrc.gI().idStep >= this.p.size();
    }
}

