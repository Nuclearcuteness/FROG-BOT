package p304j$.time.zone;

import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import p304j$.time.DayOfWeek;
import p304j$.time.LocalTime;
import p304j$.time.Month;
import p304j$.time.ZoneOffset;
import p304j$.time.temporal.EnumC8476a;
import p304j$.util.Objects;

/* renamed from: j$.time.zone.e */
/* loaded from: classes2.dex */
public final class C8501e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* renamed from: a */
    public final Month f36361a;

    /* renamed from: b */
    public final byte f36362b;

    /* renamed from: c */
    public final DayOfWeek f36363c;

    /* renamed from: d */
    public final LocalTime f36364d;

    /* renamed from: e */
    public final boolean f36365e;

    /* renamed from: f */
    public final EnumC8500d f36366f;

    /* renamed from: g */
    public final ZoneOffset f36367g;

    /* renamed from: h */
    public final ZoneOffset f36368h;

    /* renamed from: i */
    public final ZoneOffset f36369i;

    public C8501e(Month month, int i8, DayOfWeek dayOfWeek, LocalTime localTime, boolean z8, EnumC8500d enumC8500d, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f36361a = month;
        this.f36362b = (byte) i8;
        this.f36363c = dayOfWeek;
        this.f36364d = localTime;
        this.f36365e = z8;
        this.f36366f = enumC8500d;
        this.f36367g = zoneOffset;
        this.f36368h = zoneOffset2;
        this.f36369i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C8497a((byte) 3, this);
    }

    public final void writeExternal(ObjectOutput objectOutput) {
        LocalTime localTime = this.f36364d;
        boolean z8 = this.f36365e;
        int secondOfDay = z8 ? 86400 : localTime.toSecondOfDay();
        ZoneOffset zoneOffset = this.f36367g;
        int i8 = this.f36368h.f36090b;
        int i9 = zoneOffset.f36090b;
        int i10 = i8 - i9;
        int i11 = this.f36369i.f36090b;
        int i12 = i11 - i9;
        byte b8 = secondOfDay % 3600 == 0 ? z8 ? (byte) 24 : localTime.f36071a : (byte) 31;
        int i13 = i9 % 900 == 0 ? (i9 / 900) + 128 : 255;
        int i14 = (i10 == 0 || i10 == 1800 || i10 == 3600) ? i10 / 1800 : 3;
        int i15 = (i12 == 0 || i12 == 1800 || i12 == 3600) ? i12 / 1800 : 3;
        DayOfWeek dayOfWeek = this.f36363c;
        objectOutput.writeInt((this.f36361a.getValue() << 28) + ((this.f36362b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.getValue()) << 19) + (b8 << 14) + (this.f36366f.ordinal() << 12) + (i13 << 4) + (i14 << 2) + i15);
        if (b8 == 31) {
            objectOutput.writeInt(secondOfDay);
        }
        if (i13 == 255) {
            objectOutput.writeInt(i9);
        }
        if (i14 == 3) {
            objectOutput.writeInt(i8);
        }
        if (i15 == 3) {
            objectOutput.writeInt(i11);
        }
    }

    /* renamed from: a */
    public static C8501e m14386a(ObjectInput objectInput) {
        int i8;
        EnumC8500d enumC8500d;
        LocalTime m14144of;
        int readInt = objectInput.readInt();
        Month m14156V = Month.m14156V(readInt >>> 28);
        int i9 = ((264241152 & readInt) >>> 22) - 32;
        int i10 = (3670016 & readInt) >>> 19;
        DayOfWeek m14076S = i10 == 0 ? null : DayOfWeek.m14076S(i10);
        int i11 = (507904 & readInt) >>> 14;
        EnumC8500d enumC8500d2 = EnumC8500d.values()[(readInt & 12288) >>> 12];
        int i12 = (readInt & 4080) >>> 4;
        int i13 = (readInt & 12) >>> 2;
        int i14 = readInt & 3;
        if (i11 == 31) {
            long readInt2 = objectInput.readInt();
            LocalTime localTime = LocalTime.f36067e;
            EnumC8476a.SECOND_OF_DAY.m14349S(readInt2);
            int i15 = (int) (readInt2 / 3600);
            i8 = i14;
            long j8 = readInt2 - (i15 * 3600);
            enumC8500d = enumC8500d2;
            m14144of = LocalTime.m14139T(i15, (int) (j8 / 60), (int) (j8 - (r1 * 60)), 0);
        } else {
            i8 = i14;
            enumC8500d = enumC8500d2;
            m14144of = LocalTime.m14144of(i11 % 24, 0);
        }
        ZoneOffset m14185b0 = i12 == 255 ? ZoneOffset.m14185b0(objectInput.readInt()) : ZoneOffset.m14185b0((i12 - 128) * 900);
        int i16 = m14185b0.f36090b;
        ZoneOffset m14185b02 = ZoneOffset.m14185b0(i13 == 3 ? objectInput.readInt() : (i13 * 1800) + i16);
        int i17 = i8;
        ZoneOffset m14185b03 = i17 == 3 ? ZoneOffset.m14185b0(objectInput.readInt()) : ZoneOffset.m14185b0((i17 * 1800) + i16);
        boolean z8 = i11 == 24;
        Objects.m14410a(m14156V, "month");
        Objects.m14410a(m14144of, "time");
        EnumC8500d enumC8500d3 = enumC8500d;
        Objects.m14410a(enumC8500d3, "timeDefnition");
        if (i9 < -28 || i9 > 31 || i9 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z8 && !m14144of.equals(LocalTime.f36069g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (m14144of.f36074d != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new C8501e(m14156V, i9, m14076S, m14144of, z8, enumC8500d3, m14185b0, m14185b02, m14185b03);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8501e) {
            C8501e c8501e = (C8501e) obj;
            if (this.f36361a == c8501e.f36361a && this.f36362b == c8501e.f36362b && this.f36363c == c8501e.f36363c && this.f36366f == c8501e.f36366f && this.f36364d.equals(c8501e.f36364d) && this.f36365e == c8501e.f36365e && this.f36367g.equals(c8501e.f36367g) && this.f36368h.equals(c8501e.f36368h) && this.f36369i.equals(c8501e.f36369i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int secondOfDay = ((this.f36364d.toSecondOfDay() + (this.f36365e ? 1 : 0)) << 15) + (this.f36361a.ordinal() << 11) + ((this.f36362b + 32) << 5);
        DayOfWeek dayOfWeek = this.f36363c;
        return ((this.f36367g.f36090b ^ (this.f36366f.ordinal() + (secondOfDay + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.f36368h.f36090b) ^ this.f36369i.f36090b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        ZoneOffset zoneOffset = this.f36368h;
        ZoneOffset zoneOffset2 = this.f36369i;
        sb.append(zoneOffset2.f36090b - zoneOffset.f36090b > 0 ? "Gap " : "Overlap ");
        sb.append(zoneOffset);
        sb.append(" to ");
        sb.append(zoneOffset2);
        sb.append(", ");
        Month month = this.f36361a;
        byte b8 = this.f36362b;
        DayOfWeek dayOfWeek = this.f36363c;
        if (dayOfWeek == null) {
            sb.append(month.name());
            sb.append(' ');
            sb.append((int) b8);
        } else if (b8 == -1) {
            sb.append(dayOfWeek.name());
            sb.append(" on or before last day of ");
            sb.append(month.name());
        } else if (b8 < 0) {
            sb.append(dayOfWeek.name());
            sb.append(" on or before last day minus ");
            sb.append((-b8) - 1);
            sb.append(" of ");
            sb.append(month.name());
        } else {
            sb.append(dayOfWeek.name());
            sb.append(" on or after ");
            sb.append(month.name());
            sb.append(' ');
            sb.append((int) b8);
        }
        sb.append(" at ");
        sb.append(this.f36365e ? "24:00" : this.f36364d.toString());
        sb.append(" ");
        sb.append(this.f36366f);
        sb.append(", standard offset ");
        sb.append(this.f36367g);
        sb.append(']');
        return sb.toString();
    }
}
