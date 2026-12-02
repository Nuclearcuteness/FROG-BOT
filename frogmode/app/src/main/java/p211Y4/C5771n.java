package p211Y4;

import p041E6.C0900B;
import p141Q4.C3679c;
import p141Q4.C3699w;
import p150R4.AbstractC3853Z;
import p150R4.C3850Y0;
import p150R4.C3869c1;
import p162T.AbstractC4267K3;
import p162T.AbstractC4434v;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p282g5.AbstractC7501g;
import p342n0.C10257p;

/* renamed from: Y4.n */
/* loaded from: classes3.dex */
public final class C5771n implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f22858m;

    /* renamed from: n */
    public final /* synthetic */ C10257p f22859n;

    /* renamed from: o */
    public final /* synthetic */ C3699w f22860o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f22861p;

    /* renamed from: q */
    public final /* synthetic */ C3679c f22862q;

    /* renamed from: r */
    public final /* synthetic */ C5775r f22863r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f22864s;

    public /* synthetic */ C5771n(C10257p c10257p, C3699w c3699w, InterfaceC5040a interfaceC5040a, C3679c c3679c, C5775r c5775r, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f22858m = i8;
        this.f22859n = c10257p;
        this.f22860o = c3699w;
        this.f22861p = interfaceC5040a;
        this.f22862q = c3679c;
        this.f22863r = c5775r;
        this.f22864s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f22858m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    C6928a c6928a = AbstractC5760c.f22792a;
                    C10257p c10257p = this.f22859n;
                    C3699w c3699w = this.f22860o;
                    InterfaceC5040a interfaceC5040a = this.f22861p;
                    C3679c c3679c = this.f22862q;
                    C6928a m12224b = AbstractC6929b.m12224b(-1063534000, new C3850Y0(c10257p, c3699w, interfaceC5040a, c3679c), c5155q);
                    C6928a m12224b2 = AbstractC6929b.m12224b(2075726009, new C3869c1(4, this.f22863r, c3699w, c3679c, this.f22864s, false), c5155q);
                    float f8 = AbstractC4267K3.f16092a;
                    AbstractC4434v.m7513b(c6928a, null, m12224b, m12224b2, 0.0f, null, AbstractC4267K3.m7412a(AbstractC7501g.m13016e(c5155q), c5155q), c5155q, 3462, 178);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC3853Z.m7069b(false, AbstractC6929b.m12224b(1202179594, new C5771n(this.f22859n, this.f22860o, this.f22861p, this.f22862q, this.f22863r, this.f22864s, 0), c5155q2), c5155q2, 48, 1);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
