package p342n0;

import p041E6.C0907f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: n0.u */
/* loaded from: classes.dex */
public final class EnumC10262u {

    /* renamed from: m */
    public static final EnumC10262u f43729m;

    /* renamed from: n */
    public static final EnumC10262u f43730n;

    /* renamed from: o */
    public static final EnumC10262u f43731o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC10262u[] f43732p;

    static {
        EnumC10262u enumC10262u = new EnumC10262u("Active", 0);
        f43729m = enumC10262u;
        EnumC10262u enumC10262u2 = new EnumC10262u("ActiveParent", 1);
        f43730n = enumC10262u2;
        EnumC10262u enumC10262u3 = new EnumC10262u("Captured", 2);
        EnumC10262u enumC10262u4 = new EnumC10262u("Inactive", 3);
        f43731o = enumC10262u4;
        f43732p = new EnumC10262u[]{enumC10262u, enumC10262u2, enumC10262u3, enumC10262u4};
    }

    public static EnumC10262u valueOf(String str) {
        return (EnumC10262u) Enum.valueOf(EnumC10262u.class, str);
    }

    public static EnumC10262u[] values() {
        return (EnumC10262u[]) f43732p.clone();
    }

    /* renamed from: a */
    public final boolean m16367a() {
        int ordinal = ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return true;
        }
        if (ordinal == 3) {
            return false;
        }
        throw new C0907f();
    }

    /* renamed from: b */
    public final boolean m16368b() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return false;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return false;
                }
                throw new C0907f();
            }
        }
        return true;
    }
}
