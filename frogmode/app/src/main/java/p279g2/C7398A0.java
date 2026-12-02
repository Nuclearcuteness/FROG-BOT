package p279g2;

import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: g2.A0 */
/* loaded from: classes3.dex */
public final class C7398A0 {

    /* renamed from: c */
    public static final C7398A0 f30315c;

    /* renamed from: a */
    public final long f30316a;

    /* renamed from: b */
    public final long f30317b;

    static {
        C7398A0 c7398a0 = new C7398A0(0L, 0L);
        new C7398A0(Long.MAX_VALUE, Long.MAX_VALUE);
        new C7398A0(Long.MAX_VALUE, 0L);
        new C7398A0(0L, Long.MAX_VALUE);
        f30315c = c7398a0;
    }

    public C7398A0(long j8, long j9) {
        AbstractC3489c.m6489z(j8 >= 0);
        AbstractC3489c.m6489z(j9 >= 0);
        this.f30316a = j8;
        this.f30317b = j9;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005c A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m12776a(long j8, long j9, long j10) {
        long j11 = this.f30317b;
        long j12 = this.f30316a;
        if (j12 == 0 && j11 == 0) {
            return j8;
        }
        String str = AbstractC5617G.f22445a;
        long j13 = j8 - j12;
        if (((j12 ^ j8) & (j8 ^ j13)) < 0) {
            j13 = Long.MIN_VALUE;
        }
        long j14 = j8 + j11;
        if (((j11 ^ j14) & (j8 ^ j14)) < 0) {
            j14 = Long.MAX_VALUE;
        }
        boolean z8 = false;
        boolean z9 = j13 <= j9 && j9 <= j14;
        if (j13 <= j10 && j10 <= j14) {
            z8 = true;
        }
        if (!z9 || !z8) {
            if (!z9) {
                return z8 ? j10 : j13;
            }
            return j9;
        }
        if (Math.abs(j9 - j8) <= Math.abs(j10 - j8)) {
            return j9;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7398A0.class == obj.getClass()) {
            C7398A0 c7398a0 = (C7398A0) obj;
            if (this.f30316a == c7398a0.f30316a && this.f30317b == c7398a0.f30317b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f30316a) * 31) + ((int) this.f30317b);
    }
}
