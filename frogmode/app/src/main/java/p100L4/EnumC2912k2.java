package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.k2 */
/* loaded from: classes.dex */
public final class EnumC2912k2 {

    /* renamed from: p */
    public static final C2792A f10498p;

    /* renamed from: q */
    public static final EnumC2912k2 f10499q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2912k2[] f10500r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10501s;

    /* renamed from: m */
    public final String f10502m;

    /* renamed from: n */
    public final String f10503n;

    /* renamed from: o */
    public final float f10504o;

    static {
        EnumC2912k2 enumC2912k2 = new EnumC2912k2("SMALL", 0, "small", "Small", 0.9f);
        EnumC2912k2 enumC2912k22 = new EnumC2912k2("MEDIUM", 1, "medium", "Medium", 1.0f);
        f10499q = enumC2912k22;
        EnumC2912k2[] enumC2912k2Arr = {enumC2912k2, enumC2912k22, new EnumC2912k2("LARGE", 2, "large", "Large", 1.15f)};
        f10500r = enumC2912k2Arr;
        f10501s = AbstractC12295c.m19540q(enumC2912k2Arr);
        f10498p = new C2792A(8);
    }

    public EnumC2912k2(String str, int i8, String str2, String str3, float f8) {
        this.f10502m = str2;
        this.f10503n = str3;
        this.f10504o = f8;
    }

    /* renamed from: a */
    public static C3208b m5212a() {
        return f10501s;
    }

    public static EnumC2912k2 valueOf(String str) {
        return (EnumC2912k2) Enum.valueOf(EnumC2912k2.class, str);
    }

    public static EnumC2912k2[] values() {
        return (EnumC2912k2[]) f10500r.clone();
    }
}
