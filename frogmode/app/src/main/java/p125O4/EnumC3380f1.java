package p125O4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.f1 */
/* loaded from: classes3.dex */
public final class EnumC3380f1 {

    /* renamed from: m */
    public static final EnumC3380f1 f12203m;

    /* renamed from: n */
    public static final EnumC3380f1 f12204n;

    /* renamed from: o */
    public static final EnumC3380f1 f12205o;

    /* renamed from: p */
    public static final EnumC3380f1 f12206p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC3380f1[] f12207q;

    static {
        EnumC3380f1 enumC3380f1 = new EnumC3380f1("QUEUED", 0);
        f12203m = enumC3380f1;
        EnumC3380f1 enumC3380f12 = new EnumC3380f1("NO_SOURCE", 1);
        f12204n = enumC3380f12;
        EnumC3380f1 enumC3380f13 = new EnumC3380f1("OUT_OF_SPACE", 2);
        f12205o = enumC3380f13;
        EnumC3380f1 enumC3380f14 = new EnumC3380f1("DROPPED", 3);
        f12206p = enumC3380f14;
        EnumC3380f1[] enumC3380f1Arr = {enumC3380f1, enumC3380f12, enumC3380f13, enumC3380f14};
        f12207q = enumC3380f1Arr;
        AbstractC12295c.m19540q(enumC3380f1Arr);
    }

    public static EnumC3380f1 valueOf(String str) {
        return (EnumC3380f1) Enum.valueOf(EnumC3380f1.class, str);
    }

    public static EnumC3380f1[] values() {
        return (EnumC3380f1[]) f12207q.clone();
    }
}
