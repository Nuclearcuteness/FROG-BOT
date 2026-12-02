package p196W7;

/* renamed from: W7.z0 */
/* loaded from: classes3.dex */
public enum C5575z0 extends EnumC5549m1 {
    public C5575z0() {
        super("BeforeAttributeValue", 36);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        C5467D0 c5467d0 = EnumC5549m1.f22328Z;
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.f22232j.m9080g((char) 65533, c5511a.m9127S() - 1, c5511a.m9127S());
            c5501v.m9114o(c5467d0);
            return;
        }
        if (m9133i != ' ') {
            if (m9133i == '\"') {
                c5501v.m9114o(EnumC5549m1.f22326X);
                return;
            }
            if (m9133i != '`') {
                C5530g0 c5530g0 = EnumC5549m1.f22341m;
                if (m9133i == 65535) {
                    c5501v.m9111l(this);
                    c5501v.m9110k();
                    c5501v.m9114o(c5530g0);
                    return;
                }
                if (m9133i == '\t' || m9133i == '\n' || m9133i == '\f' || m9133i == '\r') {
                    return;
                }
                if (m9133i == '&') {
                    c5511a.m9130V();
                    c5501v.m9114o(c5467d0);
                    return;
                }
                if (m9133i == '\'') {
                    c5501v.m9114o(EnumC5549m1.f22327Y);
                    return;
                }
                switch (m9133i) {
                    case '<':
                    case '=':
                        break;
                    case '>':
                        c5501v.m9112m(this);
                        c5501v.m9110k();
                        c5501v.m9114o(c5530g0);
                        break;
                    default:
                        c5511a.m9130V();
                        c5501v.m9114o(c5467d0);
                        break;
                }
                return;
            }
            c5501v.m9112m(this);
            c5501v.f22232j.m9080g(m9133i, c5511a.m9127S() - 1, c5511a.m9127S());
            c5501v.m9114o(c5467d0);
        }
    }
}
