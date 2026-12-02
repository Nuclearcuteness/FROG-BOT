package p150R4;

import p041E6.C0900B;
import p085J7.AbstractC1957d;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.g0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3888g0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14183m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f14184n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14185o;

    /* renamed from: p */
    public final /* synthetic */ int f14186p;

    /* renamed from: q */
    public final /* synthetic */ int f14187q;

    public /* synthetic */ C3888g0(InterfaceC7738q interfaceC7738q, boolean z8, int i8, int i9, int i10) {
        this.f14183m = i10;
        this.f14184n = interfaceC7738q;
        this.f14185o = z8;
        this.f14186p = i8;
        this.f14187q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14183m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3780G1.m7023g(AbstractC5157r.m8587h0(this.f14186p | 1), this.f14187q, c5155q, this.f14184n, this.f14185o);
                break;
            case 1:
                AbstractC3488b.m6392e(AbstractC5157r.m8587h0(this.f14186p | 1), this.f14187q, c5155q, this.f14184n, this.f14185o);
                break;
            case 2:
                AbstractC3823R1.m7054b(AbstractC5157r.m8587h0(this.f14186p | 1), this.f14187q, c5155q, this.f14184n, this.f14185o);
                break;
            default:
                AbstractC1957d.m4067b(AbstractC5157r.m8587h0(this.f14186p | 1), this.f14187q, c5155q, this.f14184n, this.f14185o);
                break;
        }
        return C0900B.f3255a;
    }
}
