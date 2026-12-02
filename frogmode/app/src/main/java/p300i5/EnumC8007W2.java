package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.W2 */
/* loaded from: classes3.dex */
public final class EnumC8007W2 {

    /* renamed from: m */
    public static final EnumC8007W2 f33579m;

    /* renamed from: n */
    public static final EnumC8007W2 f33580n;

    /* renamed from: o */
    public static final EnumC8007W2 f33581o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC8007W2[] f33582p;

    static {
        EnumC8007W2 enumC8007W2 = new EnumC8007W2("Rewind", 0);
        f33579m = enumC8007W2;
        EnumC8007W2 enumC8007W22 = new EnumC8007W2("PlayPause", 1);
        f33580n = enumC8007W22;
        EnumC8007W2 enumC8007W23 = new EnumC8007W2("Forward", 2);
        f33581o = enumC8007W23;
        EnumC8007W2[] enumC8007W2Arr = {enumC8007W2, enumC8007W22, enumC8007W23};
        f33582p = enumC8007W2Arr;
        AbstractC12295c.m19540q(enumC8007W2Arr);
    }

    public static EnumC8007W2 valueOf(String str) {
        return (EnumC8007W2) Enum.valueOf(EnumC8007W2.class, str);
    }

    public static EnumC8007W2[] values() {
        return (EnumC8007W2[]) f33582p.clone();
    }
}
