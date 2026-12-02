package p004A3;

import p035E.InterfaceC0658O;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p261e0.C6928a;
import p268f0.C7066h;
import p407v.C11400u0;

/* renamed from: A3.y */
/* loaded from: classes.dex */
public final class C0151y extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f556n;

    /* renamed from: o */
    public final /* synthetic */ int f557o;

    /* renamed from: p */
    public final /* synthetic */ Object f558p;

    /* renamed from: q */
    public final /* synthetic */ Object f559q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0151y(int i8, InterfaceC0658O interfaceC0658O, Object obj) {
        super(2);
        this.f556n = 1;
        this.f558p = interfaceC0658O;
        this.f557o = i8;
        this.f559q = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f556n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f557o | 1);
                C6928a c6928a = (C6928a) this.f559q;
                AbstractC5779a.m9588f((C7066h) this.f558p, c6928a, (C5155q) obj, m8587h0);
                break;
            case 1:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    ((InterfaceC0658O) this.f558p).mo994e(this.f557o, this.f559q, c5155q, 0);
                }
                break;
            case 2:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f557o) | 1;
                ((C6928a) this.f559q).m12218f(this.f558p, (C5155q) obj, m8587h02);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h03 = AbstractC5157r.m8587h0(this.f557o | 1);
                ((C11400u0) this.f558p).m18625a(this.f559q, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0151y(C6928a c6928a, Object obj, int i8) {
        super(2);
        this.f556n = 2;
        this.f559q = c6928a;
        this.f558p = obj;
        this.f557o = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0151y(Object obj, Object obj2, int i8, int i9) {
        super(2);
        this.f556n = i9;
        this.f558p = obj;
        this.f559q = obj2;
        this.f557o = i8;
    }
}
