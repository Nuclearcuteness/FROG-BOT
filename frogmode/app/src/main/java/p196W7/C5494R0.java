package p196W7;

/* renamed from: W7.R0 */
/* loaded from: classes3.dex */
public enum C5494R0 extends EnumC5549m1 {
    public C5494R0() {
        super("BeforeDoctypeName", 52);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        boolean m9124O = c5511a.m9124O();
        C5496S0 c5496s0 = EnumC5549m1.f22344n0;
        if (m9124O) {
            c5501v.f22234l.mo9077f();
            c5501v.m9114o(c5496s0);
            return;
        }
        char m9133i = c5511a.m9133i();
        if (m9133i == 0) {
            c5501v.m9112m(this);
            C5484M c5484m = c5501v.f22234l;
            c5484m.mo9077f();
            c5484m.f22203d.m18520w((char) 65533);
            c5501v.m9114o(c5496s0);
            return;
        }
        if (m9133i != ' ') {
            if (m9133i == 65535) {
                c5501v.m9111l(this);
                C5484M c5484m2 = c5501v.f22234l;
                c5484m2.mo9077f();
                c5484m2.f22207h = true;
                c5501v.m9109j();
                c5501v.m9114o(EnumC5549m1.f22341m);
                return;
            }
            if (m9133i == '\t' || m9133i == '\n' || m9133i == '\f' || m9133i == '\r') {
                return;
            }
            c5501v.f22234l.mo9077f();
            c5501v.f22234l.f22203d.m18520w(m9133i);
            c5501v.m9114o(c5496s0);
        }
    }
}
