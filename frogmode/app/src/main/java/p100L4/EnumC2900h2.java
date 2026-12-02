package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.h2 */
/* loaded from: classes.dex */
public final class EnumC2900h2 {

    /* renamed from: q */
    public static final C2792A f10435q;

    /* renamed from: r */
    public static final EnumC2900h2 f10436r;

    /* renamed from: s */
    public static final EnumC2900h2 f10437s;

    /* renamed from: t */
    public static final /* synthetic */ EnumC2900h2[] f10438t;

    /* renamed from: u */
    public static final /* synthetic */ C3208b f10439u;

    /* renamed from: m */
    public final String f10440m;

    /* renamed from: n */
    public final String f10441n;

    /* renamed from: o */
    public final String f10442o;

    /* renamed from: p */
    public final double f10443p;

    static {
        EnumC2900h2 enumC2900h2 = new EnumC2900h2("STANDARD", 0, "standard", "Standard", "Material's default contrast", 0.0d);
        f10436r = enumC2900h2;
        EnumC2900h2 enumC2900h22 = new EnumC2900h2("MEDIUM", 1, "medium", "Medium", "Brighter text and firmer outlines", 0.5d);
        EnumC2900h2 enumC2900h23 = new EnumC2900h2("HIGH", 2, "high", "High", "The strongest separation, for glare or low vision", 1.0d);
        f10437s = enumC2900h23;
        EnumC2900h2[] enumC2900h2Arr = {enumC2900h2, enumC2900h22, enumC2900h23};
        f10438t = enumC2900h2Arr;
        f10439u = AbstractC12295c.m19540q(enumC2900h2Arr);
        f10435q = new C2792A(6);
    }

    public EnumC2900h2(String str, int i8, String str2, String str3, String str4, double d8) {
        this.f10440m = str2;
        this.f10441n = str3;
        this.f10442o = str4;
        this.f10443p = d8;
    }

    /* renamed from: a */
    public static C3208b m5210a() {
        return f10439u;
    }

    public static EnumC2900h2 valueOf(String str) {
        return (EnumC2900h2) Enum.valueOf(EnumC2900h2.class, str);
    }

    public static EnumC2900h2[] values() {
        return (EnumC2900h2[]) f10438t.clone();
    }
}
