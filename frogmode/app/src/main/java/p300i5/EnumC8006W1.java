package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.W1 */
/* loaded from: classes3.dex */
public final class EnumC8006W1 {

    /* renamed from: m */
    public static final EnumC8006W1 f33576m;

    /* renamed from: n */
    public static final EnumC8006W1 f33577n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC8006W1[] f33578o;

    static {
        EnumC8006W1 enumC8006W1 = new EnumC8006W1("Horizontal", 0);
        f33576m = enumC8006W1;
        EnumC8006W1 enumC8006W12 = new EnumC8006W1("Vertical", 1);
        f33577n = enumC8006W12;
        EnumC8006W1[] enumC8006W1Arr = {enumC8006W1, enumC8006W12};
        f33578o = enumC8006W1Arr;
        AbstractC12295c.m19540q(enumC8006W1Arr);
    }

    public static EnumC8006W1 valueOf(String str) {
        return (EnumC8006W1) Enum.valueOf(EnumC8006W1.class, str);
    }

    public static EnumC8006W1[] values() {
        return (EnumC8006W1[]) f33578o.clone();
    }
}
