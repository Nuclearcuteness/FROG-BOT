package p150R4;

import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.o0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3928o0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14364m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f14365n;

    /* renamed from: o */
    public final /* synthetic */ int f14366o;

    /* renamed from: p */
    public final /* synthetic */ int f14367p;

    public /* synthetic */ C3928o0(int i8, int i9, int i10, InterfaceC7738q interfaceC7738q) {
        this.f14364m = i10;
        this.f14365n = interfaceC7738q;
        this.f14366o = i8;
        this.f14367p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14364m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3780G1.m7031k(AbstractC5157r.m8587h0(this.f14366o | 1), this.f14367p, c5155q, this.f14365n);
                break;
            case 1:
                AbstractC3780G1.m7031k(AbstractC5157r.m8587h0(this.f14366o | 1), this.f14367p, c5155q, this.f14365n);
                break;
            default:
                AbstractC4582z.m7616o(AbstractC5157r.m8587h0(this.f14366o | 1), this.f14367p, c5155q, this.f14365n);
                break;
        }
        return C0900B.f3255a;
    }
}
