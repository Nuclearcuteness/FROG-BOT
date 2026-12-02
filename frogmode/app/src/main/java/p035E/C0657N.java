package p035E;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p261e0.C6928a;
import p278g1.C7388o;

/* renamed from: E.N */
/* loaded from: classes3.dex */
public final class C0657N extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f2333n = 0;

    /* renamed from: o */
    public final /* synthetic */ int f2334o;

    /* renamed from: p */
    public final /* synthetic */ int f2335p;

    /* renamed from: q */
    public final /* synthetic */ Object f2336q;

    /* renamed from: r */
    public final /* synthetic */ Object f2337r;

    /* renamed from: s */
    public final /* synthetic */ Object f2338s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0657N(InterfaceC0658O interfaceC0658O, Object obj, int i8, Object obj2, int i9) {
        super(2);
        this.f2336q = interfaceC0658O;
        this.f2337r = obj;
        this.f2334o = i8;
        this.f2338s = obj2;
        this.f2335p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f2333n;
        C5155q c5155q = (C5155q) obj;
        ((Number) obj2).intValue();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(this.f2335p | 1);
                AbstractC0653J.m1520g((InterfaceC0658O) this.f2336q, this.f2337r, this.f2334o, this.f2338s, c5155q, m8587h0);
                break;
            default:
                int m8587h02 = AbstractC5157r.m8587h0(this.f2334o | 1);
                C6928a c6928a = (C6928a) this.f2338s;
                AbstractC6463r.m11186f((InterfaceC5040a) this.f2336q, (C7388o) this.f2337r, c6928a, c5155q, m8587h02, this.f2335p);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0657N(InterfaceC5040a interfaceC5040a, C7388o c7388o, C6928a c6928a, int i8, int i9) {
        super(2);
        this.f2336q = interfaceC5040a;
        this.f2337r = c7388o;
        this.f2338s = c6928a;
        this.f2334o = i8;
        this.f2335p = i9;
    }
}
