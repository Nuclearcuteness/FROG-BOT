package p329l5;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p320k5.C9132P2;

/* renamed from: l5.K4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9683K4 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f40903m;

    /* renamed from: n */
    public final /* synthetic */ C9132P2 f40904n;

    public /* synthetic */ C9683K4(C9132P2 c9132p2, int i8) {
        this.f40903m = i8;
        this.f40904n = c9132p2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f40903m) {
            case 0:
                C9132P2 c9132p2 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p2, "it");
                C9132P2 c9132p22 = this.f40904n;
                return Boolean.valueOf(c9132p2.f38350a != c9132p22.f38350a && AbstractC5444k.m9023c(c9132p2.f38353d, c9132p22.f38353d));
            default:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Continue " + this.f40904n.f38352c);
                return C0900B.f3255a;
        }
    }
}
