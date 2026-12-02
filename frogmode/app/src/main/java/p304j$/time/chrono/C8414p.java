package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import org.chromium.net.UrlRequest;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.AbstractC8389c;
import p304j$.time.C8388b;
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

/* renamed from: j$.time.chrono.p */
/* loaded from: classes2.dex */
public final class C8414p extends AbstractC8401c {
    private static final long serialVersionUID = -5207853542612002020L;

    /* renamed from: a */
    public final transient C8412n f36136a;

    /* renamed from: b */
    public final transient int f36137b;

    /* renamed from: c */
    public final transient int f36138c;

    /* renamed from: d */
    public final transient int f36139d;

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: z */
    public final InterfaceC8402d mo14121z(LocalTime localTime) {
        return new C8404f(this, localTime);
    }

    public C8414p(C8412n c8412n, int i8, int i9, int i10) {
        c8412n.m14253V(i8, i9, i10);
        this.f36136a = c8412n;
        this.f36137b = i8;
        this.f36138c = i9;
        this.f36139d = i10;
    }

    public C8414p(C8412n c8412n, long j8) {
        int i8 = (int) j8;
        c8412n.m14250S();
        if (i8 < c8412n.f36128e || i8 >= c8412n.f36129f) {
            throw new C8388b("Hijrah date out of range");
        }
        int binarySearch = Arrays.binarySearch(c8412n.f36127d, i8);
        binarySearch = binarySearch < 0 ? (-binarySearch) - 2 : binarySearch;
        int[] iArr = {c8412n.m14252U(binarySearch), ((c8412n.f36130g + binarySearch) % 12) + 1, (i8 - c8412n.f36127d[binarySearch]) + 1};
        this.f36136a = c8412n;
        this.f36137b = iArr[0];
        this.f36138c = iArr[1];
        this.f36139d = iArr[2];
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC8409k mo14112a() {
        return this.f36136a;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC8410l mo14101E() {
        return EnumC8415q.f36140AH;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        this.f36136a.getClass();
        int i8 = this.f36137b;
        return (((i8 << 11) + (this.f36138c << 6)) + this.f36139d) ^ ((i8 & (-2048)) ^ 2100100019);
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
        int i8 = AbstractC8413o.f36135a[enumC8476a.ordinal()];
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? this.f36136a.mo14214L(enumC8476a) : C8494s.m14366f(1L, 5L) : C8494s.m14366f(1L, mo14105P()) : C8494s.m14366f(1L, r2.m14254W(this.f36137b, this.f36138c));
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14352q(this);
        }
        int i8 = AbstractC8413o.f36135a[((EnumC8476a) interfaceC8490o).ordinal()];
        int i9 = this.f36138c;
        int i10 = this.f36139d;
        int i11 = this.f36137b;
        switch (i8) {
            case 1:
                return i10;
            case 2:
                return m14256X();
            case 3:
                return ((i10 - 1) / 7) + 1;
            case 4:
                return ((int) AbstractC8385a.m14033S(toEpochDay() + 3, 7)) + 1;
            case 5:
                return ((i10 - 1) % 7) + 1;
            case 6:
                return ((m14256X() - 1) % 7) + 1;
            case 7:
                return toEpochDay();
            case 8:
                return ((m14256X() - 1) / 7) + 1;
            case 9:
                return i9;
            case 10:
                return ((i11 * 12) + i9) - 1;
            case 11:
                return i11;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return i11;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return i11 <= 1 ? 0 : 1;
            default:
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C8414p mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return (C8414p) super.mo14089d(j8, interfaceC8490o);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        C8412n c8412n = this.f36136a;
        c8412n.mo14214L(enumC8476a).m14369b(j8, enumC8476a);
        int i8 = (int) j8;
        int i9 = AbstractC8413o.f36135a[enumC8476a.ordinal()];
        int i10 = this.f36139d;
        int i11 = this.f36138c;
        int i12 = this.f36137b;
        switch (i9) {
            case 1:
                return m14259a0(i12, i11, i8);
            case 2:
                return mo14206U(Math.min(i8, mo14105P()) - m14256X());
            case 3:
                return mo14206U((j8 - mo14082x(EnumC8476a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return mo14206U(j8 - (((int) AbstractC8385a.m14033S(toEpochDay() + 3, 7)) + 1));
            case 5:
                return mo14206U(j8 - mo14082x(EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return mo14206U(j8 - mo14082x(EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new C8414p(c8412n, j8);
            case 8:
                return mo14206U((j8 - mo14082x(EnumC8476a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return m14259a0(i12, i8, i10);
            case 10:
                return mo14207V(j8 - (((i12 * 12) + i11) - 1));
            case 11:
                if (i12 < 1) {
                    i8 = 1 - i8;
                }
                return m14259a0(i8, i11, i10);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return m14259a0(i8, i11, i10);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return m14259a0(1 - i12, i11, i10);
            default:
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
    }

    /* renamed from: a0 */
    public final C8414p m14259a0(int i8, int i9, int i10) {
        C8412n c8412n = this.f36136a;
        int m14254W = c8412n.m14254W(i8, i9);
        if (i10 > m14254W) {
            i10 = m14254W;
        }
        return new C8414p(c8412n, i8, i9, i10);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: l */
    public final ChronoLocalDate mo14093s(InterfaceC8487l interfaceC8487l) {
        return (C8414p) super.mo14093s(interfaceC8487l);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        return (C8414p) super.mo14093s(localDate);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: I */
    public final ChronoLocalDate mo14102I(InterfaceC8489n interfaceC8489n) {
        return (C8414p) super.mo14102I(interfaceC8489n);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f36136a.m14253V(this.f36137b, this.f36138c, this.f36139d);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: J */
    public final boolean mo14103J() {
        return this.f36136a.mo14217Q(this.f36137b);
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: W */
    public final ChronoLocalDate mo14208W(long j8) {
        if (j8 == 0) {
            return this;
        }
        long j9 = this.f36137b + ((int) j8);
        int i8 = (int) j9;
        if (j9 == i8) {
            return m14259a0(i8, this.f36138c, this.f36139d);
        }
        throw new ArithmeticException();
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final C8414p mo14207V(long j8) {
        if (j8 == 0) {
            return this;
        }
        long j9 = (this.f36137b * 12) + (this.f36138c - 1) + j8;
        long m14034T = AbstractC8385a.m14034T(j9, 12L);
        C8412n c8412n = this.f36136a;
        if (m14034T >= c8412n.m14252U(0) && m14034T <= c8412n.m14252U(c8412n.f36127d.length - 1) - 1) {
            return m14259a0((int) m14034T, ((int) AbstractC8385a.m14033S(j9, 12L)) + 1, this.f36139d);
        }
        throw new C8388b("Invalid Hijrah year: " + m14034T);
    }

    @Override // p304j$.time.chrono.AbstractC8401c
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final C8414p mo14206U(long j8) {
        return new C8414p(this.f36136a, toEpochDay() + j8);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate, p304j$.time.temporal.Temporal
    /* renamed from: e */
    public final ChronoLocalDate mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8414p) super.mo14090e(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: e */
    public final Temporal mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8414p) super.mo14090e(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: N */
    public final ChronoLocalDate mo14092o(long j8, InterfaceC8492q interfaceC8492q) {
        return (C8414p) super.mo14092o(j8, interfaceC8492q);
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return (C8414p) super.mo14092o(j8, chronoUnit);
    }

    /* renamed from: X */
    public final int m14256X() {
        return this.f36136a.m14255Y(this.f36137b, this.f36138c - 1) + this.f36139d;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8414p) {
            C8414p c8414p = (C8414p) obj;
            if (this.f36137b == c8414p.f36137b && this.f36138c == c8414p.f36138c && this.f36139d == c8414p.f36139d && this.f36136a.equals(c8414p.f36136a)) {
                return true;
            }
        }
        return false;
    }

    @Override // p304j$.time.chrono.AbstractC8401c, p304j$.time.chrono.ChronoLocalDate
    /* renamed from: P */
    public final int mo14105P() {
        return this.f36136a.m14255Y(this.f36137b, 12);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C8393D((byte) 6, this);
    }
}
