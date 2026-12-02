package p026D;

import java.util.Collection;
import p035E.InterfaceC0707t;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p188W.C5130d0;

/* renamed from: D.h */
/* loaded from: classes3.dex */
public final class C0500h implements InterfaceC0707t {

    /* renamed from: a */
    public final C0488K f1766a;

    public C0500h(C0488K c0488k) {
        this.f1766a = c0488k;
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: a */
    public final int mo981a() {
        return this.f1766a.m1261g().f1835j;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // p035E.InterfaceC0707t
    /* renamed from: b */
    public final int mo982b() {
        return ((C0517y) AbstractC1147p.m2307S0(this.f1766a.m1261g().f1832g)).f1840a;
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: c */
    public final boolean mo983c() {
        return !((Collection) this.f1766a.m1261g().f1832g).isEmpty();
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: d */
    public final void mo984d() {
        C1351G c1351g = this.f1766a.f1741h;
        if (c1351g != null) {
            c1351g.m2871k();
        }
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: e */
    public final int mo985e() {
        return ((C5130d0) this.f1766a.f1735b.f1700c).m8389f();
    }
}
