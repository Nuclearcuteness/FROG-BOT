package p011B2;

import p003A2.C0047P;
import p003A2.C0086o0;
import p003A2.InterfaceC0088p0;
import p262e2.C6939f;
import p403u3.C11272S;

/* renamed from: B2.g */
/* loaded from: classes3.dex */
public final class C0323g implements InterfaceC0088p0 {

    /* renamed from: m */
    public final C0324h f1043m;

    /* renamed from: n */
    public final C0086o0 f1044n;

    /* renamed from: o */
    public final int f1045o;

    /* renamed from: p */
    public boolean f1046p;

    /* renamed from: q */
    public final /* synthetic */ C0324h f1047q;

    public C0323g(C0324h c0324h, C0324h c0324h2, C0086o0 c0086o0, int i8) {
        this.f1047q = c0324h;
        this.f1043m = c0324h2;
        this.f1044n = c0086o0;
        this.f1045o = i8;
    }

    /* renamed from: a */
    public final void m819a() {
        if (this.f1046p) {
            return;
        }
        C0324h c0324h = this.f1047q;
        C0047P c0047p = c0324h.f1065s;
        int[] iArr = c0324h.f1060n;
        int i8 = this.f1045o;
        c0047p.m110h(iArr[i8], c0324h.f1061o[i8], 0, null, c0324h.f1053F);
        this.f1046p = true;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        C0324h c0324h = this.f1047q;
        return !c0324h.m820A() && this.f1044n.m316x(c0324h.f1058K);
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        C0324h c0324h = this.f1047q;
        if (c0324h.m820A()) {
            return -3;
        }
        AbstractC0317a abstractC0317a = c0324h.f1055H;
        C0086o0 c0086o0 = this.f1044n;
        if (abstractC0317a != null && abstractC0317a.m805c(this.f1045o + 1) <= c0086o0.m312t()) {
            return -3;
        }
        m819a();
        return c0086o0.m286C(c11272s, c6939f, i8, c0324h.f1058K);
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        C0324h c0324h = this.f1047q;
        if (c0324h.m820A()) {
            return 0;
        }
        boolean z8 = c0324h.f1058K;
        C0086o0 c0086o0 = this.f1044n;
        int m314v = c0086o0.m314v(j8, z8);
        AbstractC0317a abstractC0317a = c0324h.f1055H;
        if (abstractC0317a != null) {
            m314v = Math.min(m314v, abstractC0317a.m805c(this.f1045o + 1) - c0086o0.m312t());
        }
        c0086o0.m292I(m314v);
        if (m314v > 0) {
            m819a();
        }
        return m314v;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
    }
}
