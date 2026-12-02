package p304j$.time.zone;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.zone.d */
/* loaded from: classes2.dex */
public final class EnumC8500d {
    public static final EnumC8500d STANDARD;
    public static final EnumC8500d UTC;
    public static final EnumC8500d WALL;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8500d[] f36360a;

    public static EnumC8500d valueOf(String str) {
        return (EnumC8500d) Enum.valueOf(EnumC8500d.class, str);
    }

    public static EnumC8500d[] values() {
        return (EnumC8500d[]) f36360a.clone();
    }

    static {
        EnumC8500d enumC8500d = new EnumC8500d("UTC", 0);
        UTC = enumC8500d;
        EnumC8500d enumC8500d2 = new EnumC8500d("WALL", 1);
        WALL = enumC8500d2;
        EnumC8500d enumC8500d3 = new EnumC8500d("STANDARD", 2);
        STANDARD = enumC8500d3;
        f36360a = new EnumC8500d[]{enumC8500d, enumC8500d2, enumC8500d3};
    }
}
