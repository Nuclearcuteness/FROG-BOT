package p010B1;

import androidx.datastore.preferences.protobuf.AbstractC6170v;
import androidx.datastore.preferences.protobuf.AbstractC6174x;
import androidx.datastore.preferences.protobuf.C6127Z;
import androidx.datastore.preferences.protobuf.C6140g;
import androidx.datastore.preferences.protobuf.C6172w;
import androidx.datastore.preferences.protobuf.InterfaceC6123V;
import p407v.AbstractC11375i;

/* renamed from: B1.g */
/* loaded from: classes.dex */
public final class C0316g extends AbstractC6174x {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C0316g DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC6123V PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C0316g c0316g = new C0316g();
        DEFAULT_INSTANCE = c0316g;
        AbstractC6174x.m10551j(C0316g.class, c0316g);
    }

    /* renamed from: D */
    public static C0315f m786D() {
        return (C0315f) ((AbstractC6170v) DEFAULT_INSTANCE.mo778c(5));
    }

    /* renamed from: l */
    public static void m787l(C0316g c0316g, long j8) {
        c0316g.valueCase_ = 4;
        c0316g.value_ = Long.valueOf(j8);
    }

    /* renamed from: m */
    public static void m788m(C0316g c0316g, String str) {
        c0316g.getClass();
        str.getClass();
        c0316g.valueCase_ = 5;
        c0316g.value_ = str;
    }

    /* renamed from: n */
    public static void m789n(C0316g c0316g, C0314e c0314e) {
        c0316g.getClass();
        c0316g.value_ = c0314e;
        c0316g.valueCase_ = 6;
    }

    /* renamed from: o */
    public static void m790o(C0316g c0316g, double d8) {
        c0316g.valueCase_ = 7;
        c0316g.value_ = Double.valueOf(d8);
    }

    /* renamed from: p */
    public static void m791p(C0316g c0316g, C6140g c6140g) {
        c0316g.getClass();
        c0316g.valueCase_ = 8;
        c0316g.value_ = c6140g;
    }

    /* renamed from: q */
    public static void m792q(C0316g c0316g, boolean z8) {
        c0316g.valueCase_ = 1;
        c0316g.value_ = Boolean.valueOf(z8);
    }

    /* renamed from: r */
    public static void m793r(C0316g c0316g, float f8) {
        c0316g.valueCase_ = 2;
        c0316g.value_ = Float.valueOf(f8);
    }

    /* renamed from: s */
    public static void m794s(C0316g c0316g, int i8) {
        c0316g.valueCase_ = 3;
        c0316g.value_ = Integer.valueOf(i8);
    }

    /* renamed from: v */
    public static C0316g m795v() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final String m796A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* renamed from: B */
    public final C0314e m797B() {
        return this.valueCase_ == 6 ? (C0314e) this.value_ : C0314e.m783n();
    }

    /* renamed from: C */
    public final int m798C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6174x
    /* renamed from: c */
    public final Object mo778c(int i8) {
        InterfaceC6123V interfaceC6123V;
        switch (AbstractC11375i.m18602c(i8)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C6127Z(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C0314e.class});
            case 3:
                return new C0316g();
            case 4:
                return new C0315f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC6123V interfaceC6123V2 = PARSER;
                if (interfaceC6123V2 != null) {
                    return interfaceC6123V2;
                }
                synchronized (C0316g.class) {
                    try {
                        interfaceC6123V = PARSER;
                        if (interfaceC6123V == null) {
                            interfaceC6123V = new C6172w();
                            PARSER = interfaceC6123V;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC6123V;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: t */
    public final boolean m799t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* renamed from: u */
    public final C6140g m800u() {
        return this.valueCase_ == 8 ? (C6140g) this.value_ : C6140g.f24691o;
    }

    /* renamed from: w */
    public final double m801w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* renamed from: x */
    public final float m802x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* renamed from: y */
    public final int m803y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* renamed from: z */
    public final long m804z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
