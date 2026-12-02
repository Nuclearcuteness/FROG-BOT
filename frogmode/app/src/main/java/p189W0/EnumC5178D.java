package p189W0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: W0.D */
/* loaded from: classes.dex */
public final class EnumC5178D {

    /* renamed from: m */
    public static final EnumC5178D f20872m;

    /* renamed from: n */
    public static final EnumC5178D f20873n;

    /* renamed from: o */
    public static final EnumC5178D f20874o;

    /* renamed from: p */
    public static final EnumC5178D f20875p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC5178D[] f20876q;

    static {
        EnumC5178D enumC5178D = new EnumC5178D("StartInput", 0);
        f20872m = enumC5178D;
        EnumC5178D enumC5178D2 = new EnumC5178D("StopInput", 1);
        f20873n = enumC5178D2;
        EnumC5178D enumC5178D3 = new EnumC5178D("ShowKeyboard", 2);
        f20874o = enumC5178D3;
        EnumC5178D enumC5178D4 = new EnumC5178D("HideKeyboard", 3);
        f20875p = enumC5178D4;
        f20876q = new EnumC5178D[]{enumC5178D, enumC5178D2, enumC5178D3, enumC5178D4};
    }

    public static EnumC5178D valueOf(String str) {
        return (EnumC5178D) Enum.valueOf(EnumC5178D.class, str);
    }

    public static EnumC5178D[] values() {
        return (EnumC5178D[]) f20876q.clone();
    }
}
