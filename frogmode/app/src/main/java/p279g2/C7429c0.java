package p279g2;

import android.util.Pair;
import java.io.IOException;
import p003A2.C0034D;
import p003A2.C0039H;
import p003A2.C0105y;
import p003A2.InterfaceC0048Q;
import p021C3.RunnableC0450b;
import p055G2.RunnableC1237v;
import p228a5.RunnableC5951P0;
import p335m2.InterfaceC10133n;

/* renamed from: g2.c0 */
/* loaded from: classes3.dex */
public final class C7429c0 implements InterfaceC0048Q, InterfaceC10133n {

    /* renamed from: m */
    public final C7433e0 f30557m;

    /* renamed from: n */
    public final /* synthetic */ C7435f0 f30558n;

    public C7429c0(C7435f0 c7435f0, C7433e0 c7433e0) {
        this.f30558n = c7435f0;
        this.f30557m = c7433e0;
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: E */
    public final void mo128E(int i8, C0039H c0039h, C0034D c0034d) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7422Y(this, m12924b, c0034d, 0));
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: J */
    public final void mo129J(int i8, C0039H c0039h, C0034D c0034d) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7422Y(this, m12924b, c0034d, 1));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: M */
    public final void mo268M(int i8, C0039H c0039h, Exception exc) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC1237v(this, m12924b, exc, 11));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: a */
    public final void mo269a(int i8, C0039H c0039h) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7423Z(this, m12924b, 0));
        }
    }

    /* renamed from: b */
    public final Pair m12924b(int i8, C0039H c0039h) {
        C0039H c0039h2;
        C7433e0 c7433e0 = this.f30557m;
        C0039H c0039h3 = null;
        if (c0039h != null) {
            int i9 = 0;
            while (true) {
                if (i9 >= c7433e0.f30574c.size()) {
                    c0039h2 = null;
                    break;
                }
                if (((C0039H) c7433e0.f30574c.get(i9)).f80d == c0039h.f80d) {
                    Object obj = c7433e0.f30573b;
                    int i10 = C7459r0.f30745n;
                    c0039h2 = c0039h.m84a(Pair.create(obj, c0039h.f77a));
                    break;
                }
                i9++;
            }
            if (c0039h2 == null) {
                return null;
            }
            c0039h3 = c0039h2;
        }
        return Pair.create(Integer.valueOf(i8 + c7433e0.f30575d), c0039h3);
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: e */
    public final void mo130e(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d, int i9) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7427b0(this, m12924b, c0105y, c0034d, i9, 0));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: f */
    public final void mo272f(int i8, C0039H c0039h, int i9) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC0450b(this, m12924b, i9, 3));
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: g */
    public final void mo131g(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC5951P0(this, m12924b, c0105y, c0034d, iOException, z8));
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: h */
    public final void mo132h(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7425a0(this, m12924b, c0105y, c0034d, 0));
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: i */
    public final void mo133i(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7425a0(this, m12924b, c0105y, c0034d, 1));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: j */
    public final void mo273j(int i8, C0039H c0039h) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7423Z(this, m12924b, 2));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: w */
    public final void mo274w(int i8, C0039H c0039h) {
        Pair m12924b = m12924b(i8, c0039h);
        if (m12924b != null) {
            this.f30558n.f30603i.m9245f(new RunnableC7423Z(this, m12924b, 1));
        }
    }
}
