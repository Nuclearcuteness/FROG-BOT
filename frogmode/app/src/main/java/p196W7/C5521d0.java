package p196W7;

/* renamed from: W7.d0 */
/* loaded from: classes3.dex */
public enum C5521d0 extends EnumC5549m1 {
    public C5521d0() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9133i = c5511a.m9133i();
        if (m9133i == '!') {
            c5501v.m9107h("<!");
            c5501v.m9114o(EnumC5549m1.f22307F);
            return;
        }
        if (m9133i == '/') {
            c5501v.m9104e();
            c5501v.m9114o(EnumC5549m1.f22303D);
        } else if (m9133i != 65535) {
            c5501v.m9105f('<');
            c5511a.m9130V();
            c5501v.m9114o(EnumC5549m1.f22351r);
        } else {
            c5501v.m9105f('<');
            c5501v.m9111l(this);
            c5501v.m9114o(EnumC5549m1.f22341m);
        }
    }
}
