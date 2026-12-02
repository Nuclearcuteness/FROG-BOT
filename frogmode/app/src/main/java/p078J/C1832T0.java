package p078J;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6071g;
import java.util.ArrayList;
import java.util.List;
import p000A.C0013n;
import p004A3.C0139m;
import p008B.AbstractC0254s;
import p008B.C0236j;
import p009B0.AbstractC0277H;
import p009B0.AbstractC0303t;
import p009B0.InterfaceC0301r;
import p020C2.C0444d;
import p020C2.C0445e;
import p026D.C0513u;
import p044F0.C1020d0;
import p062H0.C1355K;
import p070I0.AbstractC1652w0;
import p070I0.C1616k0;
import p121O0.AbstractC3225m;
import p137Q0.AbstractC3632m;
import p137Q0.C3608D;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3614J;
import p137Q0.C3622c;
import p137Q0.C3623d;
import p137Q0.C3625f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p277g0.C7365r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10334d;
import p359p0.C10535k;

/* renamed from: J.T0 */
/* loaded from: classes3.dex */
public final class C1832T0 {

    /* renamed from: a */
    public final C3625f f6558a;

    /* renamed from: b */
    public final C5136g0 f6559b = AbstractC5157r.m8564S(null, C5112U.f20651r);

    /* renamed from: c */
    public C3625f f6560c;

    /* renamed from: d */
    public final C7365r f6561d;

    public C1832T0(C3625f c3625f) {
        C3608D c3608d;
        this.f6558a = c3625f;
        C3622c c3622c = new C3622c(c3625f);
        List m6744a = c3625f.m6744a(c3625f.f13147m.length());
        int size = m6744a.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3623d c3623d = (C3623d) m6744a.get(i8);
            C3614J mo6750a = ((AbstractC3632m) c3623d.f13143a).mo6750a();
            if (mo6750a != null && (c3608d = mo6750a.f13111a) != null) {
                c3622c.m6738a(c3608d, c3623d.f13144b, c3623d.f13145c);
            }
        }
        this.f6560c = c3622c.m6743f();
        this.f6561d = new C7365r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r33v0, types: [W.q] */
    /* JADX WARN: Type inference failed for: r3v33, types: [i0.q] */
    /* renamed from: a */
    public final void m3880a(int i8, C5155q c5155q) {
        C10535k c10535k;
        boolean z8;
        ?? m16047N;
        C3612H c3612h;
        c5155q.m8509a0(1154651354);
        int i9 = (c5155q.m8524i(this) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1616k0 c1616k0 = (C1616k0) c5155q.m8530l(AbstractC1652w0.f5736p);
            C3625f c3625f = this.f6560c;
            List m6744a = c3625f.m6744a(c3625f.f13147m.length());
            int size = m6744a.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3623d c3623d = (C3623d) m6744a.get(i10);
                int i11 = c3623d.f13144b;
                int i12 = c3623d.f13145c;
                if (i11 != i12) {
                    c5155q.m8506Y(1383677450);
                    C3625f c3625f2 = this.f6560c;
                    C5136g0 c5136g0 = this.f6559b;
                    C3613I c3613i = (C3613I) c5136g0.getValue();
                    boolean m9023c = AbstractC5444k.m9023c(c3625f2, (c3613i == null || (c3612h = c3613i.f13105a) == null) ? null : c3612h.f13095a);
                    int i13 = c3623d.f13144b;
                    if (m9023c) {
                        C3613I c3613i2 = (C3613I) c5136g0.getValue();
                        if (c3613i2 != null) {
                            c10535k = c3613i2.m6708k(i13, i12);
                            C10334d m6699b = c3613i2.m6699b(i13);
                            c10535k.m17050h(AbstractC10102f.m16042I(c3613i2.m6703f(i13) == c3613i2.m6703f(i12) ? Math.min(c3613i2.m6699b(i12 - 1).f44135a, m6699b.f44135a) : 0.0f, m6699b.f44136b) ^ (-9223372034707292160L));
                        } else {
                            c10535k = null;
                        }
                    } else {
                        c10535k = null;
                    }
                    C0445e c0445e = c10535k != null ? new C0445e(16, c10535k) : null;
                    C7735n c7735n = C7735n.f31624m;
                    if (c0445e != null && (m16047N = AbstractC10102f.m16047N(c7735n, c0445e)) != 0) {
                        c7735n = m16047N;
                    }
                    Object m8497O = c5155q.m8497O();
                    Object obj = C5145l.f20694a;
                    if (m8497O == obj) {
                        m8497O = AbstractC10303E.m16463q(c5155q);
                    }
                    C0013n c0013n = (C0013n) m8497O;
                    InterfaceC7738q m10185a = AbstractC6071g.m10185a(c7735n.mo483j(new C1838W0(new C1827Q0(this, i13, i12))), c0013n);
                    InterfaceC0301r.f969a.getClass();
                    InterfaceC7738q m5612a = AbstractC3225m.m5612a(AbstractC0277H.m605j(m10185a, AbstractC0303t.f971b), false, C1859h.f6640y);
                    boolean m8524i = c5155q.m8524i(this) | c5155q.m8520g(c3623d) | c5155q.m8524i(c1616k0);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8524i || m8497O2 == obj) {
                        m8497O2 = new C1355K(this, c3623d, c1616k0, 1);
                        c5155q.m8525i0(m8497O2);
                    }
                    AbstractC0254s.m583a(AbstractC6065a.m10180f(m5612a, c0013n, null, null, null, (InterfaceC5040a) m8497O2, 252), c5155q, 0);
                    AbstractC3632m abstractC3632m = (AbstractC3632m) c3623d.f13143a;
                    C3614J mo6750a = abstractC3632m.mo6750a();
                    if (mo6750a == null || (mo6750a.f13111a == null && mo6750a.f13112b == null && mo6750a.f13113c == null && mo6750a.f13114d == null)) {
                        z8 = false;
                        c5155q.m8506Y(1386435086);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(1384566902);
                        Object m8497O3 = c5155q.m8497O();
                        if (m8497O3 == obj) {
                            m8497O3 = new C1864j0();
                            c5155q.m8525i0(m8497O3);
                        }
                        C1864j0 c1864j0 = (C1864j0) m8497O3;
                        Object m8497O4 = c5155q.m8497O();
                        if (m8497O4 == obj) {
                            m8497O4 = new C1828R0(c1864j0, c0013n, null);
                            c5155q.m8525i0(m8497O4);
                        }
                        AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q, c0013n);
                        Boolean valueOf = Boolean.valueOf((c1864j0.f6688a.m8389f() & 2) != 0);
                        C5130d0 c5130d0 = c1864j0.f6688a;
                        Boolean valueOf2 = Boolean.valueOf((c5130d0.m8389f() & 1) != 0);
                        Boolean valueOf3 = Boolean.valueOf((c5130d0.m8389f() & 4) != 0);
                        C3614J mo6750a2 = abstractC3632m.mo6750a();
                        C3608D c3608d = mo6750a2 != null ? mo6750a2.f13111a : null;
                        C3614J mo6750a3 = abstractC3632m.mo6750a();
                        C3608D c3608d2 = mo6750a3 != null ? mo6750a3.f13112b : null;
                        C3614J mo6750a4 = abstractC3632m.mo6750a();
                        C3608D c3608d3 = mo6750a4 != null ? mo6750a4.f13113c : null;
                        C3614J mo6750a5 = abstractC3632m.mo6750a();
                        Object[] objArr = {valueOf, valueOf2, valueOf3, c3608d, c3608d2, c3608d3, mo6750a5 != null ? mo6750a5.f13114d : null};
                        boolean m8524i2 = c5155q.m8524i(this) | c5155q.m8520g(c3623d);
                        Object m8497O5 = c5155q.m8497O();
                        if (m8524i2 || m8497O5 == obj) {
                            m8497O5 = new C0139m(this, c3623d, c1864j0, 6);
                            c5155q.m8525i0(m8497O5);
                        }
                        m3881b(objArr, (InterfaceC5042c) m8497O5, c5155q, (i9 << 6) & 896);
                        z8 = false;
                        c5155q.m8536q(false);
                    }
                    c5155q.m8536q(z8);
                } else {
                    c5155q.m8506Y(1386448974);
                    c5155q.m8536q(false);
                }
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0236j(this, i8, 5);
        }
    }

    /* renamed from: b */
    public final void m3881b(Object[] objArr, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        c5155q.m8509a0(-2083052099);
        int i9 = (i8 & 48) == 0 ? (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | i8 : i8;
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(this) ? 256 : 128;
        }
        c5155q.m8504W(-416686647, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i9 |= c5155q.m8524i(obj) ? 4 : 0;
        }
        c5155q.m8536q(false);
        if ((i9 & 14) == 0) {
            i9 |= 2;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0444d c0444d = new C0444d(2);
            ArrayList arrayList = c0444d.f1551n;
            arrayList.add(interfaceC5042c);
            c0444d.m1052h(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean m8524i = c5155q.m8524i(this) | ((i9 & 112) == 32);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C0513u(this, 9, interfaceC5042c);
                c5155q.m8525i0(m8497O);
            }
            AbstractC5157r.m8582f(array, (InterfaceC5042c) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1020d0(this, objArr, interfaceC5042c, i8, 1);
        }
    }
}
