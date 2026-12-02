package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.g2 */
/* loaded from: classes.dex */
public final class EnumC2896g2 {

    /* renamed from: p */
    public static final C2792A f10421p;

    /* renamed from: q */
    public static final EnumC2896g2 f10422q;

    /* renamed from: r */
    public static final EnumC2896g2 f10423r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC2896g2[] f10424s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f10425t;

    /* renamed from: m */
    public final String f10426m;

    /* renamed from: n */
    public final String f10427n;

    /* renamed from: o */
    public final String f10428o;

    static {
        EnumC2896g2 enumC2896g2 = new EnumC2896g2("AMOLED", 0, "amoled", "AMOLED black", "Pure black; OLED screens switch those pixels off");
        f10422q = enumC2896g2;
        EnumC2896g2 enumC2896g22 = new EnumC2896g2("DARK", 1, "dark", "Dark", "Material's dark grey, a little softer in a lit room");
        f10423r = enumC2896g22;
        EnumC2896g2[] enumC2896g2Arr = {enumC2896g2, enumC2896g22};
        f10424s = enumC2896g2Arr;
        f10425t = AbstractC12295c.m19540q(enumC2896g2Arr);
        f10421p = new C2792A(5);
    }

    public EnumC2896g2(String str, int i8, String str2, String str3, String str4) {
        this.f10426m = str2;
        this.f10427n = str3;
        this.f10428o = str4;
    }

    /* renamed from: a */
    public static C3208b m5207a() {
        return f10425t;
    }

    public static EnumC2896g2 valueOf(String str) {
        return (EnumC2896g2) Enum.valueOf(EnumC2896g2.class, str);
    }

    public static EnumC2896g2[] values() {
        return (EnumC2896g2[]) f10424s.clone();
    }
}
