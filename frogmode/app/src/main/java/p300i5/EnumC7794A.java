package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.A */
/* loaded from: classes3.dex */
public final class EnumC7794A {

    /* renamed from: m */
    public static final EnumC7794A f31925m;

    /* renamed from: n */
    public static final EnumC7794A f31926n;

    /* renamed from: o */
    public static final EnumC7794A f31927o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC7794A[] f31928p;

    static {
        EnumC7794A enumC7794A = new EnumC7794A("FITS", 0);
        f31925m = enumC7794A;
        EnumC7794A enumC7794A2 = new EnumC7794A("TIGHT", 1);
        f31926n = enumC7794A2;
        EnumC7794A enumC7794A3 = new EnumC7794A("WONT_FIT", 2);
        f31927o = enumC7794A3;
        EnumC7794A[] enumC7794AArr = {enumC7794A, enumC7794A2, enumC7794A3};
        f31928p = enumC7794AArr;
        AbstractC12295c.m19540q(enumC7794AArr);
    }

    public static EnumC7794A valueOf(String str) {
        return (EnumC7794A) Enum.valueOf(EnumC7794A.class, str);
    }

    public static EnumC7794A[] values() {
        return (EnumC7794A[]) f31928p.clone();
    }
}
