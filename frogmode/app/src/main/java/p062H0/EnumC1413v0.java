package p062H0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: H0.v0 */
/* loaded from: classes.dex */
public final class EnumC1413v0 {

    /* renamed from: m */
    public static final EnumC1413v0 f4926m;

    /* renamed from: n */
    public static final EnumC1413v0 f4927n;

    /* renamed from: o */
    public static final EnumC1413v0 f4928o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC1413v0[] f4929p;

    static {
        EnumC1413v0 enumC1413v0 = new EnumC1413v0("ContinueTraversal", 0);
        f4926m = enumC1413v0;
        EnumC1413v0 enumC1413v02 = new EnumC1413v0("SkipSubtreeAndContinueTraversal", 1);
        f4927n = enumC1413v02;
        EnumC1413v0 enumC1413v03 = new EnumC1413v0("CancelTraversal", 2);
        f4928o = enumC1413v03;
        f4929p = new EnumC1413v0[]{enumC1413v0, enumC1413v02, enumC1413v03};
    }

    public static EnumC1413v0 valueOf(String str) {
        return (EnumC1413v0) Enum.valueOf(EnumC1413v0.class, str);
    }

    public static EnumC1413v0[] values() {
        return (EnumC1413v0[]) f4929p.clone();
    }
}
