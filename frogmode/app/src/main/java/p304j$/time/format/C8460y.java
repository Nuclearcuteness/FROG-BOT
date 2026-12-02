package p304j$.time.format;

import p304j$.time.C8426e;
import p304j$.time.ZoneId;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.format.y */
/* loaded from: classes2.dex */
public final class C8460y implements TemporalAccessor {

    /* renamed from: a */
    public final /* synthetic */ ChronoLocalDate f36268a;

    /* renamed from: b */
    public final /* synthetic */ TemporalAccessor f36269b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC8409k f36270c;

    /* renamed from: d */
    public final /* synthetic */ ZoneId f36271d;

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final /* synthetic */ int mo14079q(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    public C8460y(ChronoLocalDate chronoLocalDate, TemporalAccessor temporalAccessor, InterfaceC8409k interfaceC8409k, ZoneId zoneId) {
        this.f36268a = chronoLocalDate;
        this.f36269b = temporalAccessor;
        this.f36270c = interfaceC8409k;
        this.f36271d = zoneId;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        ChronoLocalDate chronoLocalDate = this.f36268a;
        if (chronoLocalDate != null && interfaceC8490o.mo14348D()) {
            return chronoLocalDate.mo14078g(interfaceC8490o);
        }
        return this.f36269b.mo14078g(interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        ChronoLocalDate chronoLocalDate = this.f36268a;
        if (chronoLocalDate != null && interfaceC8490o.mo14348D()) {
            return chronoLocalDate.mo14080t(interfaceC8490o);
        }
        return this.f36269b.mo14080t(interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        ChronoLocalDate chronoLocalDate = this.f36268a;
        if (chronoLocalDate != null && interfaceC8490o.mo14348D()) {
            return chronoLocalDate.mo14082x(interfaceC8490o);
        }
        return this.f36269b.mo14082x(interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36333b) {
            return this.f36270c;
        }
        if (c8426e == AbstractC8491p.f36332a) {
            return this.f36271d;
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return this.f36269b.mo14081w(c8426e);
        }
        return c8426e.m14269i(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        InterfaceC8409k interfaceC8409k = this.f36270c;
        if (interfaceC8409k != null) {
            str = " with chronology " + interfaceC8409k;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f36271d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f36269b + str + str2;
    }
}
