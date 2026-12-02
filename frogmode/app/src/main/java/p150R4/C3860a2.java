package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p193W4.AbstractC5343e2;

/* renamed from: R4.a2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3860a2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14037m;

    /* renamed from: n */
    public final /* synthetic */ String f14038n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14039o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f14040p;

    /* renamed from: q */
    public final /* synthetic */ int f14041q;

    public /* synthetic */ C3860a2(String str, boolean z8, InterfaceC5040a interfaceC5040a, int i8, int i9) {
        this.f14037m = i9;
        this.f14038n = str;
        this.f14039o = z8;
        this.f14040p = interfaceC5040a;
        this.f14041q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14037m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3780G1.m6992H(AbstractC5157r.m8587h0(this.f14041q | 1), this.f14040p, c5155q, this.f14038n, this.f14039o);
                break;
            default:
                AbstractC5343e2.m8819d(AbstractC5157r.m8587h0(this.f14041q | 1), this.f14040p, c5155q, this.f14038n, this.f14039o);
                break;
        }
        return C0900B.f3255a;
    }
}
