package p415w;

import android.view.KeyEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p000A.C0009j;
import p000A.C0010k;
import p000A.C0013n;
import p000A.C0014o;
import p000A.C0015p;
import p005A4.AbstractC0165m;
import p009B0.AbstractC0276G;
import p009B0.C0283N;
import p009B0.C0293j;
import p009B0.EnumC0294k;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.InterfaceC1396n;
import p062H0.InterfaceC1405r0;
import p062H0.InterfaceC1409t0;
import p062H0.InterfaceC1415w0;
import p121O0.AbstractC3234v;
import p121O0.C3220h;
import p121O0.C3223k;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p290h4.C7572c;
import p293h7.AbstractC7635F;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10244c;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.InterfaceC12296d;

/* renamed from: w.k */
/* loaded from: classes.dex */
public abstract class AbstractC11676k extends AbstractC1398o implements InterfaceC1405r0, InterfaceC12296d, InterfaceC10244c, InterfaceC1409t0, InterfaceC1415w0 {

    /* renamed from: S */
    public static final C11656a f49425S = new C11656a(0);

    /* renamed from: B */
    public C0013n f49426B;

    /* renamed from: C */
    public InterfaceC11667f0 f49427C;

    /* renamed from: D */
    public String f49428D;

    /* renamed from: E */
    public C3220h f49429E;

    /* renamed from: F */
    public boolean f49430F;

    /* renamed from: G */
    public InterfaceC5040a f49431G;

    /* renamed from: I */
    public final C11645O f49433I;

    /* renamed from: J */
    public C0283N f49434J;

    /* renamed from: K */
    public InterfaceC1396n f49435K;

    /* renamed from: L */
    public C0015p f49436L;

    /* renamed from: M */
    public C0009j f49437M;

    /* renamed from: P */
    public C0013n f49440P;

    /* renamed from: Q */
    public boolean f49441Q;

    /* renamed from: R */
    public final C11656a f49442R;

    /* renamed from: H */
    public final C11640J f49432H = new C11640J();

    /* renamed from: N */
    public final LinkedHashMap f49438N = new LinkedHashMap();

    /* renamed from: O */
    public long f49439O = 0;

    public AbstractC11676k(C0013n c0013n, InterfaceC11667f0 interfaceC11667f0, boolean z8, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        this.f49426B = c0013n;
        this.f49427C = interfaceC11667f0;
        this.f49428D = str;
        this.f49429E = c3220h;
        this.f49430F = z8;
        this.f49431G = interfaceC5040a;
        this.f49433I = new C11645O(c0013n);
        C0013n c0013n2 = this.f49426B;
        this.f49440P = c0013n2;
        this.f49441Q = c0013n2 == null && this.f49427C != null;
        this.f49442R = f49425S;
    }

    @Override // p342n0.InterfaceC10244c
    /* renamed from: A */
    public final void mo2992A(EnumC10262u enumC10262u) {
        if (enumC10262u.m16368b()) {
            m18893E0();
        }
        if (this.f49430F) {
            this.f49433I.mo2992A(enumC10262u);
        }
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: B */
    public final void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        long j9 = ((j8 >> 33) << 32) | (((j8 << 32) >> 33) & 4294967295L);
        this.f49439O = AbstractC10102f.m16042I((int) (j9 >> 32), (int) (j9 & 4294967295L));
        m18893E0();
        if (this.f49430F && enumC0294k == EnumC0294k.f958n) {
            int i8 = c0293j.f956d;
            if (i8 == 4) {
                AbstractC7635F.m13243x(m13357m0(), null, null, new C11670h(this, null), 3);
            } else if (i8 == 5) {
                AbstractC7635F.m13243x(m13357m0(), null, null, new C11672i(this, null), 3);
            }
        }
        if (this.f49434J == null) {
            C11674j c11674j = new C11674j(this, null);
            C0293j c0293j2 = AbstractC0276G.f900a;
            C0283N c0283n = new C0283N(null, null, null, c11674j);
            m3093y0(c0283n);
            this.f49434J = c0283n;
        }
        C0283N c0283n2 = this.f49434J;
        if (c0283n2 != null) {
            c0283n2.mo629B(c0293j, enumC0294k, j8);
        }
    }

    /* renamed from: C0 */
    public abstract Object mo18869C0(C0283N c0283n, C11674j c11674j);

    /* renamed from: D0 */
    public final void m18892D0() {
        C0013n c0013n = this.f49426B;
        LinkedHashMap linkedHashMap = this.f49438N;
        if (c0013n != null) {
            C0015p c0015p = this.f49436L;
            if (c0015p != null) {
                c0013n.m8c(new C0014o(c0015p));
            }
            C0009j c0009j = this.f49437M;
            if (c0009j != null) {
                c0013n.m8c(new C0010k(c0009j));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                c0013n.m8c(new C0014o((C0015p) it.next()));
            }
        }
        this.f49436L = null;
        this.f49437M = null;
        linkedHashMap.clear();
    }

    /* renamed from: E0 */
    public final void m18893E0() {
        InterfaceC11667f0 interfaceC11667f0;
        if (this.f49435K == null && (interfaceC11667f0 = this.f49427C) != null) {
            if (this.f49426B == null) {
                this.f49426B = new C0013n();
            }
            this.f49433I.m18881B0(this.f49426B);
            C0013n c0013n = this.f49426B;
            AbstractC5444k.m9025e(c0013n);
            InterfaceC1396n mo7489b = interfaceC11667f0.mo7489b(c0013n);
            m3093y0(mo7489b);
            this.f49435K = mo7489b;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        if (r3.f49435K == null) goto L39;
     */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18894F0(C0013n c0013n, InterfaceC11667f0 interfaceC11667f0, boolean z8, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        boolean z9;
        InterfaceC1396n interfaceC1396n;
        boolean z10 = false;
        boolean z11 = true;
        if (AbstractC5444k.m9023c(this.f49440P, c0013n)) {
            z9 = false;
        } else {
            m18892D0();
            this.f49440P = c0013n;
            this.f49426B = c0013n;
            z9 = true;
        }
        if (!AbstractC5444k.m9023c(this.f49427C, interfaceC11667f0)) {
            this.f49427C = interfaceC11667f0;
            z9 = true;
        }
        boolean z12 = this.f49430F;
        C11645O c11645o = this.f49433I;
        if (z12 != z8) {
            InterfaceC1396n interfaceC1396n2 = this.f49432H;
            if (z8) {
                m3093y0(interfaceC1396n2);
                m3093y0(c11645o);
            } else {
                m3094z0(interfaceC1396n2);
                m3094z0(c11645o);
                m18892D0();
            }
            AbstractC1382g.m3011l(this);
            this.f49430F = z8;
        }
        if (!AbstractC5444k.m9023c(this.f49428D, str)) {
            this.f49428D = str;
            AbstractC1382g.m3011l(this);
        }
        if (!AbstractC5444k.m9023c(this.f49429E, c3220h)) {
            this.f49429E = c3220h;
            AbstractC1382g.m3011l(this);
        }
        this.f49431G = interfaceC5040a;
        boolean z13 = this.f49441Q;
        C0013n c0013n2 = this.f49440P;
        if (z13 != (c0013n2 == null && this.f49427C != null)) {
            if (c0013n2 == null && this.f49427C != null) {
                z10 = true;
            }
            this.f49441Q = z10;
            if (!z10) {
            }
        }
        z11 = z9;
        if (z11 && ((interfaceC1396n = this.f49435K) != null || !this.f49441Q)) {
            if (interfaceC1396n != null) {
                m3094z0(interfaceC1396n);
            }
            this.f49435K = null;
            m18893E0();
        }
        c11645o.m18881B0(this.f49426B);
    }

    @Override // p442z0.InterfaceC12296d
    /* renamed from: O */
    public final boolean mo18895O(KeyEvent keyEvent) {
        int m19544u;
        m18893E0();
        boolean z8 = this.f49430F;
        LinkedHashMap linkedHashMap = this.f49438N;
        if (z8) {
            int i8 = AbstractC11706z.f49542b;
            if (AbstractC12295c.m19546w(keyEvent) == 2 && ((m19544u = (int) (AbstractC12295c.m19544u(keyEvent) >> 32)) == 23 || m19544u == 66 || m19544u == 160)) {
                if (!linkedHashMap.containsKey(new C12293a(AbstractC10108l.m16107J(keyEvent.getKeyCode())))) {
                    C0015p c0015p = new C0015p(this.f49439O);
                    linkedHashMap.put(new C12293a(AbstractC10108l.m16107J(keyEvent.getKeyCode())), c0015p);
                    if (this.f49426B != null) {
                        AbstractC7635F.m13243x(m13357m0(), null, null, new C11666f(this, c0015p, null), 3);
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.f49430F) {
            int i9 = AbstractC11706z.f49542b;
            if (AbstractC12295c.m19546w(keyEvent) == 1) {
                int m19544u2 = (int) (AbstractC12295c.m19544u(keyEvent) >> 32);
                if (m19544u2 != 23 && m19544u2 != 66 && m19544u2 != 160) {
                    return false;
                }
                C0015p c0015p2 = (C0015p) linkedHashMap.remove(new C12293a(AbstractC10108l.m16107J(keyEvent.getKeyCode())));
                if (c0015p2 != null && this.f49426B != null) {
                    AbstractC7635F.m13243x(m13357m0(), null, null, new C11668g(this, c0015p2, null), 3);
                }
                this.f49431G.mo15a();
                return true;
            }
        }
        return false;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: S */
    public final /* synthetic */ boolean mo630S() {
        return false;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: U */
    public final /* synthetic */ void mo631U() {
        AbstractC0165m.m402n(this);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: W */
    public final void mo632W() {
        C0009j c0009j;
        C0013n c0013n = this.f49426B;
        if (c0013n != null && (c0009j = this.f49437M) != null) {
            c0013n.m8c(new C0010k(c0009j));
        }
        this.f49437M = null;
        C0283N c0283n = this.f49434J;
        if (c0283n != null) {
            c0283n.mo632W();
        }
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final boolean mo1547a0() {
        return true;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: g0 */
    public final /* synthetic */ void mo633g0() {
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        C3220h c3220h = this.f49429E;
        if (c3220h != null) {
            AbstractC3234v.m5639j(c3223k, c3220h.f11591a);
        }
        AbstractC3234v.m5634e(c3223k, this.f49428D, new C7572c(3, this));
        if (this.f49430F) {
            this.f49433I.mo1548i(c3223k);
        } else {
            AbstractC3234v.m5632c(c3223k);
        }
        mo2822B0(c3223k);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: l */
    public final /* synthetic */ void mo634l() {
        AbstractC0165m.m401m(this);
    }

    @Override // p442z0.InterfaceC12296d
    /* renamed from: n */
    public final boolean mo18896n(KeyEvent keyEvent) {
        return false;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p062H0.InterfaceC1415w0
    /* renamed from: q */
    public final Object mo19q() {
        return this.f49442R;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        if (!this.f49441Q) {
            m18893E0();
        }
        if (this.f49430F) {
            m3093y0(this.f49432H);
            m3093y0(this.f49433I);
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        m18892D0();
        if (this.f49440P == null) {
            this.f49426B = null;
        }
        InterfaceC1396n interfaceC1396n = this.f49435K;
        if (interfaceC1396n != null) {
            m3094z0(interfaceC1396n);
        }
        this.f49435K = null;
    }

    /* renamed from: B0 */
    public void mo2822B0(C3223k c3223k) {
    }
}
