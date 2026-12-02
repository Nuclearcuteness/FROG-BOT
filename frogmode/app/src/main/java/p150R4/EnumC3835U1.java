package p150R4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: R4.U1 */
/* loaded from: classes3.dex */
public final class EnumC3835U1 {

    /* renamed from: m */
    public static final EnumC3835U1 f13933m;

    /* renamed from: n */
    public static final EnumC3835U1 f13934n;

    /* renamed from: o */
    public static final EnumC3835U1 f13935o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC3835U1[] f13936p;

    static {
        EnumC3835U1 enumC3835U1 = new EnumC3835U1("CHOOSE", 0);
        f13933m = enumC3835U1;
        EnumC3835U1 enumC3835U12 = new EnumC3835U1("RENAME", 1);
        f13934n = enumC3835U12;
        EnumC3835U1 enumC3835U13 = new EnumC3835U1("DELETE", 2);
        f13935o = enumC3835U13;
        EnumC3835U1[] enumC3835U1Arr = {enumC3835U1, enumC3835U12, enumC3835U13};
        f13936p = enumC3835U1Arr;
        AbstractC12295c.m19540q(enumC3835U1Arr);
    }

    public static EnumC3835U1 valueOf(String str) {
        return (EnumC3835U1) Enum.valueOf(EnumC3835U1.class, str);
    }

    public static EnumC3835U1[] values() {
        return (EnumC3835U1[]) f13936p.clone();
    }
}
