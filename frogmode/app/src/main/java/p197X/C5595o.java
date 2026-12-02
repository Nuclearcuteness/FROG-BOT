package p197X;

import p062H0.C1373b0;
import p188W.AbstractC5157r;
import p188W.C5080D0;
import p188W.C5084F0;
import p188W.C5127c;
import p247c4.C6491A;

/* renamed from: X.o */
/* loaded from: classes.dex */
public final class C5595o extends AbstractC5578C {

    /* renamed from: c */
    public static final C5595o f22415c = new C5595o(0, 3, 1);

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        C5080D0 c5080d0 = (C5080D0) c5579d.m9199c(1);
        C5127c c5127c = (C5127c) c5579d.m9199c(0);
        C5583c c5583c = (C5583c) c5579d.m9199c(2);
        C5084F0 m8329k = c5080d0.m8329k();
        try {
            if (!c5583c.f22399f.m9226m0()) {
                AbstractC5157r.m8546A("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c5583c.f22398e.m9225l0(c6491a, m8329k, c1373b0);
            m8329k.m8355e(true);
            c5084f0.m8354d();
            c5127c.getClass();
            c5084f0.m8369t(c5080d0, c5080d0.m8326a(c5127c));
            c5084f0.m8359j();
        } catch (Throwable th) {
            m8329k.m8355e(false);
            throw th;
        }
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: c */
    public final String mo9194c(int i8) {
        return i8 == 0 ? "anchor" : i8 == 1 ? "from" : i8 == 2 ? "fixups" : super.mo9194c(i8);
    }
}
