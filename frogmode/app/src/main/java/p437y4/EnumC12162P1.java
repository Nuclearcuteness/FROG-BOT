package p437y4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y4.P1 */
/* loaded from: classes3.dex */
public final class EnumC12162P1 {

    /* renamed from: m */
    public static final EnumC12162P1 f51303m;

    /* renamed from: n */
    public static final EnumC12162P1 f51304n;

    /* renamed from: o */
    public static final EnumC12162P1 f51305o;

    /* renamed from: p */
    public static final EnumC12162P1 f51306p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC12162P1[] f51307q;

    static {
        EnumC12162P1 enumC12162P1 = new EnumC12162P1("FAILURE", 0);
        f51303m = enumC12162P1;
        EnumC12162P1 enumC12162P12 = new EnumC12162P1("TIMEOUT", 1);
        f51304n = enumC12162P12;
        EnumC12162P1 enumC12162P13 = new EnumC12162P1("EMPTY", 2);
        f51305o = enumC12162P13;
        EnumC12162P1 enumC12162P14 = new EnumC12162P1("PLAYBACK", 3);
        f51306p = enumC12162P14;
        EnumC12162P1[] enumC12162P1Arr = {enumC12162P1, enumC12162P12, enumC12162P13, enumC12162P14};
        f51307q = enumC12162P1Arr;
        AbstractC12295c.m19540q(enumC12162P1Arr);
    }

    public static EnumC12162P1 valueOf(String str) {
        return (EnumC12162P1) Enum.valueOf(EnumC12162P1.class, str);
    }

    public static EnumC12162P1[] values() {
        return (EnumC12162P1[]) f51307q.clone();
    }
}
