package p008B;

import p026D.C0502j;
import p026D.C0508p;
import p026D.C0511s;
import p035E.C0683h;
import p035E.C0698o0;
import p041E6.C0900B;
import p162T.AbstractC4403o3;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;

/* renamed from: B.p */
/* loaded from: classes3.dex */
public final class C0248p extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f829n;

    /* renamed from: o */
    public final /* synthetic */ int f830o;

    /* renamed from: p */
    public final /* synthetic */ Object f831p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0248p(Object obj, int i8, int i9) {
        super(2);
        this.f829n = i9;
        this.f831p = obj;
        this.f830o = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f829n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f830o | 1);
                AbstractC0254s.m583a((InterfaceC7738q) this.f831p, (C5155q) obj, m8587h0);
                break;
            case 1:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C0698o0 c0698o0 = ((C0508p) this.f831p).f1796b.f1793c;
                    int i8 = this.f830o;
                    C0683h m1561e = c0698o0.m1561e(i8);
                    ((C0502j) m1561e.f2397c).f1782d.mo358l(C0511s.f1801a, Integer.valueOf(i8 - m1561e.f2395a), c5155q, 6);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f830o | 1);
                AbstractC4403o3.m7501d((C6928a) this.f831p, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
