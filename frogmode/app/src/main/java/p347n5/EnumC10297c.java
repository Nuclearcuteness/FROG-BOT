package p347n5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: n5.c */
/* loaded from: classes3.dex */
public final class EnumC10297c {

    /* renamed from: m */
    public static final EnumC10297c f43957m;

    /* renamed from: n */
    public static final EnumC10297c f43958n;

    /* renamed from: o */
    public static final EnumC10297c f43959o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC10297c[] f43960p;

    static {
        EnumC10297c enumC10297c = new EnumC10297c("DEFAULT", 0);
        f43957m = enumC10297c;
        EnumC10297c enumC10297c2 = new EnumC10297c("VERY_LOW", 1);
        f43958n = enumC10297c2;
        EnumC10297c enumC10297c3 = new EnumC10297c("HIGHEST", 2);
        f43959o = enumC10297c3;
        f43960p = new EnumC10297c[]{enumC10297c, enumC10297c2, enumC10297c3};
    }

    public static EnumC10297c valueOf(String str) {
        return (EnumC10297c) Enum.valueOf(EnumC10297c.class, str);
    }

    public static EnumC10297c[] values() {
        return (EnumC10297c[]) f43960p.clone();
    }
}
