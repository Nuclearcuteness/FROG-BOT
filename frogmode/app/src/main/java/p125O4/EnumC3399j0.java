package p125O4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.j0 */
/* loaded from: classes3.dex */
public final class EnumC3399j0 {

    /* renamed from: m */
    public static final EnumC3399j0 f12287m;

    /* renamed from: n */
    public static final EnumC3399j0 f12288n;

    /* renamed from: o */
    public static final EnumC3399j0 f12289o;

    /* renamed from: p */
    public static final EnumC3399j0 f12290p;

    /* renamed from: q */
    public static final EnumC3399j0 f12291q;

    /* renamed from: r */
    public static final EnumC3399j0 f12292r;

    /* renamed from: s */
    public static final EnumC3399j0 f12293s;

    /* renamed from: t */
    public static final /* synthetic */ EnumC3399j0[] f12294t;

    static {
        EnumC3399j0 enumC3399j0 = new EnumC3399j0("QUEUED", 0);
        f12287m = enumC3399j0;
        EnumC3399j0 enumC3399j02 = new EnumC3399j0("DOWNLOADING", 1);
        f12288n = enumC3399j02;
        EnumC3399j0 enumC3399j03 = new EnumC3399j0("COMPLETED", 2);
        f12289o = enumC3399j03;
        EnumC3399j0 enumC3399j04 = new EnumC3399j0("FAILED", 3);
        f12290p = enumC3399j04;
        EnumC3399j0 enumC3399j05 = new EnumC3399j0("REMOVING", 4);
        f12291q = enumC3399j05;
        EnumC3399j0 enumC3399j06 = new EnumC3399j0("RESTARTING", 5);
        f12292r = enumC3399j06;
        EnumC3399j0 enumC3399j07 = new EnumC3399j0("STOPPED", 6);
        f12293s = enumC3399j07;
        EnumC3399j0[] enumC3399j0Arr = {enumC3399j0, enumC3399j02, enumC3399j03, enumC3399j04, enumC3399j05, enumC3399j06, enumC3399j07};
        f12294t = enumC3399j0Arr;
        AbstractC12295c.m19540q(enumC3399j0Arr);
    }

    public static EnumC3399j0 valueOf(String str) {
        return (EnumC3399j0) Enum.valueOf(EnumC3399j0.class, str);
    }

    public static EnumC3399j0[] values() {
        return (EnumC3399j0[]) f12294t.clone();
    }
}
