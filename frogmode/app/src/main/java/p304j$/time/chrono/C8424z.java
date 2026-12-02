package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.format.EnumC8433F;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.chrono.z */
/* loaded from: classes2.dex */
public final class C8424z extends AbstractC8399a implements Serializable {

    /* renamed from: c */
    public static final C8424z f36158c = new C8424z();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: n */
    public final String mo14221n() {
        return "Minguo";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: R */
    public final InterfaceC8410l mo14218R(int i8) {
        if (i8 == 0) {
            return EnumC8392C.BEFORE_ROC;
        }
        if (i8 == 1) {
            return EnumC8392C.ROC;
        }
        throw new C8388b("Invalid era: " + i8);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: v */
    public final String mo14224v() {
        return "roc";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: H */
    public final ChronoLocalDate mo14212H(int i8, int i9, int i10) {
        return new C8391B(LocalDate.m14100of(i8 + 1911, i9, i10));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: y */
    public final ChronoLocalDate mo14225y(int i8, int i9) {
        return new C8391B(LocalDate.m14098d0(i8 + 1911, i9));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: m */
    public final ChronoLocalDate mo14220m(long j8) {
        return new C8391B(LocalDate.m14097c0(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: q */
    public final ChronoLocalDate mo14222q() {
        return new C8391B(LocalDate.m14095U(LocalDate.m14096b0(AbstractC8385a.m14039Y())));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: r */
    public final ChronoLocalDate mo14223r(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C8391B) {
            return (C8391B) temporalAccessor;
        }
        return new C8391B(LocalDate.m14095U(temporalAccessor));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: Q */
    public final boolean mo14217Q(long j8) {
        return C8416r.f36142c.mo14217Q(j8 + 1911);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: h */
    public final int mo14219h(InterfaceC8410l interfaceC8410l, int i8) {
        if (interfaceC8410l instanceof EnumC8392C) {
            return interfaceC8410l == EnumC8392C.ROC ? i8 : 1 - i8;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: O */
    public final List mo14216O() {
        return AbstractC8385a.m14031Q(EnumC8392C.values());
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: L */
    public final C8494s mo14214L(EnumC8476a enumC8476a) {
        int i8 = AbstractC8423y.f36157a[enumC8476a.ordinal()];
        if (i8 == 1) {
            C8494s c8494s = EnumC8476a.PROLEPTIC_MONTH.f36315b;
            return C8494s.m14366f(c8494s.f36339a - 22932, c8494s.f36342d - 22932);
        }
        if (i8 == 2) {
            C8494s c8494s2 = EnumC8476a.YEAR.f36315b;
            return C8494s.m14367g(1L, c8494s2.f36342d - 1911, (-c8494s2.f36339a) + 1912);
        }
        if (i8 != 3) {
            return enumC8476a.f36315b;
        }
        C8494s c8494s3 = EnumC8476a.YEAR.f36315b;
        return C8494s.m14366f(c8494s3.f36339a - 1911, c8494s3.f36342d - 1911);
    }

    @Override // p304j$.time.chrono.AbstractC8399a, p304j$.time.chrono.InterfaceC8409k
    /* renamed from: K */
    public final ChronoLocalDate mo14213K(Map map, EnumC8433F enumC8433F) {
        return (C8391B) super.mo14213K(map, enumC8433F);
    }

    private C8424z() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: M */
    public final ChronoZonedDateTime mo14215M(Instant instant, ZoneId zoneId) {
        return C8408j.m14247T(this, instant, zoneId);
    }

    public Object writeReplace() {
        return new C8393D((byte) 1, this);
    }
}
