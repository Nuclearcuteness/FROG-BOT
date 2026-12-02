package p162T;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: T.o2 */
/* loaded from: classes.dex */
public final class EnumC4402o2 {

    /* renamed from: m */
    public static final EnumC4402o2 f16968m;

    /* renamed from: n */
    public static final EnumC4402o2 f16969n;

    /* renamed from: o */
    public static final EnumC4402o2 f16970o;

    /* renamed from: p */
    public static final EnumC4402o2 f16971p;

    /* renamed from: q */
    public static final EnumC4402o2 f16972q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC4402o2[] f16973r;

    static {
        EnumC4402o2 enumC4402o2 = new EnumC4402o2("TopBar", 0);
        f16968m = enumC4402o2;
        EnumC4402o2 enumC4402o22 = new EnumC4402o2("MainContent", 1);
        f16969n = enumC4402o22;
        EnumC4402o2 enumC4402o23 = new EnumC4402o2("Snackbar", 2);
        f16970o = enumC4402o23;
        EnumC4402o2 enumC4402o24 = new EnumC4402o2("Fab", 3);
        f16971p = enumC4402o24;
        EnumC4402o2 enumC4402o25 = new EnumC4402o2("BottomBar", 4);
        f16972q = enumC4402o25;
        f16973r = new EnumC4402o2[]{enumC4402o2, enumC4402o22, enumC4402o23, enumC4402o24, enumC4402o25};
    }

    public static EnumC4402o2 valueOf(String str) {
        return (EnumC4402o2) Enum.valueOf(EnumC4402o2.class, str);
    }

    public static EnumC4402o2[] values() {
        return (EnumC4402o2[]) f16973r.clone();
    }
}
