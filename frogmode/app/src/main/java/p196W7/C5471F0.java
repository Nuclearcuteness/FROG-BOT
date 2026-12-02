package p196W7;

/* renamed from: W7.F0 */
/* loaded from: classes3.dex */
public enum C5471F0 extends EnumC5549m1 {
    public C5471F0() {
        super("SelfClosingStartTag", 41);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        C5530g0 c5530g0 = EnumC5549m1.f22341m;
        if (m9133i == '>') {
            c5501v.f22232j.f22210f = true;
            c5501v.m9110k();
            c5501v.m9114o(c5530g0);
        } else if (m9133i == 65535) {
            c5501v.m9111l(this);
            c5501v.m9114o(c5530g0);
        } else {
            c5511a.m9130V();
            c5501v.m9112m(this);
            c5501v.m9114o(EnumC5549m1.f22322T);
        }
    }
}
