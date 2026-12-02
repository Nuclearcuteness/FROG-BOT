package p175U4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaTitle;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0183B;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p074I4.C1767e;
import p162T.AbstractC4237E3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4352e2;
import p162T.AbstractC4389m;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p174U3.AbstractC4759u;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5927D0;
import p228a5.C6022z;
import p239b5.C6373Y;
import p247c4.AbstractC6513v;
import p260e.C6922j;
import p261e0.C6928a;
import p264e5.C7005m0;
import p291h5.EnumC7597b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p329l5.AbstractC9674J4;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9820Z7;
import p329l5.C9703M6;
import p329l5.C9804Y0;
import p329l5.C9887g7;
import p340m7.C10207e;
import p349o.AbstractC10303E;

/* renamed from: U4.H */
/* loaded from: classes3.dex */
public final class C4772H implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f18887m;

    /* renamed from: n */
    public final /* synthetic */ boolean f18888n;

    /* renamed from: o */
    public final /* synthetic */ Object f18889o;

    /* renamed from: p */
    public final /* synthetic */ Object f18890p;

    /* renamed from: q */
    public final /* synthetic */ Object f18891q;

    /* renamed from: r */
    public final /* synthetic */ Object f18892r;

    public /* synthetic */ C4772H(int i8, Object obj, Object obj2, Object obj3, Object obj4, boolean z8) {
        this.f18887m = i8;
        this.f18888n = z8;
        this.f18889o = obj;
        this.f18890p = obj2;
        this.f18891q = obj3;
        this.f18892r = obj4;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Media media;
        MediaTitle title;
        InterfaceC5122Z interfaceC5122Z;
        boolean z8;
        InterfaceC5122Z interfaceC5122Z2;
        int i8;
        int i9;
        String str;
        switch (this.f18887m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(-1041933663);
                    Object obj4 = C5145l.f20694a;
                    boolean z9 = this.f18888n;
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f18892r;
                    if (z9) {
                        C6928a c6928a = AbstractC4778c.f18935g;
                        c5155q.m8506Y(-1633490746);
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f18889o;
                        boolean m8520g = c5155q.m8520g(interfaceC5040a);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == obj4) {
                            m8497O = new C4771G(interfaceC5040a, interfaceC5122Z3, 0);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC4389m.m7495b(c6928a, (InterfaceC5040a) m8497O, null, AbstractC4778c.f18936h, null, false, null, null, c5155q, 3078, 500);
                    }
                    c5155q.m8536q(false);
                    C6928a c6928a2 = AbstractC4778c.f18937i;
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f18890p;
                    boolean m8520g2 = c5155q.m8520g(interfaceC5040a2);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g2 || m8497O2 == obj4) {
                        m8497O2 = new C4771G(interfaceC5040a2, interfaceC5122Z3, 1);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    AbstractC4389m.m7495b(c6928a2, (InterfaceC5040a) m8497O2, null, AbstractC4778c.f18938j, null, false, null, null, c5155q, 3078, 500);
                    AbstractC4283O0.m7421c(null, 0.0f, 0L, c5155q, 0, 7);
                    C6928a c6928a3 = AbstractC4778c.f18939k;
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) this.f18891q;
                    boolean m8520g3 = c5155q.m8520g(interfaceC5040a3);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8520g3 || m8497O3 == obj4) {
                        m8497O3 = new C4771G(interfaceC5040a3, interfaceC5122Z3, 2);
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    AbstractC4389m.m7495b(c6928a3, (InterfaceC5040a) m8497O3, null, AbstractC4778c.f18940l, null, false, null, null, c5155q, 3078, 500);
                }
                return C0900B.f3255a;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4925I1.m8185e(AbstractC1147p.m2326l1((List) this.f18890p, 12), (InterfaceC5042c) this.f18891q, (InterfaceC5042c) this.f18892r, this.f18888n, (InterfaceC5040a) this.f18889o, null, c5155q2, 0, 32);
                }
                return C0900B.f3255a;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    InterfaceC7738q m11708U = AbstractC6577C.m11708U(EnumC7597b.f31359n);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i10 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n = c5155q3.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m11708U);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a4 = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(interfaceC5040a4);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q3, i10, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                    C1767e c1767e = (C1767e) this.f18890p;
                    String m8427F = AbstractC5147m.m8427F("Because you watched ", (c1767e == null || (media = c1767e.f6309b) == null || (title = media.getTitle()) == null) ? null : title.getPreferred());
                    List list = c1767e != null ? c1767e.f6308a : null;
                    if (list == null) {
                        list = C1157z.f3959m;
                    }
                    c5155q3.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) this.f18892r;
                    boolean m8520g4 = c5155q3.m8520g(interfaceC5122Z4);
                    Object m8497O4 = c5155q3.m8497O();
                    if (m8520g4 || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C4785j(8, interfaceC5122Z4);
                        c5155q3.m8525i0(m8497O4);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4925I1.m8190j(m8427F, list, (InterfaceC5042c) this.f18891q, (InterfaceC5042c) m8497O4, this.f18888n, false, null, (InterfaceC5040a) this.f18889o, c5155q3, 0, 96);
                    c5155q3.m8536q(true);
                }
                return C0900B.f3255a;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC5927D0.m9835y((String) this.f18890p, (String) this.f18891q, Boolean.valueOf(this.f18888n), (InterfaceC5040a) this.f18889o, (C1471x) this.f18892r, c5155q4, 0, 0);
                }
                return C0900B.f3255a;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4537L.m7584b(6, 2, c5155q5, null, "The picture fills the app's background, darkened so everything stays readable.");
                    C7735n c7735n = C7735n.f31624m;
                    AbstractC4759u.m7893n(c5155q5, AbstractC6079e.m10216g(c7735n, 8));
                    InterfaceC7738q m7594l = AbstractC4537L.m7594l(c7735n, true);
                    c5155q5.m8506Y(-1633490746);
                    Object m8497O5 = c5155q5.m8497O();
                    Object obj5 = C5145l.f20694a;
                    InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) this.f18892r;
                    if (m8497O5 == obj5) {
                        m8497O5 = new C6022z(interfaceC5122Z5, (InterfaceC5122Z) this.f18890p, 11);
                        c5155q5.m8525i0(m8497O5);
                    }
                    c5155q5.m8536q(false);
                    AbstractC4554b0.m7596b("Send a photo from your phone", m7594l, "Scan a code with your phone's camera; nothing to install", null, (InterfaceC5040a) m8497O5, false, false, false, false, null, null, null, c5155q5, 24966, 0, 8168);
                    c5155q5.m8506Y(1908715867);
                    if (this.f18888n) {
                        boolean booleanValue = ((Boolean) ((InterfaceC5122Z) this.f18891q).getValue()).booleanValue();
                        c5155q5.m8506Y(-1633490746);
                        C6922j c6922j = (C6922j) this.f18889o;
                        boolean m8524i = c5155q5.m8524i(c6922j);
                        Object m8497O6 = c5155q5.m8497O();
                        if (m8524i || m8497O6 == obj5) {
                            interfaceC5122Z2 = interfaceC5122Z5;
                            m8497O6 = new C6373Y(c6922j, interfaceC5122Z2, 1);
                            c5155q5.m8525i0(m8497O6);
                        } else {
                            interfaceC5122Z2 = interfaceC5122Z5;
                        }
                        z8 = false;
                        c5155q5.m8536q(false);
                        interfaceC5122Z = interfaceC5122Z2;
                        AbstractC4554b0.m7596b("Pick from this TV's storage", null, "A USB stick or the TV's own files", null, (InterfaceC5040a) m8497O6, false, false, booleanValue, false, null, null, null, c5155q5, 390, 0, 8042);
                    } else {
                        interfaceC5122Z = interfaceC5122Z5;
                        z8 = false;
                    }
                    c5155q5.m8536q(z8);
                    String str2 = (String) interfaceC5122Z.getValue();
                    if (str2 != null) {
                        AbstractC4582z.m7610i(str2, null, EnumC4526A.f17482o, c5155q5, 384, 2);
                    }
                }
                return C0900B.f3255a;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C9703M6 c9703m6 = (C9703M6) ((InterfaceC5122Z) this.f18892r).getValue();
                    List<EpisodeItem> list2 = (List) this.f18889o;
                    boolean z10 = list2 instanceof Collection;
                    if (z10 && list2.isEmpty()) {
                        i8 = 0;
                    } else {
                        i8 = 0;
                        for (EpisodeItem episodeItem : list2) {
                            Set set = c9703m6 != null ? c9703m6.f40999a : null;
                            if (set == null) {
                                set = C1120B.f3914m;
                            }
                            if (set.contains(Double.valueOf(episodeItem.getNumber())) && (i8 = i8 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                        }
                    }
                    if (z10 && list2.isEmpty()) {
                        i9 = 0;
                    } else {
                        Iterator it = list2.iterator();
                        int i11 = 0;
                        while (it.hasNext()) {
                            if (((Set) this.f18890p).contains(Double.valueOf(((EpisodeItem) it.next()).getNumber())) && (i11 = i11 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                        }
                        i9 = i11;
                    }
                    boolean z11 = c9703m6 != null && (c9703m6.f41002d || !c9703m6.f41001c);
                    String m513n = c9703m6 == null ? "SUB · CHECKING SOURCES…" : i8 > 0 ? AbstractC0203L.m513n("SUB · ", i8, " AVAILABLE") : z11 ? "SUB · RETRY SOURCES" : "SUB · NOT FOUND";
                    boolean z12 = this.f18888n;
                    if (i9 > 0) {
                        str = AbstractC0203L.m513n("DUB · ", i9, " AVAILABLE");
                    } else {
                        if (c9703m6 != null || !z12) {
                            if (c9703m6 == null) {
                                str = "DUB · CHECKING SOURCES…";
                            } else if (!z12) {
                                str = z11 ? "DUB · RETRY SOURCES" : "DUB · NOT FOUND";
                            }
                        }
                        str = "DUB · AVAILABLE";
                    }
                    C7735n c7735n2 = C7735n.f31624m;
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n2, 1.0f), 20, 0.0f, 2);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q6, 6);
                    int i12 = c5155q6.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q6.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q6, m10199j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q6.m8513c0();
                    if (c5155q6.f20739O) {
                        c5155q6.m8532m(c1388j);
                    } else {
                        c5155q6.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q6, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q6, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q6, i12, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q6, m13360c2);
                    C0269z0 c0269z0 = C0269z0.f889a;
                    boolean z13 = i8 > 0;
                    InterfaceC7738q mo536a = c0269z0.mo536a(c7735n2, 1.0f, true);
                    c5155q6.m8506Y(5004770);
                    C5130d0 c5130d0 = (C5130d0) this.f18891q;
                    boolean m8520g5 = c5155q6.m8520g(c5130d0);
                    Object m8497O7 = c5155q6.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8520g5 || m8497O7 == c5112u) {
                        m8497O7 = new C5273I1(c5130d0, 15);
                        c5155q6.m8525i0(m8497O7);
                    }
                    InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O7;
                    c5155q6.m8536q(false);
                    if (!z11) {
                        interfaceC5040a5 = null;
                    }
                    AbstractC6513v.m11407b(0, interfaceC5040a5, c5155q6, mo536a, m513n, z13);
                    boolean z14 = i9 > 0 || z12;
                    InterfaceC7738q mo536a2 = c0269z0.mo536a(c7735n2, 1.0f, true);
                    c5155q6.m8506Y(5004770);
                    boolean m8520g6 = c5155q6.m8520g(c5130d0);
                    Object m8497O8 = c5155q6.m8497O();
                    if (m8520g6 || m8497O8 == c5112u) {
                        m8497O8 = new C5273I1(c5130d0, 16);
                        c5155q6.m8525i0(m8497O8);
                    }
                    InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O8;
                    c5155q6.m8536q(false);
                    if (!z11) {
                        interfaceC5040a6 = null;
                    }
                    AbstractC6513v.m11407b(0, interfaceC5040a6, c5155q6, mo536a2, str, z14);
                    c5155q6.m8536q(true);
                }
                return C0900B.f3255a;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    c5155q7.m8506Y(-1224400529);
                    InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) this.f18892r;
                    boolean m8520g7 = c5155q7.m8520g(interfaceC5122Z6) | c5155q7.m8520g((InterfaceC5122Z) this.f18890p) | c5155q7.m8522h(this.f18888n);
                    C9887g7 c9887g7 = (C9887g7) this.f18889o;
                    boolean m8524i2 = m8520g7 | c5155q7.m8524i(c9887g7) | c5155q7.m8520g((InterfaceC5122Z) this.f18891q);
                    Object m8497O9 = c5155q7.m8497O();
                    if (m8524i2 || m8497O9 == C5145l.f20694a) {
                        C7005m0 c7005m0 = new C7005m0(this.f18888n, c9887g7, interfaceC5122Z6, (InterfaceC5122Z) this.f18890p, (InterfaceC5122Z) this.f18891q);
                        c5155q7.m8525i0(c7005m0);
                        m8497O9 = c7005m0;
                    }
                    c5155q7.m8536q(false);
                    AbstractC9674J4.m15905c(c9887g7, this.f18888n, false, (InterfaceC5040a) m8497O9, c5155q7, 0, 4);
                }
                return C0900B.f3255a;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    String str3 = (String) this.f18891q;
                    if (str3 == null) {
                        str3 = (String) this.f18892r;
                    }
                    AbstractC9802X7.m16001n((C9181U7) this.f18889o, this.f18888n, (List) this.f18890p, str3, c5155q8, 0);
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    C7735n c7735n3 = C7735n.f31624m;
                    InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, 20, 1);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q9, 54);
                    int i13 = c5155q9.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q9.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q9, m10199j2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q9.m8513c0();
                    if (c5155q9.f20739O) {
                        c5155q9.m8532m(c1388j2);
                    } else {
                        c5155q9.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q9, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q9, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q9.f20739O || !AbstractC5444k.m9023c(c5155q9.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q9, i13, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q9, m13360c3);
                    if (this.f18888n) {
                        c5155q9.m8506Y(-675679143);
                        C9180U6 c9180u6 = (C9180U6) this.f18889o;
                        AbstractC4352e2.m7457b(2, 0, 390, 24, c9180u6.f38620a, 0L, c5155q9, AbstractC6079e.m10221l(c7735n3, 18));
                        AbstractC4237E3.m7395b("Loading more…", AbstractC6075a.m10201l(c7735n3, 10, 0.0f, 0.0f, 0.0f, 14), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q9, 54, 1572864, 65528);
                        c5155q9 = c5155q9;
                        c5155q9.m8536q(false);
                    } else {
                        c5155q9.m8506Y(-675392114);
                        String str4 = ((String) this.f18890p) != null ? "Retry loading more" : "Load more";
                        c5155q9.m8506Y(-1633490746);
                        C10207e c10207e = (C10207e) this.f18891q;
                        boolean m8524i3 = c5155q9.m8524i(c10207e);
                        C9181U7 c9181u7 = (C9181U7) this.f18892r;
                        boolean m8520g8 = m8524i3 | c5155q9.m8520g(c9181u7);
                        Object m8497O10 = c5155q9.m8497O();
                        if (m8520g8 || m8497O10 == C5145l.f20694a) {
                            m8497O10 = new C9804Y0(c10207e, 16, c9181u7);
                            c5155q9.m8525i0(m8497O10);
                        }
                        c5155q9.m8536q(false);
                        AbstractC9778V1.m15941c(str4, false, (InterfaceC5040a) m8497O10, null, 0, c5155q9, 48, 24);
                        c5155q9.m8536q(false);
                    }
                    c5155q9.m8536q(true);
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C4772H(Object obj, InterfaceC5042c interfaceC5042c, Object obj2, boolean z8, InterfaceC5040a interfaceC5040a, int i8) {
        this.f18887m = i8;
        this.f18890p = obj;
        this.f18891q = interfaceC5042c;
        this.f18892r = obj2;
        this.f18888n = z8;
        this.f18889o = interfaceC5040a;
    }

    public /* synthetic */ C4772H(Object obj, boolean z8, InterfaceC5122Z interfaceC5122Z, Object obj2, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f18887m = i8;
        this.f18889o = obj;
        this.f18888n = z8;
        this.f18892r = interfaceC5122Z;
        this.f18890p = obj2;
        this.f18891q = interfaceC5122Z2;
    }

    public C4772H(String str, String str2, boolean z8, InterfaceC5040a interfaceC5040a, C1471x c1471x) {
        this.f18887m = 3;
        this.f18890p = str;
        this.f18891q = str2;
        this.f18888n = z8;
        this.f18889o = interfaceC5040a;
        this.f18892r = c1471x;
    }

    public C4772H(C9181U7 c9181u7, boolean z8, List list, String str, String str2) {
        this.f18887m = 7;
        this.f18889o = c9181u7;
        this.f18888n = z8;
        this.f18890p = list;
        this.f18891q = str;
        this.f18892r = str2;
    }

    public C4772H(boolean z8, C6922j c6922j, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f18887m = 4;
        this.f18888n = z8;
        this.f18889o = c6922j;
        this.f18892r = interfaceC5122Z;
        this.f18890p = interfaceC5122Z2;
        this.f18891q = interfaceC5122Z3;
    }
}
