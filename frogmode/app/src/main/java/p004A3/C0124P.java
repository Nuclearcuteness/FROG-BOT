package p004A3;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p295i0.C7730i;
import p295i0.InterfaceC7738q;
import p445z3.C12360A;
import p445z3.C12363D;

/* renamed from: A3.P */
/* loaded from: classes3.dex */
public final class C0124P extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f485n;

    /* renamed from: o */
    public final /* synthetic */ C12363D f486o;

    /* renamed from: p */
    public final /* synthetic */ Object f487p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f488q;

    /* renamed from: r */
    public final /* synthetic */ C7730i f489r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f490s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f491t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f492u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f493v;

    /* renamed from: w */
    public final /* synthetic */ int f494w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0124P(C12363D c12363d, InterfaceC7738q interfaceC7738q, C7730i c7730i, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, InterfaceC5042c interfaceC5042c5, int i8) {
        super(2);
        this.f485n = 2;
        this.f486o = c12363d;
        this.f488q = interfaceC7738q;
        this.f489r = c7730i;
        this.f490s = interfaceC5042c;
        this.f491t = interfaceC5042c2;
        this.f492u = interfaceC5042c3;
        this.f493v = interfaceC5042c4;
        this.f487p = interfaceC5042c5;
        this.f494w = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f485n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f494w | 1);
                InterfaceC5042c interfaceC5042c = this.f491t;
                InterfaceC5042c interfaceC5042c2 = this.f492u;
                AbstractC5779a.m9585c(this.f486o, (C12360A) this.f487p, this.f488q, this.f489r, this.f490s, interfaceC5042c, interfaceC5042c2, this.f493v, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f494w | 1);
                InterfaceC5042c interfaceC5042c3 = this.f491t;
                InterfaceC5042c interfaceC5042c4 = this.f492u;
                AbstractC5779a.m9585c(this.f486o, (C12360A) this.f487p, this.f488q, this.f489r, this.f490s, interfaceC5042c3, interfaceC5042c4, this.f493v, (C5155q) obj, m8587h02);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h03 = AbstractC5157r.m8587h0(this.f494w | 1);
                InterfaceC5042c interfaceC5042c5 = this.f492u;
                InterfaceC5042c interfaceC5042c6 = this.f493v;
                AbstractC5779a.m9584b(this.f486o, this.f488q, this.f489r, this.f490s, this.f491t, interfaceC5042c5, interfaceC5042c6, (InterfaceC5042c) this.f487p, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0124P(C12363D c12363d, C12360A c12360a, InterfaceC7738q interfaceC7738q, C7730i c7730i, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, int i8, int i9) {
        super(2);
        this.f485n = i9;
        this.f486o = c12363d;
        this.f487p = c12360a;
        this.f488q = interfaceC7738q;
        this.f489r = c7730i;
        this.f490s = interfaceC5042c;
        this.f491t = interfaceC5042c2;
        this.f492u = interfaceC5042c3;
        this.f493v = interfaceC5042c4;
        this.f494w = i8;
    }
}
