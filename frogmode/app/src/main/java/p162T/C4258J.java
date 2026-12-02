package p162T;

import p004A3.C0149w;
import p008B.C0253r0;
import p041E6.C0900B;
import p170U.AbstractC4633t;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;

/* renamed from: T.J */
/* loaded from: classes.dex */
public final class C4258J extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ long f16032n;

    /* renamed from: o */
    public final /* synthetic */ C0253r0 f16033o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5045f f16034p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4258J(long j8, C0253r0 c0253r0, InterfaceC5045f interfaceC5045f) {
        super(2);
        this.f16032n = j8;
        this.f16033o = c0253r0;
        this.f16034p = interfaceC5045f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4633t.m7683a(this.f16032n, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, AbstractC6929b.m12224b(1327513942, new C0149w(this.f16033o, 10, this.f16034p), c5155q), c5155q, 384);
        }
        return C0900B.f3255a;
    }
}
