package p017C;

import p043F.AbstractC0954J;
import p044F0.InterfaceC1010X;
import p062H0.C1351G;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p295i0.InterfaceC7738q;
import p432y.InterfaceC11945D0;

/* renamed from: C.D */
/* loaded from: classes.dex */
public final class C0391D implements InterfaceC1010X {

    /* renamed from: m */
    public final /* synthetic */ int f1325m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC11945D0 f1326n;

    public /* synthetic */ C0391D(InterfaceC11945D0 interfaceC11945D0, int i8) {
        this.f1325m = i8;
        this.f1326n = interfaceC11945D0;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        switch (this.f1325m) {
        }
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        int i8 = this.f1325m;
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        switch (this.f1325m) {
        }
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }

    @Override // p044F0.InterfaceC1010X
    /* renamed from: m */
    public final void mo957m(C1351G c1351g) {
        switch (this.f1325m) {
            case 0:
                ((C0396I) this.f1326n).f1351k = c1351g;
                break;
            default:
                ((AbstractC0954J) this.f1326n).f3465x.setValue(c1351g);
                break;
        }
    }
}
