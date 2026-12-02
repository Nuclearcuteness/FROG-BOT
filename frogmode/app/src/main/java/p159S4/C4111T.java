package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p062H0.C1386i;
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

/* renamed from: S4.T */
/* loaded from: classes3.dex */
public final class C4111T extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ ArrayList f15160n;

    /* renamed from: o */
    public final /* synthetic */ C3679c f15161o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f15162p;

    /* renamed from: q */
    public final /* synthetic */ C0799B f15163q;

    /* renamed from: r */
    public final /* synthetic */ Media f15164r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f15165s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f15166t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4111T(ArrayList arrayList, C3679c c3679c, InterfaceC7738q interfaceC7738q, C0799B c0799b, Media media, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        super(4);
        this.f15160n = arrayList;
        this.f15161o = c3679c;
        this.f15162p = interfaceC7738q;
        this.f15163q = c0799b;
        this.f15164r = media;
        this.f15165s = interfaceC5042c;
        this.f15166t = interfaceC5042c2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5 = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(obj5) ? 4 : 2) | intValue2 : intValue2;
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List<EpisodeItem> list = (List) this.f15160n.get(intValue);
            c5155q.m8506Y(303544473);
            C7735n c7735n = C7735n.f31624m;
            float f8 = 1.0f;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            C3679c c3679c = this.f15161o;
            InterfaceC7738q mo483j = AbstractC6075a.m10198i(m10214e, c3679c.m6840b(), 4).mo483j(intValue == 0 ? this.f15162p : c7735n);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q, 6);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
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
            c5155q.m8506Y(166708650);
            for (EpisodeItem episodeItem : list) {
                float m6360A = AbstractC3488b.m6360A(this.f15163q, episodeItem.getNumber());
                InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, f8, true);
                boolean episodeIsUnaired$default = EpisodeMetadataKt.episodeIsUnaired$default(episodeItem, this.f15164r, 0L, null, 12, null);
                c5155q.m8506Y(-1633490746);
                InterfaceC5042c interfaceC5042c = this.f15165s;
                boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(episodeItem);
                Object m8497O = c5155q.m8497O();
                Object obj6 = C5145l.f20694a;
                if (m8520g || m8497O == obj6) {
                    m8497O = new C4085K(interfaceC5042c, episodeItem, 0);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1633490746);
                InterfaceC5042c interfaceC5042c2 = this.f15166t;
                boolean m8520g2 = c5155q.m8520g(interfaceC5042c2) | c5155q.m8520g(episodeItem);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj6) {
                    m8497O2 = new C4085K(interfaceC5042c2, episodeItem, 1);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC3489c.m6461h(episodeItem, false, interfaceC5040a2, mo536a, m6360A, (InterfaceC5040a) m8497O2, episodeIsUnaired$default, c5155q, 48, 0);
                f8 = 1.0f;
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(166737089);
            int m6839a = c3679c.m6839a() - list.size();
            for (int i10 = 0; i10 < m6839a; i10++) {
                AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
            }
            AbstractC5147m.m8422A(c5155q, false, true, false);
        }
        return C0900B.f3255a;
    }
}
