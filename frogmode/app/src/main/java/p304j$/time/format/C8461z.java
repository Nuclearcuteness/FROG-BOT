package p304j$.time.format;

import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.Instant;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.time.zone.C8502f;
import p304j$.time.zone.C8503g;
import p304j$.util.Objects;

/* renamed from: j$.time.format.z */
/* loaded from: classes2.dex */
public final class C8461z {

    /* renamed from: a */
    public final TemporalAccessor f36272a;

    /* renamed from: b */
    public final DateTimeFormatter f36273b;

    /* renamed from: c */
    public int f36274c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /* JADX WARN: Type inference failed for: r2v2, types: [j$.time.chrono.k, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8461z(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        ZoneId zoneId;
        C8502f mo14179T;
        C8416r c8416r = dateTimeFormatter.f36179e;
        ZoneId zoneId2 = dateTimeFormatter.f36180f;
        if (c8416r != null || zoneId2 != null) {
            ?? r22 = (InterfaceC8409k) temporalAccessor.mo14081w(AbstractC8491p.f36333b);
            ZoneId zoneId3 = (ZoneId) temporalAccessor.mo14081w(AbstractC8491p.f36332a);
            ChronoLocalDate chronoLocalDate = null;
            c8416r = Objects.equals(c8416r, r22) ? null : c8416r;
            zoneId2 = Objects.equals(zoneId2, zoneId3) ? null : zoneId2;
            if (c8416r != null || zoneId2 != null) {
                C8416r c8416r2 = c8416r != null ? c8416r : r22;
                if (zoneId2 != null) {
                    if (temporalAccessor.mo14078g(EnumC8476a.INSTANT_SECONDS)) {
                        C8416r c8416r3 = C8416r.f36142c;
                        if (c8416r2 == null) {
                            Objects.m14410a(c8416r3, "defaultObj");
                            c8416r2 = c8416r3;
                        }
                        temporalAccessor = c8416r2.mo14215M(Instant.m14084T(temporalAccessor), zoneId2);
                    } else {
                        try {
                            mo14179T = zoneId2.mo14179T();
                        } catch (C8503g unused) {
                        }
                        if (mo14179T.m14395h()) {
                            zoneId = mo14179T.m14391d(Instant.f36055c);
                            if (zoneId instanceof ZoneOffset) {
                                EnumC8476a enumC8476a = EnumC8476a.OFFSET_SECONDS;
                                if (temporalAccessor.mo14078g(enumC8476a) && temporalAccessor.mo14079q(enumC8476a) != zoneId2.mo14179T().m14391d(Instant.f36055c).f36090b) {
                                    throw new C8388b("Unable to apply override zone '" + zoneId2 + "' because the temporal object being formatted has a different offset but does not represent an instant: " + temporalAccessor);
                                }
                            }
                        }
                        zoneId = zoneId2;
                        if (zoneId instanceof ZoneOffset) {
                        }
                    }
                }
                zoneId3 = zoneId2 != null ? zoneId2 : zoneId3;
                if (c8416r != null) {
                    if (temporalAccessor.mo14078g(EnumC8476a.EPOCH_DAY)) {
                        chronoLocalDate = c8416r2.mo14223r(temporalAccessor);
                    } else if (c8416r != C8416r.f36142c || r22 != 0) {
                        for (EnumC8476a enumC8476a2 : EnumC8476a.values()) {
                            if (enumC8476a2.mo14348D() && temporalAccessor.mo14078g(enumC8476a2)) {
                                throw new C8388b("Unable to apply override chronology '" + c8416r + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new C8460y(chronoLocalDate, temporalAccessor, c8416r2, zoneId3);
            }
        }
        this.f36272a = temporalAccessor;
        this.f36273b = dateTimeFormatter;
    }

    /* renamed from: b */
    public final Object m14338b(C8426e c8426e) {
        TemporalAccessor temporalAccessor = this.f36272a;
        Object mo14081w = temporalAccessor.mo14081w(c8426e);
        if (mo14081w != null || this.f36274c != 0) {
            return mo14081w;
        }
        throw new C8388b("Unable to extract " + c8426e + " from temporal " + temporalAccessor);
    }

    /* renamed from: a */
    public final Long m14337a(InterfaceC8490o interfaceC8490o) {
        int i8 = this.f36274c;
        TemporalAccessor temporalAccessor = this.f36272a;
        if (i8 <= 0 || temporalAccessor.mo14078g(interfaceC8490o)) {
            return Long.valueOf(temporalAccessor.mo14082x(interfaceC8490o));
        }
        return null;
    }

    public final String toString() {
        return this.f36272a.toString();
    }
}
