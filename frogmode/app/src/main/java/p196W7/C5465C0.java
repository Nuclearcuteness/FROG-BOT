package p196W7;

/* renamed from: W7.C0 */
/* loaded from: classes3.dex */
public enum C5465C0 extends EnumC5549m1 {
    public C5465C0() {
        super("Rcdata", 2);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9117A = c5511a.m9117A();
        if (m9117A == 0) {
            c5501v.m9112m(this);
            c5511a.m9131b();
            c5501v.m9105f((char) 65533);
        } else {
            if (m9117A == '&') {
                c5501v.m9100a(EnumC5549m1.f22347p);
                return;
            }
            if (m9117A == '<') {
                c5501v.m9100a(EnumC5549m1.f22361w);
            } else if (m9117A != 65535) {
                c5501v.m9107h(c5511a.m9134l());
            } else {
                c5501v.m9106g(new C5486N());
            }
        }
    }
}
