package p300i5;

import com.anilili.data.model.StreamItem;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p396t3.C11122w;

/* renamed from: i5.s4 */
/* loaded from: classes3.dex */
public final class C8225s4 implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5130d0 f35246A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5044e f35247B;

    /* renamed from: C */
    public final /* synthetic */ C5132e0 f35248C;

    /* renamed from: D */
    public final /* synthetic */ C5132e0 f35249D;

    /* renamed from: E */
    public final /* synthetic */ C5136g0 f35250E;

    /* renamed from: F */
    public final /* synthetic */ C5136g0 f35251F;

    /* renamed from: G */
    public final /* synthetic */ C5136g0 f35252G;

    /* renamed from: H */
    public final /* synthetic */ C5136g0 f35253H;

    /* renamed from: m */
    public final /* synthetic */ EnumC7890J5 f35254m;

    /* renamed from: n */
    public final /* synthetic */ long f35255n;

    /* renamed from: o */
    public final /* synthetic */ Long f35256o;

    /* renamed from: p */
    public final /* synthetic */ Long f35257p;

    /* renamed from: q */
    public final /* synthetic */ Long f35258q;

    /* renamed from: r */
    public final /* synthetic */ long f35259r;

    /* renamed from: s */
    public final /* synthetic */ Long f35260s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f35261t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f35262u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35263v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f35264w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35265x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f35266y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f35267z;

    public C8225s4(EnumC7890J5 enumC7890J5, long j8, Long l8, Long l9, Long l10, long j9, Long l11, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5130d0 c5130d0, InterfaceC5044e interfaceC5044e, C5132e0 c5132e0, C5132e0 c5132e02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06) {
        this.f35254m = enumC7890J5;
        this.f35255n = j8;
        this.f35256o = l8;
        this.f35257p = l9;
        this.f35258q = l10;
        this.f35259r = j9;
        this.f35260s = l11;
        this.f35261t = c5136g0;
        this.f35262u = c5136g02;
        this.f35263v = interfaceC5122Z;
        this.f35264w = interfaceC5122Z2;
        this.f35265x = interfaceC5122Z3;
        this.f35266y = interfaceC5122Z4;
        this.f35267z = interfaceC5122Z5;
        this.f35246A = c5130d0;
        this.f35247B = interfaceC5044e;
        this.f35248C = c5132e0;
        this.f35249D = c5132e02;
        this.f35250E = c5136g03;
        this.f35251F = c5136g04;
        this.f35252G = c5136g05;
        this.f35253H = c5136g06;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5132e0 c5132e0;
        Long l8 = this.f35260s;
        EnumC7890J5 enumC7890J5 = this.f35254m;
        Long l9 = this.f35258q;
        Long l10 = this.f35257p;
        Long l11 = this.f35256o;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5136g0 c5136g0 = this.f35262u;
            String url = ((StreamItem) c5136g0.getValue()).getUrl();
            long j8 = this.f35255n;
            Long valueOf = Long.valueOf(j8);
            C5132e0 c5132e02 = this.f35248C;
            Object[] objArr = {url, enumC7890J5, valueOf, l11, l10, l9, Long.valueOf(c5132e02.m8391f())};
            c5155q.m8506Y(-1224400529);
            boolean m8516e = c5155q.m8516e(enumC7890J5.ordinal()) | c5155q.m8518f(j8) | c5155q.m8520g(l11) | c5155q.m8520g(l10) | c5155q.m8520g(l9);
            long j9 = this.f35259r;
            boolean m8518f = m8516e | c5155q.m8518f(j9) | c5155q.m8520g(l8);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8518f || m8497O == c5112u) {
                c5132e0 = c5132e02;
                m8497O = new C8165m4(this.f35254m, this.f35255n, this.f35256o, this.f35257p, this.f35258q, this.f35259r, this.f35260s, this.f35248C, null);
                c5155q.m8525i0(m8497O);
            } else {
                c5132e0 = c5132e02;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O, c5155q);
            C5132e0 c5132e03 = this.f35249D;
            Long valueOf2 = Long.valueOf(c5132e03.m8391f());
            C5136g0 c5136g02 = this.f35261t;
            Long l12 = (Long) c5136g02.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(c5136g02);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                m8497O2 = new C8175n4(c5136g02, c5132e03, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf2, l12, (InterfaceC5044e) m8497O2, c5155q);
            Long l13 = (Long) c5136g02.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(c5136g02);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == c5112u) {
                m8497O3 = new C8185o4(c5136g02, c5132e03, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, l13);
            C5136g0 c5136g03 = this.f35250E;
            Boolean bool = (Boolean) c5136g03.getValue();
            c5155q.m8506Y(5004770);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == c5112u) {
                m8497O4 = new C8195p4(c5136g03, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q, bool);
            InterfaceC5122Z interfaceC5122Z = this.f35264w;
            Boolean bool2 = (Boolean) interfaceC5122Z.getValue();
            bool2.booleanValue();
            C5136g0 c5136g04 = this.f35251F;
            Object[] objArr2 = {bool2, (C11122w) c5136g04.getValue(), Long.valueOf(c5132e03.m8391f()), Long.valueOf(c5132e0.m8391f()), Long.valueOf(j8), l11, Long.valueOf(j9), l8, l10, l9, (String) this.f35252G.getValue()};
            c5155q.m8506Y(-1224400529);
            boolean m8520g3 = c5155q.m8520g(c5136g0);
            InterfaceC5122Z interfaceC5122Z2 = this.f35263v;
            boolean m8520g4 = c5155q.m8520g(l8) | c5155q.m8520g(interfaceC5122Z) | m8520g3 | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(this.f35265x) | c5155q.m8518f(j9) | c5155q.m8520g(this.f35266y) | c5155q.m8518f(j8) | c5155q.m8520g(l11) | c5155q.m8520g(this.f35267z) | c5155q.m8520g(l9) | c5155q.m8520g(l10);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g4 || m8497O5 == c5112u) {
                m8497O5 = new C8205q4(this.f35259r, this.f35260s, this.f35255n, this.f35256o, this.f35258q, this.f35257p, this.f35252G, c5136g0, this.f35263v, this.f35249D, c5136g04, this.f35264w, this.f35265x, this.f35266y, this.f35267z, this.f35248C, null);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O5, c5155q);
            C8060c c8060c = (C8060c) interfaceC5122Z2.getValue();
            c5155q.m8506Y(-1224400529);
            boolean m8520g5 = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(this.f35246A) | c5155q.m8520g(this.f35247B);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g5 || m8497O6 == c5112u) {
                C8215r4 c8215r4 = new C8215r4(this.f35247B, this.f35263v, this.f35253H, this.f35246A, null);
                c5155q.m8525i0(c8215r4);
                m8497O6 = c8215r4;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O6, c5155q, c8060c);
        }
        return C0900B.f3255a;
    }
}
