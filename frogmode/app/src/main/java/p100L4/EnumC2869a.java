package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.a */
/* loaded from: classes3.dex */
public final class EnumC2869a {

    /* renamed from: q */
    public static final C2967i f10043q;

    /* renamed from: r */
    public static final EnumC2869a f10044r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC2869a[] f10045s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f10046t;

    /* renamed from: m */
    public final String f10047m;

    /* renamed from: n */
    public final String f10048n;

    /* renamed from: o */
    public final String f10049o;

    /* renamed from: p */
    public final float f10050p;

    static {
        EnumC2869a enumC2869a = new EnumC2869a("LIGHT", 0, "light", "Light", "More of the picture, for calm or dark artwork", 0.5f);
        EnumC2869a enumC2869a2 = new EnumC2869a("MEDIUM", 1, "medium", "Medium", "A balance of picture and readable text", 0.65f);
        f10044r = enumC2869a2;
        EnumC2869a[] enumC2869aArr = {enumC2869a, enumC2869a2, new EnumC2869a("STRONG", 2, "strong", "Strong", "Mostly dark, for busy or bright artwork", 0.8f)};
        f10045s = enumC2869aArr;
        f10046t = AbstractC12295c.m19540q(enumC2869aArr);
        f10043q = new C2967i(18);
    }

    public EnumC2869a(String str, int i8, String str2, String str3, String str4, float f8) {
        this.f10047m = str2;
        this.f10048n = str3;
        this.f10049o = str4;
        this.f10050p = f8;
    }

    /* renamed from: a */
    public static C3208b m5126a() {
        return f10046t;
    }

    public static EnumC2869a valueOf(String str) {
        return (EnumC2869a) Enum.valueOf(EnumC2869a.class, str);
    }

    public static EnumC2869a[] values() {
        return (EnumC2869a[]) f10045s.clone();
    }
}
