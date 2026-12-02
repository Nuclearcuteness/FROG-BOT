package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.material3.AbstractC6090a;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p015B6.C0374l;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4283O0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p193W4.C5363j2;
import p193W4.C5370l1;
import p193W4.C5371l2;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9099L5;
import p320k5.C9117N5;
import p320k5.C9180U6;
import p320k5.C9296g8;
import p349o.AbstractC10303E;
import p408v0.C11428g;

/* renamed from: l5.x2 */
/* loaded from: classes3.dex */
public final class C10035x2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f43055m;

    /* renamed from: n */
    public final /* synthetic */ List f43056n;

    /* renamed from: o */
    public final /* synthetic */ C9180U6 f43057o;

    public /* synthetic */ C10035x2(int i8, List list, C9180U6 c9180u6) {
        this.f43055m = i8;
        this.f43056n = list;
        this.f43057o = c9180u6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x039b, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r0.m8497O(), java.lang.Integer.valueOf(r15)) == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b1, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r5.m8497O(), java.lang.Integer.valueOf(r14)) == false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d1 A[SYNTHETIC] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean m8520g;
        Object m8497O;
        String m8428G;
        String str6 = "; must be greater than zero";
        String str7 = "invalid weight ";
        String str8 = "Remove ";
        C5112U c5112u = C5145l.f20694a;
        C9180U6 c9180u6 = this.f43057o;
        int i8 = 10;
        int i9 = 16;
        float f8 = 1.0f;
        C7735n c7735n = C7735n.f31624m;
        List list = this.f43056n;
        switch (this.f43055m) {
            case 0:
                String str9 = "; must be greater than zero";
                String str10 = "invalid weight ";
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    Iterator it = list.iterator();
                    int i10 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C5363j2 c5363j2 = (C5363j2) next;
                        InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 16, 10);
                        C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                        int i12 = c5155q.f20740P;
                        InterfaceC5142j0 m8533n = c5155q.m8533n();
                        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j = C1390k.f4891b;
                        c5155q.m8513c0();
                        Iterator it2 = it;
                        if (c5155q.f20739O) {
                            c5155q.m8532m(c1388j);
                        } else {
                            c5155q.m8531l0();
                        }
                        C1386i c1386i = C1390k.f4895f;
                        AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
                        C1386i c1386i2 = C1390k.f4894e;
                        AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                        C1386i c1386i3 = C1390k.f4896g;
                        if (!c5155q.f20739O) {
                            str = str10;
                            break;
                        } else {
                            str = str10;
                        }
                        AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
                        C1386i c1386i4 = C1390k.f4893d;
                        AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                        String str11 = str9;
                        int i13 = i10;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(AbstractC10303E.m16469w(str, 1.0f, str11).toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                        int i14 = c5155q.f20740P;
                        InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, layoutWeightElement);
                        c5155q.m8513c0();
                        if (c5155q.f20739O) {
                            c5155q.m8532m(c1388j);
                        } else {
                            c5155q.m8531l0();
                        }
                        AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                        AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                            AbstractC10303E.m16437A(i14, c5155q, i14, c1386i3);
                        }
                        AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                        C5155q c5155q2 = c5155q;
                        AbstractC4237E3.m7395b(c5363j2.f21767b, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, C3617M.m6723a(AbstractC9820Z7.f41707f, 0L, AbstractC3488b.m6368I(15), null, null, 0L, null, null, 0, 0L, null, 16777213), c5155q2, 0, 0, 65530);
                        boolean z8 = c5363j2.f21770e;
                        if (z8) {
                            str2 = "Built-in native adapter";
                        } else {
                            str2 = "Custom Madara · " + c5363j2.f21768c;
                        }
                        AbstractC4237E3.m7395b(str2, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, AbstractC9820Z7.f41708g, c5155q2, 0, 1575984, 55290);
                        c5155q2.m8536q(true);
                        c5155q2.m8506Y(-316849040);
                        if (!z8) {
                            C11428g m8935s = AbstractC5427e.m8935s();
                            String str12 = str8 + c5363j2.f21767b;
                            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, 38);
                            c5155q2.m8506Y(5004770);
                            boolean m8520g2 = c5155q2.m8520g(c5363j2);
                            Object m8497O2 = c5155q2.m8497O();
                            if (m8520g2 || m8497O2 == c5112u) {
                                m8497O2 = new C0374l(28, c5363j2);
                                c5155q2.m8525i0(m8497O2);
                            }
                            c5155q2.m8536q(false);
                            AbstractC4239F0.m7398b(m8935s, str12, AbstractC6075a.m10197h(AbstractC6065a.m10179e(m10221l, false, null, null, (InterfaceC5040a) m8497O2, 7), 9), c9180u6.f38622c, c5155q2, 0, 0);
                        }
                        c5155q2.m8536q(false);
                        C5371l2 c5371l2 = C5371l2.f21793a;
                        boolean m8862b = C5371l2.m8862b(c5363j2.f21766a);
                        c5155q2.m8506Y(5004770);
                        boolean m8520g3 = c5155q2.m8520g(c5363j2);
                        Object m8497O3 = c5155q2.m8497O();
                        if (m8520g3 || m8497O3 == c5112u) {
                            m8497O3 = new C5370l1(25, c5363j2);
                            c5155q2.m8525i0(m8497O3);
                        }
                        c5155q2.m8536q(false);
                        String str13 = str8;
                        AbstractC6090a.m10247a(m8862b, (InterfaceC5042c) m8497O3, null, false, AbstractC4283O0.m7423e(c9180u6.f38624e, c9180u6.f38620a, c9180u6.f38631l, c9180u6.f38628i, c9180u6.f38629j, c5155q2), c5155q2, 0, 92);
                        c5155q2.m8536q(true);
                        c5155q2.m8506Y(2097245041);
                        if (i13 != AbstractC1148q.m2344g0(list)) {
                            AbstractC9761T2.m15916e(0, c5155q2);
                        }
                        c5155q2.m8536q(false);
                        i10 = i11;
                        c5155q = c5155q2;
                        str8 = str13;
                        str9 = str11;
                        str10 = str;
                        it = it2;
                    }
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    Iterator it3 = list.iterator();
                    int i15 = 0;
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C9099L5 c9099l5 = (C9099L5) next2;
                        InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, f8), i9, i8);
                        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
                        int i17 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m10198i2);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j2 = C1390k.f4891b;
                        c5155q3.m8513c0();
                        Iterator it4 = it3;
                        if (c5155q3.f20739O) {
                            c5155q3.m8532m(c1388j2);
                        } else {
                            c5155q3.m8531l0();
                        }
                        C1386i c1386i5 = C1390k.f4895f;
                        AbstractC5157r.m8579d0(c1386i5, c5155q3, m589b2);
                        C1386i c1386i6 = C1390k.f4894e;
                        AbstractC5157r.m8579d0(c1386i6, c5155q3, m8533n3);
                        C1386i c1386i7 = C1390k.f4896g;
                        List list2 = list;
                        if (!c5155q3.f20739O) {
                            str3 = str6;
                            break;
                        } else {
                            str3 = str6;
                        }
                        AbstractC10303E.m16437A(i17, c5155q3, i17, c1386i7);
                        C1386i c1386i8 = C1390k.f4893d;
                        AbstractC5157r.m8579d0(c1386i8, c5155q3, m13360c3);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(AbstractC10303E.m16469w(str7, 1.0f, str3).toString());
                        }
                        LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        String str14 = str7;
                        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
                        int i18 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n4 = c5155q3.m8533n();
                        InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, layoutWeightElement2);
                        c5155q3.m8513c0();
                        int i19 = i15;
                        if (c5155q3.f20739O) {
                            c5155q3.m8532m(c1388j2);
                        } else {
                            c5155q3.m8531l0();
                        }
                        AbstractC5157r.m8579d0(c1386i5, c5155q3, m591a2);
                        AbstractC5157r.m8579d0(c1386i6, c5155q3, m8533n4);
                        if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i18))) {
                            AbstractC10303E.m16437A(i18, c5155q3, i18, c1386i7);
                        }
                        AbstractC5157r.m8579d0(c1386i8, c5155q3, m13360c4);
                        C5155q c5155q4 = c5155q3;
                        AbstractC4237E3.m7395b(c9099l5.f38184b, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, C3617M.m6723a(AbstractC9820Z7.f41707f, 0L, AbstractC3488b.m6368I(15), null, null, 0L, null, null, 0, 0L, null, 16777213), c5155q4, 0, 0, 65530);
                        String str15 = c9099l5.f38185c;
                        boolean z9 = c9099l5.f38188f;
                        String str16 = c9099l5.f38183a;
                        if (z9) {
                            str4 = AbstractC5444k.m9023c(str16, "1tube-hosted") ? "Served over HTTPS by Frog-Source" : AbstractC5444k.m9023c(str16, "primeflix-downloads") ? "Published MP4 and MKV downloads" : AbstractC5444k.m9023c(str16, "1tube-downloads") ? "Shared download service · 1Tube, 1Flex, 1Waves" : str15.equals("catalogue") ? "Shared HTTPS catalogue · 1Tube, 1Flex, 1Waves" : AbstractC7056w.m12391I0(str15, "vidnest:", false) ? "Native adapter · VidNest/".concat(AbstractC7049p.m12373v1(':', str15, str15)) : "Built-in native adapter · ".concat(str15);
                            String str17 = c9099l5.f38189g;
                            if (str17 != null && (m8428G = AbstractC5147m.m8428G(str17, " · ", str4)) != null) {
                                str5 = m8428G;
                                AbstractC4237E3.m7395b(str5, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC9820Z7.f41708g, c5155q4, 0, 1575984, 55290);
                                c5155q4.m8536q(true);
                                c5155q4.m8506Y(-538719471);
                                if (!z9) {
                                    C11428g m8935s2 = AbstractC5427e.m8935s();
                                    String str18 = "Remove " + c9099l5.f38184b;
                                    InterfaceC7738q m10221l2 = AbstractC6079e.m10221l(c7735n, 38);
                                    c5155q4.m8506Y(5004770);
                                    boolean m8520g4 = c5155q4.m8520g(c9099l5);
                                    Object m8497O4 = c5155q4.m8497O();
                                    if (m8520g4 || m8497O4 == c5112u) {
                                        m8497O4 = new C0374l(29, c9099l5);
                                        c5155q4.m8525i0(m8497O4);
                                    }
                                    c5155q4.m8536q(false);
                                    AbstractC4239F0.m7398b(m8935s2, str18, AbstractC6075a.m10197h(AbstractC6065a.m10179e(m10221l2, false, null, null, (InterfaceC5040a) m8497O4, 7), 9), c9180u6.f38622c, c5155q4, 0, 0);
                                }
                                c5155q4.m8536q(false);
                                C9117N5 c9117n5 = C9117N5.f38291a;
                                boolean m15261f = C9117N5.m15261f(str16);
                                c5155q4.m8506Y(5004770);
                                m8520g = c5155q4.m8520g(c9099l5);
                                m8497O = c5155q4.m8497O();
                                if (!m8520g || m8497O == c5112u) {
                                    m8497O = new C9296g8(c9099l5, 1);
                                    c5155q4.m8525i0(m8497O);
                                }
                                c5155q4.m8536q(false);
                                AbstractC6090a.m10247a(m15261f, (InterfaceC5042c) m8497O, null, false, AbstractC9761T2.m15935x(c9180u6, c5155q4), c5155q4, 0, 92);
                                c5155q4.m8536q(true);
                                c5155q4.m8506Y(-199387765);
                                if (i19 == AbstractC1148q.m2344g0(list2)) {
                                    AbstractC9761T2.m15916e(0, c5155q4);
                                }
                                c5155q4.m8536q(false);
                                it3 = it4;
                                c5155q3 = c5155q4;
                                i15 = i16;
                                list = list2;
                                str6 = str3;
                                str7 = str14;
                                i9 = 16;
                                f8 = 1.0f;
                                i8 = 10;
                            }
                        } else if (str15.equals("stremio")) {
                            boolean z10 = c9099l5.f38190h;
                            boolean z11 = c9099l5.f38191i;
                            str4 = (z10 && z11) ? "Direct streams and English subtitles" : z11 ? "English subtitles" : "Direct streams";
                        } else {
                            str4 = c9099l5.f38186d;
                        }
                        str5 = str4;
                        AbstractC4237E3.m7395b(str5, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC9820Z7.f41708g, c5155q4, 0, 1575984, 55290);
                        c5155q4.m8536q(true);
                        c5155q4.m8506Y(-538719471);
                        if (!z9) {
                        }
                        c5155q4.m8536q(false);
                        C9117N5 c9117n52 = C9117N5.f38291a;
                        boolean m15261f2 = C9117N5.m15261f(str16);
                        c5155q4.m8506Y(5004770);
                        m8520g = c5155q4.m8520g(c9099l5);
                        m8497O = c5155q4.m8497O();
                        if (!m8520g) {
                        }
                        m8497O = new C9296g8(c9099l5, 1);
                        c5155q4.m8525i0(m8497O);
                        c5155q4.m8536q(false);
                        AbstractC6090a.m10247a(m15261f2, (InterfaceC5042c) m8497O, null, false, AbstractC9761T2.m15935x(c9180u6, c5155q4), c5155q4, 0, 92);
                        c5155q4.m8536q(true);
                        c5155q4.m8506Y(-199387765);
                        if (i19 == AbstractC1148q.m2344g0(list2)) {
                        }
                        c5155q4.m8536q(false);
                        it3 = it4;
                        c5155q3 = c5155q4;
                        i15 = i16;
                        list = list2;
                        str6 = str3;
                        str7 = str14;
                        i9 = 16;
                        f8 = 1.0f;
                        i8 = 10;
                    }
                }
                return C0900B.f3255a;
        }
    }
}
