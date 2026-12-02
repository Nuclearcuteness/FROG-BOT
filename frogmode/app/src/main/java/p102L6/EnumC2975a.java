package p102L6;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L6.a */
/* loaded from: classes.dex */
public final class EnumC2975a {

    /* renamed from: m */
    public static final EnumC2975a f10724m;

    /* renamed from: n */
    public static final EnumC2975a f10725n;

    /* renamed from: o */
    public static final EnumC2975a f10726o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC2975a[] f10727p;

    static {
        EnumC2975a enumC2975a = new EnumC2975a("COROUTINE_SUSPENDED", 0);
        f10724m = enumC2975a;
        EnumC2975a enumC2975a2 = new EnumC2975a("UNDECIDED", 1);
        f10725n = enumC2975a2;
        EnumC2975a enumC2975a3 = new EnumC2975a("RESUMED", 2);
        f10726o = enumC2975a3;
        EnumC2975a[] enumC2975aArr = {enumC2975a, enumC2975a2, enumC2975a3};
        f10727p = enumC2975aArr;
        AbstractC12295c.m19540q(enumC2975aArr);
    }

    public static EnumC2975a valueOf(String str) {
        return (EnumC2975a) Enum.valueOf(EnumC2975a.class, str);
    }

    public static EnumC2975a[] values() {
        return (EnumC2975a[]) f10727p.clone();
    }
}
