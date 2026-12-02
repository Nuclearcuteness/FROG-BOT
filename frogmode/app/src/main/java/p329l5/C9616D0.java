package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.C6077c;
import androidx.compose.foundation.layout.FillElement;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.WeakHashMap;
import org.chromium.net.UrlRequest;
import p000A.C0013n;
import p008B.AbstractC0200J0;
import p008B.AbstractC0254s;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0241l0;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p100L4.C2792A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p261e0.AbstractC6929b;
import p273f5.C7200F0;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;
import p320k5.EnumC9336k8;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p399u.InterfaceC11202y;
import p442z0.AbstractC12295c;

/* renamed from: l5.D0 */
/* loaded from: classes3.dex */
public final class C9616D0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40525m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40526n;

    public /* synthetic */ C9616D0(int i8, C9181U7 c9181u7) {
        this.f40525m = i8;
        this.f40526n = c9181u7;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C7735n c7735n = C7735n.f31624m;
        C2792A c2792a = AbstractC10513V.f44630a;
        C5112U c5112u = C5145l.f20694a;
        C9181U7 c9181u7 = this.f40526n;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f40525m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    AbstractC6569A.m11658i(c9181u7, c5155q, 0);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    c5155q2.m8506Y(5004770);
                    C9181U7 c9181u72 = this.f40526n;
                    boolean m8520g = c5155q2.m8520g(c9181u72);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == c5112u) {
                        m8497O = new C7200F0(1, c9181u72, C9181U7.class, "browseCategory", "browseCategory$app_mobileRelease(Ljava/lang/String;)V", 0, 21);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC6569A.m11665p(null, (InterfaceC5042c) ((AbstractC5442i) m8497O), c5155q2, 6);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) != 16 || !c5155q3.m8487E()) {
                    c5155q3.m8506Y(5004770);
                    boolean m8520g2 = c5155q3.m8520g(c9181u7);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g2 || m8497O2 == c5112u) {
                        m8497O2 = new C9897i(5, c9181u7);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15941c("Personal library", false, (InterfaceC5040a) m8497O2, null, 0, c5155q3, 54, 24);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) != 16 || !c5155q4.m8487E()) {
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 16, 0.0f, 0.0f, 13);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n = c5155q4.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q4, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                    AbstractC6463r.m11190j(c9181u7, c5155q4, 0);
                    c5155q4.m8536q(true);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) != 16 || !c5155q5.m8487E()) {
                    AbstractC9778V1.m15956r(c9181u7.f38639a == EnumC9062H4.f37943x ? "Track list" : "Chapters", AbstractC6075a.m10199j(c7735n, 18, 0.0f, 2), null, c5155q5, 48, 12);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
                break;
            case 5:
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                AbstractC9761T2.m15924m(c9181u7, (C5155q) obj2, 0);
                break;
            case 6:
                C5155q c5155q6 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.m17061c(0.7f, C10548x.f44714b), c2792a);
                c5155q6.m8506Y(1849434622);
                Object m8497O3 = c5155q6.m8497O();
                if (m8497O3 == c5112u) {
                    m8497O3 = AbstractC10303E.m16463q(c5155q6);
                }
                C0013n c0013n = (C0013n) m8497O3;
                c5155q6.m8536q(false);
                c5155q6.m8506Y(5004770);
                boolean m8520g3 = c5155q6.m8520g(c9181u7);
                Object m8497O4 = c5155q6.m8497O();
                if (m8520g3 || m8497O4 == c5112u) {
                    m8497O4 = new C9897i(23, c9181u7);
                    c5155q6.m8525i0(m8497O4);
                }
                c5155q6.m8536q(false);
                AbstractC0254s.m583a(AbstractC6065a.m10178d(m10176b, c0013n, null, false, null, null, (InterfaceC5040a) m8497O4, 28), c5155q6, 0);
                break;
            case 7:
                C6077c c6077c = (C6077c) obj;
                C5155q c5155q7 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
                if ((intValue6 & 6) == 0) {
                    intValue6 |= c5155q7.m8520g(c6077c) ? 4 : 2;
                }
                if ((intValue6 & 19) != 18 || !c5155q7.m8487E()) {
                    boolean z8 = Float.compare(c6077c.m10204c(), (float) 600) >= 0;
                    FillElement fillElement = AbstractC6079e.f24408c;
                    WeakHashMap weakHashMap = C0194G0.f664w;
                    InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, new C0241l0(C0222c.m557f(c5155q7).f675k, 15 | 16));
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i9 = c5155q7.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q7.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q7, m493a);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q7.m8513c0();
                    if (c5155q7.f20739O) {
                        c5155q7.m8532m(c1388j2);
                    } else {
                        c5155q7.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q7, m587e2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q7, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q7, i9, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q7, m13360c2);
                    C6076b c6076b = C6076b.f24403a;
                    EnumC9336k8 m15317n = c9181u7.m15317n();
                    c5155q7.m8506Y(1849434622);
                    Object m8497O5 = c5155q7.m8497O();
                    if (m8497O5 == c5112u) {
                        m8497O5 = new C9894h5(11);
                        c5155q7.m8525i0(m8497O5);
                    }
                    c5155q7.m8536q(false);
                    AbstractC10102f.m16038F(m15317n, fillElement, (InterfaceC5042c) m8497O5, null, "tab", null, AbstractC6929b.m12224b(254762997, new C9878f7(c9181u7, z8), c5155q7), c5155q7, 1597872, 40);
                    AbstractC6569A.m11655f(c9181u7, c6076b.mo590a(c7735n, C7723b.f31606t), c5155q7, 0);
                    c5155q7.m8536q(true);
                    break;
                } else {
                    c5155q7.m8500S();
                    break;
                }
                break;
            case 8:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) != 16 || !c5155q8.m8487E()) {
                    boolean z9 = c9181u7.m15307d() == null;
                    c5155q8.m8506Y(5004770);
                    boolean m8520g4 = c5155q8.m8520g(c9181u7);
                    Object m8497O6 = c5155q8.m8497O();
                    if (m8520g4 || m8497O6 == c5112u) {
                        m8497O6 = new C9897i(26, c9181u7);
                        c5155q8.m8525i0(m8497O6);
                    }
                    c5155q8.m8536q(false);
                    AbstractC9778V1.m15941c("All", z9, (InterfaceC5040a) m8497O6, null, 0, c5155q8, 6, 24);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
                break;
            case 9:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) != 16 || !c5155q9.m8487E()) {
                    AbstractC6569A.m11658i(c9181u7, c5155q9, 0);
                    break;
                } else {
                    c5155q9.m8500S();
                    break;
                }
                break;
            case 10:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) != 16 || !c5155q10.m8487E()) {
                    AbstractC9802X7.m15992e(c9181u7, c5155q10, 0);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
            case 11:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) != 16 || !c5155q11.m8487E()) {
                    AbstractC9802X7.m15990c(c9181u7, c5155q11, 0);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q12 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.m17061c(0.66f, C10548x.f44714b), c2792a);
                c5155q12.m8506Y(1849434622);
                Object m8497O7 = c5155q12.m8497O();
                if (m8497O7 == c5112u) {
                    m8497O7 = AbstractC10303E.m16463q(c5155q12);
                }
                C0013n c0013n2 = (C0013n) m8497O7;
                c5155q12.m8536q(false);
                c5155q12.m8506Y(5004770);
                boolean m8520g5 = c5155q12.m8520g(c9181u7);
                Object m8497O8 = c5155q12.m8497O();
                if (m8520g5 || m8497O8 == c5112u) {
                    m8497O8 = new C9897i(27, c9181u7);
                    c5155q12.m8525i0(m8497O8);
                }
                c5155q12.m8536q(false);
                AbstractC0254s.m583a(AbstractC6065a.m10178d(m10176b2, c0013n2, null, false, null, null, (InterfaceC5040a) m8497O8, 28), c5155q12, 0);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue11 & 17) != 16 || !c5155q13.m8487E()) {
                    AbstractC6569A.m11658i(c9181u7, c5155q13, 0);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q14 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue12 & 17) != 16 || !c5155q14.m8487E()) {
                    AbstractC9802X7.m15998k(c9181u7, c5155q14, 0);
                    break;
                } else {
                    c5155q14.m8500S();
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue13 & 17) != 16 || !c5155q15.m8487E()) {
                    AbstractC9802X7.m16011x(c9181u7, c5155q15, 0);
                    break;
                } else {
                    c5155q15.m8500S();
                    break;
                }
            default:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue14 & 17) != 16 || !c5155q16.m8487E()) {
                    AbstractC9802X7.m15993f(c9181u7, c5155q16, 0);
                    break;
                } else {
                    c5155q16.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
