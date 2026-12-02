package p415w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: w.k0 */
/* loaded from: classes.dex */
public final class EnumC11677k0 {

    /* renamed from: m */
    public static final EnumC11677k0 f49443m;

    /* renamed from: n */
    public static final EnumC11677k0 f49444n;

    /* renamed from: o */
    public static final EnumC11677k0 f49445o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC11677k0[] f49446p;

    static {
        EnumC11677k0 enumC11677k0 = new EnumC11677k0("Default", 0);
        f49443m = enumC11677k0;
        EnumC11677k0 enumC11677k02 = new EnumC11677k0("UserInput", 1);
        f49444n = enumC11677k02;
        EnumC11677k0 enumC11677k03 = new EnumC11677k0("PreventUserInput", 2);
        f49445o = enumC11677k03;
        f49446p = new EnumC11677k0[]{enumC11677k0, enumC11677k02, enumC11677k03};
    }

    public static EnumC11677k0 valueOf(String str) {
        return (EnumC11677k0) Enum.valueOf(EnumC11677k0.class, str);
    }

    public static EnumC11677k0[] values() {
        return (EnumC11677k0[]) f49446p.clone();
    }
}
