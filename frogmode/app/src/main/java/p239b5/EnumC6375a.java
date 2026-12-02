package p239b5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: b5.a */
/* loaded from: classes3.dex */
public final class EnumC6375a {

    /* renamed from: m */
    public static final EnumC6375a f25770m;

    /* renamed from: n */
    public static final EnumC6375a f25771n;

    /* renamed from: o */
    public static final EnumC6375a f25772o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC6375a[] f25773p;

    static {
        EnumC6375a enumC6375a = new EnumC6375a("ANILIST", 0);
        f25770m = enumC6375a;
        EnumC6375a enumC6375a2 = new EnumC6375a("MAL", 1);
        f25771n = enumC6375a2;
        EnumC6375a enumC6375a3 = new EnumC6375a("PHONE", 2);
        f25772o = enumC6375a3;
        EnumC6375a[] enumC6375aArr = {enumC6375a, enumC6375a2, enumC6375a3};
        f25773p = enumC6375aArr;
        AbstractC12295c.m19540q(enumC6375aArr);
    }

    public static EnumC6375a valueOf(String str) {
        return (EnumC6375a) Enum.valueOf(EnumC6375a.class, str);
    }

    public static EnumC6375a[] values() {
        return (EnumC6375a[]) f25773p.clone();
    }
}
