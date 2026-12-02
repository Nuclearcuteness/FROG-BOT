package p300i5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.EpisodeItem;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.C0269z0;
import p009B0.C0275F;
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
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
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

/* renamed from: i5.y7 */
/* loaded from: classes3.dex */
public final class C8288y7 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f35781n;

    /* renamed from: o */
    public final /* synthetic */ C3679c f35782o;

    /* renamed from: p */
    public final /* synthetic */ boolean f35783p;

    /* renamed from: q */
    public final /* synthetic */ C3699w f35784q;

    /* renamed from: r */
    public final /* synthetic */ Map f35785r;

    /* renamed from: s */
    public final /* synthetic */ C7851F6 f35786s;

    /* renamed from: t */
    public final /* synthetic */ C0799B f35787t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f35788u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8288y7(List list, C3679c c3679c, boolean z8, C3699w c3699w, Map map, C7851F6 c7851f6, C0799B c0799b, InterfaceC5042c interfaceC5042c) {
        super(4);
        this.f35781n = list;
        this.f35782o = c3679c;
        this.f35783p = z8;
        this.f35784q = c3699w;
        this.f35785r = map;
        this.f35786s = c7851f6;
        this.f35787t = c0799b;
        this.f35788u = interfaceC5042c;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019f A[LOOP:1: B:59:0x019d->B:60:0x019f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dc  */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        InterfaceC7738q interfaceC7738q;
        int i8;
        int m6839a;
        int i9;
        C0404d c0404d = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        int i10 = (intValue2 & 6) == 0 ? (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2 : intValue2;
        if ((intValue2 & 48) == 0) {
            i10 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List<EpisodeItem> list = (List) this.f35781n.get(intValue);
            c5155q.m8506Y(1042979611);
            C7735n c7735n = C7735n.f31624m;
            float f8 = 1.0f;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            C3679c c3679c = this.f35782o;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(m10214e, c3679c.m6840b(), 5);
            c5155q.m8506Y(587843118);
            C5112U c5112u = C5145l.f20694a;
            boolean z8 = false;
            if (intValue == 0 && this.f35783p) {
                C3699w c3699w = this.f35784q;
                if (c3699w.m6868a()) {
                    c5155q.m8506Y(5004770);
                    boolean m8520g = c5155q.m8520g(c3699w);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == c5112u) {
                        m8497O = new C0275F(3, c3699w);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    interfaceC7738q = AbstractC6093a.m10256a(c7735n, (InterfaceC5042c) m8497O);
                    c5155q.m8536q(false);
                    InterfaceC7738q mo483j = m10198i.mo483j(interfaceC7738q);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q, 6);
                    i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8531l0();
                    } else {
                        c5155q.m8532m(c1388j);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C0269z0 c0269z0 = C0269z0.f889a;
                    c5155q.m8506Y(763955859);
                    for (EpisodeItem episodeItem : list) {
                        Integer num = (Integer) this.f35785r.get(episodeItem.getPipeId());
                        int intValue3 = num != null ? num.intValue() : -1;
                        boolean z9 = intValue3 == this.f35786s.f32264b;
                        float m6360A = AbstractC3488b.m6360A(this.f35787t, episodeItem.getNumber());
                        InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, f8, true);
                        c5155q.m8506Y(-1633490746);
                        boolean m8516e = c5155q.m8516e(intValue3);
                        InterfaceC5042c interfaceC5042c = this.f35788u;
                        boolean m8520g2 = m8516e | c5155q.m8520g(interfaceC5042c);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8520g2 || m8497O2 == c5112u) {
                            m8497O2 = new C8088e7(intValue3, 2, interfaceC5042c);
                            c5155q.m8525i0(m8497O2);
                        }
                        c5155q.m8536q(z8);
                        AbstractC3489c.m6461h(episodeItem, z9, (InterfaceC5040a) m8497O2, mo536a, m6360A, null, false, c5155q, 0, 96);
                        c5112u = c5112u;
                        z8 = false;
                        f8 = 1.0f;
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(763973126);
                    m6839a = c3679c.m6839a() - list.size();
                    for (i9 = 0; i9 < m6839a; i9++) {
                        AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
                    }
                    AbstractC5147m.m8422A(c5155q, false, true, false);
                }
            }
            interfaceC7738q = c7735n;
            c5155q.m8536q(false);
            InterfaceC7738q mo483j2 = m10198i.mo483j(interfaceC7738q);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q, 6);
            i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, mo483j2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i8, c5155q, i8, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
            C0269z0 c0269z02 = C0269z0.f889a;
            c5155q.m8506Y(763955859);
            while (r16.hasNext()) {
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(763973126);
            m6839a = c3679c.m6839a() - list.size();
            while (i9 < m6839a) {
            }
            AbstractC5147m.m8422A(c5155q, false, true, false);
        }
        return C0900B.f3255a;
    }
}
