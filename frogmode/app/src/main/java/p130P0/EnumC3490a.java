package p130P0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: P0.a */
/* loaded from: classes.dex */
public final class EnumC3490a {

    /* renamed from: m */
    public static final EnumC3490a f12672m;

    /* renamed from: n */
    public static final EnumC3490a f12673n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC3490a[] f12674o;

    static {
        EnumC3490a enumC3490a = new EnumC3490a("On", 0);
        f12672m = enumC3490a;
        EnumC3490a enumC3490a2 = new EnumC3490a("Off", 1);
        f12673n = enumC3490a2;
        f12674o = new EnumC3490a[]{enumC3490a, enumC3490a2, new EnumC3490a("Indeterminate", 2)};
    }

    public static EnumC3490a valueOf(String str) {
        return (EnumC3490a) Enum.valueOf(EnumC3490a.class, str);
    }

    public static EnumC3490a[] values() {
        return (EnumC3490a[]) f12674o.clone();
    }
}
