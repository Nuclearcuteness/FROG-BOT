package p304j$.time.temporal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.time.C8388b;

/* renamed from: j$.time.temporal.s */
/* loaded from: classes2.dex */
public final class C8494s implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* renamed from: a */
    public final long f36339a;

    /* renamed from: b */
    public final long f36340b;

    /* renamed from: c */
    public final long f36341c;

    /* renamed from: d */
    public final long f36342d;

    /* renamed from: f */
    public static C8494s m14366f(long j8, long j9) {
        if (j8 > j9) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new C8494s(j8, j8, j9, j9);
    }

    /* renamed from: g */
    public static C8494s m14367g(long j8, long j9, long j10) {
        if (j8 > 1) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j9 > j10) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j10) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new C8494s(j8, 1L, j9, j10);
    }

    public C8494s(long j8, long j9, long j10, long j11) {
        this.f36339a = j8;
        this.f36340b = j9;
        this.f36341c = j10;
        this.f36342d = j11;
    }

    /* renamed from: d */
    public final boolean m14371d() {
        return this.f36339a >= -2147483648L && this.f36342d <= 2147483647L;
    }

    /* renamed from: e */
    public final boolean m14372e(long j8) {
        return j8 >= this.f36339a && j8 <= this.f36342d;
    }

    /* renamed from: a */
    public final int m14368a(long j8, InterfaceC8490o interfaceC8490o) {
        if (m14371d() && m14372e(j8)) {
            return (int) j8;
        }
        throw new C8388b(m14370c(j8, interfaceC8490o));
    }

    /* renamed from: b */
    public final void m14369b(long j8, InterfaceC8490o interfaceC8490o) {
        if (!m14372e(j8)) {
            throw new C8388b(m14370c(j8, interfaceC8490o));
        }
    }

    /* renamed from: c */
    public final String m14370c(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o != null) {
            return "Invalid value for " + interfaceC8490o + " (valid values " + this + "): " + j8;
        }
        return "Invalid value (valid values " + this + "): " + j8;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        long j8 = this.f36339a;
        long j9 = this.f36340b;
        if (j8 > j9) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j10 = this.f36341c;
        long j11 = this.f36342d;
        if (j10 > j11) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j9 > j11) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8494s) {
            C8494s c8494s = (C8494s) obj;
            if (this.f36339a == c8494s.f36339a && this.f36340b == c8494s.f36340b && this.f36341c == c8494s.f36341c && this.f36342d == c8494s.f36342d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f36340b;
        long j9 = this.f36339a + (j8 << 16) + (j8 >> 48);
        long j10 = this.f36341c;
        long j11 = j9 + (j10 << 32) + (j10 >> 32);
        long j12 = this.f36342d;
        long j13 = j11 + (j12 << 48) + (j12 >> 16);
        return (int) ((j13 >>> 32) ^ j13);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        long j8 = this.f36339a;
        sb.append(j8);
        long j9 = this.f36340b;
        if (j8 != j9) {
            sb.append('/');
            sb.append(j9);
        }
        sb.append(" - ");
        long j10 = this.f36341c;
        sb.append(j10);
        long j11 = this.f36342d;
        if (j10 != j11) {
            sb.append('/');
            sb.append(j11);
        }
        return sb.toString();
    }
}
