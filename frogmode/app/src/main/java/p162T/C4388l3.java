package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.C7735n;

/* renamed from: T.l3 */
/* loaded from: classes3.dex */
public final class C4388l3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ boolean f16901n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f16902o;

    /* renamed from: p */
    public final /* synthetic */ C7735n f16903p;

    /* renamed from: q */
    public final /* synthetic */ boolean f16904q;

    /* renamed from: r */
    public final /* synthetic */ long f16905r;

    /* renamed from: s */
    public final /* synthetic */ long f16906s;

    /* renamed from: t */
    public final /* synthetic */ C6928a f16907t;

    /* renamed from: u */
    public final /* synthetic */ int f16908u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4388l3(int i8, long j8, long j9, InterfaceC5040a interfaceC5040a, C6928a c6928a, C7735n c7735n, boolean z8, boolean z9) {
        super(2);
        this.f16901n = z8;
        this.f16902o = interfaceC5040a;
        this.f16903p = c7735n;
        this.f16904q = z9;
        this.f16905r = j8;
        this.f16906s = j9;
        this.f16907t = c6928a;
        this.f16908u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16908u | 1);
        C6928a c6928a = this.f16907t;
        long j8 = this.f16905r;
        long j9 = this.f16906s;
        AbstractC4403o3.m7498a(m8587h0, j8, j9, this.f16902o, (C5155q) obj, c6928a, this.f16903p, this.f16901n, this.f16904q);
        return C0900B.f3255a;
    }
}
