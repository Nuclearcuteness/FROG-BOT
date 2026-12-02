package p235b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: b1.h */
/* loaded from: classes3.dex */
public final class EnumC6306h {

    /* renamed from: m */
    public static final EnumC6306h f25487m;

    /* renamed from: n */
    public static final EnumC6306h f25488n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC6306h[] f25489o;

    static {
        EnumC6306h enumC6306h = new EnumC6306h("Ltr", 0);
        f25487m = enumC6306h;
        EnumC6306h enumC6306h2 = new EnumC6306h("Rtl", 1);
        f25488n = enumC6306h2;
        f25489o = new EnumC6306h[]{enumC6306h, enumC6306h2};
    }

    public static EnumC6306h valueOf(String str) {
        return (EnumC6306h) Enum.valueOf(EnumC6306h.class, str);
    }

    public static EnumC6306h[] values() {
        return (EnumC6306h[]) f25489o.clone();
    }
}
