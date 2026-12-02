package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import p304j$.time.AbstractC8389c;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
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

/* renamed from: j$.time.chrono.w */
/* loaded from: classes2.dex */
public final class C8421w extends AbstractC8401c {

    /* renamed from: d */
    public static final LocalDate f36148d = LocalDate.m14100of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* renamed from: a */
    public final transient LocalDate f36149a;

    /* renamed from: b */
    public final transient C8422x f36150b;

    /* renamed from: c */
    public final transient int f36151c;

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: z */
    public final InterfaceC8402d mo14121z(LocalTime localTime) {
        return new C8404f(this, localTime);
    }

    public C8421w(LocalDate localDate) {
        if (localDate.isBefore(f36148d)) {
            throw new C8388b("JapaneseDate before Meiji 6 is not supported");
        }
        C8422x m14265h = C8422x.m14265h(localDate);
        this.f36150b = m14265h;
        this.f36151c = (localDate.getYear() - m14265h.f36155b.getYear()) + 1;
        this.f36149a = localDate;
    }

    public C8421w(C8422x c8422x, int i8, LocalDate localDate) {
        if (localDate.isBefore(f36148d)) {
            throw new C8388b("JapaneseDate before Meiji 6 is not supported");
        }
        this.f36150b = c8422x;
        this.f36151c = i8;
        this.f36149a = localDate;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC8409k mo14112a() {
        return C8419u.f36146c;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        C8419u.f36146c.getClass();
        return this.f36149a.hashCode() ^ (-688086063);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC8410l mo14101E() {
        return this.f36150b;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo14105P() {
        int mo14105P;
        C8422x c8422x = this.f36150b;
        C8422x m14267m = c8422x.m14267m();
        LocalDate localDate = this.f36149a;
        if (m14267m != null) {
            LocalDate localDate2 = m14267m.f36155b;
            if (localDate2.getYear() == localDate.getYear()) {
                mo14105P = localDate2.m14108W() - 1;
                return this.f36151c != 1 ? mo14105P - (c8422x.f36155b.m14108W() - 1) : mo14105P;
            }
        }
        mo14105P = localDate.mo14105P();
        if (this.f36151c != 1) {
        }
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate, p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_MONTH || interfaceC8490o == EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_YEAR || interfaceC8490o == EnumC8476a.ALIGNED_WEEK_OF_MONTH || interfaceC8490o == EnumC8476a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (interfaceC8490o instanceof EnumC8476a) {
            return ((EnumC8476a) interfaceC8490o).mo14348D();
        }
        return interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14356x(this);
        }
        if (!mo14078g(interfaceC8490o)) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        int i8 = AbstractC8420v.f36147a[enumC8476a.ordinal()];
        if (i8 == 1) {
            return C8494s.m14366f(1L, this.f36149a.m14110Y());
        }
        if (i8 == 2) {
            return C8494s.m14366f(1L, mo14105P());
        }
        if (i8 != 3) {
            return C8419u.f36146c.mo14214L(enumC8476a);
        }
        C8422x c8422x = this.f36150b;
        int year = c8422x.f36155b.getYear();
        return c8422x.m14267m() != null ? C8494s.m14366f(1L, (r6.f36155b.getYear() - year) + 1) : C8494s.m14366f(1L, 999999999 - year);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14352q(this);
        }
        int i8 = AbstractC8420v.f36147a[((EnumC8476a) interfaceC8490o).ordinal()];
        int i9 = this.f36151c;
        C8422x c8422x = this.f36150b;
        LocalDate localDate = this.f36149a;
        switch (i8) {
            case 2:
                return i9 == 1 ? (localDate.m14108W() - c8422x.f36155b.m14108W()) + 1 : localDate.m14108W();
            case 3:
                return i9;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
            case 8:
                return c8422x.f36154a;
            default:
                return localDate.mo14082x(interfaceC8490o);
        }
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final C8421w mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
            if (mo14082x(enumC8476a) == j8) {
                return this;
            }
            int[] iArr = AbstractC8420v.f36147a;
            int i8 = iArr[enumC8476a.ordinal()];
            LocalDate localDate = this.f36149a;
            if (i8 == 3 || i8 == 8 || i8 == 9) {
                C8419u c8419u = C8419u.f36146c;
                int m14368a = c8419u.mo14214L(enumC8476a).m14368a(j8, enumC8476a);
                int i9 = iArr[enumC8476a.ordinal()];
                if (i9 == 3) {
                    return m14264a0(localDate.m14119k0(c8419u.mo14219h(this.f36150b, m14368a)));
                }
                if (i9 == 8) {
                    return m14264a0(localDate.m14119k0(c8419u.mo14219h(C8422x.m14266n(m14368a), this.f36151c)));
                }
                if (i9 == 9) {
                    return m14264a0(localDate.m14119k0(m14368a));
                }
            }
            return m14264a0(localDate.mo14089d(j8, interfaceC8490o));
        }
        return (C8421w) super.mo14089d(j8, interfaceC8490o);
    }

    /* renamed from: Z */
    public final C8421w m14263Z(C8426e c8426e) {
        return (C8421w) super.mo14093s(c8426e);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: l */
    public final ChronoLocalDate mo14093s(InterfaceC8487l interfaceC8487l) {
        return (C8421w) super.mo14093s(interfaceC8487l);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        return (C8421w) super.mo14093s(localDate);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: I */
    public final ChronoLocalDate mo14102I(InterfaceC8489n interfaceC8489n) {
        return (C8421w) super.mo14102I(interfaceC8489n);
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: W */
    public final ChronoLocalDate mo14208W(long j8) {
        return m14264a0(this.f36149a.m14116g0(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: V */
    public final ChronoLocalDate mo14207V(long j8) {
        return m14264a0(this.f36149a.m14115f0(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: U */
    public final ChronoLocalDate mo14206U(long j8) {
        return m14264a0(this.f36149a.plusDays(j8));
    }

    /* renamed from: X */
    public final C8421w m14261X(long j8, ChronoUnit chronoUnit) {
        return (C8421w) super.mo14090e(j8, (InterfaceC8492q) chronoUnit);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate, p304j$.time.temporal.Temporal
    /* renamed from: e */
    public final ChronoLocalDate mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8421w) super.mo14090e(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: e */
    public final Temporal mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8421w) super.mo14090e(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: N */
    public final ChronoLocalDate mo14092o(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8421w) super.mo14092o(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return (C8421w) super.mo14092o(j8, chronoUnit);
    }

    /* renamed from: a0 */
    public final C8421w m14264a0(LocalDate localDate) {
        return localDate.equals(this.f36149a) ? this : new C8421w(localDate);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f36149a.toEpochDay();
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8421w) {
            return this.f36149a.equals(((C8421w) obj).f36149a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C8393D((byte) 4, this);
    }
}
