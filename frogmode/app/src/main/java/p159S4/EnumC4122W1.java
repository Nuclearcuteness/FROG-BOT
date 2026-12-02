package p159S4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: S4.W1 */
/* loaded from: classes.dex */
public final class EnumC4122W1 {

    /* renamed from: n */
    public static final EnumC4122W1 f15223n;

    /* renamed from: o */
    public static final EnumC4122W1 f15224o;

    /* renamed from: p */
    public static final EnumC4122W1 f15225p;

    /* renamed from: q */
    public static final EnumC4122W1 f15226q;

    /* renamed from: r */
    public static final EnumC4122W1 f15227r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC4122W1[] f15228s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f15229t;

    /* renamed from: m */
    public final String f15230m;

    static {
        EnumC4122W1 enumC4122W1 = new EnumC4122W1("SEASONS", 0, "Seasons");
        f15223n = enumC4122W1;
        EnumC4122W1 enumC4122W12 = new EnumC4122W1("MOVIES", 1, "Movies");
        f15224o = enumC4122W12;
        EnumC4122W1 enumC4122W13 = new EnumC4122W1("OVAS", 2, "OVAs");
        f15225p = enumC4122W13;
        EnumC4122W1 enumC4122W14 = new EnumC4122W1("SPECIALS", 3, "Specials");
        f15226q = enumC4122W14;
        EnumC4122W1 enumC4122W15 = new EnumC4122W1("OTHER", 4, "Other");
        f15227r = enumC4122W15;
        EnumC4122W1[] enumC4122W1Arr = {enumC4122W1, enumC4122W12, enumC4122W13, enumC4122W14, enumC4122W15};
        f15228s = enumC4122W1Arr;
        f15229t = AbstractC12295c.m19540q(enumC4122W1Arr);
    }

    public EnumC4122W1(String str, int i8, String str2) {
        this.f15230m = str2;
    }

    public static EnumC4122W1 valueOf(String str) {
        return (EnumC4122W1) Enum.valueOf(EnumC4122W1.class, str);
    }

    public static EnumC4122W1[] values() {
        return (EnumC4122W1[]) f15228s.clone();
    }
}
