package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p100L4.EnumC2938t;
import p100L4.EnumC2941u;
import p109M4.C3010F;
import p129P.AbstractC3489c;
import p141Q4.C3679c;
import p150R4.C3880e2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p349o.AbstractC10303E;

/* renamed from: S4.J */
/* loaded from: classes3.dex */
public final class C4082J implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C3679c f14954m;

    /* renamed from: n */
    public final /* synthetic */ List f14955n;

    /* renamed from: o */
    public final /* synthetic */ int f14956o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f14957p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f14958q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f14959r;

    /* renamed from: s */
    public final /* synthetic */ boolean f14960s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f14961t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f14962u;

    /* renamed from: v */
    public final /* synthetic */ List f14963v;

    public C4082J(C3679c c3679c, List list, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, boolean z8, C10257p c10257p, InterfaceC5122Z interfaceC5122Z4, List list2) {
        this.f14954m = c3679c;
        this.f14955n = list;
        this.f14956o = i8;
        this.f14957p = interfaceC5122Z;
        this.f14958q = interfaceC5122Z2;
        this.f14959r = interfaceC5122Z3;
        this.f14960s = z8;
        this.f14961t = c10257p;
        this.f14962u = interfaceC5122Z4;
        this.f14963v = list2;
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
            InterfaceC5122Z interfaceC5122Z = this.f14958q;
            String str = (String) interfaceC5122Z.getValue();
            InterfaceC5122Z interfaceC5122Z2 = this.f14959r;
            EnumC2938t enumC2938t = (EnumC2938t) interfaceC5122Z2.getValue();
            InterfaceC5122Z interfaceC5122Z3 = this.f14962u;
            EnumC2941u enumC2941u = (EnumC2941u) interfaceC5122Z3.getValue();
            if (this.f14963v.size() <= 1) {
                enumC2941u = null;
            }
            EnumC2941u enumC2941u2 = enumC2941u;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(C7735n.f31624m, this.f14954m.m6840b(), 6);
            c5155q.m8506Y(5004770);
            InterfaceC5122Z interfaceC5122Z4 = this.f14957p;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z4);
            Object m8497O = c5155q.m8497O();
            Object obj4 = C5145l.f20694a;
            if (m8520g || m8497O == obj4) {
                m8497O = new C3010F(7, interfaceC5122Z4);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
            boolean m16445I = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z);
            Object m8497O2 = c5155q.m8497O();
            if (m16445I || m8497O2 == obj4) {
                m8497O2 = new C3010F(8, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
            boolean m16445I2 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z2);
            Object m8497O3 = c5155q.m8497O();
            if (m16445I2 || m8497O3 == obj4) {
                m8497O3 = new C3880e2(5, interfaceC5122Z2);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
            boolean m16445I3 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z3);
            Object m8497O4 = c5155q.m8497O();
            if (m16445I3 || m8497O4 == obj4) {
                m8497O4 = new C3880e2(6, interfaceC5122Z3);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6455e(this.f14955n, this.f14956o, interfaceC5042c, str, interfaceC5042c2, enumC2938t, interfaceC5040a, m10198i, false, this.f14960s, this.f14961t, null, enumC2941u2, (InterfaceC5040a) m8497O4, c5155q, 0, 6, 2304);
        }
        return C0900B.f3255a;
    }
}
