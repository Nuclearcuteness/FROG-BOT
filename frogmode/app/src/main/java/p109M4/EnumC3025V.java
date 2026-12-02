package p109M4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: M4.V */
/* loaded from: classes3.dex */
public final class EnumC3025V {

    /* renamed from: n */
    public static final EnumC3025V f10903n;

    /* renamed from: o */
    public static final EnumC3025V f10904o;

    /* renamed from: p */
    public static final EnumC3025V f10905p;

    /* renamed from: q */
    public static final EnumC3025V f10906q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC3025V[] f10907r;

    /* renamed from: m */
    public final String f10908m;

    static {
        EnumC3025V enumC3025V = new EnumC3025V("MANUAL", 0, "manual");
        f10903n = enumC3025V;
        EnumC3025V enumC3025V2 = new EnumC3025V("CRASH", 1, "crash");
        f10904o = enumC3025V2;
        EnumC3025V enumC3025V3 = new EnumC3025V("SLOW_START", 2, "slow_start");
        f10905p = enumC3025V3;
        EnumC3025V enumC3025V4 = new EnumC3025V("SHORTCUT", 3, "shortcut");
        f10906q = enumC3025V4;
        EnumC3025V[] enumC3025VArr = {enumC3025V, enumC3025V2, enumC3025V3, enumC3025V4};
        f10907r = enumC3025VArr;
        AbstractC12295c.m19540q(enumC3025VArr);
    }

    public EnumC3025V(String str, int i8, String str2) {
        this.f10908m = str2;
    }

    public static EnumC3025V valueOf(String str) {
        return (EnumC3025V) Enum.valueOf(EnumC3025V.class, str);
    }

    public static EnumC3025V[] values() {
        return (EnumC3025V[]) f10907r.clone();
    }

    /* renamed from: a */
    public final String m5315a() {
        return this.f10908m;
    }
}
