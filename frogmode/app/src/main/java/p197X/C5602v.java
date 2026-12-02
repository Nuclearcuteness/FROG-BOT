package p197X;

import java.util.ArrayList;
import p062H0.C1373b0;
import p186V6.InterfaceC5040a;
import p188W.C5084F0;
import p247c4.C6491A;

/* renamed from: X.v */
/* loaded from: classes.dex */
public final class C5602v extends AbstractC5578C {

    /* renamed from: c */
    public static final C5602v f22422c;

    static {
        int i8 = 1;
        f22422c = new C5602v(0, i8, i8);
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        ((ArrayList) c1373b0.f4810e).add((InterfaceC5040a) c5579d.m9199c(0));
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: c */
    public final String mo9194c(int i8) {
        return i8 == 0 ? "effect" : super.mo9194c(i8);
    }
}
