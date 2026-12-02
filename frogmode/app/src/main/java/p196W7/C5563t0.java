package p196W7;

/* renamed from: W7.t0 */
/* loaded from: classes3.dex */
public enum C5563t0 extends EnumC5549m1 {
    public C5563t0() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        C5557q0 c5557q0 = EnumC5549m1.f22317O;
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.m9105f((char) 65533);
            c5501v.m9114o(c5557q0);
            return;
        }
        if (m9133i == '-') {
            c5501v.m9105f(m9133i);
            return;
        }
        if (m9133i == '<') {
            c5501v.m9105f(m9133i);
            c5501v.m9114o(EnumC5549m1.f22320R);
        } else if (m9133i == '>') {
            c5501v.m9105f(m9133i);
            c5501v.m9114o(EnumC5549m1.f22351r);
        } else if (m9133i != 65535) {
            c5501v.m9105f(m9133i);
            c5501v.m9114o(c5557q0);
        } else {
            c5501v.m9111l(this);
            c5501v.m9114o(EnumC5549m1.f22341m);
        }
    }
}
