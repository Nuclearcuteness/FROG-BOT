package p009B0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: B0.k */
/* loaded from: classes3.dex */
public final class EnumC0294k {

    /* renamed from: m */
    public static final EnumC0294k f957m;

    /* renamed from: n */
    public static final EnumC0294k f958n;

    /* renamed from: o */
    public static final EnumC0294k f959o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC0294k[] f960p;

    static {
        EnumC0294k enumC0294k = new EnumC0294k("Initial", 0);
        f957m = enumC0294k;
        EnumC0294k enumC0294k2 = new EnumC0294k("Main", 1);
        f958n = enumC0294k2;
        EnumC0294k enumC0294k3 = new EnumC0294k("Final", 2);
        f959o = enumC0294k3;
        f960p = new EnumC0294k[]{enumC0294k, enumC0294k2, enumC0294k3};
    }

    public static EnumC0294k valueOf(String str) {
        return (EnumC0294k) Enum.valueOf(EnumC0294k.class, str);
    }

    public static EnumC0294k[] values() {
        return (EnumC0294k[]) f960p.clone();
    }
}
