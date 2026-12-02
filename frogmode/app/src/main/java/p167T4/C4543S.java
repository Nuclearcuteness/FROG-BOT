package p167T4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p239b5.AbstractC6426z0;
import p261e0.C6928a;
import p282g5.AbstractC7510p;
import p295i0.InterfaceC7738q;

/* renamed from: T4.S */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4543S implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17603m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17604n;

    /* renamed from: o */
    public final /* synthetic */ boolean f17605o;

    /* renamed from: p */
    public final /* synthetic */ Object f17606p;

    public /* synthetic */ C4543S(boolean z8, Object obj, boolean z9, int i8, int i9) {
        this.f17603m = i9;
        this.f17604n = z8;
        this.f17606p = obj;
        this.f17605o = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f17603m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                AbstractC4554b0.m7600f(this.f17604n, (InterfaceC7738q) this.f17606p, this.f17605o, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(49);
                AbstractC6426z0.m10990p(this.f17604n, (InterfaceC5040a) this.f17606p, this.f17605o, c5155q, m8587h02);
                break;
            default:
                int m8587h03 = AbstractC5157r.m8587h0(385);
                AbstractC7510p.m13033a(this.f17604n, this.f17605o, (C6928a) this.f17606p, c5155q, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4543S(boolean z8, boolean z9, C6928a c6928a, int i8) {
        this.f17603m = 2;
        this.f17604n = z8;
        this.f17605o = z9;
        this.f17606p = c6928a;
    }
}
