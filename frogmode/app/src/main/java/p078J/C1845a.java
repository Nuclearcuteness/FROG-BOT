package p078J;

import p041E6.C0900B;
import p112N.InterfaceC3138l;
import p137Q0.C3617M;
import p170U.AbstractC4610W;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: J.a */
/* loaded from: classes3.dex */
public final class C1845a extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f6600n = 1;

    /* renamed from: o */
    public final /* synthetic */ long f6601o;

    /* renamed from: p */
    public final /* synthetic */ Object f6602p;

    /* renamed from: q */
    public final /* synthetic */ Object f6603q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1845a(long j8, C3617M c3617m, InterfaceC5044e interfaceC5044e) {
        super(2);
        this.f6601o = j8;
        this.f6602p = c3617m;
        this.f6603q = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f6600n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                long j8 = this.f6601o;
                AbstractC1853e.m3913a((InterfaceC3138l) this.f6602p, (InterfaceC7738q) this.f6603q, j8, (C5155q) obj, m8587h0);
                break;
            default:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4610W.m7672b(this.f6601o, (C3617M) this.f6602p, (InterfaceC5044e) this.f6603q, c5155q, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1845a(InterfaceC3138l interfaceC3138l, InterfaceC7738q interfaceC7738q, long j8, int i8) {
        super(2);
        this.f6602p = interfaceC3138l;
        this.f6603q = interfaceC7738q;
        this.f6601o = j8;
    }
}
