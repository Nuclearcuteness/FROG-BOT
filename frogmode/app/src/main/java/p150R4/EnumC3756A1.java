package p150R4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: R4.A1 */
/* loaded from: classes.dex */
public final class EnumC3756A1 {

    /* renamed from: m */
    public static final EnumC3756A1 f13574m;

    /* renamed from: n */
    public static final EnumC3756A1 f13575n;

    /* renamed from: o */
    public static final EnumC3756A1 f13576o;

    /* renamed from: p */
    public static final EnumC3756A1 f13577p;

    /* renamed from: q */
    public static final EnumC3756A1 f13578q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC3756A1[] f13579r;

    static {
        EnumC3756A1 enumC3756A1 = new EnumC3756A1("WAIT", 0);
        f13574m = enumC3756A1;
        EnumC3756A1 enumC3756A12 = new EnumC3756A1("START", 1);
        f13575n = enumC3756A12;
        EnumC3756A1 enumC3756A13 = new EnumC3756A1("RETRY", 2);
        f13576o = enumC3756A13;
        EnumC3756A1 enumC3756A14 = new EnumC3756A1("CANCEL", 3);
        f13577p = enumC3756A14;
        EnumC3756A1 enumC3756A15 = new EnumC3756A1("REMOVE", 4);
        f13578q = enumC3756A15;
        EnumC3756A1[] enumC3756A1Arr = {enumC3756A1, enumC3756A12, enumC3756A13, enumC3756A14, enumC3756A15};
        f13579r = enumC3756A1Arr;
        AbstractC12295c.m19540q(enumC3756A1Arr);
    }

    public static EnumC3756A1 valueOf(String str) {
        return (EnumC3756A1) Enum.valueOf(EnumC3756A1.class, str);
    }

    public static EnumC3756A1[] values() {
        return (EnumC3756A1[]) f13579r.clone();
    }
}
