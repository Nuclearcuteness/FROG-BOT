package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.D0 */
/* loaded from: classes3.dex */
public final class C4229D0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f15856n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f15857o;

    /* renamed from: p */
    public final /* synthetic */ boolean f15858p;

    /* renamed from: q */
    public final /* synthetic */ C4224C0 f15859q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5044e f15860r;

    /* renamed from: s */
    public final /* synthetic */ int f15861s;

    /* renamed from: t */
    public final /* synthetic */ int f15862t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4229D0(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, C4224C0 c4224c0, InterfaceC5044e interfaceC5044e, int i8, int i9) {
        super(2);
        this.f15856n = interfaceC5040a;
        this.f15857o = interfaceC7738q;
        this.f15858p = z8;
        this.f15859q = c4224c0;
        this.f15860r = interfaceC5044e;
        this.f15861s = i8;
        this.f15862t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f15861s | 1);
        C4224C0 c4224c0 = this.f15859q;
        AbstractC4362g2.m7468c(this.f15856n, this.f15857o, this.f15858p, c4224c0, this.f15860r, (C5155q) obj, m8587h0, this.f15862t);
        return C0900B.f3255a;
    }
}
