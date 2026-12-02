package p017C;

import java.util.Arrays;
import java.util.List;
import p026D.C0508p;
import p035E.InterfaceC0658O;
import p041E6.C0900B;
import p043F.C0987z;
import p078J.AbstractC1852d0;
import p078J.AbstractC1857g;
import p112N.C3117N;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5150n0;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;

/* renamed from: C.n */
/* loaded from: classes3.dex */
public final class C0414n extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f1416n;

    /* renamed from: o */
    public final /* synthetic */ int f1417o;

    /* renamed from: p */
    public final /* synthetic */ Object f1418p;

    /* renamed from: q */
    public final /* synthetic */ Object f1419q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0414n(InterfaceC0658O interfaceC0658O, int i8, Object obj, int i9, int i10) {
        super(2);
        this.f1416n = i10;
        this.f1419q = interfaceC0658O;
        this.f1417o = i8;
        this.f1418p = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f1416n;
        C5155q c5155q = (C5155q) obj;
        ((Number) obj2).intValue();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                ((C0415o) this.f1419q).mo994e(this.f1417o, this.f1418p, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(1);
                ((C0508p) this.f1419q).mo994e(this.f1417o, this.f1418p, c5155q, m8587h02);
                break;
            case 2:
                int m8587h03 = AbstractC5157r.m8587h0(1);
                ((C0987z) this.f1419q).mo994e(this.f1417o, this.f1418p, c5155q, m8587h03);
                break;
            case 3:
                AbstractC1857g.m3916a((C3625f) this.f1419q, (List) this.f1418p, c5155q, AbstractC5157r.m8587h0(this.f1417o | 1));
                break;
            case 4:
                AbstractC1852d0.m3898a((C3117N) this.f1419q, (C6928a) this.f1418p, c5155q, AbstractC5157r.m8587h0(this.f1417o | 1));
                break;
            case 5:
                int m8587h04 = AbstractC5157r.m8587h0(this.f1417o | 1);
                AbstractC4237E3.m7394a((C3617M) this.f1419q, (InterfaceC5044e) this.f1418p, c5155q, m8587h04);
                break;
            case 6:
                C5150n0[] c5150n0Arr = (C5150n0[]) this.f1419q;
                AbstractC5157r.m8574b((C5150n0[]) Arrays.copyOf(c5150n0Arr, c5150n0Arr.length), (InterfaceC5044e) this.f1418p, c5155q, AbstractC5157r.m8587h0(this.f1417o | 1));
                break;
            case 7:
                AbstractC5157r.m8572a((C5150n0) this.f1419q, (InterfaceC5044e) this.f1418p, c5155q, AbstractC5157r.m8587h0(this.f1417o | 1));
                break;
            case 8:
                int m8587h05 = AbstractC5157r.m8587h0(this.f1417o | 1);
                AbstractC6463r.m11198r((InterfaceC7738q) this.f1419q, (C6928a) this.f1418p, c5155q, m8587h05);
                break;
            default:
                AbstractC8970b.m15016a(AbstractC5157r.m8587h0(this.f1417o | 1), (InterfaceC5042c) this.f1418p, c5155q, (InterfaceC7738q) this.f1419q);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0414n(Object obj, Object obj2, int i8, int i9) {
        super(2);
        this.f1416n = i9;
        this.f1419q = obj;
        this.f1418p = obj2;
        this.f1417o = i8;
    }
}
