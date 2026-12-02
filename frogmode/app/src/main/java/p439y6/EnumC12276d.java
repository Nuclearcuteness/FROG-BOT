package p439y6;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y6.d */
/* loaded from: classes.dex */
public final class EnumC12276d {

    /* renamed from: m */
    public static final EnumC12276d f51865m;

    /* renamed from: n */
    public static final EnumC12276d f51866n;

    /* renamed from: o */
    public static final EnumC12276d f51867o;

    /* renamed from: p */
    public static final EnumC12276d f51868p;

    /* renamed from: q */
    public static final EnumC12276d f51869q;

    /* renamed from: r */
    public static final EnumC12276d f51870r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC12276d[] f51871s;

    static {
        EnumC12276d enumC12276d = new EnumC12276d("MONOCHROME", 0);
        f51865m = enumC12276d;
        EnumC12276d enumC12276d2 = new EnumC12276d("NEUTRAL", 1);
        f51866n = enumC12276d2;
        EnumC12276d enumC12276d3 = new EnumC12276d("TONAL_SPOT", 2);
        f51867o = enumC12276d3;
        EnumC12276d enumC12276d4 = new EnumC12276d("VIBRANT", 3);
        f51868p = enumC12276d4;
        EnumC12276d enumC12276d5 = new EnumC12276d("EXPRESSIVE", 4);
        EnumC12276d enumC12276d6 = new EnumC12276d("FIDELITY", 5);
        f51869q = enumC12276d6;
        EnumC12276d enumC12276d7 = new EnumC12276d("CONTENT", 6);
        f51870r = enumC12276d7;
        EnumC12276d[] enumC12276dArr = {enumC12276d, enumC12276d2, enumC12276d3, enumC12276d4, enumC12276d5, enumC12276d6, enumC12276d7, new EnumC12276d("RAINBOW", 7), new EnumC12276d("FRUIT_SALAD", 8)};
        f51871s = enumC12276dArr;
        AbstractC12295c.m19540q(enumC12276dArr);
    }

    public static EnumC12276d valueOf(String str) {
        return (EnumC12276d) Enum.valueOf(EnumC12276d.class, str);
    }

    public static EnumC12276d[] values() {
        return (EnumC12276d[]) f51871s.clone();
    }
}
