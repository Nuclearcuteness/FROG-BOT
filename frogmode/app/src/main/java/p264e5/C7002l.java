package p264e5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p244c1.AbstractC6453h;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9778V1;

/* renamed from: e5.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7002l implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f28190m;

    /* renamed from: n */
    public final /* synthetic */ long f28191n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f28192o;

    public /* synthetic */ C7002l(long j8, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f28190m = i9;
        this.f28191n = j8;
        this.f28192o = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f28190m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC6453h.m11081a(this.f28191n, this.f28192o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 1:
                AbstractC9778V1.m15945g(this.f28191n, this.f28192o, c5155q, AbstractC5157r.m8587h0(49));
                break;
            default:
                AbstractC9778V1.m15947i(this.f28191n, this.f28192o, c5155q, AbstractC5157r.m8587h0(49));
                break;
        }
        return C0900B.f3255a;
    }
}
