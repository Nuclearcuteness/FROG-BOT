package p197X;

import p062H0.C1373b0;
import p186V6.InterfaceC5042c;
import p188W.C5084F0;
import p188W.InterfaceC5159s;
import p247c4.C6491A;

/* renamed from: X.h */
/* loaded from: classes.dex */
public final class C5588h extends AbstractC5578C {

    /* renamed from: c */
    public static final C5588h f22404c = new C5588h(0, 2, 1);

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        ((InterfaceC5042c) c5579d.m9199c(0)).mo350c((InterfaceC5159s) c5579d.m9199c(1));
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: c */
    public final String mo9194c(int i8) {
        return i8 == 0 ? "anchor" : i8 == 1 ? "composition" : super.mo9194c(i8);
    }
}
