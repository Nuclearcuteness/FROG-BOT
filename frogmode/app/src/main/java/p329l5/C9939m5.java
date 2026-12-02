package p329l5;

import androidx.compose.foundation.layout.AbstractC6079e;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0254s;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5280L;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p266e7.C7047n;
import p277g0.C7368u;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.AbstractC9460y4;
import p349o.AbstractC10303E;

/* renamed from: l5.m5 */
/* loaded from: classes3.dex */
public final class C9939m5 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f42472n;

    /* renamed from: o */
    public final /* synthetic */ float f42473o;

    /* renamed from: p */
    public final /* synthetic */ float f42474p;

    /* renamed from: q */
    public final /* synthetic */ C7368u f42475q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f42476r;

    /* renamed from: s */
    public final /* synthetic */ Object f42477s;

    /* renamed from: t */
    public final /* synthetic */ Map f42478t;

    /* renamed from: u */
    public final /* synthetic */ C7368u f42479u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42480v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9939m5(List list, float f8, float f9, C7368u c7368u, InterfaceC5040a interfaceC5040a, Map map, Map map2, C7368u c7368u2, InterfaceC5122Z interfaceC5122Z) {
        super(4);
        this.f42472n = list;
        this.f42473o = f8;
        this.f42474p = f9;
        this.f42475q = c7368u;
        this.f42476r = interfaceC5040a;
        this.f42477s = map;
        this.f42478t = map2;
        this.f42479u = c7368u2;
        this.f42480v = interfaceC5122Z;
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        Object obj5 = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = (String) this.f42472n.get(intValue);
            c5155q.m8506Y(-911306480);
            Float f8 = (Float) this.f42475q.get(str);
            float floatValue = f8 != null ? f8.floatValue() : 0.6666667f;
            C7047n c7047n = AbstractC9460y4.f39939a;
            Float valueOf = Float.valueOf(floatValue);
            if (Math.abs(floatValue) > Float.MAX_VALUE || floatValue <= 0.0f) {
                valueOf = null;
            }
            float floatValue2 = valueOf != null ? valueOf.floatValue() : 0.6666667f;
            float f9 = this.f42473o;
            InterfaceC7738q m10212c = AbstractC6079e.m10212c(AbstractC6079e.m10225p(C7735n.f31624m, AbstractC3487a.m6300D(Math.min(this.f42474p, 1.5f * f9) * floatValue2, 0.25f * f9, f9 * 4.0f)), 1.0f);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10212c);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(5004770);
            InterfaceC5040a interfaceC5040a2 = this.f42476r;
            boolean m8520g = c5155q.m8520g(interfaceC5040a2);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C5280L(2, interfaceC5040a2);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6773z.m12085f((InterfaceC5044e) m8497O, AbstractC6929b.m12224b(421341636, new C9921k5(str, intValue, this.f42477s, this.f42478t, this.f42479u, this.f42480v, this.f42475q), c5155q), c5155q, 48);
            c5155q.m8536q(true);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
