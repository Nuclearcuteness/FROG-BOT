package p044F0;

import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import java.util.Arrays;
import p026D.C0513u;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p078J.C1832T0;
import p112N.InterfaceC3138l;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p248c5.AbstractC6537b;
import p261e0.C6928a;
import p268f0.C7066h;
import p295i0.C7735n;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p424x.AbstractC11883n;
import p424x.C11875f;
import p424x.C11881l;

/* renamed from: F0.d0 */
/* loaded from: classes3.dex */
public final class C1020d0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f3660n;

    /* renamed from: o */
    public final /* synthetic */ int f3661o;

    /* renamed from: p */
    public final /* synthetic */ Object f3662p;

    /* renamed from: q */
    public final /* synthetic */ Object f3663q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC0906e f3664r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1020d0(InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c2, int i8, int i9) {
        super(2);
        this.f3660n = 4;
        this.f3662p = interfaceC5042c;
        this.f3663q = interfaceC7738q;
        this.f3664r = interfaceC5042c2;
        this.f3661o = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f3660n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f3661o | 1);
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f3664r;
                AbstractC1022e0.m2124b((C1028h0) this.f3662p, (InterfaceC7738q) this.f3663q, interfaceC5044e, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Number) obj2).intValue();
                Object[] objArr = (Object[]) this.f3663q;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                int m8587h02 = AbstractC5157r.m8587h0(this.f3661o | 1);
                ((C1832T0) this.f3662p).m3881b(copyOf, (InterfaceC5042c) this.f3664r, (C5155q) obj, m8587h02);
                break;
            case 2:
                ((Number) obj2).intValue();
                int m8587h03 = AbstractC5157r.m8587h0(this.f3661o | 1);
                InterfaceC7725d interfaceC7725d = (InterfaceC7725d) this.f3663q;
                C6928a c6928a = (C6928a) this.f3664r;
                AbstractC4002a.m7159a((InterfaceC3138l) this.f3662p, interfaceC7725d, c6928a, (C5155q) obj, m8587h03);
                break;
            case 3:
                ((Number) obj2).intValue();
                int m8587h04 = AbstractC5157r.m8587h0(this.f3661o | 1);
                C6928a c6928a2 = (C6928a) this.f3664r;
                ((C7066h) this.f3662p).mo1554b(this.f3663q, c6928a2, (C5155q) obj, m8587h04);
                break;
            case 4:
                ((Number) obj2).intValue();
                int m8587h05 = AbstractC5157r.m8587h0(1);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f3662p;
                AbstractC6102a.m10281b(interfaceC5042c, (InterfaceC7738q) this.f3663q, (InterfaceC5042c) this.f3664r, (C5155q) obj, m8587h05, this.f3661o);
                break;
            case 5:
                ((Number) obj2).intValue();
                int m8587h06 = AbstractC5157r.m8587h0(this.f3661o | 1);
                C7735n c7735n = C7735n.f31624m;
                C0513u c0513u = (C0513u) this.f3664r;
                AbstractC6537b.m11496a((C11881l) this.f3662p, (InterfaceC5040a) this.f3663q, c7735n, c0513u, (C5155q) obj, m8587h06);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h07 = AbstractC5157r.m8587h0(this.f3661o | 1);
                C0513u c0513u2 = (C0513u) this.f3664r;
                AbstractC11883n.m19063c((C11875f) this.f3662p, (InterfaceC5040a) this.f3663q, c0513u2, (C5155q) obj, m8587h07);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1020d0(Object obj, Object obj2, InterfaceC0906e interfaceC0906e, int i8, int i9) {
        super(2);
        this.f3660n = i9;
        this.f3662p = obj;
        this.f3663q = obj2;
        this.f3664r = interfaceC0906e;
        this.f3661o = i8;
    }
}
