package p304j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.format.G */
/* loaded from: classes2.dex */
public final class EnumC8434G {
    public static final EnumC8434G ALWAYS;
    public static final EnumC8434G EXCEEDS_PAD;
    public static final EnumC8434G NEVER;
    public static final EnumC8434G NORMAL;
    public static final EnumC8434G NOT_NEGATIVE;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8434G[] f36191a;

    public static EnumC8434G valueOf(String str) {
        return (EnumC8434G) Enum.valueOf(EnumC8434G.class, str);
    }

    public static EnumC8434G[] values() {
        return (EnumC8434G[]) f36191a.clone();
    }

    static {
        EnumC8434G enumC8434G = new EnumC8434G("NORMAL", 0);
        NORMAL = enumC8434G;
        EnumC8434G enumC8434G2 = new EnumC8434G("ALWAYS", 1);
        ALWAYS = enumC8434G2;
        EnumC8434G enumC8434G3 = new EnumC8434G("NEVER", 2);
        NEVER = enumC8434G3;
        EnumC8434G enumC8434G4 = new EnumC8434G("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = enumC8434G4;
        EnumC8434G enumC8434G5 = new EnumC8434G("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = enumC8434G5;
        f36191a = new EnumC8434G[]{enumC8434G, enumC8434G2, enumC8434G3, enumC8434G4, enumC8434G5};
    }
}
