package p095L;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import p004A3.C0139m;
import p008B.C0208P;
import p062H0.AbstractC1382g;
import p070I0.AbstractC1652w0;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p078J.C1798C;
import p078J.C1890w0;
import p085J7.AbstractC1957d;
import p086K.AbstractC1972e;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p189W0.C5176B;
import p189W0.C5200n;
import p189W0.InterfaceC5207u;
import p189W0.InterfaceC5209w;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.EnumC7633E;
import p313j7.EnumC8943a;
import p322k7.AbstractC9502Z;
import p322k7.C9501Y;
import p322k7.InterfaceC9494Q;
import p350o0.C10334d;

/* renamed from: L.g */
/* loaded from: classes3.dex */
public final class C2754g implements InterfaceC5209w {

    /* renamed from: a */
    public C2772y f9776a;

    /* renamed from: b */
    public C7636F0 f9777b;

    /* renamed from: c */
    public C2743C f9778c;

    /* renamed from: d */
    public C9501Y f9779d;

    @Override // p189W0.InterfaceC5209w
    /* renamed from: a */
    public final void mo4929a(C5176B c5176b, InterfaceC5207u interfaceC5207u, C3613I c3613i, C0208P c0208p, C10334d c10334d, C10334d c10334d2) {
        C2743C c2743c = this.f9778c;
        if (c2743c != null) {
            C2773z c2773z = c2743c.f9741m;
            synchronized (c2773z.f9809c) {
                try {
                    c2773z.f9816j = c5176b;
                    c2773z.f9818l = interfaceC5207u;
                    c2773z.f9817k = c3613i;
                    c2773z.f9819m = c10334d;
                    c2773z.f9820n = c10334d2;
                    if (!c2773z.f9811e) {
                        if (c2773z.f9810d) {
                        }
                    }
                    c2773z.m5064a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: b */
    public final void mo4930b(C10334d c10334d) {
        Rect rect;
        C2743C c2743c = this.f9778c;
        if (c2743c != null) {
            c2743c.f9740l = new Rect(AbstractC5779a.m9570M(c10334d.f44135a), AbstractC5779a.m9570M(c10334d.f44136b), AbstractC5779a.m9570M(c10334d.f44137c), AbstractC5779a.m9570M(c10334d.f44138d));
            if (!c2743c.f9738j.isEmpty() || (rect = c2743c.f9740l) == null) {
                return;
            }
            c2743c.f9729a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: c */
    public final void mo4931c(C5176B c5176b, C5176B c5176b2) {
        C2743C c2743c = this.f9778c;
        if (c2743c != null) {
            boolean z8 = (C3616L.m6716a(c2743c.f9736h.f20868b, c5176b2.f20868b) && AbstractC5444k.m9023c(c2743c.f9736h.f20869c, c5176b2.f20869c)) ? false : true;
            c2743c.f9736h = c5176b2;
            int size = c2743c.f9738j.size();
            for (int i8 = 0; i8 < size; i8++) {
                InputConnectionC2745E inputConnectionC2745E = (InputConnectionC2745E) ((WeakReference) c2743c.f9738j.get(i8)).get();
                if (inputConnectionC2745E != null) {
                    inputConnectionC2745E.f9749g = c5176b2;
                }
            }
            C2773z c2773z = c2743c.f9741m;
            synchronized (c2773z.f9809c) {
                c2773z.f9816j = null;
                c2773z.f9818l = null;
                c2773z.f9817k = null;
                c2773z.f9819m = null;
                c2773z.f9820n = null;
            }
            if (AbstractC5444k.m9023c(c5176b, c5176b2)) {
                if (z8) {
                    C2770w c2770w = c2743c.f9730b;
                    int m6720e = C3616L.m6720e(c5176b2.f20868b);
                    int m6719d = C3616L.m6719d(c5176b2.f20868b);
                    C3616L c3616l = c2743c.f9736h.f20869c;
                    int m6720e2 = c3616l != null ? C3616L.m6720e(c3616l.f13121a) : -1;
                    C3616L c3616l2 = c2743c.f9736h.f20869c;
                    c2770w.m5057o().updateSelection((View) c2770w.f9798n, m6720e, m6719d, m6720e2, c3616l2 != null ? C3616L.m6719d(c3616l2.f13121a) : -1);
                    return;
                }
                return;
            }
            if (c5176b != null && (!AbstractC5444k.m9023c(c5176b.f20867a.f13147m, c5176b2.f20867a.f13147m) || (C3616L.m6716a(c5176b.f20868b, c5176b2.f20868b) && !AbstractC5444k.m9023c(c5176b.f20869c, c5176b2.f20869c)))) {
                C2770w c2770w2 = c2743c.f9730b;
                c2770w2.m5057o().restartInput((View) c2770w2.f9798n);
                return;
            }
            int size2 = c2743c.f9738j.size();
            for (int i9 = 0; i9 < size2; i9++) {
                InputConnectionC2745E inputConnectionC2745E2 = (InputConnectionC2745E) ((WeakReference) c2743c.f9738j.get(i9)).get();
                if (inputConnectionC2745E2 != null) {
                    C5176B c5176b3 = c2743c.f9736h;
                    C2770w c2770w3 = c2743c.f9730b;
                    if (inputConnectionC2745E2.f9753k) {
                        inputConnectionC2745E2.f9749g = c5176b3;
                        if (inputConnectionC2745E2.f9751i) {
                            c2770w3.m5057o().updateExtractedText((View) c2770w3.f9798n, inputConnectionC2745E2.f9750h, AbstractC1957d.m4071f(c5176b3));
                        }
                        C3616L c3616l3 = c5176b3.f20869c;
                        int m6720e3 = c3616l3 != null ? C3616L.m6720e(c3616l3.f13121a) : -1;
                        C3616L c3616l4 = c5176b3.f20869c;
                        int m6719d2 = c3616l4 != null ? C3616L.m6719d(c3616l4.f13121a) : -1;
                        long j8 = c5176b3.f20868b;
                        c2770w3.m5057o().updateSelection((View) c2770w3.f9798n, C3616L.m6720e(j8), C3616L.m6719d(j8), m6720e3, m6719d2);
                    }
                }
            }
        }
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: d */
    public final void mo4932d() {
        m4938j(null);
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: e */
    public final void mo4933e() {
        InterfaceC1599e1 interfaceC1599e1;
        C2772y c2772y = this.f9776a;
        if (c2772y == null || (interfaceC1599e1 = (InterfaceC1599e1) AbstractC1382g.m3005f(c2772y, AbstractC1652w0.f5734n)) == null) {
            return;
        }
        ((C1655x0) interfaceC1599e1).m3564b();
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: f */
    public final void mo4934f(C5176B c5176b, C5200n c5200n, C0139m c0139m, C1798C c1798c) {
        m4938j(new C1890w0(c5176b, this, c5200n, c0139m, c1798c));
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: g */
    public final void mo4935g() {
        InterfaceC1599e1 interfaceC1599e1;
        C2772y c2772y = this.f9776a;
        if (c2772y == null || (interfaceC1599e1 = (InterfaceC1599e1) AbstractC1382g.m3005f(c2772y, AbstractC1652w0.f5734n)) == null) {
            return;
        }
        ((C1655x0) interfaceC1599e1).m3563a();
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: h */
    public final void mo4936h() {
        C7636F0 c7636f0 = this.f9777b;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f9777b = null;
        InterfaceC9494Q m4937i = m4937i();
        if (m4937i != null) {
            ((C9501Y) m4937i).m15740q();
        }
    }

    /* renamed from: i */
    public final InterfaceC9494Q m4937i() {
        C9501Y c9501y = this.f9779d;
        if (c9501y != null) {
            return c9501y;
        }
        if (!AbstractC1972e.f7121a) {
            return null;
        }
        C9501Y m15747a = AbstractC9502Z.m15747a(0, 2, EnumC8943a.f37470o);
        this.f9779d = m15747a;
        return m15747a;
    }

    /* renamed from: j */
    public final void m4938j(C1890w0 c1890w0) {
        C2772y c2772y = this.f9776a;
        if (c2772y == null) {
            return;
        }
        this.f9777b = c2772y.f31637y ? AbstractC7635F.m13243x(c2772y.m13357m0(), null, EnumC7633E.f31446p, new C2771x(c2772y, new C2753f(c1890w0, this, c2772y, null), null), 1) : null;
    }

    /* renamed from: k */
    public final void m4939k(C2772y c2772y) {
        if (this.f9776a == c2772y) {
            this.f9776a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + c2772y + " but was " + this.f9776a).toString());
    }
}
