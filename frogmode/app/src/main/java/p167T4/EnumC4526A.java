package p167T4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: T4.A */
/* loaded from: classes3.dex */
public final class EnumC4526A {

    /* renamed from: m */
    public static final EnumC4526A f17480m;

    /* renamed from: n */
    public static final EnumC4526A f17481n;

    /* renamed from: o */
    public static final EnumC4526A f17482o;

    /* renamed from: p */
    public static final EnumC4526A f17483p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC4526A[] f17484q;

    static {
        EnumC4526A enumC4526A = new EnumC4526A("INFO", 0);
        f17480m = enumC4526A;
        EnumC4526A enumC4526A2 = new EnumC4526A("WARNING", 1);
        f17481n = enumC4526A2;
        EnumC4526A enumC4526A3 = new EnumC4526A("ERROR", 2);
        f17482o = enumC4526A3;
        EnumC4526A enumC4526A4 = new EnumC4526A("SUCCESS", 3);
        f17483p = enumC4526A4;
        EnumC4526A[] enumC4526AArr = {enumC4526A, enumC4526A2, enumC4526A3, enumC4526A4};
        f17484q = enumC4526AArr;
        AbstractC12295c.m19540q(enumC4526AArr);
    }

    public static EnumC4526A valueOf(String str) {
        return (EnumC4526A) Enum.valueOf(EnumC4526A.class, str);
    }

    public static EnumC4526A[] values() {
        return (EnumC4526A[]) f17484q.clone();
    }
}
