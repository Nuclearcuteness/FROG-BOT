package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.C8416r;
import p304j$.time.format.C8457v;
import p304j$.time.format.EnumC8433F;
import p304j$.time.format.EnumC8434G;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.util.Objects;

/* loaded from: classes2.dex */
public final class Year implements Temporal, InterfaceC8487l, Comparable<Year>, Serializable {

    /* renamed from: b */
    public static final /* synthetic */ int f36080b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* renamed from: a */
    public final int f36081a;

    @Override // java.lang.Comparable
    public final int compareTo(Year year) {
        return this.f36081a - year.f36081a;
    }

    static {
        C8457v c8457v = new C8457v();
        c8457v.m14324n(EnumC8476a.YEAR, 4, 10, EnumC8434G.EXCEEDS_PAD);
        c8457v.m14328r(Locale.getDefault(), EnumC8433F.SMART, null);
    }

    public static Year now() {
        return m14164S(LocalDate.m14096b0(AbstractC8385a.m14039Y()).getYear());
    }

    /* renamed from: S */
    public static Year m14164S(int i8) {
        EnumC8476a.YEAR.m14349S(i8);
        return new Year(i8);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        Year m14164S;
        if (temporal instanceof Year) {
            m14164S = (Year) temporal;
        } else {
            Objects.m14410a(temporal, "temporal");
            try {
                if (!C8416r.f36142c.equals(AbstractC8385a.m14027M(temporal))) {
                    temporal = LocalDate.m14095U(temporal);
                }
                m14164S = m14164S(temporal.mo14079q(EnumC8476a.YEAR));
            } catch (C8388b e3) {
                throw new C8388b("Unable to obtain Year from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e3);
            }
        }
        if (interfaceC8492q instanceof ChronoUnit) {
            long j8 = m14164S.f36081a - this.f36081a;
            int i8 = AbstractC8473r.f36297b[((ChronoUnit) interfaceC8492q).ordinal()];
            if (i8 == 1) {
                return j8;
            }
            if (i8 == 2) {
                return j8 / 10;
            }
            if (i8 == 3) {
                return j8 / 100;
            }
            if (i8 == 4) {
                return j8 / 1000;
            }
            if (i8 == 5) {
                EnumC8476a enumC8476a = EnumC8476a.ERA;
                return m14164S.mo14082x(enumC8476a) - mo14082x(enumC8476a);
            }
            throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
        return interfaceC8492q.between(this, m14164S);
    }

    public Year(int i8) {
        this.f36081a = i8;
    }

    public int getValue() {
        return this.f36081a;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.YEAR || interfaceC8490o == EnumC8476a.YEAR_OF_ERA || interfaceC8490o == EnumC8476a.ERA : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.YEAR_OF_ERA) {
            return C8494s.m14366f(1L, this.f36081a <= 0 ? 1000000000L : 999999999L);
        }
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        return mo14080t(interfaceC8490o).m14368a(mo14082x(interfaceC8490o), interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14352q(this);
        }
        int i8 = AbstractC8473r.f36296a[((EnumC8476a) interfaceC8490o).ordinal()];
        int i9 = this.f36081a;
        if (i8 == 1) {
            if (i9 < 1) {
                i9 = 1 - i9;
            }
            return i9;
        }
        if (i8 == 2) {
            return i9;
        }
        if (i8 == 3) {
            return i9 < 1 ? 0 : 1;
        }
        throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        localDate.getClass();
        return (Year) AbstractC8385a.m14040a(localDate, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final Year mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return (Year) interfaceC8490o.mo14355w(this, j8);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        enumC8476a.m14349S(j8);
        int i8 = AbstractC8473r.f36296a[enumC8476a.ordinal()];
        int i9 = this.f36081a;
        if (i8 == 1) {
            if (i9 < 1) {
                j8 = 1 - j8;
            }
            return m14164S((int) j8);
        }
        if (i8 == 2) {
            return m14164S((int) j8);
        }
        if (i8 == 3) {
            return mo14082x(EnumC8476a.ERA) == j8 ? this : m14164S(1 - i9);
        }
        throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public final Year mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            return (Year) interfaceC8492q.mo14345o(this, j8);
        }
        int i8 = AbstractC8473r.f36297b[((ChronoUnit) interfaceC8492q).ordinal()];
        if (i8 == 1) {
            return m14166U(j8);
        }
        if (i8 == 2) {
            return m14166U(AbstractC8385a.m14035U(j8, 10));
        }
        if (i8 == 3) {
            return m14166U(AbstractC8385a.m14035U(j8, 100));
        }
        if (i8 == 4) {
            return m14166U(AbstractC8385a.m14035U(j8, 1000));
        }
        if (i8 == 5) {
            EnumC8476a enumC8476a = EnumC8476a.ERA;
            return mo14089d(AbstractC8385a.m14029O(mo14082x(enumC8476a), j8), enumC8476a);
        }
        throw new C8493r("Unsupported unit: " + interfaceC8492q);
    }

    /* renamed from: U */
    public final Year m14166U(long j8) {
        if (j8 == 0) {
            return this;
        }
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        return m14164S(enumC8476a.f36315b.m14368a(this.f36081a + j8, enumC8476a));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36333b) {
            return C8416r.f36142c;
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.YEARS;
        }
        return AbstractC8491p.m14363c(this, c8426e);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        if (!AbstractC8385a.m14027M(temporal).equals(C8416r.f36142c)) {
            throw new C8388b("Adjustment only supported on ISO date-time");
        }
        return temporal.mo14089d(this.f36081a, EnumC8476a.YEAR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Year) {
            if (this.f36081a == ((Year) obj).f36081a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36081a;
    }

    public final String toString() {
        return Integer.toString(this.f36081a);
    }

    private Object writeReplace() {
        return new C8472q((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
