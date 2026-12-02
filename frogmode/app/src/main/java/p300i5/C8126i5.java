package p300i5;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import com.anilili.data.model.StreamItem;
import java.util.List;
import java.util.Map;
import p017C.C0396I;
import p041E6.C0900B;
import p175U4.C4766B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p261e0.AbstractC6929b;
import p277g0.C7368u;
import p277g0.InterfaceC7341A;
import p320k5.EnumC8999A4;
import p329l5.C10047y5;
import p396t3.C11122w;
import p442z0.AbstractC12295c;

/* renamed from: i5.i5 */
/* loaded from: classes3.dex */
public final class C8126i5 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f34544m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f34545n;

    /* renamed from: o */
    public final /* synthetic */ Object f34546o;

    /* renamed from: p */
    public final /* synthetic */ Object f34547p;

    /* renamed from: q */
    public final /* synthetic */ Object f34548q;

    /* renamed from: r */
    public final /* synthetic */ Object f34549r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC7341A f34550s;

    /* renamed from: t */
    public final /* synthetic */ Object f34551t;

    /* renamed from: u */
    public final /* synthetic */ Object f34552u;

    /* renamed from: v */
    public final /* synthetic */ Object f34553v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC7341A f34554w;

    /* renamed from: x */
    public final /* synthetic */ Object f34555x;

    /* renamed from: y */
    public final /* synthetic */ Object f34556y;

    public C8126i5(C5136g0 c5136g0, C5132e0 c5132e0, C5132e0 c5132e02, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g03, C5136g0 c5136g04, C5130d0 c5130d0, C5132e0 c5132e03, C5132e0 c5132e04, C5132e0 c5132e05, C5136g0 c5136g05) {
        this.f34546o = c5136g0;
        this.f34551t = c5132e0;
        this.f34552u = c5132e02;
        this.f34547p = c5136g02;
        this.f34545n = interfaceC5122Z;
        this.f34548q = c5136g03;
        this.f34549r = c5136g04;
        this.f34556y = c5130d0;
        this.f34553v = c5132e03;
        this.f34554w = c5132e04;
        this.f34555x = c5132e05;
        this.f34550s = c5136g05;
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f34544m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C5136g0 c5136g0 = (C5136g0) this.f34548q;
                    C11122w c11122w = (C11122w) c5136g0.getValue();
                    String url = ((StreamItem) ((C5136g0) this.f34549r).getValue()).getUrl();
                    Integer valueOf = Integer.valueOf(((C5130d0) this.f34556y).m8389f());
                    c5155q.m8506Y(-1224400529);
                    C5136g0 c5136g02 = (C5136g0) this.f34546o;
                    boolean m8520g = c5155q.m8520g(c5136g02) | c5155q.m8520g((C5132e0) this.f34551t) | c5155q.m8520g((C5132e0) this.f34552u) | c5155q.m8520g((C5136g0) this.f34547p);
                    Object m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8520g || m8497O == c5112u) {
                        C8106g5 c8106g5 = new C8106g5(c5136g0, (C5136g0) this.f34546o, (C5132e0) this.f34551t, (C5132e0) this.f34552u, (C5136g0) this.f34547p, null);
                        c5155q.m8525i0(c8106g5);
                        m8497O = c8106g5;
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8588i(c11122w, url, valueOf, (InterfaceC5044e) m8497O, c5155q);
                    C11122w c11122w2 = (C11122w) c5136g0.getValue();
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g2 = c5155q.m8520g(c5136g02);
                    InterfaceC5122Z interfaceC5122Z = this.f34545n;
                    boolean m8520g3 = m8520g2 | c5155q.m8520g(interfaceC5122Z);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g3 || m8497O2 == c5112u) {
                        C8116h5 c8116h5 = new C8116h5(c5136g0, (C5136g0) this.f34546o, (C5132e0) this.f34553v, (C5132e0) this.f34554w, (C5132e0) this.f34555x, (C5136g0) this.f34550s, interfaceC5122Z, null);
                        c5155q.m8525i0(c8116h5);
                        m8497O2 = c8116h5;
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, c11122w2);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    FillElement fillElement = AbstractC6079e.f24408c;
                    InterfaceC5122Z interfaceC5122Z2 = this.f34545n;
                    AbstractC12295c.m19524a(fillElement, null, false, AbstractC6929b.m12224b(1156855433, new C4766B((EnumC8999A4) this.f34546o, (C10047y5) this.f34547p, (C0396I) this.f34548q, (List) this.f34549r, (C7368u) this.f34550s, (InterfaceC5040a) this.f34551t, (Map) this.f34552u, (Map) this.f34553v, (C7368u) this.f34554w, interfaceC5122Z2, (InterfaceC5040a) this.f34555x, (InterfaceC5040a) this.f34556y), c5155q2), c5155q2, 3078, 6);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C8126i5(EnumC8999A4 enumC8999A4, C10047y5 c10047y5, C0396I c0396i, List list, C7368u c7368u, InterfaceC5040a interfaceC5040a, Map map, Map map2, C7368u c7368u2, InterfaceC5122Z interfaceC5122Z, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3) {
        this.f34546o = enumC8999A4;
        this.f34547p = c10047y5;
        this.f34548q = c0396i;
        this.f34549r = list;
        this.f34550s = c7368u;
        this.f34551t = interfaceC5040a;
        this.f34552u = map;
        this.f34553v = map2;
        this.f34554w = c7368u2;
        this.f34545n = interfaceC5122Z;
        this.f34555x = interfaceC5040a2;
        this.f34556y = interfaceC5040a3;
    }
}
