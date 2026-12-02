package p399u;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u.C */
/* loaded from: classes.dex */
public final class EnumC11149C {

    /* renamed from: m */
    public static final EnumC11149C f47456m;

    /* renamed from: n */
    public static final EnumC11149C f47457n;

    /* renamed from: o */
    public static final EnumC11149C f47458o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC11149C[] f47459p;

    static {
        EnumC11149C enumC11149C = new EnumC11149C("PreEnter", 0);
        f47456m = enumC11149C;
        EnumC11149C enumC11149C2 = new EnumC11149C("Visible", 1);
        f47457n = enumC11149C2;
        EnumC11149C enumC11149C3 = new EnumC11149C("PostExit", 2);
        f47458o = enumC11149C3;
        f47459p = new EnumC11149C[]{enumC11149C, enumC11149C2, enumC11149C3};
    }

    public static EnumC11149C valueOf(String str) {
        return (EnumC11149C) Enum.valueOf(EnumC11149C.class, str);
    }

    public static EnumC11149C[] values() {
        return (EnumC11149C[]) f47459p.clone();
    }
}
