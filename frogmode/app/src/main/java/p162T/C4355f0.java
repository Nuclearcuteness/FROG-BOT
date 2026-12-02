package p162T;

import p008B.C0253r0;
import p041E6.C0900B;
import p137Q0.C3617M;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: T.f0 */
/* loaded from: classes3.dex */
public final class C4355f0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C4417r2 f16638n;

    /* renamed from: o */
    public final /* synthetic */ boolean f16639o;

    /* renamed from: p */
    public final /* synthetic */ boolean f16640p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f16641q;

    /* renamed from: r */
    public final /* synthetic */ C3617M f16642r;

    /* renamed from: s */
    public final /* synthetic */ C6928a f16643s;

    /* renamed from: t */
    public final /* synthetic */ C6928a f16644t;

    /* renamed from: u */
    public final /* synthetic */ float f16645u;

    /* renamed from: v */
    public final /* synthetic */ C0253r0 f16646v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4355f0(C4417r2 c4417r2, boolean z8, boolean z9, C6928a c6928a, C3617M c3617m, C6928a c6928a2, C6928a c6928a3, float f8, C0253r0 c0253r0) {
        super(2);
        this.f16638n = c4417r2;
        this.f16639o = z8;
        this.f16640p = z9;
        this.f16641q = c6928a;
        this.f16642r = c3617m;
        this.f16643s = c6928a2;
        this.f16644t = c6928a3;
        this.f16645u = f8;
        this.f16646v = c0253r0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4417r2 c4417r2 = this.f16638n;
            boolean z8 = this.f16639o;
            boolean z9 = this.f16640p;
            AbstractC4365h0.m7480e(this.f16641q, this.f16642r, !z8 ? c4417r2.f17040f : !z9 ? c4417r2.f17036b : c4417r2.f17045k, this.f16643s, this.f16644t, !z8 ? c4417r2.f17041g : !z9 ? c4417r2.f17037c : c4417r2.f17046l, !z8 ? c4417r2.f17042h : !z9 ? c4417r2.f17038d : c4417r2.f17047m, this.f16645u, this.f16646v, c5155q, 0);
        }
        return C0900B.f3255a;
    }
}
