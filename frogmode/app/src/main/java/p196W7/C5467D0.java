package p196W7;

/* renamed from: W7.D0 */
/* loaded from: classes3.dex */
public enum C5467D0 extends EnumC5549m1 {
    public C5467D0() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        c5511a.m9127S();
        String m9138u = c5511a.m9138u(EnumC5549m1.f22304D0);
        if (m9138u.length() > 0) {
            c5501v.f22232j.f22213i.m18521y(m9138u);
        }
        int m9127S = c5511a.m9127S();
        char m9133i = c5511a.m9133i();
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.f22232j.m9080g((char) 65533, m9127S, c5511a.m9127S());
            return;
        }
        if (m9133i != ' ') {
            if (m9133i != '\"' && m9133i != '`') {
                C5530g0 c5530g0 = EnumC5549m1.f22341m;
                if (m9133i == 65535) {
                    c5501v.m9111l(this);
                    c5501v.m9114o(c5530g0);
                    return;
                }
                if (m9133i != '\t' && m9133i != '\n' && m9133i != '\f' && m9133i != '\r') {
                    if (m9133i == '&') {
                        int[] m9102c = c5501v.m9102c('>', true);
                        if (m9102c != null) {
                            c5501v.f22232j.m9081h(m9127S, c5511a.m9127S(), m9102c);
                            return;
                        } else {
                            c5501v.f22232j.m9080g('&', m9127S, c5511a.m9127S());
                            return;
                        }
                    }
                    if (m9133i != '\'') {
                        switch (m9133i) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                c5501v.m9110k();
                                c5501v.m9114o(c5530g0);
                                break;
                            default:
                                c5501v.f22232j.m9080g(m9133i, m9127S, c5511a.m9127S());
                                break;
                        }
                        return;
                    }
                }
            }
            c5501v.m9112m(this);
            c5501v.f22232j.m9080g(m9133i, m9127S, c5511a.m9127S());
            return;
        }
        c5501v.m9114o(EnumC5549m1.f22322T);
    }
}
