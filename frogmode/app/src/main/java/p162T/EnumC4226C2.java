package p162T;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: T.C2 */
/* loaded from: classes3.dex */
public final class EnumC4226C2 {

    /* renamed from: m */
    public static final EnumC4226C2 f15830m;

    /* renamed from: n */
    public static final EnumC4226C2 f15831n;

    /* renamed from: o */
    public static final EnumC4226C2 f15832o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC4226C2[] f15833p;

    static {
        EnumC4226C2 enumC4226C2 = new EnumC4226C2("Hidden", 0);
        f15830m = enumC4226C2;
        EnumC4226C2 enumC4226C22 = new EnumC4226C2("Expanded", 1);
        f15831n = enumC4226C22;
        EnumC4226C2 enumC4226C23 = new EnumC4226C2("PartiallyExpanded", 2);
        f15832o = enumC4226C23;
        f15833p = new EnumC4226C2[]{enumC4226C2, enumC4226C22, enumC4226C23};
    }

    public static EnumC4226C2 valueOf(String str) {
        return (EnumC4226C2) Enum.valueOf(EnumC4226C2.class, str);
    }

    public static EnumC4226C2[] values() {
        return (EnumC4226C2[]) f15833p.clone();
    }
}
