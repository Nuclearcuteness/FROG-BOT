package p196W7;

/* renamed from: W7.E0 */
/* loaded from: classes3.dex */
public enum C5469E0 extends EnumC5549m1 {
    public C5469E0() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        C5569w0 c5569w0 = EnumC5549m1.f22322T;
        if (m9133i == '\t' || m9133i == '\n' || m9133i == '\f' || m9133i == '\r' || m9133i == ' ') {
            c5501v.m9114o(c5569w0);
            return;
        }
        if (m9133i == '/') {
            c5501v.m9114o(EnumC5549m1.f22330b0);
            return;
        }
        C5530g0 c5530g0 = EnumC5549m1.f22341m;
        if (m9133i == 65535) {
            c5501v.m9111l(this);
            c5501v.m9114o(c5530g0);
        } else if (m9133i == '>') {
            c5501v.m9110k();
            c5501v.m9114o(c5530g0);
        } else {
            if (m9133i == '?' && (c5501v.f22232j instanceof C5495S)) {
                return;
            }
            c5511a.m9130V();
            c5501v.m9112m(this);
            c5501v.m9114o(c5569w0);
        }
    }
}
