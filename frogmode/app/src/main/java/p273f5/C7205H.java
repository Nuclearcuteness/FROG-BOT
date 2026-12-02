package p273f5;

import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: f5.H */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7205H implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f29012m;

    /* renamed from: n */
    public final /* synthetic */ Set f29013n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f29014o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f29015p;

    public /* synthetic */ C7205H(Set set, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i8, int i9) {
        this.f29012m = i9;
        this.f29013n = set;
        this.f29014o = interfaceC5042c;
        this.f29015p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f29012m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(385);
                AbstractC7277l1.m12576g(this.f29013n, this.f29014o, this.f29015p, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(385);
                AbstractC7277l1.m12539B(this.f29013n, this.f29014o, this.f29015p, c5155q, m8587h02);
                break;
            default:
                int m8587h03 = AbstractC5157r.m8587h0(385);
                AbstractC7277l1.m12572e(this.f29013n, this.f29014o, this.f29015p, c5155q, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }
}
