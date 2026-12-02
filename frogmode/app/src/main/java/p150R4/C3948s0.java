package p150R4;

import p041E6.C0900B;
import p100L4.C2917m;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.s0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3948s0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14470m = 0;

    /* renamed from: n */
    public final /* synthetic */ C2917m f14471n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f14472o;

    /* renamed from: p */
    public final /* synthetic */ int f14473p;

    /* renamed from: q */
    public final /* synthetic */ int f14474q;

    public /* synthetic */ C3948s0(C2917m c2917m, int i8, InterfaceC7738q interfaceC7738q, int i9) {
        this.f14471n = c2917m;
        this.f14473p = i8;
        this.f14472o = interfaceC7738q;
        this.f14474q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14470m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(this.f14474q | 1);
                AbstractC3771E0.m6982e(this.f14473p, m8587h0, this.f14471n, c5155q, this.f14472o);
                break;
            default:
                AbstractC3771E0.m6981d(AbstractC5157r.m8587h0(this.f14473p | 1), this.f14474q, this.f14471n, c5155q, this.f14472o);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3948s0(C2917m c2917m, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14471n = c2917m;
        this.f14472o = interfaceC7738q;
        this.f14473p = i8;
        this.f14474q = i9;
    }
}
