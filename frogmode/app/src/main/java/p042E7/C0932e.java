package p042E7;

import java.io.IOException;
import java.net.Socket;
import p035E.C0666X;
import p043F.AbstractC0954J;
import p051F7.C1165h;
import p051F7.InterfaceC1162e;
import p068H7.C1490F;
import p068H7.C1491a;
import p136P7.AbstractC3580b;
import p136P7.C3567C;
import p136P7.C3569E;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p449z7.AbstractC12500u;
import p449z7.C12475I;
import p449z7.C12476J;

/* renamed from: E7.e */
/* loaded from: classes.dex */
public final class C0932e {

    /* renamed from: a */
    public boolean f3309a;

    /* renamed from: b */
    public final Object f3310b;

    /* renamed from: c */
    public final Object f3311c;

    /* renamed from: d */
    public final Object f3312d;

    /* renamed from: e */
    public Object f3313e;

    /* renamed from: f */
    public final Object f3314f;

    public C0932e(int i8, float f8, AbstractC0954J abstractC0954J) {
        this.f3310b = abstractC0954J;
        this.f3311c = AbstractC5157r.m8562Q(i8);
        this.f3312d = AbstractC5157r.m8561P(f8);
        this.f3314f = new C0666X(i8, 30, 100);
    }

    /* renamed from: a */
    public IOException m1996a(long j8, boolean z8, boolean z9, IOException iOException) {
        if (iOException != null) {
            m2000e(iOException);
        }
        AbstractC12500u abstractC12500u = (AbstractC12500u) this.f3311c;
        C0937j c0937j = (C0937j) this.f3310b;
        if (z9) {
            if (iOException != null) {
                abstractC12500u.getClass();
                AbstractC5444k.m9028h(c0937j, "call");
            } else {
                abstractC12500u.getClass();
                AbstractC5444k.m9028h(c0937j, "call");
            }
        }
        if (z8) {
            if (iOException != null) {
                abstractC12500u.getClass();
                AbstractC5444k.m9028h(c0937j, "call");
            } else {
                abstractC12500u.mo5324h(c0937j, j8);
            }
        }
        return c0937j.m2013i(this, z9, z8, iOException);
    }

    /* renamed from: b */
    public C0939l m1997b() {
        C0937j c0937j = (C0937j) this.f3310b;
        if (c0937j.f3344w) {
            throw new IllegalStateException("Check failed.");
        }
        c0937j.f3344w = true;
        c0937j.f3339r.m6637j();
        C0940m mo2377h = ((InterfaceC1162e) this.f3313e).mo2377h();
        mo2377h.getClass();
        Socket socket = mo2377h.f3354d;
        AbstractC5444k.m9025e(socket);
        C3569E c3569e = mo2377h.f3358h;
        AbstractC5444k.m9025e(c3569e);
        C3567C c3567c = mo2377h.f3359i;
        AbstractC5444k.m9025e(c3567c);
        socket.setSoTimeout(0);
        mo2377h.m2027l();
        return new C0939l(c3569e, c3567c, this);
    }

    /* renamed from: c */
    public C1165h m1998c(C12476J c12476j) {
        InterfaceC1162e interfaceC1162e = (InterfaceC1162e) this.f3313e;
        try {
            String m19737c = C12476J.m19737c("Content-Type", c12476j);
            long mo2372c = interfaceC1162e.mo2372c(c12476j);
            return new C1165h(m19737c, mo2372c, AbstractC3580b.m6625c(new C0931d(this, interfaceC1162e.mo2370a(c12476j), mo2372c)), 0);
        } catch (IOException e3) {
            ((AbstractC12500u) this.f3311c).getClass();
            AbstractC5444k.m9028h((C0937j) this.f3310b, "call");
            m2000e(e3);
            throw e3;
        }
    }

    /* renamed from: d */
    public C12475I m1999d(boolean z8) {
        try {
            C12475I mo2376g = ((InterfaceC1162e) this.f3313e).mo2376g(z8);
            if (mo2376g != null) {
                mo2376g.f52599m = this;
            }
            return mo2376g;
        } catch (IOException e3) {
            ((AbstractC12500u) this.f3311c).getClass();
            AbstractC5444k.m9028h((C0937j) this.f3310b, "call");
            m2000e(e3);
            throw e3;
        }
    }

    /* renamed from: e */
    public void m2000e(IOException iOException) {
        this.f3309a = true;
        ((C0933f) this.f3312d).m2003c(iOException);
        C0940m mo2377h = ((InterfaceC1162e) this.f3313e).mo2377h();
        C0937j c0937j = (C0937j) this.f3310b;
        synchronized (mo2377h) {
            try {
                AbstractC5444k.m9028h(c0937j, "call");
                if (!(iOException instanceof C1490F)) {
                    if (!(mo2377h.f3357g != null) || (iOException instanceof C1491a)) {
                        mo2377h.f3360j = true;
                        if (mo2377h.f3363m == 0) {
                            C0940m.m2016d(c0937j.f3334m, mo2377h.f3352b, iOException);
                            mo2377h.f3362l++;
                        }
                    }
                } else if (((C1490F) iOException).f5221m == 8) {
                    int i8 = mo2377h.f3364n + 1;
                    mo2377h.f3364n = i8;
                    if (i8 > 1) {
                        mo2377h.f3360j = true;
                        mo2377h.f3362l++;
                    }
                } else if (((C1490F) iOException).f5221m != 9 || !c0937j.f3331B) {
                    mo2377h.f3360j = true;
                    mo2377h.f3362l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0932e(C0937j c0937j, AbstractC12500u abstractC12500u, C0933f c0933f, InterfaceC1162e interfaceC1162e) {
        AbstractC5444k.m9028h(c0937j, "call");
        AbstractC5444k.m9028h(abstractC12500u, "eventListener");
        AbstractC5444k.m9028h(c0933f, "finder");
        this.f3310b = c0937j;
        this.f3311c = abstractC12500u;
        this.f3312d = c0933f;
        this.f3313e = interfaceC1162e;
        this.f3314f = interfaceC1162e.mo2377h();
    }
}
