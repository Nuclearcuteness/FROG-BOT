package p304j$.time;

import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.time.zone.C8502f;
import p304j$.util.Objects;
import p304j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, InterfaceC8487l, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;

    /* renamed from: b */
    public final int f36090b;

    /* renamed from: c */
    public final transient String f36091c;

    /* renamed from: d */
    public static final ConcurrentHashMap f36086d = new ConcurrentHashMap(16, 0.75f, 4);

    /* renamed from: e */
    public static final ConcurrentHashMap f36087e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = m14185b0(0);

    /* renamed from: f */
    public static final ZoneOffset f36088f = m14185b0(-64800);

    /* renamed from: g */
    public static final ZoneOffset f36089g = m14185b0(64800);

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.f36090b - this.f36090b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZoneOffset m14183Z(String str) {
        int m14186c0;
        int i8;
        int i9;
        char charAt;
        Objects.m14410a(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) f36087e.get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length == 2) {
            str = str.charAt(0) + "0" + str.charAt(1);
        } else if (length != 3) {
            if (length == 5) {
                m14186c0 = m14186c0(str, 1, false);
                i8 = m14186c0(str, 3, false);
            } else if (length == 6) {
                m14186c0 = m14186c0(str, 1, false);
                i8 = m14186c0(str, 4, true);
            } else {
                if (length == 7) {
                    m14186c0 = m14186c0(str, 1, false);
                    i8 = m14186c0(str, 3, false);
                    i9 = m14186c0(str, 5, false);
                } else if (length == 9) {
                    m14186c0 = m14186c0(str, 1, false);
                    i8 = m14186c0(str, 4, true);
                    i9 = m14186c0(str, 7, true);
                } else {
                    throw new C8388b("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                }
                charAt = str.charAt(0);
                if (charAt == '+' && charAt != '-') {
                    throw new C8388b("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
                }
                if (charAt == '-') {
                    return m14184a0(-m14186c0, -i8, -i9);
                }
                return m14184a0(m14186c0, i8, i9);
            }
            i9 = 0;
            charAt = str.charAt(0);
            if (charAt == '+') {
            }
            if (charAt == '-') {
            }
        }
        m14186c0 = m14186c0(str, 1, false);
        i8 = 0;
        i9 = 0;
        charAt = str.charAt(0);
        if (charAt == '+') {
        }
        if (charAt == '-') {
        }
    }

    @Override // p304j$.time.ZoneId
    /* renamed from: T */
    public final C8502f mo14179T() {
        return new C8502f(this);
    }

    /* renamed from: c0 */
    public static int m14186c0(String str, int i8, boolean z8) {
        if (z8 && str.charAt(i8 - 1) != ':') {
            throw new C8388b("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
        }
        char charAt = str.charAt(i8);
        char charAt2 = str.charAt(i8 + 1);
        if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
            return (charAt2 - '0') + ((charAt - '0') * 10);
        }
        throw new C8388b("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str));
    }

    /* renamed from: Y */
    public static ZoneOffset m14182Y(TemporalAccessor temporalAccessor) {
        Objects.m14410a(temporalAccessor, "temporal");
        ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.mo14081w(AbstractC8491p.f36335d);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        throw new C8388b("Unable to obtain ZoneOffset from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    /* renamed from: a0 */
    public static ZoneOffset m14184a0(int i8, int i9, int i10) {
        if (i8 < -18 || i8 > 18) {
            throw new C8388b("Zone offset hours not in valid range: value " + i8 + " is not in the range -18 to 18");
        }
        if (i8 > 0) {
            if (i9 < 0 || i10 < 0) {
                throw new C8388b("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i8 < 0) {
            if (i9 > 0 || i10 > 0) {
                throw new C8388b("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i9 > 0 && i10 < 0) || (i9 < 0 && i10 > 0)) {
            throw new C8388b("Zone offset minutes and seconds must have the same sign");
        }
        if (i9 < -59 || i9 > 59) {
            throw new C8388b("Zone offset minutes not in valid range: value " + i9 + " is not in the range -59 to 59");
        }
        if (i10 < -59 || i10 > 59) {
            throw new C8388b("Zone offset seconds not in valid range: value " + i10 + " is not in the range -59 to 59");
        }
        if (Math.abs(i8) == 18 && (i9 | i10) != 0) {
            throw new C8388b("Zone offset not in valid range: -18:00 to +18:00");
        }
        return m14185b0((i9 * 60) + (i8 * 3600) + i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b0 */
    public static ZoneOffset m14185b0(int i8) {
        if (i8 < -64800 || i8 > 64800) {
            throw new C8388b("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i8 % 900 == 0) {
            Integer valueOf = Integer.valueOf(i8);
            ConcurrentHashMap concurrentHashMap = f36086d;
            ZoneOffset zoneOffset = (ZoneOffset) concurrentHashMap.get(valueOf);
            if (zoneOffset != null) {
                return zoneOffset;
            }
            concurrentHashMap.putIfAbsent(valueOf, new ZoneOffset(i8));
            ZoneOffset zoneOffset2 = (ZoneOffset) concurrentHashMap.get(valueOf);
            f36087e.putIfAbsent(zoneOffset2.f36091c, zoneOffset2);
            return zoneOffset2;
        }
        return new ZoneOffset(i8);
    }

    public ZoneOffset(int i8) {
        String sb;
        this.f36090b = i8;
        if (i8 == 0) {
            sb = "Z";
        } else {
            int abs = Math.abs(i8);
            StringBuilder sb2 = new StringBuilder();
            int i9 = abs / 3600;
            int i10 = (abs / 60) % 60;
            sb2.append(i8 < 0 ? "-" : "+");
            sb2.append(i9 < 10 ? "0" : "");
            sb2.append(i9);
            sb2.append(i10 < 10 ? ":0" : ":");
            sb2.append(i10);
            int i11 = abs % 60;
            if (i11 != 0) {
                sb2.append(i11 < 10 ? ":0" : ":");
                sb2.append(i11);
            }
            sb = sb2.toString();
        }
        this.f36091c = sb;
    }

    @Override // p304j$.time.ZoneId
    /* renamed from: n */
    public final String mo14181n() {
        return this.f36091c;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.OFFSET_SECONDS : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.OFFSET_SECONDS) {
            return this.f36090b;
        }
        if (AbstractC8389c.m14205b(interfaceC8490o)) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return AbstractC8491p.m14364d(this, interfaceC8490o).m14368a(mo14082x(interfaceC8490o), interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.OFFSET_SECONDS) {
            return this.f36090b;
        }
        if (interfaceC8490o instanceof EnumC8476a) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return interfaceC8490o.mo14352q(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        return (c8426e == AbstractC8491p.f36335d || c8426e == AbstractC8491p.f36336e) ? this : AbstractC8491p.m14363c(this, c8426e);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(this.f36090b, EnumC8476a.OFFSET_SECONDS);
    }

    @Override // p304j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneOffset) {
            if (this.f36090b == ((ZoneOffset) obj).f36090b) {
                return true;
            }
        }
        return false;
    }

    @Override // p304j$.time.ZoneId
    public final int hashCode() {
        return this.f36090b;
    }

    @Override // p304j$.time.ZoneId
    public final String toString() {
        return this.f36091c;
    }

    private Object writeReplace() {
        return new C8472q((byte) 8, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p304j$.time.ZoneId
    /* renamed from: X */
    public final void mo14180X(ObjectOutput objectOutput) {
        objectOutput.writeByte(8);
        m14188e0(objectOutput);
    }

    /* renamed from: e0 */
    public final void m14188e0(DataOutput dataOutput) {
        int i8 = this.f36090b;
        int i9 = i8 % 900 == 0 ? i8 / 900 : 127;
        dataOutput.writeByte(i9);
        if (i9 == 127) {
            dataOutput.writeInt(i8);
        }
    }

    /* renamed from: d0 */
    public static ZoneOffset m14187d0(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        return readByte == Byte.MAX_VALUE ? m14185b0(objectInput.readInt()) : m14185b0(readByte * 900);
    }
}
