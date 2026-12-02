package p162T;

import p008B.C0253r0;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p359p0.InterfaceC10521b0;

/* renamed from: T.L */
/* loaded from: classes3.dex */
public final class C4268L extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16093n = 0;

    /* renamed from: o */
    public final /* synthetic */ C6928a f16094o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f16095p;

    /* renamed from: q */
    public final /* synthetic */ boolean f16096q;

    /* renamed from: r */
    public final /* synthetic */ C0253r0 f16097r;

    /* renamed from: s */
    public final /* synthetic */ int f16098s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC7738q f16099t;

    /* renamed from: u */
    public final /* synthetic */ Object f16100u;

    /* renamed from: v */
    public final /* synthetic */ Object f16101v;

    /* renamed from: w */
    public final /* synthetic */ Object f16102w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4268L(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, InterfaceC10521b0 interfaceC10521b0, C4228D c4228d, C4248H c4248h, C0253r0 c0253r0, C6928a c6928a, int i8) {
        super(2);
        this.f16095p = interfaceC5040a;
        this.f16099t = interfaceC7738q;
        this.f16096q = z8;
        this.f16100u = interfaceC10521b0;
        this.f16101v = c4228d;
        this.f16102w = c4248h;
        this.f16097r = c0253r0;
        this.f16094o = c6928a;
        this.f16098s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f16093n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f16098s | 1);
                C6928a c6928a = this.f16094o;
                C4228D c4228d = (C4228D) this.f16101v;
                C4248H c4248h = (C4248H) this.f16102w;
                C0253r0 c0253r0 = this.f16097r;
                AbstractC4362g2.m7467b(this.f16095p, this.f16099t, this.f16096q, (InterfaceC10521b0) this.f16100u, c4228d, c4248h, c0253r0, c6928a, (C5155q) obj, m8587h0);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f16098s | 1);
                C6928a c6928a2 = this.f16094o;
                boolean z8 = this.f16096q;
                C4264K0 c4264k0 = (C4264K0) this.f16102w;
                AbstractC4274M0.m7417b(c6928a2, this.f16095p, (C7735n) this.f16099t, (C6928a) this.f16100u, (C6928a) this.f16101v, z8, c4264k0, this.f16097r, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4268L(C6928a c6928a, InterfaceC5040a interfaceC5040a, C7735n c7735n, C6928a c6928a2, C6928a c6928a3, boolean z8, C4264K0 c4264k0, C0253r0 c0253r0, int i8) {
        super(2);
        this.f16094o = c6928a;
        this.f16095p = interfaceC5040a;
        this.f16099t = c7735n;
        this.f16100u = c6928a2;
        this.f16101v = c6928a3;
        this.f16096q = z8;
        this.f16102w = c4264k0;
        this.f16097r = c0253r0;
        this.f16098s = i8;
    }
}
