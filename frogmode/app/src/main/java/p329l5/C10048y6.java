package p329l5;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p043F.C0948D;
import p043F.C0966e;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p150R4.C3979y1;
import p159S4.C4127Y0;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8276x5;
import p300i5.C7874I;
import p300i5.C7894K;
import p320k5.AbstractC9037E6;
import p320k5.C9132P2;
import p320k5.C9162S6;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p423w7.C11862s;

/* renamed from: l5.y6 */
/* loaded from: classes3.dex */
public final class C10048y6 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ List f43122m;

    /* renamed from: n */
    public final /* synthetic */ C0966e f43123n;

    /* renamed from: o */
    public final /* synthetic */ Context f43124o;

    /* renamed from: p */
    public final /* synthetic */ C9462y6 f43125p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f43126q;

    /* renamed from: r */
    public final /* synthetic */ C9132P2 f43127r;

    /* renamed from: s */
    public final /* synthetic */ List f43128s;

    /* renamed from: t */
    public final /* synthetic */ C9181U7 f43129t;

    /* renamed from: u */
    public final /* synthetic */ C9180U6 f43130u;

    public C10048y6(List list, C0966e c0966e, Context context, C9462y6 c9462y6, InterfaceC5122Z interfaceC5122Z, C9132P2 c9132p2, List list2, C9181U7 c9181u7, C9180U6 c9180u6) {
        this.f43122m = list;
        this.f43123n = c0966e;
        this.f43124o = context;
        this.f43125p = c9462y6;
        this.f43126q = interfaceC5122Z;
        this.f43127r = c9132p2;
        this.f43128s = list2;
        this.f43129t = c9181u7;
        this.f43130u = c9180u6;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0948D) obj, "$this$HorizontalPager");
        C9162S6 c9162s6 = (C9162S6) this.f43122m.get(intValue);
        c5155q.m8506Y(5004770);
        boolean m8520g = c5155q.m8520g(c9162s6);
        Object m8497O = c5155q.m8497O();
        Object obj5 = C5145l.f20694a;
        C9462y6 c9462y6 = this.f43125p;
        if (m8520g || m8497O == obj5) {
            C11862s c11862s = AbstractC9037E6.f37813a;
            m8497O = AbstractC9037E6.m15140i(this.f43124o, c9462y6, c9162s6);
            c5155q.m8525i0(m8497O);
        }
        String str2 = (String) m8497O;
        c5155q.m8536q(false);
        boolean m9023c = AbstractC5444k.m9023c(c9162s6.f38517a, "photo");
        InterfaceC5122Z interfaceC5122Z = this.f43126q;
        if (m9023c) {
            Object m506g = AbstractC0203L.m506g(606270445, 5004770, c5155q);
            if (m506g == obj5) {
                m506g = new C4127Y0(2, interfaceC5122Z);
                c5155q.m8525i0(m506g);
            }
            c5155q.m8536q(false);
            AbstractC6773z.m12085f((InterfaceC5044e) m506g, AbstractC6929b.m12224b(-1818784053, new C3979y1(c9462y6, 26, str2), c5155q), c5155q, 54);
            c5155q.m8536q(false);
        } else if (intValue == this.f43123n.m2050j()) {
            c5155q.m8506Y(1602540336);
            c5155q.m8504W(606280129, str2);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj5) {
                m8497O2 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, fillElement);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            StreamItem streamItem = new StreamItem(str2, c9162s6.f38519c, null, c9162s6.f38523g, null, true, null, null, null, null, false, 0L, null, null, 16128, null);
            C9132P2 c9132p2 = c9462y6.f39948b;
            String str3 = c9132p2.f38370u;
            String str4 = this.f43127r.f38361l;
            String str5 = AbstractC7049p.m12354c1(str4) ? null : str4;
            int i9 = c9132p2.f38350a;
            String str6 = c9132p2.f38354e;
            AbstractC5444k.m9028h(str6, "format");
            if (str6.equals("MODEL_POST")) {
                str = "models";
            } else {
                int i10 = EnumC9062H4.f37937r.f37946m;
                int i11 = c9462y6.f39947a;
                str = i11 == i10 ? "sub" : i11 == EnumC9062H4.f37942w.f37946m ? "adult" : "offline";
            }
            String str7 = str;
            String valueOf = String.valueOf(c9462y6.f39949c);
            boolean m11194n = AbstractC6463r.m11194n(interfaceC5122Z);
            c5155q.m8506Y(-1633490746);
            Object obj6 = this.f43129t;
            boolean m8520g2 = c5155q.m8520g(obj6) | c5155q.m8524i(c9462y6);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj5) {
                m8497O3 = new C9804Y0(obj6, 11, c9462y6);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O3;
            Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
            if (m507h == obj5) {
                m507h = new C7874I(2, interfaceC5122Z2);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5045f interfaceC5045f = (InterfaceC5045f) m507h;
            Object m507h2 = AbstractC0203L.m507h(5004770, c5155q, false);
            if (m507h2 == obj5) {
                m507h2 = new C9718O3(23, interfaceC5122Z);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m507h2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(obj6) | c5155q.m8524i(c9462y6);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g3 || m8497O4 == obj5) {
                m8497O4 = new C7894K(obj6, 1, c9462y6);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC8276x5.m13819a(streamItem, true, str3, null, null, this.f43128s, null, null, null, null, c9132p2.f38352c, c9462y6.f39950d, null, str5, i9, "Frog-Source", str7, false, valueOf, true, interfaceC5040a2, null, null, interfaceC5045f, null, fillElement, interfaceC5040a3, 0L, (InterfaceC5045f) m8497O4, null, null, null, null, null, false, null, false, false, m11194n, 0L, null, null, 0, null, null, null, false, false, false, null, false, null, null, null, null, null, c5155q, StreamItem.$stable | 1572912, 805502976, 1772544, 1597440, 1572864, 3072, 1768035224, 29327191);
            C5155q c5155q2 = c5155q;
            String str8 = (String) interfaceC5122Z2.getValue();
            c5155q2.m8506Y(-690212675);
            if (str8 != null) {
                AbstractC4237E3.m7395b(str8, AbstractC6075a.m10197h(AbstractC6065a.m10176b(c7735n, C10548x.f44714b, AbstractC10513V.f44630a), 12), this.f43130u.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 48, 0, 131064);
                c5155q2 = c5155q2;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c5155q2.m8506Y(1849434622);
            Object m8497O5 = c5155q2.m8497O();
            if (m8497O5 == obj5) {
                m8497O5 = new C9894h5(4);
                c5155q2.m8525i0(m8497O5);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8576c(str2, (InterfaceC5042c) m8497O5, c5155q2);
            c5155q2.m8536q(false);
            c5155q2.m8536q(false);
        } else {
            c5155q.m8506Y(1616428336);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
