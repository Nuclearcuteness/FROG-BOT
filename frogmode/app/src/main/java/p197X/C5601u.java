package p197X;

import p062H0.C1373b0;
import p188W.AbstractC5157r;
import p188W.C5084F0;
import p247c4.C6491A;

/* renamed from: X.u */
/* loaded from: classes3.dex */
public final class C5601u extends AbstractC5578C {

    /* renamed from: c */
    public static final C5601u f22421c;

    static {
        int i8 = 0;
        f22421c = new C5601u(i8, i8, 3);
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        if (c5084f0.f20570n != 0) {
            AbstractC5157r.m8546A("Cannot reset when inserting");
            throw null;
        }
        c5084f0.m8375z();
        c5084f0.f20576t = 0;
        c5084f0.f20577u = c5084f0.m8362m() - c5084f0.f20564h;
        c5084f0.f20565i = 0;
        c5084f0.f20566j = 0;
        c5084f0.f20571o = 0;
    }
}
