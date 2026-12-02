package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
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

/* renamed from: j$.time.chrono.F */
/* loaded from: classes2.dex */
public final class C8395F extends AbstractC8399a implements Serializable {

    /* renamed from: c */
    public static final C8395F f36103c = new C8395F();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        hashMap.put("en", new String[]{"BB", "BE"});
        hashMap.put("th", new String[]{"BB", "BE"});
        hashMap2.put("en", new String[]{"B.B.", "B.E."});
        hashMap2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        hashMap3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        hashMap3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: R */
    public final InterfaceC8410l mo14218R(int i8) {
        if (i8 == 0) {
            return EnumC8398I.BEFORE_BE;
        }
        if (i8 == 1) {
            return EnumC8398I.f36106BE;
        }
        throw new C8388b("Invalid era: " + i8);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: n */
    public final String mo14221n() {
        return "ThaiBuddhist";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: v */
    public final String mo14224v() {
        return "buddhist";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: H */
    public final ChronoLocalDate mo14212H(int i8, int i9, int i10) {
        return new C8397H(LocalDate.m14100of(i8 - 543, i9, i10));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: y */
    public final ChronoLocalDate mo14225y(int i8, int i9) {
        return new C8397H(LocalDate.m14098d0(i8 - 543, i9));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: m */
    public final ChronoLocalDate mo14220m(long j8) {
        return new C8397H(LocalDate.m14097c0(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: q */
    public final ChronoLocalDate mo14222q() {
        return new C8397H(LocalDate.m14095U(LocalDate.m14096b0(AbstractC8385a.m14039Y())));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: r */
    public final ChronoLocalDate mo14223r(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C8397H) {
            return (C8397H) temporalAccessor;
        }
        return new C8397H(LocalDate.m14095U(temporalAccessor));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: Q */
    public final boolean mo14217Q(long j8) {
        return C8416r.f36142c.mo14217Q(j8 - 543);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: h */
    public final int mo14219h(InterfaceC8410l interfaceC8410l, int i8) {
        if (interfaceC8410l instanceof EnumC8398I) {
            return interfaceC8410l == EnumC8398I.f36106BE ? i8 : 1 - i8;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    private C8395F() {
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: O */
    public final List mo14216O() {
        return AbstractC8385a.m14031Q(EnumC8398I.values());
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: L */
    public final C8494s mo14214L(EnumC8476a enumC8476a) {
        int i8 = AbstractC8394E.f36102a[enumC8476a.ordinal()];
        if (i8 == 1) {
            C8494s c8494s = EnumC8476a.PROLEPTIC_MONTH.f36315b;
            return C8494s.m14366f(c8494s.f36339a + 6516, c8494s.f36342d + 6516);
        }
        if (i8 == 2) {
            C8494s c8494s2 = EnumC8476a.YEAR.f36315b;
            return C8494s.m14367g(1L, (-(c8494s2.f36339a + 543)) + 1, c8494s2.f36342d + 543);
        }
        if (i8 != 3) {
            return enumC8476a.f36315b;
        }
        C8494s c8494s3 = EnumC8476a.YEAR.f36315b;
        return C8494s.m14366f(c8494s3.f36339a + 543, c8494s3.f36342d + 543);
    }

    @Override // p304j$.time.chrono.AbstractC8399a, p304j$.time.chrono.InterfaceC8409k
    /* renamed from: K */
    public final ChronoLocalDate mo14213K(Map map, EnumC8433F enumC8433F) {
        return (C8397H) super.mo14213K(map, enumC8433F);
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
