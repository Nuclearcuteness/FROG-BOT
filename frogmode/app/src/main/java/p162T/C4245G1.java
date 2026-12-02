package p162T;

import p000A.InterfaceC0012m;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p359p0.InterfaceC10521b0;

/* renamed from: T.G1 */
/* loaded from: classes3.dex */
public final class C4245G1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C4255I1 f15955n;

    /* renamed from: o */
    public final /* synthetic */ boolean f15956o;

    /* renamed from: p */
    public final /* synthetic */ boolean f15957p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC0012m f15958q;

    /* renamed from: r */
    public final /* synthetic */ C7735n f15959r;

    /* renamed from: s */
    public final /* synthetic */ C4458z3 f15960s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC10521b0 f15961t;

    /* renamed from: u */
    public final /* synthetic */ float f15962u;

    /* renamed from: v */
    public final /* synthetic */ float f15963v;

    /* renamed from: w */
    public final /* synthetic */ int f15964w;

    /* renamed from: x */
    public final /* synthetic */ int f15965x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4245G1(C4255I1 c4255i1, boolean z8, boolean z9, InterfaceC0012m interfaceC0012m, C7735n c7735n, C4458z3 c4458z3, InterfaceC10521b0 interfaceC10521b0, float f8, float f9, int i8, int i9) {
        super(2);
        this.f15955n = c4255i1;
        this.f15956o = z8;
        this.f15957p = z9;
        this.f15958q = interfaceC0012m;
        this.f15959r = c7735n;
        this.f15960s = c4458z3;
        this.f15961t = interfaceC10521b0;
        this.f15962u = f8;
        this.f15963v = f9;
        this.f15964w = i8;
        this.f15965x = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f15964w | 1);
        C4458z3 c4458z3 = this.f15960s;
        InterfaceC10521b0 interfaceC10521b0 = this.f15961t;
        this.f15955n.m7405a(this.f15956o, this.f15957p, this.f15958q, this.f15959r, c4458z3, interfaceC10521b0, this.f15962u, this.f15963v, (C5155q) obj, m8587h0, this.f15965x);
        return C0900B.f3255a;
    }
}
