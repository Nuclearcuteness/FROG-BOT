package p170U;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: U.x */
/* loaded from: classes3.dex */
public final class EnumC4637x {

    /* renamed from: m */
    public static final EnumC4637x f17984m;

    /* renamed from: n */
    public static final EnumC4637x f17985n;

    /* renamed from: o */
    public static final EnumC4637x f17986o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC4637x[] f17987p;

    static {
        EnumC4637x enumC4637x = new EnumC4637x("Focused", 0);
        f17984m = enumC4637x;
        EnumC4637x enumC4637x2 = new EnumC4637x("UnfocusedEmpty", 1);
        f17985n = enumC4637x2;
        EnumC4637x enumC4637x3 = new EnumC4637x("UnfocusedNotEmpty", 2);
        f17986o = enumC4637x3;
        f17987p = new EnumC4637x[]{enumC4637x, enumC4637x2, enumC4637x3};
    }

    public static EnumC4637x valueOf(String str) {
        return (EnumC4637x) Enum.valueOf(EnumC4637x.class, str);
    }

    public static EnumC4637x[] values() {
        return (EnumC4637x[]) f17987p.clone();
    }
}
