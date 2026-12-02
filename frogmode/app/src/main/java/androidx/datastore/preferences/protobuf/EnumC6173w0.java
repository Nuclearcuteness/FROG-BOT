package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: androidx.datastore.preferences.protobuf.w0 */
/* loaded from: classes.dex */
public class EnumC6173w0 {

    /* renamed from: o */
    public static final C6165s0 f24752o;

    /* renamed from: p */
    public static final C6167t0 f24753p;

    /* renamed from: q */
    public static final C6169u0 f24754q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC6173w0[] f24755r;

    /* renamed from: m */
    public final EnumC6175x0 f24756m;

    /* renamed from: n */
    public final int f24757n;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC6173w0 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC6173w0 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC6173w0 EF12;

    static {
        EnumC6173w0 enumC6173w0 = new EnumC6173w0("DOUBLE", 0, EnumC6175x0.DOUBLE, 1);
        EnumC6173w0 enumC6173w02 = new EnumC6173w0("FLOAT", 1, EnumC6175x0.FLOAT, 5);
        EnumC6175x0 enumC6175x0 = EnumC6175x0.LONG;
        EnumC6173w0 enumC6173w03 = new EnumC6173w0("INT64", 2, enumC6175x0, 0);
        EnumC6173w0 enumC6173w04 = new EnumC6173w0("UINT64", 3, enumC6175x0, 0);
        EnumC6175x0 enumC6175x02 = EnumC6175x0.INT;
        EnumC6173w0 enumC6173w05 = new EnumC6173w0("INT32", 4, enumC6175x02, 0);
        EnumC6173w0 enumC6173w06 = new EnumC6173w0("FIXED64", 5, enumC6175x0, 1);
        EnumC6173w0 enumC6173w07 = new EnumC6173w0("FIXED32", 6, enumC6175x02, 5);
        EnumC6173w0 enumC6173w08 = new EnumC6173w0("BOOL", 7, EnumC6175x0.BOOLEAN, 0);
        C6165s0 c6165s0 = new C6165s0("STRING", 8, EnumC6175x0.STRING, 2);
        f24752o = c6165s0;
        EnumC6175x0 enumC6175x03 = EnumC6175x0.MESSAGE;
        C6167t0 c6167t0 = new C6167t0("GROUP", 9, enumC6175x03, 3);
        f24753p = c6167t0;
        C6169u0 c6169u0 = new C6169u0("MESSAGE", 10, enumC6175x03, 2);
        f24754q = c6169u0;
        f24755r = new EnumC6173w0[]{enumC6173w0, enumC6173w02, enumC6173w03, enumC6173w04, enumC6173w05, enumC6173w06, enumC6173w07, enumC6173w08, c6165s0, c6167t0, c6169u0, new C6171v0("BYTES", 11, EnumC6175x0.BYTE_STRING, 2), new EnumC6173w0("UINT32", 12, enumC6175x02, 0), new EnumC6173w0("ENUM", 13, EnumC6175x0.ENUM, 0), new EnumC6173w0("SFIXED32", 14, enumC6175x02, 5), new EnumC6173w0("SFIXED64", 15, enumC6175x0, 1), new EnumC6173w0("SINT32", 16, enumC6175x02, 0), new EnumC6173w0("SINT64", 17, enumC6175x0, 0)};
    }

    public EnumC6173w0(String str, int i8, EnumC6175x0 enumC6175x0, int i9) {
        this.f24756m = enumC6175x0;
        this.f24757n = i9;
    }

    public static EnumC6173w0 valueOf(String str) {
        return (EnumC6173w0) Enum.valueOf(EnumC6173w0.class, str);
    }

    public static EnumC6173w0[] values() {
        return (EnumC6173w0[]) f24755r.clone();
    }
}
