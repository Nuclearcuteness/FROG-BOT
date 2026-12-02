package p125O4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.b1 */
/* loaded from: classes3.dex */
public final class EnumC3360b1 {

    /* renamed from: m */
    public static final EnumC3360b1 f12107m;

    /* renamed from: n */
    public static final EnumC3360b1 f12108n;

    /* renamed from: o */
    public static final EnumC3360b1 f12109o;

    /* renamed from: p */
    public static final EnumC3360b1 f12110p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC3360b1[] f12111q;

    static {
        EnumC3360b1 enumC3360b1 = new EnumC3360b1("PENDING", 0);
        f12107m = enumC3360b1;
        EnumC3360b1 enumC3360b12 = new EnumC3360b1("RUNNING", 1);
        f12108n = enumC3360b12;
        EnumC3360b1 enumC3360b13 = new EnumC3360b1("COMPLETED", 2);
        f12109o = enumC3360b13;
        EnumC3360b1 enumC3360b14 = new EnumC3360b1("FAILED", 3);
        f12110p = enumC3360b14;
        EnumC3360b1[] enumC3360b1Arr = {enumC3360b1, enumC3360b12, enumC3360b13, enumC3360b14};
        f12111q = enumC3360b1Arr;
        AbstractC12295c.m19540q(enumC3360b1Arr);
    }

    public static EnumC3360b1 valueOf(String str) {
        return (EnumC3360b1) Enum.valueOf(EnumC3360b1.class, str);
    }

    public static EnumC3360b1[] values() {
        return (EnumC3360b1[]) f12111q.clone();
    }
}
