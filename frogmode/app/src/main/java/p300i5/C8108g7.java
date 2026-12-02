package p300i5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.EpisodeItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: i5.g7 */
/* loaded from: classes3.dex */
public final class C8108g7 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ ArrayList f34359n;

    /* renamed from: o */
    public final /* synthetic */ float f34360o;

    /* renamed from: p */
    public final /* synthetic */ C3679c f34361p;

    /* renamed from: q */
    public final /* synthetic */ Map f34362q;

    /* renamed from: r */
    public final /* synthetic */ C7851F6 f34363r;

    /* renamed from: s */
    public final /* synthetic */ C0799B f34364s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f34365t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8108g7(ArrayList arrayList, float f8, C3679c c3679c, Map map, C7851F6 c7851f6, C0799B c0799b, InterfaceC5042c interfaceC5042c) {
        super(4);
        this.f34359n = arrayList;
        this.f34360o = f8;
        this.f34361p = c3679c;
        this.f34362q = map;
        this.f34363r = c7851f6;
        this.f34364s = c0799b;
        this.f34365t = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        C0404d c0404d = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2 : intValue2;
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = (List) this.f34359n.get(intValue);
            c5155q.m8506Y(-1096687112);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), this.f34360o, 4);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q, 6);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C0269z0 c0269z0 = C0269z0.f889a;
            c5155q.m8506Y(-2133075804);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EpisodeItem episodeItem = (EpisodeItem) it.next();
                Integer num = (Integer) this.f34362q.get(episodeItem.getPipeId());
                int intValue3 = num != null ? num.intValue() : -1;
                boolean z8 = intValue3 == this.f34363r.f32264b;
                float m6360A = AbstractC3488b.m6360A(this.f34364s, episodeItem.getNumber());
                int i10 = intValue3;
                InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, 1.0f, true);
                c5155q.m8506Y(-1633490746);
                boolean m8516e = c5155q.m8516e(i10);
                InterfaceC5042c interfaceC5042c = this.f34365t;
                boolean m8520g = m8516e | c5155q.m8520g(interfaceC5042c);
                Object m8497O = c5155q.m8497O();
                if (m8520g || m8497O == C5145l.f20694a) {
                    m8497O = new C8088e7(i10, 0, interfaceC5042c);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC3489c.m6461h(episodeItem, z8, (InterfaceC5040a) m8497O, mo536a, m6360A, null, false, c5155q, 0, 96);
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-2133058599);
            int m6839a = this.f34361p.m6839a() - list.size();
            for (int i11 = 0; i11 < m6839a; i11++) {
                AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
            }
            AbstractC5147m.m8422A(c5155q, false, true, false);
        }
        return C0900B.f3255a;
    }
}
