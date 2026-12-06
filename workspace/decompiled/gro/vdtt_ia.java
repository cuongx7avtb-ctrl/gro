/*
 * Decompiled with CFR 0.152.
 */
package gro;

import gro.Skill;
import java.util.Comparator;

final class vdtt_ia
implements Comparator {
    vdtt_ia() {
    }

    public final int compare(Object var1, Object var2) {
        Skill var3 = (Skill)var1;
        Skill var4 = (Skill)var2;
        if (var3.getSkillTemplate().i == var4.getSkillTemplate().i) {
            return var3.getSkillTemplate().levelNeed == var4.getSkillTemplate().levelNeed ? var3.getSkillTemplate().id - var4.getSkillTemplate().id : var3.getSkillTemplate().levelNeed - var4.getSkillTemplate().levelNeed;
        }
        return var3.getSkillTemplate().i - var4.getSkillTemplate().i;
    }
}

