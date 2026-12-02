package p170U;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: U.X */
/* loaded from: classes3.dex */
public final class EnumC4611X {

    /* renamed from: m */
    public static final EnumC4611X f17888m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC4611X[] f17889n;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4611X EF2;

    static {
        EnumC4611X enumC4611X = new EnumC4611X("Filled", 0);
        EnumC4611X enumC4611X2 = new EnumC4611X("Outlined", 1);
        f17888m = enumC4611X2;
        f17889n = new EnumC4611X[]{enumC4611X, enumC4611X2};
    }

    public static EnumC4611X valueOf(String str) {
        return (EnumC4611X) Enum.valueOf(EnumC4611X.class, str);
    }

    public static EnumC4611X[] values() {
        return (EnumC4611X[]) f17889n.clone();
    }
}
