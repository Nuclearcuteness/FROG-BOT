package p091K4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: K4.Z */
/* loaded from: classes3.dex */
public final class EnumC2336Z {

    /* renamed from: m */
    public static final EnumC2336Z f8424m;

    /* renamed from: n */
    public static final EnumC2336Z f8425n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC2336Z[] f8426o;

    static {
        EnumC2336Z enumC2336Z = new EnumC2336Z("CURRENT", 0);
        f8424m = enumC2336Z;
        EnumC2336Z enumC2336Z2 = new EnumC2336Z("LEGACY", 1);
        f8425n = enumC2336Z2;
        EnumC2336Z[] enumC2336ZArr = {enumC2336Z, enumC2336Z2};
        f8426o = enumC2336ZArr;
        AbstractC12295c.m19540q(enumC2336ZArr);
    }

    public static EnumC2336Z valueOf(String str) {
        return (EnumC2336Z) Enum.valueOf(EnumC2336Z.class, str);
    }

    public static EnumC2336Z[] values() {
        return (EnumC2336Z[]) f8426o.clone();
    }
}
