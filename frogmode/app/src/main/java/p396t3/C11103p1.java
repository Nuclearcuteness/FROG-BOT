package p396t3;

import p172U1.C4662M;

/* renamed from: t3.p1 */
/* loaded from: classes3.dex */
public final class C11103p1 {

    /* renamed from: a */
    public final C4662M f47269a;

    /* renamed from: b */
    public final long f47270b;

    /* renamed from: c */
    public final long f47271c;

    public C11103p1(C4662M c4662m, long j8, long j9) {
        this.f47269a = c4662m;
        this.f47270b = j8;
        this.f47271c = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11103p1)) {
            return false;
        }
        C11103p1 c11103p1 = (C11103p1) obj;
        return this.f47270b == c11103p1.f47270b && this.f47269a.equals(c11103p1.f47269a) && this.f47271c == c11103p1.f47271c;
    }

    public final int hashCode() {
        long j8 = this.f47270b;
        int hashCode = (this.f47269a.hashCode() + ((217 + ((int) (j8 ^ (j8 >>> 32)))) * 31)) * 31;
        long j9 = this.f47271c;
        return hashCode + ((int) (j9 ^ (j9 >>> 32)));
    }
}
