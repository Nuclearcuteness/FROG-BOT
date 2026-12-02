package p078J;

import p004A3.C0137k;
import p004A3.C0146t;
import p041E6.C0900B;
import p112N.C3117N;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p137Q0.C3616L;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.C5184J;
import p189W0.C5199m;
import p189W0.C5200n;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;
import p342n0.C10257p;

/* renamed from: J.J */
/* loaded from: classes3.dex */
public final class C1812J extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C5184J f6492n;

    /* renamed from: o */
    public final /* synthetic */ C5176B f6493o;

    /* renamed from: p */
    public final /* synthetic */ boolean f6494p;

    /* renamed from: q */
    public final /* synthetic */ boolean f6495q;

    /* renamed from: r */
    public final /* synthetic */ C5200n f6496r;

    /* renamed from: s */
    public final /* synthetic */ C1860h0 f6497s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5207u f6498t;

    /* renamed from: u */
    public final /* synthetic */ C3117N f6499u;

    /* renamed from: v */
    public final /* synthetic */ C10257p f6500v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1812J(C5184J c5184j, C5176B c5176b, boolean z8, boolean z9, C5200n c5200n, C1860h0 c1860h0, InterfaceC5207u interfaceC5207u, C3117N c3117n, C10257p c10257p) {
        super(1);
        this.f6492n = c5184j;
        this.f6493o = c5176b;
        this.f6494p = z8;
        this.f6495q = z9;
        this.f6496r = c5200n;
        this.f6497s = c1860h0;
        this.f6498t = interfaceC5207u;
        this.f6499u = c3117n;
        this.f6500v = c10257p;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3223k c3223k = (C3223k) obj;
        C5184J c5184j = this.f6492n;
        InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
        C3235w c3235w = C3231s.f11679x;
        InterfaceC6566e[] interfaceC6566eArr2 = AbstractC3234v.f11684a;
        InterfaceC6566e interfaceC6566e = interfaceC6566eArr2[16];
        c3235w.m5642a(c3223k, c5184j.f20898a);
        C5176B c5176b = this.f6493o;
        C3235w c3235w2 = C3231s.f11680y;
        InterfaceC6566e interfaceC6566e2 = interfaceC6566eArr2[17];
        long j8 = c5176b.f20868b;
        c3235w2.m5642a(c3223k, new C3616L(j8));
        boolean z8 = this.f6494p;
        if (!z8) {
            AbstractC3234v.m5632c(c3223k);
        }
        C0900B c0900b = C0900B.f3255a;
        boolean z9 = this.f6495q;
        if (z9) {
            c3223k.m5610h(C3231s.f11651C, c0900b);
        }
        C3235w c3235w3 = C3231s.f11654F;
        InterfaceC6566e interfaceC6566e3 = interfaceC6566eArr2[23];
        c3235w3.m5642a(c3223k, Boolean.valueOf(z8));
        C1860h0 c1860h0 = this.f6497s;
        AbstractC3234v.m5633d(c3223k, new C1798C(c1860h0, 2));
        if (z8) {
            c3223k.m5610h(AbstractC3222j.f11604i, new C3213a(null, new C1798C(c1860h0, c3223k)));
            c3223k.m5610h(AbstractC3222j.f11608m, new C3213a(null, new C0146t(z8, c1860h0, c3223k, c5176b)));
        }
        InterfaceC5207u interfaceC5207u = this.f6498t;
        C3117N c3117n = this.f6499u;
        c3223k.m5610h(AbstractC3222j.f11603h, new C3213a(null, new C1810I(interfaceC5207u, this.f6494p, c5176b, c3117n, c1860h0)));
        C5200n c5200n = this.f6496r;
        int i8 = c5200n.f20945e;
        C0137k c0137k = new C0137k(c1860h0, 8, c5200n);
        c3223k.m5610h(C3231s.f11681z, new C5199m(i8));
        c3223k.m5610h(AbstractC3222j.f11609n, new C3213a(null, c0137k));
        AbstractC3234v.m5634e(c3223k, null, new C0137k(c1860h0, 9, this.f6500v));
        c3223k.m5610h(AbstractC3222j.f11598c, new C3213a(null, new C1808H(c3117n, 1)));
        if (!C3616L.m6717b(j8) && !z9) {
            c3223k.m5610h(AbstractC3222j.f11610o, new C3213a(null, new C1808H(c3117n, 2)));
            if (z8) {
                c3223k.m5610h(AbstractC3222j.f11611p, new C3213a(null, new C1808H(c3117n, 3)));
            }
        }
        if (z8) {
            c3223k.m5610h(AbstractC3222j.f11612q, new C3213a(null, new C1808H(c3117n, 0)));
        }
        return c0900b;
    }
}
