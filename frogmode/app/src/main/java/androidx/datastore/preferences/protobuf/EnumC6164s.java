package androidx.datastore.preferences.protobuf;

import p407v.AbstractC11375i;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: androidx.datastore.preferences.protobuf.s */
/* loaded from: classes.dex */
public final class EnumC6164s {

    /* renamed from: n */
    public static final EnumC6164s f24743n;

    /* renamed from: o */
    public static final EnumC6164s f24744o;

    /* renamed from: p */
    public static final EnumC6164s[] f24745p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC6164s[] f24746q;

    /* renamed from: m */
    public final int f24747m;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC6164s EF0;

    static {
        EnumC6106D enumC6106D = EnumC6106D.DOUBLE;
        EnumC6164s enumC6164s = new EnumC6164s("DOUBLE", 0, 0, 1, enumC6106D);
        EnumC6106D enumC6106D2 = EnumC6106D.FLOAT;
        EnumC6164s enumC6164s2 = new EnumC6164s("FLOAT", 1, 1, 1, enumC6106D2);
        EnumC6106D enumC6106D3 = EnumC6106D.LONG;
        EnumC6164s enumC6164s3 = new EnumC6164s("INT64", 2, 2, 1, enumC6106D3);
        EnumC6164s enumC6164s4 = new EnumC6164s("UINT64", 3, 3, 1, enumC6106D3);
        EnumC6106D enumC6106D4 = EnumC6106D.INT;
        EnumC6164s enumC6164s5 = new EnumC6164s("INT32", 4, 4, 1, enumC6106D4);
        EnumC6164s enumC6164s6 = new EnumC6164s("FIXED64", 5, 5, 1, enumC6106D3);
        EnumC6164s enumC6164s7 = new EnumC6164s("FIXED32", 6, 6, 1, enumC6106D4);
        EnumC6106D enumC6106D5 = EnumC6106D.BOOLEAN;
        EnumC6164s enumC6164s8 = new EnumC6164s("BOOL", 7, 7, 1, enumC6106D5);
        EnumC6106D enumC6106D6 = EnumC6106D.STRING;
        EnumC6164s enumC6164s9 = new EnumC6164s("STRING", 8, 8, 1, enumC6106D6);
        EnumC6106D enumC6106D7 = EnumC6106D.MESSAGE;
        EnumC6164s enumC6164s10 = new EnumC6164s("MESSAGE", 9, 9, 1, enumC6106D7);
        EnumC6106D enumC6106D8 = EnumC6106D.BYTE_STRING;
        EnumC6164s enumC6164s11 = new EnumC6164s("BYTES", 10, 10, 1, enumC6106D8);
        EnumC6164s enumC6164s12 = new EnumC6164s("UINT32", 11, 11, 1, enumC6106D4);
        EnumC6106D enumC6106D9 = EnumC6106D.ENUM;
        EnumC6164s enumC6164s13 = new EnumC6164s("ENUM", 12, 12, 1, enumC6106D9);
        EnumC6164s enumC6164s14 = new EnumC6164s("SFIXED32", 13, 13, 1, enumC6106D4);
        EnumC6164s enumC6164s15 = new EnumC6164s("SFIXED64", 14, 14, 1, enumC6106D3);
        EnumC6164s enumC6164s16 = new EnumC6164s("SINT32", 15, 15, 1, enumC6106D4);
        EnumC6164s enumC6164s17 = new EnumC6164s("SINT64", 16, 16, 1, enumC6106D3);
        EnumC6164s enumC6164s18 = new EnumC6164s("GROUP", 17, 17, 1, enumC6106D7);
        EnumC6164s enumC6164s19 = new EnumC6164s("DOUBLE_LIST", 18, 18, 2, enumC6106D);
        EnumC6164s enumC6164s20 = new EnumC6164s("FLOAT_LIST", 19, 19, 2, enumC6106D2);
        EnumC6164s enumC6164s21 = new EnumC6164s("INT64_LIST", 20, 20, 2, enumC6106D3);
        EnumC6164s enumC6164s22 = new EnumC6164s("UINT64_LIST", 21, 21, 2, enumC6106D3);
        EnumC6164s enumC6164s23 = new EnumC6164s("INT32_LIST", 22, 22, 2, enumC6106D4);
        EnumC6164s enumC6164s24 = new EnumC6164s("FIXED64_LIST", 23, 23, 2, enumC6106D3);
        EnumC6164s enumC6164s25 = new EnumC6164s("FIXED32_LIST", 24, 24, 2, enumC6106D4);
        EnumC6164s enumC6164s26 = new EnumC6164s("BOOL_LIST", 25, 25, 2, enumC6106D5);
        EnumC6164s enumC6164s27 = new EnumC6164s("STRING_LIST", 26, 26, 2, enumC6106D6);
        EnumC6164s enumC6164s28 = new EnumC6164s("MESSAGE_LIST", 27, 27, 2, enumC6106D7);
        EnumC6164s enumC6164s29 = new EnumC6164s("BYTES_LIST", 28, 28, 2, enumC6106D8);
        EnumC6164s enumC6164s30 = new EnumC6164s("UINT32_LIST", 29, 29, 2, enumC6106D4);
        EnumC6164s enumC6164s31 = new EnumC6164s("ENUM_LIST", 30, 30, 2, enumC6106D9);
        EnumC6164s enumC6164s32 = new EnumC6164s("SFIXED32_LIST", 31, 31, 2, enumC6106D4);
        EnumC6164s enumC6164s33 = new EnumC6164s("SFIXED64_LIST", 32, 32, 2, enumC6106D3);
        EnumC6164s enumC6164s34 = new EnumC6164s("SINT32_LIST", 33, 33, 2, enumC6106D4);
        EnumC6164s enumC6164s35 = new EnumC6164s("SINT64_LIST", 34, 34, 2, enumC6106D3);
        EnumC6164s enumC6164s36 = new EnumC6164s("DOUBLE_LIST_PACKED", 35, 35, 3, enumC6106D);
        f24743n = enumC6164s36;
        EnumC6164s enumC6164s37 = new EnumC6164s("FLOAT_LIST_PACKED", 36, 36, 3, enumC6106D2);
        EnumC6164s enumC6164s38 = new EnumC6164s("INT64_LIST_PACKED", 37, 37, 3, enumC6106D3);
        EnumC6164s enumC6164s39 = new EnumC6164s("UINT64_LIST_PACKED", 38, 38, 3, enumC6106D3);
        EnumC6164s enumC6164s40 = new EnumC6164s("INT32_LIST_PACKED", 39, 39, 3, enumC6106D4);
        EnumC6164s enumC6164s41 = new EnumC6164s("FIXED64_LIST_PACKED", 40, 40, 3, enumC6106D3);
        EnumC6164s enumC6164s42 = new EnumC6164s("FIXED32_LIST_PACKED", 41, 41, 3, enumC6106D4);
        EnumC6164s enumC6164s43 = new EnumC6164s("BOOL_LIST_PACKED", 42, 42, 3, enumC6106D5);
        EnumC6164s enumC6164s44 = new EnumC6164s("UINT32_LIST_PACKED", 43, 43, 3, enumC6106D4);
        EnumC6164s enumC6164s45 = new EnumC6164s("ENUM_LIST_PACKED", 44, 44, 3, enumC6106D9);
        EnumC6164s enumC6164s46 = new EnumC6164s("SFIXED32_LIST_PACKED", 45, 45, 3, enumC6106D4);
        EnumC6164s enumC6164s47 = new EnumC6164s("SFIXED64_LIST_PACKED", 46, 46, 3, enumC6106D3);
        EnumC6164s enumC6164s48 = new EnumC6164s("SINT32_LIST_PACKED", 47, 47, 3, enumC6106D4);
        EnumC6164s enumC6164s49 = new EnumC6164s("SINT64_LIST_PACKED", 48, 48, 3, enumC6106D3);
        f24744o = enumC6164s49;
        f24746q = new EnumC6164s[]{enumC6164s, enumC6164s2, enumC6164s3, enumC6164s4, enumC6164s5, enumC6164s6, enumC6164s7, enumC6164s8, enumC6164s9, enumC6164s10, enumC6164s11, enumC6164s12, enumC6164s13, enumC6164s14, enumC6164s15, enumC6164s16, enumC6164s17, enumC6164s18, enumC6164s19, enumC6164s20, enumC6164s21, enumC6164s22, enumC6164s23, enumC6164s24, enumC6164s25, enumC6164s26, enumC6164s27, enumC6164s28, enumC6164s29, enumC6164s30, enumC6164s31, enumC6164s32, enumC6164s33, enumC6164s34, enumC6164s35, enumC6164s36, enumC6164s37, enumC6164s38, enumC6164s39, enumC6164s40, enumC6164s41, enumC6164s42, enumC6164s43, enumC6164s44, enumC6164s45, enumC6164s46, enumC6164s47, enumC6164s48, enumC6164s49, new EnumC6164s("GROUP_LIST", 49, 49, 2, enumC6106D7), new EnumC6164s("MAP", 50, 50, 4, EnumC6106D.VOID)};
        EnumC6164s[] values = values();
        f24745p = new EnumC6164s[values.length];
        for (EnumC6164s enumC6164s50 : values) {
            f24745p[enumC6164s50.f24747m] = enumC6164s50;
        }
    }

    public EnumC6164s(String str, int i8, int i9, int i10, EnumC6106D enumC6106D) {
        this.f24747m = i9;
        int m18602c = AbstractC11375i.m18602c(i10);
        if (m18602c == 1) {
            enumC6106D.getClass();
        } else if (m18602c == 3) {
            enumC6106D.getClass();
        }
        if (i10 == 1) {
            enumC6106D.ordinal();
        }
    }

    public static EnumC6164s valueOf(String str) {
        return (EnumC6164s) Enum.valueOf(EnumC6164s.class, str);
    }

    public static EnumC6164s[] values() {
        return (EnumC6164s[]) f24746q.clone();
    }
}
