package p150R4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p141Q4.C3693q;
import p153R7.AbstractC4002a;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p169T7.AbstractC4587d;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p295i0.C7735n;
import p408v0.C11428g;

/* renamed from: R4.y3 */
/* loaded from: classes3.dex */
public final class C3981y3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ float f14651m;

    /* renamed from: n */
    public final /* synthetic */ C3693q f14652n;

    /* renamed from: o */
    public final /* synthetic */ long f14653o;

    /* renamed from: p */
    public final /* synthetic */ boolean f14654p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f14655q;

    public C3981y3(float f8, C3693q c3693q, long j8, boolean z8, InterfaceC5122Z interfaceC5122Z) {
        this.f14651m = f8;
        this.f14652n = c3693q;
        this.f14653o = j8;
        this.f14654p = z8;
        this.f14655q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean booleanValue = ((Boolean) this.f14655q.getValue()).booleanValue();
            C7735n c7735n = C7735n.f31624m;
            C3693q c3693q = this.f14652n;
            long j8 = this.f14653o;
            float f8 = this.f14651m;
            if (booleanValue) {
                c5155q.m8506Y(1782996137);
                AbstractC4352e2.m7457b(2, 0, 384, 24, c3693q.m6864f(j8), 0L, c5155q, AbstractC6079e.m10221l(c7735n, f8));
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(1783200768);
                boolean z8 = this.f14654p;
                C11428g m7659u = z8 ? AbstractC4587d.m7659u() : AbstractC4002a.m7179u();
                String str = z8 ? "Mark as not watched" : "Mark as watched";
                AbstractC4239F0.m7398b(m7659u, str, AbstractC6079e.m10221l(c7735n, f8), c3693q.m6864f(j8), c5155q, 0, 0);
                c5155q.m8536q(false);
            }
        }
        return C0900B.f3255a;
    }
}
