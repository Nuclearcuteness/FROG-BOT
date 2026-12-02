package p329l5;

import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p320k5.C9002A7;
import p320k5.C9071I4;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;

/* renamed from: l5.G2 */
/* loaded from: classes3.dex */
public final class C9645G2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ C9193W1 f40696m;

    /* renamed from: n */
    public final /* synthetic */ C9132P2 f40697n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f40698o;

    /* renamed from: p */
    public final /* synthetic */ boolean f40699p;

    public C9645G2(C9193W1 c9193w1, C9132P2 c9132p2, C9181U7 c9181u7, boolean z8) {
        this.f40696m = c9193w1;
        this.f40697n = c9132p2;
        this.f40698o = c9181u7;
        this.f40699p = z8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C9193W1 c9193w1 = this.f40696m;
        C9132P2 c9132p2 = this.f40697n;
        c9193w1.m15341f(c9132p2);
        C9181U7 c9181u7 = this.f40698o;
        C9071I4 c9071i4 = c9181u7.f38641c;
        c9071i4.getClass();
        int i8 = c9132p2.f38350a;
        c9071i4.m15209h(AbstractC4759u.m7871M(Integer.valueOf(i8)));
        c9181u7.m15318o(this.f40699p ? new C9101L7(i8, 1) : new C9002A7(i8));
        return C0900B.f3255a;
    }
}
