package p196W7;

/* renamed from: W7.S0 */
/* loaded from: classes3.dex */
public enum C5496S0 extends EnumC5549m1 {
    public C5496S0() {
        super("DoctypeName", 53);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        if (c5511a.m9124O()) {
            c5501v.f22234l.f22203d.m18521y(c5511a.m9135m());
            return;
        }
        char m9133i = c5511a.m9133i();
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.f22234l.f22203d.m18520w((char) 65533);
            return;
        }
        if (m9133i != ' ') {
            C5530g0 c5530g0 = EnumC5549m1.f22341m;
            if (m9133i == '>') {
                c5501v.m9109j();
                c5501v.m9114o(c5530g0);
                return;
            }
            if (m9133i == 65535) {
                c5501v.m9111l(this);
                c5501v.f22234l.f22207h = true;
                c5501v.m9109j();
                c5501v.m9114o(c5530g0);
                return;
            }
            if (m9133i != '\t' && m9133i != '\n' && m9133i != '\f' && m9133i != '\r') {
                c5501v.f22234l.f22203d.m18520w(m9133i);
                return;
            }
        }
        c5501v.m9114o(EnumC5549m1.f22346o0);
    }
}
