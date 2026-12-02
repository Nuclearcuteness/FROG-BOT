package p078J;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: J.W */
/* loaded from: classes3.dex */
public final class EnumC1837W {

    /* renamed from: m */
    public static final EnumC1837W f6573m;

    /* renamed from: n */
    public static final EnumC1837W f6574n;

    /* renamed from: o */
    public static final EnumC1837W f6575o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC1837W[] f6576p;

    static {
        EnumC1837W enumC1837W = new EnumC1837W("None", 0);
        f6573m = enumC1837W;
        EnumC1837W enumC1837W2 = new EnumC1837W("Selection", 1);
        f6574n = enumC1837W2;
        EnumC1837W enumC1837W3 = new EnumC1837W("Cursor", 2);
        f6575o = enumC1837W3;
        f6576p = new EnumC1837W[]{enumC1837W, enumC1837W2, enumC1837W3};
    }

    public static EnumC1837W valueOf(String str) {
        return (EnumC1837W) Enum.valueOf(EnumC1837W.class, str);
    }

    public static EnumC1837W[] values() {
        return (EnumC1837W[]) f6576p.clone();
    }
}
