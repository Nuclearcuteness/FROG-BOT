package p196W7;

/* renamed from: W7.y0 */
/* loaded from: classes3.dex */
public enum C5573y0 extends EnumC5549m1 {
    public C5573y0() {
        super("AfterAttributeName", 35);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        C5571x0 c5571x0 = EnumC5549m1.f22323U;
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.f22232j.f22212h.m18520w((char) 65533);
            c5501v.m9114o(c5571x0);
            return;
        }
        if (m9133i != ' ') {
            if (m9133i != '\"' && m9133i != '\'') {
                if (m9133i == '/') {
                    c5501v.m9114o(EnumC5549m1.f22330b0);
                    return;
                }
                C5530g0 c5530g0 = EnumC5549m1.f22341m;
                if (m9133i == 65535) {
                    c5501v.m9111l(this);
                    c5501v.m9114o(c5530g0);
                    return;
                }
                if (m9133i == '\t' || m9133i == '\n' || m9133i == '\f' || m9133i == '\r') {
                    return;
                }
                switch (m9133i) {
                    case '<':
                        break;
                    case '=':
                        c5501v.m9114o(EnumC5549m1.f22325W);
                        break;
                    case '>':
                        c5501v.m9110k();
                        c5501v.m9114o(c5530g0);
                        break;
                    default:
                        c5501v.f22232j.m9084k();
                        c5511a.m9130V();
                        c5501v.m9114o(c5571x0);
                        break;
                }
                return;
            }
            c5501v.m9112m(this);
            c5501v.f22232j.m9084k();
            c5501v.f22232j.f22212h.m18520w(m9133i);
            c5501v.m9114o(c5571x0);
        }
    }
}
