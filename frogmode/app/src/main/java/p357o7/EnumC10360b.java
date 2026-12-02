package p357o7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: o7.b */
/* loaded from: classes.dex */
public final class EnumC10360b {

    /* renamed from: m */
    public static final EnumC10360b f44222m;

    /* renamed from: n */
    public static final EnumC10360b f44223n;

    /* renamed from: o */
    public static final EnumC10360b f44224o;

    /* renamed from: p */
    public static final EnumC10360b f44225p;

    /* renamed from: q */
    public static final EnumC10360b f44226q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC10360b[] f44227r;

    static {
        EnumC10360b enumC10360b = new EnumC10360b("CPU_ACQUIRED", 0);
        f44222m = enumC10360b;
        EnumC10360b enumC10360b2 = new EnumC10360b("BLOCKING", 1);
        f44223n = enumC10360b2;
        EnumC10360b enumC10360b3 = new EnumC10360b("PARKING", 2);
        f44224o = enumC10360b3;
        EnumC10360b enumC10360b4 = new EnumC10360b("DORMANT", 3);
        f44225p = enumC10360b4;
        EnumC10360b enumC10360b5 = new EnumC10360b("TERMINATED", 4);
        f44226q = enumC10360b5;
        EnumC10360b[] enumC10360bArr = {enumC10360b, enumC10360b2, enumC10360b3, enumC10360b4, enumC10360b5};
        f44227r = enumC10360bArr;
        AbstractC12295c.m19540q(enumC10360bArr);
    }

    public static EnumC10360b valueOf(String str) {
        return (EnumC10360b) Enum.valueOf(EnumC10360b.class, str);
    }

    public static EnumC10360b[] values() {
        return (EnumC10360b[]) f44227r.clone();
    }
}
