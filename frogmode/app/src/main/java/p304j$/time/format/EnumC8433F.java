package p304j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.format.F */
/* loaded from: classes2.dex */
public final class EnumC8433F {
    public static final EnumC8433F LENIENT;
    public static final EnumC8433F SMART;
    public static final EnumC8433F STRICT;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8433F[] f36189a;

    public static EnumC8433F valueOf(String str) {
        return (EnumC8433F) Enum.valueOf(EnumC8433F.class, str);
    }

    public static EnumC8433F[] values() {
        return (EnumC8433F[]) f36189a.clone();
    }

    static {
        EnumC8433F enumC8433F = new EnumC8433F("STRICT", 0);
        STRICT = enumC8433F;
        EnumC8433F enumC8433F2 = new EnumC8433F("SMART", 1);
        SMART = enumC8433F2;
        EnumC8433F enumC8433F3 = new EnumC8433F("LENIENT", 2);
        LENIENT = enumC8433F3;
        f36189a = new EnumC8433F[]{enumC8433F, enumC8433F2, enumC8433F3};
    }
}
