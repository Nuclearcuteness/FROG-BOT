package p423w7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: w7.a */
/* loaded from: classes.dex */
public final class EnumC11844a {

    /* renamed from: m */
    public static final EnumC11844a f50138m;

    /* renamed from: n */
    public static final EnumC11844a f50139n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC11844a[] f50140o;

    static {
        EnumC11844a enumC11844a = new EnumC11844a("NONE", 0);
        f50138m = enumC11844a;
        EnumC11844a enumC11844a2 = new EnumC11844a("ALL_JSON_OBJECTS", 1);
        EnumC11844a enumC11844a3 = new EnumC11844a("POLYMORPHIC", 2);
        f50139n = enumC11844a3;
        EnumC11844a[] enumC11844aArr = {enumC11844a, enumC11844a2, enumC11844a3};
        f50140o = enumC11844aArr;
        AbstractC12295c.m19540q(enumC11844aArr);
    }

    public static EnumC11844a valueOf(String str) {
        return (EnumC11844a) Enum.valueOf(EnumC11844a.class, str);
    }

    public static EnumC11844a[] values() {
        return (EnumC11844a[]) f50140o.clone();
    }
}
