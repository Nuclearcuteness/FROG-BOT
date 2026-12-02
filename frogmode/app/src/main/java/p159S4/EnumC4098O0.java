package p159S4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: S4.O0 */
/* loaded from: classes.dex */
public final class EnumC4098O0 {

    /* renamed from: o */
    public static final EnumC4098O0 f15028o;

    /* renamed from: p */
    public static final EnumC4098O0 f15029p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC4098O0[] f15030q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f15031r;

    /* renamed from: m */
    public final String f15032m;

    /* renamed from: n */
    public final EnumC4122W1 f15033n;

    static {
        EnumC4098O0 enumC4098O0 = new EnumC4098O0("ALL", 0, "All", null);
        f15028o = enumC4098O0;
        EnumC4098O0 enumC4098O02 = new EnumC4098O0("SEASONS", 1, "Seasons", EnumC4122W1.f15223n);
        EnumC4098O0 enumC4098O03 = new EnumC4098O0("MOVIES", 2, "Movies", EnumC4122W1.f15224o);
        EnumC4098O0 enumC4098O04 = new EnumC4098O0("OVAS", 3, "OVAs", EnumC4122W1.f15225p);
        EnumC4098O0 enumC4098O05 = new EnumC4098O0("SPECIALS", 4, "Specials", EnumC4122W1.f15226q);
        EnumC4098O0 enumC4098O06 = new EnumC4098O0("OTHER", 5, "Other", EnumC4122W1.f15227r);
        EnumC4098O0 enumC4098O07 = new EnumC4098O0("SUGGESTIONS", 6, "More like this", null);
        f15029p = enumC4098O07;
        EnumC4098O0[] enumC4098O0Arr = {enumC4098O0, enumC4098O02, enumC4098O03, enumC4098O04, enumC4098O05, enumC4098O06, enumC4098O07};
        f15030q = enumC4098O0Arr;
        f15031r = AbstractC12295c.m19540q(enumC4098O0Arr);
    }

    public EnumC4098O0(String str, int i8, String str2, EnumC4122W1 enumC4122W1) {
        this.f15032m = str2;
        this.f15033n = enumC4122W1;
    }

    /* renamed from: a */
    public static C3208b m7271a() {
        return f15031r;
    }

    public static EnumC4098O0 valueOf(String str) {
        return (EnumC4098O0) Enum.valueOf(EnumC4098O0.class, str);
    }

    public static EnumC4098O0[] values() {
        return (EnumC4098O0[]) f15030q.clone();
    }
}
