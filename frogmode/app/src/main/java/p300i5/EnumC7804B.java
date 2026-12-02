package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.B */
/* loaded from: classes3.dex */
public final class EnumC7804B {

    /* renamed from: m */
    public static final EnumC7804B f31972m;

    /* renamed from: n */
    public static final EnumC7804B f31973n;

    /* renamed from: o */
    public static final EnumC7804B f31974o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC7804B[] f31975p;

    static {
        EnumC7804B enumC7804B = new EnumC7804B("ONLY", 0);
        f31972m = enumC7804B;
        EnumC7804B enumC7804B2 = new EnumC7804B("LIBRARY_CACHE", 1);
        f31973n = enumC7804B2;
        EnumC7804B enumC7804B3 = new EnumC7804B("SAVE_LOCATION", 2);
        f31974o = enumC7804B3;
        EnumC7804B[] enumC7804BArr = {enumC7804B, enumC7804B2, enumC7804B3};
        f31975p = enumC7804BArr;
        AbstractC12295c.m19540q(enumC7804BArr);
    }

    public static EnumC7804B valueOf(String str) {
        return (EnumC7804B) Enum.valueOf(EnumC7804B.class, str);
    }

    public static EnumC7804B[] values() {
        return (EnumC7804B[]) f31975p.clone();
    }
}
