package p246c3;

import p072I2.AbstractC1730b;
import p199X1.C5642y;

/* renamed from: c3.a */
/* loaded from: classes3.dex */
public final class C6471a {

    /* renamed from: a */
    public final int f26041a;

    /* renamed from: b */
    public int f26042b;

    /* renamed from: c */
    public int f26043c;

    /* renamed from: d */
    public long f26044d;

    /* renamed from: e */
    public final boolean f26045e;

    /* renamed from: f */
    public final C5642y f26046f;

    /* renamed from: g */
    public final C5642y f26047g;

    /* renamed from: h */
    public int f26048h;

    /* renamed from: i */
    public int f26049i;

    public C6471a(C5642y c5642y, C5642y c5642y2, boolean z8) {
        this.f26047g = c5642y;
        this.f26046f = c5642y2;
        this.f26045e = z8;
        c5642y2.m9408N(12);
        this.f26041a = c5642y2.m9400F();
        c5642y.m9408N(12);
        this.f26049i = c5642y.m9400F();
        AbstractC1730b.m3795e("first_chunk must be 1", c5642y.m9420n() == 1);
        this.f26042b = -1;
    }

    /* renamed from: a */
    public final boolean m11213a() {
        int i8 = this.f26042b + 1;
        this.f26042b = i8;
        if (i8 == this.f26041a) {
            return false;
        }
        boolean z8 = this.f26045e;
        C5642y c5642y = this.f26046f;
        this.f26044d = z8 ? c5642y.m9401G() : c5642y.m9398D();
        if (this.f26042b == this.f26048h) {
            C5642y c5642y2 = this.f26047g;
            this.f26043c = c5642y2.m9400F();
            c5642y2.m9409O(4);
            int i9 = this.f26049i - 1;
            this.f26049i = i9;
            this.f26048h = i9 > 0 ? c5642y2.m9400F() - 1 : -1;
        }
        return true;
    }
}
