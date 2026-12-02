package p299i4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i4.f */
/* loaded from: classes.dex */
public final class EnumC7783f {

    /* renamed from: m */
    public static final EnumC7783f f31899m;

    /* renamed from: n */
    public static final EnumC7783f f31900n;

    /* renamed from: o */
    public static final EnumC7783f f31901o;

    /* renamed from: p */
    public static final EnumC7783f f31902p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC7783f[] f31903q;

    static {
        EnumC7783f enumC7783f = new EnumC7783f("MEMORY_CACHE", 0);
        f31899m = enumC7783f;
        EnumC7783f enumC7783f2 = new EnumC7783f("MEMORY", 1);
        f31900n = enumC7783f2;
        EnumC7783f enumC7783f3 = new EnumC7783f("DISK", 2);
        f31901o = enumC7783f3;
        EnumC7783f enumC7783f4 = new EnumC7783f("NETWORK", 3);
        f31902p = enumC7783f4;
        EnumC7783f[] enumC7783fArr = {enumC7783f, enumC7783f2, enumC7783f3, enumC7783f4};
        f31903q = enumC7783fArr;
        AbstractC12295c.m19540q(enumC7783fArr);
    }

    public static EnumC7783f valueOf(String str) {
        return (EnumC7783f) Enum.valueOf(EnumC7783f.class, str);
    }

    public static EnumC7783f[] values() {
        return (EnumC7783f[]) f31903q.clone();
    }
}
