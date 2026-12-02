package p197X;

import java.util.ArrayList;
import p062H0.C1373b0;
import p188W.AbstractC5157r;
import p188W.C5084F0;
import p188W.C5127c;
import p188W.C5172y0;
import p247c4.C6491A;

/* renamed from: X.e */
/* loaded from: classes.dex */
public final class C5585e extends AbstractC5578C {

    /* renamed from: c */
    public static final C5585e f22401c = new C5585e(0, 2, 1);

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        C5127c c5127c = (C5127c) c5579d.m9199c(0);
        Object m9199c = c5579d.m9199c(1);
        if (m9199c instanceof C5172y0) {
            ((ArrayList) c1373b0.f4808c).add(((C5172y0) m9199c).f20859a);
        }
        if (c5084f0.f20570n != 0) {
            AbstractC5157r.m8546A("Can only append a slot if not current inserting");
            throw null;
        }
        int i8 = c5084f0.f20565i;
        int i9 = c5084f0.f20566j;
        int m8353c = c5084f0.m8353c(c5127c);
        int m8356f = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(m8353c + 1));
        c5084f0.f20565i = m8356f;
        c5084f0.f20566j = m8356f;
        c5084f0.m8368s(1, m8353c);
        if (i8 >= m8356f) {
            i8++;
            i9++;
        }
        c5084f0.f20559c[m8356f] = m9199c;
        c5084f0.f20565i = i8;
        c5084f0.f20566j = i9;
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: c */
    public final String mo9194c(int i8) {
        return i8 == 0 ? "anchor" : i8 == 1 ? "value" : super.mo9194c(i8);
    }
}
