package p304j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.w3 */
/* loaded from: classes2.dex */
public final class EnumC8830w3 {
    public static final EnumC8830w3 MAYBE_MORE;
    public static final EnumC8830w3 NO_MORE;
    public static final EnumC8830w3 UNLIMITED;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8830w3[] f36967a;

    static {
        EnumC8830w3 enumC8830w3 = new EnumC8830w3("NO_MORE", 0);
        NO_MORE = enumC8830w3;
        EnumC8830w3 enumC8830w32 = new EnumC8830w3("MAYBE_MORE", 1);
        MAYBE_MORE = enumC8830w32;
        EnumC8830w3 enumC8830w33 = new EnumC8830w3("UNLIMITED", 2);
        UNLIMITED = enumC8830w33;
        f36967a = new EnumC8830w3[]{enumC8830w3, enumC8830w32, enumC8830w33};
    }

    public static EnumC8830w3 valueOf(String str) {
        return (EnumC8830w3) Enum.valueOf(EnumC8830w3.class, str);
    }

    public static EnumC8830w3[] values() {
        return (EnumC8830w3[]) f36967a.clone();
    }
}
