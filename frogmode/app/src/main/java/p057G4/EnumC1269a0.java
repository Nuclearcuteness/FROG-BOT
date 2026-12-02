package p057G4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: G4.a0 */
/* loaded from: classes3.dex */
public final class EnumC1269a0 {

    /* renamed from: m */
    public static final EnumC1269a0 f4386m;

    /* renamed from: n */
    public static final EnumC1269a0 f4387n;

    /* renamed from: o */
    public static final EnumC1269a0 f4388o;

    /* renamed from: p */
    public static final EnumC1269a0 f4389p;

    /* renamed from: q */
    public static final EnumC1269a0 f4390q;

    /* renamed from: r */
    public static final EnumC1269a0 f4391r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC1269a0[] f4392s;

    static {
        EnumC1269a0 enumC1269a0 = new EnumC1269a0("AWAITING_COMMIT", 0);
        f4386m = enumC1269a0;
        EnumC1269a0 enumC1269a02 = new EnumC1269a0("AWAITING_OPEN", 1);
        f4387n = enumC1269a02;
        EnumC1269a0 enumC1269a03 = new EnumC1269a0("AWAITING_CONFIRM", 2);
        f4388o = enumC1269a03;
        EnumC1269a0 enumC1269a04 = new EnumC1269a0("AWAITING_CREDENTIAL", 3);
        f4389p = enumC1269a04;
        EnumC1269a0 enumC1269a05 = new EnumC1269a0("COMPLETE", 4);
        f4390q = enumC1269a05;
        EnumC1269a0 enumC1269a06 = new EnumC1269a0("FAILED", 5);
        f4391r = enumC1269a06;
        EnumC1269a0[] enumC1269a0Arr = {enumC1269a0, enumC1269a02, enumC1269a03, enumC1269a04, enumC1269a05, enumC1269a06};
        f4392s = enumC1269a0Arr;
        AbstractC12295c.m19540q(enumC1269a0Arr);
    }

    public static EnumC1269a0 valueOf(String str) {
        return (EnumC1269a0) Enum.valueOf(EnumC1269a0.class, str);
    }

    public static EnumC1269a0[] values() {
        return (EnumC1269a0[]) f4392s.clone();
    }
}
