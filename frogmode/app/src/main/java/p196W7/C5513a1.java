package p196W7;

/* renamed from: W7.a1 */
/* loaded from: classes3.dex */
public enum C5513a1 extends EnumC5549m1 {
    public C5513a1() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 60);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        if (m9133i == '\t' || m9133i == '\n' || m9133i == '\f' || m9133i == '\r' || m9133i == ' ') {
            return;
        }
        if (m9133i == '\"') {
            c5501v.m9112m(this);
            c5501v.m9114o(EnumC5549m1.f22364x0);
            return;
        }
        if (m9133i == '\'') {
            c5501v.m9112m(this);
            c5501v.m9114o(EnumC5549m1.f22366y0);
            return;
        }
        C5530g0 c5530g0 = EnumC5549m1.f22341m;
        if (m9133i == '>') {
            c5501v.m9109j();
            c5501v.m9114o(c5530g0);
        } else if (m9133i != 65535) {
            c5501v.m9112m(this);
            c5501v.f22234l.f22207h = true;
            c5501v.m9114o(EnumC5549m1.f22298A0);
        } else {
            c5501v.m9111l(this);
            c5501v.f22234l.f22207h = true;
            c5501v.m9109j();
            c5501v.m9114o(c5530g0);
        }
    }
}
