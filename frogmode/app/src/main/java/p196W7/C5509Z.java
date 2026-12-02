package p196W7;

import p003A2.C0061c;

/* renamed from: W7.Z */
/* loaded from: classes3.dex */
public enum C5509Z extends EnumC5549m1 {
    public C5509Z() {
        super("RCDATAEndTagName", 12);
    }

    /* renamed from: e */
    public static void m9115e(C5501V c5501v, C5511a c5511a) {
        c5501v.m9107h("</");
        c5501v.m9107h(c5501v.f22228f.m18515V());
        c5511a.m9130V();
        c5501v.m9114o(EnumC5549m1.f22345o);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        if (c5511a.m9124O()) {
            String m9136q = c5511a.m9136q(new C0061c(23));
            c5501v.f22232j.m9082i(m9136q);
            c5501v.f22228f.m18521y(m9136q);
            return;
        }
        char m9133i = c5511a.m9133i();
        if (m9133i == '\t' || m9133i == '\n' || m9133i == '\f' || m9133i == '\r' || m9133i == ' ') {
            if (c5501v.m9113n()) {
                c5501v.m9114o(EnumC5549m1.f22322T);
                return;
            } else {
                m9115e(c5501v, c5511a);
                return;
            }
        }
        if (m9133i == '/') {
            if (c5501v.m9113n()) {
                c5501v.m9114o(EnumC5549m1.f22330b0);
                return;
            } else {
                m9115e(c5501v, c5511a);
                return;
            }
        }
        if (m9133i != '>') {
            m9115e(c5501v, c5511a);
        } else if (!c5501v.m9113n()) {
            m9115e(c5501v, c5511a);
        } else {
            c5501v.m9110k();
            c5501v.m9114o(EnumC5549m1.f22341m);
        }
    }
}
