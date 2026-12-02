package p184V4;

import p015B6.C0377o;
import p041E6.C0900B;
import p141Q4.C3679c;
import p150R4.AbstractC3853Z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p261e0.AbstractC6929b;
import p359p0.C10505M;

/* renamed from: V4.m0 */
/* loaded from: classes3.dex */
public final class C4996m0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f20186m;

    /* renamed from: n */
    public final /* synthetic */ C3679c f20187n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f20188o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f20189p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f20190q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f20191r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f20192s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f20193t;

    /* renamed from: u */
    public final /* synthetic */ C0377o f20194u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5113U0 f20195v;

    public /* synthetic */ C4996m0(C3679c c3679c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC5040a interfaceC5040a4, InterfaceC5040a interfaceC5040a5, InterfaceC5042c interfaceC5042c, C0377o c0377o, InterfaceC5113U0 interfaceC5113U0, int i8) {
        this.f20186m = i8;
        this.f20187n = c3679c;
        this.f20188o = interfaceC5040a;
        this.f20189p = interfaceC5040a2;
        this.f20190q = interfaceC5040a3;
        this.f20191r = interfaceC5040a4;
        this.f20192s = interfaceC5040a5;
        this.f20193t = interfaceC5042c;
        this.f20194u = c0377o;
        this.f20195v = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f20186m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    boolean z8 = !this.f20187n.m6844f();
                    C10505M c10505m = AbstractC4912E0.f19679a;
                    AbstractC4912E0.m8174k(z8, this.f20188o, ((Boolean) this.f20195v.getValue()).booleanValue(), false, null, this.f20189p, this.f20190q, this.f20191r, this.f20192s, this.f20193t, this.f20194u, c5155q, 0, 24);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC3853Z.m7069b(false, AbstractC6929b.m12224b(484413569, new C4996m0(this.f20187n, this.f20188o, this.f20189p, this.f20190q, this.f20191r, this.f20192s, this.f20193t, this.f20194u, this.f20195v, 0), c5155q2), c5155q2, 48, 1);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
