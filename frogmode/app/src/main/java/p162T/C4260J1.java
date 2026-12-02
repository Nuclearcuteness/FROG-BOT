package p162T;

import p000A.C0013n;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p359p0.InterfaceC10521b0;

/* renamed from: T.J1 */
/* loaded from: classes3.dex */
public final class C4260J1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ boolean f16038n;

    /* renamed from: o */
    public final /* synthetic */ boolean f16039o;

    /* renamed from: p */
    public final /* synthetic */ C0013n f16040p;

    /* renamed from: q */
    public final /* synthetic */ C4458z3 f16041q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC10521b0 f16042r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4260J1(boolean z8, boolean z9, C0013n c0013n, C4458z3 c4458z3, InterfaceC10521b0 interfaceC10521b0) {
        super(2);
        this.f16038n = z8;
        this.f16039o = z9;
        this.f16040p = c0013n;
        this.f16041q = c4458z3;
        this.f16042r = interfaceC10521b0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4255I1.f16011a.m7405a(this.f16038n, this.f16039o, this.f16040p, null, this.f16041q, this.f16042r, 0.0f, 0.0f, c5155q, 100663296, 200);
        }
        return C0900B.f3255a;
    }
}
