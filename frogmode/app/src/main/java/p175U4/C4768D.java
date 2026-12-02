package p175U4;

import android.content.Context;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p017C.C0404d;
import p039E4.C0798A;
import p039E4.C0799B;
import p041E6.C0900B;
import p125O4.C3356a2;
import p125O4.C3365c1;
import p125O4.C3366c2;
import p159S4.C4155i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;

/* renamed from: U4.D */
/* loaded from: classes3.dex */
public final class C4768D extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f18869n;

    /* renamed from: o */
    public final /* synthetic */ C3366c2 f18870o;

    /* renamed from: p */
    public final /* synthetic */ Map f18871p;

    /* renamed from: q */
    public final /* synthetic */ boolean f18872q;

    /* renamed from: r */
    public final /* synthetic */ boolean f18873r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f18874s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f18875t;

    /* renamed from: u */
    public final /* synthetic */ Context f18876u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f18877v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f18878w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4768D(List list, C3366c2 c3366c2, Map map, boolean z8, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC5042c interfaceC5042c, Context context, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        super(4);
        this.f18869n = list;
        this.f18870o = c3366c2;
        this.f18871p = map;
        this.f18872q = z8;
        this.f18873r = z9;
        this.f18874s = interfaceC5122Z;
        this.f18875t = interfaceC5042c;
        this.f18876u = context;
        this.f18877v = interfaceC5122Z2;
        this.f18878w = interfaceC5122Z3;
    }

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
            C3356a2 c3356a2 = (C3356a2) this.f18869n.get(intValue);
            c5155q.m8506Y(-121366431);
            C3366c2 c3366c2 = this.f18870o;
            C0799B c0799b = (C0799B) this.f18871p.get(Integer.valueOf(c3366c2.f12134a));
            InterfaceC5122Z interfaceC5122Z = this.f18877v;
            C3365c1 c3365c1 = (C3365c1) ((Map) interfaceC5122Z.getValue()).get(c3356a2.f12094a);
            InterfaceC5122Z interfaceC5122Z2 = this.f18874s;
            Set set = (Set) interfaceC5122Z2.getValue();
            String str = c3356a2.f12094a;
            boolean contains = set.contains(str);
            boolean m7914k = AbstractC4775K.m7914k(c3356a2, (C3365c1) ((Map) interfaceC5122Z.getValue()).get(str), this.f18873r);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8524i(c3356a2);
            Object m8497O = c5155q.m8497O();
            Object obj6 = C5145l.f20694a;
            if (m8520g || m8497O == obj6) {
                m8497O = new C4797v(c3356a2, interfaceC5122Z2, 0);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            Object obj7 = this.f18875t;
            boolean m8520g2 = c5155q.m8520g(obj7) | c5155q.m8524i(c3356a2);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj6) {
                m8497O2 = new C4155i0(obj7, 1, c3356a2);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(c3356a2);
            Context context = this.f18876u;
            boolean m8524i2 = m8524i | c5155q.m8524i(context);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj6) {
                m8497O3 = new C4798w(c3356a2, context);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i3 = c5155q.m8524i(context) | c5155q.m8524i(c3356a2);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i3 || m8497O4 == obj6) {
                m8497O4 = new C4798w(context, c3356a2, 1);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i4 = c5155q.m8524i(context) | c5155q.m8524i(c3356a2);
            Object m8497O5 = c5155q.m8497O();
            if (m8524i4 || m8497O5 == obj6) {
                m8497O5 = new C4798w(context, c3356a2, 2);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i5 = c5155q.m8524i(c3356a2);
            Object m8497O6 = c5155q.m8497O();
            if (m8524i5 || m8497O6 == obj6) {
                m8497O6 = new C4797v(c3356a2, this.f18878w, 1);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O6;
            c5155q.m8536q(false);
            C0798A c0798a = C0799B.Companion;
            AbstractC4775K.m7908e(c3356a2, c3366c2.f12136c, c0799b, c3365c1, this.f18872q, contains, m7914k, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5040a6, c5155q, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
