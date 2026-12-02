package p304j$.time;

import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import org.chromium.net.UrlRequest;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.util.Objects;
import p442z0.AbstractC12295c;

/* loaded from: classes2.dex */
public final class LocalTime implements Temporal, InterfaceC8487l, Comparable<LocalTime>, Serializable {

    /* renamed from: e */
    public static final LocalTime f36067e;

    /* renamed from: f */
    public static final LocalTime f36068f;

    /* renamed from: g */
    public static final LocalTime f36069g;

    /* renamed from: h */
    public static final LocalTime[] f36070h = new LocalTime[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* renamed from: a */
    public final byte f36071a;

    /* renamed from: b */
    public final byte f36072b;

    /* renamed from: c */
    public final byte f36073c;

    /* renamed from: d */
    public final int f36074d;

    static {
        int i8 = 0;
        while (true) {
            LocalTime[] localTimeArr = f36070h;
            if (i8 < localTimeArr.length) {
                localTimeArr[i8] = new LocalTime(i8, 0, 0, 0);
                i8++;
            } else {
                LocalTime localTime = localTimeArr[0];
                f36069g = localTime;
                LocalTime localTime2 = localTimeArr[12];
                f36067e = localTime;
                f36068f = new LocalTime(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static LocalTime now() {
        C8387a m14039Y = AbstractC8385a.m14039Y();
        Objects.m14410a(Instant.ofEpochMilli(System.currentTimeMillis()), "instant");
        Objects.m14410a(m14039Y.f36096a, "zone");
        return m14142X((((int) AbstractC8385a.m14033S(r1.getEpochSecond() + r0.mo14179T().m14391d(r1).f36090b, 86400)) * 1000000000) + r1.f36057b);
    }

    /* renamed from: of */
    public static LocalTime m14144of(int i8, int i9) {
        EnumC8476a.HOUR_OF_DAY.m14349S(i8);
        if (i9 == 0) {
            return f36070h[i8];
        }
        EnumC8476a.MINUTE_OF_HOUR.m14349S(i9);
        return new LocalTime(i8, i9, 0, 0);
    }

    /* renamed from: W */
    public static LocalTime m14141W(int i8, int i9, int i10, int i11) {
        EnumC8476a.HOUR_OF_DAY.m14349S(i8);
        EnumC8476a.MINUTE_OF_HOUR.m14349S(i9);
        EnumC8476a.SECOND_OF_MINUTE.m14349S(i10);
        EnumC8476a.NANO_OF_SECOND.m14349S(i11);
        return m14139T(i8, i9, i10, i11);
    }

    /* renamed from: X */
    public static LocalTime m14142X(long j8) {
        EnumC8476a.NANO_OF_DAY.m14349S(j8);
        int i8 = (int) (j8 / 3600000000000L);
        long j9 = j8 - (i8 * 3600000000000L);
        int i9 = (int) (j9 / 60000000000L);
        long j10 = j9 - (i9 * 60000000000L);
        int i10 = (int) (j10 / 1000000000);
        return m14139T(i8, i9, i10, (int) (j10 - (i10 * 1000000000)));
    }

    /* renamed from: U */
    public static LocalTime m14140U(TemporalAccessor temporalAccessor) {
        Objects.m14410a(temporalAccessor, "temporal");
        LocalTime localTime = (LocalTime) temporalAccessor.mo14081w(AbstractC8491p.f36338g);
        if (localTime != null) {
            return localTime;
        }
        throw new C8388b("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static LocalTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f36172h;
        Objects.m14410a(dateTimeFormatter, "formatter");
        return (LocalTime) dateTimeFormatter.m14277a(charSequence, new C8426e(2));
    }

    /* renamed from: T */
    public static LocalTime m14139T(int i8, int i9, int i10, int i11) {
        if ((i9 | i10 | i11) == 0) {
            return f36070h[i8];
        }
        return new LocalTime(i8, i9, i10, i11);
    }

    public LocalTime(int i8, int i9, int i10, int i11) {
        this.f36071a = (byte) i8;
        this.f36072b = (byte) i9;
        this.f36073c = (byte) i10;
        this.f36074d = i11;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return ((EnumC8476a) interfaceC8490o).m14350T();
        }
        return interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return m14146V(interfaceC8490o);
        }
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (interfaceC8490o == EnumC8476a.NANO_OF_DAY) {
                return m14152e0();
            }
            if (interfaceC8490o == EnumC8476a.MICRO_OF_DAY) {
                return m14152e0() / 1000;
            }
            return m14146V(interfaceC8490o);
        }
        return interfaceC8490o.mo14352q(this);
    }

    /* renamed from: V */
    public final int m14146V(InterfaceC8490o interfaceC8490o) {
        int i8 = AbstractC8464i.f36278a[((EnumC8476a) interfaceC8490o).ordinal()];
        byte b8 = this.f36072b;
        int i9 = this.f36074d;
        byte b9 = this.f36071a;
        switch (i8) {
            case 1:
                return i9;
            case 2:
                throw new C8493r("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return i9 / 1000;
            case 4:
                throw new C8493r("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return i9 / 1000000;
            case 6:
                return (int) (m14152e0() / 1000000);
            case 7:
                return this.f36073c;
            case 8:
                return toSecondOfDay();
            case 9:
                return b8;
            case 10:
                return (b9 * 60) + b8;
            case 11:
                return b9 % 12;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int i10 = b9 % 12;
                if (i10 % 12 == 0) {
                    return 12;
                }
                return i10;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                if (b9 == 0) {
                    return 24;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return b9;
            case AbstractC12295c.f51960e /* 15 */:
                return b9 / 12;
            default:
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        localDate.getClass();
        return (LocalTime) AbstractC8385a.m14040a(localDate, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final LocalTime mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return (LocalTime) interfaceC8490o.mo14355w(this, j8);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        enumC8476a.m14349S(j8);
        int i8 = AbstractC8464i.f36278a[enumC8476a.ordinal()];
        byte b8 = this.f36072b;
        byte b9 = this.f36073c;
        int i9 = this.f36074d;
        byte b10 = this.f36071a;
        switch (i8) {
            case 1:
                return m14154g0((int) j8);
            case 2:
                return m14142X(j8);
            case 3:
                return m14154g0(((int) j8) * 1000);
            case 4:
                return m14142X(j8 * 1000);
            case 5:
                return m14154g0(((int) j8) * 1000000);
            case 6:
                return m14142X(j8 * 1000000);
            case 7:
                int i10 = (int) j8;
                if (b9 != i10) {
                    EnumC8476a.SECOND_OF_MINUTE.m14349S(i10);
                    return m14139T(b10, b8, i10, i9);
                }
                return this;
            case 8:
                return m14151c0(j8 - toSecondOfDay());
            case 9:
                int i11 = (int) j8;
                if (b8 != i11) {
                    EnumC8476a.MINUTE_OF_HOUR.m14349S(i11);
                    return m14139T(b10, i11, b9, i9);
                }
                return this;
            case 10:
                return m14149a0(j8 - ((b10 * 60) + b8));
            case 11:
                return m14148Z(j8 - (b10 % 12));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                if (j8 == 12) {
                    j8 = 0;
                }
                return m14148Z(j8 - (b10 % 12));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int i12 = (int) j8;
                if (b10 != i12) {
                    EnumC8476a.HOUR_OF_DAY.m14349S(i12);
                    return m14139T(i12, b8, b9, i9);
                }
                return this;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                if (j8 == 24) {
                    j8 = 0;
                }
                int i13 = (int) j8;
                if (b10 != i13) {
                    EnumC8476a.HOUR_OF_DAY.m14349S(i13);
                    return m14139T(i13, b8, b9, i9);
                }
                return this;
            case AbstractC12295c.f51960e /* 15 */:
                return m14148Z((j8 - (b10 / 12)) * 12);
            default:
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
    }

    /* renamed from: g0 */
    public final LocalTime m14154g0(int i8) {
        if (this.f36074d == i8) {
            return this;
        }
        EnumC8476a.NANO_OF_SECOND.m14349S(i8);
        return m14139T(this.f36071a, this.f36072b, this.f36073c, i8);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final LocalTime mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (interfaceC8492q instanceof ChronoUnit) {
            switch (AbstractC8464i.f36279b[((ChronoUnit) interfaceC8492q).ordinal()]) {
                case 1:
                    return m14150b0(j8);
                case 2:
                    return m14150b0((j8 % 86400000000L) * 1000);
                case 3:
                    return m14150b0((j8 % 86400000) * 1000000);
                case 4:
                    return m14151c0(j8);
                case 5:
                    return m14149a0(j8);
                case 6:
                    return m14148Z(j8);
                case 7:
                    return m14148Z((j8 % 2) * 12);
                default:
                    throw new C8493r("Unsupported unit: " + interfaceC8492q);
            }
        }
        return (LocalTime) interfaceC8492q.mo14345o(this, j8);
    }

    /* renamed from: Z */
    public final LocalTime m14148Z(long j8) {
        if (j8 == 0) {
            return this;
        }
        return m14139T(((((int) (j8 % 24)) + this.f36071a) + 24) % 24, this.f36072b, this.f36073c, this.f36074d);
    }

    /* renamed from: a0 */
    public final LocalTime m14149a0(long j8) {
        if (j8 != 0) {
            int i8 = (this.f36071a * 60) + this.f36072b;
            int i9 = ((((int) (j8 % 1440)) + i8) + 1440) % 1440;
            if (i8 != i9) {
                return m14139T(i9 / 60, i9 % 60, this.f36073c, this.f36074d);
            }
        }
        return this;
    }

    /* renamed from: c0 */
    public final LocalTime m14151c0(long j8) {
        if (j8 != 0) {
            int i8 = (this.f36072b * 60) + (this.f36071a * 3600) + this.f36073c;
            int i9 = ((((int) (j8 % 86400)) + i8) + 86400) % 86400;
            if (i8 != i9) {
                return m14139T(i9 / 3600, (i9 / 60) % 60, i9 % 60, this.f36074d);
            }
        }
        return this;
    }

    /* renamed from: b0 */
    public final LocalTime m14150b0(long j8) {
        if (j8 != 0) {
            long m14152e0 = m14152e0();
            long j9 = (((j8 % 86400000000000L) + m14152e0) + 86400000000000L) % 86400000000000L;
            if (m14152e0 != j9) {
                return m14139T((int) (j9 / 3600000000000L), (int) ((j9 / 60000000000L) % 60), (int) ((j9 / 1000000000) % 60), (int) (j9 % 1000000000));
            }
        }
        return this;
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36333b || c8426e == AbstractC8491p.f36332a || c8426e == AbstractC8491p.f36336e || c8426e == AbstractC8491p.f36335d) {
            return null;
        }
        if (c8426e == AbstractC8491p.f36338g) {
            return this;
        }
        if (c8426e == AbstractC8491p.f36337f) {
            return null;
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.NANOS;
        }
        return c8426e.m14269i(this);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(m14152e0(), EnumC8476a.NANO_OF_DAY);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        LocalTime m14140U = m14140U(temporal);
        if (interfaceC8492q instanceof ChronoUnit) {
            long m14152e0 = m14140U.m14152e0() - m14152e0();
            switch (AbstractC8464i.f36279b[((ChronoUnit) interfaceC8492q).ordinal()]) {
                case 1:
                    return m14152e0;
                case 2:
                    return m14152e0 / 1000;
                case 3:
                    return m14152e0 / 1000000;
                case 4:
                    return m14152e0 / 1000000000;
                case 5:
                    return m14152e0 / 60000000000L;
                case 6:
                    return m14152e0 / 3600000000000L;
                case 7:
                    return m14152e0 / 43200000000000L;
                default:
                    throw new C8493r("Unsupported unit: " + interfaceC8492q);
            }
        }
        return interfaceC8492q.between(this, m14140U);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.m14410a(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    public int toSecondOfDay() {
        return (this.f36072b * 60) + (this.f36071a * 3600) + this.f36073c;
    }

    /* renamed from: e0 */
    public final long m14152e0() {
        return (this.f36073c * 1000000000) + (this.f36072b * 60000000000L) + (this.f36071a * 3600000000000L) + this.f36074d;
    }

    @Override // java.lang.Comparable
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final int compareTo(LocalTime localTime) {
        int compare = Integer.compare(this.f36071a, localTime.f36071a);
        return (compare == 0 && (compare = Integer.compare(this.f36072b, localTime.f36072b)) == 0 && (compare = Integer.compare(this.f36073c, localTime.f36073c)) == 0) ? Integer.compare(this.f36074d, localTime.f36074d) : compare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.f36071a == localTime.f36071a && this.f36072b == localTime.f36072b && this.f36073c == localTime.f36073c && this.f36074d == localTime.f36074d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long m14152e0 = m14152e0();
        return (int) (m14152e0 ^ (m14152e0 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b8 = this.f36071a;
        sb.append(b8 < 10 ? "0" : "");
        sb.append((int) b8);
        byte b9 = this.f36072b;
        sb.append(b9 < 10 ? ":0" : ":");
        sb.append((int) b9);
        byte b10 = this.f36073c;
        int i8 = this.f36074d;
        if (b10 > 0 || i8 > 0) {
            sb.append(b10 < 10 ? ":0" : ":");
            sb.append((int) b10);
            if (i8 > 0) {
                sb.append('.');
                if (i8 % 1000000 == 0) {
                    sb.append(Integer.toString((i8 / 1000000) + 1000).substring(1));
                } else if (i8 % 1000 == 0) {
                    sb.append(Integer.toString((i8 / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i8 + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new C8472q((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* renamed from: h0 */
    public final void m14155h0(DataOutput dataOutput) {
        byte b8 = this.f36073c;
        byte b9 = this.f36071a;
        byte b10 = this.f36072b;
        int i8 = this.f36074d;
        if (i8 != 0) {
            dataOutput.writeByte(b9);
            dataOutput.writeByte(b10);
            dataOutput.writeByte(b8);
            dataOutput.writeInt(i8);
            return;
        }
        if (b8 != 0) {
            dataOutput.writeByte(b9);
            dataOutput.writeByte(b10);
            dataOutput.writeByte(~b8);
        } else if (b10 == 0) {
            dataOutput.writeByte(~b9);
        } else {
            dataOutput.writeByte(b9);
            dataOutput.writeByte(~b10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* renamed from: d0 */
    public static LocalTime m14143d0(ObjectInput objectInput) {
        int readInt;
        int i8;
        int readByte = objectInput.readByte();
        byte b8 = 0;
        if (readByte >= 0) {
            byte readByte2 = objectInput.readByte();
            if (readByte2 < 0) {
                ?? r42 = ~readByte2;
                readInt = 0;
                b8 = r42;
                i8 = 0;
            } else {
                byte readByte3 = objectInput.readByte();
                if (readByte3 < 0) {
                    i8 = ~readByte3;
                    b8 = readByte2;
                } else {
                    readInt = objectInput.readInt();
                    b8 = readByte2;
                    i8 = readByte3;
                }
            }
            return m14141W(readByte, b8, i8, readInt);
        }
        readByte = ~readByte;
        i8 = 0;
        readInt = 0;
        return m14141W(readByte, b8, i8, readInt);
    }
}
