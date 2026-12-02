package p239b5;

import p041E6.C0900B;
import p066H4.C1453f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: b5.n */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6401n implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f25838m;

    /* renamed from: n */
    public final /* synthetic */ C1453f f25839n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f25840o;

    public /* synthetic */ C6401n(C1453f c1453f, InterfaceC5040a interfaceC5040a, int i8, int i9) {
        this.f25838m = i9;
        this.f25839n = c1453f;
        this.f25840o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f25838m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC6419w.m10973f(this.f25839n, this.f25840o, c5155q, AbstractC5157r.m8587h0(49));
                break;
            case 1:
                AbstractC6426z0.m10988n(this.f25839n, this.f25840o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC6426z0.m10988n(this.f25839n, this.f25840o, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
