package p407v;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;

/* renamed from: v.G */
/* loaded from: classes.dex */
public final class C11335G implements InterfaceC5113U0 {

    /* renamed from: m */
    public Number f48087m;

    /* renamed from: n */
    public Number f48088n;

    /* renamed from: o */
    public final C11328C0 f48089o;

    /* renamed from: p */
    public final C5136g0 f48090p;

    /* renamed from: q */
    public C11384m0 f48091q;

    /* renamed from: r */
    public boolean f48092r;

    /* renamed from: s */
    public boolean f48093s;

    /* renamed from: t */
    public long f48094t;

    /* renamed from: u */
    public final /* synthetic */ C11341J f48095u;

    public C11335G(C11341J c11341j, Number number, Number number2, C11328C0 c11328c0, C11333F c11333f) {
        this.f48095u = c11341j;
        this.f48087m = number;
        this.f48088n = number2;
        this.f48089o = c11328c0;
        this.f48090p = AbstractC5157r.m8564S(number, C5112U.f20651r);
        this.f48091q = new C11384m0(c11333f, c11328c0, this.f48087m, this.f48088n, null);
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        return this.f48090p.getValue();
    }
}
