package p162T;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: T.y3 */
/* loaded from: classes3.dex */
public final class EnumC4453y3 {

    /* renamed from: m */
    public static final EnumC4453y3 f17200m;

    /* renamed from: n */
    public static final EnumC4453y3 f17201n;

    /* renamed from: o */
    public static final EnumC4453y3 f17202o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC4453y3[] f17203p;

    static {
        EnumC4453y3 enumC4453y3 = new EnumC4453y3("Tabs", 0);
        f17200m = enumC4453y3;
        EnumC4453y3 enumC4453y32 = new EnumC4453y3("Divider", 1);
        f17201n = enumC4453y32;
        EnumC4453y3 enumC4453y33 = new EnumC4453y3("Indicator", 2);
        f17202o = enumC4453y33;
        f17203p = new EnumC4453y3[]{enumC4453y3, enumC4453y32, enumC4453y33};
    }

    public static EnumC4453y3 valueOf(String str) {
        return (EnumC4453y3) Enum.valueOf(EnumC4453y3.class, str);
    }

    public static EnumC4453y3[] values() {
        return (EnumC4453y3[]) f17203p.clone();
    }
}
