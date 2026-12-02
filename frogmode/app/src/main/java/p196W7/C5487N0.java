package p196W7;

/* renamed from: W7.N0 */
/* loaded from: classes3.dex */
public enum C5487N0 extends EnumC5549m1 {
    public C5487N0() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        C5465C0 c5465c0 = EnumC5549m1.f22345o;
        int[] m9102c = c5501v.m9102c(null, false);
        if (m9102c == null) {
            c5501v.m9105f('&');
        } else {
            c5501v.m9107h(new String(m9102c, 0, m9102c.length));
        }
        c5501v.m9114o(c5465c0);
    }
}
