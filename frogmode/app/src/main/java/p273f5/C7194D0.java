package p273f5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p228a5.C5945M0;
import p228a5.C5990j;
import p260e.C6922j;
import p293h7.InterfaceC7631D;

/* renamed from: f5.D0 */
/* loaded from: classes3.dex */
public final class C7194D0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C5990j f28972m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7631D f28973n;

    /* renamed from: o */
    public final /* synthetic */ C5945M0 f28974o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f28975p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f28976q;

    /* renamed from: r */
    public final /* synthetic */ C6922j f28977r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f28978s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f28979t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f28980u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f28981v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f28982w;

    public C7194D0(C5990j c5990j, InterfaceC7631D interfaceC7631D, C5945M0 c5945m0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C6922j c6922j, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5136g0 c5136g02, C5136g0 c5136g03) {
        this.f28972m = c5990j;
        this.f28973n = interfaceC7631D;
        this.f28974o = c5945m0;
        this.f28975p = interfaceC5122Z;
        this.f28976q = interfaceC5122Z2;
        this.f28977r = c6922j;
        this.f28978s = c5136g0;
        this.f28979t = interfaceC5122Z3;
        this.f28980u = interfaceC5122Z4;
        this.f28981v = c5136g02;
        this.f28982w = c5136g03;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = AbstractC7277l1.f29576a;
            C5136g0 c5136g0 = this.f28978s;
            boolean booleanValue = ((Boolean) c5136g0.getValue()).booleanValue();
            C5990j c5990j = this.f28972m;
            boolean z8 = !booleanValue && ((((String) this.f28979t.getValue()) == null && !((Boolean) this.f28980u.getValue()).booleanValue()) || c5990j != null);
            boolean booleanValue2 = ((Boolean) c5136g0.getValue()).booleanValue();
            boolean z9 = !((Boolean) c5136g0.getValue()).booleanValue();
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(this.f28973n);
            C5945M0 c5945m0 = this.f28974o;
            boolean m8524i2 = m8524i | c5155q.m8524i(c5945m0) | c5155q.m8524i(c5990j) | c5155q.m8520g(this.f28975p) | c5155q.m8520g(this.f28976q) | c5155q.m8524i(this.f28977r);
            Object m8497O = c5155q.m8497O();
            if (m8524i2 || m8497O == C5145l.f20694a) {
                C7191C0 c7191c0 = new C7191C0(this.f28973n, this.f28978s, this.f28981v, c5945m0, this.f28972m, this.f28975p, this.f28976q, this.f28982w, this.f28977r);
                c5155q.m8525i0(c7191c0);
                m8497O = c7191c0;
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7596b("Export MyAnimeList XML", null, "Save your list as a MAL-compatible file", null, (InterfaceC5040a) ((AbstractC5442i) m8497O), z8, false, booleanValue2, z9, null, null, null, c5155q, 390, 0, 7754);
        }
        return C0900B.f3255a;
    }
}
