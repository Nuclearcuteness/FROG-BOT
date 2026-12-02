package p196W7;

/* renamed from: W7.k0 */
/* loaded from: classes3.dex */
public enum C5542k0 extends EnumC5549m1 {
    public C5542k0() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        if (c5511a.m9118B()) {
            c5501v.m9111l(this);
            c5501v.m9114o(EnumC5549m1.f22341m);
            return;
        }
        char m9133i = c5511a.m9133i();
        C5539j0 c5539j0 = EnumC5549m1.f22310H;
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.m9105f((char) 65533);
            c5501v.m9114o(c5539j0);
        } else if (m9133i == '-') {
            c5501v.m9105f(m9133i);
            c5501v.m9114o(EnumC5549m1.f22312J);
        } else if (m9133i == '<') {
            c5501v.m9114o(EnumC5549m1.f22313K);
        } else {
            c5501v.m9105f(m9133i);
            c5501v.m9114o(c5539j0);
        }
    }
}
