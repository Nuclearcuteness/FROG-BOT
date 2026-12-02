package p304j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.U2 */
/* loaded from: classes2.dex */
public final class EnumC8688U2 {

    /* renamed from: OP */
    public static final EnumC8688U2 f36725OP;
    public static final EnumC8688U2 SPLITERATOR;
    public static final EnumC8688U2 STREAM;
    public static final EnumC8688U2 TERMINAL_OP;
    public static final EnumC8688U2 UPSTREAM_TERMINAL_OP;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8688U2[] f36726a;

    public static EnumC8688U2 valueOf(String str) {
        return (EnumC8688U2) Enum.valueOf(EnumC8688U2.class, str);
    }

    public static EnumC8688U2[] values() {
        return (EnumC8688U2[]) f36726a.clone();
    }

    static {
        EnumC8688U2 enumC8688U2 = new EnumC8688U2("SPLITERATOR", 0);
        SPLITERATOR = enumC8688U2;
        EnumC8688U2 enumC8688U22 = new EnumC8688U2("STREAM", 1);
        STREAM = enumC8688U22;
        EnumC8688U2 enumC8688U23 = new EnumC8688U2("OP", 2);
        f36725OP = enumC8688U23;
        EnumC8688U2 enumC8688U24 = new EnumC8688U2("TERMINAL_OP", 3);
        TERMINAL_OP = enumC8688U24;
        EnumC8688U2 enumC8688U25 = new EnumC8688U2("UPSTREAM_TERMINAL_OP", 4);
        UPSTREAM_TERMINAL_OP = enumC8688U25;
        f36726a = new EnumC8688U2[]{enumC8688U2, enumC8688U22, enumC8688U23, enumC8688U24, enumC8688U25};
    }
}
