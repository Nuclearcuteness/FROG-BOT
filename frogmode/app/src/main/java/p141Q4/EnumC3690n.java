package p141Q4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Q4.n */
/* loaded from: classes.dex */
public final class EnumC3690n {

    /* renamed from: m */
    public static final EnumC3690n f13399m;

    /* renamed from: n */
    public static final EnumC3690n f13400n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC3690n[] f13401o;

    static {
        EnumC3690n enumC3690n = new EnumC3690n("CLICK", 0);
        f13399m = enumC3690n;
        EnumC3690n enumC3690n2 = new EnumC3690n("LONG_CLICK", 1);
        f13400n = enumC3690n2;
        EnumC3690n[] enumC3690nArr = {enumC3690n, enumC3690n2};
        f13401o = enumC3690nArr;
        AbstractC12295c.m19540q(enumC3690nArr);
    }

    public static EnumC3690n valueOf(String str) {
        return (EnumC3690n) Enum.valueOf(EnumC3690n.class, str);
    }

    public static EnumC3690n[] values() {
        return (EnumC3690n[]) f13401o.clone();
    }
}
