package p159S4;

import java.util.List;
import p008B.InterfaceC0262w;
import p041E6.C0900B;
import p078J.C1799C0;
import p091K4.C2221Q3;
import p133P4.C3531v;
import p150R4.C3880e2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p342n0.C10257p;

/* renamed from: S4.a0 */
/* loaded from: classes3.dex */
public final class C4131a0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C3531v f15276m;

    /* renamed from: n */
    public final /* synthetic */ boolean f15277n;

    /* renamed from: o */
    public final /* synthetic */ String f15278o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5046g f15279p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f15280q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f15281r;

    /* renamed from: s */
    public final /* synthetic */ C4077H0 f15282s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f15283t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f15284u;

    /* renamed from: v */
    public final /* synthetic */ String f15285v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f15286w;

    public C4131a0(C3531v c3531v, boolean z8, String str, InterfaceC5046g interfaceC5046g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C4077H0 c4077h0, C10257p c10257p, InterfaceC5122Z interfaceC5122Z, String str2, InterfaceC5122Z interfaceC5122Z2) {
        this.f15276m = c3531v;
        this.f15277n = z8;
        this.f15278o = str;
        this.f15279p = interfaceC5046g;
        this.f15280q = interfaceC5042c;
        this.f15281r = interfaceC5042c2;
        this.f15282s = c4077h0;
        this.f15283t = c10257p;
        this.f15284u = interfaceC5122Z;
        this.f15285v = str2;
        this.f15286w = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$PullRefreshContainer");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4148g c4148g = (C4148g) this.f15276m.f12820a;
            List list = (List) this.f15286w.getValue();
            c5155q.m8506Y(5004770);
            C4077H0 c4077h0 = this.f15282s;
            boolean m8524i = c5155q.m8524i(c4077h0);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                C1799C0 c1799c0 = new C1799C0(1, c4077h0, C4077H0.class, "selectSeason", "selectSeason(I)V", 0, 21);
                c5155q.m8525i0(c1799c0);
                m8497O = c1799c0;
            }
            c5155q.m8536q(false);
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) ((AbstractC5442i) m8497O);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(c4077h0);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == c5112u) {
                C2221Q3 c2221q3 = new C2221Q3(2, c4077h0, C4077H0.class, "providerCatalog", "providerCatalog(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 3);
                c5155q.m8525i0(c2221q3);
                m8497O2 = c2221q3;
            }
            c5155q.m8536q(false);
            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) ((AbstractC5442i) m8497O2);
            c5155q.m8506Y(5004770);
            InterfaceC5122Z interfaceC5122Z = this.f15284u;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == c5112u) {
                m8497O3 = new C3880e2(8, interfaceC5122Z);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC5042c interfaceC5042c2 = this.f15281r;
            C10257p c10257p = this.f15283t;
            AbstractC4107R1.m7273b(c4148g, this.f15277n, this.f15278o, list, this.f15279p, this.f15280q, interfaceC5042c2, interfaceC5042c, interfaceC5044e, c10257p, (InterfaceC5040a) m8497O3, this.f15285v, c5155q, 805306368);
        }
        return C0900B.f3255a;
    }
}
