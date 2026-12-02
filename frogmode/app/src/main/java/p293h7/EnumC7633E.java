package p293h7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: h7.E */
/* loaded from: classes.dex */
public final class EnumC7633E {

    /* renamed from: m */
    public static final EnumC7633E f31443m;

    /* renamed from: n */
    public static final EnumC7633E f31444n;

    /* renamed from: o */
    public static final EnumC7633E f31445o;

    /* renamed from: p */
    public static final EnumC7633E f31446p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC7633E[] f31447q;

    static {
        EnumC7633E enumC7633E = new EnumC7633E("DEFAULT", 0);
        f31443m = enumC7633E;
        EnumC7633E enumC7633E2 = new EnumC7633E("LAZY", 1);
        f31444n = enumC7633E2;
        EnumC7633E enumC7633E3 = new EnumC7633E("ATOMIC", 2);
        f31445o = enumC7633E3;
        EnumC7633E enumC7633E4 = new EnumC7633E("UNDISPATCHED", 3);
        f31446p = enumC7633E4;
        EnumC7633E[] enumC7633EArr = {enumC7633E, enumC7633E2, enumC7633E3, enumC7633E4};
        f31447q = enumC7633EArr;
        AbstractC12295c.m19540q(enumC7633EArr);
    }

    public static EnumC7633E valueOf(String str) {
        return (EnumC7633E) Enum.valueOf(EnumC7633E.class, str);
    }

    public static EnumC7633E[] values() {
        return (EnumC7633E[]) f31447q.clone();
    }
}
