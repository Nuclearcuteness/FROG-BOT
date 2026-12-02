package p196W7;

/* renamed from: W7.H0 */
/* loaded from: classes3.dex */
public enum C5475H0 extends EnumC5549m1 {
    public C5475H0() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        if (c5511a.m9120F("--")) {
            c5501v.f22235m.mo9077f();
            c5501v.m9114o(EnumC5549m1.f22334f0);
            return;
        }
        if (c5511a.m9121H("DOCTYPE")) {
            c5501v.m9114o(EnumC5549m1.f22340l0);
            return;
        }
        if (c5511a.m9120F("[CDATA[")) {
            c5501v.m9104e();
            c5501v.m9114o(EnumC5549m1.f22300B0);
            return;
        }
        if (c5501v.f22229g != 2 || !c5511a.m9124O()) {
            c5501v.m9112m(this);
            c5501v.f22235m.mo9077f();
            c5501v.m9114o(EnumC5549m1.f22331c0);
        } else {
            C5495S c5495s = c5501v.f22236n;
            c5495s.mo9077f();
            c5495s.f22215k = true;
            c5501v.f22232j = c5495s;
            c5501v.m9114o(EnumC5549m1.f22359v);
        }
    }
}
