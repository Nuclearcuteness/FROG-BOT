package p196W7;

/* renamed from: W7.K0 */
/* loaded from: classes3.dex */
public enum C5481K0 extends EnumC5549m1 {
    public C5481K0() {
        super("CommentStartDash", 46);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        C5483L0 c5483l0 = EnumC5549m1.f22336h0;
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.f22235m.m9078g((char) 65533);
            c5501v.m9114o(c5483l0);
            return;
        }
        if (m9133i == '-') {
            c5501v.m9114o(EnumC5549m1.f22338j0);
            return;
        }
        C5530g0 c5530g0 = EnumC5549m1.f22341m;
        if (m9133i == '>') {
            c5501v.m9112m(this);
            c5501v.m9108i();
            c5501v.m9114o(c5530g0);
        } else if (m9133i != 65535) {
            c5501v.f22235m.m9078g(m9133i);
            c5501v.m9114o(c5483l0);
        } else {
            c5501v.m9111l(this);
            c5501v.m9108i();
            c5501v.m9114o(c5530g0);
        }
    }
}
