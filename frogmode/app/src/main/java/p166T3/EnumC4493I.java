package p166T3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: T3.I */
/* loaded from: classes.dex */
public final class EnumC4493I {

    /* renamed from: m */
    public static final EnumC4493I f17389m;

    /* renamed from: n */
    public static final EnumC4493I f17390n;

    /* renamed from: o */
    public static final EnumC4493I f17391o;

    /* renamed from: p */
    public static final EnumC4493I f17392p;

    /* renamed from: q */
    public static final EnumC4493I f17393q;

    /* renamed from: r */
    public static final EnumC4493I f17394r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC4493I[] f17395s;

    static {
        EnumC4493I enumC4493I = new EnumC4493I("ENQUEUED", 0);
        f17389m = enumC4493I;
        EnumC4493I enumC4493I2 = new EnumC4493I("RUNNING", 1);
        f17390n = enumC4493I2;
        EnumC4493I enumC4493I3 = new EnumC4493I("SUCCEEDED", 2);
        f17391o = enumC4493I3;
        EnumC4493I enumC4493I4 = new EnumC4493I("FAILED", 3);
        f17392p = enumC4493I4;
        EnumC4493I enumC4493I5 = new EnumC4493I("BLOCKED", 4);
        f17393q = enumC4493I5;
        EnumC4493I enumC4493I6 = new EnumC4493I("CANCELLED", 5);
        f17394r = enumC4493I6;
        f17395s = new EnumC4493I[]{enumC4493I, enumC4493I2, enumC4493I3, enumC4493I4, enumC4493I5, enumC4493I6};
    }

    public static EnumC4493I valueOf(String str) {
        return (EnumC4493I) Enum.valueOf(EnumC4493I.class, str);
    }

    public static EnumC4493I[] values() {
        return (EnumC4493I[]) f17395s.clone();
    }

    /* renamed from: a */
    public final boolean m7548a() {
        return this == f17391o || this == f17392p || this == f17394r;
    }
}
