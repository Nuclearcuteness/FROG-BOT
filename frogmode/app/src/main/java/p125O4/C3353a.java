package p125O4;

import p003A2.C0031B0;
import p003A2.C0039H;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p109M4.C3057n0;
import p172U1.AbstractC4706p0;
import p195W6.AbstractC5444k;
import p279g2.C7412N;
import p279g2.C7444k;
import p279g2.InterfaceC7413O;
import p288h2.C7557r;
import p349o.AbstractC10303E;

/* renamed from: O4.a */
/* loaded from: classes3.dex */
public final class C3353a implements InterfaceC7413O {

    /* renamed from: a */
    public final C3391h2 f12075a;

    /* renamed from: b */
    public final C0723e f12076b = new C0723e();

    /* renamed from: c */
    public C3376e2 f12077c;

    /* renamed from: d */
    public C7444k f12078d;

    public C3353a(C3391h2 c3391h2) {
        this.f12075a = c3391h2;
        C3376e2 c3376e2 = (C3376e2) c3391h2.mo15a();
        this.f12077c = c3376e2;
        this.f12078d = m5966k(c3376e2);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: a */
    public final void mo5956a(C7557r c7557r) {
        this.f12078d.mo5956a(c7557r);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: b */
    public final long mo5957b(C7557r c7557r) {
        return this.f12078d.f30658g;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: c */
    public final boolean mo5958c(C7412N c7412n) {
        return this.f12078d.mo5958c(c7412n);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: d */
    public final boolean mo5959d(C7412N c7412n) {
        return this.f12078d.mo5959d(c7412n);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: e */
    public final void mo5960e(C7412N c7412n, C0031B0 c0031b0, InterfaceC0583x[] interfaceC0583xArr) {
        AbstractC5444k.m9028h(c0031b0, "trackGroups");
        AbstractC5444k.m9028h(interfaceC0583xArr, "trackSelections");
        this.f12078d.mo5960e(c7412n, c0031b0, interfaceC0583xArr);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: f */
    public final boolean mo5961f(AbstractC4706p0 abstractC4706p0, C0039H c0039h, long j8) {
        AbstractC5444k.m9028h(abstractC4706p0, "timeline");
        AbstractC5444k.m9028h(c0039h, "mediaPeriodId");
        return this.f12078d.mo5961f(abstractC4706p0, c0039h, j8);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: g */
    public final C0723e mo5962g() {
        return this.f12076b;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: h */
    public final void mo5963h(C7557r c7557r) {
        C3376e2 c3376e2 = (C3376e2) this.f12075a.mo15a();
        if (!c3376e2.equals(this.f12077c)) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            int i8 = this.f12077c.f12193b;
            Integer num = c3376e2.f12196e;
            int intValue = num != null ? num.intValue() : -1;
            StringBuilder m16470x = AbstractC10303E.m16470x("AdjustableLoadControl buffer resized maxMs=", i8, "->");
            m16470x.append(c3376e2.f12193b);
            m16470x.append(" bytes=");
            m16470x.append(intValue);
            c3057n0.m5415e(m16470x.toString());
            this.f12077c = c3376e2;
            this.f12078d = m5966k(c3376e2);
        }
        this.f12078d.mo5963h(c7557r);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: i */
    public final boolean mo5964i(C7557r c7557r) {
        this.f12078d.getClass();
        return false;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: j */
    public final void mo5965j(C7557r c7557r) {
        C7444k c7444k = this.f12078d;
        if (c7444k.f30659h.remove(c7557r) != null) {
            c7444k.m12942m();
        }
    }

    /* renamed from: k */
    public final C7444k m5966k(C3376e2 c3376e2) {
        int i8 = c3376e2.f12192a;
        int i9 = c3376e2.f12194c;
        C7444k.m12940k(i9, 0, "bufferForPlaybackMs", "0");
        int i10 = c3376e2.f12195d;
        C7444k.m12940k(i10, 0, "bufferForPlaybackAfterRebufferMs", "0");
        C7444k.m12940k(i8, i9, "minBufferMs", "bufferForPlaybackMs");
        C7444k.m12940k(i8, i10, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        int i11 = c3376e2.f12193b;
        C7444k.m12940k(i11, i8, "maxBufferMs", "minBufferMs");
        Integer num = c3376e2.f12196e;
        int intValue = num != null ? num.intValue() : -1;
        C0723e c0723e = this.f12076b;
        if (c0723e == null) {
            c0723e = new C0723e();
        }
        return new C7444k(c0723e, i8, i11, i9, i10, intValue);
    }
}
