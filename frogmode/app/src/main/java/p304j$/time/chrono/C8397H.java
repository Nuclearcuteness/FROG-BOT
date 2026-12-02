package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.AbstractC8389c;
import p304j$.time.LocalDate;
import p304j$.time.LocalTime;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8489n;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.util.Objects;

/* renamed from: j$.time.chrono.H */
/* loaded from: classes2.dex */
public final class C8397H extends AbstractC8401c {
    private static final long serialVersionUID = -8722293800195731463L;

    /* renamed from: a */
    public final transient LocalDate f36105a;

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: z */
    public final InterfaceC8402d mo14121z(LocalTime localTime) {
        return new C8404f(this, localTime);
    }

    public C8397H(LocalDate localDate) {
        Objects.m14410a(localDate, "isoDate");
        this.f36105a = localDate;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC8409k mo14112a() {
        return C8395F.f36103c;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        C8395F.f36103c.getClass();
        return this.f36105a.hashCode() ^ 146118545;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC8410l mo14101E() {
        return m14226X() >= 1 ? EnumC8398I.f36106BE : EnumC8398I.BEFORE_BE;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14356x(this);
        }
        if (!AbstractC8385a.m14057r(this, interfaceC8490o)) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        int i8 = AbstractC8396G.f36104a[enumC8476a.ordinal()];
        if (i8 == 1 || i8 == 2 || i8 == 3) {
            return this.f36105a.mo14080t(interfaceC8490o);
        }
        if (i8 != 4) {
            return C8395F.f36103c.mo14214L(enumC8476a);
        }
        C8494s c8494s = EnumC8476a.YEAR.f36315b;
        return C8494s.m14366f(1L, m14226X() <= 0 ? (-(c8494s.f36339a + 543)) + 1 : 543 + c8494s.f36342d);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            int i8 = AbstractC8396G.f36104a[((EnumC8476a) interfaceC8490o).ordinal()];
            if (i8 == 4) {
                int m14226X = m14226X();
                if (m14226X < 1) {
                    m14226X = 1 - m14226X;
                }
                return m14226X;
            }
            LocalDate localDate = this.f36105a;
            if (i8 == 5) {
                return ((m14226X() * 12) + localDate.getMonthValue()) - 1;
            }
            if (i8 == 6) {
                return m14226X();
            }
            if (i8 != 7) {
                return localDate.mo14082x(interfaceC8490o);
            }
            return m14226X() < 1 ? 0 : 1;
        }
        return interfaceC8490o.mo14352q(this);
    }

    /* renamed from: X */
    public final int m14226X() {
        return this.f36105a.getYear() + 543;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r2 != 7) goto L20;
     */
    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C8397H mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
            if (mo14082x(enumC8476a) == j8) {
                return this;
            }
            int[] iArr = AbstractC8396G.f36104a;
            int i8 = iArr[enumC8476a.ordinal()];
            LocalDate localDate = this.f36105a;
            if (i8 != 4) {
                if (i8 == 5) {
                    C8395F.f36103c.mo14214L(enumC8476a).m14369b(j8, enumC8476a);
                    return m14228Z(localDate.m14115f0(j8 - (((m14226X() * 12) + localDate.getMonthValue()) - 1)));
                }
                if (i8 != 6) {
                }
            }
            int m14368a = C8395F.f36103c.mo14214L(enumC8476a).m14368a(j8, enumC8476a);
            int i9 = iArr[enumC8476a.ordinal()];
            if (i9 == 4) {
                if (m14226X() < 1) {
                    m14368a = 1 - m14368a;
                }
                return m14228Z(localDate.m14119k0(m14368a - 543));
            }
            if (i9 == 6) {
                return m14228Z(localDate.m14119k0(m14368a - 543));
            }
            if (i9 == 7) {
                return m14228Z(localDate.m14119k0((-542) - m14226X()));
            }
            return m14228Z(localDate.mo14089d(j8, interfaceC8490o));
        }
        return (C8397H) super.mo14089d(j8, interfaceC8490o);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: l */
    public final ChronoLocalDate mo14093s(InterfaceC8487l interfaceC8487l) {
        return (C8397H) super.mo14093s(interfaceC8487l);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        return (C8397H) super.mo14093s(localDate);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: I */
    public final ChronoLocalDate mo14102I(InterfaceC8489n interfaceC8489n) {
        return (C8397H) super.mo14102I(interfaceC8489n);
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: W */
    public final ChronoLocalDate mo14208W(long j8) {
        return m14228Z(this.f36105a.m14116g0(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: V */
    public final ChronoLocalDate mo14207V(long j8) {
        return m14228Z(this.f36105a.m14115f0(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: U */
    public final ChronoLocalDate mo14206U(long j8) {
        return m14228Z(this.f36105a.plusDays(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate, p304j$.time.temporal.Temporal
    /* renamed from: e */
    public final ChronoLocalDate mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8397H) super.mo14090e(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: e */
    public final Temporal mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8397H) super.mo14090e(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: N */
    public final ChronoLocalDate mo14092o(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8397H) super.mo14092o(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return (C8397H) super.mo14092o(j8, chronoUnit);
    }

    /* renamed from: Z */
    public final C8397H m14228Z(LocalDate localDate) {
        return localDate.equals(this.f36105a) ? this : new C8397H(localDate);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f36105a.toEpochDay();
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8397H) {
            return this.f36105a.equals(((C8397H) obj).f36105a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C8393D((byte) 8, this);
    }
}
