package p279g2;

import p003A2.C0039H;
import p129P.AbstractC3489c;
import p304j$.util.Objects;

/* renamed from: g2.U */
/* loaded from: classes3.dex */
public final class C7418U {

    /* renamed from: a */
    public final C0039H f30504a;

    /* renamed from: b */
    public final long f30505b;

    /* renamed from: c */
    public final long f30506c;

    /* renamed from: d */
    public final long f30507d;

    /* renamed from: e */
    public final long f30508e;

    /* renamed from: f */
    public final boolean f30509f;

    /* renamed from: g */
    public final boolean f30510g;

    /* renamed from: h */
    public final boolean f30511h;

    /* renamed from: i */
    public final boolean f30512i;

    /* renamed from: j */
    public final boolean f30513j;

    public C7418U(C0039H c0039h, long j8, long j9, long j10, long j11, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        boolean z13 = true;
        AbstractC3489c.m6489z(!z12 || z10);
        AbstractC3489c.m6489z(!z11 || z10);
        if (z9 && (z10 || z11 || z12)) {
            z13 = false;
        }
        AbstractC3489c.m6489z(z13);
        this.f30504a = c0039h;
        this.f30505b = j8;
        this.f30506c = j9;
        this.f30507d = j10;
        this.f30508e = j11;
        this.f30509f = z8;
        this.f30510g = z9;
        this.f30511h = z10;
        this.f30512i = z11;
        this.f30513j = z12;
    }

    /* renamed from: a */
    public final C7418U m12902a(long j8) {
        if (j8 == this.f30506c) {
            return this;
        }
        return new C7418U(this.f30504a, this.f30505b, j8, this.f30507d, this.f30508e, this.f30509f, this.f30510g, this.f30511h, this.f30512i, this.f30513j);
    }

    /* renamed from: b */
    public final C7418U m12903b(long j8) {
        if (j8 == this.f30505b) {
            return this;
        }
        return new C7418U(this.f30504a, j8, this.f30506c, this.f30507d, this.f30508e, this.f30509f, this.f30510g, this.f30511h, this.f30512i, this.f30513j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7418U.class == obj.getClass()) {
            C7418U c7418u = (C7418U) obj;
            if (this.f30505b == c7418u.f30505b && this.f30506c == c7418u.f30506c && this.f30507d == c7418u.f30507d && this.f30508e == c7418u.f30508e && this.f30509f == c7418u.f30509f && this.f30510g == c7418u.f30510g && this.f30511h == c7418u.f30511h && this.f30512i == c7418u.f30512i && this.f30513j == c7418u.f30513j && Objects.equals(this.f30504a, c7418u.f30504a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f30504a.hashCode() + 527) * 31) + ((int) this.f30505b)) * 31) + ((int) this.f30506c)) * 31) + ((int) this.f30507d)) * 31) + ((int) this.f30508e)) * 31) + (this.f30509f ? 1 : 0)) * 31) + (this.f30510g ? 1 : 0)) * 31) + (this.f30511h ? 1 : 0)) * 31) + (this.f30512i ? 1 : 0)) * 31) + (this.f30513j ? 1 : 0);
    }
}
