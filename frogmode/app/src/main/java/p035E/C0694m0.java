package p035E;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: E.m0 */
/* loaded from: classes.dex */
public final class C0694m0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f2447n = 0;

    /* renamed from: o */
    public final /* synthetic */ C6928a f2448o;

    /* renamed from: p */
    public final /* synthetic */ Object f2449p;

    /* renamed from: q */
    public final /* synthetic */ int f2450q;

    /* renamed from: r */
    public final /* synthetic */ Object f2451r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694m0(C0696n0 c0696n0, Object obj, C6928a c6928a, int i8) {
        super(2);
        this.f2451r = c0696n0;
        this.f2449p = obj;
        this.f2448o = c6928a;
        this.f2450q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f2447n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f2450q | 1);
                C6928a c6928a = this.f2448o;
                ((C0696n0) this.f2451r).mo1554b(this.f2449p, c6928a, (C5155q) obj, m8587h0);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f2450q) | 1;
                Object obj3 = this.f2449p;
                Object obj4 = this.f2451r;
                this.f2448o.m12219g(obj3, obj4, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694m0(C6928a c6928a, Object obj, Object obj2, int i8) {
        super(2);
        this.f2448o = c6928a;
        this.f2449p = obj;
        this.f2451r = obj2;
        this.f2450q = i8;
    }
}
