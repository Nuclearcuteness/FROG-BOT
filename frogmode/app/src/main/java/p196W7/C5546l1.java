package p196W7;

/* renamed from: W7.l1 */
/* loaded from: classes3.dex */
public enum C5546l1 extends EnumC5549m1 {
    public C5546l1() {
        super("EndTagOpen", 8);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        boolean m9118B = c5511a.m9118B();
        C5530g0 c5530g0 = EnumC5549m1.f22341m;
        if (m9118B) {
            c5501v.m9111l(this);
            c5501v.m9107h("</");
            c5501v.m9114o(c5530g0);
        } else if (c5511a.m9124O()) {
            c5501v.m9103d(false);
            c5501v.m9114o(EnumC5549m1.f22359v);
        } else {
            if (c5511a.m9122J('>')) {
                c5501v.m9112m(this);
                c5501v.m9100a(c5530g0);
                return;
            }
            c5501v.m9112m(this);
            C5482L c5482l = c5501v.f22235m;
            c5482l.mo9077f();
            c5482l.m9078g('/');
            c5501v.m9114o(EnumC5549m1.f22331c0);
        }
    }
}
