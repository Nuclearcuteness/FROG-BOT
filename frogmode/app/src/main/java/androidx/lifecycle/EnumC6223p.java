package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.p */
/* loaded from: classes.dex */
public final class EnumC6223p {

    /* renamed from: m */
    public static final EnumC6223p f24876m;

    /* renamed from: n */
    public static final EnumC6223p f24877n;

    /* renamed from: o */
    public static final EnumC6223p f24878o;

    /* renamed from: p */
    public static final EnumC6223p f24879p;

    /* renamed from: q */
    public static final EnumC6223p f24880q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC6223p[] f24881r;

    static {
        EnumC6223p enumC6223p = new EnumC6223p("DESTROYED", 0);
        f24876m = enumC6223p;
        EnumC6223p enumC6223p2 = new EnumC6223p("INITIALIZED", 1);
        f24877n = enumC6223p2;
        EnumC6223p enumC6223p3 = new EnumC6223p("CREATED", 2);
        f24878o = enumC6223p3;
        EnumC6223p enumC6223p4 = new EnumC6223p("STARTED", 3);
        f24879p = enumC6223p4;
        EnumC6223p enumC6223p5 = new EnumC6223p("RESUMED", 4);
        f24880q = enumC6223p5;
        f24881r = new EnumC6223p[]{enumC6223p, enumC6223p2, enumC6223p3, enumC6223p4, enumC6223p5};
    }

    public static EnumC6223p valueOf(String str) {
        return (EnumC6223p) Enum.valueOf(EnumC6223p.class, str);
    }

    public static EnumC6223p[] values() {
        return (EnumC6223p[]) f24881r.clone();
    }
}
