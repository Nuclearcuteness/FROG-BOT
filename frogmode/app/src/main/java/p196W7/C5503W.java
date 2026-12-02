package p196W7;

import p003A2.C0061c;

/* renamed from: W7.W */
/* loaded from: classes3.dex */
public enum C5503W extends EnumC5549m1 {
    public C5503W() {
        super("TagName", 9);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        c5501v.f22232j.m9082i(c5511a.m9136q(new C0061c(23)));
        char m9133i = c5511a.m9133i();
        if (m9133i == 0) {
            c5501v.f22232j.m9082i(EnumC5549m1.f22306E0);
            return;
        }
        if (m9133i != ' ') {
            if (m9133i == '/') {
                c5501v.m9114o(EnumC5549m1.f22330b0);
                return;
            }
            C5530g0 c5530g0 = EnumC5549m1.f22341m;
            if (m9133i == '>') {
                c5501v.m9110k();
                c5501v.m9114o(c5530g0);
                return;
            }
            if (m9133i == 65535) {
                c5501v.m9111l(this);
                c5501v.m9114o(c5530g0);
                return;
            } else if (m9133i != '\t' && m9133i != '\n' && m9133i != '\f' && m9133i != '\r') {
                AbstractC5492Q abstractC5492Q = c5501v.f22232j;
                abstractC5492Q.getClass();
                abstractC5492Q.m9082i(String.valueOf(m9133i));
                return;
            }
        }
        c5501v.m9114o(EnumC5549m1.f22322T);
    }
}
