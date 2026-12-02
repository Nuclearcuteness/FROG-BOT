package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: R4.W0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3842W0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13950m;

    /* renamed from: n */
    public final /* synthetic */ String f13951n;

    /* renamed from: o */
    public final /* synthetic */ String f13952o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f13953p;

    public /* synthetic */ C3842W0(String str, String str2, InterfaceC5040a interfaceC5040a, int i8, int i9) {
        this.f13950m = i9;
        this.f13951n = str;
        this.f13952o = str2;
        this.f13953p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f13950m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                AbstractC3780G1.m7035o(this.f13951n, this.f13952o, this.f13953p, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(1);
                AbstractC3780G1.m7035o(this.f13951n, this.f13952o, this.f13953p, c5155q, m8587h02);
                break;
            case 2:
                int m8587h03 = AbstractC5157r.m8587h0(1);
                AbstractC3780G1.m7001Q(this.f13951n, this.f13952o, this.f13953p, c5155q, m8587h03);
                break;
            default:
                int m8587h04 = AbstractC5157r.m8587h0(1);
                AbstractC3780G1.m7001Q(this.f13951n, this.f13952o, this.f13953p, c5155q, m8587h04);
                break;
        }
        return C0900B.f3255a;
    }
}
