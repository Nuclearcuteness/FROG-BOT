package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.G2 */
/* loaded from: classes3.dex */
public final class EnumC7857G2 {

    /* renamed from: m */
    public static final EnumC7857G2 f32328m;

    /* renamed from: n */
    public static final EnumC7857G2 f32329n;

    /* renamed from: o */
    public static final EnumC7857G2 f32330o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC7857G2[] f32331p;

    static {
        EnumC7857G2 enumC7857G2 = new EnumC7857G2("ALL", 0);
        f32328m = enumC7857G2;
        EnumC7857G2 enumC7857G22 = new EnumC7857G2("STATUS_ONLY", 1);
        f32329n = enumC7857G22;
        EnumC7857G2 enumC7857G23 = new EnumC7857G2("NONE", 2);
        f32330o = enumC7857G23;
        EnumC7857G2[] enumC7857G2Arr = {enumC7857G2, enumC7857G22, enumC7857G23};
        f32331p = enumC7857G2Arr;
        AbstractC12295c.m19540q(enumC7857G2Arr);
    }

    public static EnumC7857G2 valueOf(String str) {
        return (EnumC7857G2) Enum.valueOf(EnumC7857G2.class, str);
    }

    public static EnumC7857G2[] values() {
        return (EnumC7857G2[]) f32331p.clone();
    }
}
