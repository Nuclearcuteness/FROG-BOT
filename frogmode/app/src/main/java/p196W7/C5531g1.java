package p196W7;

/* renamed from: W7.g1 */
/* loaded from: classes3.dex */
public enum C5531g1 extends EnumC5549m1 {
    public C5531g1() {
        super("BogusDoctype", 66);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        C5530g0 c5530g0 = EnumC5549m1.f22341m;
        if (m9133i == '>') {
            c5501v.m9109j();
            c5501v.m9114o(c5530g0);
        } else {
            if (m9133i != 65535) {
                return;
            }
            c5501v.m9109j();
            c5501v.m9114o(c5530g0);
        }
    }
}
