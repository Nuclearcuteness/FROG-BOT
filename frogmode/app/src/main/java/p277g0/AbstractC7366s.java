package p277g0;

import java.util.Collection;
import p004A3.C0143q;
import p050F6.AbstractC1147p;
import p125O4.C3424o0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p247c4.C6491A;
import p384s.C10812C;

/* renamed from: g0.s */
/* loaded from: classes.dex */
public abstract class AbstractC7366s {

    /* renamed from: a */
    public static final Object f30201a = new Object();

    /* renamed from: a */
    public static final void m12740a(int i8, int i9) {
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException("index (" + i8 + ") is out of bound of [0, " + i9 + ')');
        }
    }

    /* renamed from: b */
    public static final int m12741b(int[] iArr, int i8) {
        int length = iArr.length - 1;
        int i9 = 0;
        while (i9 <= length) {
            int i10 = (i9 + length) >>> 1;
            int i11 = iArr[i10];
            if (i8 > i11) {
                i9 = i10 + 1;
            } else {
                if (i8 >= i11) {
                    return i10;
                }
                length = i10 - 1;
            }
        }
        return -(i9 + 1);
    }

    /* renamed from: c */
    public static AbstractC7354g m12742c() {
        return (AbstractC7354g) AbstractC7361n.f30184a.m11304u();
    }

    /* renamed from: d */
    public static AbstractC7354g m12743d(AbstractC7354g abstractC7354g) {
        if (abstractC7354g instanceof C7346F) {
            C7346F c7346f = (C7346F) abstractC7354g;
            if (c7346f.f30139t == AbstractC5157r.m8549D()) {
                c7346f.f30137r = null;
                return abstractC7354g;
            }
        }
        if (abstractC7354g instanceof C7347G) {
            C7347G c7347g = (C7347G) abstractC7354g;
            if (c7347g.f30143h == AbstractC5157r.m8549D()) {
                c7347g.f30142g = null;
                return abstractC7354g;
            }
        }
        AbstractC7354g m12718h = AbstractC7361n.m12718h(abstractC7354g, null, false);
        m12718h.m12705j();
        return m12718h;
    }

    /* renamed from: e */
    public static Object m12744e(InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c) {
        AbstractC7354g c7346f;
        if (interfaceC5042c == null) {
            return interfaceC5040a.mo15a();
        }
        AbstractC7354g abstractC7354g = (AbstractC7354g) AbstractC7361n.f30184a.m11304u();
        if (abstractC7354g instanceof C7346F) {
            C7346F c7346f2 = (C7346F) abstractC7354g;
            if (c7346f2.f30139t == AbstractC5157r.m8549D()) {
                InterfaceC5042c interfaceC5042c2 = c7346f2.f30137r;
                InterfaceC5042c interfaceC5042c3 = c7346f2.f30138s;
                try {
                    ((C7346F) abstractC7354g).f30137r = AbstractC7361n.m12722l(interfaceC5042c, interfaceC5042c2, true);
                    ((C7346F) abstractC7354g).f30138s = interfaceC5042c3;
                    return interfaceC5040a.mo15a();
                } finally {
                    c7346f2.f30137r = interfaceC5042c2;
                    c7346f2.f30138s = interfaceC5042c3;
                }
            }
        }
        if (abstractC7354g == null || (abstractC7354g instanceof C7350c)) {
            c7346f = new C7346F(abstractC7354g instanceof C7350c ? (C7350c) abstractC7354g : null, interfaceC5042c, null, true, false);
        } else {
            if (interfaceC5042c == null) {
                return interfaceC5040a.mo15a();
            }
            c7346f = abstractC7354g.mo12692t(interfaceC5042c);
        }
        try {
            AbstractC7354g m12705j = c7346f.m12705j();
            try {
                Object mo15a = interfaceC5040a.mo15a();
                AbstractC7354g.m12703p(m12705j);
                return mo15a;
            } catch (Throwable th) {
                AbstractC7354g.m12703p(m12705j);
                throw th;
            }
        } finally {
            c7346f.mo12678c();
        }
    }

    /* renamed from: f */
    public static C3424o0 m12745f(C0143q c0143q) {
        C6491A c6491a = AbstractC7361n.f30184a;
        AbstractC7361n.m12716f(C7359l.f30180p);
        synchronized (AbstractC7361n.f30185b) {
            AbstractC7361n.f30190g = AbstractC1147p.m2318d1((Collection) AbstractC7361n.f30190g, c0143q);
        }
        return new C3424o0(c0143q);
    }

    /* renamed from: g */
    public static void m12746g(AbstractC7354g abstractC7354g, AbstractC7354g abstractC7354g2, InterfaceC5042c interfaceC5042c) {
        if (abstractC7354g != abstractC7354g2) {
            abstractC7354g2.getClass();
            AbstractC7354g.m12703p(abstractC7354g);
            abstractC7354g2.mo12678c();
        } else if (abstractC7354g instanceof C7346F) {
            ((C7346F) abstractC7354g).f30137r = interfaceC5042c;
        } else if (abstractC7354g instanceof C7347G) {
            ((C7347G) abstractC7354g).f30142g = interfaceC5042c;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC7354g).toString());
        }
    }

    /* renamed from: h */
    public static void m12747h() {
        boolean z8;
        synchronized (AbstractC7361n.f30185b) {
            C10812C c10812c = ((C7349b) AbstractC7361n.f30192i.get()).f30151h;
            z8 = false;
            if (c10812c != null) {
                if (c10812c.m17358h()) {
                    z8 = true;
                }
            }
        }
        if (z8) {
            AbstractC7361n.m12711a();
        }
    }
}
