package p320k5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.z4 */
/* loaded from: classes3.dex */
public final class EnumC9469z4 {

    /* renamed from: m */
    public static final EnumC9469z4 f39985m;

    /* renamed from: n */
    public static final EnumC9469z4 f39986n;

    /* renamed from: o */
    public static final EnumC9469z4 f39987o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC9469z4[] f39988p;

    static {
        EnumC9469z4 enumC9469z4 = new EnumC9469z4("VERTICAL", 0);
        f39985m = enumC9469z4;
        EnumC9469z4 enumC9469z42 = new EnumC9469z4("PAGED", 1);
        f39986n = enumC9469z42;
        EnumC9469z4 enumC9469z43 = new EnumC9469z4("CONTINUOUS", 2);
        f39987o = enumC9469z43;
        EnumC9469z4[] enumC9469z4Arr = {enumC9469z4, enumC9469z42, enumC9469z43};
        f39988p = enumC9469z4Arr;
        AbstractC12295c.m19540q(enumC9469z4Arr);
    }

    public static EnumC9469z4 valueOf(String str) {
        return (EnumC9469z4) Enum.valueOf(EnumC9469z4.class, str);
    }

    public static EnumC9469z4[] values() {
        return (EnumC9469z4[]) f39988p.clone();
    }
}
