package p159S4;

import p015B6.C0377o;
import p041E6.C0900B;
import p069I.C1522f;
import p141Q4.C3679c;
import p150R4.AbstractC3783H0;
import p150R4.AbstractC3853Z;
import p162T.AbstractC4267K3;
import p162T.AbstractC4434v;
import p162T.C4262J3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p359p0.C10548x;

/* renamed from: S4.f0 */
/* loaded from: classes3.dex */
public final class C4146f0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15356m;

    /* renamed from: n */
    public final /* synthetic */ C0377o f15357n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5113U0 f15358o;

    /* renamed from: p */
    public final /* synthetic */ C10257p f15359p;

    /* renamed from: q */
    public final /* synthetic */ C3679c f15360q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f15361r;

    /* renamed from: s */
    public final /* synthetic */ boolean f15362s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f15363t;

    /* renamed from: u */
    public final /* synthetic */ C10257p f15364u;

    /* renamed from: v */
    public final /* synthetic */ int f15365v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f15366w;

    public /* synthetic */ C4146f0(C0377o c0377o, InterfaceC5113U0 interfaceC5113U0, C10257p c10257p, C3679c c3679c, InterfaceC5122Z interfaceC5122Z, boolean z8, InterfaceC5040a interfaceC5040a, C10257p c10257p2, int i8, InterfaceC5122Z interfaceC5122Z2, int i9) {
        this.f15356m = i9;
        this.f15357n = c0377o;
        this.f15358o = interfaceC5113U0;
        this.f15359p = c10257p;
        this.f15360q = c3679c;
        this.f15361r = interfaceC5122Z;
        this.f15362s = z8;
        this.f15363t = interfaceC5040a;
        this.f15364u = c10257p2;
        this.f15365v = i8;
        this.f15366w = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        int i8 = 0;
        switch (this.f15356m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    C7735n c7735n = C7735n.f31624m;
                    C1522f c1522f = AbstractC4167m0.f15566a;
                    InterfaceC7738q m7047a = AbstractC3783H0.m7047a(c7735n, ((Boolean) this.f15358o.getValue()).booleanValue(), this.f15357n, c5155q);
                    float f8 = AbstractC4267K3.f16092a;
                    C4262J3 m7412a = AbstractC4267K3.m7412a(C10548x.f44720h, c5155q);
                    AbstractC4434v.m7513b(AbstractC4136c.f15304a, m7047a, AbstractC6929b.m12224b(-1291136629, new C4137c0(this.f15359p, this.f15360q, this.f15361r, this.f15362s, this.f15363t, this.f15364u), c5155q), AbstractC6929b.m12224b(-1140565182, new C4143e0(this.f15365v, this.f15366w, i8), c5155q), 0.0f, null, m7412a, c5155q, 3462, 176);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC3853Z.m7069b(false, AbstractC6929b.m12224b(-1611166959, new C4146f0(this.f15357n, this.f15358o, this.f15359p, this.f15360q, this.f15361r, this.f15362s, this.f15363t, this.f15364u, this.f15365v, this.f15366w, 0), c5155q2), c5155q2, 48, 1);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
