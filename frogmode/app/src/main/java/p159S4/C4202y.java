package p159S4;

import p039E4.C0799B;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: S4.y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4202y implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15756m;

    /* renamed from: n */
    public final /* synthetic */ Object f15757n;

    /* renamed from: o */
    public final /* synthetic */ int f15758o;

    /* renamed from: p */
    public final /* synthetic */ boolean f15759p;

    public /* synthetic */ C4202y(C0799B c0799b, int i8, boolean z8, int i9, int i10) {
        this.f15756m = i10;
        this.f15757n = c0799b;
        this.f15758o = i8;
        this.f15759p = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f15756m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(9);
                AbstractC4167m0.m7364u((C0799B) this.f15757n, this.f15758o, this.f15759p, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(9);
                AbstractC4167m0.m7364u((C0799B) this.f15757n, this.f15758o, this.f15759p, c5155q, m8587h02);
                break;
            default:
                AbstractC4167m0.m7355l(AbstractC5157r.m8587h0(this.f15758o | 1), c5155q, (String) this.f15757n, this.f15759p);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4202y(String str, boolean z8, int i8) {
        this.f15756m = 2;
        this.f15757n = str;
        this.f15759p = z8;
        this.f15758o = i8;
    }
}
