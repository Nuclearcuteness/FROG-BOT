package p239b5;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p015B6.C0367e;
import p024C6.C0464a;
import p024C6.C0465b;
import p024C6.C0466c;
import p024C6.C0468e;
import p024C6.EnumC0467d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1455h;
import p066H4.C1456i;
import p066H4.C1457j;
import p066H4.C1458k;
import p066H4.C1466s;
import p066H4.C1467t;
import p066H4.C1468u;
import p066H4.C1471x;
import p066H4.InterfaceC1459l;
import p069I.AbstractC1523g;
import p093K6.InterfaceC2717d;
import p137Q0.C3617M;
import p150R4.C3764C1;
import p150R4.C3797K2;
import p150R4.C3864b1;
import p150R4.C3875d2;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5370l1;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p235b1.C6307i;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.util.Objects;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p407v.AbstractC11375i;

/* renamed from: b5.I */
/* loaded from: classes3.dex */
public abstract class AbstractC6358I {

    /* renamed from: a */
    public static final float f25681a = 280;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean, int] */
    /* renamed from: a */
    public static final void m10964a(final String str, final int i8, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, C5155q c5155q, final int i9) {
        C1388j c1388j;
        C1386i c1386i;
        InterfaceC5122Z interfaceC5122Z;
        C7735n c7735n;
        InterfaceC5122Z interfaceC5122Z2;
        C1386i c1386i2;
        C10257p c10257p;
        ?? r52;
        int i10;
        Throwable th;
        C5155q c5155q2;
        C5155q c5155q3;
        C7735n c7735n2;
        boolean z8;
        boolean z9;
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(interfaceC5042c, "onUse");
        AbstractC5444k.m9028h(interfaceC5040a, "onBack");
        c5155q.m8509a0(571768903);
        int i11 = (i9 & 6) == 0 ? (c5155q.m8520g(str) ? 4 : 2) | i9 : i9;
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8516e(i8) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q3 = c5155q;
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                AbstractC5444k.m9028h(context, "context");
                m8497O = new C1466s(context, new C1468u("Profile picture for ".concat(str), "Pick a photo. You'll see it on your TV before it's used.", 1048576L, 128, 1024, false, "That photo is too large. Pick one under 1 MB.", new C1467t(3, (InterfaceC2717d) null, 0)));
                c5155q.m8525i0(m8497O);
            }
            C1466s c1466s = (C1466s) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            C5112U c5112u = C5112U.f20651r;
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj) {
                m507h2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c1466s.f5118s, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c1466s);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C6352C(c1466s, 0);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c1466s, (InterfaceC5042c) m8497O2, c5155q);
            c5155q.m8506Y(-1746271574);
            boolean m8524i2 = c5155q.m8524i(c1466s);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj) {
                m8497O3 = new C6354E(c1466s, interfaceC5122Z4, interfaceC5122Z3, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, c1466s);
            InterfaceC1459l interfaceC1459l = (InterfaceC1459l) m8606z.getValue();
            C1456i c1456i = interfaceC1459l instanceof C1456i ? (C1456i) interfaceC1459l : null;
            c5155q.m8506Y(-285868714);
            if (c1456i != null) {
                c5155q.m8506Y(-1633490746);
                boolean m8520g = ((i11 & 896) == 256) | c5155q.m8520g(c1456i);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g || m8497O4 == obj) {
                    m8497O4 = new C1471x(interfaceC5042c, 24, c1456i);
                    c5155q.m8525i0(m8497O4);
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O4;
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                boolean m8524i3 = c5155q.m8524i(c1466s);
                Object m8497O5 = c5155q.m8497O();
                if (m8524i3 || m8497O5 == obj) {
                    C0367e c0367e = new C0367e(0, c1466s, C1466s.class, "reset", "reset()V", 0, 15);
                    c5155q.m8525i0(c0367e);
                    m8497O5 = c0367e;
                }
                c5155q.m8536q(false);
                m10965b(str, i8, c1456i.f5092a, interfaceC5040a2, "Send a different photo", (InterfaceC5040a) ((AbstractC5442i) m8497O5), c5155q, (i11 & 14) | 24576 | (i11 & 112));
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i12 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: b5.D
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj2, Object obj3) {
                            switch (i12) {
                                case 0:
                                    ((Integer) obj3).intValue();
                                    AbstractC6358I.m10964a(str, i8, interfaceC5042c, interfaceC5040a, (C5155q) obj2, AbstractC5157r.m8587h0(i9 | 1));
                                    break;
                                default:
                                    ((Integer) obj3).intValue();
                                    AbstractC6358I.m10964a(str, i8, interfaceC5042c, interfaceC5040a, (C5155q) obj2, AbstractC5157r.m8587h0(i9 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == obj) {
                m507h3 = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p2 = (C10257p) m507h3;
            c5155q.m8536q(false);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == obj) {
                m8497O6 = new C6355F(c10257p2, null);
                c5155q.m8525i0(m8497O6);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O6, c5155q, c0900b);
            C7735n c7735n3 = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(fillElement, 96, 48);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q, 54);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i3 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i3, c5155q, m589b);
            C1386i c1386i4 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n);
            C1386i c1386i5 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i5);
            }
            C1386i c1386i6 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c);
            c5155q.m8506Y(-827617207);
            if (((Boolean) interfaceC5122Z4.getValue()).booleanValue()) {
                c1388j = c1388j2;
                c1386i = c1386i4;
                interfaceC5122Z = interfaceC5122Z3;
                c7735n = c7735n3;
                interfaceC5122Z2 = interfaceC5122Z4;
                c1386i2 = c1386i5;
                c10257p = c10257p2;
                r52 = 0;
                i10 = 1;
                th = null;
            } else {
                InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n3, f25681a), AbstractC1523g.m3266b(20)), C10548x.f44717e, AbstractC10513V.f44630a), 22);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                int i14 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10197h);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q, m587e);
                AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i5);
                }
                AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c2);
                String str2 = (String) interfaceC5122Z3.getValue();
                if (str2 == null) {
                    c5155q.m8506Y(1113764810);
                    interfaceC5122Z2 = interfaceC5122Z4;
                    c10257p = c10257p2;
                    c1388j = c1388j2;
                    interfaceC5122Z = interfaceC5122Z3;
                    c7735n2 = c7735n3;
                    c1386i = c1386i4;
                    c1386i2 = c1386i5;
                    z9 = 1;
                    th = null;
                    AbstractC4352e2.m7457b(0.0f, 0, 48, 29, C10548x.f44714b, 0L, c5155q, null);
                    c5155q.m8536q(false);
                    z8 = false;
                } else {
                    c1388j = c1388j2;
                    c1386i = c1386i4;
                    interfaceC5122Z2 = interfaceC5122Z4;
                    c1386i2 = c1386i5;
                    c10257p = c10257p2;
                    interfaceC5122Z = interfaceC5122Z3;
                    c7735n2 = c7735n3;
                    z8 = false;
                    z9 = 1;
                    th = null;
                    c5155q.m8506Y(1113856012);
                    m10966c(str2, fillElement, c5155q, 48);
                    c5155q.m8536q(false);
                }
                c5155q.m8536q(z9);
                c7735n = c7735n2;
                AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10225p(c7735n, 56));
                r52 = z8;
                i10 = z9;
            }
            c5155q.m8536q(r52);
            InterfaceC7738q m10227r = AbstractC6079e.m10227r(c7735n, 0.0f, 520, i10);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, r52);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10227r);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i2);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c3);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C10257p c10257p3 = c10257p;
            C7735n c7735n4 = c7735n;
            AbstractC4237E3.m7395b("Send a photo from your phone", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16144e, c5155q, 196614, 0, 65502);
            C5155q c5155q4 = c5155q;
            AbstractC4759u.m7893n(c5155q4, AbstractC6079e.m10216g(c7735n4, 16));
            if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                c5155q4.m8506Y(1259901488);
                AbstractC4237E3.m7395b("This TV isn't connected to a home network, so a phone can't reach it. Connect it to Wi-Fi or Ethernet and try again, or pick a character instead.", null, ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(c5115v0)).f16149j, c5155q, 0, 0, 65530);
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
            } else {
                c5155q4.m8506Y(1260322375);
                c5155q4.m8506Y(-1483358746);
                int i16 = 0;
                for (Object obj2 : AbstractC1148q.m2345h0("Scan the code with your phone's camera.", "Choose a photo for " + str + ".", "It shows up here for you to check before it's used.")) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        AbstractC1148q.m2353p0();
                        throw th;
                    }
                    C7735n c7735n5 = c7735n4;
                    c7735n4 = c7735n5;
                    AbstractC4237E3.m7395b(i17 + ".  " + ((String) obj2), AbstractC6075a.m10201l(c7735n5, 0.0f, 0.0f, 0.0f, 6, 7), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16149j, c5155q, 48, 0, 65532);
                    c5155q4 = c5155q;
                    i16 = i17;
                }
                c5155q4.m8536q(false);
                AbstractC4759u.m7893n(c5155q4, AbstractC6079e.m10216g(c7735n4, 8));
                C5115V0 c5115v02 = AbstractC4277M3.f16205a;
                C3617M c3617m = ((C4272L3) c5155q4.m8530l(c5115v02)).f16150k;
                C5115V0 c5115v03 = AbstractC4380k0.f16860a;
                AbstractC4237E3.m7395b("Your phone needs to be on the same Wi-Fi as this TV.", null, ((C4370i0) c5155q4.m8530l(c5115v03)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 6, 0, 65530);
                c5155q2 = c5155q;
                String str3 = (String) interfaceC5122Z.getValue();
                c5155q2.m8506Y(-1483339336);
                if (str3 != null) {
                    AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n4, 4));
                    AbstractC4237E3.m7395b("No camera? Open " + str3 + " in the phone's browser.", null, ((C4370i0) c5155q2.m8530l(c5115v03)).f16786s, 0L, null, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v02)).f16151l, c5155q, 0, 0, 65466);
                    c5155q2 = c5155q;
                }
                c5155q2.m8536q(false);
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n4, 20));
                m10967d((InterfaceC1459l) m8606z.getValue(), c5155q2, 0);
                c5155q2.m8536q(false);
            }
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n4, 24));
            C5155q c5155q5 = c5155q2;
            AbstractC6426z0.m10985k(((i11 >> 6) & 112) | 6, 24, interfaceC5040a, c5155q5, AbstractC6093a.m10257b(c7735n4, c10257p3), "Back", false, false);
            c5155q3 = c5155q5;
            c5155q3.m8536q(true);
            c5155q3.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q3.m8541v();
        if (m8541v2 != null) {
            final int i18 = 1;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: b5.D
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj22, Object obj3) {
                    switch (i18) {
                        case 0:
                            ((Integer) obj3).intValue();
                            AbstractC6358I.m10964a(str, i8, interfaceC5042c, interfaceC5040a, (C5155q) obj22, AbstractC5157r.m8587h0(i9 | 1));
                            break;
                        default:
                            ((Integer) obj3).intValue();
                            AbstractC6358I.m10964a(str, i8, interfaceC5042c, interfaceC5040a, (C5155q) obj22, AbstractC5157r.m8587h0(i9 | 1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m10965b(String str, int i8, String str2, InterfaceC5040a interfaceC5040a, String str3, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i9) {
        int i10;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(interfaceC5040a, "onUse");
        AbstractC5444k.m9028h(interfaceC5040a2, "onAnother");
        c5155q2.m8509a0(-774889650);
        if ((i9 & 6) == 0) {
            i10 = (c5155q2.m8520g(str) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q2.m8516e(i8) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q2.m8520g(str2) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i10 |= c5155q2.m8520g(str3) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a2) ? 131072 : 65536;
        }
        int i11 = i10;
        if ((i11 & 74899) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC0203L.m520u(c5155q2);
            }
            C10257p c10257p = (C10257p) m8497O;
            Object m507h = AbstractC0203L.m507h(5004770, c5155q2, false);
            if (m507h == c5112u) {
                m507h = new C6357H(c10257p, null);
                c5155q2.m8525i0(m507h);
            }
            c5155q2.m8536q(false);
            int i12 = i11 >> 6;
            AbstractC5157r.m8584g((InterfaceC5044e) m507h, c5155q2, str2);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.f24408c, 96, 48);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q2, 54);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("Use this photo?", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16144e, c5155q2, 196614, 0, 65502);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 24));
            int i14 = i11 & 14;
            AbstractC6426z0.m10986l(str, str2, i8, 200, null, false, c5155q2, i14 | 3072 | ((i11 >> 3) & 112) | ((i11 << 3) & 896), 48);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 12));
            AbstractC4237E3.m7395b(str, null, 0L, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16146g, c5155q, i14, 0, 65022);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, 32));
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(16), C7723b.f31608v, c5155q, 6);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            AbstractC6426z0.m10985k((i12 & 112) | 6, 24, interfaceC5040a, c5155q, AbstractC6093a.m10257b(c7735n, c10257p), "Use this photo", false, false);
            c5155q2 = c5155q;
            AbstractC6426z0.m10985k((i11 >> 12) & 126, 28, interfaceC5040a2, c5155q2, null, str3, false, false);
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3864b1(str, i8, str2, interfaceC5040a, str3, interfaceC5040a2, i9);
        }
    }

    /* renamed from: c */
    public static final void m10966c(String str, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        int i10;
        int i11;
        String str2;
        int i12;
        int i13 = 3;
        int i14 = 2;
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(-1916674327);
        int i15 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        if ((i15 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            boolean z8 = (i15 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z8 || m8497O == c5112u) {
                Pattern pattern = C0468e.f1639d;
                ArrayList arrayList = new ArrayList();
                if (str.equals("")) {
                    i9 = 1;
                } else {
                    Pattern pattern2 = C0468e.f1639d;
                    if (!pattern2.matcher(str).matches()) {
                        i9 = 1;
                        Pattern pattern3 = C0468e.f1640e;
                        if (!pattern3.matcher(str).matches()) {
                            byte[] bytes = str.toString().getBytes(StandardCharsets.UTF_8);
                            Objects.requireNonNull(bytes);
                            C0464a c0464a = new C0464a();
                            for (byte b8 : bytes) {
                                c0464a.m1164a(b8 & 255, 8);
                            }
                            arrayList.add(new C0468e(EnumC0467d.BYTE, bytes.length, c0464a));
                        } else {
                            if (!pattern3.matcher(str).matches()) {
                                throw new IllegalArgumentException("String contains unencodable characters in alphanumeric mode");
                            }
                            C0464a c0464a2 = new C0464a();
                            int i16 = 0;
                            while (i16 <= str.length() - 2) {
                                c0464a2.m1164a("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".indexOf(str.charAt(i16 + 1)) + ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".indexOf(str.charAt(i16)) * 45), 11);
                                i16 += 2;
                            }
                            if (i16 < str.length()) {
                                c0464a2.m1164a("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".indexOf(str.charAt(i16)), 6);
                            }
                            arrayList.add(new C0468e(EnumC0467d.ALPHANUMERIC, str.length(), c0464a2));
                        }
                    } else {
                        if (!pattern2.matcher(str).matches()) {
                            throw new IllegalArgumentException("String contains non-numeric characters");
                        }
                        C0464a c0464a3 = new C0464a();
                        int i17 = 0;
                        i9 = 1;
                        while (i17 < str.length()) {
                            int min = Math.min(str.length() - i17, i13);
                            int i18 = i17 + min;
                            c0464a3.m1164a(Integer.parseInt(str.subSequence(i17, i18).toString()), (min * 3) + 1);
                            i17 = i18;
                            i13 = 3;
                        }
                        arrayList.add(new C0468e(EnumC0467d.NUMERIC, str.length(), c0464a3));
                    }
                }
                int i19 = 1;
                while (true) {
                    int m1168g = C0466c.m1168g(i19, i14) * 8;
                    Pattern pattern4 = C0468e.f1639d;
                    int size = arrayList.size();
                    long j8 = 0;
                    int i20 = 0;
                    while (i20 < size) {
                        Object obj = arrayList.get(i20);
                        i20++;
                        C0468e c0468e = (C0468e) obj;
                        Objects.requireNonNull(c0468e);
                        int i21 = c0468e.f1641a.f1638n[(i19 + 7) / 17];
                        i10 = 4;
                        if (c0468e.f1642b < (i9 << i21)) {
                            int i22 = size;
                            j8 += i21 + 4 + c0468e.f1643c.f1625n;
                            if (j8 <= 2147483647L) {
                                size = i22;
                            }
                        }
                        i11 = -1;
                    }
                    i10 = 4;
                    i11 = (int) j8;
                    if (i11 != -1 && i11 <= m1168g) {
                        int i23 = 2;
                        for (int i24 : AbstractC11375i.m18603d(i10)) {
                            if (i11 <= C0466c.m1168g(i19, i24) * 8) {
                                i23 = i24;
                            }
                        }
                        C0464a c0464a4 = new C0464a();
                        int size2 = arrayList.size();
                        int i25 = 0;
                        while (i25 < size2) {
                            Object obj2 = arrayList.get(i25);
                            i25++;
                            C0468e c0468e2 = (C0468e) obj2;
                            c0464a4.m1164a(c0468e2.f1641a.f1637m, 4);
                            c0464a4.m1164a(c0468e2.f1642b, c0468e2.f1641a.f1638n[(i19 + 7) / 17]);
                            C0464a c0464a5 = c0468e2.f1643c;
                            Objects.requireNonNull(c0464a5);
                            if (Integer.MAX_VALUE - c0464a4.f1625n < c0464a5.f1625n) {
                                throw new IllegalStateException("Maximum length reached");
                            }
                            int i26 = 0;
                            while (i26 < c0464a5.f1625n) {
                                c0464a4.f1624m.set(c0464a4.f1625n, c0464a5.f1624m.get(i26));
                                i26++;
                                c0464a4.f1625n++;
                            }
                        }
                        int m1168g2 = C0466c.m1168g(i19, i23) * 8;
                        c0464a4.m1164a(0, Math.min(4, m1168g2 - c0464a4.f1625n));
                        c0464a4.m1164a(0, (8 - (c0464a4.f1625n % 8)) % 8);
                        int i27 = 236;
                        while (true) {
                            i12 = c0464a4.f1625n;
                            if (i12 >= m1168g2) {
                                break;
                            }
                            c0464a4.m1164a(i27, 8);
                            i27 ^= 253;
                        }
                        byte[] bArr = new byte[i12 / 8];
                        int i28 = 0;
                        while (true) {
                            int i29 = c0464a4.f1625n;
                            if (i28 >= i29) {
                                m8497O = new C0466c(bArr, i19, i23);
                                c5155q.m8525i0(m8497O);
                                break;
                            }
                            int i30 = i28 >>> 3;
                            byte b9 = bArr[i30];
                            if (i28 < 0 || i28 >= i29) {
                                break;
                            }
                            bArr[i30] = (byte) (((c0464a4.f1624m.get(i28) ? 1 : 0) << (7 - (i28 & 7))) | b9);
                            i28++;
                        }
                        throw new IndexOutOfBoundsException();
                    }
                    if (i19 >= 40) {
                        if (i11 != -1) {
                            Integer valueOf = Integer.valueOf(i11);
                            Integer valueOf2 = Integer.valueOf(m1168g);
                            Object[] objArr = new Object[2];
                            objArr[0] = valueOf;
                            objArr[i9] = valueOf2;
                            str2 = String.format("Data length = %d bits, Max capacity = %d bits", objArr);
                        } else {
                            str2 = "Segment too long";
                        }
                        throw new C0465b(str2);
                    }
                    i19++;
                    i14 = 2;
                }
            }
            C0466c c0466c = (C0466c) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c0466c);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == c5112u) {
                m8497O2 = new C5370l1(2, c0466c);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(6, (InterfaceC5042c) m8497O2, c5155q, interfaceC7738q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3875d2(i8, 2, interfaceC7738q, str);
        }
    }

    /* renamed from: d */
    public static final void m10967d(InterfaceC1459l interfaceC1459l, C5155q c5155q, int i8) {
        boolean z8;
        InterfaceC1459l interfaceC1459l2 = interfaceC1459l;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1558867208);
        if (((i8 | (c5155q2.m8520g(interfaceC1459l2) ? 4 : 2)) & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(AbstractC6079e.m10216g(c7735n, 56), 1.0f);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            if (AbstractC5444k.m9023c(interfaceC1459l2, C1458k.f5094a)) {
                c5155q2.m8506Y(-2124279615);
                AbstractC4237E3.m7395b("Waiting for a photo…", null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 6, 0, 65530);
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
            } else if (interfaceC1459l2 instanceof C1457j) {
                c5155q2.m8506Y(2009692571);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
                int i10 = c5155q2.f20740P;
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
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                AbstractC4237E3.m7395b("Receiving the photo…", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 6, 0, 65534);
                c5155q2 = c5155q;
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 8));
                Float f8 = ((C1457j) interfaceC1459l).f5093a;
                c5155q2.m8506Y(2104707137);
                c5155q2.m8506Y(5004770);
                boolean m8520g = c5155q2.m8520g(f8);
                Object m8497O = c5155q2.m8497O();
                if (m8520g || m8497O == C5145l.f20694a) {
                    m8497O = new C3764C1(f8, 1);
                    c5155q2.m8525i0(m8497O);
                }
                c5155q2.m8536q(false);
                AbstractC4352e2.m7458c((InterfaceC5040a) m8497O, AbstractC6079e.m10214e(c7735n, 1.0f), 0L, 0L, 0, 0.0f, null, c5155q2, 48, 124);
                AbstractC5147m.m8422A(c5155q2, false, true, false);
            } else {
                if (interfaceC1459l2 instanceof C1455h) {
                    c5155q2.m8506Y(-2123540916);
                    interfaceC1459l2 = interfaceC1459l;
                    AbstractC4237E3.m7395b(((C1455h) interfaceC1459l2).f5091a, null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16790w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 0, 0, 65530);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(false);
                } else {
                    interfaceC1459l2 = interfaceC1459l2;
                    if (!(interfaceC1459l2 instanceof C1456i)) {
                        throw AbstractC0165m.m411w(2009683681, c5155q2, false);
                    }
                    c5155q2.m8506Y(2009715570);
                    c5155q2.m8536q(false);
                }
                z8 = true;
                c5155q2.m8536q(z8);
            }
            z8 = true;
            interfaceC1459l2 = interfaceC1459l;
            c5155q2.m8536q(z8);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3797K2(interfaceC1459l2, i8, 5);
        }
    }
}
