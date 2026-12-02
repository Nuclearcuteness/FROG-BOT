package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.W1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3843W1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13954m;

    /* renamed from: n */
    public final /* synthetic */ boolean f13955n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f13956o;

    /* renamed from: p */
    public final /* synthetic */ int f13957p;

    public /* synthetic */ C3843W1(int i8, boolean z8, InterfaceC7738q interfaceC7738q, int i9) {
        this.f13954m = 0;
        this.f13957p = i8;
        this.f13955n = z8;
        this.f13956o = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f13954m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f13955n;
                AbstractC3780G1.m6988D(this.f13957p, m8587h0, c5155q, this.f13956o, z8);
                break;
            case 1:
                AbstractC3980y2.m7131c(this.f13955n, this.f13956o, c5155q, AbstractC5157r.m8587h0(this.f13957p | 1));
                break;
            default:
                AbstractC3980y2.m7131c(this.f13955n, this.f13956o, c5155q, AbstractC5157r.m8587h0(this.f13957p | 1));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3843W1(boolean z8, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f13954m = i9;
        this.f13955n = z8;
        this.f13956o = interfaceC7738q;
        this.f13957p = i8;
    }
}
