package p184V4;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.google.android.gms.internal.cast.AbstractC6569A;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p000A.C0004e;
import p000A.C0013n;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.C0269z0;
import p008B.InterfaceC0251q0;
import p015B6.C0367e;
import p015B6.C0377o;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p026D.C0513u;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0911j;
import p043F.AbstractC0959O;
import p043F.C0966e;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p058G5.AbstractC1302e;
import p059G6.C1325c;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1519c;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p085J7.AbstractC1965l;
import p093K6.C2715b;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2947w;
import p106M1.C2996a;
import p109M4.C3014J;
import p114N1.AbstractC3166b;
import p117N4.C3172c;
import p121O0.C3220h;
import p125O4.C3391h2;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3510a;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p141Q4.C3702z;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3783H0;
import p150R4.AbstractC3838V0;
import p150R4.AbstractC3853Z;
import p150R4.AbstractC3902j;
import p150R4.AbstractC3918m0;
import p150R4.AbstractC3923n0;
import p150R4.AbstractC3980y2;
import p150R4.C3906j3;
import p150R4.C3922n;
import p150R4.C3968w0;
import p150R4.C3979y1;
import p153R7.AbstractC4002a;
import p159S4.C4108S;
import p159S4.C4140d0;
import p159S4.C4161k0;
import p159S4.C4198w1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4267K3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4397n2;
import p162T.AbstractC4425t0;
import p162T.AbstractC4434v;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4582z;
import p167T4.C4572p;
import p174U3.AbstractC4759u;
import p175U4.C4770F;
import p175U4.C4782g;
import p175U4.C4785j;
import p175U4.C4787l;
import p175U4.C4793r;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p180V0.C4873v;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p222a.AbstractC5852a;
import p239b5.C6365P;
import p244c1.C6450e;
import p247c4.C6491A;
import p247c4.C6505n;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p277g0.C7368u;
import p282g5.AbstractC7501g;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10505M;
import p359p0.C10548x;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;
import p408v0.C11428g;
import p441z.C12286i;
import p442z0.AbstractC12295c;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: V4.E0 */
/* loaded from: classes.dex */
public abstract class AbstractC4912E0 {

    /* renamed from: a */
    public static final C10505M f19679a;

    /* renamed from: b */
    public static final long f19680b;

    static {
        Float valueOf = Float.valueOf(0.0f);
        long j8 = C10548x.f44720h;
        C0911j c0911j = new C0911j(valueOf, new C10548x(j8));
        Float valueOf2 = Float.valueOf(0.09f);
        long j9 = C10548x.f44714b;
        f19679a = C2792A.m5119z(new C0911j[]{c0911j, new C0911j(valueOf2, new C10548x(j9)), new C0911j(Float.valueOf(0.8f), new C10548x(j9)), new C0911j(Float.valueOf(1.0f), new C10548x(j8))}, 0.0f, 0.0f, 14);
        f19680b = AbstractC10513V.m16895e(4293903979L);
    }

    /* renamed from: a */
    public static final void m8164a(final List list, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final C10257p c10257p, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        String str;
        C3679c c3679c;
        final boolean z8;
        final InterfaceC5122Z interfaceC5122Z;
        Object obj;
        C5155q c5155q2;
        boolean z9;
        C5155q c5155q3;
        c5155q.m8509a0(-1955063643);
        int i9 = i8 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c2) ? 256 : 128) | (c5155q.m8520g(interfaceC7738q) ? 16384 : 8192);
        if ((i9 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q3 = c5155q;
        } else {
            C3679c c3679c2 = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            boolean m7114d = AbstractC3923n0.m7114d(EnumC2947w.f10645q, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8497O == obj2) {
                m8497O = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            C0799B c0799b = (C0799B) interfaceC5122Z2.getValue();
            c5155q.m8506Y(-1915437460);
            if (c0799b != null) {
                c5155q.m8506Y(5004770);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj2) {
                    m8497O2 = new C4770F(2, interfaceC5122Z2);
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1633490746);
                boolean m8524i = ((i9 & 896) == 256) | c5155q.m8524i(c0799b);
                Object m8497O3 = c5155q.m8497O();
                if (m8524i || m8497O3 == obj2) {
                    m8497O3 = new C4932M(interfaceC5042c2, c0799b, 0);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC3838V0.m7059a(c0799b, interfaceC5040a, (InterfaceC5040a) m8497O3, c5155q, 48);
            }
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj2) {
                m507h = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h);
            }
            final InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            C0799B c0799b2 = (C0799B) interfaceC5122Z3.getValue();
            c5155q.m8506Y(-1915421266);
            if (c0799b2 == null) {
                c5155q2 = c5155q;
                c3679c = c3679c2;
                z8 = m7114d;
                interfaceC5122Z = interfaceC5122Z2;
                obj = obj2;
            } else {
                String m8448s = AbstractC5147m.m8448s(new StringBuilder("Remove "), c0799b2.f2862b, "?");
                EnumC12436d.f52427n.getClass();
                EnumC12436d m19628b = C12387i.m19628b();
                if (m19628b == null || (str = AbstractC5147m.m8448s(new StringBuilder("It comes off this row only. Your "), m19628b.f52431m, " list stays as it is.")) == null) {
                    str = "It comes off this row only.";
                }
                c5155q.m8506Y(-1633490746);
                boolean m8524i2 = c5155q.m8524i(c0799b2);
                Object m8497O4 = c5155q.m8497O();
                if (m8524i2 || m8497O4 == obj2) {
                    m8497O4 = new C1471x(c0799b2, 15, interfaceC5122Z3);
                    c5155q.m8525i0(m8497O4);
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O4;
                Object m507h2 = AbstractC0203L.m507h(5004770, c5155q, false);
                if (m507h2 == obj2) {
                    m507h2 = new C4770F(3, interfaceC5122Z3);
                    c5155q.m8525i0(m507h2);
                }
                c5155q.m8536q(false);
                c3679c = c3679c2;
                z8 = m7114d;
                interfaceC5122Z = interfaceC5122Z2;
                String str2 = str;
                obj = obj2;
                AbstractC4582z.m7604c("Continue watching", m8448s, str2, "Remove", interfaceC5040a2, (InterfaceC5040a) m507h2, null, null, false, false, null, c5155q, 199686, 1984);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            final float f8 = c3679c.m6847i() ? 240 : c3679c.m6845g() ? 220 : c3679c.m6846h() ? 200 : 174;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            AbstractC5148m0 abstractC5148m0 = AbstractC4380k0.f16860a;
            InterfaceC7738q m7100d = AbstractC3918m0.m7100d(m10214e, ((C4370i0) c5155q2.m8530l(abstractC5148m0)).f16768a);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m7100d);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a3 = C1390k.f4891b;
            c5155q2.m8513c0();
            C3679c c3679c3 = c3679c;
            if (c5155q2.f20739O) {
                c5155q2.m8532m(interfaceC5040a3);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            m8176m("Continue Watching", interfaceC7738q, AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), c3679c3.m6840b(), 0.0f, 2), c5155q2, ((i9 >> 9) & 112) | 6);
            AbstractC4237E3.m7395b("Long-press a title to move it on your anime list", AbstractC6075a.m10198i(c7735n, c3679c3.m6840b(), 2), ((C4370i0) c5155q2.m8530l(abstractC5148m0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 6, 0, 65528);
            C0799B c0799b3 = (C0799B) AbstractC1147p.m2301M0(list);
            C0396I m8179p = m8179p(c0799b3 != null ? Integer.valueOf(c0799b3.f2861a) : null, null, c5155q, 2);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(c7735n);
            float m6840b = c3679c3.m6840b();
            float f9 = 12;
            C0253r0 c0253r0 = new C0253r0(m6840b, f9, m6840b, f9);
            C0230g m577h = AbstractC0240l.m577h(c3679c3.m6847i() ? 18 : 10);
            c5155q.m8506Y(-1224400529);
            boolean m8524i3 = ((i9 & 896) == 256) | c5155q.m8524i(list) | c5155q.m8514d(f8) | ((i9 & 112) == 32) | c5155q.m8522h(z8);
            Object m8497O5 = c5155q.m8497O();
            if (m8524i3 || m8497O5 == obj) {
                z9 = false;
                Object obj3 = new InterfaceC5042c() { // from class: V4.N
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj4) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj4;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                        C2715b c2715b = new C2715b(18);
                        List list2 = list;
                        interfaceC0425y.mo988c(list2.size(), new C0513u(c2715b, 27, list2), new C4108S(5, list2, false), new C6928a(new C4947U(list2, f8, c10257p, interfaceC5042c, interfaceC5122Z, z8, interfaceC5042c2, interfaceC5122Z3), true, -1091073711));
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(obj3);
                m8497O5 = obj3;
            } else {
                z9 = false;
            }
            c5155q.m8536q(z9);
            AbstractC12295c.m19527d(m10182a, m8179p, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O5, c5155q, 6, 232);
            c5155q3 = c5155q;
            c5155q3.m8536q(true);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4787l(list, interfaceC5042c, interfaceC5042c2, c10257p, interfaceC7738q, i8, 1);
        }
    }

    /* renamed from: b */
    public static final void m8165b(String str, boolean z8, InterfaceC5040a interfaceC5040a, C0377o c0377o, C5155q c5155q, int i8, int i9) {
        int i10;
        C0377o c0377o2;
        int i11;
        c5155q.m8509a0(1137823501);
        if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i10 = i8;
        }
        int i12 = i10 | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        int i13 = i9 & 8;
        if (i13 != 0) {
            i11 = i12 | 3072;
            c0377o2 = c0377o;
        } else {
            c0377o2 = c0377o;
            i11 = i12 | (c5155q.m8520g(c0377o2) ? 2048 : 1024);
        }
        if ((i11 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0377o c0377o3 = i13 != 0 ? null : c0377o2;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = AbstractC5852a.m9662a(9);
                c5155q.m8525i0(m8497O);
            }
            C1519c c1519c = (C1519c) m8497O;
            c5155q.m8536q(false);
            boolean z9 = (z8 || c0377o3 == null || !AbstractC3923n0.m7113c()) ? false : true;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m;
            c5155q.m8506Y(-1768257435);
            long m17061c = z8 ? ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16769b : C10548x.m17061c(0.92f, C10548x.f44717e);
            c5155q.m8536q(false);
            long m6864f = m6858c.m6864f(m17061c);
            C4871t c4871t = z8 ? C4871t.f19475v : C4871t.f19474u;
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(interfaceC7738q, m6858c, c1519c, 0.0f, c5155q, 390, 4), c1519c);
            if (z9) {
                interfaceC7738q = AbstractC3923n0.m7112b(c0377o3, C10548x.m17061c(0.3f, C10548x.f44714b));
            }
            InterfaceC7738q mo483j = m16047N.mo483j(interfaceC7738q);
            c5155q.m8506Y(-1768242362);
            long m17061c2 = z8 ? ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a : z9 ? C10548x.f44720h : C10548x.m17061c(0.52f, C10548x.f44714b);
            c5155q.m8536q(false);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(mo483j, m6858c.m6859a(m17061c2), AbstractC10513V.f44630a);
            float f8 = 1;
            c5155q.m8506Y(-1768232535);
            long m17061c3 = z8 ? C10548x.f44720h : C10548x.m17061c(0.38f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a);
            c5155q.m8536q(false);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b, f8, m17061c3, c1519c), false, null, null, interfaceC5040a, 7), 16, 8), m6864f, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, i11 & 14, 0, 65496);
            c0377o2 = c0377o3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4905C(str, z8, interfaceC5040a, c0377o2, i8, i9);
        }
    }

    /* renamed from: c */
    public static final void m8166c(InterfaceC5042c interfaceC5042c, String str, InterfaceC7738q interfaceC7738q, C0377o c0377o, C5155q c5155q, int i8) {
        Object obj;
        int i9;
        Object obj2;
        Object obj3;
        c5155q.m8509a0(1025947581);
        if ((i8 & 6) == 0) {
            obj = interfaceC5042c;
            i9 = (c5155q.m8524i(obj) ? 4 : 2) | i8;
        } else {
            obj = interfaceC5042c;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            obj2 = str;
            i9 |= c5155q.m8520g(obj2) ? 32 : 16;
        } else {
            obj2 = str;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            obj3 = c0377o;
            i9 |= c5155q.m8520g(obj3) ? 2048 : 1024;
        } else {
            obj3 = c0377o;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q, 1.0f);
            C0253r0 m10190a = AbstractC6075a.m10190a(2, c3679c.m6840b());
            C0230g m577h = AbstractC0240l.m577h(8);
            c5155q.m8506Y(-1746271574);
            boolean z8 = ((i9 & 14) == 4) | ((i9 & 112) == 32) | ((i9 & 7168) == 2048);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C3510a(obj2, obj, obj3, false, 6);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10214e, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24576, 234);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(interfaceC5042c, str, interfaceC7738q, c0377o, i8);
        }
    }

    /* renamed from: d */
    public static final void m8167d(final Media media, final float f8, final boolean z8, InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        Media media2;
        int i9;
        final InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(-1214882334);
        if ((i8 & 6) == 0) {
            media2 = media;
            i9 = (c5155q.m8524i(media2) ? 4 : 2) | i8;
        } else {
            media2 = media;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8514d(f8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if (((i9 | 3072) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            final C7735n c7735n = C7735n.f31624m;
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            String best = media2.getCoverImage().getBest();
            c5155q.m8506Y(729188636);
            boolean m6847i = c3679c.m6847i();
            C1001N c1001n = C1029i.f3679a;
            if (!m6847i && !c3679c.m6846h() && !c3679c.m6845g() && best != null) {
                AbstractC7585p.m13184c(best, null, AbstractC6079e.f24408c, C7723b.f31603q, c1001n, c5155q, 1769520, 3992);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    final Media media3 = media2;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: V4.L
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            switch (i10) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    InterfaceC7738q interfaceC7738q3 = c7735n;
                                    AbstractC4912E0.m8167d(media3, f8, z8, interfaceC7738q3, (C5155q) obj, m8587h0);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                    InterfaceC7738q interfaceC7738q4 = c7735n;
                                    AbstractC4912E0.m8167d(media3, f8, z8, interfaceC7738q4, (C5155q) obj, m8587h02);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h03 = AbstractC5157r.m8587h0(i8 | 1);
                                    boolean z9 = z8;
                                    InterfaceC7738q interfaceC7738q5 = c7735n;
                                    AbstractC4912E0.m8167d(media3, f8, z9, interfaceC7738q5, (C5155q) obj, m8587h03);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            String m7030j0 = AbstractC3780G1.m7030j0(media);
            c5155q.m8506Y(729214422);
            C7730i c7730i = C7723b.f31600n;
            if (m7030j0 == null) {
                AbstractC7585p.m13184c(best, null, AbstractC6079e.f24408c, c7730i, c1001n, c5155q, 1769520, 3992);
                c5155q.m8536q(false);
                C5154p0 m8541v2 = c5155q.m8541v();
                if (m8541v2 != null) {
                    final int i11 = 1;
                    m8541v2.f20721d = new InterfaceC5044e() { // from class: V4.L
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            switch (i11) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    InterfaceC7738q interfaceC7738q3 = c7735n;
                                    AbstractC4912E0.m8167d(media, f8, z8, interfaceC7738q3, (C5155q) obj, m8587h0);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                    InterfaceC7738q interfaceC7738q4 = c7735n;
                                    AbstractC4912E0.m8167d(media, f8, z8, interfaceC7738q4, (C5155q) obj, m8587h02);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h03 = AbstractC5157r.m8587h0(i8 | 1);
                                    boolean z9 = z8;
                                    InterfaceC7738q interfaceC7738q5 = c7735n;
                                    AbstractC4912E0.m8167d(media, f8, z9, interfaceC7738q5, (C5155q) obj, m8587h03);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10175a = AbstractC6065a.m10175a(AbstractC10102f.m16048O(AbstractC6079e.f24408c), C2792A.m5118y(z8 ? AbstractC1148q.m2345h0(new C10548x(AbstractC10513V.m16895e(4280882494L)), new C10548x(AbstractC10513V.m16895e(4279306265L))) : AbstractC1148q.m2345h0(new C10548x(AbstractC10513V.m16895e(4279383842L)), new C10548x(AbstractC10513V.m16895e(4278588172L))), 0.0f, 0.0f, 14));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10175a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            InterfaceC7738q m10193d = AbstractC6075a.m10193d(AbstractC6079e.m10214e(AbstractC6075a.m10201l(C6076b.f24403a.mo590a(c7735n, c7730i), 0.0f, f8, 0.0f, 0.0f, 13), 1.0f), 3.0f);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C3906j3(18);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10266a = AbstractC6096a.m10266a(m10193d, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3906j3(19);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC7585p.m13184c(m7030j0, null, AbstractC6092a.m10254c(m10266a, (InterfaceC5042c) m8497O2), null, c1001n, c5155q, 1572912, 4024);
            c5155q.m8536q(true);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v3 = c5155q.m8541v();
        if (m8541v3 != null) {
            final int i13 = 2;
            m8541v3.f20721d = new InterfaceC5044e() { // from class: V4.L
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    switch (i13) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            InterfaceC7738q interfaceC7738q3 = interfaceC7738q2;
                            AbstractC4912E0.m8167d(media, f8, z8, interfaceC7738q3, (C5155q) obj, m8587h0);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                            InterfaceC7738q interfaceC7738q4 = interfaceC7738q2;
                            AbstractC4912E0.m8167d(media, f8, z8, interfaceC7738q4, (C5155q) obj, m8587h02);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int m8587h03 = AbstractC5157r.m8587h0(i8 | 1);
                            boolean z9 = z8;
                            InterfaceC7738q interfaceC7738q5 = interfaceC7738q2;
                            AbstractC4912E0.m8167d(media, f8, z9, interfaceC7738q5, (C5155q) obj, m8587h03);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0351, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r3.m8497O(), java.lang.Integer.valueOf(r1)) == false) goto L196;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8168e(final Media media, final String str, final int i8, final int i9, final InterfaceC5042c interfaceC5042c, final boolean z8, final boolean z9, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final float f8, InterfaceC5042c interfaceC5042c2, final boolean z10, final Integer num, final boolean z11, C5155q c5155q, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        InterfaceC5042c interfaceC5042c3;
        boolean z12;
        String str2;
        C0377o c0377o;
        C3679c c3679c;
        C3679c c3679c2;
        InterfaceC7738q m13014c;
        C1386i c1386i;
        Integer episode;
        C1386i c1386i2;
        C1386i c1386i3;
        String m513n;
        String str3;
        String str4;
        C0377o c0377o2;
        C1386i c1386i4;
        C1386i c1386i5;
        C0900B c0900b;
        float f9;
        C5115V0 c5115v0;
        C7735n c7735n;
        int i16;
        final InterfaceC5042c interfaceC5042c4;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1493945541);
        if ((i10 & 6) == 0) {
            i13 = (c5155q2.m8524i(media) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= c5155q2.m8520g(str) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i13 |= c5155q2.m8516e(i8) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c5155q2.m8516e(i9) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c5155q2.m8524i(interfaceC5042c) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c5155q2.m8522h(z8) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c5155q2.m8522h(z9) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c5155q2.m8522h(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i13 |= c5155q2.m8524i(interfaceC5040a) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i13 |= c5155q2.m8524i(interfaceC5040a2) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i14 = i11 | (c5155q2.m8524i(interfaceC5040a3) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c5155q2.m8514d(f8) ? 32 : 16;
        }
        int i17 = i14;
        int i18 = i12 & 4096;
        if (i18 != 0) {
            i15 = i17 | 384;
        } else {
            i15 = i17;
            if ((i11 & 384) == 0) {
                i15 |= c5155q2.m8524i(interfaceC5042c2) ? 256 : 128;
            }
        }
        if ((i11 & 3072) == 0) {
            i15 |= c5155q2.m8522h(z10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i15 |= c5155q2.m8520g(num) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i15 |= c5155q2.m8522h(z11) ? 131072 : 65536;
        }
        int i19 = i15;
        if ((i13 & 306783379) == 306783378 && (74899 & i19) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC5042c4 = interfaceC5042c2;
        } else {
            C5112U c5112u = C5145l.f20694a;
            if (i18 != 0) {
                c5155q2.m8506Y(1849434622);
                Object m8497O = c5155q2.m8497O();
                if (m8497O == c5112u) {
                    m8497O = new C3906j3(17);
                    c5155q2.m8525i0(m8497O);
                }
                interfaceC5042c3 = (InterfaceC5042c) m8497O;
                c5155q2.m8536q(false);
            } else {
                interfaceC5042c3 = interfaceC5042c2;
            }
            C3679c c3679c3 = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            InterfaceC10248g interfaceC10248g = (InterfaceC10248g) c5155q2.m8530l(AbstractC1652w0.f5727g);
            c5155q2.m8506Y(1162613260);
            if (AbstractC3923n0.m7114d(EnumC2947w.f10645q, c5155q2)) {
                c5155q2.m8506Y(1849434622);
                Object m8497O2 = c5155q2.m8497O();
                if (m8497O2 == c5112u) {
                    m8497O2 = new C0377o();
                    c5155q2.m8525i0(m8497O2);
                }
                C0377o c0377o3 = (C0377o) m8497O2;
                z12 = false;
                c5155q2.m8536q(false);
                str2 = "MANGA";
                c0377o = c0377o3;
            } else {
                z12 = false;
                str2 = "MANGA";
                c0377o = null;
            }
            c5155q2.m8536q(z12);
            C7735n c7735n2 = C7735n.f31624m;
            int i20 = i13;
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q2.m8506Y(-1633490746);
            boolean m8520g = c5155q2.m8520g(c3679c3) | ((i19 & 896) == 256);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g || m8497O3 == c5112u) {
                m8497O3 = new C0163k(c3679c3, 22, interfaceC5042c3);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(fillElement, (InterfaceC5042c) m8497O3);
            c5155q2.m8506Y(-1224400529);
            InterfaceC5042c interfaceC5042c5 = interfaceC5042c3;
            boolean m8520g2 = ((i20 & 29360128) == 8388608) | c5155q2.m8520g(c3679c3) | ((i20 & 458752) == 131072) | ((i20 & 234881024) == 67108864) | ((i20 & 3670016) == 1048576) | ((i20 & 1879048192) == 536870912) | ((i19 & 14) == 4) | c5155q2.m8524i(interfaceC10248g);
            Object m8497O4 = c5155q2.m8497O();
            if (m8520g2 || m8497O4 == c5112u) {
                m8497O4 = new C4951W(c3679c3, z8, interfaceC5040a, z9, interfaceC5040a2, interfaceC5040a3, interfaceC10248g);
                c3679c = c3679c3;
                c5155q2.m8525i0(m8497O4);
            } else {
                c3679c = c3679c3;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10258c, (InterfaceC5042c) m8497O4);
            String m8427F = AbstractC5147m.m8427F("Open details for ", media.getTitle().getPreferred());
            C3220h m412x = AbstractC0165m.m412x(0, -1633490746, c5155q2);
            boolean m8524i = ((i20 & 57344) == 16384) | c5155q2.m8524i(media);
            Object m8497O5 = c5155q2.m8497O();
            if (m8524i || m8497O5 == c5112u) {
                m8497O5 = new C4161k0(interfaceC5042c, media, 4);
                c5155q2.m8525i0(m8497O5);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m10269b, false, m8427F, m412x, (InterfaceC5040a) m8497O5, 1);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i21 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10179e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            C6491A c6491a = c5155q2.f20741a;
            if (!AbstractC0165m.m385H(c6491a)) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i6 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m587e);
            C1386i c1386i7 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n);
            C1386i c1386i8 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                c3679c2 = c3679c;
            } else {
                c3679c2 = c3679c;
            }
            AbstractC10303E.m16437A(i21, c5155q2, i21, c1386i8);
            C1386i c1386i9 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            InterfaceC7738q mo483j = fillElement.mo483j(c0377o != null ? AbstractC4002a.m7181w(c7735n2, c0377o) : c7735n2);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i22 = c5155q2.f20740P;
            C0377o c0377o4 = c0377o;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, mo483j);
            if (!AbstractC0165m.m385H(c6491a)) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m587e2);
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i22))) {
                AbstractC10303E.m16437A(i22, c5155q2, i22, c1386i8);
            }
            AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c2);
            int i23 = i20 & 14;
            int i24 = i19 & 112;
            int i25 = i19 >> 3;
            m8167d(media, f8, z10, null, c5155q, (i25 & 896) | i23 | i24);
            c5155q.m8506Y(1849434622);
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == c5112u) {
                m8497O6 = C4953X.f19907m;
                c5155q.m8525i0(m8497O6);
            }
            c5155q.m8536q(false);
            m13014c = AbstractC7501g.m13014c(fillElement, new C6365P(4), (InterfaceC5042c) m8497O6);
            AbstractC0254s.m583a(m13014c, c5155q, 0);
            c5155q.m8536q(true);
            AbstractC3780G1.m7025h(f8, null, null, c5155q, i25 & 14, 6);
            AbstractC3780G1.m7027i(z11, f8, null, c5155q, ((i19 >> 15) & 14) | i24);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6075a.m10201l(AbstractC6079e.m10214e(c6076b.mo590a(c7735n2, C7723b.f31600n), 1.0f), 0.0f, f8, 0.0f, 0.0f, 13), c3679c2.m6840b(), 14);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f812g, C7723b.f31608v, c5155q, 54);
            int i26 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10198i);
            if (!AbstractC0165m.m385H(c6491a)) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i7, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i26))) {
                c1386i = c1386i8;
                AbstractC10303E.m16437A(i26, c5155q, i26, c1386i);
            } else {
                c1386i = c1386i8;
            }
            AbstractC5157r.m8579d0(c1386i9, c5155q, m13360c3);
            if (z10) {
                if (num != null) {
                    Integer num2 = num.intValue() > 0 ? num : null;
                    if (num2 != null && (str4 = AbstractC0203L.m511l(num2.intValue(), " CH")) != null) {
                        c1386i2 = c1386i;
                        c1386i3 = c1386i6;
                    }
                }
                c1386i2 = c1386i;
                c1386i3 = c1386i6;
                str4 = str2;
            } else {
                NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
                if (nextAiringEpisode == null || (episode = nextAiringEpisode.getEpisode()) == null) {
                    c1386i2 = c1386i;
                    c1386i3 = c1386i6;
                    m513n = null;
                } else {
                    int intValue = episode.intValue();
                    Long timeUntilAiring = nextAiringEpisode.getTimeUntilAiring();
                    if (timeUntilAiring != null) {
                        if (timeUntilAiring.longValue() <= 0) {
                            timeUntilAiring = null;
                        }
                        if (timeUntilAiring != null) {
                            long longValue = timeUntilAiring.longValue();
                            long j8 = 86400;
                            c1386i2 = c1386i;
                            long j9 = longValue / j8;
                            long j10 = longValue % j8;
                            long j11 = 3600;
                            long j12 = j10 / j11;
                            c1386i3 = c1386i6;
                            long j13 = (longValue % j11) / 60;
                            if (j9 > 0) {
                                str3 = j9 + "D " + j12 + "H";
                            } else if (j12 > 0) {
                                str3 = j12 + "H " + j13 + "M";
                            } else {
                                str3 = j13 + "M";
                            }
                            m513n = "EP " + intValue + "  " + str3;
                        }
                    }
                    c1386i2 = c1386i;
                    c1386i3 = c1386i6;
                    m513n = AbstractC0203L.m513n("EP ", intValue, " SOON");
                }
                str4 = m513n;
            }
            c5155q.m8506Y(1402464853);
            if (str4 == null) {
                c5155q2 = c5155q;
                c0377o2 = c0377o4;
                c1386i4 = c1386i3;
                c1386i5 = c1386i2;
                c0900b = null;
            } else {
                c5155q2 = c5155q;
                c0377o2 = c0377o4;
                c1386i4 = c1386i3;
                c1386i5 = c1386i2;
                m8171h(null, c0377o2, AbstractC6929b.m12224b(1288655399, new C3968w0(str4, 1), c5155q), c5155q2, 384, 1);
                c0900b = C0900B.f3255a;
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(1402460812);
            if (c0900b == null) {
                AbstractC4759u.m7893n(c5155q2, c7735n2);
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(1402477068);
            if (i9 > 1) {
                m8171h(null, c0377o2, AbstractC6929b.m12224b(-1962479914, new C4955Y(i8, i9), c5155q2), c5155q2, 384, 1);
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            float f10 = 18;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c6076b.mo590a(c7735n2, C7723b.f31606t), c3679c2.m6845g() ? 0.82f : 1.0f), c3679c2.m6840b(), 28), AbstractC5852a.m9664c(f10, 0.0f, f10, 0.0f, 10));
            C10548x[] c10548xArr = {new C10548x(AbstractC10513V.m16895e(4110945302L)), new C10548x(AbstractC10513V.m16895e(3692106794L)), new C10548x(AbstractC10513V.m16895e(3137669393L))};
            C5115V0 c5115v02 = AbstractC4380k0.f16860a;
            C0377o c0377o5 = c0377o2;
            InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10175a(m16047N, C2792A.m5113s(AbstractC1148q.m2345h0(c10548xArr))), 1, C10548x.m17061c(0.8f, ((C4370i0) c5155q2.m8530l(c5115v02)).f16768a), AbstractC5852a.m9664c(f10, 0.0f, f10, 0.0f, 10)), 17, 12);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 48);
            int i27 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10198i2);
            if (!AbstractC0165m.m385H(c6491a)) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n4);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i27))) {
                AbstractC10303E.m16437A(i27, c5155q2, i27, c1386i5);
            }
            AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c4);
            C7729h c7729h = C7723b.f31609w;
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), c7729h, c5155q2, 54);
            int i28 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, c7735n2);
            if (!AbstractC0165m.m385H(c6491a)) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b2);
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n5);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i28))) {
                AbstractC10303E.m16437A(i28, c5155q2, i28, c1386i5);
            }
            AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c5);
            long j14 = ((C4370i0) c5155q2.m8530l(c5115v02)).f16768a;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n2, 22), 3);
            C2792A c2792a = AbstractC10513V.f44630a;
            AbstractC0254s.m583a(AbstractC6065a.m10176b(m10216g, j14, c2792a), c5155q2, 0);
            String m8428G = AbstractC5147m.m8428G(z10 ? str2 : "ANIME", " // FEATURE ", AbstractC7049p.m12361j1(2, String.valueOf(i8 + 1)));
            C5115V0 c5115v03 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v03)).f16154o;
            C4873v c4873v = AbstractC4860i.f19449o;
            C4871t c4871t = C4871t.f19476w;
            AbstractC4237E3.m7395b(m8428G, null, j14, 0L, c4871t, c4873v, AbstractC3488b.m6367H(1.5d), null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 12779520, 0, 65306);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n2, f10), 2), AbstractC3918m0.m7101e(j14), c2792a), c5155q2, 0);
            c5155q2.m8536q(true);
            float f11 = 7;
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n2, f11));
            m8169f(media, z10, c5155q2, i23 | ((i19 >> 6) & 112));
            AbstractC3488b.m6400i(str, media.getTitle().getPreferred(), AbstractC6079e.m10216g(AbstractC6079e.m10214e(AbstractC6075a.m10201l(c7735n2, 0.0f, 6, 0.0f, 0.0f, 13), 1.0f), (c3679c2.m6847i() || c3679c2.m6845g()) ? 84 : 66), C7723b.f31602p, AbstractC6929b.m12224b(-194684714, new C3979y1(media, 2, c3679c2), c5155q2), c5155q2, ((i20 >> 3) & 14) | 27648, 0);
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(media.getGenres(), 3), "  ·  ", null, null, 0, null, null, 62);
            c5155q2.m8506Y(-1330666457);
            if (AbstractC7049p.m12354c1(m2306R0)) {
                f9 = f11;
                c5115v0 = c5115v03;
                c7735n = c7735n2;
                i16 = 10;
            } else {
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, 0.0f, 4, 0.0f, 0.0f, 13);
                f9 = f11;
                c7735n = c7735n2;
                c5115v0 = c5115v03;
                i16 = 10;
                m8171h(m10201l, c0377o5, AbstractC6929b.m12224b(-604865212, new C3968w0(m2306R0, 2), c5155q2), c5155q2, 390, 0);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, i16, 0.0f, 0.0f, 13);
            C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q2, 48);
            int i29 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n6 = c5155q2.m8533n();
            InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q2, m10201l2);
            if (!AbstractC0165m.m385H(c6491a)) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b3);
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n6);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i29))) {
                AbstractC10303E.m16437A(i29, c5155q2, i29, c1386i5);
            }
            AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c6);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 9), AbstractC5852a.m9664c(0.0f, 4, 0.0f, 0.0f, 13)), ((C4370i0) c5155q2.m8530l(c5115v02)).f16768a, c2792a), c5155q2, 0);
            C5115V0 c5115v04 = c5115v0;
            AbstractC4237E3.m7395b("EXPLORE SERIES", AbstractC6075a.m10201l(c7735n, f9, 0.0f, 0.0f, 0.0f, 14), ((C4370i0) c5155q2.m8530l(c5115v02)).f16768a, 0L, c4871t, c4873v, AbstractC3488b.m6367H(1.2d), null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v04)).f16153n, c5155q2, 12779574, 0, 65304);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4759u.m7893n(c5155q2, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
            AbstractC4237E3.m7395b("↗", null, AbstractC10513V.m16895e(4293585649L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v04)).f16147h, c5155q2, 390, 0, 65530);
            AbstractC5147m.m8422A(c5155q2, true, true, true);
            interfaceC5042c4 = interfaceC5042c5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: V4.J
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i10 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i11);
                    boolean z13 = z11;
                    int i30 = i12;
                    AbstractC4912E0.m8168e(Media.this, str, i8, i9, interfaceC5042c, z8, z9, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, f8, interfaceC5042c4, z10, num, z13, (C5155q) obj, m8587h0, m8587h02, i30);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        if (r5.equals("OVA") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0089, code lost:
    
        if (r5.equals("ONA") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
    
        if (r5.equals("TV") == false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00af  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8169f(final Media media, final boolean z8, C5155q c5155q, final int i8) {
        int i9;
        C7729h c7729h;
        C4971e c4971e;
        C7735n c7735n;
        boolean z9;
        C7735n c7735n2;
        C7729h c7729h2;
        C4971e c4971e2;
        Integer episode;
        String str;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1422822462);
        int i10 = 2;
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8524i(media) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8506Y(1532789375);
            C1326d m7859A = AbstractC4759u.m7859A();
            String format = media.getFormat();
            if (format != null) {
                switch (format.hashCode()) {
                    case -2113236897:
                        if (format.equals("TV_SHORT")) {
                            format = "TV Short";
                            break;
                        }
                        if (format.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String valueOf = String.valueOf(format.charAt(0));
                            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                            String upperCase = valueOf.toUpperCase(Locale.ROOT);
                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                            sb.append((Object) upperCase);
                            String substring = format.substring(1);
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            sb.append(substring);
                            format = sb.toString();
                            break;
                        }
                        break;
                    case -1290482535:
                        if (format.equals("SPECIAL")) {
                            format = "Special";
                            break;
                        }
                        if (format.length() > 0) {
                        }
                        break;
                    case 2690:
                        str = "TV";
                        break;
                    case 78402:
                        str = "ONA";
                        break;
                    case 78650:
                        str = "OVA";
                        break;
                    case 73549584:
                        if (format.equals("MOVIE")) {
                            format = "Movie";
                            break;
                        }
                        if (format.length() > 0) {
                        }
                        break;
                    case 73725445:
                        if (format.equals("MUSIC")) {
                            format = "Music";
                            break;
                        }
                        if (format.length() > 0) {
                        }
                        break;
                    default:
                        if (format.length() > 0) {
                        }
                        break;
                }
                m7859A.add(new C4971e(null, format, null));
            }
            NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
            Integer episodes = (nextAiringEpisode == null || (episode = nextAiringEpisode.getEpisode()) == null) ? media.getEpisodes() : Integer.valueOf(episode.intValue() - 1);
            if (episodes != null) {
                if (episodes.intValue() <= 0) {
                    episodes = null;
                }
                if (episodes != null) {
                    m7859A.add(new C4971e(AbstractC4759u.m7868J(), String.valueOf(episodes.intValue()), null));
                }
            }
            Integer averageScore = media.getAverageScore();
            if (averageScore == null || averageScore.intValue() <= 0) {
                averageScore = null;
            }
            c5155q2.m8506Y(1532802904);
            if (averageScore != null) {
                int intValue = averageScore.intValue();
                C11428g m6369J = AbstractC3488b.m6369J();
                String valueOf2 = String.valueOf(intValue);
                c5155q2.m8506Y(1463239492);
                long j8 = z8 ? ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a : f19680b;
                c5155q2.m8536q(false);
                m7859A.add(new C4971e(m6369J, valueOf2, new C10548x(j8)));
            }
            c5155q2.m8536q(false);
            Integer duration = media.getDuration();
            if (duration != null) {
                if (duration.intValue() <= 0) {
                    duration = null;
                }
                if (duration != null) {
                    m7859A.add(new C4971e(AbstractC3488b.m6366G(), AbstractC0203L.m511l(duration.intValue(), " mins"), null));
                }
            }
            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
            c5155q2.m8536q(false);
            if (m7898t.isEmpty()) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    final int i11 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: V4.K
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i12 = i11;
                            C5155q c5155q3 = (C5155q) obj;
                            ((Integer) obj2).intValue();
                            switch (i12) {
                                case 0:
                                    AbstractC4912E0.m8169f(media, z8, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                default:
                                    AbstractC4912E0.m8169f(media, z8, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C7729h c7729h3 = C7723b.f31609w;
            C7735n c7735n3 = C7735n.f31624m;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h3, c5155q2, 48);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n3);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(170848133);
            ListIterator listIterator = m7898t.listIterator(0);
            int i13 = 0;
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (c1325c.hasNext()) {
                    Object next = c1325c.next();
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C4971e c4971e3 = (C4971e) next;
                    c5155q2.m8506Y(170848955);
                    if (i13 > 0) {
                        c7735n = c7735n3;
                        c7729h = c7729h3;
                        c4971e = c4971e3;
                        z9 = false;
                        AbstractC4237E3.m7395b("•", AbstractC6075a.m10199j(c7735n3, 8, 0.0f, i10), C10548x.m17061c(0.45f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 438, 0, 65528);
                        c5155q2 = c5155q;
                    } else {
                        c7729h = c7729h3;
                        c4971e = c4971e3;
                        c7735n = c7735n3;
                        z9 = false;
                    }
                    c5155q2.m8536q(z9);
                    C7729h c7729h4 = c7729h;
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h4, c5155q2, 48);
                    int i15 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                    C7735n c7735n4 = c7735n;
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n4);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j2);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                        AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                    C4971e c4971e4 = c4971e;
                    C11428g c11428g = c4971e4.f19995a;
                    c5155q2.m8506Y(2141271220);
                    if (c11428g == null) {
                        c4971e2 = c4971e4;
                        c7729h2 = c7729h4;
                        c7735n2 = c7735n4;
                    } else {
                        c7735n2 = c7735n4;
                        InterfaceC7738q m10221l = AbstractC6079e.m10221l(AbstractC6075a.m10201l(c7735n4, 0.0f, 0.0f, 3, 0.0f, 11), 15);
                        c5155q2.m8506Y(2141278278);
                        C10548x c10548x = c4971e4.f19997c;
                        long j9 = c10548x == null ? ((C10548x) c5155q2.m8530l(AbstractC4425t0.f17068a)).f44723a : c10548x.f44723a;
                        c5155q2.m8536q(z9);
                        c7729h2 = c7729h4;
                        c4971e2 = c4971e4;
                        AbstractC4239F0.m7398b(c11428g, null, m10221l, j9, c5155q2, 432, 0);
                    }
                    c5155q2.m8536q(z9);
                    AbstractC4237E3.m7395b(c4971e2.f19996b, null, 0L, 0L, C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 196608, 0, 65502);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(true);
                    i10 = 2;
                    i13 = i14;
                    c7729h3 = c7729h2;
                    c7735n3 = c7735n2;
                } else {
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                }
            }
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i16 = 1;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: V4.K
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i122 = i16;
                    C5155q c5155q3 = (C5155q) obj;
                    ((Integer) obj2).intValue();
                    switch (i122) {
                        case 0:
                            AbstractC4912E0.m8169f(media, z8, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                        default:
                            AbstractC4912E0.m8169f(media, z8, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8170g(List list, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, float f8, boolean z8, Map map, C5155q c5155q, int i8, int i9) {
        InterfaceC5040a interfaceC5040a2;
        boolean z9;
        int i10;
        Map map2;
        int i11;
        int i12;
        C5130d0 c5130d0;
        InterfaceC5122Z interfaceC5122Z;
        ArrayList arrayList;
        C0966e c0966e;
        int i13;
        ArrayList arrayList2;
        Map map3;
        int i14;
        int i15;
        C5130d0 c5130d02;
        C7368u c7368u;
        boolean z10;
        boolean z11;
        C1522f m3266b;
        C7735n c7735n;
        C6076b c6076b;
        C1386i c1386i;
        C1386i c1386i2;
        int i16;
        C1386i c1386i3;
        InterfaceC5040a interfaceC5040a3;
        C1386i c1386i4;
        boolean z12;
        ?? r9;
        C5155q c5155q2;
        boolean z13;
        Map map4;
        String str;
        int i17;
        Object c4957z;
        ArrayList arrayList3;
        C5155q c5155q3;
        List list2 = list;
        C5155q c5155q4 = c5155q;
        AbstractC5444k.m9028h(list2, "items");
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        c5155q4.m8509a0(-1002661287);
        int i18 = (c5155q4.m8524i(list2) ? 4 : 2) | i8 | (c5155q4.m8524i(interfaceC5042c) ? 32 : 16);
        if ((i8 & 384) == 0) {
            interfaceC5040a2 = interfaceC5040a;
            i18 |= c5155q4.m8524i(interfaceC5040a2) ? 256 : 128;
        } else {
            interfaceC5040a2 = interfaceC5040a;
        }
        int i19 = i18 | (c5155q4.m8514d(f8) ? 2048 : 1024);
        int i20 = i9 & 16;
        if (i20 != 0) {
            i19 |= 24576;
        } else if ((i8 & 24576) == 0) {
            z9 = z8;
            i19 |= c5155q4.m8522h(z9) ? 16384 : 8192;
            i10 = i9 & 32;
            if (i10 == 0) {
                i11 = i19 | 196608;
                map2 = map;
            } else {
                map2 = map;
                i11 = i19 | (c5155q4.m8524i(map2) ? 131072 : 65536);
            }
            i12 = i11;
            if ((74899 & i12) == 74898 || !c5155q4.m8487E()) {
                boolean z14 = i20 == 0 ? false : z9;
                if (i10 != 0) {
                    map2 = C1119A.f3913m;
                }
                if (!list2.isEmpty()) {
                    C5154p0 m8541v = c5155q4.m8541v();
                    if (m8541v != null) {
                        m8541v.f20721d = new C4908D(list2, interfaceC5042c, interfaceC5040a2, f8, z14, map2, i8, i9, 0);
                        return;
                    }
                    return;
                }
                Map map5 = map2;
                boolean z15 = z14;
                C3679c c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
                c5155q4.m8506Y(5004770);
                boolean m8524i = c5155q4.m8524i(list2);
                Object m8497O = c5155q4.m8497O();
                Object obj = C5145l.f20694a;
                if (m8524i || m8497O == obj) {
                    m8497O = new C4911E(0, list2);
                    c5155q4.m8525i0(m8497O);
                }
                c5155q4.m8536q(false);
                C0966e m2060b = AbstractC0959O.m2060b(0, (InterfaceC5040a) m8497O, c5155q4, 3);
                List list3 = list2;
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(Integer.valueOf(((Media) it.next()).getId()));
                }
                c5155q4.m8506Y(5004770);
                boolean m8520g = c5155q4.m8520g(arrayList4);
                Object m8497O2 = c5155q4.m8497O();
                if (m8520g || m8497O2 == obj) {
                    m8497O2 = AbstractC5157r.m8562Q(0);
                    c5155q4.m8525i0(m8497O2);
                }
                C5130d0 c5130d03 = (C5130d0) m8497O2;
                c5155q4.m8536q(false);
                c5155q4.m8506Y(5004770);
                boolean m8520g2 = c5155q4.m8520g(arrayList4);
                Object m8497O3 = c5155q4.m8497O();
                C5112U c5112u = C5112U.f20651r;
                if (m8520g2 || m8497O3 == obj) {
                    m8497O3 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                    c5155q4.m8525i0(m8497O3);
                }
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
                c5155q4.m8536q(false);
                int m6301E = AbstractC3487a.m6301E(c5130d03.m8389f(), 0, AbstractC1148q.m2344g0(list2));
                Object m8497O4 = c5155q4.m8497O();
                if (m8497O4 == obj) {
                    m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                    c5155q4.m8525i0(m8497O4);
                }
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O4;
                C0013n c0013n = m2060b.f3458q;
                boolean m8520g3 = c5155q4.m8520g(c0013n);
                Object m8497O5 = c5155q4.m8497O();
                if (m8520g3 || m8497O5 == obj) {
                    m8497O5 = new C0004e(c0013n, interfaceC5122Z3, null);
                    c5155q4.m8525i0(m8497O5);
                }
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O5, c5155q4, c0013n);
                float f9 = ((z15 && c3679c.m6847i()) ? 0 : f8) + (c3679c.m6847i() ? 420 : c3679c.m6845g() ? 360 : c3679c.m6846h() ? 320 : 334);
                if (c3679c.m6847i()) {
                    c5155q4.m8506Y(1216584847);
                    Integer valueOf = Integer.valueOf(m6301E);
                    Boolean bool = (Boolean) interfaceC5122Z2.getValue();
                    bool.getClass();
                    c5155q4.m8506Y(-1224400529);
                    boolean m8524i2 = c5155q4.m8524i(list2) | c5155q4.m8520g(interfaceC5122Z2) | c5155q4.m8520g(c5130d03) | c5155q4.m8516e(m6301E);
                    Object m8497O6 = c5155q4.m8497O();
                    if (m8524i2 || m8497O6 == obj) {
                        c0966e = m2060b;
                        i17 = m6301E;
                        c5130d0 = c5130d03;
                        interfaceC5122Z = interfaceC5122Z2;
                        arrayList3 = arrayList4;
                        c4957z = new C4957Z(list2, i17, interfaceC5122Z, c5130d0, null);
                        c5155q4.m8525i0(c4957z);
                    } else {
                        i17 = m6301E;
                        c4957z = m8497O6;
                        c0966e = m2060b;
                        arrayList3 = arrayList4;
                        c5130d0 = c5130d03;
                        interfaceC5122Z = interfaceC5122Z2;
                    }
                    c5155q4.m8536q(false);
                    arrayList = arrayList3;
                    AbstractC5157r.m8588i(arrayList, valueOf, bool, (InterfaceC5044e) c4957z, c5155q4);
                    c5155q4.m8536q(false);
                    i13 = i17;
                } else {
                    c5130d0 = c5130d03;
                    interfaceC5122Z = interfaceC5122Z2;
                    arrayList = arrayList4;
                    c0966e = m2060b;
                    c5155q4.m8506Y(1216840256);
                    Integer valueOf2 = Integer.valueOf(c0966e.m2055o());
                    Boolean bool2 = (Boolean) interfaceC5122Z3.getValue();
                    bool2.getClass();
                    c5155q4.m8506Y(-1746271574);
                    boolean m8524i3 = c5155q4.m8524i(list2) | c5155q4.m8520g(interfaceC5122Z3) | c5155q4.m8520g(c0966e);
                    Object m8497O7 = c5155q4.m8497O();
                    if (m8524i3 || m8497O7 == obj) {
                        i13 = m6301E;
                        m8497O7 = new C4960a0(list2, c0966e, interfaceC5122Z3, null);
                        c5155q4.m8525i0(m8497O7);
                    } else {
                        i13 = m6301E;
                    }
                    c5155q4.m8536q(false);
                    AbstractC5157r.m8588i(arrayList, valueOf2, bool2, (InterfaceC5044e) m8497O7, c5155q4);
                    c5155q4.m8536q(false);
                }
                InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10165R, c5155q4);
                c5155q4.m8506Y(1849434622);
                Object m8497O8 = c5155q4.m8497O();
                if (m8497O8 == obj) {
                    m8497O8 = new C7368u();
                    c5155q4.m8525i0(m8497O8);
                }
                C7368u c7368u2 = (C7368u) m8497O8;
                c5155q4.m8536q(false);
                int m6301E2 = c3679c.m6847i() ? i13 : AbstractC3487a.m6301E(c0966e.m2055o(), 0, AbstractC1148q.m2344g0(list2));
                Boolean bool3 = (Boolean) m8606z.getValue();
                bool3.getClass();
                Integer valueOf3 = Integer.valueOf(m6301E2);
                InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z;
                c5155q4.m8506Y(-1224400529);
                C0966e c0966e2 = c0966e;
                boolean m8520g4 = ((i12 & 57344) == 16384) | c5155q4.m8520g(m8606z) | c5155q4.m8516e(m6301E2) | c5155q4.m8524i(list2);
                Object m8497O9 = c5155q4.m8497O();
                if (m8520g4 || m8497O9 == obj) {
                    arrayList2 = arrayList;
                    map3 = map5;
                    i14 = i12;
                    i15 = i13;
                    c5130d02 = c5130d0;
                    Object c4963b0 = new C4963b0(z15, m6301E2, list2, m8606z, c7368u2, null);
                    c7368u = c7368u2;
                    z10 = z15;
                    list2 = list2;
                    c5155q4.m8525i0(c4963b0);
                    m8497O9 = c4963b0;
                } else {
                    map3 = map5;
                    c7368u = c7368u2;
                    i14 = i12;
                    i15 = i13;
                    arrayList2 = arrayList;
                    z10 = z15;
                    c5130d02 = c5130d0;
                }
                c5155q4.m8536q(false);
                AbstractC5157r.m8588i(arrayList2, bool3, valueOf3, (InterfaceC5044e) m8497O9, c5155q4);
                C7735n c7735n2 = C7735n.f31624m;
                InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n2, 1.0f), c3679c.m6847i() ? c3679c.m6840b() : 0, 0.0f, 2), f9);
                if (c3679c.m6847i()) {
                    m3266b = AbstractC1523g.m3266b(18);
                    z11 = false;
                } else {
                    z11 = false;
                    m3266b = AbstractC1523g.m3266b(0);
                }
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(m10216g, m3266b);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, z11);
                int i21 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n = c5155q4.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m16047N);
                InterfaceC1392l.f4899d.getClass();
                InterfaceC5040a interfaceC5040a4 = C1390k.f4891b;
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(interfaceC5040a4);
                } else {
                    c5155q4.m8531l0();
                }
                C1386i c1386i5 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i5, c5155q4, m587e);
                C1386i c1386i6 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i6, c5155q4, m8533n);
                C1386i c1386i7 = C1390k.f4896g;
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i21))) {
                    AbstractC10303E.m16437A(i21, c5155q4, i21, c1386i7);
                }
                C1386i c1386i8 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i8, c5155q4, m13360c);
                C6076b c6076b2 = C6076b.f24403a;
                if (c3679c.m6847i()) {
                    c5155q4.m8506Y(823230704);
                    Media media = (Media) list2.get(i15);
                    String str2 = (String) c7368u.get(Integer.valueOf(((Media) list2.get(i15)).getId()));
                    int size = list2.size();
                    boolean z16 = z10;
                    boolean z17 = i15 > 0;
                    boolean z18 = i15 < AbstractC1148q.m2344g0(list2);
                    c5155q4.m8506Y(-1633490746);
                    boolean m8520g5 = c5155q4.m8520g(c5130d02) | c5155q4.m8516e(i15);
                    Object m8497O10 = c5155q4.m8497O();
                    if (m8520g5 || m8497O10 == obj) {
                        str = str2;
                        m8497O10 = new C4793r(i15, c5130d02, 1);
                        c5155q4.m8525i0(m8497O10);
                    } else {
                        str = str2;
                    }
                    InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O10;
                    c5155q4.m8536q(false);
                    c5155q4.m8506Y(-1746271574);
                    boolean m8520g6 = c5155q4.m8520g(c5130d02) | c5155q4.m8516e(i15) | c5155q4.m8524i(list2);
                    Object m8497O11 = c5155q4.m8497O();
                    if (m8520g6 || m8497O11 == obj) {
                        m8497O11 = new C4140d0(i15, list2, c5130d02, 1);
                        c5155q4.m8525i0(m8497O11);
                    }
                    InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O11;
                    boolean m16445I = AbstractC10303E.m16445I(c5155q4, false, 5004770, interfaceC5122Z4);
                    Object m8497O12 = c5155q4.m8497O();
                    if (m16445I || m8497O12 == obj) {
                        m8497O12 = new C4785j(4, interfaceC5122Z4);
                        c5155q4.m8525i0(m8497O12);
                    }
                    c5155q4.m8536q(false);
                    Map map6 = map3;
                    int i22 = i14 >> 6;
                    int i23 = (i22 & 14) | 196608 | (i22 & 112) | ((i14 >> 3) & 7168);
                    c1386i = c1386i6;
                    c1386i3 = c1386i7;
                    interfaceC5040a3 = interfaceC5040a4;
                    map3 = map6;
                    c6076b = c6076b2;
                    c1386i4 = c1386i5;
                    c7735n = c7735n2;
                    c1386i2 = c1386i8;
                    int i24 = i15;
                    m8168e(media, str, i24, size, interfaceC5042c, z17, z18, interfaceC5040a5, interfaceC5040a6, interfaceC5040a, f8, (InterfaceC5042c) m8497O12, z16, (Integer) map6.get(Integer.valueOf(((Media) list2.get(i15)).getId())), true, c5155q, ((i14 << 9) & 57344) | 12582912, i23, 0);
                    i16 = i24;
                    C5155q c5155q5 = c5155q;
                    r9 = 0;
                    c5155q5.m8536q(false);
                    z12 = z16;
                    c5155q2 = c5155q5;
                } else {
                    c7735n = c7735n2;
                    c6076b = c6076b2;
                    c1386i = c1386i6;
                    boolean z19 = z10;
                    c1386i2 = c1386i8;
                    i16 = i15;
                    c1386i3 = c1386i7;
                    interfaceC5040a3 = interfaceC5040a4;
                    c1386i4 = c1386i5;
                    c5155q4.m8506Y(824091853);
                    FillElement fillElement = AbstractC6079e.f24408c;
                    c5155q4.m8506Y(5004770);
                    boolean m8524i4 = c5155q4.m8524i(list);
                    Object m8497O13 = c5155q4.m8497O();
                    if (m8524i4 || m8497O13 == obj) {
                        m8497O13 = new C4914F(0, list);
                        c5155q4.m8525i0(m8497O13);
                    }
                    c5155q4.m8536q(false);
                    z12 = z19;
                    AbstractC12295c.m19525b(c0966e2, fillElement, null, null, 1, 0.0f, null, null, false, false, (InterfaceC5042c) m8497O13, null, null, AbstractC6929b.m12224b(-872842203, new C4966c0(list, c7368u, interfaceC5042c, interfaceC5040a, f8, z19, map3, c0966e2), c5155q4), c5155q4, 24624, 3072, 7148);
                    r9 = 0;
                    c5155q4.m8536q(false);
                    c5155q2 = c5155q4;
                }
                C7735n c7735n3 = c7735n;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(c6076b.mo590a(c7735n3, C7723b.f31606t), 0.0f, 0.0f, 0.0f, 10, 7);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(6), C7723b.f31608v, c5155q2, 6);
                int i25 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(interfaceC5040a3);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b);
                AbstractC5157r.m8579d0(c1386i, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i25))) {
                    AbstractC10303E.m16437A(i25, c5155q2, i25, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m13360c2);
                c5155q2.m8506Y(716464645);
                int size2 = list.size();
                int i26 = 0;
                while (i26 < size2) {
                    boolean z20 = i26 == (c3679c.m6847i() ? i16 : c0966e2.m2050j());
                    InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6079e.m10225p(AbstractC6079e.m10216g(c7735n3, 5), ((C6450e) AbstractC11371g.m18590a(z20 ? 18 : 5, AbstractC11365d.m18587r(220, r9, null, 6), "Hero page marker", c5155q2, 432, 8).getValue()).f25985m), AbstractC1523g.f5359a);
                    c5155q2.m8506Y(716482379);
                    long m17061c = z20 ? ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a : C10548x.m17061c(0.4f, C10548x.f44717e);
                    c5155q2.m8536q(r9);
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N2, m17061c, AbstractC10513V.f44630a), c5155q2, r9);
                    i26++;
                }
                AbstractC5147m.m8422A(c5155q2, r9, true, true);
                z13 = z12;
                map4 = map3;
                c5155q3 = c5155q2;
            } else {
                c5155q4.m8500S();
                z13 = z9;
                map4 = map2;
                c5155q3 = c5155q4;
            }
            C5154p0 m8541v2 = c5155q3.m8541v();
            if (m8541v2 != null) {
                m8541v2.f20721d = new C4908D(list, interfaceC5042c, interfaceC5040a, f8, z13, map4, i8, i9, 1);
                return;
            }
            return;
        }
        z9 = z8;
        i10 = i9 & 32;
        if (i10 == 0) {
        }
        i12 = i11;
        if ((74899 & i12) == 74898) {
        }
        if (i20 == 0) {
        }
        if (i10 != 0) {
        }
        if (!list2.isEmpty()) {
        }
    }

    /* renamed from: h */
    public static final void m8171h(InterfaceC7738q interfaceC7738q, C0377o c0377o, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        c5155q.m8509a0(2089757368);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if (((i10 | (c5155q.m8520g(c0377o) ? 32 : 16)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            boolean z8 = c0377o != null && AbstractC3923n0.m7113c();
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = AbstractC5852a.m9662a(10);
                c5155q.m8525i0(m8497O);
            }
            C1519c c1519c = (C1519c) m8497O;
            c5155q.m8536q(false);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(interfaceC7738q, c1519c);
            long j8 = C10548x.f44714b;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC3923n0.m7111a(m16047N, c0377o, C10548x.m17061c(0.22f, j8), 12), C10548x.m17061c(z8 ? 0.0f : 0.68f, j8), AbstractC10513V.f44630a), (float) 1.5d, C10548x.m17061c(0.9f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a), c1519c), 14, 7);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i12 = c5155q.f20740P;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c6928a.mo360e(C0269z0.f889a, c5155q, 54);
            c5155q.m8536q(true);
        }
        InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4572p(interfaceC7738q2, c0377o, c6928a, i8, i9);
        }
    }

    /* renamed from: i */
    public static final void m8172i(C4974f c4974f, C4956Y0 c4956y0, C4977g c4977g, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, Set set, Set set2, List list, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, C0396I c0396i, InterfaceC7738q interfaceC7738q, InterfaceC0251q0 interfaceC0251q0, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        C5112U c5112u;
        InterfaceC7738q interfaceC7738q3;
        c5155q.m8509a0(-1003311047);
        int i9 = i8 | (c5155q.m8524i(c4974f) ? 4 : 2) | (c5155q.m8524i(c4956y0) ? 32 : 16) | (c5155q.m8524i(c4977g) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c) ? 16384 : 8192) | (c5155q.m8524i(set) ? 131072 : 65536) | (c5155q.m8524i(set2) ? 1048576 : 524288) | (c5155q.m8524i(list) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5042c2) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5042c3) ? 536870912 : 268435456);
        int i10 = (c5155q.m8524i(interfaceC5042c4) ? (char) 4 : (char) 2) | (c5155q.m8520g(c0396i) ? ' ' : (char) 16) | 384 | (c5155q.m8520g(interfaceC0251q0) ? (char) 2048 : (char) 1024);
        if ((i9 & 306783379) == 306783378 && (i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q3 = interfaceC7738q;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                interfaceC7738q2 = C7735n.f31624m;
            } else {
                c5155q.m8500S();
                interfaceC7738q2 = interfaceC7738q;
            }
            c5155q.m8537r();
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            float f8 = ((C6450e) c5155q.m8530l(AbstractC3853Z.f14016c)).f25985m;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (m8497O == c5112u2) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m8497O;
            c5155q.m8536q(false);
            boolean z8 = c4977g.m8214c().contains(EnumC5007q.f20256q) && !list.isEmpty();
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u2) {
                c5112u = c5112u2;
                m8497O2 = new C4782g(7);
                c5155q.m8525i0(m8497O2);
            } else {
                c5112u = c5112u2;
            }
            c5155q.m8536q(false);
            C5112U c5112u3 = c5112u;
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O2, c5155q, 3072, 6);
            Integer valueOf = Integer.valueOf(list.size());
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(c4974f) | c5155q.m8524i(list);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == c5112u3) {
                m8497O3 = new C4969d0(c4974f, list, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(c4974f, valueOf, (InterfaceC5044e) m8497O3, c5155q);
            AbstractC12295c.m19524a(interfaceC7738q2.mo483j(AbstractC6079e.f24408c), null, false, AbstractC6929b.m12224b(-1159981277, new C4990k0(c3679c, c4974f, interfaceC0251q0, c4977g, z8, c4956y0, c0396i, f8, interfaceC5042c2, list, interfaceC5042c3, interfaceC5042c4, interfaceC5122Z, set, interfaceC5042c, set2, c3679c.m6847i() ? 16 : 9, interfaceC5040a, c10257p), c5155q), c5155q, 3072, 6);
            interfaceC7738q3 = interfaceC7738q2;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4940Q(c4974f, c4956y0, c4977g, interfaceC5040a, interfaceC5042c, set, set2, list, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, c0396i, interfaceC7738q3, interfaceC0251q0, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0170, code lost:
    
        if (r9 == r7) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8173j(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5042c interfaceC5042c5, InterfaceC5040a interfaceC5040a3, InterfaceC5040a interfaceC5040a4, InterfaceC5040a interfaceC5040a5, C3699w c3699w, C3702z c3702z, InterfaceC7738q interfaceC7738q, C4954X0 c4954x0, C5155q c5155q, int i8) {
        C5112U c5112u;
        ?? r12;
        C4954X0 c4954x02;
        int i9;
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2;
        C5112U c5112u2;
        Object obj;
        boolean z8;
        InterfaceC5122Z interfaceC5122Z;
        Object obj2;
        C0377o c0377o;
        InterfaceC7738q interfaceC7738q3;
        C4954X0 c4954x03;
        C4974f c4974f;
        List list;
        C5155q c5155q3;
        boolean z9;
        C4954X0 c4954x04;
        C5154p0 m8541v;
        boolean z10;
        C5155q c5155q4;
        boolean z11;
        Object obj3;
        C5155q c5155q5 = c5155q;
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        AbstractC5444k.m9028h(interfaceC5042c2, "onWatchNow");
        AbstractC5444k.m9028h(interfaceC5042c3, "onResume");
        AbstractC5444k.m9028h(interfaceC5042c4, "onOpenDetails");
        AbstractC5444k.m9028h(interfaceC5040a, "onSearchClick");
        AbstractC5444k.m9028h(interfaceC5040a2, "onScheduleClick");
        AbstractC5444k.m9028h(interfaceC5042c5, "onGenreClick");
        AbstractC5444k.m9028h(interfaceC5040a3, "onNotificationsClick");
        AbstractC5444k.m9028h(interfaceC5040a4, "onRandomClick");
        c5155q5.m8509a0(947918024);
        int i10 = i8 | (c5155q5.m8524i(interfaceC5042c) ? 4 : 2) | (c5155q5.m8524i(interfaceC5042c3) ? 256 : 128) | (c5155q5.m8524i(interfaceC5042c4) ? 2048 : 1024) | (c5155q5.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q5.m8524i(interfaceC5040a2) ? 131072 : 65536) | (c5155q5.m8524i(interfaceC5042c5) ? 1048576 : 524288) | (c5155q5.m8524i(interfaceC5040a3) ? 8388608 : 4194304) | (c5155q5.m8524i(interfaceC5040a4) ? 67108864 : 33554432) | (c5155q5.m8524i(interfaceC5040a5) ? 536870912 : 268435456);
        int i11 = (c5155q5.m8520g(c3699w) ? 4 : 2) | (c5155q5.m8520g(c3702z) ? 32 : 16) | 1408;
        if ((i10 & 306783363) == 306783362 && (i11 & 1171) == 1170 && c5155q5.m8487E()) {
            c5155q5.m8500S();
            interfaceC7738q3 = interfaceC7738q;
            c4954x03 = c4954x0;
        } else {
            c5155q5.m8502U();
            int i12 = i8 & 1;
            C5112U c5112u3 = C5145l.f20694a;
            if (i12 == 0 || c5155q5.m8485C()) {
                C7735n c7735n = C7735n.f31624m;
                c5155q5.m8507Z(1729797275);
                InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q5);
                if (m5542a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                c5112u = c5112u3;
                r12 = 0;
                AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C4954X0.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                C5155q c5155q6 = c5155q;
                c5155q6.m8536q(false);
                c4954x02 = (C4954X0) m7883a0;
                i9 = i11 & (-7169);
                interfaceC7738q2 = c7735n;
                c5155q2 = c5155q6;
            } else {
                c5155q5.m8500S();
                i9 = i11 & (-7169);
                interfaceC7738q2 = interfaceC7738q;
                c4954x02 = c4954x0;
                c5112u = c5112u3;
                r12 = 0;
                c5155q2 = c5155q5;
            }
            c5155q2.m8537r();
            c5155q2.m8506Y(5004770);
            boolean m8524i = c5155q2.m8524i(c4954x02);
            Object m8497O = c5155q2.m8497O();
            if (m8524i) {
                c5112u2 = c5112u;
            } else {
                c5112u2 = c5112u;
                obj = m8497O;
            }
            C4923I c4923i = new C4923I(c4954x02, r12);
            c5155q2.m8525i0(c4923i);
            obj = c4923i;
            c5155q2.m8536q(r12);
            AbstractC3489c.m6467k(c3702z, (InterfaceC5040a) obj, c5155q2, (i9 >> 3) & 14);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c4954x02.f19910d, c5155q2);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c4954x02.f19916j, c5155q2);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(c4954x02.f19921o, c5155q2);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(c4954x02.f19923q, c5155q2);
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(c4954x02.f19912f, c5155q2);
            InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(c4954x02.f19928v, c5155q2);
            C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            InterfaceC5122Z m8606z7 = AbstractC5157r.m8606z(C2880c2.f10273k2, c5155q2);
            String str = (String) m8606z7.getValue();
            boolean m6847i = c3679c.m6847i();
            c5155q2.m8506Y(-1633490746);
            boolean m8520g = c5155q2.m8520g(str) | c5155q2.m8522h(m6847i);
            Object m8497O2 = c5155q2.m8497O();
            Object obj4 = m8497O2;
            if (m8520g || m8497O2 == c5112u2) {
                List list2 = C4977g.f20051c;
                C4977g m13600o = AbstractC7972S3.m13600o((String) m8606z7.getValue(), c3679c.m6847i());
                c5155q2.m8525i0(m13600o);
                obj4 = m13600o;
            }
            C4977g c4977g = (C4977g) obj4;
            c5155q2.m8536q(false);
            Object[] objArr = new Object[0];
            c5155q2.m8506Y(1849434622);
            Object m8497O3 = c5155q2.m8497O();
            Object obj5 = m8497O3;
            if (m8497O3 == c5112u2) {
                C4782g c4782g = new C4782g(8);
                c5155q2.m8525i0(c4782g);
                obj5 = c4782g;
            }
            c5155q2.m8536q(false);
            C5112U c5112u4 = c5112u2;
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) obj5, c5155q2, 3072, 6);
            c5155q2.m8506Y(416203210);
            if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                c5155q2.m8506Y(5004770);
                boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z2);
                Object m8497O4 = c5155q2.m8497O();
                Object obj6 = m8497O4;
                if (m8520g2 || m8497O4 == c5112u4) {
                    C4770F c4770f = new C4770F(4, interfaceC5122Z2);
                    c5155q2.m8525i0(c4770f);
                    obj6 = c4770f;
                }
                z8 = false;
                c5155q2.m8536q(false);
                AbstractC1302e.m2717a((InterfaceC5040a) obj6, c5155q2, 0);
            } else {
                z8 = false;
            }
            c5155q2.m8536q(z8);
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object m8497O5 = c5155q2.m8497O();
            Object obj7 = m8497O5;
            if (m8497O5 == c5112u4) {
                obj7 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
            }
            C10207e c10207e = ((C5171y) obj7).f20858m;
            c5155q2.m8506Y(1849434622);
            Object m8497O6 = c5155q2.m8497O();
            C5112U c5112u5 = C5112U.f20651r;
            Object obj8 = m8497O6;
            if (m8497O6 == c5112u4) {
                C5136g0 m8564S = AbstractC5157r.m8564S(Boolean.FALSE, c5112u5);
                c5155q2.m8525i0(m8564S);
                obj8 = m8564S;
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj8;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            Object obj9 = m507h;
            if (m507h == c5112u4) {
                C5136g0 m8564S2 = AbstractC5157r.m8564S(null, c5112u5);
                c5155q2.m8525i0(m8564S2);
                obj9 = m8564S2;
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) obj9;
            c5155q2.m8536q(false);
            C0900B c0900b = C0900B.f3255a;
            c5155q2.m8506Y(1849434622);
            Object m8497O7 = c5155q2.m8497O();
            Object obj10 = m8497O7;
            if (m8497O7 == c5112u4) {
                C5014s0 c5014s0 = new C5014s0();
                c5155q2.m8525i0(c5014s0);
                obj10 = c5014s0;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) obj10, c5155q2, c0900b);
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) m8606z.getValue();
            c5155q2.m8506Y(-1746271574);
            boolean m8520g3 = c5155q2.m8520g(m8606z);
            Object m8497O8 = c5155q2.m8497O();
            if (m8520g3 || m8497O8 == c5112u4) {
                interfaceC5122Z = interfaceC5122Z2;
                C5017t0 c5017t0 = new C5017t0(interfaceC5122Z3, interfaceC5122Z4, m8606z, null);
                c5155q2.m8525i0(c5017t0);
                obj2 = c5017t0;
            } else {
                interfaceC5122Z = interfaceC5122Z2;
                obj2 = m8497O8;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) obj2, c5155q2, interfaceC3532w);
            c5155q2.m8506Y(416248858);
            if (c3679c.m6847i()) {
                InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) m8606z.getValue();
                if (interfaceC3532w2 instanceof C3530u) {
                    c5155q2.m8506Y(18854221);
                    if (((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                        c5155q2.m8506Y(18884229);
                        String str2 = (String) interfaceC5122Z4.getValue();
                        c5155q2.m8506Y(5004770);
                        boolean m8524i2 = c5155q2.m8524i(c4954x02);
                        Object m8497O9 = c5155q2.m8497O();
                        Object obj11 = m8497O9;
                        if (m8524i2 || m8497O9 == c5112u4) {
                            C4923I c4923i2 = new C4923I(c4954x02, 1);
                            c5155q2.m8525i0(c4923i2);
                            obj11 = c4923i2;
                        }
                        InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) obj11;
                        c5155q2.m8536q(false);
                        c5155q2.m8506Y(-1746271574);
                        boolean m8524i3 = c5155q2.m8524i(c10207e) | c5155q2.m8524i(context);
                        Object m8497O10 = c5155q2.m8497O();
                        if (m8524i3 || m8497O10 == c5112u4) {
                            z11 = false;
                            C4938P c4938p = new C4938P(c10207e, context, interfaceC5122Z4, false ? 1 : 0);
                            c5155q2.m8525i0(c4938p);
                            obj3 = c4938p;
                        } else {
                            z11 = false;
                            obj3 = m8497O10;
                        }
                        c5155q2.m8536q(z11);
                        C5155q c5155q7 = c5155q2;
                        m8177n(str2, interfaceC5040a6, (InterfaceC5040a) obj3, AbstractC6075a.m10201l(interfaceC7738q2, 0.0f, AbstractC3853Z.f14019f, 0.0f, 0.0f, 13), c5155q7, 0);
                        C5155q c5155q8 = c5155q7;
                        c5155q8.m8536q(false);
                        z10 = false;
                        c5155q4 = c5155q8;
                    } else {
                        c5155q2.m8506Y(19589913);
                        z10 = false;
                        AbstractC3488b.m6396g(0, 2, c5155q2, AbstractC6075a.m10201l(interfaceC7738q2, 0.0f, AbstractC3853Z.f14019f, 0.0f, 0.0f, 13), null);
                        c5155q2.m8536q(false);
                        c5155q4 = c5155q2;
                    }
                    c5155q4.m8536q(z10);
                    c4954x04 = c4954x02;
                    c5155q3 = c5155q4;
                } else {
                    if (!(interfaceC3532w2 instanceof C3529t)) {
                        C5155q c5155q9 = c5155q2;
                        InterfaceC7738q interfaceC7738q4 = interfaceC7738q2;
                        if (!(interfaceC3532w2 instanceof C3531v)) {
                            throw AbstractC0165m.m411w(416249674, c5155q9, false);
                        }
                        c5155q9.m8506Y(416285035);
                        boolean booleanValue = ((Boolean) m8606z2.getValue()).booleanValue();
                        c5155q9.m8506Y(5004770);
                        boolean m8524i4 = c5155q9.m8524i(c4954x02);
                        Object m8497O11 = c5155q9.m8497O();
                        if (m8524i4 || m8497O11 == c5112u4) {
                            m8497O11 = new C0367e(c4954x02);
                            c5155q9.m8525i0(m8497O11);
                        }
                        c5155q9.m8536q(false);
                        interfaceC7738q2 = interfaceC7738q4;
                        c5155q3 = c5155q9;
                        z9 = false;
                        c4954x04 = c4954x02;
                        AbstractC3980y2.m7129a(booleanValue, (InterfaceC5040a) ((AbstractC5442i) m8497O11), interfaceC7738q4.mo483j(AbstractC6079e.f24408c), AbstractC3853Z.f14019f, 0.0f, null, AbstractC6929b.m12224b(464241889, new C4993l0((C3531v) interfaceC3532w2, c4954x02, c4977g, interfaceC5042c, interfaceC5042c3, interfaceC5042c4, c3699w, m8606z5, m8606z6, m8606z3), c5155q3), c5155q3, 1575936, 48);
                        c5155q3.m8536q(false);
                        c5155q3.m8536q(z9);
                        m8541v = c5155q3.m8541v();
                        if (m8541v == null) {
                            m8541v.f20721d = new C4940Q(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC5040a, interfaceC5040a2, interfaceC5042c5, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, c3699w, c3702z, interfaceC7738q2, c4954x04, i8, 0);
                            return;
                        }
                        return;
                    }
                    c5155q2.m8506Y(416278579);
                    C3172c c3172c = ((C3529t) interfaceC3532w2).f12818a;
                    c5155q2.m8506Y(5004770);
                    boolean m8524i5 = c5155q2.m8524i(c4954x02);
                    Object m8497O12 = c5155q2.m8497O();
                    Object obj12 = m8497O12;
                    if (m8524i5 || m8497O12 == c5112u4) {
                        C5002o0 c5002o0 = new C5002o0(c4954x02);
                        c5155q2.m8525i0(c5002o0);
                        obj12 = c5002o0;
                    }
                    c5155q2.m8536q(false);
                    AbstractC3488b.m6394f(c3172c, (InterfaceC5040a) obj12, AbstractC6075a.m10201l(interfaceC7738q2, 0.0f, AbstractC3853Z.f14019f, 0.0f, 0.0f, 13), c5155q2, 0, 0);
                    C5155q c5155q10 = c5155q2;
                    c5155q10.m8536q(false);
                    interfaceC7738q2 = interfaceC7738q2;
                    c4954x04 = c4954x02;
                    c5155q3 = c5155q10;
                }
                z9 = false;
                c5155q3.m8536q(z9);
                m8541v = c5155q3.m8541v();
                if (m8541v == null) {
                }
            } else {
                C4954X0 c4954x05 = c4954x02;
                C5155q c5155q11 = c5155q2;
                int i13 = 1;
                c5155q11.m8536q(false);
                C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q11);
                InterfaceC3532w interfaceC3532w3 = (InterfaceC3532w) m8606z.getValue();
                C3531v c3531v = interfaceC3532w3 instanceof C3531v ? (C3531v) interfaceC3532w3 : null;
                boolean z12 = (c3531v == null || (c4974f = (C4974f) c3531v.f12820a) == null || (list = c4974f.f20030a) == null || !(list.isEmpty() ^ true)) ? false : true;
                boolean m7114d = AbstractC3923n0.m7114d(EnumC2947w.f10645q, c5155q11);
                c5155q11.m8506Y(416345049);
                if (m7114d) {
                    c5155q11.m8506Y(1849434622);
                    Object m8497O13 = c5155q11.m8497O();
                    if (m8497O13 == c5112u4) {
                        m8497O13 = new C0377o();
                        c5155q11.m8525i0(m8497O13);
                    }
                    c5155q11.m8536q(false);
                    c0377o = (C0377o) m8497O13;
                } else {
                    c0377o = null;
                }
                c5155q11.m8536q(false);
                c5155q11.m8506Y(5004770);
                boolean m8522h = c5155q11.m8522h(z12);
                Object m8497O14 = c5155q11.m8497O();
                if (m8522h || m8497O14 == c5112u4) {
                    m8497O14 = AbstractC5157r.m8552G(new C3391h2(z12, m974a, i13));
                    c5155q11.m8525i0(m8497O14);
                }
                c5155q11.m8536q(false);
                AbstractC4397n2.m7496a(AbstractC7501g.m13013b(interfaceC7738q2), AbstractC6929b.m12224b(1263846276, new C4996m0(c3679c, interfaceC5040a5, interfaceC5040a3, interfaceC5040a4, interfaceC5040a, interfaceC5040a2, interfaceC5042c5, c0377o, (InterfaceC5113U0) m8497O14, 1), c5155q11), null, null, null, 0, AbstractC7501g.m13016e(c5155q11), 0L, null, AbstractC6929b.m12224b(396052569, new C5008q0(c4954x05, c10207e, context, c0377o, m8606z, interfaceC5122Z3, interfaceC5122Z4, m8606z2, c4977g, interfaceC5122Z, interfaceC5042c, interfaceC5042c3, interfaceC5042c4, m974a, m8606z5, m8606z3, m8606z4, m8606z6), c5155q), c5155q, 805306416, 444);
                interfaceC7738q3 = interfaceC7738q2;
                c4954x03 = c4954x05;
            }
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C4940Q(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC5040a, interfaceC5040a2, interfaceC5042c5, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, c3699w, c3702z, interfaceC7738q3, c4954x03, i8, 1);
        }
    }

    /* renamed from: k */
    public static final void m8174k(final boolean z8, final InterfaceC5040a interfaceC5040a, final boolean z9, boolean z10, String str, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final InterfaceC5040a interfaceC5040a5, final InterfaceC5042c interfaceC5042c, final C0377o c0377o, C5155q c5155q, final int i8, final int i9) {
        int i10;
        final boolean z11;
        String str2;
        int i11;
        final String str3;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(interfaceC5040a, "onSecretToggle");
        AbstractC5444k.m9028h(interfaceC5040a2, "onNotificationsClick");
        AbstractC5444k.m9028h(interfaceC5040a3, "onRandomClick");
        AbstractC5444k.m9028h(interfaceC5040a4, "onSearchClick");
        AbstractC5444k.m9028h(interfaceC5040a5, "onScheduleClick");
        AbstractC5444k.m9028h(interfaceC5042c, "onGenreClick");
        c5155q2.m8509a0(1678129230);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i12 = i10 | (c5155q2.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q2.m8522h(z9) ? 256 : 128);
        int i13 = i9 & 8;
        if (i13 != 0) {
            i12 |= 3072;
            z11 = z10;
        } else if ((i8 & 3072) == 0) {
            z11 = z10;
            i12 |= c5155q2.m8522h(z11) ? 2048 : 1024;
        } else {
            z11 = z10;
        }
        int i14 = i9 & 16;
        if (i14 != 0) {
            i11 = i12 | 24576;
            str2 = str;
        } else {
            str2 = str;
            i11 = i12 | (c5155q2.m8520g(str2) ? 16384 : 8192);
        }
        if ((i8 & 196608) == 0) {
            i11 |= c5155q2.m8524i(interfaceC5040a2) ? 131072 : 65536;
        }
        int i15 = i11 | (c5155q2.m8524i(interfaceC5040a3) ? 1048576 : 524288);
        if ((i8 & 100663296) == 0) {
            i15 |= c5155q2.m8524i(interfaceC5040a5) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i15 |= c5155q2.m8524i(interfaceC5042c) ? 536870912 : 268435456;
        }
        int i16 = c5155q2.m8520g(c0377o) ? 4 : 2;
        if ((i15 & 302589075) == 302589074 && (i16 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            str3 = str2;
        } else {
            if (i13 != 0) {
                z11 = false;
            }
            if (i14 != 0) {
                str2 = null;
            }
            String str4 = str2;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m7047a = AbstractC3783H0.m7047a(AbstractC6079e.m10214e(c7735n, 1.0f), z9, c0377o, c5155q2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i17 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m7047a);
            InterfaceC1392l.f4899d.getClass();
            int i18 = i15;
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C6928a m12224b = AbstractC6929b.m12224b(17334620, new C5023v0(z8, z11, interfaceC5040a), c5155q2);
            C6928a m12224b2 = AbstractC6929b.m12224b(-294293689, new C5032y0(interfaceC5040a2, interfaceC5040a3, interfaceC5040a5, z11), c5155q2);
            float f8 = AbstractC4267K3.f16092a;
            AbstractC4434v.m7513b(m12224b, null, null, m12224b2, 0.0f, null, AbstractC4267K3.m7412a(C10548x.f44720h, c5155q2), c5155q, 3078, 182);
            c5155q2 = c5155q;
            m8166c(interfaceC5042c, str4, AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 0.0f, 12, 7), c0377o, c5155q2, ((i18 >> 27) & 14) | 384 | ((i18 >> 9) & 112) | ((i16 << 9) & 7168));
            c5155q2.m8536q(true);
            str3 = str4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: V4.O
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    C0377o c0377o2 = c0377o;
                    AbstractC4912E0.m8174k(z8, interfaceC5040a, z9, z11, str3, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5042c, c0377o2, (C5155q) obj, m8587h0, i9);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0259, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r11.m8497O(), java.lang.Integer.valueOf(r7)) == false) goto L144;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8175l(final String str, final List list, final InterfaceC5042c interfaceC5042c, final float f8, boolean z8, InterfaceC5040a interfaceC5040a, boolean z9, InterfaceC5040a interfaceC5040a2, int i8, float f9, final InterfaceC7738q interfaceC7738q, boolean z10, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C5155q c5155q, final int i9, final int i10, final int i11) {
        boolean z11;
        int i12;
        InterfaceC5040a interfaceC5040a3;
        int i13;
        int i14;
        int i15;
        InterfaceC5042c interfaceC5042c4;
        C5112U c5112u;
        int i16;
        InterfaceC5042c interfaceC5042c5;
        C7728g c7728g;
        InterfaceC5042c interfaceC5042c6;
        C7735n c7735n;
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        C1386i c1386i4;
        C1388j c1388j;
        boolean z12;
        int i17;
        int i18;
        C5112U c5112u2;
        ?? r02;
        C3679c c3679c;
        C5155q c5155q2;
        final boolean z13;
        final boolean z14;
        boolean z15;
        C0253r0 c0253r0;
        InterfaceC5040a interfaceC5040a4;
        C0396I c0396i;
        C5155q c5155q3;
        final boolean z16;
        final InterfaceC5040a interfaceC5040a5;
        final float f10;
        final boolean z17;
        final boolean z18;
        final InterfaceC5040a interfaceC5040a6;
        final int i19;
        final InterfaceC5042c interfaceC5042c7;
        final InterfaceC5042c interfaceC5042c8;
        InterfaceC5040a interfaceC5040a7;
        C5155q c5155q4;
        int i20;
        C5112U c5112u3;
        ArrayList arrayList;
        InterfaceC5040a interfaceC5040a8;
        boolean z19;
        C5155q c5155q5;
        InterfaceC5042c interfaceC5042c9 = interfaceC5042c;
        C5155q c5155q6 = c5155q;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(list, "media");
        AbstractC5444k.m9028h(interfaceC5042c9, "onAnimeClick");
        c5155q6.m8509a0(1942956831);
        int i21 = i9 | (c5155q6.m8520g(str) ? 4 : 2) | (c5155q6.m8524i(list) ? 32 : 16) | (c5155q6.m8524i(interfaceC5042c9) ? 256 : 128) | (c5155q6.m8514d(f8) ? 2048 : 1024);
        int i22 = i11 & 16;
        if (i22 != 0) {
            i12 = i21 | 24576;
            z11 = z8;
        } else {
            z11 = z8;
            i12 = i21 | (c5155q6.m8522h(z11) ? 16384 : 8192);
        }
        int i23 = i11 & 32;
        if (i23 != 0) {
            i13 = i12 | 196608;
            interfaceC5040a3 = interfaceC5040a;
        } else {
            interfaceC5040a3 = interfaceC5040a;
            i13 = i12 | (c5155q6.m8524i(interfaceC5040a3) ? 131072 : 65536);
        }
        int i24 = i11 & 64;
        int i25 = i24 != 0 ? i13 | 1572864 : i13 | (c5155q6.m8522h(z9) ? 1048576 : 524288);
        int i26 = i11 & 128;
        int i27 = i26 != 0 ? i25 | 12582912 : i25 | (c5155q6.m8524i(interfaceC5040a2) ? 8388608 : 4194304);
        int i28 = i11 & 256;
        if (i28 != 0) {
            i15 = i27 | 100663296;
            i14 = i8;
        } else {
            i14 = i8;
            i15 = i27 | (c5155q6.m8516e(i14) ? 67108864 : 33554432);
        }
        int i29 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        int i30 = i29 != 0 ? i15 | 805306368 : i15 | (c5155q6.m8514d(f9) ? 536870912 : 268435456);
        int i31 = i10 | (c5155q6.m8520g(interfaceC7738q) ? 4 : 2);
        int i32 = i11 & 2048;
        if (i32 != 0) {
            i31 |= 48;
        } else if ((i10 & 48) == 0) {
            i31 |= c5155q6.m8522h(z10) ? 32 : 16;
        }
        int i33 = i31;
        int i34 = i11 & 4096;
        int i35 = i34 != 0 ? i33 | 384 : i33 | (c5155q6.m8524i(interfaceC5042c2) ? 256 : 128);
        int i36 = 8192 & i11;
        int i37 = i36 != 0 ? i35 | 3072 : i35 | (c5155q6.m8524i(interfaceC5042c3) ? 2048 : 1024);
        if ((i30 & 306783379) == 306783378 && (i37 & 1171) == 1170 && c5155q6.m8487E()) {
            c5155q6.m8500S();
            z16 = z9;
            interfaceC5040a5 = interfaceC5040a2;
            f10 = f9;
            z17 = z10;
            interfaceC5042c7 = interfaceC5042c2;
            z18 = z11;
            i19 = i14;
            interfaceC5040a6 = interfaceC5040a3;
            interfaceC5042c8 = interfaceC5042c3;
            c5155q5 = c5155q6;
        } else {
            if (i22 != 0) {
                z11 = false;
            }
            if (i23 != 0) {
                interfaceC5040a3 = null;
            }
            boolean z20 = i24 != 0 ? false : z9;
            InterfaceC5040a interfaceC5040a9 = i26 != 0 ? null : interfaceC5040a2;
            if (i28 != 0) {
                i14 = 3;
            }
            float f11 = i29 != 0 ? 9 : f9;
            boolean z21 = i32 != 0 ? false : z10;
            C5112U c5112u4 = C5145l.f20694a;
            if (i34 != 0) {
                c5155q6.m8506Y(1849434622);
                Object m8497O = c5155q6.m8497O();
                if (m8497O == c5112u4) {
                    m8497O = C5035z0.f20437n;
                    c5155q6.m8525i0(m8497O);
                }
                interfaceC5042c4 = (InterfaceC5042c) m8497O;
                c5155q6.m8536q(false);
            } else {
                interfaceC5042c4 = interfaceC5042c2;
            }
            InterfaceC5042c interfaceC5042c10 = i36 != 0 ? null : interfaceC5042c3;
            C3679c c3679c2 = (C3679c) c5155q6.m8530l(AbstractC3682f.f13371a);
            boolean z22 = z20;
            C7735n c7735n2 = C7735n.f31624m;
            int i38 = i37;
            int i39 = i14;
            InterfaceC5042c interfaceC5042c11 = interfaceC5042c4;
            InterfaceC7738q m7100d = AbstractC3918m0.m7100d(AbstractC6079e.m10214e(c7735n2, 1.0f), ((C4370i0) c5155q6.m8530l(AbstractC4380k0.f16860a)).f16768a);
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g2 = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g2, c5155q6, 0);
            int i40 = c5155q6.f20740P;
            int i41 = i30;
            InterfaceC5142j0 m8533n = c5155q6.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q6, m7100d);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q6.m8513c0();
            boolean z23 = z11;
            if (c5155q6.f20739O) {
                c5155q6.m8532m(c1388j2);
            } else {
                c5155q6.m8531l0();
            }
            C1386i c1386i5 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i5, c5155q6, m591a);
            C1386i c1386i6 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i6, c5155q6, m8533n);
            C1386i c1386i7 = C1390k.f4896g;
            InterfaceC5042c interfaceC5042c12 = interfaceC5042c10;
            if (c5155q6.f20739O) {
                c5112u = c5112u4;
            } else {
                c5112u = c5112u4;
            }
            AbstractC10303E.m16437A(i40, c5155q6, i40, c1386i7);
            C1386i c1386i8 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i8, c5155q6, m13360c);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n2, 1.0f), c3679c2.m6840b(), 0.0f, 2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f812g, C7723b.f31609w, c5155q6, 54);
            int i42 = c5155q6.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q6.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q6, m10199j);
            c5155q6.m8513c0();
            InterfaceC5040a interfaceC5040a10 = interfaceC5040a3;
            if (c5155q6.f20739O) {
                c5155q6.m8532m(c1388j2);
            } else {
                c5155q6.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q6, m589b);
            AbstractC5157r.m8579d0(c1386i6, c5155q6, m8533n2);
            if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i42))) {
                AbstractC10303E.m16437A(i42, c5155q6, i42, c1386i7);
            }
            AbstractC5157r.m8579d0(c1386i8, c5155q6, m13360c2);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            m8176m(str, interfaceC7738q, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c5155q6, (i41 & 14) | ((i38 << 3) & 112));
            c5155q6.m8506Y(2032264390);
            if (interfaceC5040a10 != null) {
                C3693q m6858c = AbstractC3692p.m6858c(c5155q6);
                C4228D m6860b = m6858c.m6860b(AbstractC4233E.m7393h(c5155q6));
                i16 = i39;
                interfaceC5042c5 = interfaceC5042c11;
                interfaceC5042c6 = interfaceC5042c12;
                c1386i = c1386i6;
                c1386i2 = c1386i7;
                z12 = z22;
                c1386i3 = c1386i5;
                c3679c = c3679c2;
                c7728g = c7728g2;
                c7735n = c7735n2;
                c1386i4 = c1386i8;
                c1388j = c1388j2;
                i17 = i38;
                i18 = i41;
                c5112u2 = c5112u;
                r02 = 0;
                C5155q c5155q7 = c5155q6;
                AbstractC4362g2.m7470e(interfaceC5040a10, AbstractC3692p.m6856a(c7735n2, m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q6, 6, 4), false, null, m6860b, null, AbstractC6929b.m12224b(-1260575443, new C3014J(5, z23), c5155q6), c5155q7, ((i41 >> 15) & 14) | 805306368, 492);
                c5155q2 = c5155q7;
            } else {
                i16 = i39;
                interfaceC5042c5 = interfaceC5042c11;
                c7728g = c7728g2;
                interfaceC5042c6 = interfaceC5042c12;
                c7735n = c7735n2;
                c1386i = c1386i6;
                c1386i2 = c1386i7;
                c1386i3 = c1386i5;
                c1386i4 = c1386i8;
                c1388j = c1388j2;
                z12 = z22;
                i17 = i38;
                i18 = i41;
                c5112u2 = c5112u;
                r02 = 0;
                c3679c = c3679c2;
                c5155q2 = c5155q6;
            }
            c5155q2.m8536q(r02);
            c5155q2.m8536q(true);
            if (z23) {
                c5155q2.m8506Y(626992011);
                int i43 = i16;
                ArrayList m2293E0 = AbstractC1147p.m2293E0(list, i43);
                C7735n c7735n3 = c7735n;
                float f12 = 1.0f;
                InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, 8, 1);
                C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(f11), c7728g, c5155q2, r02);
                int i44 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10199j2);
                C6491A c6491a = c5155q2.f20741a;
                if (!AbstractC0165m.m385H(c6491a)) {
                    AbstractC5157r.m8558M();
                    throw null;
                }
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m591a2);
                AbstractC5157r.m8579d0(c1386i, c5155q2, m8533n3);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i44))) {
                    AbstractC10303E.m16437A(i44, c5155q2, i44, c1386i2);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c3);
                c5155q2.m8506Y(416673943);
                int size = m2293E0.size();
                int i45 = 0;
                int i46 = 0;
                while (i45 < size) {
                    Object obj = m2293E0.get(i45);
                    int i47 = i45 + 1;
                    int i48 = i46 + 1;
                    if (i46 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    List list2 = (List) obj;
                    InterfaceC7738q m10199j3 = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n3, f12), c3679c.m6840b(), 0.0f, 2);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f11), C7723b.f31608v, c5155q2, 0);
                    int i49 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10199j3);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    if (!AbstractC0165m.m385H(c6491a)) {
                        AbstractC5157r.m8558M();
                        throw null;
                    }
                    c5155q2.m8513c0();
                    C6491A c6491a2 = c6491a;
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j3);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n4);
                    C1386i c1386i9 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i49))) {
                        AbstractC10303E.m16437A(i49, c5155q2, i49, c1386i9);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c4);
                    C0269z0 c0269z0 = C0269z0.f889a;
                    c5155q2.m8506Y(-930113878);
                    int i50 = 0;
                    for (Object obj2 : list2) {
                        int i51 = i50 + 1;
                        if (i50 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        Media media = (Media) obj2;
                        int i52 = i43;
                        InterfaceC7738q mo536a = c0269z0.mo536a(c7735n3, 1.0f, true);
                        InterfaceC5042c interfaceC5042c13 = interfaceC5042c5;
                        String str2 = (String) interfaceC5042c13.mo350c(media);
                        int i53 = (i46 * i52) + i50 + 1;
                        c5155q2.m8506Y(-930097443);
                        InterfaceC5042c interfaceC5042c14 = interfaceC5042c6;
                        if (interfaceC5042c14 == null) {
                            i20 = size;
                            arrayList = m2293E0;
                            interfaceC5040a8 = null;
                            c5112u3 = c5112u2;
                            z19 = false;
                        } else {
                            c5155q2.m8506Y(-1633490746);
                            boolean m8520g = c5155q2.m8520g(interfaceC5042c14) | c5155q2.m8524i(media);
                            i20 = size;
                            Object m8497O2 = c5155q2.m8497O();
                            if (m8520g) {
                                c5112u3 = c5112u2;
                            } else {
                                c5112u3 = c5112u2;
                                if (m8497O2 != c5112u3) {
                                    arrayList = m2293E0;
                                    interfaceC5040a8 = (InterfaceC5040a) m8497O2;
                                    z19 = false;
                                    c5155q2.m8536q(false);
                                }
                            }
                            arrayList = m2293E0;
                            m8497O2 = new C4161k0(interfaceC5042c14, media, 2);
                            c5155q2.m8525i0(m8497O2);
                            interfaceC5040a8 = (InterfaceC5040a) m8497O2;
                            z19 = false;
                            c5155q2.m8536q(false);
                        }
                        c5155q2.m8536q(z19);
                        c5155q2.m8506Y(-1633490746);
                        InterfaceC5040a interfaceC5040a11 = interfaceC5040a8;
                        int i54 = i18;
                        interfaceC5042c6 = interfaceC5042c14;
                        boolean m8524i = ((i54 & 896) == 256) | c5155q2.m8524i(media);
                        Object m8497O3 = c5155q2.m8497O();
                        if (m8524i || m8497O3 == c5112u3) {
                            m8497O3 = new C4161k0(interfaceC5042c9, media, 3);
                            c5155q2.m8525i0(m8497O3);
                        }
                        c5155q2.m8536q(false);
                        i18 = i54;
                        C7735n c7735n4 = c7735n3;
                        interfaceC5042c5 = interfaceC5042c13;
                        boolean z24 = z21;
                        AbstractC3902j.m7090b(media, (InterfaceC5040a) m8497O3, mo536a, z24, str2, interfaceC5040a11, Integer.valueOf(i53), c5155q2, (i17 << 6) & 7168, 0);
                        c5112u2 = c5112u3;
                        m2293E0 = arrayList;
                        size = i20;
                        i50 = i51;
                        i43 = i52;
                        z21 = z24;
                        c7735n3 = c7735n4;
                        interfaceC5042c9 = interfaceC5042c;
                    }
                    int i55 = size;
                    int i56 = i43;
                    C7735n c7735n5 = c7735n3;
                    boolean z25 = z21;
                    C5112U c5112u5 = c5112u2;
                    ArrayList arrayList2 = m2293E0;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(-930093655);
                    int size2 = i56 - list2.size();
                    for (int i57 = 0; i57 < size2; i57++) {
                        AbstractC4759u.m7893n(c5155q2, c0269z0.mo536a(c7735n5, 1.0f, true));
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                    c7735n3 = c7735n5;
                    c5112u2 = c5112u5;
                    m2293E0 = arrayList2;
                    i45 = i47;
                    i46 = i48;
                    c6491a = c6491a2;
                    size = i55;
                    z21 = z25;
                    i43 = i56;
                    f12 = 1.0f;
                    interfaceC5042c9 = interfaceC5042c;
                }
                C6491A c6491a3 = c6491a;
                i16 = i43;
                C7735n c7735n6 = c7735n3;
                z14 = z21;
                boolean z26 = false;
                c5155q2.m8536q(false);
                c5155q2.m8506Y(416711853);
                if (interfaceC5040a9 != null) {
                    InterfaceC7738q m10199j4 = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n6, 1.0f), 0.0f, 12, 1);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i58 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
                    InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, m10199j4);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j4 = C1390k.f4891b;
                    if (!AbstractC0165m.m385H(c6491a3)) {
                        AbstractC5157r.m8558M();
                        throw null;
                    }
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j4);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n5);
                    C1386i c1386i10 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i58))) {
                        AbstractC10303E.m16437A(i58, c5155q2, i58, c1386i10);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c5);
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                    C4228D m6860b2 = m6858c2.m6860b(AbstractC4233E.m7391f(c5155q2));
                    float f13 = 20;
                    C1522f m3266b = AbstractC1523g.m3266b(f13);
                    z13 = z12;
                    interfaceC5040a7 = interfaceC5040a9;
                    z15 = true;
                    C5155q c5155q8 = c5155q2;
                    AbstractC4362g2.m7469d(interfaceC5040a7, AbstractC3692p.m6856a(c7735n6, m6858c2, AbstractC1523g.m3266b(f13), 0.0f, c5155q2, 6, 4), !z12, m3266b, m6860b2, null, null, AbstractC6929b.m12224b(-735753595, new C4900A0(z12, str), c5155q2), c5155q8, ((i18 >> 21) & 14) | 805306368, 480);
                    C5155q c5155q9 = c5155q8;
                    c5155q9.m8536q(true);
                    z26 = false;
                    c5155q4 = c5155q9;
                } else {
                    z13 = z12;
                    interfaceC5040a7 = interfaceC5040a9;
                    z15 = true;
                    c5155q4 = c5155q2;
                }
                AbstractC5147m.m8422A(c5155q4, z26, z15, z26);
                interfaceC5040a4 = interfaceC5040a7;
                c5155q3 = c5155q4;
            } else {
                z13 = z12;
                z14 = z21;
                final InterfaceC5040a interfaceC5040a12 = interfaceC5040a9;
                C5112U c5112u6 = c5112u2;
                C7735n c7735n7 = c7735n;
                z15 = true;
                c5155q2.m8506Y(630196543);
                Object[] objArr = {str, Boolean.valueOf(z14)};
                C6505n c6505n = C0396I.f1340x;
                c5155q2.m8506Y(1849434622);
                Object m8497O4 = c5155q2.m8497O();
                if (m8497O4 == c5112u6) {
                    m8497O4 = new C4782g(6);
                    c5155q2.m8525i0(m8497O4);
                }
                c5155q2.m8536q(false);
                C5155q c5155q10 = c5155q2;
                final C0396I c0396i2 = (C0396I) AbstractC3489c.m6472m0(objArr, c6505n, (InterfaceC5040a) m8497O4, c5155q10, 3072, 4);
                InterfaceC7738q m10182a = AbstractC6070f.m10182a(c7735n7);
                C12286i m11644W = AbstractC6569A.m11644W(c0396i2, c5155q10);
                float m6840b = c3679c.m6840b();
                float f14 = 12;
                C0253r0 c0253r02 = new C0253r0(m6840b, f14, m6840b, f14);
                C0230g m577h = AbstractC0240l.m577h(c3679c.m6847i() ? 18 : 10);
                c5155q10.m8506Y(-1224400529);
                int i59 = i18;
                final C3679c c3679c3 = c3679c;
                int i60 = i17;
                boolean m8524i2 = c5155q10.m8524i(list) | ((i59 & 7168) == 2048) | c5155q10.m8520g(c3679c3) | c5155q10.m8520g(c0396i2) | ((i60 & 896) == 256) | ((i60 & 7168) == 2048) | ((i59 & 896) == 256) | ((i60 & 112) == 32) | ((29360128 & i59) == 8388608) | ((i59 & 3670016) == 1048576);
                Object m8497O5 = c5155q10.m8497O();
                if (m8524i2 || m8497O5 == c5112u6) {
                    c0253r0 = c0253r02;
                    final InterfaceC5042c interfaceC5042c15 = interfaceC5042c5;
                    final InterfaceC5042c interfaceC5042c16 = interfaceC5042c6;
                    InterfaceC5042c interfaceC5042c17 = new InterfaceC5042c() { // from class: V4.G
                        @Override // p186V6.InterfaceC5042c
                        /* renamed from: c */
                        public final Object mo350c(Object obj3) {
                            InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj3;
                            AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                            C2715b c2715b = new C2715b(17);
                            List list3 = list;
                            int size3 = list3.size();
                            C0513u c0513u = new C0513u(c2715b, 29, list3);
                            C4108S c4108s = new C4108S(7, list3, false);
                            C3679c c3679c4 = c3679c3;
                            InterfaceC5042c interfaceC5042c18 = interfaceC5042c;
                            boolean z27 = z14;
                            float f15 = f8;
                            interfaceC0425y.mo988c(size3, c0513u, c4108s, new C6928a(new C4947U(list3, f15, c3679c4, c0396i2, interfaceC5042c15, interfaceC5042c16, interfaceC5042c18, z27), true, -1091073711));
                            InterfaceC5040a interfaceC5040a13 = interfaceC5040a12;
                            if (interfaceC5040a13 != null) {
                                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4906C0(f15, z13, interfaceC5040a13), true, -1326686846), 3);
                            }
                            return C0900B.f3255a;
                        }
                    };
                    interfaceC5040a4 = interfaceC5040a12;
                    c0396i = c0396i2;
                    c5155q10.m8525i0(interfaceC5042c17);
                    m8497O5 = interfaceC5042c17;
                } else {
                    interfaceC5040a4 = interfaceC5040a12;
                    c0253r0 = c0253r02;
                    c0396i = c0396i2;
                }
                c5155q10.m8536q(false);
                C5155q c5155q11 = c5155q;
                AbstractC12295c.m19527d(m10182a, c0396i, c0253r0, false, m577h, null, m11644W, false, (InterfaceC5042c) m8497O5, c5155q11, 6, 168);
                c5155q11.m8536q(false);
                c5155q3 = c5155q11;
            }
            c5155q3.m8536q(z15);
            z16 = z13;
            interfaceC5040a5 = interfaceC5040a4;
            f10 = f11;
            z17 = z14;
            z18 = z23;
            interfaceC5040a6 = interfaceC5040a10;
            i19 = i16;
            interfaceC5042c7 = interfaceC5042c5;
            interfaceC5042c8 = interfaceC5042c6;
            c5155q5 = c5155q3;
        }
        C5154p0 m8541v = c5155q5.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, list, interfaceC5042c, f8, z18, interfaceC5040a6, z16, interfaceC5040a5, i19, f10, interfaceC7738q, z17, interfaceC5042c7, interfaceC5042c8, i9, i10, i11) { // from class: V4.H

                /* renamed from: A */
                public final /* synthetic */ int f19724A;

                /* renamed from: B */
                public final /* synthetic */ int f19725B;

                /* renamed from: m */
                public final /* synthetic */ String f19726m;

                /* renamed from: n */
                public final /* synthetic */ List f19727n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5042c f19728o;

                /* renamed from: p */
                public final /* synthetic */ float f19729p;

                /* renamed from: q */
                public final /* synthetic */ boolean f19730q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f19731r;

                /* renamed from: s */
                public final /* synthetic */ boolean f19732s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5040a f19733t;

                /* renamed from: u */
                public final /* synthetic */ int f19734u;

                /* renamed from: v */
                public final /* synthetic */ float f19735v;

                /* renamed from: w */
                public final /* synthetic */ InterfaceC7738q f19736w;

                /* renamed from: x */
                public final /* synthetic */ boolean f19737x;

                /* renamed from: y */
                public final /* synthetic */ InterfaceC5042c f19738y;

                /* renamed from: z */
                public final /* synthetic */ InterfaceC5042c f19739z;

                {
                    this.f19724A = i10;
                    this.f19725B = i11;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    int m8587h02 = AbstractC5157r.m8587h0(this.f19724A);
                    InterfaceC5042c interfaceC5042c18 = this.f19739z;
                    int i61 = this.f19725B;
                    AbstractC4912E0.m8175l(this.f19726m, this.f19727n, this.f19728o, this.f19729p, this.f19730q, this.f19731r, this.f19732s, this.f19733t, this.f19734u, this.f19735v, this.f19736w, this.f19737x, this.f19738y, interfaceC5042c18, (C5155q) obj3, m8587h0, m8587h02, i61);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: m */
    public static final void m8176m(String str, InterfaceC7738q interfaceC7738q, InterfaceC7738q interfaceC7738q2, C5155q c5155q, int i8) {
        String str2;
        int i9;
        int i10;
        InterfaceC7738q interfaceC7738q3;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1669907642);
        if ((i8 & 6) == 0) {
            str2 = str;
            i9 = (c5155q2.m8520g(str2) ? 4 : 2) | i8;
        } else {
            str2 = str;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8520g(interfaceC7738q2) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q mo483j = interfaceC7738q2.mo483j(interfaceC7738q != null ? AbstractC6079e.m10218i(c7735n, 40, 0.0f, 2).mo483j(interfaceC7738q) : c7735n);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            float f8 = 22;
            float f9 = 3;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10222m(c7735n, 4, f8), AbstractC5852a.m9664c(0.0f, f9, 0.0f, f9, 5));
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N, ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a, AbstractC10513V.f44630a), c5155q2, 0);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, 9));
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16146g;
            C4871t c4871t = C4871t.f19475v;
            if (interfaceC7738q != null) {
                i10 = i9;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                interfaceC7738q3 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            } else {
                i10 = i9;
                interfaceC7738q3 = c7735n;
            }
            AbstractC4237E3.m7395b(str2, interfaceC7738q3, 0L, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, (i10 & 14) | 196608, 0, 65500);
            c5155q2 = c5155q;
            c5155q2.m8506Y(2134649762);
            if (interfaceC7738q == null) {
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, 10));
                AbstractC3780G1.m6985A(null, c5155q2, 0);
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(2134653711);
            if (interfaceC7738q != null) {
                AbstractC4239F0.m7398b(AbstractC1965l.m4123s(), null, AbstractC6079e.m10221l(AbstractC6075a.m10199j(c7735n, 8, 0.0f, 2), f8), C10548x.m17061c(0.7f, ((C4370i0) c5155q2.m8530l(c5115v0)).f16786s), c5155q2, 432, 0);
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(str, interfaceC7738q, interfaceC7738q2, i8, 8);
        }
    }

    /* renamed from: n */
    public static final void m8177n(String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-302982610);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a2) ? 256 : 128) | (c5155q2.m8520g(interfaceC7738q) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(interfaceC7738q.mo483j(AbstractC6079e.f24408c), 24);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31612z, c5155q2, 54);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            AbstractC3780G1.m7046z(null, 72, c5155q2, 48, 1);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("Still loading", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16147h, c5155q, 196614, 0, 65502);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(c5115v0)).f16151l;
            C5115V0 c5115v02 = AbstractC4380k0.f16860a;
            AbstractC4237E3.m7395b("If the screen stays blank, send diagnostics from here.", null, ((C4370i0) c5155q.m8530l(c5115v02)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 6, 0, 65530);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31608v, c5155q, 6);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, c7735n);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            float f8 = 20;
            AbstractC4362g2.m7470e(interfaceC5040a, AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q)), null, AbstractC4965c.f19970a, c5155q, ((i9 >> 3) & 14) | 805306368, 492);
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
            AbstractC4362g2.m7466a(interfaceC5040a2, AbstractC3692p.m6856a(c7735n, m6858c2, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 6, 4), false, null, m6858c2.m6860b(AbstractC4233E.m7386a(c5155q)), null, null, null, AbstractC4965c.f19971b, c5155q, ((i9 >> 6) & 14) | 805306368, 492);
            c5155q2 = c5155q;
            boolean z8 = true;
            c5155q2.m8536q(true);
            c5155q2.m8506Y(1443738790);
            if (str != null) {
                AbstractC4237E3.m7395b(str, null, ((C4370i0) c5155q2.m8530l(c5115v02)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, c5155q, 0, 0, 65530);
                c5155q2 = c5155q;
                z8 = true;
            }
            AbstractC5147m.m8422A(c5155q2, false, z8, z8);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4989k(str, interfaceC5040a, interfaceC5040a2, interfaceC7738q, i8, 1);
        }
    }

    /* renamed from: o */
    public static final int m8178o(int i8, int i9) {
        if (i9 <= 1) {
            return 0;
        }
        return (AbstractC3487a.m6301E(i8, 0, i9 - 1) + 1) % i9;
    }

    /* renamed from: p */
    public static final C0396I m8179p(Integer num, C0396I c0396i, C5155q c5155q, int i8) {
        Integer num2;
        c5155q.m8506Y(-210300999);
        if ((i8 & 2) != 0) {
            c0396i = AbstractC0400M.m974a(0, 3, c5155q);
        }
        C0396I c0396i2 = c0396i;
        c5155q.m8506Y(1849434622);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8497O == obj) {
            m8497O = AbstractC5157r.m8564S(num, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        c5155q.m8536q(false);
        InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(num, c5155q);
        c5155q.m8506Y(-1224400529);
        boolean m8520g = c5155q.m8520g(num) | c5155q.m8520g(m8571Z) | c5155q.m8520g(c0396i2);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g || m8497O2 == obj) {
            num2 = num;
            m8497O2 = new C4909D0(num2, c0396i2, interfaceC5122Z, m8571Z, null);
            c5155q.m8525i0(m8497O2);
        } else {
            num2 = num;
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, num2);
        c5155q.m8536q(false);
        return c0396i2;
    }
}
