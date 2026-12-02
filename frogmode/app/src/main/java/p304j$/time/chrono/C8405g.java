package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8489n;
import p304j$.time.temporal.Temporal;

/* renamed from: j$.time.chrono.g */
/* loaded from: classes2.dex */
public final class C8405g implements InterfaceC8489n, Serializable {

    /* renamed from: e */
    public static final /* synthetic */ int f36114e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* renamed from: a */
    public final InterfaceC8409k f36115a;

    /* renamed from: b */
    public final int f36116b;

    /* renamed from: c */
    public final int f36117c;

    /* renamed from: d */
    public final int f36118d;

    static {
        AbstractC8385a.m14031Q(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public C8405g(InterfaceC8409k interfaceC8409k, int i8, int i9, int i10) {
        this.f36115a = interfaceC8409k;
        this.f36116b = i8;
        this.f36117c = i9;
        this.f36118d = i10;
    }

    public final String toString() {
        InterfaceC8409k interfaceC8409k = this.f36115a;
        int i8 = this.f36118d;
        int i9 = this.f36117c;
        int i10 = this.f36116b;
        if (i10 == 0 && i9 == 0 && i8 == 0) {
            return interfaceC8409k.toString() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(interfaceC8409k.toString());
        sb.append(" P");
        if (i10 != 0) {
            sb.append(i10);
            sb.append('Y');
        }
        if (i9 != 0) {
            sb.append(i9);
            sb.append('M');
        }
        if (i8 != 0) {
            sb.append(i8);
            sb.append('D');
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    @Override // p304j$.time.temporal.InterfaceC8489n
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Temporal mo14244o(Temporal temporal) {
        long j8;
        InterfaceC8409k interfaceC8409k = (InterfaceC8409k) temporal.mo14081w(AbstractC8491p.f36333b);
        InterfaceC8409k interfaceC8409k2 = this.f36115a;
        if (interfaceC8409k == null || interfaceC8409k2.equals(interfaceC8409k)) {
            int i8 = this.f36116b;
            int i9 = this.f36117c;
            if (i9 != 0) {
                C8494s mo14214L = interfaceC8409k2.mo14214L(EnumC8476a.MONTH_OF_YEAR);
                if (mo14214L.f36339a == mo14214L.f36340b) {
                    long j9 = mo14214L.f36341c;
                    long j10 = mo14214L.f36342d;
                    if (j9 == j10 && mo14214L.m14371d()) {
                        j8 = (j10 - mo14214L.f36339a) + 1;
                        if (j8 <= 0) {
                            temporal = temporal.mo14090e((i8 * j8) + i9, ChronoUnit.MONTHS);
                        } else {
                            if (i8 != 0) {
                                temporal = temporal.mo14090e(i8, ChronoUnit.YEARS);
                            }
                            temporal = temporal.mo14090e(i9, ChronoUnit.MONTHS);
                        }
                    }
                }
                j8 = -1;
                if (j8 <= 0) {
                }
            } else if (i8 != 0) {
                temporal = temporal.mo14090e(i8, ChronoUnit.YEARS);
            }
            int i10 = this.f36118d;
            return i10 != 0 ? temporal.mo14090e(i10, ChronoUnit.DAYS) : temporal;
        }
        throw new C8388b("Chronology mismatch, expected: " + interfaceC8409k2.mo14221n() + ", actual: " + interfaceC8409k.mo14221n());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8405g) {
            C8405g c8405g = (C8405g) obj;
            if (this.f36116b == c8405g.f36116b && this.f36117c == c8405g.f36117c && this.f36118d == c8405g.f36118d && this.f36115a.equals(c8405g.f36115a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36115a.hashCode() ^ (Integer.rotateLeft(this.f36118d, 16) + (Integer.rotateLeft(this.f36117c, 8) + this.f36116b));
    }

    public Object writeReplace() {
        return new C8393D((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
