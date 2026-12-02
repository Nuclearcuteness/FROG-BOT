package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p228a5.AbstractC5988i;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9802X7;

/* renamed from: R4.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3862b implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14047m;

    /* renamed from: n */
    public final /* synthetic */ String f14048n;

    /* renamed from: o */
    public final /* synthetic */ String f14049o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f14050p;

    /* renamed from: q */
    public final /* synthetic */ int f14051q;

    public /* synthetic */ C3862b(String str, String str2, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14047m = i9;
        this.f14048n = str;
        this.f14049o = str2;
        this.f14050p = interfaceC7738q;
        this.f14051q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14047m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(this.f14051q | 1);
                AbstractC3902j.m7096h(this.f14048n, this.f14049o, this.f14050p, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(this.f14051q | 1);
                AbstractC5988i.m9867k(this.f14048n, this.f14049o, this.f14050p, c5155q, m8587h02);
                break;
            case 2:
                int m8587h03 = AbstractC5157r.m8587h0(this.f14051q | 1);
                AbstractC5988i.m9869m(this.f14048n, this.f14049o, this.f14050p, c5155q, m8587h03);
                break;
            case 3:
                int m8587h04 = AbstractC5157r.m8587h0(this.f14051q | 1);
                AbstractC5852a.m9669h(this.f14048n, this.f14049o, this.f14050p, c5155q, m8587h04);
                break;
            default:
                int m8587h05 = AbstractC5157r.m8587h0(this.f14051q | 1);
                AbstractC9802X7.m16010w(this.f14048n, this.f14049o, this.f14050p, c5155q, m8587h05);
                break;
        }
        return C0900B.f3255a;
    }
}
