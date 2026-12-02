package p382r6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: r6.c */
/* loaded from: classes3.dex */
public final class EnumC10800c {

    /* renamed from: m */
    public static final EnumC10800c f45976m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC10800c[] f45977n;

    static {
        EnumC10800c enumC10800c = new EnumC10800c("DEFAULT", 0);
        f45976m = enumC10800c;
        f45977n = new EnumC10800c[]{enumC10800c, new EnumC10800c("SIGNED", 1), new EnumC10800c("FIXED", 2)};
    }

    public static EnumC10800c valueOf(String str) {
        return (EnumC10800c) Enum.valueOf(EnumC10800c.class, str);
    }

    public static EnumC10800c[] values() {
        return (EnumC10800c[]) f45977n.clone();
    }
}
