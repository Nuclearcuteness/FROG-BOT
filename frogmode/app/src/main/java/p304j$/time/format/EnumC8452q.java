package p304j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.format.q */
/* loaded from: classes2.dex */
public final class EnumC8452q implements InterfaceC8440e {
    public static final EnumC8452q INSENSITIVE;
    public static final EnumC8452q LENIENT;
    public static final EnumC8452q SENSITIVE;
    public static final EnumC8452q STRICT;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8452q[] f36238a;

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        return true;
    }

    public static EnumC8452q valueOf(String str) {
        return (EnumC8452q) Enum.valueOf(EnumC8452q.class, str);
    }

    public static EnumC8452q[] values() {
        return (EnumC8452q[]) f36238a.clone();
    }

    static {
        EnumC8452q enumC8452q = new EnumC8452q("SENSITIVE", 0);
        SENSITIVE = enumC8452q;
        EnumC8452q enumC8452q2 = new EnumC8452q("INSENSITIVE", 1);
        INSENSITIVE = enumC8452q2;
        EnumC8452q enumC8452q3 = new EnumC8452q("STRICT", 2);
        STRICT = enumC8452q3;
        EnumC8452q enumC8452q4 = new EnumC8452q("LENIENT", 3);
        LENIENT = enumC8452q4;
        f36238a = new EnumC8452q[]{enumC8452q, enumC8452q2, enumC8452q3, enumC8452q4};
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            c8458w.f36264b = true;
            return i8;
        }
        if (ordinal == 1) {
            c8458w.f36264b = false;
            return i8;
        }
        if (ordinal == 2) {
            c8458w.f36265c = true;
            return i8;
        }
        if (ordinal != 3) {
            return i8;
        }
        c8458w.f36265c = false;
        return i8;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "ParseCaseSensitive(true)";
        }
        if (ordinal == 1) {
            return "ParseCaseSensitive(false)";
        }
        if (ordinal == 2) {
            return "ParseStrict(true)";
        }
        if (ordinal == 3) {
            return "ParseStrict(false)";
        }
        throw new IllegalStateException("Unreachable");
    }
}
