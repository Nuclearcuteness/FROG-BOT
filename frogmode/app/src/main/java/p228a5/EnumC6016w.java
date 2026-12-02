package p228a5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a5.w */
/* loaded from: classes3.dex */
public final class EnumC6016w {

    /* renamed from: m */
    public static final EnumC6016w f23922m;

    /* renamed from: n */
    public static final EnumC6016w f23923n;

    /* renamed from: o */
    public static final EnumC6016w f23924o;

    /* renamed from: p */
    public static final EnumC6016w f23925p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC6016w[] f23926q;

    static {
        EnumC6016w enumC6016w = new EnumC6016w("NONE", 0);
        f23922m = enumC6016w;
        EnumC6016w enumC6016w2 = new EnumC6016w("INTERSTITIAL", 1);
        f23923n = enumC6016w2;
        EnumC6016w enumC6016w3 = new EnumC6016w("AWAITING_TOKEN", 2);
        f23924o = enumC6016w3;
        EnumC6016w enumC6016w4 = new EnumC6016w("READY", 3);
        f23925p = enumC6016w4;
        EnumC6016w[] enumC6016wArr = {enumC6016w, enumC6016w2, enumC6016w3, enumC6016w4};
        f23926q = enumC6016wArr;
        AbstractC12295c.m19540q(enumC6016wArr);
    }

    public static EnumC6016w valueOf(String str) {
        return (EnumC6016w) Enum.valueOf(EnumC6016w.class, str);
    }

    public static EnumC6016w[] values() {
        return (EnumC6016w[]) f23926q.clone();
    }
}
