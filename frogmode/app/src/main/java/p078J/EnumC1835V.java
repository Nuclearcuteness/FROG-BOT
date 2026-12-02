package p078J;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: J.V */
/* loaded from: classes3.dex */
public final class EnumC1835V {

    /* renamed from: m */
    public static final EnumC1835V f6566m;

    /* renamed from: n */
    public static final EnumC1835V f6567n;

    /* renamed from: o */
    public static final EnumC1835V f6568o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC1835V[] f6569p;

    static {
        EnumC1835V enumC1835V = new EnumC1835V("Cursor", 0);
        f6566m = enumC1835V;
        EnumC1835V enumC1835V2 = new EnumC1835V("SelectionStart", 1);
        f6567n = enumC1835V2;
        EnumC1835V enumC1835V3 = new EnumC1835V("SelectionEnd", 2);
        f6568o = enumC1835V3;
        f6569p = new EnumC1835V[]{enumC1835V, enumC1835V2, enumC1835V3};
    }

    public static EnumC1835V valueOf(String str) {
        return (EnumC1835V) Enum.valueOf(EnumC1835V.class, str);
    }

    public static EnumC1835V[] values() {
        return (EnumC1835V[]) f6569p.clone();
    }
}
