package p282g5;

import p041E6.C0900B;
import p150R4.C3926n3;
import p162T.AbstractC4254I0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p261e0.C6928a;

/* renamed from: g5.o */
/* loaded from: classes.dex */
public final class C7509o implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ C7503i f30971m;

    /* renamed from: n */
    public final /* synthetic */ boolean f30972n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f30973o;

    public C7509o(C7503i c7503i, boolean z8, C6928a c6928a) {
        this.f30971m = c7503i;
        this.f30972n = z8;
        this.f30973o = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4254I0.m7402a(this.f30971m.f30948a, null, this.f30972n ? AbstractC7512r.f30982b : AbstractC7512r.f30981a, AbstractC6929b.m12224b(-572926315, new C3926n3(this.f30973o, 5), c5155q), c5155q, 3072, 2);
        }
        return C0900B.f3255a;
    }
}
