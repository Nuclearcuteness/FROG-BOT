package p196W7;

/* renamed from: W7.T0 */
/* loaded from: classes3.dex */
public enum C5498T0 extends EnumC5549m1 {
    public C5498T0() {
        super("AfterDoctypeName", 54);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        boolean m9118B = c5511a.m9118B();
        C5530g0 c5530g0 = EnumC5549m1.f22341m;
        if (m9118B) {
            c5501v.m9111l(this);
            c5501v.f22234l.f22207h = true;
            c5501v.m9109j();
            c5501v.m9114o(c5530g0);
            return;
        }
        if (c5511a.m9123M('\t', '\n', '\r', '\f', ' ')) {
            c5511a.m9131b();
            return;
        }
        if (c5511a.m9122J('>')) {
            c5501v.m9109j();
            c5501v.m9100a(c5530g0);
            return;
        }
        if (c5511a.m9121H("PUBLIC")) {
            c5501v.f22234l.f22204e = "PUBLIC";
            c5501v.m9114o(EnumC5549m1.f22348p0);
        } else if (c5511a.m9121H("SYSTEM")) {
            c5501v.f22234l.f22204e = "SYSTEM";
            c5501v.m9114o(EnumC5549m1.f22360v0);
        } else {
            c5501v.m9112m(this);
            c5501v.f22234l.f22207h = true;
            c5501v.m9100a(EnumC5549m1.f22298A0);
        }
    }
}
