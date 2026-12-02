package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.InterfaceC8489n;
import p304j$.time.temporal.Temporal;

/* renamed from: j$.time.p */
/* loaded from: classes2.dex */
public final class C8471p implements InterfaceC8489n, Serializable {

    /* renamed from: d */
    public static final C8471p f36290d = new C8471p(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* renamed from: a */
    public final int f36291a;

    /* renamed from: b */
    public final int f36292b;

    /* renamed from: c */
    public final int f36293c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        AbstractC8385a.m14031Q(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    /* renamed from: a */
    public static C8471p m14342a(int i8, int i9, int i10) {
        if ((i8 | i9 | i10) == 0) {
            return f36290d;
        }
        return new C8471p(i8, i9, i10);
    }

    public C8471p(int i8, int i9, int i10) {
        this.f36291a = i8;
        this.f36292b = i9;
        this.f36293c = i10;
    }

    @Override // p304j$.time.temporal.InterfaceC8489n
    /* renamed from: o */
    public final Temporal mo14244o(Temporal temporal) {
        InterfaceC8409k interfaceC8409k = (InterfaceC8409k) temporal.mo14081w(AbstractC8491p.f36333b);
        if (interfaceC8409k == null || C8416r.f36142c.equals(interfaceC8409k)) {
            int i8 = this.f36291a;
            int i9 = this.f36292b;
            if (i9 != 0) {
                long j8 = (i8 * 12) + i9;
                if (j8 != 0) {
                    temporal = temporal.mo14090e(j8, ChronoUnit.MONTHS);
                }
            } else if (i8 != 0) {
                temporal = temporal.mo14090e(i8, ChronoUnit.YEARS);
            }
            int i10 = this.f36293c;
            return i10 != 0 ? temporal.mo14090e(i10, ChronoUnit.DAYS) : temporal;
        }
        throw new C8388b("Chronology mismatch, expected: ISO, actual: " + interfaceC8409k.mo14221n());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8471p) {
            C8471p c8471p = (C8471p) obj;
            if (this.f36291a == c8471p.f36291a && this.f36292b == c8471p.f36292b && this.f36293c == c8471p.f36293c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f36293c, 16) + Integer.rotateLeft(this.f36292b, 8) + this.f36291a;
    }

    public final String toString() {
        if (this == f36290d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i8 = this.f36291a;
        if (i8 != 0) {
            sb.append(i8);
            sb.append('Y');
        }
        int i9 = this.f36292b;
        if (i9 != 0) {
            sb.append(i9);
            sb.append('M');
        }
        int i10 = this.f36293c;
        if (i10 != 0) {
            sb.append(i10);
            sb.append('D');
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new C8472q((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
