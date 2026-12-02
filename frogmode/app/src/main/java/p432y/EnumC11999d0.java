package p432y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y.d0 */
/* loaded from: classes.dex */
public final class EnumC11999d0 {

    /* renamed from: m */
    public static final EnumC11999d0 f50656m;

    /* renamed from: n */
    public static final EnumC11999d0 f50657n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC11999d0[] f50658o;

    static {
        EnumC11999d0 enumC11999d0 = new EnumC11999d0("Vertical", 0);
        f50656m = enumC11999d0;
        EnumC11999d0 enumC11999d02 = new EnumC11999d0("Horizontal", 1);
        f50657n = enumC11999d02;
        f50658o = new EnumC11999d0[]{enumC11999d0, enumC11999d02};
    }

    public static EnumC11999d0 valueOf(String str) {
        return (EnumC11999d0) Enum.valueOf(EnumC11999d0.class, str);
    }

    public static EnumC11999d0[] values() {
        return (EnumC11999d0[]) f50658o.clone();
    }
}
