package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.j2 */
/* loaded from: classes.dex */
public final class EnumC2908j2 {

    /* renamed from: p */
    public static final C2792A f10476p;

    /* renamed from: q */
    public static final EnumC2908j2 f10477q;

    /* renamed from: r */
    public static final EnumC2908j2 f10478r;

    /* renamed from: s */
    public static final EnumC2908j2 f10479s;

    /* renamed from: t */
    public static final EnumC2908j2 f10480t;

    /* renamed from: u */
    public static final /* synthetic */ EnumC2908j2[] f10481u;

    /* renamed from: v */
    public static final /* synthetic */ C3208b f10482v;

    /* renamed from: m */
    public final String f10483m;

    /* renamed from: n */
    public final String f10484n;

    /* renamed from: o */
    public final String f10485o;

    static {
        EnumC2908j2 enumC2908j2 = new EnumC2908j2("VIVID", 0, "vivid", "Vivid", "The exact colour you picked, surfaces lightly tinted");
        f10477q = enumC2908j2;
        EnumC2908j2 enumC2908j22 = new EnumC2908j2("TONAL", 1, "tonal", "Tonal", "Material You's default: a softer, pastel accent");
        f10478r = enumC2908j22;
        EnumC2908j2 enumC2908j23 = new EnumC2908j2("NEUTRAL", 2, "neutral", "Neutral", "Mostly grey, with the accent used sparingly");
        f10479s = enumC2908j23;
        EnumC2908j2 enumC2908j24 = new EnumC2908j2("VIBRANT", 3, "vibrant", "Vibrant", "Saturated colour on surfaces as well as controls");
        f10480t = enumC2908j24;
        EnumC2908j2[] enumC2908j2Arr = {enumC2908j2, enumC2908j22, enumC2908j23, enumC2908j24};
        f10481u = enumC2908j2Arr;
        f10482v = AbstractC12295c.m19540q(enumC2908j2Arr);
        f10476p = new C2792A(7);
    }

    public EnumC2908j2(String str, int i8, String str2, String str3, String str4) {
        this.f10483m = str2;
        this.f10484n = str3;
        this.f10485o = str4;
    }

    /* renamed from: a */
    public static C3208b m5211a() {
        return f10482v;
    }

    public static EnumC2908j2 valueOf(String str) {
        return (EnumC2908j2) Enum.valueOf(EnumC2908j2.class, str);
    }

    public static EnumC2908j2[] values() {
        return (EnumC2908j2[]) f10481u.clone();
    }
}
