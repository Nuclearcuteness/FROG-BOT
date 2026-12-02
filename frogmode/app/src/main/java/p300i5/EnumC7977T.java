package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.T */
/* loaded from: classes3.dex */
public final class EnumC7977T {

    /* renamed from: m */
    public static final EnumC7977T f33343m;

    /* renamed from: n */
    public static final EnumC7977T f33344n;

    /* renamed from: o */
    public static final EnumC7977T f33345o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC7977T[] f33346p;

    static {
        EnumC7977T enumC7977T = new EnumC7977T("ADVANCE", 0);
        f33343m = enumC7977T;
        EnumC7977T enumC7977T2 = new EnumC7977T("ARM", 1);
        f33344n = enumC7977T2;
        EnumC7977T enumC7977T3 = new EnumC7977T("WAIT", 2);
        f33345o = enumC7977T3;
        EnumC7977T[] enumC7977TArr = {enumC7977T, enumC7977T2, enumC7977T3};
        f33346p = enumC7977TArr;
        AbstractC12295c.m19540q(enumC7977TArr);
    }

    public static EnumC7977T valueOf(String str) {
        return (EnumC7977T) Enum.valueOf(EnumC7977T.class, str);
    }

    public static EnumC7977T[] values() {
        return (EnumC7977T[]) f33346p.clone();
    }
}
