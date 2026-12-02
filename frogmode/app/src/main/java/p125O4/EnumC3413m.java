package p125O4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.m */
/* loaded from: classes3.dex */
public final class EnumC3413m {

    /* renamed from: m */
    public static final EnumC3413m f12316m;

    /* renamed from: n */
    public static final EnumC3413m f12317n;

    /* renamed from: o */
    public static final EnumC3413m f12318o;

    /* renamed from: p */
    public static final EnumC3413m f12319p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC3413m[] f12320q;

    static {
        EnumC3413m enumC3413m = new EnumC3413m("RUNNING", 0);
        f12316m = enumC3413m;
        EnumC3413m enumC3413m2 = new EnumC3413m("FINISHED", 1);
        f12317n = enumC3413m2;
        EnumC3413m enumC3413m3 = new EnumC3413m("CANCELLED", 2);
        f12318o = enumC3413m3;
        EnumC3413m enumC3413m4 = new EnumC3413m("OUT_OF_SPACE", 3);
        f12319p = enumC3413m4;
        EnumC3413m[] enumC3413mArr = {enumC3413m, enumC3413m2, enumC3413m3, enumC3413m4};
        f12320q = enumC3413mArr;
        AbstractC12295c.m19540q(enumC3413mArr);
    }

    public static EnumC3413m valueOf(String str) {
        return (EnumC3413m) Enum.valueOf(EnumC3413m.class, str);
    }

    public static EnumC3413m[] values() {
        return (EnumC3413m[]) f12320q.clone();
    }
}
