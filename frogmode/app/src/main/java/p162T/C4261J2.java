package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;

/* renamed from: T.J2 */
/* loaded from: classes3.dex */
public final class C4261J2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C4266K2 f16043n;

    /* renamed from: o */
    public final /* synthetic */ C4312V2 f16044o;

    /* renamed from: p */
    public final /* synthetic */ C7735n f16045p;

    /* renamed from: q */
    public final /* synthetic */ boolean f16046q;

    /* renamed from: r */
    public final /* synthetic */ C4231D2 f16047r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5044e f16048s;

    /* renamed from: t */
    public final /* synthetic */ C4323Y1 f16049t;

    /* renamed from: u */
    public final /* synthetic */ float f16050u;

    /* renamed from: v */
    public final /* synthetic */ float f16051v;

    /* renamed from: w */
    public final /* synthetic */ int f16052w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4261J2(C4266K2 c4266k2, C4312V2 c4312v2, C7735n c7735n, boolean z8, C4231D2 c4231d2, InterfaceC5044e interfaceC5044e, C4323Y1 c4323y1, float f8, float f9, int i8) {
        super(2);
        this.f16043n = c4266k2;
        this.f16044o = c4312v2;
        this.f16045p = c7735n;
        this.f16046q = z8;
        this.f16047r = c4231d2;
        this.f16048s = interfaceC5044e;
        this.f16049t = c4323y1;
        this.f16050u = f8;
        this.f16051v = f9;
        this.f16052w = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16052w | 1);
        InterfaceC5044e interfaceC5044e = this.f16048s;
        C4323Y1 c4323y1 = this.f16049t;
        this.f16043n.m7411b(this.f16044o, this.f16045p, this.f16046q, this.f16047r, interfaceC5044e, c4323y1, this.f16050u, this.f16051v, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
