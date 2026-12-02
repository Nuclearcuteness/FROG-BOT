package p244c1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c1.m */
/* loaded from: classes.dex */
public final class EnumC6458m {

    /* renamed from: m */
    public static final EnumC6458m f25999m;

    /* renamed from: n */
    public static final EnumC6458m f26000n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC6458m[] f26001o;

    static {
        EnumC6458m enumC6458m = new EnumC6458m("Ltr", 0);
        f25999m = enumC6458m;
        EnumC6458m enumC6458m2 = new EnumC6458m("Rtl", 1);
        f26000n = enumC6458m2;
        f26001o = new EnumC6458m[]{enumC6458m, enumC6458m2};
    }

    public static EnumC6458m valueOf(String str) {
        return (EnumC6458m) Enum.valueOf(EnumC6458m.class, str);
    }

    public static EnumC6458m[] values() {
        return (EnumC6458m[]) f26001o.clone();
    }
}
