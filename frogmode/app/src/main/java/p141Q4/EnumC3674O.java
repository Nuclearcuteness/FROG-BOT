package p141Q4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Q4.O */
/* loaded from: classes3.dex */
public final class EnumC3674O {

    /* renamed from: m */
    public static final EnumC3674O f13349m;

    /* renamed from: n */
    public static final EnumC3674O f13350n;

    /* renamed from: o */
    public static final EnumC3674O f13351o;

    /* renamed from: p */
    public static final EnumC3674O f13352p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC3674O[] f13353q;

    static {
        EnumC3674O enumC3674O = new EnumC3674O("TEXT", 0);
        f13349m = enumC3674O;
        EnumC3674O enumC3674O2 = new EnumC3674O("EMAIL", 1);
        f13350n = enumC3674O2;
        EnumC3674O enumC3674O3 = new EnumC3674O("PASSWORD", 2);
        f13351o = enumC3674O3;
        EnumC3674O enumC3674O4 = new EnumC3674O("NUMBER", 3);
        f13352p = enumC3674O4;
        EnumC3674O[] enumC3674OArr = {enumC3674O, enumC3674O2, enumC3674O3, enumC3674O4};
        f13353q = enumC3674OArr;
        AbstractC12295c.m19540q(enumC3674OArr);
    }

    public static EnumC3674O valueOf(String str) {
        return (EnumC3674O) Enum.valueOf(EnumC3674O.class, str);
    }

    public static EnumC3674O[] values() {
        return (EnumC3674O[]) f13353q.clone();
    }
}
