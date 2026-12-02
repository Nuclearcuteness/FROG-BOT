package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.InterfaceC8489n;
import p304j$.time.temporal.Temporal;

/* renamed from: j$.time.d */
/* loaded from: classes2.dex */
public final class C8425d implements InterfaceC8489n, Comparable, Serializable {

    /* renamed from: c */
    public static final C8425d f36159c = new C8425d(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* renamed from: a */
    public final long f36160a;

    /* renamed from: b */
    public final int f36161b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8425d c8425d = (C8425d) obj;
        int compare = Long.compare(this.f36160a, c8425d.f36160a);
        return compare != 0 ? compare : this.f36161b - c8425d.f36161b;
    }

    static {
        BigInteger.valueOf(1000000000L);
    }

    /* renamed from: q */
    public static C8425d m14268q(long j8, int i8) {
        if ((i8 | j8) == 0) {
            return f36159c;
        }
        return new C8425d(j8, i8);
    }

    public C8425d(long j8, int i8) {
        this.f36160a = j8;
        this.f36161b = i8;
    }

    @Override // p304j$.time.temporal.InterfaceC8489n
    /* renamed from: o */
    public final Temporal mo14244o(Temporal temporal) {
        long j8 = this.f36160a;
        if (j8 != 0) {
            temporal = temporal.mo14090e(j8, ChronoUnit.SECONDS);
        }
        int i8 = this.f36161b;
        return i8 != 0 ? temporal.mo14090e(i8, ChronoUnit.NANOS) : temporal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8425d) {
            C8425d c8425d = (C8425d) obj;
            if (this.f36160a == c8425d.f36160a && this.f36161b == c8425d.f36161b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f36160a;
        return (this.f36161b * 51) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        if (this == f36159c) {
            return "PT0S";
        }
        long j8 = this.f36160a;
        int i8 = this.f36161b;
        long j9 = (j8 >= 0 || i8 <= 0) ? j8 : 1 + j8;
        long j10 = j9 / 3600;
        int i9 = (int) ((j9 % 3600) / 60);
        int i10 = (int) (j9 % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j10 != 0) {
            sb.append(j10);
            sb.append('H');
        }
        if (i9 != 0) {
            sb.append(i9);
            sb.append('M');
        }
        if (i10 == 0 && i8 == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (j8 >= 0 || i8 <= 0) {
            sb.append(i10);
        } else if (i10 == 0) {
            sb.append("-0");
        } else {
            sb.append(i10);
        }
        if (i8 > 0) {
            int length = sb.length();
            if (j8 < 0) {
                sb.append(2000000000 - i8);
            } else {
                sb.append(i8 + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }

    private Object writeReplace() {
        return new C8472q((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
