package p057G4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: G4.s */
/* loaded from: classes3.dex */
public final class EnumC1290s {

    /* renamed from: m */
    public static final EnumC1290s f4423m;

    /* renamed from: n */
    public static final EnumC1290s f4424n;

    /* renamed from: o */
    public static final EnumC1290s f4425o;

    /* renamed from: p */
    public static final EnumC1290s f4426p;

    /* renamed from: q */
    public static final EnumC1290s f4427q;

    /* renamed from: r */
    public static final EnumC1290s f4428r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC1290s[] f4429s;

    static {
        EnumC1290s enumC1290s = new EnumC1290s("AWAITING_HELLO", 0);
        f4423m = enumC1290s;
        EnumC1290s enumC1290s2 = new EnumC1290s("AWAITING_CONFIRM", 1);
        f4424n = enumC1290s2;
        EnumC1290s enumC1290s3 = new EnumC1290s("AWAITING_CREDENTIAL_SEND", 2);
        f4425o = enumC1290s3;
        EnumC1290s enumC1290s4 = new EnumC1290s("AWAITING_RESULT", 3);
        f4426p = enumC1290s4;
        EnumC1290s enumC1290s5 = new EnumC1290s("COMPLETE", 4);
        f4427q = enumC1290s5;
        EnumC1290s enumC1290s6 = new EnumC1290s("FAILED", 5);
        f4428r = enumC1290s6;
        EnumC1290s[] enumC1290sArr = {enumC1290s, enumC1290s2, enumC1290s3, enumC1290s4, enumC1290s5, enumC1290s6};
        f4429s = enumC1290sArr;
        AbstractC12295c.m19540q(enumC1290sArr);
    }

    public static EnumC1290s valueOf(String str) {
        return (EnumC1290s) Enum.valueOf(EnumC1290s.class, str);
    }

    public static EnumC1290s[] values() {
        return (EnumC1290s[]) f4429s.clone();
    }
}
