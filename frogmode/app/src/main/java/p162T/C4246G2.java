package p162T;

import p000A.C0013n;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.G2 */
/* loaded from: classes3.dex */
public final class C4246G2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C4266K2 f15966n;

    /* renamed from: o */
    public final /* synthetic */ C0013n f15967o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f15968p;

    /* renamed from: q */
    public final /* synthetic */ C4231D2 f15969q;

    /* renamed from: r */
    public final /* synthetic */ boolean f15970r;

    /* renamed from: s */
    public final /* synthetic */ long f15971s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4246G2(C4266K2 c4266k2, C0013n c0013n, InterfaceC7738q interfaceC7738q, C4231D2 c4231d2, boolean z8, long j8, int i8) {
        super(2);
        this.f15966n = c4266k2;
        this.f15967o = c0013n;
        this.f15968p = interfaceC7738q;
        this.f15969q = c4231d2;
        this.f15970r = z8;
        this.f15971s = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(196609);
        InterfaceC7738q interfaceC7738q = this.f15968p;
        C4231D2 c4231d2 = this.f15969q;
        this.f15966n.m7410a(this.f15967o, interfaceC7738q, c4231d2, this.f15970r, this.f15971s, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
