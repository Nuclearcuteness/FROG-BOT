package p380r4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: r4.a */
/* loaded from: classes.dex */
public final class EnumC10774a {

    /* renamed from: o */
    public static final EnumC10774a f45848o;

    /* renamed from: p */
    public static final EnumC10774a f45849p;

    /* renamed from: q */
    public static final EnumC10774a f45850q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC10774a[] f45851r;

    /* renamed from: m */
    public final boolean f45852m;

    /* renamed from: n */
    public final boolean f45853n;

    static {
        EnumC10774a enumC10774a = new EnumC10774a("ENABLED", 0, true, true);
        f45848o = enumC10774a;
        EnumC10774a enumC10774a2 = new EnumC10774a("READ_ONLY", 1, true, false);
        EnumC10774a enumC10774a3 = new EnumC10774a("WRITE_ONLY", 2, false, true);
        f45849p = enumC10774a3;
        EnumC10774a enumC10774a4 = new EnumC10774a("DISABLED", 3, false, false);
        f45850q = enumC10774a4;
        EnumC10774a[] enumC10774aArr = {enumC10774a, enumC10774a2, enumC10774a3, enumC10774a4};
        f45851r = enumC10774aArr;
        AbstractC12295c.m19540q(enumC10774aArr);
    }

    public EnumC10774a(String str, int i8, boolean z8, boolean z9) {
        this.f45852m = z8;
        this.f45853n = z9;
    }

    public static EnumC10774a valueOf(String str) {
        return (EnumC10774a) Enum.valueOf(EnumC10774a.class, str);
    }

    public static EnumC10774a[] values() {
        return (EnumC10774a[]) f45851r.clone();
    }
}
