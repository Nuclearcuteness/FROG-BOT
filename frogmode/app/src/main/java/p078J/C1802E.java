package p078J;

import p041E6.C0900B;
import p052G.C1168c;
import p112N.C3117N;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.C5177C;
import p189W0.C5200n;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.EnumC10262u;

/* renamed from: J.E */
/* loaded from: classes3.dex */
public final class C1802E extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C1860h0 f6439n;

    /* renamed from: o */
    public final /* synthetic */ boolean f6440o;

    /* renamed from: p */
    public final /* synthetic */ C5177C f6441p;

    /* renamed from: q */
    public final /* synthetic */ C5176B f6442q;

    /* renamed from: r */
    public final /* synthetic */ C5200n f6443r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5207u f6444s;

    /* renamed from: t */
    public final /* synthetic */ C3117N f6445t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC7631D f6446u;

    /* renamed from: v */
    public final /* synthetic */ C1168c f6447v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1802E(C1860h0 c1860h0, boolean z8, C5177C c5177c, C5176B c5176b, C5200n c5200n, InterfaceC5207u interfaceC5207u, C3117N c3117n, InterfaceC7631D interfaceC7631D, C1168c c1168c) {
        super(1);
        this.f6439n = c1860h0;
        this.f6440o = z8;
        this.f6441p = c5177c;
        this.f6442q = c5176b;
        this.f6443r = c5200n;
        this.f6444s = interfaceC5207u;
        this.f6445t = c3117n;
        this.f6446u = interfaceC7631D;
        this.f6447v = c1168c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C1825P0 m3921d;
        EnumC10262u enumC10262u = (EnumC10262u) obj;
        C1860h0 c1860h0 = this.f6439n;
        if (c1860h0.m3919b() != enumC10262u.m16368b()) {
            c1860h0.f6647f.setValue(Boolean.valueOf(enumC10262u.m16368b()));
            boolean m3919b = c1860h0.m3919b();
            InterfaceC5207u interfaceC5207u = this.f6444s;
            C5176B c5176b = this.f6442q;
            if (m3919b && this.f6440o) {
                AbstractC1852d0.m3906i(this.f6441p, c1860h0, c5176b, this.f6443r, interfaceC5207u);
            } else {
                AbstractC1852d0.m3903f(c1860h0);
            }
            if (enumC10262u.m16368b() && (m3921d = c1860h0.m3921d()) != null) {
                AbstractC7635F.m13243x(this.f6446u, null, null, new C1800D(this.f6447v, c5176b, c1860h0, m3921d, interfaceC5207u, null), 3);
            }
            if (!enumC10262u.m16368b()) {
                this.f6445t.m5515e(null);
            }
        }
        return C0900B.f3255a;
    }
}
