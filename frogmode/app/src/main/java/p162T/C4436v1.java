package p162T;

import p008B.C0241l0;
import p041E6.C0900B;
import p137Q0.C3617M;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;

/* renamed from: T.v1 */
/* loaded from: classes3.dex */
public final class C4436v1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f17126n = 1;

    /* renamed from: o */
    public final /* synthetic */ C6928a f17127o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f17128p;

    /* renamed from: q */
    public final /* synthetic */ long f17129q;

    /* renamed from: r */
    public final /* synthetic */ long f17130r;

    /* renamed from: s */
    public final /* synthetic */ int f17131s;

    /* renamed from: t */
    public final /* synthetic */ Object f17132t;

    /* renamed from: u */
    public final /* synthetic */ Object f17133u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4436v1(C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C3617M c3617m, long j8, long j9, int i8) {
        super(2);
        this.f17127o = c6928a;
        this.f17128p = c6928a2;
        this.f17132t = c6928a3;
        this.f17133u = c3617m;
        this.f17129q = j8;
        this.f17130r = j9;
        this.f17131s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17126n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f17131s | 1);
                C6928a c6928a = this.f17128p;
                long j8 = this.f17130r;
                C6928a c6928a2 = this.f17127o;
                AbstractC4240F1.m7399a((InterfaceC7738q) this.f17132t, this.f17129q, j8, c6928a2, (C0241l0) this.f17133u, c6928a, (C5155q) obj, m8587h0);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f17131s | 1);
                C6928a c6928a3 = this.f17127o;
                C6928a c6928a4 = (C6928a) this.f17132t;
                C3617M c3617m = (C3617M) this.f17133u;
                AbstractC4333a3.m7454b(c6928a3, this.f17128p, c6928a4, c3617m, this.f17129q, this.f17130r, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4436v1(InterfaceC7738q interfaceC7738q, long j8, long j9, C6928a c6928a, C0241l0 c0241l0, C6928a c6928a2, int i8) {
        super(2);
        this.f17132t = interfaceC7738q;
        this.f17129q = j8;
        this.f17130r = j9;
        this.f17127o = c6928a;
        this.f17133u = c0241l0;
        this.f17128p = c6928a2;
        this.f17131s = i8;
    }
}
