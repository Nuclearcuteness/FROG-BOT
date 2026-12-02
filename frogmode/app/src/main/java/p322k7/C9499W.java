package p322k7;

import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p293h7.InterfaceC7660S;

/* renamed from: k7.W */
/* loaded from: classes.dex */
public final class C9499W implements InterfaceC7660S {

    /* renamed from: m */
    public final C9501Y f40065m;

    /* renamed from: n */
    public final long f40066n;

    /* renamed from: o */
    public final Object f40067o;

    /* renamed from: p */
    public final C7691l f40068p;

    public C9499W(C9501Y c9501y, long j8, Object obj, C7691l c7691l) {
        this.f40065m = c9501y;
        this.f40066n = j8;
        this.f40067o = obj;
        this.f40068p = c7691l;
    }

    @Override // p293h7.InterfaceC7660S
    /* renamed from: a */
    public final void mo13207a() {
        C9501Y c9501y = this.f40065m;
        synchronized (c9501y) {
            if (this.f40066n < c9501y.m15738o()) {
                return;
            }
            Object[] objArr = c9501y.f40079t;
            AbstractC5444k.m9025e(objArr);
            long j8 = this.f40066n;
            if (objArr[((int) j8) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC9502Z.m15750d(objArr, j8, AbstractC9502Z.f40084a);
            c9501y.m15734i();
        }
    }
}
