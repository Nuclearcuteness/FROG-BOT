package p017C;

import p008B.C0253r0;
import p008B.InterfaceC0232h;
import p041E6.C0900B;
import p162T.AbstractC4362g2;
import p162T.AbstractC4389m;
import p162T.C4228D;
import p162T.C4264K0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.C7728g;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p359p0.InterfaceC10521b0;
import p415w.C11700w;
import p432y.C12025m;
import p442z0.AbstractC12295c;

/* renamed from: C.b */
/* loaded from: classes3.dex */
public final class C0402b extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f1373n = 2;

    /* renamed from: o */
    public final /* synthetic */ boolean f1374o;

    /* renamed from: p */
    public final /* synthetic */ C0253r0 f1375p;

    /* renamed from: q */
    public final /* synthetic */ int f1376q;

    /* renamed from: r */
    public final /* synthetic */ int f1377r;

    /* renamed from: s */
    public final /* synthetic */ Object f1378s;

    /* renamed from: t */
    public final /* synthetic */ Object f1379t;

    /* renamed from: u */
    public final /* synthetic */ Object f1380u;

    /* renamed from: v */
    public final /* synthetic */ Object f1381v;

    /* renamed from: w */
    public final /* synthetic */ Object f1382w;

    /* renamed from: x */
    public final /* synthetic */ Object f1383x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0402b(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, InterfaceC10521b0 interfaceC10521b0, C4228D c4228d, C11700w c11700w, C0253r0 c0253r0, C6928a c6928a, int i8, int i9) {
        super(2);
        this.f1379t = interfaceC5040a;
        this.f1378s = interfaceC7738q;
        this.f1374o = z8;
        this.f1380u = interfaceC10521b0;
        this.f1381v = c4228d;
        this.f1382w = c11700w;
        this.f1375p = c0253r0;
        this.f1383x = c6928a;
        this.f1376q = i8;
        this.f1377r = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f1373n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f1376q | 1);
                C12025m c12025m = (C12025m) this.f1382w;
                AbstractC12295c.m19526c((InterfaceC7738q) this.f1378s, (C0396I) this.f1379t, this.f1375p, (InterfaceC0232h) this.f1380u, (C7728g) this.f1381v, c12025m, this.f1374o, (InterfaceC5042c) this.f1383x, (C5155q) obj, m8587h0, this.f1377r);
                break;
            case 1:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f1376q | 1);
                C6928a c6928a = (C6928a) this.f1378s;
                C4264K0 c4264k0 = (C4264K0) this.f1383x;
                AbstractC4389m.m7495b(c6928a, (InterfaceC5040a) this.f1379t, (C7735n) this.f1380u, (C6928a) this.f1381v, (C6928a) this.f1382w, this.f1374o, c4264k0, this.f1375p, (C5155q) obj, m8587h02, this.f1377r);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h03 = AbstractC5157r.m8587h0(this.f1376q | 1);
                C6928a c6928a2 = (C6928a) this.f1383x;
                C0253r0 c0253r0 = this.f1375p;
                AbstractC4362g2.m7469d((InterfaceC5040a) this.f1379t, (InterfaceC7738q) this.f1378s, this.f1374o, (InterfaceC10521b0) this.f1380u, (C4228D) this.f1381v, (C11700w) this.f1382w, c0253r0, c6928a2, (C5155q) obj, m8587h03, this.f1377r);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0402b(C6928a c6928a, InterfaceC5040a interfaceC5040a, C7735n c7735n, C6928a c6928a2, C6928a c6928a3, boolean z8, C4264K0 c4264k0, C0253r0 c0253r0, int i8, int i9) {
        super(2);
        this.f1378s = c6928a;
        this.f1379t = interfaceC5040a;
        this.f1380u = c7735n;
        this.f1381v = c6928a2;
        this.f1382w = c6928a3;
        this.f1374o = z8;
        this.f1383x = c4264k0;
        this.f1375p = c0253r0;
        this.f1376q = i8;
        this.f1377r = i9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0402b(InterfaceC7738q interfaceC7738q, C0396I c0396i, C0253r0 c0253r0, InterfaceC0232h interfaceC0232h, C7728g c7728g, C12025m c12025m, boolean z8, InterfaceC5042c interfaceC5042c, int i8, int i9) {
        super(2);
        this.f1378s = interfaceC7738q;
        this.f1379t = c0396i;
        this.f1375p = c0253r0;
        this.f1380u = interfaceC0232h;
        this.f1381v = c7728g;
        this.f1382w = c12025m;
        this.f1374o = z8;
        this.f1383x = interfaceC5042c;
        this.f1376q = i8;
        this.f1377r = i9;
    }
}
