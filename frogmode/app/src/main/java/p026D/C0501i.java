package p026D;

import p008B.C0253r0;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0232h;
import p041E6.C0900B;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;
import p432y.C12025m;

/* renamed from: D.i */
/* loaded from: classes3.dex */
public final class C0501i extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f1767n = 0;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f1768o;

    /* renamed from: p */
    public final /* synthetic */ C0488K f1769p;

    /* renamed from: q */
    public final /* synthetic */ C0253r0 f1770q;

    /* renamed from: r */
    public final /* synthetic */ C12025m f1771r;

    /* renamed from: s */
    public final /* synthetic */ boolean f1772s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC0232h f1773t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC0226e f1774u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f1775v;

    /* renamed from: w */
    public final /* synthetic */ int f1776w;

    /* renamed from: x */
    public final /* synthetic */ int f1777x;

    /* renamed from: y */
    public final /* synthetic */ Object f1778y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0501i(InterfaceC0497e interfaceC0497e, InterfaceC7738q interfaceC7738q, C0488K c0488k, C0253r0 c0253r0, InterfaceC0232h interfaceC0232h, InterfaceC0226e interfaceC0226e, C12025m c12025m, boolean z8, InterfaceC5042c interfaceC5042c, int i8, int i9) {
        super(2);
        this.f1778y = interfaceC0497e;
        this.f1768o = interfaceC7738q;
        this.f1769p = c0488k;
        this.f1770q = c0253r0;
        this.f1773t = interfaceC0232h;
        this.f1774u = interfaceC0226e;
        this.f1771r = c12025m;
        this.f1772s = z8;
        this.f1775v = interfaceC5042c;
        this.f1776w = i8;
        this.f1777x = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f1767n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f1776w | 1);
                InterfaceC0497e interfaceC0497e = (InterfaceC0497e) this.f1778y;
                InterfaceC0232h interfaceC0232h = this.f1773t;
                InterfaceC0226e interfaceC0226e = this.f1774u;
                C12025m c12025m = this.f1771r;
                AbstractC4881d.m8095b(interfaceC0497e, this.f1768o, this.f1769p, this.f1770q, interfaceC0232h, interfaceC0226e, c12025m, this.f1772s, this.f1775v, (C5155q) obj, m8587h0, this.f1777x);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f1776w | 1);
                int m8587h03 = AbstractC5157r.m8587h0(this.f1777x);
                InterfaceC0226e interfaceC0226e2 = this.f1774u;
                InterfaceC0232h interfaceC0232h2 = this.f1773t;
                AbstractC5427e.m8916b(this.f1768o, this.f1769p, (C0499g) this.f1778y, this.f1770q, this.f1771r, this.f1772s, interfaceC0232h2, interfaceC0226e2, this.f1775v, (C5155q) obj, m8587h02, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0501i(InterfaceC7738q interfaceC7738q, C0488K c0488k, C0499g c0499g, C0253r0 c0253r0, C12025m c12025m, boolean z8, InterfaceC0232h interfaceC0232h, InterfaceC0226e interfaceC0226e, InterfaceC5042c interfaceC5042c, int i8, int i9) {
        super(2);
        this.f1768o = interfaceC7738q;
        this.f1769p = c0488k;
        this.f1778y = c0499g;
        this.f1770q = c0253r0;
        this.f1771r = c12025m;
        this.f1772s = z8;
        this.f1773t = interfaceC0232h;
        this.f1774u = interfaceC0226e;
        this.f1775v = interfaceC5042c;
        this.f1776w = i8;
        this.f1777x = i9;
    }
}
