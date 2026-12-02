package p125O4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.i0 */
/* loaded from: classes3.dex */
public final class EnumC3394i0 {

    /* renamed from: m */
    public static final EnumC3394i0 f12262m;

    /* renamed from: n */
    public static final EnumC3394i0 f12263n;

    /* renamed from: o */
    public static final EnumC3394i0 f12264o;

    /* renamed from: p */
    public static final EnumC3394i0 f12265p;

    /* renamed from: q */
    public static final EnumC3394i0 f12266q;

    /* renamed from: r */
    public static final EnumC3394i0 f12267r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC3394i0[] f12268s;

    static {
        EnumC3394i0 enumC3394i0 = new EnumC3394i0("QUEUED", 0);
        f12262m = enumC3394i0;
        EnumC3394i0 enumC3394i02 = new EnumC3394i0("DOWNLOADING", 1);
        f12263n = enumC3394i02;
        EnumC3394i0 enumC3394i03 = new EnumC3394i0("PAUSED", 2);
        f12264o = enumC3394i03;
        EnumC3394i0 enumC3394i04 = new EnumC3394i0("CONVERTING", 3);
        f12265p = enumC3394i04;
        EnumC3394i0 enumC3394i05 = new EnumC3394i0("SAVED", 4);
        f12266q = enumC3394i05;
        EnumC3394i0 enumC3394i06 = new EnumC3394i0("FAILED", 5);
        f12267r = enumC3394i06;
        EnumC3394i0[] enumC3394i0Arr = {enumC3394i0, enumC3394i02, enumC3394i03, enumC3394i04, enumC3394i05, enumC3394i06};
        f12268s = enumC3394i0Arr;
        AbstractC12295c.m19540q(enumC3394i0Arr);
    }

    public static EnumC3394i0 valueOf(String str) {
        return (EnumC3394i0) Enum.valueOf(EnumC3394i0.class, str);
    }

    public static EnumC3394i0[] values() {
        return (EnumC3394i0[]) f12268s.clone();
    }
}
