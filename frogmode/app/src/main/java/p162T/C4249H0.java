package p162T;

import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p278g1.AbstractC7382i;
import p278g1.C7396w;
import p278g1.InterfaceC7395v;
import p295i0.InterfaceC7738q;

/* renamed from: T.H0 */
/* loaded from: classes3.dex */
public final class C4249H0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f15980n;

    /* renamed from: o */
    public final /* synthetic */ int f15981o;

    /* renamed from: p */
    public final /* synthetic */ int f15982p;

    /* renamed from: q */
    public final /* synthetic */ Object f15983q;

    /* renamed from: r */
    public final /* synthetic */ Object f15984r;

    /* renamed from: s */
    public final /* synthetic */ Object f15985s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC0906e f15986t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4249H0(Object obj, Object obj2, Object obj3, InterfaceC0906e interfaceC0906e, int i8, int i9, int i10) {
        super(2);
        this.f15980n = i10;
        this.f15983q = obj;
        this.f15984r = obj2;
        this.f15985s = obj3;
        this.f15986t = interfaceC0906e;
        this.f15981o = i8;
        this.f15982p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15980n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f15981o | 1);
                C6928a c6928a = (C6928a) this.f15986t;
                C4442w2 c4442w2 = (C4442w2) this.f15984r;
                AbstractC4254I0.m7402a((C4370i0) this.f15983q, c4442w2, (C4272L3) this.f15985s, c6928a, (C5155q) obj, m8587h0, this.f15982p);
                break;
            case 1:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f15981o | 1);
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f15984r;
                AbstractC6102a.m10280a((InterfaceC5042c) this.f15983q, interfaceC7738q, (InterfaceC5042c) this.f15985s, (InterfaceC5042c) this.f15986t, (C5155q) obj, m8587h02, this.f15982p);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h03 = AbstractC5157r.m8587h0(this.f15981o | 1);
                C6928a c6928a2 = (C6928a) this.f15986t;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f15984r;
                AbstractC7382i.m12761a((InterfaceC7395v) this.f15983q, interfaceC5040a, (C7396w) this.f15985s, c6928a2, (C5155q) obj, m8587h03, this.f15982p);
                break;
        }
        return C0900B.f3255a;
    }
}
