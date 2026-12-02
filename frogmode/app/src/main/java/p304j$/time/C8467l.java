package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.C8416r;
import p304j$.time.format.C8457v;
import p304j$.time.format.EnumC8433F;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.l */
/* loaded from: classes2.dex */
public final class C8467l implements TemporalAccessor, InterfaceC8487l, Comparable, Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f36282c = 0;
    private static final long serialVersionUID = -939150713474957432L;

    /* renamed from: a */
    public final int f36283a;

    /* renamed from: b */
    public final int f36284b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8467l c8467l = (C8467l) obj;
        int i8 = this.f36283a - c8467l.f36283a;
        return i8 == 0 ? this.f36284b - c8467l.f36284b : i8;
    }

    static {
        C8457v c8457v = new C8457v();
        c8457v.m14315e("--");
        c8457v.m14323m(EnumC8476a.MONTH_OF_YEAR, 2);
        c8457v.m14314d('-');
        c8457v.m14323m(EnumC8476a.DAY_OF_MONTH, 2);
        c8457v.m14328r(Locale.getDefault(), EnumC8433F.SMART, null);
    }

    public C8467l(int i8, int i9) {
        this.f36283a = i8;
        this.f36284b = i9;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.MONTH_OF_YEAR || interfaceC8490o == EnumC8476a.DAY_OF_MONTH : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.MONTH_OF_YEAR) {
            return interfaceC8490o.mo14351o();
        }
        if (interfaceC8490o != EnumC8476a.DAY_OF_MONTH) {
            return AbstractC8491p.m14364d(this, interfaceC8490o);
        }
        Month m14156V = Month.m14156V(this.f36283a);
        m14156V.getClass();
        int i8 = AbstractC8465j.f36280a[m14156V.ordinal()];
        return C8494s.m14367g(1L, i8 != 1 ? (i8 == 2 || i8 == 3 || i8 == 4 || i8 == 5) ? 30 : 31 : 28, Month.m14156V(r8).m14159U());
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        return mo14080t(interfaceC8490o).m14368a(mo14082x(interfaceC8490o), interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        int i8;
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14352q(this);
        }
        int i9 = AbstractC8466k.f36281a[((EnumC8476a) interfaceC8490o).ordinal()];
        if (i9 == 1) {
            i8 = this.f36284b;
        } else {
            if (i9 != 2) {
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
            }
            i8 = this.f36283a;
        }
        return i8;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36333b) {
            return C8416r.f36142c;
        }
        return AbstractC8491p.m14363c(this, c8426e);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        if (!AbstractC8385a.m14027M(temporal).equals(C8416r.f36142c)) {
            throw new C8388b("Adjustment only supported on ISO date-time");
        }
        Temporal mo14089d = temporal.mo14089d(this.f36283a, EnumC8476a.MONTH_OF_YEAR);
        EnumC8476a enumC8476a = EnumC8476a.DAY_OF_MONTH;
        return mo14089d.mo14089d(Math.min(mo14089d.mo14080t(enumC8476a).f36342d, this.f36284b), enumC8476a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8467l) {
            C8467l c8467l = (C8467l) obj;
            if (this.f36283a == c8467l.f36283a && this.f36284b == c8467l.f36284b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f36283a << 6) + this.f36284b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(10);
        sb.append("--");
        int i8 = this.f36283a;
        sb.append(i8 < 10 ? "0" : "");
        sb.append(i8);
        int i9 = this.f36284b;
        sb.append(i9 < 10 ? "-0" : "-");
        sb.append(i9);
        return sb.toString();
    }

    private Object writeReplace() {
        return new C8472q((byte) 13, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
