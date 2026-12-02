package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p359p0.InterfaceC10521b0;
import p399u.C11176c;
import p407v.C11326B0;
import p407v.C11400u0;

/* renamed from: T.P */
/* loaded from: classes3.dex */
public final class C4286P extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16240n = 0;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f16241o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f16242p;

    /* renamed from: q */
    public final /* synthetic */ int f16243q;

    /* renamed from: r */
    public final /* synthetic */ Object f16244r;

    /* renamed from: s */
    public final /* synthetic */ Object f16245s;

    /* renamed from: t */
    public final /* synthetic */ Object f16246t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4286P(InterfaceC7738q interfaceC7738q, InterfaceC10521b0 interfaceC10521b0, C4278N c4278n, C4282O c4282o, C6928a c6928a, int i8, int i9) {
        super(2);
        this.f16241o = interfaceC7738q;
        this.f16244r = interfaceC10521b0;
        this.f16245s = c4278n;
        this.f16246t = c4282o;
        this.f16242p = c6928a;
        this.f16243q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f16240n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(196609);
                C6928a c6928a = this.f16242p;
                C4282O c4282o = (C4282O) this.f16246t;
                AbstractC4283O0.m7420b(this.f16241o, (InterfaceC10521b0) this.f16244r, (C4278N) this.f16245s, c4282o, c6928a, (C5155q) obj, m8587h0, this.f16243q);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f16243q | 1);
                C6928a c6928a2 = this.f16242p;
                C11400u0 c11400u0 = (C11400u0) this.f16244r;
                C11326B0 c11326b0 = (C11326B0) this.f16245s;
                AbstractC6463r.m11185e(c11400u0, this.f16241o, c11326b0, (C11176c) this.f16246t, c6928a2, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4286P(C11400u0 c11400u0, InterfaceC7738q interfaceC7738q, C11326B0 c11326b0, C11176c c11176c, C6928a c6928a, int i8) {
        super(2);
        this.f16244r = c11400u0;
        this.f16241o = interfaceC7738q;
        this.f16245s = c11326b0;
        this.f16246t = c11176c;
        this.f16242p = c6928a;
        this.f16243q = i8;
    }
}
