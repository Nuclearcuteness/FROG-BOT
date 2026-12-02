package p313j7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7691l;
import p293h7.InterfaceC7659R0;
import p340m7.AbstractC10223u;
import p340m7.AbstractC10224v;
import p340m7.C10225w;

/* renamed from: j7.b */
/* loaded from: classes.dex */
public final class C8944b implements InterfaceC7659R0 {

    /* renamed from: m */
    public Object f37472m = AbstractC8949g.f37507p;

    /* renamed from: n */
    public C7691l f37473n;

    /* renamed from: o */
    public final /* synthetic */ C8947e f37474o;

    public C8944b(C8947e c8947e) {
        this.f37474o = c8947e;
    }

    @Override // p293h7.InterfaceC7659R0
    /* renamed from: a */
    public final void mo13271a(AbstractC10223u abstractC10223u, int i8) {
        C7691l c7691l = this.f37473n;
        if (c7691l != null) {
            c7691l.mo13271a(abstractC10223u, i8);
        }
    }

    /* renamed from: b */
    public final Object m14912b(AbstractC3097c abstractC3097c) {
        C8955m c8955m;
        Boolean bool;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C8947e.f37486s;
        C8947e c8947e = this.f37474o;
        C8955m c8955m2 = (C8955m) atomicReferenceFieldUpdater.get(c8947e);
        while (!c8947e.m14946w()) {
            long andIncrement = C8947e.f37482o.getAndIncrement(c8947e);
            long j8 = AbstractC8949g.f37493b;
            long j9 = andIncrement / j8;
            int i8 = (int) (andIncrement % j8);
            if (c8955m2.f43611o != j9) {
                c8955m = c8947e.m14937m(j9, c8955m2);
                if (c8955m == null) {
                    continue;
                }
            } else {
                c8955m = c8955m2;
            }
            Object m14925H = c8947e.m14925H(c8955m, i8, andIncrement, null);
            C10225w c10225w = AbstractC8949g.f37504m;
            if (m14925H == c10225w) {
                throw new IllegalStateException("unreachable");
            }
            C10225w c10225w2 = AbstractC8949g.f37506o;
            if (m14925H != c10225w2) {
                if (m14925H != AbstractC8949g.f37505n) {
                    c8955m.m16313a();
                    this.f37472m = m14925H;
                    return Boolean.TRUE;
                }
                C8947e c8947e2 = this.f37474o;
                C7691l m13239t = AbstractC7635F.m13239t(AbstractC4759u.m7870L(abstractC3097c));
                try {
                    this.f37473n = m13239t;
                    Object m14925H2 = c8947e2.m14925H(c8955m, i8, andIncrement, this);
                    if (m14925H2 == c10225w) {
                        mo13271a(c8955m, i8);
                    } else {
                        if (m14925H2 == c10225w2) {
                            if (andIncrement < c8947e2.m14944t()) {
                                c8955m.m16313a();
                            }
                            C8955m c8955m3 = (C8955m) C8947e.f37486s.get(c8947e2);
                            while (true) {
                                if (c8947e2.m14946w()) {
                                    C7691l c7691l = this.f37473n;
                                    AbstractC5444k.m9025e(c7691l);
                                    this.f37473n = null;
                                    this.f37472m = AbstractC8949g.f37503l;
                                    Throwable m14939o = c8947e.m14939o();
                                    if (m14939o == null) {
                                        c7691l.mo623k(Boolean.FALSE);
                                    } else {
                                        c7691l.mo623k(AbstractC4759u.m7903z(m14939o));
                                    }
                                } else {
                                    long andIncrement2 = C8947e.f37482o.getAndIncrement(c8947e2);
                                    long j10 = AbstractC8949g.f37493b;
                                    long j11 = andIncrement2 / j10;
                                    int i9 = (int) (andIncrement2 % j10);
                                    if (c8955m3.f43611o != j11) {
                                        C8955m m14937m = c8947e2.m14937m(j11, c8955m3);
                                        if (m14937m != null) {
                                            c8955m3 = m14937m;
                                        }
                                    }
                                    Object m14925H3 = c8947e2.m14925H(c8955m3, i9, andIncrement2, this);
                                    if (m14925H3 == AbstractC8949g.f37504m) {
                                        mo13271a(c8955m3, i9);
                                        break;
                                    }
                                    if (m14925H3 == AbstractC8949g.f37506o) {
                                        if (andIncrement2 < c8947e2.m14944t()) {
                                            c8955m3.m16313a();
                                        }
                                    } else {
                                        if (m14925H3 == AbstractC8949g.f37505n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c8955m3.m16313a();
                                        this.f37472m = m14925H3;
                                        this.f37473n = null;
                                        bool = Boolean.TRUE;
                                    }
                                }
                            }
                        } else {
                            c8955m.m16313a();
                            this.f37472m = m14925H2;
                            this.f37473n = null;
                            bool = Boolean.TRUE;
                        }
                        m13239t.mo13291g(bool, null);
                    }
                    Object m13309t = m13239t.m13309t();
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    return m13309t;
                } catch (Throwable th) {
                    m13239t.m13299D();
                    throw th;
                }
            }
            if (andIncrement < c8947e.m14944t()) {
                c8955m.m16313a();
            }
            c8955m2 = c8955m;
        }
        this.f37472m = AbstractC8949g.f37503l;
        Throwable m14939o2 = c8947e.m14939o();
        if (m14939o2 == null) {
            return Boolean.FALSE;
        }
        int i10 = AbstractC10224v.f43612a;
        throw m14939o2;
    }

    /* renamed from: c */
    public final Object m14913c() {
        Object obj = this.f37472m;
        C10225w c10225w = AbstractC8949g.f37507p;
        if (obj == c10225w) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f37472m = c10225w;
        if (obj != AbstractC8949g.f37503l) {
            return obj;
        }
        Throwable m14941q = this.f37474o.m14941q();
        int i8 = AbstractC10224v.f43612a;
        throw m14941q;
    }
}
