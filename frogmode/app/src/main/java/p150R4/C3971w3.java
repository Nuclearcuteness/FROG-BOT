package p150R4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p141Q4.C3693q;
import p153R7.AbstractC4002a;
import p162T.AbstractC4239F0;
import p169T7.AbstractC4587d;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p295i0.C7735n;

/* renamed from: R4.w3 */
/* loaded from: classes3.dex */
public final class C3971w3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f14606m;

    /* renamed from: n */
    public final /* synthetic */ C3693q f14607n;

    /* renamed from: o */
    public final /* synthetic */ long f14608o;

    /* renamed from: p */
    public final /* synthetic */ float f14609p;

    public C3971w3(boolean z8, C3693q c3693q, long j8, float f8) {
        this.f14606m = z8;
        this.f14607n = c3693q;
        this.f14608o = j8;
        this.f14609p = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z8 = this.f14606m;
            AbstractC4239F0.m7398b(z8 ? AbstractC4587d.m7659u() : AbstractC4002a.m7179u(), z8 ? "Mark as not watched" : "Mark as watched", AbstractC6079e.m10221l(C7735n.f31624m, this.f14609p), this.f14607n.m6864f(this.f14608o), c5155q, 0, 0);
        }
        return C0900B.f3255a;
    }
}
