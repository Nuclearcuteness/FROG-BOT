package p196W7;

/* renamed from: W7.x0 */
/* loaded from: classes3.dex */
public enum C5571x0 extends EnumC5549m1 {
    public C5571x0() {
        super("AttributeName", 34);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        c5511a.m9127S();
        String m9138u = c5511a.m9138u(EnumC5549m1.f22302C0);
        AbstractC5492Q abstractC5492Q = c5501v.f22232j;
        abstractC5492Q.getClass();
        abstractC5492Q.f22212h.m18521y(m9138u.replace((char) 0, (char) 65533));
        char m9133i = c5511a.m9133i();
        C5573y0 c5573y0 = EnumC5549m1.f22324V;
        if (m9133i == '\t' || m9133i == '\n' || m9133i == '\f' || m9133i == '\r' || m9133i == ' ') {
            c5501v.m9114o(c5573y0);
            return;
        }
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
            switch (m9133i) {
                case '=':
                    c5501v.m9114o(EnumC5549m1.f22325W);
                    return;
                case '>':
                    c5501v.m9110k();
                    c5501v.m9114o(c5530g0);
                    return;
                case '?':
                    if (c5501v.f22229g == 2 && (c5501v.f22232j instanceof C5495S)) {
                        c5501v.m9114o(c5573y0);
                        return;
                    }
                    break;
            }
            c5501v.f22232j.f22212h.m18520w(m9133i);
            return;
        }
        c5501v.m9112m(this);
        c5501v.f22232j.f22212h.m18520w(m9133i);
    }
}
