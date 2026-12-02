package p197X;

import java.util.ArrayList;
import p062H0.C1373b0;
import p188W.C5084F0;
import p188W.InterfaceC5170x0;
import p247c4.C6491A;

/* renamed from: X.r */
/* loaded from: classes.dex */
public final class C5598r extends AbstractC5578C {

    /* renamed from: c */
    public static final C5598r f22418c;

    static {
        int i8 = 1;
        f22418c = new C5598r(0, i8, i8);
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        ((ArrayList) c1373b0.f4808c).add((InterfaceC5170x0) c5579d.m9199c(0));
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: c */
    public final String mo9194c(int i8) {
        return i8 == 0 ? "value" : super.mo9194c(i8);
    }
}
