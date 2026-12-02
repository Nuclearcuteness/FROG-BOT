package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p320k5.EnumC9062H4;

/* renamed from: l5.o2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9954o2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42579m;

    /* renamed from: n */
    public final /* synthetic */ EnumC9062H4 f42580n;

    public /* synthetic */ C9954o2(EnumC9062H4 enumC9062H4, int i8, int i9) {
        this.f42579m = i9;
        this.f42580n = enumC9062H4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f42579m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC9761T2.m15932u(this.f42580n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC9761T2.m15920i(this.f42580n, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
