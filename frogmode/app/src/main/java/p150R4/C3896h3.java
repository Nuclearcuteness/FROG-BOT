package p150R4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p085J7.AbstractC1957d;
import p129P.AbstractC3488b;
import p159S4.AbstractC4107R1;
import p159S4.AbstractC4125X1;
import p159S4.AbstractC4167m0;
import p159S4.C4091M;
import p159S4.C4094N;
import p159S4.C4116U1;
import p159S4.C4119V1;
import p162T.AbstractC4237E3;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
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
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11411A;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11436o;
import p408v0.C11442u;
import p408v0.C11443v;

/* renamed from: R4.h3 */
/* loaded from: classes3.dex */
public final class C3896h3 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f14218n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14219o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f14220p;

    /* renamed from: q */
    public final /* synthetic */ List f14221q;

    /* renamed from: r */
    public final /* synthetic */ Object f14222r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3896h3(ArrayList arrayList, boolean z8, C10257p c10257p, InterfaceC5042c interfaceC5042c) {
        super(4);
        this.f14218n = 0;
        this.f14221q = arrayList;
        this.f14219o = z8;
        this.f14222r = c10257p;
        this.f14220p = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        int i9;
        C11428g m4085t;
        boolean z8;
        int i10;
        boolean z9;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        C5155q c5155q;
        C0900B c0900b = C0900B.f3255a;
        Object obj5 = C5145l.f20694a;
        InterfaceC5042c interfaceC5042c = this.f14220p;
        Object obj6 = this.f14222r;
        boolean z13 = this.f14219o;
        List list = this.f14221q;
        switch (this.f14218n) {
            case 0:
                Object obj7 = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = intValue2 | (c5155q2.m8520g(obj7) ? 4 : 2);
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q2.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) != 146 || !c5155q2.m8487E()) {
                    C0911j c0911j = (C0911j) ((ArrayList) list).get(intValue);
                    c5155q2.m8506Y(1016705812);
                    String str = (String) c0911j.f3268m;
                    boolean booleanValue = ((Boolean) c0911j.f3269n).booleanValue();
                    if (booleanValue) {
                        m4085t = AbstractC1302e.f4460m;
                        if (m4085t != null) {
                            i9 = intValue;
                        } else {
                            C11427f c11427f = new C11427f("AutoMirrored.Filled.PlaylistAddCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                            int i13 = AbstractC11418H.f48460a;
                            long j8 = C10548x.f44714b;
                            C10525d0 c10525d0 = new C10525d0(j8);
                            ArrayList arrayList = new ArrayList(32);
                            arrayList.add(new C11436o(3.0f, 10.0f));
                            arrayList.add(new C11442u(11.0f));
                            arrayList.add(new C11411A(2.0f));
                            arrayList.add(new C11442u(-11.0f));
                            C11432k c11432k = C11432k.f48571c;
                            arrayList.add(c11432k);
                            C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
                            C10525d0 c10525d02 = new C10525d0(j8);
                            ArrayList arrayList2 = new ArrayList(32);
                            i9 = intValue;
                            arrayList2.add(new C11436o(3.0f, 6.0f));
                            arrayList2.add(new C11442u(11.0f));
                            arrayList2.add(new C11411A(2.0f));
                            arrayList2.add(new C11442u(-11.0f));
                            arrayList2.add(c11432k);
                            C11427f.m18650a(c11427f, arrayList2, 0, c10525d02);
                            C10525d0 c10525d03 = new C10525d0(j8);
                            ArrayList arrayList3 = new ArrayList(32);
                            arrayList3.add(new C11436o(3.0f, 14.0f));
                            arrayList3.add(new C11442u(7.0f));
                            arrayList3.add(new C11411A(2.0f));
                            arrayList3.add(new C11442u(-7.0f));
                            arrayList3.add(c11432k);
                            C11427f.m18650a(c11427f, arrayList3, 0, c10525d03);
                            C10525d0 c10525d04 = new C10525d0(j8);
                            ArrayList arrayList4 = new ArrayList(32);
                            arrayList4.add(new C11436o(20.59f, 11.93f));
                            arrayList4.add(new C11443v(-4.25f, 4.24f));
                            arrayList4.add(new C11443v(-2.12f, -2.12f));
                            arrayList4.add(new C11443v(-1.41f, 1.41f));
                            arrayList4.add(new C11443v(3.53f, 3.54f));
                            arrayList4.add(new C11443v(5.66f, -5.66f));
                            arrayList4.add(c11432k);
                            C11427f.m18650a(c11427f, arrayList4, 0, c10525d04);
                            m4085t = c11427f.m18651b();
                            AbstractC1302e.f4460m = m4085t;
                        }
                    } else {
                        i9 = intValue;
                        m4085t = AbstractC1957d.m4085t();
                    }
                    C11428g c11428g = m4085t;
                    boolean z14 = !z13;
                    InterfaceC7738q interfaceC7738q = C7735n.f31624m;
                    InterfaceC7738q m10225p = AbstractC6079e.m10225p(interfaceC7738q, 200);
                    if (i9 == 0) {
                        interfaceC7738q = AbstractC6093a.m10257b(interfaceC7738q, (C10257p) obj6);
                    }
                    InterfaceC7738q mo483j = m10225p.mo483j(interfaceC7738q);
                    c5155q2.m8506Y(-1633490746);
                    boolean m8520g = c5155q2.m8520g(interfaceC5042c) | c5155q2.m8520g(str);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == obj5) {
                        z8 = false;
                        m8497O = new C3891g3(0, str, interfaceC5042c);
                        c5155q2.m8525i0(m8497O);
                    } else {
                        z8 = false;
                    }
                    c5155q2.m8536q(z8);
                    AbstractC3780G1.m7005U(c11428g, str, (InterfaceC5040a) m8497O, mo483j, booleanValue, false, z14, c5155q2, 0, 160);
                    c5155q2.m8536q(z8);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 1:
                C0404d c0404d = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i10 = intValue4 | (c5155q3.m8520g(c0404d) ? 4 : 2);
                } else {
                    i10 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i10 |= c5155q3.m8516e(intValue3) ? 32 : 16;
                }
                if ((i10 & 147) != 146 || !c5155q3.m8487E()) {
                    C4119V1 c4119v1 = (C4119V1) list.get(intValue3);
                    c5155q3.m8506Y(822606777);
                    if (z13) {
                        c5155q3.m8506Y(822611209);
                        String preferred = c4119v1.f15203a.getTitle().getPreferred();
                        String m7330d = AbstractC4125X1.m7330d(c4119v1);
                        c5155q3.m8506Y(-1633490746);
                        boolean m8520g2 = c5155q3.m8520g(interfaceC5042c) | c5155q3.m8524i(c4119v1);
                        Object m8497O2 = c5155q3.m8497O();
                        if (m8520g2 || m8497O2 == obj5) {
                            z10 = false;
                            m8497O2 = new C4091M(interfaceC5042c, c4119v1, 0);
                            c5155q3.m8525i0(m8497O2);
                        } else {
                            z10 = false;
                        }
                        c5155q3.m8536q(z10);
                        AbstractC4167m0.m7362s(preferred, m7330d, (InterfaceC5040a) m8497O2, Integer.valueOf(c4119v1.f15205c), c4119v1.f15208f, c5155q3, 0, 0);
                        c5155q3.m8536q(z10);
                        z9 = false;
                    } else {
                        c5155q3.m8506Y(823095925);
                        c5155q3.m8506Y(-1633490746);
                        boolean m8520g3 = c5155q3.m8520g(interfaceC5042c) | c5155q3.m8524i(c4119v1);
                        Object m8497O3 = c5155q3.m8497O();
                        if (m8520g3 || m8497O3 == obj5) {
                            m8497O3 = new C4091M(interfaceC5042c, c4119v1, 1);
                            c5155q3.m8525i0(m8497O3);
                        }
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
                        c5155q3.m8536q(false);
                        c5155q3.m8506Y(-1633490746);
                        InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj6;
                        boolean m8520g4 = c5155q3.m8520g(interfaceC5042c2) | c5155q3.m8524i(c4119v1);
                        Object m8497O4 = c5155q3.m8497O();
                        if (m8520g4 || m8497O4 == obj5) {
                            m8497O4 = new C4091M(interfaceC5042c2, c4119v1, 2);
                            c5155q3.m8525i0(m8497O4);
                        }
                        z9 = false;
                        c5155q3.m8536q(false);
                        AbstractC4167m0.m7367x(c4119v1, interfaceC5040a, (InterfaceC5040a) m8497O4, c5155q3, 8);
                        c5155q3.m8536q(false);
                    }
                    c5155q3.m8536q(z9);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
            case 2:
                C0404d c0404d2 = (C0404d) obj;
                int intValue5 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i11 = intValue6 | (c5155q4.m8520g(c0404d2) ? 4 : 2);
                } else {
                    i11 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i11 |= c5155q4.m8516e(intValue5) ? 32 : 16;
                }
                if ((i11 & 147) != 146 || !c5155q4.m8487E()) {
                    Media media = (Media) ((ArrayList) list).get(intValue5);
                    c5155q4.m8506Y(331522183);
                    if (z13) {
                        c5155q4.m8506Y(331527824);
                        String preferred2 = media.getTitle().getPreferred();
                        String format = media.getFormat();
                        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2317c1(AbstractC1148q.m2347j0(format != null ? AbstractC4167m0.m7369z(format) : null), AbstractC4125X1.m7331e(media)), " · ", null, null, 0, null, null, 62);
                        c5155q4.m8506Y(-1633490746);
                        boolean m8520g5 = c5155q4.m8520g(interfaceC5042c) | c5155q4.m8524i(media);
                        Object m8497O5 = c5155q4.m8497O();
                        if (m8520g5 || m8497O5 == obj5) {
                            z12 = false;
                            m8497O5 = new C4094N(interfaceC5042c, media, 0);
                            c5155q4.m8525i0(m8497O5);
                        } else {
                            z12 = false;
                        }
                        c5155q4.m8536q(z12);
                        AbstractC4167m0.m7362s(preferred2, m2306R0, (InterfaceC5040a) m8497O5, null, false, c5155q4, 0, 24);
                        c5155q4.m8536q(z12);
                        z11 = false;
                    } else {
                        c5155q4.m8506Y(331951749);
                        c5155q4.m8506Y(-1633490746);
                        boolean m8520g6 = c5155q4.m8520g(interfaceC5042c) | c5155q4.m8524i(media);
                        Object m8497O6 = c5155q4.m8497O();
                        if (m8520g6 || m8497O6 == obj5) {
                            m8497O6 = new C4094N(interfaceC5042c, media, 1);
                            c5155q4.m8525i0(m8497O6);
                        }
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O6;
                        c5155q4.m8536q(false);
                        c5155q4.m8506Y(-1633490746);
                        InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj6;
                        boolean m8520g7 = c5155q4.m8520g(interfaceC5042c3) | c5155q4.m8524i(media);
                        Object m8497O7 = c5155q4.m8497O();
                        if (m8520g7 || m8497O7 == obj5) {
                            m8497O7 = new C4094N(interfaceC5042c3, media, 2);
                            c5155q4.m8525i0(m8497O7);
                        }
                        z11 = false;
                        c5155q4.m8536q(false);
                        AbstractC4167m0.m7361r(media, interfaceC5040a2, (InterfaceC5040a) m8497O7, c5155q4, Media.$stable);
                        c5155q4.m8536q(false);
                    }
                    c5155q4.m8536q(z11);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
                break;
            default:
                C0404d c0404d3 = (C0404d) obj;
                int intValue7 = ((Number) obj2).intValue();
                C5155q c5155q5 = (C5155q) obj3;
                int intValue8 = ((Number) obj4).intValue();
                if ((intValue8 & 6) == 0) {
                    i12 = intValue8 | (c5155q5.m8520g(c0404d3) ? 4 : 2);
                } else {
                    i12 = intValue8;
                }
                if ((intValue8 & 48) == 0) {
                    i12 |= c5155q5.m8516e(intValue7) ? 32 : 16;
                }
                if ((i12 & 147) != 146 || !c5155q5.m8487E()) {
                    C4116U1 c4116u1 = (C4116U1) ((ArrayList) list).get(intValue7);
                    c5155q5.m8506Y(440787304);
                    Media media2 = c4116u1.f15188a;
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10225p2 = AbstractC6079e.m10225p(c7735n, AbstractC4107R1.f15112h);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q5, 0);
                    int i14 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n = c5155q5.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q5, m10225p2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q5, i14, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c);
                    c5155q5.m8506Y(1883105493);
                    if (z13) {
                        String str2 = c4116u1.f15189b;
                        String str3 = (intValue7 == 0 || !AbstractC5444k.m9023c(((C4116U1) ((ArrayList) obj6).get(intValue7 + (-1))).f15189b, str2)) ? str2 : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 0.0f, 6, 7), C10548x.m17061c(0.58f, C10548x.f44717e), AbstractC3488b.m6368I(11), C4871t.f19475v, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q5, 200112, 3072, 122832);
                        c5155q = c5155q5;
                    } else {
                        c5155q = c5155q5;
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1633490746);
                    boolean m8520g8 = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(media2);
                    Object m8497O8 = c5155q.m8497O();
                    if (m8520g8 || m8497O8 == obj5) {
                        m8497O8 = new C4094N(interfaceC5042c, media2, 3);
                        c5155q.m8525i0(m8497O8);
                    }
                    c5155q.m8536q(false);
                    AbstractC4107R1.m7284m(c4116u1, (InterfaceC5040a) m8497O8, c5155q, Media.$stable);
                    c5155q.m8536q(true);
                    c5155q.m8536q(false);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3896h3(List list, boolean z8, InterfaceC5042c interfaceC5042c, Object obj, int i8) {
        super(4);
        this.f14218n = i8;
        this.f14221q = list;
        this.f14219o = z8;
        this.f14220p = interfaceC5042c;
        this.f14222r = obj;
    }
}
