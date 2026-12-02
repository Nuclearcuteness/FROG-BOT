package p437y4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y4.K1 */
/* loaded from: classes3.dex */
public final class EnumC12147K1 {

    /* renamed from: m */
    public static final EnumC12147K1 f51240m;

    /* renamed from: n */
    public static final EnumC12147K1 f51241n;

    /* renamed from: o */
    public static final EnumC12147K1 f51242o;

    /* renamed from: p */
    public static final EnumC12147K1 f51243p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC12147K1[] f51244q;

    static {
        EnumC12147K1 enumC12147K1 = new EnumC12147K1("OK", 0);
        f51240m = enumC12147K1;
        EnumC12147K1 enumC12147K12 = new EnumC12147K1("EMPTY", 1);
        f51241n = enumC12147K12;
        EnumC12147K1 enumC12147K13 = new EnumC12147K1("TIMEOUT", 2);
        f51242o = enumC12147K13;
        EnumC12147K1 enumC12147K14 = new EnumC12147K1("FAILED", 3);
        f51243p = enumC12147K14;
        EnumC12147K1[] enumC12147K1Arr = {enumC12147K1, enumC12147K12, enumC12147K13, enumC12147K14};
        f51244q = enumC12147K1Arr;
        AbstractC12295c.m19540q(enumC12147K1Arr);
    }

    public static EnumC12147K1 valueOf(String str) {
        return (EnumC12147K1) Enum.valueOf(EnumC12147K1.class, str);
    }

    public static EnumC12147K1[] values() {
        return (EnumC12147K1[]) f51244q.clone();
    }
}
