package p150R4;

import p041E6.C0900B;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.I0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3787I0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13712m;

    /* renamed from: n */
    public final /* synthetic */ float f13713n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f13714o;

    /* renamed from: p */
    public final /* synthetic */ int f13715p;

    public /* synthetic */ C3787I0(float f8, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f13712m = i9;
        this.f13713n = f8;
        this.f13714o = interfaceC7738q;
        this.f13715p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f13712m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3488b.m6402j(this.f13713n, AbstractC5157r.m8587h0(this.f13715p | 1), c5155q, this.f13714o);
                break;
            case 1:
                AbstractC3488b.m6402j(this.f13713n, AbstractC5157r.m8587h0(this.f13715p | 1), c5155q, this.f13714o);
                break;
            default:
                int m8587h0 = AbstractC5157r.m8587h0(49);
                AbstractC3780G1.m7046z(this.f13714o, this.f13713n, c5155q, m8587h0, this.f13715p);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3787I0(InterfaceC7738q interfaceC7738q, float f8, int i8, int i9) {
        this.f13712m = 2;
        this.f13714o = interfaceC7738q;
        this.f13713n = f8;
        this.f13715p = i9;
    }
}
