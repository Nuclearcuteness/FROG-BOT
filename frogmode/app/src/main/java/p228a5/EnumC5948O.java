package p228a5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a5.O */
/* loaded from: classes3.dex */
public final class EnumC5948O {

    /* renamed from: m */
    public static final EnumC5948O f23530m;

    /* renamed from: n */
    public static final EnumC5948O f23531n;

    /* renamed from: o */
    public static final EnumC5948O f23532o;

    /* renamed from: p */
    public static final EnumC5948O f23533p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC5948O[] f23534q;

    static {
        EnumC5948O enumC5948O = new EnumC5948O("READING", 0);
        f23530m = enumC5948O;
        EnumC5948O enumC5948O2 = new EnumC5948O("PARSING", 1);
        f23531n = enumC5948O2;
        EnumC5948O enumC5948O3 = new EnumC5948O("MATCHING", 2);
        f23532o = enumC5948O3;
        EnumC5948O enumC5948O4 = new EnumC5948O("SAVING", 3);
        f23533p = enumC5948O4;
        EnumC5948O[] enumC5948OArr = {enumC5948O, enumC5948O2, enumC5948O3, enumC5948O4};
        f23534q = enumC5948OArr;
        AbstractC12295c.m19540q(enumC5948OArr);
    }

    public static EnumC5948O valueOf(String str) {
        return (EnumC5948O) Enum.valueOf(EnumC5948O.class, str);
    }

    public static EnumC5948O[] values() {
        return (EnumC5948O[]) f23534q.clone();
    }
}
