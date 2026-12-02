package p304j$.time.zone;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8387a;
import p304j$.time.DayOfWeek;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.LocalDateTime;
import p304j$.time.LocalTime;
import p304j$.time.Month;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.C8416r;
import p304j$.time.temporal.C8488m;
import p304j$.time.temporal.EnumC8476a;
import p304j$.util.Objects;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.zone.f */
/* loaded from: classes2.dex */
public final class C8502f implements Serializable {

    /* renamed from: i */
    public static final long[] f36370i = new long[0];

    /* renamed from: j */
    public static final C8501e[] f36371j = new C8501e[0];

    /* renamed from: k */
    public static final LocalDateTime[] f36372k = new LocalDateTime[0];

    /* renamed from: l */
    public static final C8498b[] f36373l = new C8498b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* renamed from: a */
    public final long[] f36374a;

    /* renamed from: b */
    public final ZoneOffset[] f36375b;

    /* renamed from: c */
    public final long[] f36376c;

    /* renamed from: d */
    public final LocalDateTime[] f36377d;

    /* renamed from: e */
    public final ZoneOffset[] f36378e;

    /* renamed from: f */
    public final C8501e[] f36379f;

    /* renamed from: g */
    public final TimeZone f36380g;

    /* renamed from: h */
    public final transient ConcurrentHashMap f36381h = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m14387a(LocalDateTime localDateTime, C8498b c8498b) {
        LocalDateTime localDateTime2 = c8498b.f36356b;
        boolean m14385o = c8498b.m14385o();
        LocalDateTime localDateTime3 = c8498b.f36356b;
        ZoneOffset zoneOffset = c8498b.f36357c;
        ZoneOffset zoneOffset2 = c8498b.f36358d;
        if (m14385o) {
            if (!localDateTime.m14128U(localDateTime2)) {
                return localDateTime.m14128U(localDateTime3.m14130Y((long) (zoneOffset2.f36090b - zoneOffset.f36090b))) ? c8498b : zoneOffset2;
            }
            return zoneOffset;
        }
        if (localDateTime.m14128U(localDateTime2)) {
            if (localDateTime.m14128U(localDateTime3.m14130Y(zoneOffset2.f36090b - zoneOffset.f36090b))) {
                return zoneOffset;
            }
        }
    }

    public C8502f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, C8501e[] c8501eArr) {
        this.f36374a = jArr;
        this.f36375b = zoneOffsetArr;
        this.f36376c = jArr2;
        this.f36378e = zoneOffsetArr2;
        this.f36379f = c8501eArr;
        if (jArr2.length == 0) {
            this.f36377d = f36372k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            while (i8 < jArr2.length) {
                ZoneOffset zoneOffset = zoneOffsetArr2[i8];
                int i9 = i8 + 1;
                ZoneOffset zoneOffset2 = zoneOffsetArr2[i9];
                LocalDateTime m14124W = LocalDateTime.m14124W(jArr2[i8], 0, zoneOffset);
                if (zoneOffset2.f36090b > zoneOffset.f36090b) {
                    arrayList.add(m14124W);
                    arrayList.add(m14124W.m14130Y(zoneOffset2.f36090b - r0));
                } else {
                    arrayList.add(m14124W.m14130Y(r3 - r0));
                    arrayList.add(m14124W);
                }
                i8 = i9;
            }
            this.f36377d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f36380g = null;
    }

    public C8502f(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f36375b = zoneOffsetArr;
        long[] jArr = f36370i;
        this.f36374a = jArr;
        this.f36376c = jArr;
        this.f36377d = f36372k;
        this.f36378e = zoneOffsetArr;
        this.f36379f = f36371j;
        this.f36380g = null;
    }

    public C8502f(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {m14389i(timeZone.getRawOffset())};
        this.f36375b = zoneOffsetArr;
        long[] jArr = f36370i;
        this.f36374a = jArr;
        this.f36376c = jArr;
        this.f36377d = f36372k;
        this.f36378e = zoneOffsetArr;
        this.f36379f = f36371j;
        this.f36380g = timeZone;
    }

    /* renamed from: i */
    public static ZoneOffset m14389i(int i8) {
        return ZoneOffset.m14185b0(i8 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C8497a(this.f36380g != null ? (byte) 100 : (byte) 1, this);
    }

    /* renamed from: c */
    public static int m14388c(long j8, ZoneOffset zoneOffset) {
        return LocalDate.m14097c0(AbstractC8385a.m14034T(j8 + zoneOffset.f36090b, 86400)).getYear();
    }

    /* renamed from: h */
    public final boolean m14395h() {
        C8498b c8498b;
        TimeZone timeZone = this.f36380g;
        if (timeZone != null) {
            if (timeZone.useDaylightTime() || timeZone.getDSTSavings() != 0) {
                return false;
            }
            Instant now = Instant.now();
            long epochSecond = now.getEpochSecond();
            if (now.f36057b > 0 && epochSecond < Long.MAX_VALUE) {
                epochSecond++;
            }
            int m14388c = m14388c(epochSecond, m14391d(now));
            C8498b[] m14390b = m14390b(m14388c);
            int length = m14390b.length - 1;
            while (true) {
                if (length >= 0) {
                    c8498b = m14390b[length];
                    if (epochSecond > c8498b.f36355a) {
                        break;
                    }
                    length--;
                } else {
                    c8498b = null;
                    if (m14388c > 1800) {
                        C8498b[] m14390b2 = m14390b(m14388c - 1);
                        int length2 = m14390b2.length - 1;
                        while (true) {
                            if (length2 >= 0) {
                                C8498b c8498b2 = m14390b2[length2];
                                if (epochSecond > c8498b2.f36355a) {
                                    c8498b = c8498b2;
                                    break;
                                }
                                length2--;
                            } else {
                                C8387a.f36095b.getClass();
                                long min = Math.min(epochSecond - 31104000, (System.currentTimeMillis() / 1000) + 31968000);
                                int offset = timeZone.getOffset((epochSecond - 1) * 1000);
                                long epochDay = LocalDate.m14100of(1800, 1, 1).toEpochDay() * 86400;
                                while (true) {
                                    if (epochDay > min) {
                                        break;
                                    }
                                    int offset2 = timeZone.getOffset(min * 1000);
                                    if (offset != offset2) {
                                        int m14388c2 = m14388c(min, m14389i(offset2));
                                        C8498b[] m14390b3 = m14390b(m14388c2 + 1);
                                        int length3 = m14390b3.length - 1;
                                        while (true) {
                                            if (length3 >= 0) {
                                                c8498b = m14390b3[length3];
                                                if (epochSecond > c8498b.f36355a) {
                                                    break;
                                                }
                                                length3--;
                                            } else {
                                                C8498b[] m14390b4 = m14390b(m14388c2);
                                                c8498b = m14390b4[m14390b4.length - 1];
                                                break;
                                            }
                                        }
                                    } else {
                                        min -= 7776000;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (c8498b != null) {
                return false;
            }
        } else if (this.f36376c.length != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public final ZoneOffset m14391d(Instant instant) {
        TimeZone timeZone = this.f36380g;
        if (timeZone != null) {
            return m14389i(timeZone.getOffset(instant.toEpochMilli()));
        }
        long[] jArr = this.f36376c;
        if (jArr.length == 0) {
            return this.f36375b[0];
        }
        long epochSecond = instant.getEpochSecond();
        int length = this.f36379f.length;
        ZoneOffset[] zoneOffsetArr = this.f36378e;
        if (length > 0 && epochSecond > jArr[jArr.length - 1]) {
            C8498b[] m14390b = m14390b(m14388c(epochSecond, zoneOffsetArr[zoneOffsetArr.length - 1]));
            C8498b c8498b = null;
            for (int i8 = 0; i8 < m14390b.length; i8++) {
                c8498b = m14390b[i8];
                if (epochSecond < c8498b.f36355a) {
                    return c8498b.f36357c;
                }
            }
            return c8498b.f36358d;
        }
        int binarySearch = Arrays.binarySearch(jArr, epochSecond);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        return zoneOffsetArr[binarySearch + 1];
    }

    /* renamed from: f */
    public final List m14393f(LocalDateTime localDateTime) {
        Object m14392e = m14392e(localDateTime);
        if (!(m14392e instanceof C8498b)) {
            return Collections.singletonList((ZoneOffset) m14392e);
        }
        C8498b c8498b = (C8498b) m14392e;
        return c8498b.m14385o() ? Collections.EMPTY_LIST : AbstractC8385a.m14031Q(new Object[]{c8498b.f36357c, c8498b.f36358d});
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        if (r11.m14127S(r1) > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
    
        if (r11.f36066b.m14152e0() <= r1.f36066b.m14152e0()) goto L44;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14392e(LocalDateTime localDateTime) {
        Object obj = null;
        ZoneOffset[] zoneOffsetArr = this.f36375b;
        int i8 = 0;
        TimeZone timeZone = this.f36380g;
        if (timeZone != null) {
            C8498b[] m14390b = m14390b(localDateTime.f36065a.getYear());
            if (m14390b.length == 0) {
                return m14389i(timeZone.getOffset(AbstractC8385a.m14064y(localDateTime, zoneOffsetArr[0]) * 1000));
            }
            int length = m14390b.length;
            while (i8 < length) {
                C8498b c8498b = m14390b[i8];
                Object m14387a = m14387a(localDateTime, c8498b);
                if ((m14387a instanceof C8498b) || m14387a.equals(c8498b.f36357c)) {
                    return m14387a;
                }
                i8++;
                obj = m14387a;
            }
            return obj;
        }
        if (this.f36376c.length == 0) {
            return zoneOffsetArr[0];
        }
        int length2 = this.f36379f.length;
        LocalDateTime[] localDateTimeArr = this.f36377d;
        if (length2 > 0) {
            LocalDateTime localDateTime2 = localDateTimeArr[localDateTimeArr.length - 1];
            localDateTime.getClass();
            LocalDate localDate = localDateTime.f36065a;
            if (localDateTime2 == null) {
                long epochDay = localDate.toEpochDay();
                long epochDay2 = localDateTime2.f36065a.toEpochDay();
                if (epochDay <= epochDay2) {
                    if (epochDay == epochDay2) {
                    }
                }
                C8498b[] m14390b2 = m14390b(localDate.getYear());
                int length3 = m14390b2.length;
                while (i8 < length3) {
                    C8498b c8498b2 = m14390b2[i8];
                    Object m14387a2 = m14387a(localDateTime, c8498b2);
                    if ((m14387a2 instanceof C8498b) || m14387a2.equals(c8498b2.f36357c)) {
                        return m14387a2;
                    }
                    i8++;
                    obj = m14387a2;
                }
                return obj;
            }
        }
        int binarySearch = Arrays.binarySearch(localDateTimeArr, localDateTime);
        ZoneOffset[] zoneOffsetArr2 = this.f36378e;
        if (binarySearch == -1) {
            return zoneOffsetArr2[0];
        }
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        } else if (binarySearch < localDateTimeArr.length - 1) {
            int i9 = binarySearch + 1;
            if (localDateTimeArr[binarySearch].equals(localDateTimeArr[i9])) {
                binarySearch = i9;
            }
        }
        if ((binarySearch & 1) != 0) {
            return zoneOffsetArr2[(binarySearch / 2) + 1];
        }
        LocalDateTime localDateTime3 = localDateTimeArr[binarySearch];
        LocalDateTime localDateTime4 = localDateTimeArr[binarySearch + 1];
        int i10 = binarySearch / 2;
        ZoneOffset zoneOffset = zoneOffsetArr2[i10];
        ZoneOffset zoneOffset2 = zoneOffsetArr2[i10 + 1];
        return zoneOffset2.f36090b > zoneOffset.f36090b ? new C8498b(localDateTime3, zoneOffset, zoneOffset2) : new C8498b(localDateTime4, zoneOffset, zoneOffset2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final C8498b[] m14390b(int i8) {
        LocalDate m14094T;
        Integer num;
        int i9 = 0;
        Integer valueOf = Integer.valueOf(i8);
        ConcurrentHashMap concurrentHashMap = this.f36381h;
        C8498b[] c8498bArr = (C8498b[]) concurrentHashMap.get(valueOf);
        if (c8498bArr != null) {
            return c8498bArr;
        }
        TimeZone timeZone = this.f36380g;
        if (timeZone != null) {
            C8498b[] c8498bArr2 = f36373l;
            if (i8 < 1800) {
                return c8498bArr2;
            }
            LocalDateTime localDateTime = LocalDateTime.f36063c;
            long m14064y = AbstractC8385a.m14064y(new LocalDateTime(LocalDate.m14100of(i8 - 1, 12, 31), LocalTime.m14144of(0, 0)), this.f36375b[0]);
            int offset = timeZone.getOffset(m14064y * 1000);
            long j8 = 31968000 + m14064y;
            while (m14064y < j8) {
                long j9 = m14064y + 7776000;
                if (offset != timeZone.getOffset(j9 * 1000)) {
                    while (j9 - m14064y > 1) {
                        Integer num2 = valueOf;
                        long m14034T = AbstractC8385a.m14034T(j9 + m14064y, 2L);
                        if (timeZone.getOffset(m14034T * 1000) == offset) {
                            m14064y = m14034T;
                        } else {
                            j9 = m14034T;
                        }
                        valueOf = num2;
                    }
                    num = valueOf;
                    if (timeZone.getOffset(m14064y * 1000) == offset) {
                        m14064y = j9;
                    }
                    ZoneOffset m14389i = m14389i(offset);
                    int offset2 = timeZone.getOffset(m14064y * 1000);
                    ZoneOffset m14389i2 = m14389i(offset2);
                    if (m14388c(m14064y, m14389i2) == i8) {
                        C8498b[] c8498bArr3 = (C8498b[]) Arrays.copyOf(c8498bArr2, c8498bArr2.length + 1);
                        c8498bArr3[c8498bArr3.length - 1] = new C8498b(m14064y, m14389i, m14389i2);
                        offset = offset2;
                        c8498bArr2 = c8498bArr3;
                    } else {
                        offset = offset2;
                    }
                } else {
                    num = valueOf;
                    m14064y = j9;
                }
                valueOf = num;
            }
            Integer num3 = valueOf;
            if (1916 <= i8 && i8 < 2100) {
                concurrentHashMap.putIfAbsent(num3, c8498bArr2);
            }
            return c8498bArr2;
        }
        long j10 = 1;
        C8501e[] c8501eArr = this.f36379f;
        C8498b[] c8498bArr4 = new C8498b[c8501eArr.length];
        int i10 = 0;
        while (i10 < c8501eArr.length) {
            C8501e c8501e = c8501eArr[i10];
            DayOfWeek dayOfWeek = c8501e.f36363c;
            Month month = c8501e.f36361a;
            byte b8 = c8501e.f36362b;
            if (b8 < 0) {
                long j11 = i8;
                int m14158T = month.m14158T(C8416r.f36142c.mo14217Q(j11)) + 1 + b8;
                LocalDate localDate = LocalDate.f36058d;
                EnumC8476a.YEAR.m14349S(j11);
                EnumC8476a.DAY_OF_MONTH.m14349S(m14158T);
                m14094T = LocalDate.m14094T(i8, month.getValue(), m14158T);
                if (dayOfWeek != null) {
                    m14094T = m14094T.mo14120l(new C8488m(dayOfWeek.getValue(), 1));
                }
            } else {
                LocalDate localDate2 = LocalDate.f36058d;
                EnumC8476a.YEAR.m14349S(i8);
                EnumC8476a.DAY_OF_MONTH.m14349S(b8);
                m14094T = LocalDate.m14094T(i8, month.getValue(), b8);
                if (dayOfWeek != null) {
                    m14094T = m14094T.mo14120l(new C8488m(dayOfWeek.getValue(), i9));
                }
            }
            long j12 = j10;
            if (c8501e.f36365e) {
                m14094T = m14094T.plusDays(j12);
            }
            LocalDateTime m14123V = LocalDateTime.m14123V(m14094T, c8501e.f36364d);
            int i11 = AbstractC8499c.f36359a[c8501e.f36366f.ordinal()];
            ZoneOffset zoneOffset = c8501e.f36368h;
            int i12 = zoneOffset.f36090b;
            if (i11 == 1) {
                m14123V = m14123V.m14130Y(i12 - ZoneOffset.UTC.f36090b);
            } else if (i11 == 2) {
                m14123V = m14123V.m14130Y(i12 - c8501e.f36367g.f36090b);
            }
            c8498bArr4[i10] = new C8498b(m14123V, zoneOffset, c8501e.f36369i);
            i10++;
            i9 = 0;
            j10 = 1;
        }
        if (i8 < 2100) {
            concurrentHashMap.putIfAbsent(valueOf, c8498bArr4);
        }
        return c8498bArr4;
    }

    /* renamed from: g */
    public final boolean m14394g(Instant instant) {
        ZoneOffset zoneOffset;
        TimeZone timeZone = this.f36380g;
        if (timeZone != null) {
            zoneOffset = m14389i(timeZone.getRawOffset());
        } else {
            int length = this.f36376c.length;
            ZoneOffset[] zoneOffsetArr = this.f36375b;
            if (length == 0) {
                zoneOffset = zoneOffsetArr[0];
            } else {
                int binarySearch = Arrays.binarySearch(this.f36374a, instant.getEpochSecond());
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 2;
                }
                zoneOffset = zoneOffsetArr[binarySearch + 1];
            }
        }
        return !zoneOffset.equals(m14391d(instant));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8502f) {
            C8502f c8502f = (C8502f) obj;
            if (Objects.equals(this.f36380g, c8502f.f36380g) && Arrays.equals(this.f36374a, c8502f.f36374a) && Arrays.equals(this.f36375b, c8502f.f36375b) && Arrays.equals(this.f36376c, c8502f.f36376c) && Arrays.equals(this.f36378e, c8502f.f36378e) && Arrays.equals(this.f36379f, c8502f.f36379f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f36380g) ^ Arrays.hashCode(this.f36374a)) ^ Arrays.hashCode(this.f36375b)) ^ Arrays.hashCode(this.f36376c)) ^ Arrays.hashCode(this.f36378e)) ^ Arrays.hashCode(this.f36379f);
    }

    public final String toString() {
        TimeZone timeZone = this.f36380g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f36375b[r1.length - 1] + "]";
    }
}
