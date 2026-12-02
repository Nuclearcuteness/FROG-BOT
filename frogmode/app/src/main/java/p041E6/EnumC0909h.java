package p041E6;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: E6.h */
/* loaded from: classes.dex */
public final class EnumC0909h {

    /* renamed from: m */
    public static final EnumC0909h f3264m;

    /* renamed from: n */
    public static final EnumC0909h f3265n;

    /* renamed from: o */
    public static final EnumC0909h f3266o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC0909h[] f3267p;

    static {
        EnumC0909h enumC0909h = new EnumC0909h("SYNCHRONIZED", 0);
        f3264m = enumC0909h;
        EnumC0909h enumC0909h2 = new EnumC0909h("PUBLICATION", 1);
        f3265n = enumC0909h2;
        EnumC0909h enumC0909h3 = new EnumC0909h("NONE", 2);
        f3266o = enumC0909h3;
        EnumC0909h[] enumC0909hArr = {enumC0909h, enumC0909h2, enumC0909h3};
        f3267p = enumC0909hArr;
        AbstractC12295c.m19540q(enumC0909hArr);
    }

    public static EnumC0909h valueOf(String str) {
        return (EnumC0909h) Enum.valueOf(EnumC0909h.class, str);
    }

    public static EnumC0909h[] values() {
        return (EnumC0909h[]) f3267p.clone();
    }
}
