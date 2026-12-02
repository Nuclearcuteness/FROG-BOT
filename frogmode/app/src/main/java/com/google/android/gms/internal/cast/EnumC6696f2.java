package com.google.android.gms.internal.cast;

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
/* renamed from: com.google.android.gms.internal.cast.f2 */
/* loaded from: classes3.dex */
public final class EnumC6696f2 {

    /* renamed from: n */
    public static final EnumC6696f2 f27026n;

    /* renamed from: o */
    public static final EnumC6696f2 f27027o;

    /* renamed from: p */
    public static final EnumC6696f2[] f27028p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC6696f2[] f27029q;

    /* renamed from: m */
    public final int f27030m;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC6696f2 EF0;

    static {
        EnumC6736p2 enumC6736p2 = EnumC6736p2.DOUBLE;
        EnumC6696f2 enumC6696f2 = new EnumC6696f2("DOUBLE", 0, 0, 1, enumC6736p2);
        EnumC6736p2 enumC6736p22 = EnumC6736p2.FLOAT;
        EnumC6696f2 enumC6696f22 = new EnumC6696f2("FLOAT", 1, 1, 1, enumC6736p22);
        EnumC6736p2 enumC6736p23 = EnumC6736p2.LONG;
        EnumC6696f2 enumC6696f23 = new EnumC6696f2("INT64", 2, 2, 1, enumC6736p23);
        EnumC6696f2 enumC6696f24 = new EnumC6696f2("UINT64", 3, 3, 1, enumC6736p23);
        EnumC6736p2 enumC6736p24 = EnumC6736p2.INT;
        EnumC6696f2 enumC6696f25 = new EnumC6696f2("INT32", 4, 4, 1, enumC6736p24);
        EnumC6696f2 enumC6696f26 = new EnumC6696f2("FIXED64", 5, 5, 1, enumC6736p23);
        EnumC6696f2 enumC6696f27 = new EnumC6696f2("FIXED32", 6, 6, 1, enumC6736p24);
        EnumC6736p2 enumC6736p25 = EnumC6736p2.BOOLEAN;
        EnumC6696f2 enumC6696f28 = new EnumC6696f2("BOOL", 7, 7, 1, enumC6736p25);
        EnumC6736p2 enumC6736p26 = EnumC6736p2.STRING;
        EnumC6696f2 enumC6696f29 = new EnumC6696f2("STRING", 8, 8, 1, enumC6736p26);
        EnumC6736p2 enumC6736p27 = EnumC6736p2.MESSAGE;
        EnumC6696f2 enumC6696f210 = new EnumC6696f2("MESSAGE", 9, 9, 1, enumC6736p27);
        EnumC6736p2 enumC6736p28 = EnumC6736p2.BYTE_STRING;
        EnumC6696f2 enumC6696f211 = new EnumC6696f2("BYTES", 10, 10, 1, enumC6736p28);
        EnumC6696f2 enumC6696f212 = new EnumC6696f2("UINT32", 11, 11, 1, enumC6736p24);
        EnumC6736p2 enumC6736p29 = EnumC6736p2.ENUM;
        EnumC6696f2 enumC6696f213 = new EnumC6696f2("ENUM", 12, 12, 1, enumC6736p29);
        EnumC6696f2 enumC6696f214 = new EnumC6696f2("SFIXED32", 13, 13, 1, enumC6736p24);
        EnumC6696f2 enumC6696f215 = new EnumC6696f2("SFIXED64", 14, 14, 1, enumC6736p23);
        EnumC6696f2 enumC6696f216 = new EnumC6696f2("SINT32", 15, 15, 1, enumC6736p24);
        EnumC6696f2 enumC6696f217 = new EnumC6696f2("SINT64", 16, 16, 1, enumC6736p23);
        EnumC6696f2 enumC6696f218 = new EnumC6696f2("GROUP", 17, 17, 1, enumC6736p27);
        EnumC6696f2 enumC6696f219 = new EnumC6696f2("DOUBLE_LIST", 18, 18, 2, enumC6736p2);
        EnumC6696f2 enumC6696f220 = new EnumC6696f2("FLOAT_LIST", 19, 19, 2, enumC6736p22);
        EnumC6696f2 enumC6696f221 = new EnumC6696f2("INT64_LIST", 20, 20, 2, enumC6736p23);
        EnumC6696f2 enumC6696f222 = new EnumC6696f2("UINT64_LIST", 21, 21, 2, enumC6736p23);
        EnumC6696f2 enumC6696f223 = new EnumC6696f2("INT32_LIST", 22, 22, 2, enumC6736p24);
        EnumC6696f2 enumC6696f224 = new EnumC6696f2("FIXED64_LIST", 23, 23, 2, enumC6736p23);
        EnumC6696f2 enumC6696f225 = new EnumC6696f2("FIXED32_LIST", 24, 24, 2, enumC6736p24);
        EnumC6696f2 enumC6696f226 = new EnumC6696f2("BOOL_LIST", 25, 25, 2, enumC6736p25);
        EnumC6696f2 enumC6696f227 = new EnumC6696f2("STRING_LIST", 26, 26, 2, enumC6736p26);
        EnumC6696f2 enumC6696f228 = new EnumC6696f2("MESSAGE_LIST", 27, 27, 2, enumC6736p27);
        EnumC6696f2 enumC6696f229 = new EnumC6696f2("BYTES_LIST", 28, 28, 2, enumC6736p28);
        EnumC6696f2 enumC6696f230 = new EnumC6696f2("UINT32_LIST", 29, 29, 2, enumC6736p24);
        EnumC6696f2 enumC6696f231 = new EnumC6696f2("ENUM_LIST", 30, 30, 2, enumC6736p29);
        EnumC6696f2 enumC6696f232 = new EnumC6696f2("SFIXED32_LIST", 31, 31, 2, enumC6736p24);
        EnumC6696f2 enumC6696f233 = new EnumC6696f2("SFIXED64_LIST", 32, 32, 2, enumC6736p23);
        EnumC6696f2 enumC6696f234 = new EnumC6696f2("SINT32_LIST", 33, 33, 2, enumC6736p24);
        EnumC6696f2 enumC6696f235 = new EnumC6696f2("SINT64_LIST", 34, 34, 2, enumC6736p23);
        EnumC6696f2 enumC6696f236 = new EnumC6696f2("DOUBLE_LIST_PACKED", 35, 35, 3, enumC6736p2);
        f27026n = enumC6696f236;
        EnumC6696f2 enumC6696f237 = new EnumC6696f2("FLOAT_LIST_PACKED", 36, 36, 3, enumC6736p22);
        EnumC6696f2 enumC6696f238 = new EnumC6696f2("INT64_LIST_PACKED", 37, 37, 3, enumC6736p23);
        EnumC6696f2 enumC6696f239 = new EnumC6696f2("UINT64_LIST_PACKED", 38, 38, 3, enumC6736p23);
        EnumC6696f2 enumC6696f240 = new EnumC6696f2("INT32_LIST_PACKED", 39, 39, 3, enumC6736p24);
        EnumC6696f2 enumC6696f241 = new EnumC6696f2("FIXED64_LIST_PACKED", 40, 40, 3, enumC6736p23);
        EnumC6696f2 enumC6696f242 = new EnumC6696f2("FIXED32_LIST_PACKED", 41, 41, 3, enumC6736p24);
        EnumC6696f2 enumC6696f243 = new EnumC6696f2("BOOL_LIST_PACKED", 42, 42, 3, enumC6736p25);
        EnumC6696f2 enumC6696f244 = new EnumC6696f2("UINT32_LIST_PACKED", 43, 43, 3, enumC6736p24);
        EnumC6696f2 enumC6696f245 = new EnumC6696f2("ENUM_LIST_PACKED", 44, 44, 3, enumC6736p29);
        EnumC6696f2 enumC6696f246 = new EnumC6696f2("SFIXED32_LIST_PACKED", 45, 45, 3, enumC6736p24);
        EnumC6696f2 enumC6696f247 = new EnumC6696f2("SFIXED64_LIST_PACKED", 46, 46, 3, enumC6736p23);
        EnumC6696f2 enumC6696f248 = new EnumC6696f2("SINT32_LIST_PACKED", 47, 47, 3, enumC6736p24);
        EnumC6696f2 enumC6696f249 = new EnumC6696f2("SINT64_LIST_PACKED", 48, 48, 3, enumC6736p23);
        f27027o = enumC6696f249;
        f27029q = new EnumC6696f2[]{enumC6696f2, enumC6696f22, enumC6696f23, enumC6696f24, enumC6696f25, enumC6696f26, enumC6696f27, enumC6696f28, enumC6696f29, enumC6696f210, enumC6696f211, enumC6696f212, enumC6696f213, enumC6696f214, enumC6696f215, enumC6696f216, enumC6696f217, enumC6696f218, enumC6696f219, enumC6696f220, enumC6696f221, enumC6696f222, enumC6696f223, enumC6696f224, enumC6696f225, enumC6696f226, enumC6696f227, enumC6696f228, enumC6696f229, enumC6696f230, enumC6696f231, enumC6696f232, enumC6696f233, enumC6696f234, enumC6696f235, enumC6696f236, enumC6696f237, enumC6696f238, enumC6696f239, enumC6696f240, enumC6696f241, enumC6696f242, enumC6696f243, enumC6696f244, enumC6696f245, enumC6696f246, enumC6696f247, enumC6696f248, enumC6696f249, new EnumC6696f2("GROUP_LIST", 49, 49, 2, enumC6736p27), new EnumC6696f2("MAP", 50, 50, 4, EnumC6736p2.VOID)};
        EnumC6696f2[] values = values();
        f27028p = new EnumC6696f2[values.length];
        for (EnumC6696f2 enumC6696f250 : values) {
            f27028p[enumC6696f250.f27030m] = enumC6696f250;
        }
    }

    public EnumC6696f2(String str, int i8, int i9, int i10, EnumC6736p2 enumC6736p2) {
        this.f27030m = i9;
        int i11 = i10 - 1;
        if (i11 == 1) {
            enumC6736p2.getClass();
        } else if (i11 == 3) {
            enumC6736p2.getClass();
        }
        if (i10 == 1) {
            EnumC6736p2 enumC6736p22 = EnumC6736p2.VOID;
            enumC6736p2.ordinal();
        }
    }

    public static EnumC6696f2[] values() {
        return (EnumC6696f2[]) f27029q.clone();
    }
}
