package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.o */
/* loaded from: classes.dex */
public final class EnumC2923o {

    /* renamed from: o */
    public static final C0027a f10555o;

    /* renamed from: p */
    public static final EnumC2923o f10556p;

    /* renamed from: q */
    public static final EnumC2923o f10557q;

    /* renamed from: r */
    public static final EnumC2923o f10558r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC2923o[] f10559s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f10560t;

    /* renamed from: m */
    public final String f10561m;

    /* renamed from: n */
    public final String f10562n;

    static {
        EnumC2923o enumC2923o = new EnumC2923o(0, "SYSTEM", "system", "System");
        f10556p = enumC2923o;
        EnumC2923o enumC2923o2 = new EnumC2923o(1, "TWELVE_HOUR", "12", "12-hour");
        f10557q = enumC2923o2;
        EnumC2923o enumC2923o3 = new EnumC2923o(2, "TWENTY_FOUR_HOUR", "24", "24-hour");
        f10558r = enumC2923o3;
        EnumC2923o[] enumC2923oArr = {enumC2923o, enumC2923o2, enumC2923o3};
        f10559s = enumC2923oArr;
        f10560t = AbstractC12295c.m19540q(enumC2923oArr);
        f10555o = new C0027a(21);
    }

    public EnumC2923o(int i8, String str, String str2, String str3) {
        this.f10561m = str2;
        this.f10562n = str3;
    }

    /* renamed from: a */
    public static C3208b m5216a() {
        return f10560t;
    }

    public static EnumC2923o valueOf(String str) {
        return (EnumC2923o) Enum.valueOf(EnumC2923o.class, str);
    }

    public static EnumC2923o[] values() {
        return (EnumC2923o[]) f10559s.clone();
    }
}
