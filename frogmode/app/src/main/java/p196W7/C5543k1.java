package p196W7;

/* renamed from: W7.k1 */
/* loaded from: classes3.dex */
public enum C5543k1 extends EnumC5549m1 {
    public C5543k1() {
        super("TagOpen", 7);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9117A = c5511a.m9117A();
        if (m9117A == '!') {
            c5501v.m9100a(EnumC5549m1.f22332d0);
            return;
        }
        if (m9117A == '/') {
            c5501v.m9100a(EnumC5549m1.f22357u);
            return;
        }
        if (m9117A == '?') {
            if (c5501v.f22229g == 2) {
                c5501v.m9100a(EnumC5549m1.f22333e0);
                return;
            } else {
                c5501v.f22235m.mo9077f();
                c5501v.m9114o(EnumC5549m1.f22331c0);
                return;
            }
        }
        if (c5511a.m9124O()) {
            c5501v.m9103d(true);
            c5501v.m9114o(EnumC5549m1.f22359v);
        } else {
            c5501v.m9112m(this);
            c5501v.m9105f('<');
            c5501v.m9114o(EnumC5549m1.f22341m);
        }
    }
}
