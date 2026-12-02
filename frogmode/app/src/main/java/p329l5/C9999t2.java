package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p248c5.AbstractC6537b;
import p320k5.C9181U7;

/* renamed from: l5.t2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9999t2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42859m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42860n;

    /* renamed from: o */
    public final /* synthetic */ String f42861o;

    public /* synthetic */ C9999t2(C9181U7 c9181u7, String str, int i8, int i9) {
        this.f42859m = i9;
        this.f42860n = c9181u7;
        this.f42861o = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f42859m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC9761T2.m15928q(this.f42860n, this.f42861o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC6537b.m11503h(this.f42860n, this.f42861o, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
