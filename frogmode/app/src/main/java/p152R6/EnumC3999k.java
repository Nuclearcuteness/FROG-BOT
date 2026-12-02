package p152R6;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: R6.k */
/* loaded from: classes3.dex */
public final class EnumC3999k {

    /* renamed from: m */
    public static final EnumC3999k f14688m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC3999k[] f14689n;

    static {
        EnumC3999k enumC3999k = new EnumC3999k("TOP_DOWN", 0);
        EnumC3999k enumC3999k2 = new EnumC3999k("BOTTOM_UP", 1);
        f14688m = enumC3999k2;
        EnumC3999k[] enumC3999kArr = {enumC3999k, enumC3999k2};
        f14689n = enumC3999kArr;
        AbstractC12295c.m19540q(enumC3999kArr);
    }

    public static EnumC3999k valueOf(String str) {
        return (EnumC3999k) Enum.valueOf(EnumC3999k.class, str);
    }

    public static EnumC3999k[] values() {
        return (EnumC3999k[]) f14689n.clone();
    }
}
