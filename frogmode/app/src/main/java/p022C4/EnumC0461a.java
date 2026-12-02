package p022C4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: C4.a */
/* loaded from: classes.dex */
public final class EnumC0461a {

    /* renamed from: m */
    public static final EnumC0461a f1611m;

    /* renamed from: n */
    public static final EnumC0461a f1612n;

    /* renamed from: o */
    public static final EnumC0461a f1613o;

    /* renamed from: p */
    public static final EnumC0461a f1614p;

    /* renamed from: q */
    public static final EnumC0461a f1615q;

    /* renamed from: r */
    public static final EnumC0461a f1616r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC0461a[] f1617s;

    static {
        EnumC0461a enumC0461a = new EnumC0461a("CHOSEN", 0);
        f1611m = enumC0461a;
        EnumC0461a enumC0461a2 = new EnumC0461a("UI_MODE", 1);
        f1612n = enumC0461a2;
        EnumC0461a enumC0461a3 = new EnumC0461a("LEANBACK_FEATURE", 2);
        f1613o = enumC0461a3;
        EnumC0461a enumC0461a4 = new EnumC0461a("TELEVISION_FEATURE", 3);
        f1614p = enumC0461a4;
        EnumC0461a enumC0461a5 = new EnumC0461a("LEANBACK_LAUNCHER", 4);
        f1615q = enumC0461a5;
        EnumC0461a enumC0461a6 = new EnumC0461a("NO_TOUCHSCREEN", 5);
        f1616r = enumC0461a6;
        EnumC0461a[] enumC0461aArr = {enumC0461a, enumC0461a2, enumC0461a3, enumC0461a4, enumC0461a5, enumC0461a6};
        f1617s = enumC0461aArr;
        AbstractC12295c.m19540q(enumC0461aArr);
    }

    public static EnumC0461a valueOf(String str) {
        return (EnumC0461a) Enum.valueOf(EnumC0461a.class, str);
    }

    public static EnumC0461a[] values() {
        return (EnumC0461a[]) f1617s.clone();
    }
}
