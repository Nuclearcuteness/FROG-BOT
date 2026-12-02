package p239b5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: b5.k */
/* loaded from: classes3.dex */
public final class EnumC6395k {

    /* renamed from: m */
    public static final EnumC6395k f25820m;

    /* renamed from: n */
    public static final EnumC6395k f25821n;

    /* renamed from: o */
    public static final EnumC6395k f25822o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC6395k[] f25823p;

    static {
        EnumC6395k enumC6395k = new EnumC6395k("PIN", 0);
        f25820m = enumC6395k;
        EnumC6395k enumC6395k2 = new EnumC6395k("MASTER_CODE", 1);
        f25821n = enumC6395k2;
        EnumC6395k enumC6395k3 = new EnumC6395k("NEW_PIN", 2);
        f25822o = enumC6395k3;
        EnumC6395k[] enumC6395kArr = {enumC6395k, enumC6395k2, enumC6395k3};
        f25823p = enumC6395kArr;
        AbstractC12295c.m19540q(enumC6395kArr);
    }

    public static EnumC6395k valueOf(String str) {
        return (EnumC6395k) Enum.valueOf(EnumC6395k.class, str);
    }

    public static EnumC6395k[] values() {
        return (EnumC6395k[]) f25823p.clone();
    }
}
