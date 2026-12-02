package p300i5;

import com.anilili.data.model.StreamItem;
import p041E6.C0900B;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p342n0.C10257p;

/* renamed from: i5.v4 */
/* loaded from: classes3.dex */
public final class C8255v4 implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f35495A;

    /* renamed from: B */
    public final /* synthetic */ C5136g0 f35496B;

    /* renamed from: m */
    public final /* synthetic */ boolean f35497m;

    /* renamed from: n */
    public final /* synthetic */ C3679c f35498n;

    /* renamed from: o */
    public final /* synthetic */ boolean f35499o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f35500p;

    /* renamed from: q */
    public final /* synthetic */ C5136g0 f35501q;

    /* renamed from: r */
    public final /* synthetic */ C5130d0 f35502r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5113U0 f35503s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35504t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f35505u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35506v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f35507w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f35508x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f35509y;

    /* renamed from: z */
    public final /* synthetic */ C10257p f35510z;

    public C8255v4(boolean z8, C3679c c3679c, boolean z9, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5130d0 c5130d0, InterfaceC5113U0 interfaceC5113U0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z3, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C10257p c10257p, C5136g0 c5136g05, C5136g0 c5136g06) {
        this.f35497m = z8;
        this.f35498n = c3679c;
        this.f35499o = z9;
        this.f35500p = interfaceC5122Z;
        this.f35501q = c5136g0;
        this.f35502r = c5130d0;
        this.f35503s = interfaceC5113U0;
        this.f35504t = interfaceC5122Z2;
        this.f35505u = interfaceC5040a;
        this.f35506v = interfaceC5122Z3;
        this.f35507w = c5136g02;
        this.f35508x = c5136g03;
        this.f35509y = c5136g04;
        this.f35510z = c10257p;
        this.f35495A = c5136g05;
        this.f35496B = c5136g06;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        boolean z8;
        Boolean bool;
        Boolean bool2;
        C5112U c5112u;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z9 = this.f35497m;
            Boolean valueOf = Boolean.valueOf(z9);
            C3679c c3679c = this.f35498n;
            Boolean valueOf2 = Boolean.valueOf(c3679c.m6847i());
            boolean z10 = this.f35499o;
            Boolean valueOf3 = Boolean.valueOf(z10);
            c5155q.m8506Y(-1224400529);
            boolean m8522h = c5155q.m8522h(z10) | c5155q.m8522h(z9) | c5155q.m8520g(c3679c);
            InterfaceC5122Z interfaceC5122Z = this.f35500p;
            boolean m8520g = m8522h | c5155q.m8520g(interfaceC5122Z);
            C5136g0 c5136g0 = this.f35501q;
            boolean m8520g2 = m8520g | c5155q.m8520g(c5136g0);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (m8520g2 || m8497O == c5112u2) {
                z8 = z9;
                bool = valueOf2;
                bool2 = valueOf3;
                c5112u = c5112u2;
                C8235t4 c8235t4 = new C8235t4(this.f35497m, c3679c, this.f35499o, this.f35506v, this.f35507w, this.f35508x, this.f35509y, interfaceC5122Z, c5136g0, this.f35510z, null);
                c5155q.m8525i0(c8235t4);
                m8497O = c8235t4;
            } else {
                z8 = z9;
                bool = valueOf2;
                bool2 = valueOf3;
                c5112u = c5112u2;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8588i(valueOf, bool, bool2, (InterfaceC5044e) m8497O, c5155q);
            Boolean valueOf4 = Boolean.valueOf(z8);
            String url = ((StreamItem) this.f35495A.getValue()).getUrl();
            c5155q.m8506Y(-1224400529);
            boolean m8522h2 = c5155q.m8522h(z8) | c5155q.m8520g(this.f35502r) | c5155q.m8520g(this.f35503s) | c5155q.m8520g(this.f35504t) | c5155q.m8520g(this.f35505u);
            Object m8497O2 = c5155q.m8497O();
            if (m8522h2 || m8497O2 == c5112u) {
                C5136g0 c5136g02 = this.f35496B;
                C8245u4 c8245u4 = new C8245u4(this.f35497m, this.f35505u, this.f35502r, this.f35503s, c5136g02, this.f35504t, null);
                c5155q.m8525i0(c8245u4);
                m8497O2 = c8245u4;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8588i(valueOf4, url, 8, (InterfaceC5044e) m8497O2, c5155q);
        }
        return C0900B.f3255a;
    }
}
