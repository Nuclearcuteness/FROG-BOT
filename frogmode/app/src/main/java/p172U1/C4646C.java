package p172U1;

import p199X1.AbstractC5617G;

/* renamed from: U1.C */
/* loaded from: classes3.dex */
public class C4646C {

    /* renamed from: i */
    public static final C4646C f18011i = new C4646C(new C4644B());

    /* renamed from: j */
    public static final String f18012j = Integer.toString(0, 36);

    /* renamed from: k */
    public static final String f18013k = Integer.toString(1, 36);

    /* renamed from: l */
    public static final String f18014l = Integer.toString(2, 36);

    /* renamed from: m */
    public static final String f18015m = Integer.toString(3, 36);

    /* renamed from: n */
    public static final String f18016n = Integer.toString(4, 36);

    /* renamed from: o */
    public static final String f18017o = Integer.toString(5, 36);

    /* renamed from: p */
    public static final String f18018p = Integer.toString(6, 36);

    /* renamed from: q */
    public static final String f18019q = Integer.toString(7, 36);

    /* renamed from: a */
    public final long f18020a;

    /* renamed from: b */
    public final long f18021b;

    /* renamed from: c */
    public final long f18022c;

    /* renamed from: d */
    public final long f18023d;

    /* renamed from: e */
    public final boolean f18024e;

    /* renamed from: f */
    public final boolean f18025f;

    /* renamed from: g */
    public final boolean f18026g;

    /* renamed from: h */
    public final boolean f18027h;

    public C4646C(C4644B c4644b) {
        this.f18020a = AbstractC5617G.m9307m0(c4644b.f18005a);
        this.f18022c = AbstractC5617G.m9307m0(c4644b.f18006b);
        this.f18021b = c4644b.f18005a;
        this.f18023d = c4644b.f18006b;
        this.f18024e = c4644b.f18007c;
        this.f18025f = c4644b.f18008d;
        this.f18026g = c4644b.f18009e;
        this.f18027h = c4644b.f18010f;
    }

    /* renamed from: a */
    public final C4644B m7692a() {
        C4644B c4644b = new C4644B();
        c4644b.f18005a = this.f18021b;
        c4644b.f18006b = this.f18023d;
        c4644b.f18007c = this.f18024e;
        c4644b.f18008d = this.f18025f;
        c4644b.f18009e = this.f18026g;
        c4644b.f18010f = this.f18027h;
        return c4644b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4646C)) {
            return false;
        }
        C4646C c4646c = (C4646C) obj;
        return this.f18021b == c4646c.f18021b && this.f18023d == c4646c.f18023d && this.f18024e == c4646c.f18024e && this.f18025f == c4646c.f18025f && this.f18026g == c4646c.f18026g && this.f18027h == c4646c.f18027h;
    }

    public final int hashCode() {
        long j8 = this.f18021b;
        int i8 = ((int) (j8 ^ (j8 >>> 32))) * 31;
        long j9 = this.f18023d;
        return ((((((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f18024e ? 1 : 0)) * 31) + (this.f18025f ? 1 : 0)) * 31) + (this.f18026g ? 1 : 0)) * 31) + (this.f18027h ? 1 : 0);
    }
}
