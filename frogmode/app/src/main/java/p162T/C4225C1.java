package p162T;

import p000A.C0013n;
import p026D.C0513u;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p248c5.AbstractC6537b;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p424x.C11881l;

/* renamed from: T.C1 */
/* loaded from: classes3.dex */
public final class C4225C1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f15822n = 0;

    /* renamed from: o */
    public final /* synthetic */ boolean f15823o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f15824p;

    /* renamed from: q */
    public final /* synthetic */ Object f15825q;

    /* renamed from: r */
    public final /* synthetic */ int f15826r;

    /* renamed from: s */
    public final /* synthetic */ Object f15827s;

    /* renamed from: t */
    public final /* synthetic */ Object f15828t;

    /* renamed from: u */
    public final /* synthetic */ Object f15829u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4225C1(C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, boolean z8, InterfaceC5040a interfaceC5040a, int i8) {
        super(2);
        this.f15824p = c6928a;
        this.f15825q = c6928a2;
        this.f15827s = c6928a3;
        this.f15828t = c6928a4;
        this.f15823o = z8;
        this.f15829u = interfaceC5040a;
        this.f15826r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15822n) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC4240F1.m7401c(this.f15824p, (C6928a) this.f15825q, (C6928a) this.f15827s, (C6928a) this.f15828t, this.f15823o, (InterfaceC5040a) this.f15829u, (C5155q) obj, AbstractC5157r.m8587h0(this.f15826r | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f15826r | 1);
                C6928a c6928a = this.f15824p;
                C6928a c6928a2 = (C6928a) this.f15825q;
                C4312V2 c4312v2 = (C4312V2) this.f15828t;
                boolean z8 = this.f15823o;
                C0013n c0013n = (C0013n) this.f15829u;
                AbstractC4300S2.m7445d((InterfaceC7738q) this.f15827s, c4312v2, z8, c0013n, c6928a, c6928a2, (C5155q) obj, m8587h0);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f15826r | 1);
                C6928a c6928a3 = this.f15824p;
                C0513u c0513u = (C0513u) this.f15827s;
                C7735n c7735n = (C7735n) this.f15828t;
                AbstractC6537b.m11497b((C11881l) this.f15825q, (InterfaceC5040a) this.f15829u, c0513u, c7735n, this.f15823o, c6928a3, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4225C1(InterfaceC7738q interfaceC7738q, C4312V2 c4312v2, boolean z8, C0013n c0013n, C6928a c6928a, C6928a c6928a2, int i8) {
        super(2);
        this.f15827s = interfaceC7738q;
        this.f15828t = c4312v2;
        this.f15823o = z8;
        this.f15829u = c0013n;
        this.f15824p = c6928a;
        this.f15825q = c6928a2;
        this.f15826r = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4225C1(C11881l c11881l, InterfaceC5040a interfaceC5040a, C0513u c0513u, C7735n c7735n, boolean z8, C6928a c6928a, int i8) {
        super(2);
        this.f15825q = c11881l;
        this.f15829u = interfaceC5040a;
        this.f15827s = c0513u;
        this.f15828t = c7735n;
        this.f15823o = z8;
        this.f15824p = c6928a;
        this.f15826r = i8;
    }
}
