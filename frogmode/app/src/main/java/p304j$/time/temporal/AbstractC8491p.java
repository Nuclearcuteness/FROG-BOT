package p304j$.time.temporal;

import p304j$.time.AbstractC8389c;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.util.Objects;

/* renamed from: j$.time.temporal.p */
/* loaded from: classes2.dex */
public abstract class AbstractC8491p {

    /* renamed from: a */
    public static final C8426e f36332a = new C8426e(8);

    /* renamed from: b */
    public static final C8426e f36333b = new C8426e(9);

    /* renamed from: c */
    public static final C8426e f36334c = new C8426e(10);

    /* renamed from: d */
    public static final C8426e f36335d = new C8426e(11);

    /* renamed from: e */
    public static final C8426e f36336e = new C8426e(12);

    /* renamed from: f */
    public static final C8426e f36337f = new C8426e(13);

    /* renamed from: g */
    public static final C8426e f36338g = new C8426e(14);

    /* renamed from: e */
    public static /* synthetic */ int m14365e(int i8) {
        int i9 = i8 % 7;
        if (i9 == 0) {
            return 0;
        }
        return (((i8 ^ 7) >> 31) | 1) > 0 ? i9 : i9 + 7;
    }

    /* renamed from: d */
    public static C8494s m14364d(TemporalAccessor temporalAccessor, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            Objects.m14410a(interfaceC8490o, "field");
            return interfaceC8490o.mo14356x(temporalAccessor);
        }
        if (temporalAccessor.mo14078g(interfaceC8490o)) {
            return ((EnumC8476a) interfaceC8490o).f36315b;
        }
        throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
    }

    /* renamed from: a */
    public static int m14361a(TemporalAccessor temporalAccessor, InterfaceC8490o interfaceC8490o) {
        C8494s mo14080t = temporalAccessor.mo14080t(interfaceC8490o);
        if (!mo14080t.m14371d()) {
            throw new C8493r("Invalid field " + interfaceC8490o + " for get() method, use getLong() instead");
        }
        long mo14082x = temporalAccessor.mo14082x(interfaceC8490o);
        if (mo14080t.m14372e(mo14082x)) {
            return (int) mo14082x;
        }
        throw new C8388b("Invalid value for " + interfaceC8490o + " (valid values " + mo14080t + "): " + mo14082x);
    }

    /* renamed from: c */
    public static Object m14363c(TemporalAccessor temporalAccessor, C8426e c8426e) {
        if (c8426e == f36332a || c8426e == f36333b || c8426e == f36334c) {
            return null;
        }
        return c8426e.m14269i(temporalAccessor);
    }

    /* renamed from: b */
    public static Temporal m14362b(Temporal temporal, long j8, InterfaceC8492q interfaceC8492q) {
        long j9;
        if (j8 == Long.MIN_VALUE) {
            temporal = temporal.mo14090e(Long.MAX_VALUE, interfaceC8492q);
            j9 = 1;
        } else {
            j9 = -j8;
        }
        return temporal.mo14090e(j9, interfaceC8492q);
    }
}
