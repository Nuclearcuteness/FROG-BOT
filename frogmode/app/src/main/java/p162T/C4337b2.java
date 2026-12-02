package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.b2 */
/* loaded from: classes3.dex */
public final class C4337b2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f16499n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f16500o;

    /* renamed from: p */
    public final /* synthetic */ long f16501p;

    /* renamed from: q */
    public final /* synthetic */ long f16502q;

    /* renamed from: r */
    public final /* synthetic */ int f16503r;

    /* renamed from: s */
    public final /* synthetic */ float f16504s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f16505t;

    /* renamed from: u */
    public final /* synthetic */ int f16506u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4337b2(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, long j8, long j9, int i8, float f8, InterfaceC5042c interfaceC5042c, int i9, int i10) {
        super(2);
        this.f16499n = interfaceC5040a;
        this.f16500o = interfaceC7738q;
        this.f16501p = j8;
        this.f16502q = j9;
        this.f16503r = i8;
        this.f16504s = f8;
        this.f16505t = interfaceC5042c;
        this.f16506u = i10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(49);
        int i8 = this.f16503r;
        int i9 = this.f16506u;
        AbstractC4352e2.m7458c(this.f16499n, this.f16500o, this.f16501p, this.f16502q, i8, this.f16504s, this.f16505t, (C5155q) obj, m8587h0, i9);
        return C0900B.f3255a;
    }
}
