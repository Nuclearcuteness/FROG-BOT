package p159S4;

import com.anilili.data.model.Media;
import java.util.Iterator;
import java.util.List;
import p008B.C0253r0;
import p008B.InterfaceC0262w;
import p017C.C0396I;
import p039E4.C0798A;
import p039E4.C0799B;
import p039E4.C0854p0;
import p041E6.C0900B;
import p069I.C1522f;
import p078J.C1799C0;
import p091K4.C2221Q3;
import p133P4.C3531v;
import p150R4.C3880e2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.InterfaceC5441h;
import p342n0.C10257p;

/* renamed from: S4.g0 */
/* loaded from: classes3.dex */
public final class C4149g0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f15391A;

    /* renamed from: B */
    public final /* synthetic */ int f15392B;

    /* renamed from: m */
    public final /* synthetic */ C3531v f15393m;

    /* renamed from: n */
    public final /* synthetic */ Media f15394n;

    /* renamed from: o */
    public final /* synthetic */ C4077H0 f15395o;

    /* renamed from: p */
    public final /* synthetic */ boolean f15396p;

    /* renamed from: q */
    public final /* synthetic */ String f15397q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5046g f15398r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f15399s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f15400t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f15401u;

    /* renamed from: v */
    public final /* synthetic */ C10257p f15402v;

    /* renamed from: w */
    public final /* synthetic */ C10257p f15403w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f15404x;

    /* renamed from: y */
    public final /* synthetic */ C0396I f15405y;

    /* renamed from: z */
    public final /* synthetic */ C0253r0 f15406z;

    public C4149g0(C3531v c3531v, Media media, C4077H0 c4077h0, boolean z8, String str, InterfaceC5046g interfaceC5046g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C10257p c10257p, C10257p c10257p2, InterfaceC5122Z interfaceC5122Z, C0396I c0396i, C0253r0 c0253r0, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f15393m = c3531v;
        this.f15394n = media;
        this.f15395o = c4077h0;
        this.f15396p = z8;
        this.f15397q = str;
        this.f15398r = interfaceC5046g;
        this.f15399s = interfaceC5042c;
        this.f15400t = interfaceC5042c2;
        this.f15401u = interfaceC5042c3;
        this.f15402v = c10257p;
        this.f15403w = c10257p2;
        this.f15404x = interfaceC5122Z;
        this.f15405y = c0396i;
        this.f15406z = c0253r0;
        this.f15391A = interfaceC5122Z2;
        this.f15392B = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        boolean z8;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$PullRefreshContainer");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4148g c4148g = (C4148g) this.f15393m.f12820a;
            C1522f c1522f = AbstractC4167m0.f15566a;
            InterfaceC5122Z interfaceC5122Z = this.f15391A;
            Iterator it = ((List) interfaceC5122Z.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj4 = null;
                    break;
                }
                obj4 = it.next();
                if (((C0799B) obj4).f2861a == this.f15392B) {
                    break;
                }
            }
            C0799B c0799b = (C0799B) obj4;
            List list = (List) interfaceC5122Z.getValue();
            Media media = this.f15394n;
            C0854p0 c0854p0 = new C0854p0(media.getId(), 32, media.getAverageScore(), media.getTitle().getPreferred(), media.getCoverImage().getBest(), media.getFormat());
            c5155q.m8506Y(5004770);
            Object obj6 = this.f15395o;
            boolean m8524i = c5155q.m8524i(obj6);
            Object m8497O = c5155q.m8497O();
            Object obj7 = C5145l.f20694a;
            if (m8524i || m8497O == obj7) {
                obj5 = obj7;
                m8497O = new C1799C0(1, obj6, C4077H0.class, "selectSeason", "selectSeason(I)V", 0, 22);
                c5155q.m8525i0(m8497O);
            } else {
                obj5 = obj7;
            }
            InterfaceC5441h interfaceC5441h = (AbstractC5442i) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(obj6);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == obj5) {
                z8 = false;
                Object c2221q3 = new C2221Q3(2, obj6, C4077H0.class, "providerCatalog", "providerCatalog(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 4);
                c5155q.m8525i0(c2221q3);
                m8497O2 = c2221q3;
            } else {
                z8 = false;
            }
            c5155q.m8536q(z8);
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) interfaceC5441h;
            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) ((AbstractC5442i) m8497O2);
            c5155q.m8506Y(5004770);
            InterfaceC5122Z interfaceC5122Z2 = this.f15404x;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z2);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj5) {
                m8497O3 = new C3880e2(9, interfaceC5122Z2);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(z8);
            C0798A c0798a = C0799B.Companion;
            AbstractC4167m0.m7346c(c4148g, this.f15396p, this.f15397q, c0799b, list, c0854p0, this.f15398r, this.f15399s, this.f15400t, this.f15401u, interfaceC5042c, interfaceC5044e, this.f15402v, this.f15403w, (InterfaceC5040a) m8497O3, this.f15405y, this.f15406z, c5155q, 4096);
        }
        return C0900B.f3255a;
    }
}
