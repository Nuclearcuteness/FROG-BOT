package p432y;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.AbstractC6072a;
import p000A.C0013n;
import p001A0.C0023e;
import p001A0.C0026h;
import p004A3.C0143q;
import p009B0.C0293j;
import p009B0.C0305v;
import p009B0.C0307x;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p052G.C1174i;
import p062H0.AbstractC1382g;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1409t0;
import p102L6.EnumC2975a;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p195W6.AbstractC5444k;
import p244c1.InterfaceC6447b;
import p249c7.InterfaceC6566e;
import p290h4.C7572c;
import p293h7.AbstractC7635F;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p342n0.C10263v;
import p342n0.InterfaceC10251j;
import p342n0.InterfaceC10254m;
import p350o0.C10333c;
import p407v.C11405x;
import p408v0.C11424c;
import p415w.C11648S;
import p415w.EnumC11677k0;
import p415w.InterfaceC11693s0;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.InterfaceC12296d;

/* renamed from: y.C0 */
/* loaded from: classes.dex */
public final class C11943C0 extends AbstractC11975T implements InterfaceC1387i0, InterfaceC10254m, InterfaceC12296d, InterfaceC1409t0 {

    /* renamed from: J */
    public InterfaceC11693s0 f50452J;

    /* renamed from: K */
    public InterfaceC11990a0 f50453K;

    /* renamed from: L */
    public final C0023e f50454L;

    /* renamed from: M */
    public final C12026m0 f50455M;

    /* renamed from: N */
    public final C12025m f50456N;

    /* renamed from: O */
    public final C11959K0 f50457O;

    /* renamed from: P */
    public final C12041t0 f50458P;

    /* renamed from: Q */
    public final C12019k f50459Q;

    /* renamed from: R */
    public C11989a f50460R;

    /* renamed from: S */
    public C0143q f50461S;

    /* renamed from: T */
    public C11941B0 f50462T;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [y.a0] */
    /* JADX WARN: Type inference failed for: r8v0, types: [H0.o, java.lang.Object, y.C0] */
    public C11943C0(C0013n c0013n, InterfaceC11693s0 interfaceC11693s0, InterfaceC11998d interfaceC11998d, InterfaceC11990a0 interfaceC11990a0, EnumC11999d0 enumC11999d0, InterfaceC11945D0 interfaceC11945D0, boolean z8, boolean z9) {
        super(C12001e.f50661p, z8, c0013n, enumC11999d0);
        this.f50452J = interfaceC11693s0;
        this.f50453K = interfaceC11990a0;
        C0023e c0023e = new C0023e();
        this.f50454L = c0023e;
        C12026m0 c12026m0 = new C12026m0();
        c12026m0.f50766z = z8;
        m3093y0(c12026m0);
        this.f50455M = c12026m0;
        C12025m c12025m = new C12025m(new C11405x(new C0307x(AbstractC6072a.f24370c)));
        this.f50456N = c12025m;
        InterfaceC11693s0 interfaceC11693s02 = this.f50452J;
        ?? r10 = this.f50453K;
        C11959K0 c11959k0 = new C11959K0(interfaceC11945D0, interfaceC11693s02, r10 == 0 ? c12025m : r10, enumC11999d0, z9, c0023e);
        this.f50457O = c11959k0;
        C12041t0 c12041t0 = new C12041t0(c11959k0, z8);
        this.f50458P = c12041t0;
        C12019k c12019k = new C12019k(enumC11999d0, c11959k0, z9, interfaceC11998d);
        m3093y0(c12019k);
        this.f50459Q = c12019k;
        m3093y0(new C0026h(c12041t0, c0023e));
        m3093y0(new C10263v());
        C1174i c1174i = new C1174i();
        c1174i.f4006z = c12019k;
        m3093y0(c1174i);
        m3093y0(new C11648S(new C11424c(3, this)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    @Override // p432y.AbstractC11975T, p062H0.InterfaceC1405r0
    /* renamed from: B */
    public final void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        long j9;
        ?? r02 = c0293j.f953a;
        int size = r02.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                break;
            }
            if (((Boolean) this.f50593C.mo350c((C0305v) r02.get(i8))).booleanValue()) {
                super.mo629B(c0293j, enumC0294k, j8);
                break;
            }
            i8++;
        }
        if (enumC0294k == EnumC0294k.f958n && c0293j.f956d == 6) {
            ?? r8 = c0293j.f953a;
            int size2 = r8.size();
            for (int i9 = 0; i9 < size2; i9++) {
                if (((C0305v) r8.get(i9)).m706m()) {
                    return;
                }
            }
            AbstractC5444k.m9025e(this.f50460R);
            InterfaceC6447b interfaceC6447b = AbstractC1382g.m3016q(this).f4646E;
            C10333c c10333c = new C10333c(0L);
            int size3 = r8.size();
            int i10 = 0;
            while (true) {
                j9 = c10333c.f44133a;
                if (i10 >= size3) {
                    break;
                }
                c10333c = new C10333c(C10333c.m16537j(j9, ((C0305v) r8.get(i10)).m703j()));
                i10++;
            }
            AbstractC7635F.m13243x(m13357m0(), null, null, new C12053z0(this, C10333c.m16538k(-interfaceC6447b.mo627y(64), j9), null), 3);
            int size4 = r8.size();
            for (int i11 = 0; i11 < size4; i11++) {
                ((C0305v) r8.get(i11)).m695a();
            }
        }
    }

    @Override // p432y.AbstractC11975T
    /* renamed from: F0 */
    public final Object mo19176F0(C11970Q c11970q, C11973S c11973s) {
        EnumC11677k0 enumC11677k0 = EnumC11677k0.f49444n;
        C11959K0 c11959k0 = this.f50457O;
        Object m19194e = c11959k0.m19194e(enumC11677k0, new C12043u0(c11970q, c11959k0, null), c11973s);
        return m19194e == EnumC2975a.f10724m ? m19194e : C0900B.f3255a;
    }

    @Override // p432y.AbstractC11975T
    /* renamed from: H0 */
    public final void mo19178H0(long j8) {
        AbstractC7635F.m13243x(this.f50454L.m18c(), null, null, new C12045v0(this, j8, null), 3);
    }

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        AbstractC1382g.m3013n(this, new C7572c(6, this));
    }

    @Override // p432y.AbstractC11975T
    /* renamed from: I0 */
    public final boolean mo19179I0() {
        C11959K0 c11959k0 = this.f50457O;
        if (c11959k0.f50526a.mo960b()) {
            return true;
        }
        InterfaceC11693s0 interfaceC11693s0 = c11959k0.f50527b;
        return interfaceC11693s0 != null ? interfaceC11693s0.mo18899c() : false;
    }

    @Override // p442z0.InterfaceC12296d
    /* renamed from: O */
    public final boolean mo18895O(KeyEvent keyEvent) {
        long m16042I;
        if (!this.f50594D || ((!C12293a.m19504a(AbstractC12295c.m19544u(keyEvent), C12293a.f51951x) && !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51950w)) || AbstractC12295c.m19546w(keyEvent) != 2 || keyEvent.isCtrlPressed())) {
            return false;
        }
        boolean z8 = this.f50457O.f50529d == EnumC11999d0.f50656m;
        C12019k c12019k = this.f50459Q;
        if (z8) {
            int i8 = (int) (c12019k.f50741H & 4294967295L);
            m16042I = AbstractC10102f.m16042I(0.0f, C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51950w) ? i8 : -i8);
        } else {
            int i9 = (int) (c12019k.f50741H >> 32);
            m16042I = AbstractC10102f.m16042I(C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51950w) ? i9 : -i9, 0.0f);
        }
        AbstractC7635F.m13243x(m13357m0(), null, null, new C12049x0(this, m16042I, null), 3);
        return true;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final /* synthetic */ boolean mo1547a0() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        if (this.f50594D && (this.f50461S == null || this.f50462T == null)) {
            this.f50461S = new C0143q(16, this);
            this.f50462T = new C11941B0(this, null);
        }
        C0143q c0143q = this.f50461S;
        if (c0143q != null) {
            InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
            c3223k.m5610h(AbstractC3222j.f11599d, new C3213a(null, c0143q));
        }
        C11941B0 c11941b0 = this.f50462T;
        if (c11941b0 != null) {
            InterfaceC6566e[] interfaceC6566eArr2 = AbstractC3234v.f11684a;
            c3223k.m5610h(AbstractC3222j.f11600e, c11941b0);
        }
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

    @Override // p342n0.InterfaceC10254m
    /* renamed from: o */
    public final void mo2996o(InterfaceC10251j interfaceC10251j) {
        interfaceC10251j.mo3055d(false);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        AbstractC1382g.m3013n(this, new C7572c(6, this));
        this.f50460R = C11989a.f50637a;
    }

    @Override // p432y.AbstractC11975T
    /* renamed from: G0 */
    public final void mo19177G0(long j8) {
    }
}
