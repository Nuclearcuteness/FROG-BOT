package p429x5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: x5.d */
/* loaded from: classes3.dex */
public final class EnumC11894d {

    /* renamed from: m */
    public static final EnumC11894d f50277m;

    /* renamed from: n */
    public static final EnumC11894d f50278n;

    /* renamed from: o */
    public static final EnumC11894d f50279o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC11894d[] f50280p;

    static {
        EnumC11894d enumC11894d = new EnumC11894d("NETWORK_UNMETERED", 0);
        f50277m = enumC11894d;
        EnumC11894d enumC11894d2 = new EnumC11894d("DEVICE_IDLE", 1);
        f50278n = enumC11894d2;
        EnumC11894d enumC11894d3 = new EnumC11894d("DEVICE_CHARGING", 2);
        f50279o = enumC11894d3;
        f50280p = new EnumC11894d[]{enumC11894d, enumC11894d2, enumC11894d3};
    }

    public static EnumC11894d valueOf(String str) {
        return (EnumC11894d) Enum.valueOf(EnumC11894d.class, str);
    }

    public static EnumC11894d[] values() {
        return (EnumC11894d[]) f50280p.clone();
    }
}
