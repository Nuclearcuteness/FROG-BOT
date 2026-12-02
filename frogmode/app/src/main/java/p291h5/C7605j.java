package p291h5;

import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p180V0.C4871t;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: h5.j */
/* loaded from: classes3.dex */
public final class C7605j implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f31388m;

    /* renamed from: n */
    public final /* synthetic */ boolean f31389n;

    public C7605j(boolean z8, boolean z9) {
        this.f31388m = z8;
        this.f31389n = z9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(this.f31388m ? "Show me" : this.f31389n ? "Got it" : "Next", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196608, 0, 131038);
        }
        return C0900B.f3255a;
    }
}
