package p150R4;

import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;

/* renamed from: R4.m3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3921m3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14342m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f14343n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f14344o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f14345p;

    /* renamed from: q */
    public final /* synthetic */ int f14346q;

    public /* synthetic */ C3921m3(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C6928a c6928a, int i8, int i9) {
        this.f14342m = i9;
        this.f14343n = interfaceC5040a;
        this.f14344o = interfaceC7738q;
        this.f14345p = c6928a;
        this.f14346q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14342m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(this.f14346q | 1);
                AbstractC3936p3.m7116a(this.f14343n, this.f14344o, this.f14345p, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(this.f14346q | 1);
                AbstractC4582z.m7619r(this.f14343n, this.f14344o, this.f14345p, c5155q, m8587h02);
                break;
            default:
                int m8587h03 = AbstractC5157r.m8587h0(this.f14346q | 1);
                AbstractC4582z.m7617p(this.f14343n, this.f14344o, this.f14345p, c5155q, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }
}
