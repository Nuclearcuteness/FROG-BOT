package p364p5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p5.p */
/* loaded from: classes3.dex */
public final class EnumC10638p {

    /* renamed from: m */
    public static final EnumC10638p f45367m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC10638p[] f45368n;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC10638p EF2;

    static {
        EnumC10638p enumC10638p = new EnumC10638p("UNKNOWN", 0);
        EnumC10638p enumC10638p2 = new EnumC10638p("ANDROID_FIREBASE", 1);
        f45367m = enumC10638p2;
        f45368n = new EnumC10638p[]{enumC10638p, enumC10638p2};
    }

    public static EnumC10638p valueOf(String str) {
        return (EnumC10638p) Enum.valueOf(EnumC10638p.class, str);
    }

    public static EnumC10638p[] values() {
        return (EnumC10638p[]) f45368n.clone();
    }
}
