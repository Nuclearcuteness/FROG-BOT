package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;

/* renamed from: T.z0 */
/* loaded from: classes3.dex */
public final class C4455z0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C7735n f17208n;

    /* renamed from: o */
    public final /* synthetic */ float f17209o;

    /* renamed from: p */
    public final /* synthetic */ long f17210p;

    /* renamed from: q */
    public final /* synthetic */ int f17211q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4455z0(C7735n c7735n, float f8, long j8, int i8, int i9) {
        super(2);
        this.f17208n = c7735n;
        this.f17209o = f8;
        this.f17210p = j8;
        this.f17211q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(1);
        C7735n c7735n = this.f17208n;
        int i8 = this.f17211q;
        AbstractC4283O0.m7421c(c7735n, this.f17209o, this.f17210p, (C5155q) obj, m8587h0, i8);
        return C0900B.f3255a;
    }
}
