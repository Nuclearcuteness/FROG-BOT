package p320k5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.Q7 */
/* loaded from: classes3.dex */
public final class EnumC9146Q7 {

    /* renamed from: m */
    public static final EnumC9146Q7 f38436m;

    /* renamed from: n */
    public static final EnumC9146Q7 f38437n;

    /* renamed from: o */
    public static final EnumC9146Q7 f38438o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC9146Q7[] f38439p;

    static {
        EnumC9146Q7 enumC9146Q7 = new EnumC9146Q7("AVAILABLE", 0);
        f38436m = enumC9146Q7;
        EnumC9146Q7 enumC9146Q72 = new EnumC9146Q7("OUT_SOON", 1);
        f38437n = enumC9146Q72;
        EnumC9146Q7 enumC9146Q73 = new EnumC9146Q7("EARLY", 2);
        f38438o = enumC9146Q73;
        EnumC9146Q7[] enumC9146Q7Arr = {enumC9146Q7, enumC9146Q72, enumC9146Q73};
        f38439p = enumC9146Q7Arr;
        AbstractC12295c.m19540q(enumC9146Q7Arr);
    }

    public static EnumC9146Q7 valueOf(String str) {
        return (EnumC9146Q7) Enum.valueOf(EnumC9146Q7.class, str);
    }

    public static EnumC9146Q7[] values() {
        return (EnumC9146Q7[]) f38439p.clone();
    }
}
