package p304j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.W2 */
/* loaded from: classes2.dex */
public final class EnumC8698W2 {
    public static final EnumC8698W2 DOUBLE_VALUE;
    public static final EnumC8698W2 INT_VALUE;
    public static final EnumC8698W2 LONG_VALUE;
    public static final EnumC8698W2 REFERENCE;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8698W2[] f36765a;

    public static EnumC8698W2 valueOf(String str) {
        return (EnumC8698W2) Enum.valueOf(EnumC8698W2.class, str);
    }

    public static EnumC8698W2[] values() {
        return (EnumC8698W2[]) f36765a.clone();
    }

    static {
        EnumC8698W2 enumC8698W2 = new EnumC8698W2("REFERENCE", 0);
        REFERENCE = enumC8698W2;
        EnumC8698W2 enumC8698W22 = new EnumC8698W2("INT_VALUE", 1);
        INT_VALUE = enumC8698W22;
        EnumC8698W2 enumC8698W23 = new EnumC8698W2("LONG_VALUE", 2);
        LONG_VALUE = enumC8698W23;
        EnumC8698W2 enumC8698W24 = new EnumC8698W2("DOUBLE_VALUE", 3);
        DOUBLE_VALUE = enumC8698W24;
        f36765a = new EnumC8698W2[]{enumC8698W2, enumC8698W22, enumC8698W23, enumC8698W24};
    }
}
