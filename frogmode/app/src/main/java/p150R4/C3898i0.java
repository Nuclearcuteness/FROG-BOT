package p150R4;

import p041E6.C0900B;
import p066H4.C1453f;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p239b5.AbstractC6426z0;
import p244c1.C6450e;
import p295i0.InterfaceC7738q;

/* renamed from: R4.i0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3898i0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14232m = 0;

    /* renamed from: n */
    public final /* synthetic */ float f14233n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f14234o;

    /* renamed from: p */
    public final /* synthetic */ int f14235p;

    /* renamed from: q */
    public final /* synthetic */ int f14236q;

    /* renamed from: r */
    public final /* synthetic */ Object f14237r;

    public /* synthetic */ C3898i0(float f8, InterfaceC7738q interfaceC7738q, C6450e c6450e, int i8, int i9) {
        this.f14233n = f8;
        this.f14234o = interfaceC7738q;
        this.f14237r = c6450e;
        this.f14235p = i8;
        this.f14236q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14232m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14235p | 1);
                C6450e c6450e = (C6450e) this.f14237r;
                AbstractC3780G1.m7025h(this.f14233n, this.f14234o, c6450e, (C5155q) obj, m8587h0, this.f14236q);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14235p | 1);
                InterfaceC7738q interfaceC7738q = this.f14234o;
                AbstractC6426z0.m10987m((C1453f) this.f14237r, this.f14233n, interfaceC7738q, (C5155q) obj, m8587h02, this.f14236q);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3898i0(C1453f c1453f, float f8, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14237r = c1453f;
        this.f14233n = f8;
        this.f14234o = interfaceC7738q;
        this.f14235p = i8;
        this.f14236q = i9;
    }
}
