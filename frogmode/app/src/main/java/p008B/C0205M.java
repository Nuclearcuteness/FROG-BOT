package p008B;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;

/* renamed from: B.M */
/* loaded from: classes3.dex */
public final class C0205M extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f709n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC0226e f710o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0232h f711p;

    /* renamed from: q */
    public final /* synthetic */ int f712q;

    /* renamed from: r */
    public final /* synthetic */ int f713r;

    /* renamed from: s */
    public final /* synthetic */ C0216Y f714s;

    /* renamed from: t */
    public final /* synthetic */ C6928a f715t;

    /* renamed from: u */
    public final /* synthetic */ int f716u;

    /* renamed from: v */
    public final /* synthetic */ int f717v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0205M(InterfaceC7738q interfaceC7738q, InterfaceC0226e interfaceC0226e, InterfaceC0232h interfaceC0232h, int i8, int i9, C0216Y c0216y, C6928a c6928a, int i10, int i11) {
        super(2);
        this.f709n = interfaceC7738q;
        this.f710o = interfaceC0226e;
        this.f711p = interfaceC0232h;
        this.f712q = i8;
        this.f713r = i9;
        this.f714s = c0216y;
        this.f715t = c6928a;
        this.f716u = i10;
        this.f717v = i11;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f716u | 1);
        C6928a c6928a = this.f715t;
        int i8 = this.f713r;
        AbstractC0209Q.m529a(this.f709n, this.f710o, this.f711p, this.f712q, i8, this.f714s, c6928a, (C5155q) obj, m8587h0, this.f717v);
        return C0900B.f3255a;
    }
}
