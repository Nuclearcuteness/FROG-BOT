package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.v */
/* loaded from: classes.dex */
public final class EnumC2944v {

    /* renamed from: o */
    public static final C0027a f10632o;

    /* renamed from: p */
    public static final EnumC2944v f10633p;

    /* renamed from: q */
    public static final EnumC2944v f10634q;

    /* renamed from: r */
    public static final EnumC2944v f10635r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC2944v[] f10636s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f10637t;

    /* renamed from: m */
    public final String f10638m;

    /* renamed from: n */
    public final String f10639n;

    static {
        EnumC2944v enumC2944v = new EnumC2944v(0, "AUTOMATIC", "automatic", "Automatic");
        f10633p = enumC2944v;
        EnumC2944v enumC2944v2 = new EnumC2944v(1, "TELEVISION", "television", "TV");
        f10634q = enumC2944v2;
        EnumC2944v enumC2944v3 = new EnumC2944v(2, "HANDHELD", "handheld", "Phone or tablet");
        f10635r = enumC2944v3;
        EnumC2944v[] enumC2944vArr = {enumC2944v, enumC2944v2, enumC2944v3};
        f10636s = enumC2944vArr;
        f10637t = AbstractC12295c.m19540q(enumC2944vArr);
        f10632o = new C0027a(26);
    }

    public EnumC2944v(int i8, String str, String str2, String str3) {
        this.f10638m = str2;
        this.f10639n = str3;
    }

    /* renamed from: a */
    public static C3208b m5226a() {
        return f10637t;
    }

    public static EnumC2944v valueOf(String str) {
        return (EnumC2944v) Enum.valueOf(EnumC2944v.class, str);
    }

    public static EnumC2944v[] values() {
        return (EnumC2944v[]) f10636s.clone();
    }
}
