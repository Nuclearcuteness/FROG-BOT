package p003A2;

import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p225a2.InterfaceC5874I;

/* renamed from: A2.D0 */
/* loaded from: classes3.dex */
public abstract class AbstractC0035D0 extends AbstractC0081m {

    /* renamed from: w */
    public final AbstractC0057a f76w;

    public AbstractC0035D0(AbstractC0057a abstractC0057a) {
        this.f76w = abstractC0057a;
    }

    @Override // p003A2.AbstractC0081m
    /* renamed from: A */
    public final int mo59A(int i8, Object obj) {
        return i8;
    }

    @Override // p003A2.AbstractC0081m
    /* renamed from: B */
    public final void mo60B(Object obj, AbstractC0057a abstractC0057a, AbstractC4706p0 abstractC4706p0) {
        mo46E(abstractC4706p0);
    }

    /* renamed from: E */
    public abstract void mo46E(AbstractC4706p0 abstractC4706p0);

    /* renamed from: F */
    public final void m61F() {
        m283C(null, this.f76w);
    }

    /* renamed from: G */
    public void mo47G() {
        m61F();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: h */
    public final AbstractC4706p0 mo62h() {
        return this.f76w.mo62h();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final C4662M mo63i() {
        return this.f76w.mo63i();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: j */
    public final boolean mo64j() {
        return this.f76w.mo64j();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        this.f288v = interfaceC5874I;
        this.f287u = AbstractC5617G.m9308n(null);
        mo47G();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: w */
    public void mo54w(C4662M c4662m) {
        this.f76w.mo54w(c4662m);
    }

    @Override // p003A2.AbstractC0081m
    /* renamed from: x */
    public final C0039H mo66x(Object obj, C0039H c0039h) {
        return mo45D(c0039h);
    }

    @Override // p003A2.AbstractC0081m
    /* renamed from: z */
    public final long mo67z(long j8, Object obj) {
        return j8;
    }

    /* renamed from: D */
    public C0039H mo45D(C0039H c0039h) {
        return c0039h;
    }
}
