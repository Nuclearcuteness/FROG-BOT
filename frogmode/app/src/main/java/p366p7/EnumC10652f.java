package p366p7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p7.f */
/* loaded from: classes3.dex */
public final class EnumC10652f {

    /* renamed from: m */
    public static final EnumC10652f f45394m;

    /* renamed from: n */
    public static final EnumC10652f f45395n;

    /* renamed from: o */
    public static final EnumC10652f f45396o;

    /* renamed from: p */
    public static final EnumC10652f f45397p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC10652f[] f45398q;

    static {
        EnumC10652f enumC10652f = new EnumC10652f("SUCCESSFUL", 0);
        f45394m = enumC10652f;
        EnumC10652f enumC10652f2 = new EnumC10652f("REREGISTER", 1);
        f45395n = enumC10652f2;
        EnumC10652f enumC10652f3 = new EnumC10652f("CANCELLED", 2);
        f45396o = enumC10652f3;
        EnumC10652f enumC10652f4 = new EnumC10652f("ALREADY_SELECTED", 3);
        f45397p = enumC10652f4;
        EnumC10652f[] enumC10652fArr = {enumC10652f, enumC10652f2, enumC10652f3, enumC10652f4};
        f45398q = enumC10652fArr;
        AbstractC12295c.m19540q(enumC10652fArr);
    }

    public static EnumC10652f valueOf(String str) {
        return (EnumC10652f) Enum.valueOf(EnumC10652f.class, str);
    }

    public static EnumC10652f[] values() {
        return (EnumC10652f[]) f45398q.clone();
    }
}
