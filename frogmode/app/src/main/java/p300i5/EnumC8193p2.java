package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.p2 */
/* loaded from: classes3.dex */
public final class EnumC8193p2 {

    /* renamed from: m */
    public static final EnumC8193p2 f35005m;

    /* renamed from: n */
    public static final EnumC8193p2 f35006n;

    /* renamed from: o */
    public static final EnumC8193p2 f35007o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC8193p2[] f35008p;

    static {
        EnumC8193p2 enumC8193p2 = new EnumC8193p2("MOVED", 0);
        f35005m = enumC8193p2;
        EnumC8193p2 enumC8193p22 = new EnumC8193p2("EXHAUSTED", 1);
        f35006n = enumC8193p22;
        EnumC8193p2 enumC8193p23 = new EnumC8193p2("EMBED_DEFERRED", 2);
        f35007o = enumC8193p23;
        EnumC8193p2[] enumC8193p2Arr = {enumC8193p2, enumC8193p22, enumC8193p23};
        f35008p = enumC8193p2Arr;
        AbstractC12295c.m19540q(enumC8193p2Arr);
    }

    public static EnumC8193p2 valueOf(String str) {
        return (EnumC8193p2) Enum.valueOf(EnumC8193p2.class, str);
    }

    public static EnumC8193p2[] values() {
        return (EnumC8193p2[]) f35008p.clone();
    }
}
