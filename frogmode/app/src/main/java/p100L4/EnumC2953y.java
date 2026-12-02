package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.y */
/* loaded from: classes.dex */
public final class EnumC2953y {

    /* renamed from: p */
    public static final C0027a f10669p;

    /* renamed from: q */
    public static final EnumC2953y f10670q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2953y[] f10671r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10672s;

    /* renamed from: m */
    public final String f10673m;

    /* renamed from: n */
    public final String f10674n;

    /* renamed from: o */
    public final String f10675o;

    static {
        EnumC2953y enumC2953y = new EnumC2953y("AUTOMATIC", 0, "auto", "Automatic", "Follows the device");
        f10670q = enumC2953y;
        EnumC2953y[] enumC2953yArr = {enumC2953y, new EnumC2953y("SMALL", 1, "small", "Small", "About 15 seconds"), new EnumC2953y("MEDIUM", 2, "medium", "Medium", "About 40 seconds"), new EnumC2953y("LARGE", 3, "large", "Large", "About 90 seconds"), new EnumC2953y("VERY_LARGE", 4, "very_large", "Very large", "Up to 4 minutes")};
        f10671r = enumC2953yArr;
        f10672s = AbstractC12295c.m19540q(enumC2953yArr);
        f10669p = new C0027a(28);
    }

    public EnumC2953y(String str, int i8, String str2, String str3, String str4) {
        this.f10673m = str2;
        this.f10674n = str3;
        this.f10675o = str4;
    }

    /* renamed from: a */
    public static C3208b m5231a() {
        return f10672s;
    }

    public static EnumC2953y valueOf(String str) {
        return (EnumC2953y) Enum.valueOf(EnumC2953y.class, str);
    }

    public static EnumC2953y[] values() {
        return (EnumC2953y[]) f10671r.clone();
    }
}
