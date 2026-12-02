package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p261e0.C6928a;

/* renamed from: T.e */
/* loaded from: classes3.dex */
public final class C4349e extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16589n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f16590o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f16591p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4349e(C6928a c6928a, C6928a c6928a2, int i8) {
        super(2);
        this.f16589n = i8;
        this.f16590o = c6928a;
        this.f16591p = c6928a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        int i8 = 0;
        C6928a c6928a = this.f16590o;
        C6928a c6928a2 = this.f16591p;
        switch (this.f16589n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    c5155q.m8506Y(1497073862);
                    if (c6928a != null) {
                        c6928a.mo3i(c5155q, 0);
                    }
                    c5155q.m8536q(false);
                    c6928a2.mo3i(c5155q, 0);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    float f8 = AbstractC4369i.f16738a;
                    AbstractC4369i.m7483b(AbstractC6929b.m12224b(1887135077, new C4349e(c6928a, c6928a2, i8), c5155q2), c5155q2, 438);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
