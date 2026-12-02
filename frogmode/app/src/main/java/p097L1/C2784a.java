package p097L1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p188W.C5146l0;
import p322k7.InterfaceC9519i;

/* renamed from: L1.a */
/* loaded from: classes3.dex */
public final class C2784a implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f9828m;

    /* renamed from: n */
    public final /* synthetic */ C5146l0 f9829n;

    public /* synthetic */ C2784a(C5146l0 c5146l0, int i8) {
        this.f9828m = i8;
        this.f9829n = c5146l0;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        switch (this.f9828m) {
            case 0:
                this.f9829n.setValue(obj);
                break;
            case 1:
                this.f9829n.setValue(obj);
                break;
            default:
                this.f9829n.setValue(obj);
                break;
        }
        return C0900B.f3255a;
    }
}
