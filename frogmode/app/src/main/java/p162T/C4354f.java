package p162T;

import p041E6.C0900B;
import p179V.AbstractC4824e;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p359p0.InterfaceC10521b0;

/* renamed from: T.f */
/* loaded from: classes3.dex */
public final class C4354f extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5044e f16628n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f16629o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC10521b0 f16630p;

    /* renamed from: q */
    public final /* synthetic */ long f16631q;

    /* renamed from: r */
    public final /* synthetic */ float f16632r;

    /* renamed from: s */
    public final /* synthetic */ long f16633s;

    /* renamed from: t */
    public final /* synthetic */ long f16634t;

    /* renamed from: u */
    public final /* synthetic */ long f16635u;

    /* renamed from: v */
    public final /* synthetic */ C6928a f16636v;

    /* renamed from: w */
    public final /* synthetic */ C6928a f16637w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4354f(InterfaceC5044e interfaceC5044e, C6928a c6928a, InterfaceC10521b0 interfaceC10521b0, long j8, float f8, long j9, long j10, long j11, C6928a c6928a2, C6928a c6928a3) {
        super(2);
        this.f16628n = interfaceC5044e;
        this.f16629o = c6928a;
        this.f16630p = interfaceC10521b0;
        this.f16631q = j8;
        this.f16632r = f8;
        this.f16633s = j9;
        this.f16634t = j10;
        this.f16635u = j11;
        this.f16636v = c6928a2;
        this.f16637w = c6928a3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C6928a m12224b = AbstractC6929b.m12224b(1163543932, new C4349e(this.f16636v, this.f16637w, 1), c5155q);
            int i8 = AbstractC4824e.f19251a;
            AbstractC4369i.m7482a(m12224b, null, this.f16628n, this.f16629o, this.f16630p, this.f16631q, this.f16632r, AbstractC4380k0.m7493d(26, c5155q), this.f16633s, this.f16634t, this.f16635u, c5155q, 6);
        }
        return C0900B.f3255a;
    }
}
