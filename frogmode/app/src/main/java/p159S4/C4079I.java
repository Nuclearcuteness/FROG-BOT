package p159S4;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.DiscoverOptions;
import com.anilili.data.model.MediaTag;
import com.anilili.data.model.StudioNode;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import com.frogmode.skeleton.ListeningService;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.net.UrlRequest;
import p000A.C0013n;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0194G0;
import p008B.C0217Z;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.C0269z0;
import p008B.InterfaceC0262w;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p085J7.AbstractC1965l;
import p091K4.C2294V9;
import p100L4.EnumC2795B;
import p100L4.EnumC2941u;
import p100L4.EnumC2944v;
import p109M4.C3010F;
import p109M4.C3016L;
import p109M4.C3018N;
import p117N4.C3172c;
import p121O0.AbstractC3225m;
import p125O4.C3306O;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p133P4.C3510a;
import p137Q0.C3617M;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3902j;
import p150R4.C3874d1;
import p150R4.C3974x1;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4300S2;
import p162T.AbstractC4352e2;
import p162T.AbstractC4362g2;
import p162T.AbstractC4365h0;
import p162T.AbstractC4389m;
import p162T.C4231D2;
import p162T.C4272L3;
import p162T.C4417r2;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.C4546V;
import p167T4.EnumC4526A;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p175U4.C4771G;
import p176U5.AbstractC4802a;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p193W4.C5370l1;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5927D0;
import p228a5.C5949O0;
import p228a5.C5963W;
import p239b5.AbstractC6358I;
import p241b7.C6429a;
import p244c1.AbstractC6453h;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.AbstractC7027x0;
import p264e5.C6961I0;
import p264e5.C6971Q;
import p264e5.C7026x;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7277l1;
import p273f5.AbstractC7309w0;
import p273f5.C7208I0;
import p273f5.C7267i0;
import p273f5.C7317z;
import p277g0.C7368u;
import p282g5.AbstractC7504j;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7937O3;
import p300i5.C7829D4;
import p300i5.C7854G;
import p300i5.C8103g2;
import p300i5.C8184o3;
import p320k5.AbstractC9375p0;
import p320k5.C9038E7;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9227a;
import p320k5.C9253c5;
import p320k5.C9295g7;
import p320k5.C9301h3;
import p320k5.C9321j3;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9854d2;
import p329l5.C9718O3;
import p329l5.C9804Y0;
import p329l5.C9996t;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p399u.InterfaceC11202y;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p420w4.C11778K;
import p437y4.C12201f;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p446z4.C12416L;

/* renamed from: S4.I */
/* loaded from: classes3.dex */
public final class C4079I implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14946m;

    /* renamed from: n */
    public final /* synthetic */ Object f14947n;

    /* renamed from: o */
    public final /* synthetic */ Object f14948o;

    /* renamed from: p */
    public final /* synthetic */ Object f14949p;

    public C4079I(InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, List list) {
        this.f14946m = 10;
        this.f14949p = interfaceC5042c;
        this.f14947n = interfaceC5040a;
        this.f14948o = list;
    }

    /* renamed from: f */
    private final Object m7251f(Object obj, Object obj2, Object obj3) {
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        int i8;
        String str;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3172c c3172c = (C3172c) ((InterfaceC5122Z) this.f14947n).getValue();
            c5155q.m8506Y(627641813);
            C7735n c7735n = C7735n.f31624m;
            if (c3172c == null) {
                c5155q.m8536q(false);
                C12416L c12416l = (C12416L) ((InterfaceC5122Z) this.f14949p).getValue();
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                int i9 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                C1386i c1386i4 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i4, c5155q, m589b);
                C1386i c1386i5 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n);
                C1386i c1386i6 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q, i9, c1386i6);
                }
                C1386i c1386i7 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c);
                InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 180), AbstractC1523g.m3266b(16)), C10548x.f44717e, AbstractC10513V.f44630a), 14);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                int i10 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10197h);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m587e);
                AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q, i10, c1386i6);
                }
                AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c2);
                if (c12416l == null) {
                    c5155q.m8506Y(-873084352);
                    i8 = 0;
                    c1386i2 = c1386i5;
                    c1386i3 = c1386i6;
                    c1386i = c1386i4;
                    AbstractC4352e2.m7457b(0.0f, 0, 48, 29, C10548x.f44714b, 0L, c5155q, null);
                    c5155q = c5155q;
                    c5155q.m8536q(false);
                } else {
                    c1386i = c1386i4;
                    c1386i2 = c1386i5;
                    c1386i3 = c1386i6;
                    i8 = 0;
                    c5155q.m8506Y(-872992437);
                    AbstractC6358I.m10966c(c12416l.f52403c, AbstractC6079e.f24408c, c5155q, 48);
                    c5155q.m8536q(false);
                }
                c5155q.m8536q(true);
                AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10221l(c7735n, 20));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, i8);
                int i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, layoutWeightElement);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c3);
                c5155q.m8506Y(1267042277);
                int i12 = 0;
                for (Object obj4 : AbstractC1148q.m2345h0("Scan the code with your phone, or go to simkl.com/pin.", "Enter this code there, then approve Frog Anime.")) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C5155q c5155q2 = c5155q;
                    C7735n c7735n2 = c7735n;
                    AbstractC4237E3.m7395b(i13 + ".  " + ((String) obj4), AbstractC6075a.m10201l(c7735n2, 0.0f, 0.0f, 0.0f, 4, 7), AbstractC7504j.m13028f(c5155q2), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q2, 48, 0, 65528);
                    c5155q = c5155q2;
                    c7735n = c7735n2;
                    i12 = i13;
                }
                C7735n c7735n3 = c7735n;
                c5155q.m8536q(false);
                if (c12416l == null || (str = c12416l.f52401a) == null) {
                    str = "…";
                }
                String str2 = str;
                C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                C5155q c5155q3 = c5155q;
                AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n3, 0.0f, 10, 0.0f, 0.0f, 13), AbstractC7504j.m13028f(c5155q3), 0L, C4871t.f19471r, null, 0L, null, 0L, 0, false, 0, 0, null, C3617M.m6723a(((C4272L3) c5155q.m8530l(c5115v0)).f16144e, 0L, 0L, null, null, AbstractC3488b.m6368I(3), null, null, 0, 0L, null, 16777087), c5155q3, 196656, 0, 65496);
                AbstractC4237E3.m7395b("This screen closes by itself once you approve.", AbstractC6075a.m10201l(c7735n3, 0.0f, 6, 0.0f, 0.0f, 13), AbstractC7504j.m13023a(c5155q3).f30949b, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q3.m8530l(c5115v0)).f16154o, c5155q3, 54, 0, 65528);
                c5155q3.m8536q(true);
                c5155q3.m8536q(true);
            } else {
                AbstractC4582z.m7610i(c3172c.m5556e(null), null, EnumC4526A.f17482o, c5155q, 384, 2);
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 14, 0.0f, 0.0f, 13);
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f807b, C7723b.f31608v, c5155q, 6);
                int i14 = c5155q.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10201l);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n4);
                C1386i c1386i8 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i8);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c4);
                c5155q.m8506Y(5004770);
                Object m8497O = c5155q.m8497O();
                if (m8497O == C5145l.f20694a) {
                    m8497O = new C5273I1((C5130d0) this.f14948o, 2);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC4582z.m7609h(54, 24, (InterfaceC5040a) m8497O, c5155q, AbstractC4537L.m7594l(c7735n, true), "Get a new code", false, false);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
            }
        }
        return C0900B.f3255a;
    }

    /* renamed from: g */
    private final Object m7252g(Object obj, Object obj2, Object obj3) {
        InterfaceC0267y0 interfaceC0267y0 = (InterfaceC0267y0) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC0267y0, "$this$OutlinedButton");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC0267y0) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3617M c3617m = AbstractC9820Z7.f41710i;
            C9180U6 c9180u6 = (C9180U6) this.f14947n;
            AbstractC4237E3.m7395b((String) this.f14948o, null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
            AbstractC4237E3.m7395b(((C9321j3) this.f14949p).f39270a, AbstractC6075a.m10201l(interfaceC0267y0.mo536a(C7735n.f31624m, 1.0f, true), 12, 0.0f, 0.0f, 0.0f, 14), c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1575984, 55288);
        }
        return C0900B.f3255a;
    }

    /* renamed from: h */
    private final Object m7253h(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int m8389f = ((C5130d0) this.f14949p).m8389f();
            List list = (List) this.f14947n;
            Object obj4 = list.get(AbstractC3487a.m6302F(m8389f, AbstractC1148q.m2343f0(list)));
            AbstractC5444k.m9027g(obj4, "get(...)");
            C4662M c4662m = (C4662M) obj4;
            c5155q.m8506Y(5004770);
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14948o;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C7829D4(28, interfaceC5122Z);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6453h.m11086f(c4662m, (InterfaceC5040a) m8497O, c5155q, 0);
        }
        return C0900B.f3255a;
    }

    /* renamed from: j */
    private final Object m7254j(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-1633490746);
            C9181U7 c9181u7 = (C9181U7) this.f14948o;
            boolean m8520g = c5155q.m8520g(c9181u7);
            C9132P2 c9132p2 = (C9132P2) this.f14949p;
            boolean m8520g2 = m8520g | c5155q.m8520g(c9132p2);
            Object m8497O = c5155q.m8497O();
            if (m8520g2 || m8497O == C5145l.f20694a) {
                m8497O = new C9996t(c9181u7, c9132p2, 3);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6463r.m11192l((C9203X2) this.f14947n, (InterfaceC5040a) m8497O, c5155q, 0);
        }
        return C0900B.f3255a;
    }

    /* renamed from: k */
    private final Object m7255k(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0253r0 m10190a = AbstractC6075a.m10190a(2, 20);
            C0230g m577h = AbstractC0240l.m577h(8);
            c5155q.m8506Y(-1746271574);
            EnumC2941u enumC2941u = (EnumC2941u) this.f14947n;
            boolean m8516e = c5155q.m8516e(enumC2941u.ordinal());
            C4148g c4148g = (C4148g) this.f14948o;
            boolean m8524i = m8516e | c5155q.m8524i(c4148g);
            C4077H0 c4077h0 = (C4077H0) this.f14949p;
            boolean m8524i2 = m8524i | c5155q.m8524i(c4077h0);
            Object m8497O = c5155q.m8497O();
            if (m8524i2 || m8497O == C5145l.f20694a) {
                m8497O = new C7267i0(enumC2941u, c4148g, c4077h0, 25);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(null, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
        }
        return C0900B.f3255a;
    }

    /* renamed from: m */
    private final Object m7256m(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14948o;
            String str = (String) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1633490746);
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f14947n;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C3874d1(interfaceC5122Z2, interfaceC5122Z, 23);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6513v.m11413h(str, (InterfaceC5042c) m8497O, ((List) this.f14949p).size(), "chapter", c5155q, 3072, 0);
        }
        return C0900B.f3255a;
    }

    /* renamed from: n */
    private final Object m7257n(Object obj, Object obj2, Object obj3) {
        boolean z8;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = 16;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), f8, 0.0f, 2);
            float f9 = 8;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f9), C7723b.f31608v, c5155q, 6);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(5004770);
            C5130d0 c5130d0 = (C5130d0) this.f14947n;
            boolean m8520g = c5155q.m8520g(c5130d0);
            Object m8497O = c5155q.m8497O();
            Object obj4 = C5145l.f20694a;
            if (m8520g || m8497O == obj4) {
                m8497O = new C5273I1(c5130d0, 17);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Earlier", false, (InterfaceC5040a) m8497O, null, 0, c5155q, 54, 24);
            C9181U7 c9181u7 = (C9181U7) this.f14948o;
            boolean z9 = c9181u7.f38633B.m8389f() == 0;
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(c5130d0) | c5155q.m8520g(c9181u7);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj4) {
                m8497O2 = new C9804Y0(c9181u7, 9, c5130d0);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Today", z9, (InterfaceC5040a) m8497O2, null, 0, c5155q, 6, 24);
            c5155q.m8506Y(5004770);
            boolean m8520g3 = c5155q.m8520g(c5130d0);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g3 || m8497O3 == obj4) {
                m8497O3 = new C5273I1(c5130d0, 18);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Later", false, (InterfaceC5040a) m8497O3, null, 0, c5155q, 54, 24);
            c5155q.m8536q(true);
            C0253r0 m10190a = AbstractC6075a.m10190a(2, f8);
            C0230g m577h = AbstractC0240l.m577h(f9);
            c5155q.m8506Y(-1746271574);
            boolean m8520g4 = c5155q.m8520g(c5130d0) | c5155q.m8520g(c9181u7);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g4 || m8497O4 == obj4) {
                z8 = false;
                Object c7267i0 = new C7267i0(c5130d0, c9181u7, (InterfaceC5122Z) this.f14949p, false, 27);
                c5155q.m8525i0(c7267i0);
                m8497O4 = c7267i0;
            } else {
                z8 = false;
            }
            c5155q.m8536q(z8);
            AbstractC12295c.m19527d(null, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O4, c5155q, 24960, 235);
        }
        return C0900B.f3255a;
    }

    /* renamed from: o */
    private final Object m7258o(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            String m16467u = AbstractC10303E.m16467u(((List) this.f14947n).size(), "Episodes · ");
            C3617M c3617m = AbstractC9820Z7.f41705d;
            long j8 = ((C9180U6) this.f14948o).f38630k;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(m16467u, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65528);
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14949p;
            String str = ((EnumC2941u) interfaceC5122Z.getValue()) == EnumC2941u.f10624p ? "Newest" : "Oldest";
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(interfaceC5122Z);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C9718O3(15, interfaceC5122Z);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c(str, false, (InterfaceC5040a) m8497O, null, 0, c5155q, 48, 24);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }

    /* renamed from: p */
    private final Object m7259p(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C6928a c6928a = AbstractC9854d2.f41946a;
            c5155q.m8506Y(-1633490746);
            final C4662M c4662m = (C4662M) this.f14947n;
            boolean m8524i = c5155q.m8524i(c4662m);
            Object m8497O = c5155q.m8497O();
            Object obj4 = C5145l.f20694a;
            final InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14949p;
            if (m8524i || m8497O == obj4) {
                final int i8 = 0;
                m8497O = new InterfaceC5040a() { // from class: l5.e6
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        C0900B c0900b = C0900B.f3255a;
                        InterfaceC5122Z interfaceC5122Z2 = interfaceC5122Z;
                        C4662M c4662m2 = c4662m;
                        switch (i8) {
                            case 0:
                                C9301h3 c9301h3 = ListeningService.f26594y;
                                C9301h3.m15452a(c4662m2, true);
                                interfaceC5122Z2.setValue(Boolean.FALSE);
                                break;
                            default:
                                C9301h3 c9301h32 = ListeningService.f26594y;
                                C9301h3.m15452a(c4662m2, false);
                                interfaceC5122Z2.setValue(Boolean.FALSE);
                                break;
                        }
                        return c0900b;
                    }
                };
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4389m.m7495b(c6928a, (InterfaceC5040a) m8497O, null, null, null, false, null, null, c5155q, 6, 508);
            C6928a c6928a2 = AbstractC9854d2.f41947b;
            c5155q.m8506Y(-1633490746);
            boolean m8524i2 = c5155q.m8524i(c4662m);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == obj4) {
                final int i9 = 1;
                m8497O2 = new InterfaceC5040a() { // from class: l5.e6
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        C0900B c0900b = C0900B.f3255a;
                        InterfaceC5122Z interfaceC5122Z2 = interfaceC5122Z;
                        C4662M c4662m2 = c4662m;
                        switch (i9) {
                            case 0:
                                C9301h3 c9301h3 = ListeningService.f26594y;
                                C9301h3.m15452a(c4662m2, true);
                                interfaceC5122Z2.setValue(Boolean.FALSE);
                                break;
                            default:
                                C9301h3 c9301h32 = ListeningService.f26594y;
                                C9301h3.m15452a(c4662m2, false);
                                interfaceC5122Z2.setValue(Boolean.FALSE);
                                break;
                        }
                        return c0900b;
                    }
                };
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC4389m.m7495b(c6928a2, (InterfaceC5040a) m8497O2, null, null, null, false, null, null, c5155q, 6, 508);
            C6928a c6928a3 = AbstractC9854d2.f41948c;
            c5155q.m8506Y(-1633490746);
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f14948o;
            boolean m8520g = c5155q.m8520g(interfaceC5040a);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj4) {
                m8497O3 = new C4771G(interfaceC5040a, interfaceC5122Z, 11);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC4389m.m7495b(c6928a3, (InterfaceC5040a) m8497O3, null, null, null, false, null, null, c5155q, 6, 508);
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x009f, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r6) != false) goto L21;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m7260q(Object obj, Object obj2, Object obj3) {
        String str;
        C5155q c5155q;
        boolean z8;
        C5155q c5155q2 = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            float f8 = 20;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), f8, 0.0f, 2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i8 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10199j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14948o;
            C9253c5 c9253c5 = (C9253c5) interfaceC5122Z.getValue();
            C9038E7 c9038e7 = (C9038E7) this.f14947n;
            if (c9253c5 != null) {
                str = c9253c5.f39006c;
            }
            str = c9038e7.f37819c;
            AbstractC6513v.m11421p(str, c9038e7.f37818b, AbstractC6079e.m10222m(c7735n, 130, 170), c5155q2, 384);
            C9253c5 c9253c52 = (C9253c5) interfaceC5122Z.getValue();
            c5155q2.m8506Y(1774917072);
            if (c9253c52 == null) {
                c5155q = c5155q2;
                z8 = true;
            } else {
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f8, 0.0f, 0.0f, 0.0f, 14);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(10), C7723b.f31611y, c5155q2, 6);
                int i9 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                C3617M c3617m = AbstractC9820Z7.f41710i;
                C9180U6 c9180u6 = (C9180U6) this.f14949p;
                AbstractC4237E3.m7395b("FILM + TV", null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 6, 1572864, 65530);
                String m511l = AbstractC0203L.m511l(c9253c52.f39007d.size(), " movies");
                C3617M c3617m2 = AbstractC9820Z7.f41707f;
                AbstractC4237E3.m7395b(m511l, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q2, 0, 1572864, 65530);
                AbstractC4237E3.m7395b(AbstractC0203L.m511l(c9253c52.f39008e.size(), " TV shows"), null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q2, 0, 1572864, 65530);
                c5155q = c5155q2;
                z8 = true;
                c5155q.m8536q(true);
            }
            c5155q.m8536q(false);
            c5155q.m8536q(z8);
        }
        return C0900B.f3255a;
    }

    /* renamed from: r */
    private final Object m7261r(Object obj, Object obj2, Object obj3) {
        boolean z8;
        C1388j c1388j;
        C1386i c1386i;
        String m2306R0;
        float f8;
        C7735n c7735n;
        EnumC9062H4 enumC9062H4;
        String str;
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
        C7735n c7735n2 = C7735n.f31624m;
        FillElement fillElement = AbstractC6079e.f24408c;
        WeakHashMap weakHashMap = C0194G0.f664w;
        InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q).f675k);
        InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31606t, false);
        int i8 = c5155q.f20740P;
        InterfaceC5142j0 m8533n = c5155q.m8533n();
        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m493a);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
            c5155q.m8532m(c1388j2);
        } else {
            c5155q.m8531l0();
        }
        C1386i c1386i2 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
        C1386i c1386i3 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n);
        C1386i c1386i4 = C1390k.f4896g;
        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
            AbstractC10303E.m16437A(i8, c5155q, i8, c1386i4);
        }
        C1386i c1386i5 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c);
        c5155q.m8506Y(1434707987);
        C9132P2 c9132p2 = (C9132P2) this.f14947n;
        if (c9132p2 != null) {
            float f9 = 12;
            C9180U6 c9180u6 = (C9180U6) this.f14948o;
            InterfaceC7738q m15964z = AbstractC9778V1.m15964z(AbstractC6079e.m10214e(AbstractC6079e.m10227r(AbstractC6075a.m10197h(c7735n2, f9), 0.0f, 560, 1), 1.0f), c9180u6, 18, C10548x.m17061c(0.98f, c9180u6.f38627h), c9180u6.f38620a, false, true, 176);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj4 = C5145l.f20694a;
            if (m8497O == obj4) {
                m8497O = AbstractC10303E.m16463q(c5155q);
            }
            C0013n c0013n = (C0013n) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj4) {
                m507h = new C2294V9(24);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10178d(m15964z, c0013n, null, false, null, null, (InterfaceC5040a) m507h, 28), 16);
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10197h);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c2);
            C9181U7 c9181u7 = (C9181U7) this.f14949p;
            EnumC9062H4 enumC9062H42 = c9181u7.f38639a;
            String concat = "QUICK LOOK  //  MODE ".concat(enumC9062H42.m15198a());
            C3617M c3617m = AbstractC9820Z7.f41710i;
            AbstractC4237E3.m7395b(concat, null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, C3617M.m6723a(c3617m, 0L, AbstractC3488b.m6368I(11), null, null, 0L, null, null, 0, 0L, null, 16777213), c5155q, 0, 0, 65530);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n2, f9));
            C0222c c0222c2 = AbstractC0240l.f806a;
            C7729h c7729h = C7723b.f31608v;
            C0265x0 m589b = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q, 0);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, c7735n2);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c1388j = c1388j2;
                c5155q.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
            C0269z0 c0269z0 = C0269z0.f889a;
            AbstractC9778V1.m15944f(c9132p2, 108, 168, true, c5155q, 3504, 0);
            float f10 = 14;
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10225p(c7735n2, f10));
            InterfaceC7738q mo536a = c0269z0.mo536a(c7735n2, 1.0f, true);
            C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, mo536a);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a2);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c4);
            EnumC9062H4 enumC9062H43 = EnumC9062H4.f37942w;
            String str2 = c9132p2.f38354e;
            C1388j c1388j3 = c1388j;
            C1386i c1386i6 = c1386i;
            AbstractC4237E3.m7395b((enumC9062H42 == enumC9062H43 && AbstractC5444k.m9023c(str2, "MODEL_POST")) ? AbstractC9375p0.m15591b(c9132p2) : c9132p2.f38352c, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, C3617M.m6723a(AbstractC9820Z7.f41703b, 0L, AbstractC3488b.m6368I(26), null, null, 0L, null, null, 0, AbstractC3488b.m6368I(30), null, 16646141), c5155q, 0, 3120, 55290);
            int ordinal = enumC9062H42.ordinal();
            int i12 = c9132p2.f38355f;
            if (ordinal != 2) {
                int i13 = c9132p2.f38357h;
                if (ordinal == 3) {
                    Integer valueOf = Integer.valueOf(i12);
                    if (i12 <= 0) {
                        valueOf = null;
                    }
                    m2306R0 = AbstractC5147m.m8442m(AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str2, valueOf != null ? valueOf.toString() : null}), "  ·  ", null, null, 0, null, null, 62), i13 > 1 ? AbstractC0203L.m513n("  ·  ", i13, " episodes") : "");
                } else if (ordinal == 4) {
                    String str3 = (String) AbstractC1147p.m2302N0(1, c9132p2.f38364o);
                    m2306R0 = AbstractC0203L.m515p(AbstractC0203L.m518s(str2, "  ·  "), c9132p2.f38353d, "  ·  ", str3 != null ? str3 : "");
                } else if (ordinal != 5) {
                    Integer valueOf2 = Integer.valueOf(i12);
                    if (i12 <= 0) {
                        valueOf2 = null;
                    }
                    m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str2, valueOf2 != null ? valueOf2.toString() : null, AbstractC0203L.m511l(i13, " entries")}), "  ·  ", null, null, 0, null, null, 62);
                } else if (AbstractC5444k.m9023c(str2, "MODEL_POST")) {
                    String m15593d = AbstractC9375p0.m15593d(c9132p2);
                    Locale locale = Locale.ROOT;
                    String upperCase = m15593d.toUpperCase(locale);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    C9227a m15592c = AbstractC9375p0.m15592c(c9132p2);
                    String m15595f = m15592c != null ? AbstractC9375p0.m15595f(m15592c.f38887a) : null;
                    String upperCase2 = (m15595f != null ? m15595f : "").toUpperCase(locale);
                    AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
                    m2306R0 = upperCase + "  ·  " + upperCase2;
                } else {
                    String m11940I = AbstractC6689e.m11940I(str2);
                    Integer valueOf3 = Integer.valueOf(i12);
                    if (i12 <= 0) {
                        valueOf3 = null;
                    }
                    m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m11940I, valueOf3 != null ? valueOf3.toString() : null}), "  ·  ", null, null, 0, null, null, 62);
                }
            } else {
                Integer valueOf4 = Integer.valueOf(i12);
                if (i12 <= 0) {
                    valueOf4 = null;
                }
                m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str2, valueOf4 != null ? valueOf4.toString() : null}), "  ·  ", null, null, 0, null, null, 62);
            }
            String str4 = m2306R0;
            String str5 = null;
            AbstractC4237E3.m7395b(str4, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q, 0, 1572864, 65530);
            C5155q c5155q2 = c5155q;
            float f11 = 8;
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n2, f11));
            if (enumC9062H42 == EnumC9062H4.f37941v) {
                c5155q2.m8506Y(-910755081);
                enumC9062H4 = enumC9062H42;
                f8 = f11;
                c7735n = c7735n2;
                AbstractC4237E3.m7395b("● LIVE NOW", null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 6, 1572864, 65530);
                c5155q2 = c5155q2;
                c5155q2.m8536q(false);
            } else {
                f8 = f11;
                c7735n = c7735n2;
                enumC9062H4 = enumC9062H42;
                c5155q2.m8506Y(-910639916);
                AbstractC9778V1.m15950l(c9132p2.f38356g, 6, c5155q2, null);
                c5155q2.m8536q(false);
            }
            C7735n c7735n3 = c7735n;
            float f12 = f8;
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n3, f12));
            String str6 = c9132p2.f38363n;
            if (!AbstractC7049p.m12354c1(str6)) {
                str5 = str6;
            }
            if (str5 == null) {
                str5 = "Open details for source, season and episode information.";
            }
            C5155q c5155q3 = c5155q2;
            AbstractC4237E3.m7395b(str5, null, C10548x.m17061c(0.8f, c9180u6.f38630k), 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, C3617M.m6723a(AbstractC9820Z7.f41708g, 0L, AbstractC3488b.m6368I(13), null, null, 0L, null, null, 0, AbstractC3488b.m6368I(18), null, 16646141), c5155q3, 0, 3120, 55290);
            c5155q = c5155q3;
            c5155q.m8536q(true);
            c5155q.m8536q(true);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n3, f10));
            C9071I4 c9071i4 = c9181u7.f38641c;
            C7368u c7368u = c9071i4.f37998f;
            int i14 = c9132p2.f38350a;
            C9295g7 c9295g7 = (C9295g7) c7368u.get(Integer.valueOf(i14));
            boolean m15208g = c9071i4.m15208g(i14);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f12), c7729h, c5155q, 6);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q, c7735n3);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j3);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m589b2);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n5);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i6);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c5);
            if (c9295g7 == null) {
                str = "Start";
            } else {
                int ordinal2 = enumC9062H4.ordinal();
                if (ordinal2 != 2) {
                    int i16 = c9295g7.f39192a;
                    if (ordinal2 != 3) {
                        str = ordinal2 != 4 ? AbstractC10303E.m16467u(i16, "Continue ") : "Watch Live";
                    } else {
                        C9443w5 c9443w5 = C9443w5.f39873a;
                        C0911j m15665g = C9443w5.m15665g(i16);
                        str = AbstractC0203L.m509j(((Number) m15665g.f3268m).intValue(), ((Number) m15665g.f3269n).intValue(), "S", " E");
                    }
                } else {
                    str = "Continue";
                }
            }
            C11428g m6312Q = AbstractC3487a.m6312Q();
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9295g7) | c5155q.m8520g(c9132p2);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj4) {
                m8497O2 = new C7854G(c9181u7, c9295g7, c9132p2, 17);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15952n(str, m6312Q, (InterfaceC5040a) m8497O2, c0269z0.mo536a(c7735n3, 1.0f, true), false, false, c5155q, 0, 48);
            String str7 = m15208g ? "Saved" : "Save";
            C11428g m4121q = m15208g ? AbstractC1965l.m4121q() : AbstractC5427e.m8933q();
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj4) {
                m8497O3 = new C9996t(c9181u7, c9132p2, 6);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15952n(str7, m4121q, (InterfaceC5040a) m8497O3, null, false, false, c5155q, 24576, 40);
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g3 || m8497O4 == obj4) {
                m8497O4 = new C9996t(c9181u7, c9132p2, 7);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15952n("Details", null, (InterfaceC5040a) m8497O4, null, false, false, c5155q, 24630, 40);
            z8 = true;
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        } else {
            z8 = true;
        }
        c5155q.m8536q(false);
        c5155q.m8536q(z8);
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:316:0x0b3d  */
    /* JADX WARN: Type inference failed for: r6v5, types: [V6.a, W6.i] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object obj4;
        String str;
        int i8;
        C7735n c7735n = C7735n.f31624m;
        int i9 = 2;
        Object obj5 = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        Object obj6 = this.f14948o;
        Object obj7 = this.f14949p;
        Object obj8 = this.f14947n;
        switch (this.f14946m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C4148g c4148g = (C4148g) obj6;
                    AbstractC4167m0.m7363t((ArrayList) obj8, c4148g.m7333b(), c4148g.f15387h, (InterfaceC5042c) obj7, c5155q, 0);
                }
                return c0900b;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj7;
                    boolean m8520g = c5155q2.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q2.m8497O();
                    Object obj9 = m8497O;
                    if (m8520g || m8497O == obj5) {
                        C3010F c3010f = new C3010F(9, interfaceC5122Z);
                        c5155q2.m8525i0(c3010f);
                        obj9 = c3010f;
                    }
                    c5155q2.m8536q(false);
                    AbstractC4167m0.m7359p((ArrayList) obj8, (EnumC4098O0) obj6, (InterfaceC5042c) obj9, c5155q2, 0);
                }
                return c0900b;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    EnumC4122W1 enumC4122W1 = (EnumC4122W1) obj8;
                    AbstractC4167m0.m7351h(enumC4122W1 != null ? enumC4122W1.f15230m : "Release order", String.valueOf(((List) obj6).size()), (C6928a) obj7, c5155q3, 0);
                }
                return c0900b;
            case 3:
                InterfaceC0262w interfaceC0262w = (InterfaceC0262w) obj;
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC0262w, "$this$TvPosterCard");
                if ((intValue4 & 6) == 0) {
                    intValue4 |= c5155q4.m8520g(interfaceC0262w) ? 4 : 2;
                }
                if ((intValue4 & 19) == 18 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C5949O0 c5949o0 = (C5949O0) obj8;
                    AbstractC7585p.m13184c(c5949o0.f23537c, c5949o0.f23536b, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q4, 1573248, 4024);
                    Integer num = c5949o0.f23543i;
                    Set set = (Set) obj6;
                    if (num == null || set.contains(EnumC2795B.f9863t)) {
                        num = null;
                    }
                    c5155q4.m8506Y(421815783);
                    if (num == null) {
                        z8 = false;
                    } else {
                        int intValue5 = num.intValue();
                        Object obj10 = c5949o0.f23544j;
                        if (obj10 == null) {
                            obj10 = "?";
                        }
                        z8 = false;
                        AbstractC3780G1.m7033m(intValue5 + "/" + obj10, AbstractC6075a.m10197h(interfaceC0262w.mo590a(c7735n, C7723b.f31601o), 7), c5155q4, 0);
                    }
                    c5155q4.m8536q(z8);
                    float f8 = 7;
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(interfaceC0262w.mo590a(c7735n, C7723b.f31605s), f8);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(3), C7723b.f31611y, c5155q4, 6);
                    int i10 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n = c5155q4.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q4, i10, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                    Integer num2 = (Integer) obj7;
                    if (num2 == null || set.contains(EnumC2795B.f9862s)) {
                        num2 = null;
                    }
                    c5155q4.m8506Y(1546530518);
                    if (num2 == null) {
                        z9 = false;
                    } else {
                        z9 = false;
                        AbstractC3902j.m7093e(num2.intValue(), null, c5155q4, 0);
                    }
                    c5155q4.m8536q(z9);
                    c5155q4.m8506Y(1546532006);
                    if (!set.contains(EnumC2795B.f9861r)) {
                        C12201f c12201f = C12201f.f51503a;
                        if (C12201f.m19383c(c5949o0.f23535a)) {
                            z10 = false;
                            z11 = true;
                            AbstractC3902j.m7092d(0, 1, c5155q4, null);
                            c5155q4.m8536q(z10);
                            c5155q4.m8536q(z11);
                            if (!set.contains(EnumC2795B.f9860q)) {
                                InterfaceC7738q m10197h2 = AbstractC6075a.m10197h(interfaceC0262w.mo590a(c7735n, C7723b.f31607u), f8);
                                Double d8 = c5949o0.f23541g;
                                if (d8 != null) {
                                    c5155q4.m8506Y(421847401);
                                    AbstractC5927D0.m9799F(d8.doubleValue(), m10197h2, c5155q4, 0);
                                    c5155q4.m8536q(false);
                                } else {
                                    Integer num3 = c5949o0.f23542h;
                                    if (num3 == null || num3.intValue() <= 0) {
                                        c5155q4.m8506Y(192536030);
                                        c5155q4.m8536q(false);
                                    } else {
                                        c5155q4.m8506Y(421851051);
                                        AbstractC3902j.m7095g(num3.intValue(), 0, c5155q4, m10197h2);
                                        c5155q4.m8536q(false);
                                    }
                                }
                            }
                        }
                    }
                    z10 = false;
                    z11 = true;
                    c5155q4.m8536q(z10);
                    c5155q4.m8536q(z11);
                    if (!set.contains(EnumC2795B.f9860q)) {
                    }
                }
                return c0900b;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    c5155q5.m8506Y(1849434622);
                    Object m8497O2 = c5155q5.m8497O();
                    if (m8497O2 == obj5) {
                        m8497O2 = new C5963W(5);
                        c5155q5.m8525i0(m8497O2);
                    }
                    c5155q5.m8536q(false);
                    AbstractC5927D0.m9814d((List) obj8, (InterfaceC5042c) m8497O2, null, AbstractC6929b.m12224b(-996210595, new C3016L((InterfaceC5042c) obj7, (AbstractC5442i) obj6), c5155q5), c5155q5, 3120);
                }
                return c0900b;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0217Z) obj, "$this$FlowRow");
                if ((intValue7 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C5155q c5155q7 = c5155q6;
                    for (String str2 : ((DiscoverOptions) obj8).getGenres()) {
                        DiscoverFilters discoverFilters = (DiscoverFilters) obj6;
                        boolean contains = discoverFilters.getGenres().contains(str2);
                        boolean contains2 = discoverFilters.getExcludedGenres().contains(str2);
                        c5155q7.m8506Y(-1633490746);
                        C6961I0 c6961i0 = (C6961I0) obj7;
                        boolean m8524i = c5155q7.m8524i(c6961i0) | c5155q7.m8520g(str2);
                        Object m8497O3 = c5155q7.m8497O();
                        if (m8524i || m8497O3 == obj5) {
                            m8497O3 = new C7026x(c6961i0, str2, 4);
                            c5155q7.m8525i0(m8497O3);
                        }
                        c5155q7.m8536q(false);
                        C5155q c5155q8 = c5155q7;
                        AbstractC7027x0.m12304o(0, (InterfaceC5040a) m8497O3, c5155q8, str2, contains, contains2);
                        c5155q7 = c5155q8;
                    }
                }
                return c0900b;
            case 6:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0217Z) obj, "$this$FlowRow");
                if ((intValue8 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    C5155q c5155q10 = c5155q9;
                    for (MediaTag mediaTag : (List) obj8) {
                        String name = mediaTag.getName();
                        DiscoverFilters discoverFilters2 = (DiscoverFilters) obj6;
                        boolean contains3 = discoverFilters2.getTags().contains(mediaTag.getName());
                        boolean contains4 = discoverFilters2.getExcludedTags().contains(mediaTag.getName());
                        c5155q10.m8506Y(-1633490746);
                        C6961I0 c6961i02 = (C6961I0) obj7;
                        boolean m8524i2 = c5155q10.m8524i(c6961i02) | c5155q10.m8520g(mediaTag);
                        Object m8497O4 = c5155q10.m8497O();
                        if (m8524i2 || m8497O4 == obj5) {
                            z12 = false;
                            m8497O4 = new C6971Q(c6961i02, false ? 1 : 0, mediaTag);
                            c5155q10.m8525i0(m8497O4);
                        } else {
                            z12 = false;
                        }
                        c5155q10.m8536q(z12);
                        C5155q c5155q11 = c5155q10;
                        AbstractC7027x0.m12304o(0, (InterfaceC5040a) m8497O4, c5155q11, name, contains3, contains4);
                        c5155q10 = c5155q11;
                    }
                }
                return c0900b;
            case 7:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0217Z) obj, "$this$FlowRow");
                if ((intValue9 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    float f9 = AbstractC7027x0.f28337a;
                    for (StudioNode studioNode : (List) ((InterfaceC5122Z) obj8).getValue()) {
                        String name2 = studioNode.getName();
                        if (name2 != null) {
                            C3693q m6858c = AbstractC3692p.m6858c(c5155q12);
                            C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(c5155q12));
                            Integer studioId = ((DiscoverFilters) obj6).getStudioId();
                            boolean z13 = studioId != null && studioId.intValue() == studioNode.getId();
                            C5155q c5155q13 = c5155q12;
                            InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q13, 6, 4);
                            c5155q13.m8506Y(-1633490746);
                            C6961I0 c6961i03 = (C6961I0) obj7;
                            boolean m8524i3 = c5155q13.m8524i(c6961i03) | c5155q13.m8520g(studioNode);
                            Object m8497O5 = c5155q13.m8497O();
                            if (m8524i3 || m8497O5 == obj5) {
                                m8497O5 = new C6971Q(c6961i03, 1, studioNode);
                                c5155q13.m8525i0(m8497O5);
                            }
                            c5155q13.m8536q(false);
                            c5155q12 = c5155q13;
                            AbstractC4365h0.m7478c(z13, (InterfaceC5040a) m8497O5, AbstractC6929b.m12224b(753907426, new C3018N(name2, 8), c5155q13), m6856a, false, null, null, null, m6863e, null, null, c5155q12, 384, 3824);
                        }
                    }
                }
                return c0900b;
            case 8:
                C5155q c5155q14 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                C7735n c7735n2 = C7735n.f31624m;
                float f10 = 8;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, 0.0f, f10, 0.0f, 0.0f, 13);
                C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q14, 0);
                int i11 = c5155q14.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q14.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q14, m10201l);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q14.m8513c0();
                if (c5155q14.f20739O) {
                    c5155q14.m8532m(c1388j2);
                } else {
                    c5155q14.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q14, m591a2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q14, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q14.f20739O || !AbstractC5444k.m9023c(c5155q14.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q14, i11, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q14, m13360c2);
                AbstractC7027x0.m12308s("Recent searches", c5155q14, 6);
                InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6079e.m10214e(c7735n2, 1.0f));
                C0230g m577h = AbstractC0240l.m577h(f10);
                float f11 = 6;
                C0253r0 c0253r0 = new C0253r0(f11, f11, f11, f11);
                c5155q14.m8506Y(-1746271574);
                List list = (List) obj8;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj7;
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj6;
                boolean m8524i4 = c5155q14.m8524i(list) | c5155q14.m8520g(interfaceC5042c) | c5155q14.m8520g(interfaceC5042c2);
                Object m8497O6 = c5155q14.m8497O();
                if (m8524i4 || m8497O6 == obj5) {
                    m8497O6 = new C3510a(list, interfaceC5042c, interfaceC5042c2, false, 23);
                    c5155q14.m8525i0(m8497O6);
                }
                c5155q14.m8536q(false);
                AbstractC12295c.m19527d(m10182a, null, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O6, c5155q14, 24966, 234);
                c5155q14.m8536q(true);
                return c0900b;
            case 9:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue10 & 17) == 16 && c5155q15.m8487E()) {
                    c5155q15.m8500S();
                } else {
                    String str3 = !((Set) obj6).isEmpty() ? "Show all" : null;
                    c5155q15.m8506Y(5004770);
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj7;
                    boolean m8520g2 = c5155q15.m8520g(interfaceC5042c3);
                    Object m8497O7 = c5155q15.m8497O();
                    Object obj11 = m8497O7;
                    if (m8520g2 || m8497O7 == obj5) {
                        C3974x1 c3974x1 = new C3974x1(interfaceC5042c3, 18);
                        c5155q15.m8525i0(c3974x1);
                        obj11 = c3974x1;
                    }
                    c5155q15.m8536q(false);
                    AbstractC4582z.m7606e(null, null, null, "Done", (InterfaceC5040a) obj8, false, str3, (InterfaceC5040a) obj11, c5155q15, 3072, 39);
                }
                return c0900b;
            case 10:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue11 & 17) == 16 && c5155q16.m8487E()) {
                    c5155q16.m8500S();
                } else {
                    String str4 = !((List) obj6).isEmpty() ? "Clear" : null;
                    c5155q16.m8506Y(5004770);
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) obj7;
                    boolean m8520g3 = c5155q16.m8520g(interfaceC5042c4);
                    Object m8497O8 = c5155q16.m8497O();
                    Object obj12 = m8497O8;
                    if (m8520g3 || m8497O8 == obj5) {
                        C3974x1 c3974x12 = new C3974x1(interfaceC5042c4, 19);
                        c5155q16.m8525i0(c3974x12);
                        obj12 = c3974x12;
                    }
                    c5155q16.m8536q(false);
                    AbstractC4582z.m7606e(null, str4, (InterfaceC5040a) obj12, "Done", (InterfaceC5040a) obj8, false, null, null, c5155q16, 3072, 225);
                }
                return c0900b;
            case 11:
                C5155q c5155q17 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue12 & 17) == 16 && c5155q17.m8487E()) {
                    c5155q17.m8500S();
                } else {
                    AbstractC4537L.m7584b(6, 2, c5155q17, null, "With none picked, the built-in order is used.");
                    for (String str5 : (List) obj8) {
                        List list2 = (List) obj6;
                        int indexOf = list2.indexOf(str5);
                        boolean z14 = indexOf >= 0;
                        boolean z15 = list2.size() >= 3;
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        String m19477e = C12263z1.m19477e(str5);
                        String m16467u = z14 ? AbstractC10303E.m16467u(indexOf + 1, "#") : null;
                        boolean z16 = z14 || !z15;
                        boolean z17 = indexOf == 0;
                        c5155q17.m8506Y(-1224400529);
                        InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) obj7;
                        boolean m8520g4 = c5155q17.m8520g(interfaceC5042c5) | c5155q17.m8522h(z14) | c5155q17.m8524i(list2) | c5155q17.m8520g(str5);
                        Object m8497O9 = c5155q17.m8497O();
                        if (m8520g4 || m8497O9 == obj5) {
                            m8497O9 = new C4546V(interfaceC5042c5, z14, list2, str5);
                            c5155q17.m8525i0(m8497O9);
                        }
                        c5155q17.m8536q(false);
                        AbstractC4537L.m7583a(m19477e, z14, (InterfaceC5040a) m8497O9, null, null, m16467u, z16, z17, null, c5155q17, 0, 664);
                    }
                }
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q18 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightChoicePicker");
                if ((intValue13 & 17) == 16 && c5155q18.m8487E()) {
                    c5155q18.m8500S();
                } else {
                    C3306O c3306o = C3306O.f11891a;
                    try {
                        AbstractC5444k.m9027g(((Context) obj8).getPackageManager().queryIntentActivities(new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), 0), "queryIntentActivities(...)");
                        obj4 = Boolean.valueOf(!r0.isEmpty());
                    } catch (Throwable th) {
                        obj4 = AbstractC4759u.m7903z(th);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z18 = obj4 instanceof C0913l;
                    Object obj13 = obj4;
                    if (z18) {
                        obj13 = bool;
                    }
                    if (((Boolean) obj13).booleanValue()) {
                        c5155q18.m8506Y(-1633490746);
                        C6922j c6922j = (C6922j) obj6;
                        boolean m8524i5 = c5155q18.m8524i(c6922j);
                        Object m8497O10 = c5155q18.m8497O();
                        if (m8524i5 || m8497O10 == obj5) {
                            m8497O10 = new C6971Q((InterfaceC5040a) obj7, 9, c6922j);
                            c5155q18.m8525i0(m8497O10);
                        }
                        c5155q18.m8536q(false);
                        AbstractC4537L.m7583a("Choose a folder…", false, (InterfaceC5040a) m8497O10, null, "Any folder, including a USB drive", null, false, false, null, c5155q18, 24630, 1000);
                    }
                }
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q19 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue14 & 17) == 16 && c5155q19.m8487E()) {
                    c5155q19.m8500S();
                } else {
                    List list3 = AbstractC7277l1.f29576a;
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj6;
                    if (AbstractC7309w0.f30013a[((EnumC2944v) interfaceC5122Z2.getValue()).ordinal()] == 1) {
                        String str6 = ((EnumC2944v) interfaceC5122Z2.getValue()).f10639n;
                        String lowerCase = ((C3679c) obj8).f13359a.name().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        str = str6 + " · " + lowerCase;
                    } else {
                        str = ((EnumC2944v) interfaceC5122Z2.getValue()).f10639n;
                    }
                    String str7 = str;
                    c5155q19.m8506Y(5004770);
                    Object m8497O11 = c5155q19.m8497O();
                    if (m8497O11 == obj5) {
                        m8497O11 = new C7317z((C5136g0) obj7, 14);
                        c5155q19.m8525i0(m8497O11);
                    }
                    c5155q19.m8536q(false);
                    AbstractC4554b0.m7596b("Layout", null, "Use the TV layout on a box that reports itself as a tablet", str7, (InterfaceC5040a) m8497O11, false, false, false, false, null, null, null, c5155q19, 24966, 0, 8162);
                }
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q20 = (C5155q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue15 & 17) == 16 && c5155q20.m8487E()) {
                    c5155q20.m8500S();
                } else {
                    List list4 = AbstractC7277l1.f29576a;
                    boolean booleanValue = ((Boolean) ((InterfaceC5122Z) obj7).getValue()).booleanValue();
                    c5155q20.m8506Y(-1633490746);
                    Context context = (Context) obj8;
                    C6922j c6922j2 = (C6922j) obj6;
                    boolean m8524i6 = c5155q20.m8524i(context) | c5155q20.m8524i(c6922j2);
                    Object m8497O12 = c5155q20.m8497O();
                    Object obj14 = m8497O12;
                    if (m8524i6 || m8497O12 == obj5) {
                        C7208I0 c7208i0 = new C7208I0(context, c6922j2);
                        c5155q20.m8525i0(c7208i0);
                        obj14 = c7208i0;
                    }
                    c5155q20.m8536q(false);
                    AbstractC4554b0.m7599e("Notification alerts", booleanValue, (InterfaceC5042c) ((AbstractC5442i) obj14), null, "AniList notifications, or releases of saved anime when signed out", false, c5155q20, 24582, 40);
                }
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                return m7251f(obj, obj2, obj3);
            case 16:
                InterfaceC0267y0 interfaceC0267y0 = (InterfaceC0267y0) obj;
                C5155q c5155q21 = (C5155q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC0267y0, "$this$PlayerSliderRow");
                if ((intValue16 & 6) == 0) {
                    intValue16 |= c5155q21.m8520g(interfaceC0267y0) ? 4 : 2;
                }
                if ((intValue16 & 19) == 18 && c5155q21.m8487E()) {
                    c5155q21.m8500S();
                } else {
                    C11428g c11428g = AbstractC4802a.f19053h;
                    if (c11428g != null) {
                        i8 = 0;
                    } else {
                        C11427f c11427f = new C11427f("Filled.HighQuality", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i12 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 c5144k0 = new C5144k0(3);
                        c5144k0.m8413q(19.0f, 4.0f);
                        c5144k0.m8411o(5.0f, 4.0f);
                        c5144k0.m8407k(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        c5144k0.m8421y(12.0f);
                        c5144k0.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                        c5144k0.m8410n(14.0f);
                        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        c5144k0.m8411o(21.0f, 6.0f);
                        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(11.0f, 15.0f);
                        c5144k0.m8411o(9.5f, 15.0f);
                        c5144k0.m8421y(-2.0f);
                        c5144k0.m8410n(-2.0f);
                        c5144k0.m8421y(2.0f);
                        c5144k0.m8411o(6.0f, 15.0f);
                        c5144k0.m8411o(6.0f, 9.0f);
                        c5144k0.m8410n(1.5f);
                        c5144k0.m8421y(2.5f);
                        c5144k0.m8410n(2.0f);
                        c5144k0.m8411o(9.5f, 9.0f);
                        AbstractC0165m.m380C(c5144k0, 11.0f, 9.0f, 6.0f);
                        c5144k0.m8413q(18.0f, 14.0f);
                        c5144k0.m8407k(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        c5144k0.m8410n(-0.75f);
                        c5144k0.m8421y(1.5f);
                        c5144k0.m8410n(-1.5f);
                        c5144k0.m8411o(14.75f, 15.0f);
                        c5144k0.m8411o(14.0f, 15.0f);
                        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c5144k0.m8421y(-4.0f);
                        c5144k0.m8407k(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        c5144k0.m8410n(3.0f);
                        c5144k0.m8407k(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c5144k0.m8421y(4.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(14.5f, 13.5f);
                        c5144k0.m8410n(2.0f);
                        c5144k0.m8421y(-3.0f);
                        c5144k0.m8410n(-2.0f);
                        c5144k0.m8421y(3.0f);
                        c5144k0.m8405i();
                        i8 = 0;
                        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                        c11428g = c11427f.m18651b();
                        AbstractC4802a.f19053h = c11428g;
                    }
                    AbstractC7937O3.m13560j(c11428g, c5155q21, i8);
                    C5128c0 c5128c0 = (C5128c0) obj6;
                    float m8386f = c5128c0.m8386f();
                    List list5 = (List) obj8;
                    C6429a c6429a = new C6429a(0.0f, AbstractC1148q.m2344g0(list5));
                    int size = list5.size() - 2;
                    int i13 = size < 0 ? 0 : size;
                    C4231D2 m13567q = AbstractC7937O3.m13567q(c5155q21);
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(interfaceC0267y0.mo536a(c7735n, 1.0f, true), AbstractC7937O3.f33134i, 0.0f, 2);
                    c5155q21.m8506Y(1849434622);
                    Object m8497O13 = c5155q21.m8497O();
                    Object obj15 = m8497O13;
                    if (m8497O13 == obj5) {
                        C8103g2 c8103g2 = new C8103g2(18);
                        c5155q21.m8525i0(c8103g2);
                        obj15 = c8103g2;
                    }
                    c5155q21.m8536q(false);
                    InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10199j, false, (InterfaceC5042c) obj15);
                    c5155q21.m8506Y(-1633490746);
                    boolean m8520g5 = c5155q21.m8520g(c5128c0) | c5155q21.m8524i(list5);
                    Object m8497O14 = c5155q21.m8497O();
                    Object obj16 = m8497O14;
                    if (m8520g5 || m8497O14 == obj5) {
                        C4088L c4088l = new C4088L(list5, 3, c5128c0);
                        c5155q21.m8525i0(c4088l);
                        obj16 = c4088l;
                    }
                    c5155q21.m8536q(false);
                    InterfaceC7738q m10269b = AbstractC6097a.m10269b(m5612a, (InterfaceC5042c) obj16);
                    c5155q21.m8506Y(5004770);
                    boolean m8520g6 = c5155q21.m8520g(c5128c0);
                    Object m8497O15 = c5155q21.m8497O();
                    Object obj17 = m8497O15;
                    if (m8520g6 || m8497O15 == obj5) {
                        C5370l1 c5370l1 = new C5370l1(14, c5128c0);
                        c5155q21.m8525i0(c5370l1);
                        obj17 = c5370l1;
                    }
                    InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) obj17;
                    c5155q21.m8536q(false);
                    c5155q21.m8506Y(-1633490746);
                    boolean m8524i7 = c5155q21.m8524i(list5) | c5155q21.m8520g(c5128c0);
                    Object m8497O16 = c5155q21.m8497O();
                    Object obj18 = m8497O16;
                    if (m8524i7 || m8497O16 == obj5) {
                        C6971Q c6971q = new C6971Q(c5128c0, 15, list5);
                        c5155q21.m8525i0(c6971q);
                        obj18 = c6971q;
                    }
                    c5155q21.m8536q(false);
                    AbstractC4300S2.m7443b(m8386f, interfaceC5042c6, m10269b, false, c6429a, i13, (InterfaceC5040a) obj18, m13567q, null, c5155q21, 0, 264);
                    AbstractC7937O3.m13562l(((C8184o3) obj7).f34925a, 0L, c5155q21, 0, 2);
                }
                return c0900b;
            case 17:
                return m7252g(obj, obj2, obj3);
            case 18:
                return m7253h(obj, obj2, obj3);
            case 19:
                return m7254j(obj, obj2, obj3);
            case 20:
                return m7255k(obj, obj2, obj3);
            case 21:
                return m7256m(obj, obj2, obj3);
            case 22:
                return m7257n(obj, obj2, obj3);
            case 23:
                return m7258o(obj, obj2, obj3);
            case 24:
                return m7259p(obj, obj2, obj3);
            case 25:
                return m7260q(obj, obj2, obj3);
            case 26:
                return m7261r(obj, obj2, obj3);
            default:
                C5155q c5155q22 = (C5155q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$BadgedBox");
                if ((intValue17 & 17) == 16 && c5155q22.m8487E()) {
                    c5155q22.m8500S();
                } else {
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q22);
                    AbstractC4362g2.m7468c((InterfaceC5040a) obj6, AbstractC3692p.m6856a(AbstractC6567a.m11595b(C12293a.f51931d, (C3699w) obj8, c7735n), m6858c2, AbstractC1523g.f5359a, 1.08f, c5155q22, 3072, 0), false, m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q22)), AbstractC6929b.m12224b(-638262812, new C11778K(m6858c2, i9, (InterfaceC5122Z) obj7), c5155q22), c5155q22, 196608, 20);
                }
                return c0900b;
        }
    }

    public /* synthetic */ C4079I(Object obj, InterfaceC5042c interfaceC5042c, Object obj2, int i8) {
        this.f14946m = i8;
        this.f14947n = obj;
        this.f14949p = interfaceC5042c;
        this.f14948o = obj2;
    }

    public /* synthetic */ C4079I(Object obj, Object obj2, Object obj3, int i8) {
        this.f14946m = i8;
        this.f14947n = obj;
        this.f14948o = obj2;
        this.f14949p = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4079I(List list, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        this.f14946m = 4;
        this.f14947n = list;
        this.f14949p = interfaceC5042c;
        this.f14948o = (AbstractC5442i) interfaceC5040a;
    }
}
