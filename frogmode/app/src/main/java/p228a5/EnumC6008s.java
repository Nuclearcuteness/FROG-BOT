package p228a5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a5.s */
/* loaded from: classes3.dex */
public final class EnumC6008s {

    /* renamed from: n */
    public static final EnumC6008s f23868n;

    /* renamed from: o */
    public static final EnumC6008s f23869o;

    /* renamed from: p */
    public static final EnumC6008s f23870p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC6008s[] f23871q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f23872r;

    /* renamed from: m */
    public final String f23873m;

    static {
        EnumC6008s enumC6008s = new EnumC6008s("OVERVIEW", 0, "Overview");
        f23868n = enumC6008s;
        EnumC6008s enumC6008s2 = new EnumC6008s("STATS", 1, "Stats");
        f23869o = enumC6008s2;
        EnumC6008s enumC6008s3 = new EnumC6008s("ACTIVITY", 2, "Activity");
        f23870p = enumC6008s3;
        EnumC6008s[] enumC6008sArr = {enumC6008s, enumC6008s2, enumC6008s3};
        f23871q = enumC6008sArr;
        f23872r = AbstractC12295c.m19540q(enumC6008sArr);
    }

    public EnumC6008s(String str, int i8, String str2) {
        this.f23873m = str2;
    }

    public static EnumC6008s valueOf(String str) {
        return (EnumC6008s) Enum.valueOf(EnumC6008s.class, str);
    }

    public static EnumC6008s[] values() {
        return (EnumC6008s[]) f23871q.clone();
    }
}
