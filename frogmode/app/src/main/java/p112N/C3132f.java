package p112N;

import p041E6.C0900B;
import p058G5.AbstractC1302e;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p235b1.EnumC6306h;
import p295i0.InterfaceC7738q;

/* renamed from: N.f */
/* loaded from: classes3.dex */
public final class C3132f extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f11222n = 0;

    /* renamed from: o */
    public final /* synthetic */ boolean f11223o;

    /* renamed from: p */
    public final /* synthetic */ int f11224p;

    /* renamed from: q */
    public final /* synthetic */ Object f11225q;

    /* renamed from: r */
    public final /* synthetic */ Object f11226r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3132f(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, int i8) {
        super(2);
        this.f11225q = interfaceC7738q;
        this.f11226r = interfaceC5040a;
        this.f11223o = z8;
        this.f11224p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f11222n;
        C5155q c5155q = (C5155q) obj;
        ((Number) obj2).intValue();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(this.f11224p | 1);
                boolean z8 = this.f11223o;
                AbstractC4002a.m7161c(m8587h0, (InterfaceC5040a) this.f11226r, c5155q, (InterfaceC7738q) this.f11225q, z8);
                break;
            default:
                int m8587h02 = AbstractC5157r.m8587h0(this.f11224p | 1);
                AbstractC1302e.m2722d(this.f11223o, (EnumC6306h) this.f11225q, (C3117N) this.f11226r, c5155q, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3132f(boolean z8, EnumC6306h enumC6306h, C3117N c3117n, int i8) {
        super(2);
        this.f11223o = z8;
        this.f11225q = enumC6306h;
        this.f11226r = c3117n;
        this.f11224p = i8;
    }
}
