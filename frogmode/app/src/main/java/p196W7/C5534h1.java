package p196W7;

import p403u3.C11272S;

/* renamed from: W7.h1 */
/* loaded from: classes3.dex */
public enum C5534h1 extends EnumC5549m1 {
    public C5534h1() {
        super("CdataSection", 67);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        String m9116e;
        int m9126R = c5511a.m9126R("]]>");
        if (m9126R != -1) {
            m9116e = C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, c5511a.f22248p, m9126R);
            c5511a.f22248p += m9126R;
        } else {
            int i8 = c5511a.f22249q;
            int i9 = c5511a.f22248p;
            if (i8 - i9 < 3) {
                m9116e = c5511a.m9139z();
            } else {
                int i10 = i8 - 2;
                m9116e = C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i9, i10 - i9);
                c5511a.f22248p = i10;
            }
        }
        c5501v.f22228f.m18521y(m9116e);
        if (c5511a.m9120F("]]>") || c5511a.m9118B()) {
            String m18515V = c5501v.f22228f.m18515V();
            C5478J c5478j = new C5478J();
            C11272S c11272s = c5478j.f22201d;
            c11272s.m18511R();
            c11272s.f47926n = m18515V;
            c5501v.m9106g(c5478j);
            c5501v.m9114o(EnumC5549m1.f22341m);
        }
    }
}
