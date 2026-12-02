package p003A2;

import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p172U1.C4711s;
import p304j$.util.Objects;
import p335m2.C10132m;
import p335m2.InterfaceC10133n;

/* renamed from: A2.k */
/* loaded from: classes3.dex */
public final class C0077k implements InterfaceC0048Q, InterfaceC10133n {

    /* renamed from: m */
    public final Object f269m;

    /* renamed from: n */
    public C0047P f270n;

    /* renamed from: o */
    public C10132m f271o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC0081m f272p;

    public C0077k(AbstractC0081m abstractC0081m, Object obj) {
        this.f272p = abstractC0081m;
        this.f270n = abstractC0081m.m164b(null);
        this.f271o = new C10132m(abstractC0081m.f137p.f43385c, 0, null);
        this.f269m = obj;
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: E */
    public final void mo128E(int i8, C0039H c0039h, C0034D c0034d) {
        if (m270b(i8, c0039h)) {
            C0047P c0047p = this.f270n;
            C0034D m271c = m271c(c0034d, c0039h);
            C0039H c0039h2 = (C0039H) c0047p.f106o;
            c0039h2.getClass();
            c0047p.m108f(new C0044M(c0047p, c0039h2, m271c, 0));
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: J */
    public final void mo129J(int i8, C0039H c0039h, C0034D c0034d) {
        if (m270b(i8, c0039h)) {
            C0047P c0047p = this.f270n;
            C0034D m271c = m271c(c0034d, c0039h);
            c0047p.getClass();
            c0047p.m108f(new C0087p(c0047p, 1, m271c));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: M */
    public final void mo268M(int i8, C0039H c0039h, Exception exc) {
        if (m270b(i8, c0039h)) {
            this.f271o.m16251d(exc);
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: a */
    public final void mo269a(int i8, C0039H c0039h) {
        if (m270b(i8, c0039h)) {
            this.f271o.m16248a();
        }
    }

    /* renamed from: b */
    public final boolean m270b(int i8, C0039H c0039h) {
        C0039H c0039h2;
        Object obj = this.f269m;
        AbstractC0081m abstractC0081m = this.f272p;
        if (c0039h != null) {
            c0039h2 = abstractC0081m.mo66x(obj, c0039h);
            if (c0039h2 == null) {
                return false;
            }
        } else {
            c0039h2 = null;
        }
        int mo59A = abstractC0081m.mo59A(i8, obj);
        C0047P c0047p = this.f270n;
        if (c0047p.f105n != mo59A || !Objects.equals((C0039H) c0047p.f106o, c0039h2)) {
            this.f270n = new C0047P((CopyOnWriteArrayList) abstractC0081m.f136o.f107p, mo59A, c0039h2);
        }
        C10132m c10132m = this.f271o;
        if (c10132m.f43383a == mo59A && Objects.equals(c10132m.f43384b, c0039h2)) {
            return true;
        }
        this.f271o = new C10132m(abstractC0081m.f137p.f43385c, mo59A, c0039h2);
        return true;
    }

    /* renamed from: c */
    public final C0034D m271c(C0034D c0034d, C0039H c0039h) {
        AbstractC0081m abstractC0081m = this.f272p;
        Object obj = this.f269m;
        long j8 = c0034d.f70n;
        long mo67z = abstractC0081m.mo67z(j8, obj);
        long j9 = c0034d.f72p;
        long mo67z2 = abstractC0081m.mo67z(j9, obj);
        if (mo67z == j8 && mo67z2 == j9) {
            return c0034d;
        }
        return new C0034D(c0034d.f69m, c0034d.f71o, (C4711s) c0034d.f74r, c0034d.f73q, c0034d.f75s, mo67z, mo67z2);
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: e */
    public final void mo130e(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d, int i9) {
        if (m270b(i8, c0039h)) {
            C0047P c0047p = this.f270n;
            C0034D m271c = m271c(c0034d, c0039h);
            c0047p.getClass();
            c0047p.m108f(new C0041J(c0047p, c0105y, m271c, i9));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: f */
    public final void mo272f(int i8, C0039H c0039h, int i9) {
        if (m270b(i8, c0039h)) {
            this.f271o.m16250c(i9);
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: g */
    public final void mo131g(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        if (m270b(i8, c0039h)) {
            C0047P c0047p = this.f270n;
            C0034D m271c = m271c(c0034d, c0039h);
            c0047p.getClass();
            c0047p.m108f(new C0043L(c0047p, c0105y, m271c, iOException, z8));
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: h */
    public final void mo132h(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d) {
        if (m270b(i8, c0039h)) {
            C0047P c0047p = this.f270n;
            C0034D m271c = m271c(c0034d, c0039h);
            c0047p.getClass();
            c0047p.m108f(new C0042K(c0047p, c0105y, m271c, 1));
        }
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: i */
    public final void mo133i(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d) {
        if (m270b(i8, c0039h)) {
            C0047P c0047p = this.f270n;
            C0034D m271c = m271c(c0034d, c0039h);
            c0047p.getClass();
            c0047p.m108f(new C0042K(c0047p, c0105y, m271c, 0));
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: j */
    public final void mo273j(int i8, C0039H c0039h) {
        if (m270b(i8, c0039h)) {
            this.f271o.m16249b();
        }
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: w */
    public final void mo274w(int i8, C0039H c0039h) {
        if (m270b(i8, c0039h)) {
            this.f271o.m16252e();
        }
    }
}
