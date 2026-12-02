package p010B1;

import androidx.datastore.preferences.protobuf.AbstractC6170v;
import androidx.datastore.preferences.protobuf.AbstractC6174x;
import androidx.datastore.preferences.protobuf.C6105C;
import androidx.datastore.preferences.protobuf.C6114L;
import androidx.datastore.preferences.protobuf.C6125X;
import androidx.datastore.preferences.protobuf.C6127Z;
import androidx.datastore.preferences.protobuf.C6141g0;
import androidx.datastore.preferences.protobuf.C6146j;
import androidx.datastore.preferences.protobuf.C6156o;
import androidx.datastore.preferences.protobuf.C6172w;
import androidx.datastore.preferences.protobuf.InterfaceC6123V;
import androidx.datastore.preferences.protobuf.InterfaceC6129a0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import p197X.C5579D;
import p407v.AbstractC11375i;

/* renamed from: B1.c */
/* loaded from: classes.dex */
public final class C0312c extends AbstractC6174x {
    private static final C0312c DEFAULT_INSTANCE;
    private static volatile InterfaceC6123V PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C6114L preferences_ = C6114L.f24633n;

    static {
        C0312c c0312c = new C0312c();
        DEFAULT_INSTANCE = c0312c;
        AbstractC6174x.m10551j(C0312c.class, c0312c);
    }

    /* renamed from: l */
    public static C6114L m775l(C0312c c0312c) {
        C6114L c6114l = c0312c.preferences_;
        if (!c6114l.f24634m) {
            c0312c.preferences_ = c6114l.m10325c();
        }
        return c0312c.preferences_;
    }

    /* renamed from: n */
    public static C0310a m776n() {
        return (C0310a) ((AbstractC6170v) DEFAULT_INSTANCE.mo778c(5));
    }

    /* renamed from: o */
    public static C0312c m777o(InputStream inputStream) {
        C0312c c0312c = DEFAULT_INSTANCE;
        C6146j c6146j = new C6146j(inputStream);
        C6156o m10526a = C6156o.m10526a();
        AbstractC6174x m10554i = c0312c.m10554i();
        try {
            C6125X c6125x = C6125X.f24658c;
            c6125x.getClass();
            InterfaceC6129a0 m10372a = c6125x.m10372a(m10554i.getClass());
            C5579D c5579d = (C5579D) c6146j.f24717b;
            if (c5579d == null) {
                c5579d = new C5579D(c6146j);
            }
            m10372a.mo10352d(m10554i, c5579d, m10526a);
            m10372a.mo10353e(m10554i);
            if (AbstractC6174x.m10550f(m10554i, true)) {
                return (C0312c) m10554i;
            }
            throw new C6105C(new C6141g0().getMessage());
        } catch (C6105C e3) {
            if (e3.f24615m) {
                throw new C6105C(e3.getMessage(), e3);
            }
            throw e3;
        } catch (C6141g0 e8) {
            throw new C6105C(e8.getMessage());
        } catch (IOException e9) {
            if (e9.getCause() instanceof C6105C) {
                throw ((C6105C) e9.getCause());
            }
            throw new C6105C(e9.getMessage(), e9);
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof C6105C) {
                throw ((C6105C) e10.getCause());
            }
            throw e10;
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
                return new C6127Z(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC0311b.f1007a});
            case 3:
                return new C0312c();
            case 4:
                return new C0310a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC6123V interfaceC6123V2 = PARSER;
                if (interfaceC6123V2 != null) {
                    return interfaceC6123V2;
                }
                synchronized (C0312c.class) {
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

    /* renamed from: m */
    public final Map m779m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
