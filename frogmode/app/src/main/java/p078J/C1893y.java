package p078J;

import p000A.C0013n;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p112N.C3117N;
import p162T.AbstractC4300S2;
import p162T.C4231D2;
import p162T.C4312V2;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: J.y */
/* loaded from: classes3.dex */
public final class C1893y extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f6822n = 0;

    /* renamed from: o */
    public final /* synthetic */ boolean f6823o;

    /* renamed from: p */
    public final /* synthetic */ int f6824p;

    /* renamed from: q */
    public final /* synthetic */ Object f6825q;

    /* renamed from: r */
    public final /* synthetic */ Object f6826r;

    /* renamed from: s */
    public final /* synthetic */ Object f6827s;

    /* renamed from: t */
    public final /* synthetic */ Object f6828t;

    /* renamed from: u */
    public final /* synthetic */ Object f6829u;

    /* renamed from: v */
    public final /* synthetic */ Object f6830v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1893y(C3117N c3117n, C1860h0 c1860h0, boolean z8, InterfaceC5042c interfaceC5042c, C5176B c5176b, InterfaceC5207u interfaceC5207u, InterfaceC6447b interfaceC6447b, int i8) {
        super(2);
        this.f6825q = c3117n;
        this.f6826r = c1860h0;
        this.f6823o = z8;
        this.f6827s = (AbstractC5445l) interfaceC5042c;
        this.f6828t = c5176b;
        this.f6829u = interfaceC5207u;
        this.f6830v = interfaceC6447b;
        this.f6824p = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00dd, code lost:
    
        if (r3 != false) goto L30;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f6822n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C5176B c5176b = (C5176B) this.f6828t;
                    InterfaceC5207u interfaceC5207u = (InterfaceC5207u) this.f6829u;
                    C1860h0 c1860h0 = (C1860h0) this.f6826r;
                    C1891x c1891x = new C1891x(c1860h0, (AbstractC5445l) this.f6827s, c5176b, interfaceC5207u, (InterfaceC6447b) this.f6830v, this.f6824p);
                    C7735n c7735n = C7735n.f31624m;
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c1891x);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    boolean z8 = true;
                    c5155q.m8536q(true);
                    EnumC1837W m3918a = c1860h0.m3918a();
                    EnumC1837W enumC1837W = EnumC1837W.f6573m;
                    boolean z9 = this.f6823o;
                    if (m3918a != enumC1837W && c1860h0.m3920c() != null) {
                        InterfaceC1041r m3920c = c1860h0.m3920c();
                        AbstractC5444k.m9025e(m3920c);
                        if (m3920c.mo2095u()) {
                        }
                    }
                    z8 = false;
                    C3117N c3117n = (C3117N) this.f6825q;
                    AbstractC1852d0.m3902e(c3117n, z8, c5155q, 0);
                    if (c1860h0.m3918a() == EnumC1837W.f6575o && z9) {
                        c5155q.m8506Y(-2032274);
                        AbstractC1852d0.m3901d(c3117n, c5155q, 0);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1955394);
                        c5155q.m8536q(false);
                    }
                }
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f6824p | 1);
                C6928a c6928a = (C6928a) this.f6829u;
                C6928a c6928a2 = (C6928a) this.f6830v;
                C4312V2 c4312v2 = (C4312V2) this.f6825q;
                C4231D2 c4231d2 = (C4231D2) this.f6827s;
                C0013n c0013n = (C0013n) this.f6828t;
                AbstractC4300S2.m7444c(c4312v2, (InterfaceC7738q) this.f6826r, this.f6823o, c4231d2, c0013n, c6928a, c6928a2, (C5155q) obj, m8587h0);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1893y(C4312V2 c4312v2, InterfaceC7738q interfaceC7738q, boolean z8, C4231D2 c4231d2, C0013n c0013n, C6928a c6928a, C6928a c6928a2, int i8) {
        super(2);
        this.f6825q = c4312v2;
        this.f6826r = interfaceC7738q;
        this.f6823o = z8;
        this.f6827s = c4231d2;
        this.f6828t = c0013n;
        this.f6829u = c6928a;
        this.f6830v = c6928a2;
        this.f6824p = i8;
    }
}
