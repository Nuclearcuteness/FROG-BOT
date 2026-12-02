package p320k5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.m3 */
/* loaded from: classes3.dex */
public final class EnumC9351m3 {

    /* renamed from: m */
    public static final EnumC9351m3 f39393m;

    /* renamed from: n */
    public static final EnumC9351m3 f39394n;

    /* renamed from: o */
    public static final EnumC9351m3 f39395o;

    /* renamed from: p */
    public static final EnumC9351m3 f39396p;

    /* renamed from: q */
    public static final EnumC9351m3 f39397q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC9351m3[] f39398r;

    static {
        EnumC9351m3 enumC9351m3 = new EnumC9351m3("LIVE", 0);
        f39393m = enumC9351m3;
        EnumC9351m3 enumC9351m32 = new EnumC9351m3("SCHEDULED", 1);
        f39394n = enumC9351m32;
        EnumC9351m3 enumC9351m33 = new EnumC9351m3("DELAYED", 2);
        f39395o = enumC9351m33;
        EnumC9351m3 enumC9351m34 = new EnumC9351m3("FINISHED", 3);
        f39396p = enumC9351m34;
        EnumC9351m3 enumC9351m35 = new EnumC9351m3("UNAVAILABLE", 4);
        f39397q = enumC9351m35;
        EnumC9351m3[] enumC9351m3Arr = {enumC9351m3, enumC9351m32, enumC9351m33, enumC9351m34, enumC9351m35};
        f39398r = enumC9351m3Arr;
        AbstractC12295c.m19540q(enumC9351m3Arr);
    }

    public static EnumC9351m3 valueOf(String str) {
        return (EnumC9351m3) Enum.valueOf(EnumC9351m3.class, str);
    }

    public static EnumC9351m3[] values() {
        return (EnumC9351m3[]) f39398r.clone();
    }
}
