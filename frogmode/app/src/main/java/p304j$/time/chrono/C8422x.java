package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.LocalDate;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.Temporal;

/* renamed from: j$.time.chrono.x */
/* loaded from: classes2.dex */
public final class C8422x implements InterfaceC8410l, Serializable {

    /* renamed from: d */
    public static final C8422x f36152d;

    /* renamed from: e */
    public static final C8422x[] f36153e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* renamed from: a */
    public final transient int f36154a;

    /* renamed from: b */
    public final transient LocalDate f36155b;

    /* renamed from: c */
    public final transient String f36156c;

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final /* synthetic */ boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14058s(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final /* synthetic */ int mo14079q(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14053n(this, (EnumC8476a) interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final /* synthetic */ Object mo14081w(C8426e c8426e) {
        return AbstractC8385a.m14063x(this, c8426e);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final /* synthetic */ long mo14082x(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14055p(this, interfaceC8490o);
    }

    static {
        C8422x c8422x = new C8422x(-1, LocalDate.m14100of(1868, 1, 1), "Meiji");
        f36152d = c8422x;
        f36153e = new C8422x[]{c8422x, new C8422x(0, LocalDate.m14100of(1912, 7, 30), "Taisho"), new C8422x(1, LocalDate.m14100of(1926, 12, 25), "Showa"), new C8422x(2, LocalDate.m14100of(1989, 1, 8), "Heisei"), new C8422x(3, LocalDate.m14100of(2019, 5, 1), "Reiwa")};
    }

    /* renamed from: m */
    public final C8422x m14267m() {
        if (this == f36153e[r0.length - 1]) {
            return null;
        }
        return m14266n(this.f36154a + 1);
    }

    public C8422x(int i8, LocalDate localDate, String str) {
        this.f36154a = i8;
        this.f36155b = localDate;
        this.f36156c = str;
    }

    /* renamed from: n */
    public static C8422x m14266n(int i8) {
        int i9 = i8 + 1;
        if (i9 >= 0) {
            C8422x[] c8422xArr = f36153e;
            if (i9 < c8422xArr.length) {
                return c8422xArr[i9];
            }
        }
        throw new C8388b("Invalid era: " + i8);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(getValue(), EnumC8476a.ERA);
    }

    /* renamed from: h */
    public static C8422x m14265h(LocalDate localDate) {
        if (localDate.isBefore(C8421w.f36148d)) {
            throw new C8388b("JapaneseDate before Meiji 6 are not supported");
        }
        C8422x[] c8422xArr = f36153e;
        for (int length = c8422xArr.length - 1; length >= 0; length--) {
            C8422x c8422x = c8422xArr[length];
            if (localDate.compareTo((ChronoLocalDate) c8422x.f36155b) >= 0) {
                return c8422x;
            }
        }
        return null;
    }

    @Override // p304j$.time.chrono.InterfaceC8410l
    public final int getValue() {
        return this.f36154a;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        EnumC8476a enumC8476a = EnumC8476a.ERA;
        if (interfaceC8490o != enumC8476a) {
            return AbstractC8491p.m14364d(this, interfaceC8490o);
        }
        return C8419u.f36146c.mo14214L(enumC8476a);
    }

    public final String toString() {
        return this.f36156c;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C8393D((byte) 5, this);
    }
}
