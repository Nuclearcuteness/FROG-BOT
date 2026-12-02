package p211Y4;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.VerticalAlignElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.AppNotification;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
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
import p026D.C0495c;
import p041E6.C0900B;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p106M1.C2996a;
import p114N1.AbstractC3166b;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p141Q4.C3699w;
import p150R4.C3820Q1;
import p150R4.C3889g1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.AbstractC4397n2;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.C4529D;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p184V4.C4989k;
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
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p282g5.AbstractC7501g;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.Instant;
import p304j$.time.ZoneId;
import p304j$.time.format.DateTimeFormatter;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p442z0.AbstractC12295c;
import p446z4.C12438e;

/* renamed from: Y4.p */
/* loaded from: classes3.dex */
public abstract class AbstractC5773p {

    /* renamed from: a */
    public static final DateTimeFormatter f22871a = DateTimeFormatter.ofPattern("d MMM");

    /* renamed from: a */
    public static final void m9553a(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str) {
        InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(1465850543);
        int i10 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            InterfaceC7738q interfaceC7738q3 = i11 != 0 ? C7735n.f31624m : interfaceC7738q;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC6065a.m10176b(interfaceC7738q3, C10548x.m17061c(0.85f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n), AbstractC1523g.m3266b(12)), 10, 4), 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, (i10 & 14) | 196608, 0, 65500);
            interfaceC7738q2 = interfaceC7738q3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4529D(str, interfaceC7738q2, i8, i9, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02fd  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9554b(AppNotification appNotification, InterfaceC5040a interfaceC5040a, boolean z8, C5155q c5155q, int i8, int i9) {
        boolean z9;
        boolean z10;
        long m17061c;
        C7735n c7735n;
        InterfaceC7738q m10184c;
        int i10;
        C1386i c1386i;
        String banner;
        C1388j c1388j;
        C5115V0 c5115v0;
        C1386i c1386i2;
        C1386i c1386i3;
        C7735n c7735n2;
        C1386i c1386i4;
        C5155q c5155q2;
        int i11;
        int i12;
        String detail;
        C7735n c7735n3;
        boolean z11;
        C5154p0 m8541v;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(1246065232);
        int i13 = (c5155q3.m8520g(appNotification) ? 4 : 2) | i8 | (c5155q3.m8524i(interfaceC5040a) ? 32 : 16);
        int i14 = i9 & 4;
        if (i14 != 0) {
            i13 |= 384;
        } else if ((i8 & 384) == 0) {
            z9 = z8;
            i13 |= c5155q3.m8522h(z9) ? 256 : 128;
            if ((i13 & 147) == 146 || !c5155q3.m8487E()) {
                z10 = i14 == 0 ? false : z9;
                boolean m6847i = ((C3679c) c5155q3.m8530l(AbstractC3682f.f13371a)).m6847i();
                C1522f m3266b = AbstractC1523g.m3266b(14);
                C7735n c7735n4 = C7735n.f31624m;
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6079e.m10214e(c7735n4, 1.0f), m3266b, 0.0f, c5155q3, 6, 6), m3266b);
                C5115V0 c5115v02 = AbstractC4380k0.f16860a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, ((C4370i0) c5155q3.m8530l(c5115v02)).f16783p, AbstractC10513V.f44630a);
                float f8 = !appNotification.getUnread() ? (float) 1.5d : 1;
                if (!appNotification.getUnread() && m6847i) {
                    c5155q3.m8506Y(-827159165);
                    m17061c = C10548x.m17061c(0.38f, ((C4370i0) c5155q3.m8530l(c5115v02)).f16784q);
                    c5155q3.m8536q(false);
                } else if (appNotification.getUnread()) {
                    c5155q3.m8506Y(-827154334);
                    m17061c = C10548x.m17061c(0.6f, ((C4370i0) c5155q3.m8530l(c5115v02)).f16745A);
                    c5155q3.m8536q(false);
                } else {
                    c5155q3.m8506Y(-827156585);
                    m17061c = ((C4370i0) c5155q3.m8530l(c5115v02)).f16768a;
                    c5155q3.m8536q(false);
                }
                InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f8, m17061c, m3266b);
                if (appNotification.getMediaId() == null) {
                    c7735n = c7735n4;
                    m10184c = AbstractC6065a.m10179e(c7735n, false, null, null, interfaceC5040a, 7);
                } else {
                    c7735n = c7735n4;
                    m10184c = z10 ? AbstractC6070f.m10184c(c7735n, false, 3) : AbstractC6065a.m10179e(c7735n, false, null, null, interfaceC5040a, 6);
                }
                InterfaceC7738q mo483j = m16044K.mo483j(m10184c).mo483j(!z10 ? AbstractC6079e.m10216g(c7735n, 112) : c7735n);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                i10 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n = c5155q3.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, mo483j);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8531l0();
                } else {
                    c5155q3.m8532m(c1388j2);
                }
                C1386i c1386i5 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i5, c5155q3, m587e);
                C1386i c1386i6 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i6, c5155q3, m8533n);
                c1386i = C1390k.f4896g;
                if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q3, i10, c1386i);
                }
                C1386i c1386i7 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i7, c5155q3, m13360c);
                C6076b c6076b = C6076b.f24403a;
                banner = appNotification.getBanner();
                c5155q3.m8506Y(831905276);
                C1001N c1001n = C1029i.f3679a;
                if (banner != null) {
                    c1388j = c1388j2;
                    c1386i3 = c1386i5;
                    c1386i4 = c1386i;
                    c5155q2 = c5155q3;
                    c5115v0 = c5115v02;
                    c7735n2 = c7735n;
                    c1386i2 = c1386i6;
                } else {
                    c1388j = c1388j2;
                    c5115v0 = c5115v02;
                    c1386i2 = c1386i6;
                    c1386i3 = c1386i5;
                    c7735n2 = c7735n;
                    c1386i4 = c1386i;
                    AbstractC7585p.m13184c(banner, null, c6076b.m10202b(), null, c1001n, c5155q3, 14155824, 3896);
                    c5155q2 = c5155q3;
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10197h = AbstractC6075a.m10197h(c7735n2, 10);
                C7729h c7729h = C7723b.f31609w;
                C0222c c0222c = AbstractC0240l.f806a;
                C0265x0 m589b = AbstractC0261v0.m589b(c0222c, c7729h, c5155q2, 48);
                i11 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10197h);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m589b);
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i4);
                }
                AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c2);
                C0269z0 c0269z0 = C0269z0.f889a;
                float f9 = 8;
                AbstractC7585p.m13184c(appNotification.getImage(), null, AbstractC10102f.m16047N(AbstractC6079e.m10222m(c7735n2, !z10 ? 64 : 58, !z10 ? 86 : 76), AbstractC1523g.m3266b(f9)), null, c1001n, c5155q, 1572912, 4024);
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(c0269z0.mo536a(c7735n2, 1.0f, true), 12, 0.0f, 2);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                i12 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10199j);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q, i12, c1386i4);
                }
                AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c3);
                String title = appNotification.getTitle();
                C5115V0 c5115v03 = AbstractC4277M3.f16205a;
                C1388j c1388j3 = c1388j;
                C1386i c1386i8 = c1386i3;
                C1386i c1386i9 = c1386i4;
                C7735n c7735n5 = c7735n2;
                C1386i c1386i10 = c1386i2;
                C5115V0 c5115v04 = c5115v0;
                AbstractC4237E3.m7395b(title, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q.m8530l(c5115v03)).f16147h, c5155q, 196608, 3120, 55262);
                c5155q3 = c5155q;
                detail = appNotification.getDetail();
                c5155q3.m8506Y(2147352456);
                if (detail != null) {
                    c7735n3 = c7735n5;
                } else {
                    c7735n3 = c7735n5;
                    AbstractC4237E3.m7395b(detail, AbstractC6075a.m10201l(c7735n5, 0.0f, 2, 0.0f, 0.0f, 13), ((C4370i0) c5155q3.m8530l(c5115v04)).f16786s, 0L, null, null, 0L, null, 0L, 2, false, z10 ? 1 : 2, 0, null, ((C4272L3) c5155q3.m8530l(c5115v03)).f16151l, c5155q, 48, 48, 55288);
                    c5155q3 = c5155q;
                }
                c5155q3.m8536q(false);
                if (z10) {
                    C7735n c7735n6 = c7735n3;
                    z11 = true;
                    c5155q3.m8506Y(2144308320);
                    String badge = appNotification.getBadge();
                    if (badge != null) {
                        m9553a(48, 0, c5155q3, AbstractC6075a.m10201l(c7735n6, 0.0f, f9, 0.0f, 0.0f, 13), badge);
                    }
                    c5155q3.m8536q(false);
                } else {
                    c5155q3.m8506Y(2143884581);
                    C7735n c7735n7 = c7735n3;
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n7, 1.0f), 0.0f, f9, 0.0f, 0.0f, 13);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(c0222c, c7729h, c5155q3, 48);
                    int i15 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q3.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, m10201l);
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j3);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i8, c5155q3, m589b2);
                    AbstractC5157r.m8579d0(c1386i10, c5155q3, m8533n4);
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i15))) {
                        AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i9);
                    }
                    AbstractC5157r.m8579d0(c1386i7, c5155q3, m13360c4);
                    String badge2 = appNotification.getBadge();
                    c5155q3.m8506Y(-485495814);
                    if (badge2 != null) {
                        m9553a(0, 2, c5155q3, null, badge2);
                    }
                    c5155q3.m8536q(false);
                    z11 = true;
                    AbstractC4759u.m7893n(c5155q3, c0269z0.mo536a(c7735n7, 1.0f, true));
                    m9555c(appNotification.getCreatedAt(), null, c5155q3, 0, 2);
                    c5155q3.m8536q(true);
                    c5155q3.m8536q(false);
                }
                c5155q3.m8536q(z11);
                c5155q3.m8506Y(-247493096);
                if (!z10) {
                    m9555c(appNotification.getCreatedAt(), new VerticalAlignElement(C7723b.f31610x), c5155q3, 0, 0);
                }
                AbstractC5147m.m8422A(c5155q3, false, z11, z11);
                z9 = z10;
            } else {
                c5155q3.m8500S();
            }
            m8541v = c5155q3.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3820Q1(appNotification, interfaceC5040a, z9, i8, i9);
                return;
            }
            return;
        }
        z9 = z8;
        if ((i13 & 147) == 146) {
        }
        if (i14 == 0) {
        }
        boolean m6847i2 = ((C3679c) c5155q3.m8530l(AbstractC3682f.f13371a)).m6847i();
        C1522f m3266b2 = AbstractC1523g.m3266b(14);
        C7735n c7735n42 = C7735n.f31624m;
        InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6079e.m10214e(c7735n42, 1.0f), m3266b2, 0.0f, c5155q3, 6, 6), m3266b2);
        C5115V0 c5115v022 = AbstractC4380k0.f16860a;
        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N2, ((C4370i0) c5155q3.m8530l(c5115v022)).f16783p, AbstractC10513V.f44630a);
        if (!appNotification.getUnread()) {
        }
        if (!appNotification.getUnread()) {
        }
        if (appNotification.getUnread()) {
        }
        InterfaceC7738q m16044K2 = AbstractC10102f.m16044K(m10176b2, f8, m17061c, m3266b2);
        if (appNotification.getMediaId() == null) {
        }
        InterfaceC7738q mo483j2 = m16044K2.mo483j(m10184c).mo483j(!z10 ? AbstractC6079e.m10216g(c7735n, 112) : c7735n);
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
        i10 = c5155q3.f20740P;
        InterfaceC5142j0 m8533n5 = c5155q3.m8533n();
        InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q3, mo483j2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q3.m8513c0();
        if (c5155q3.f20739O) {
        }
        C1386i c1386i52 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i52, c5155q3, m587e2);
        C1386i c1386i62 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i62, c5155q3, m8533n5);
        c1386i = C1390k.f4896g;
        if (!c5155q3.f20739O) {
        }
        AbstractC10303E.m16437A(i10, c5155q3, i10, c1386i);
        C1386i c1386i72 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i72, c5155q3, m13360c5);
        C6076b c6076b2 = C6076b.f24403a;
        banner = appNotification.getBanner();
        c5155q3.m8506Y(831905276);
        C1001N c1001n2 = C1029i.f3679a;
        if (banner != null) {
        }
        c5155q2.m8536q(false);
        InterfaceC7738q m10197h2 = AbstractC6075a.m10197h(c7735n2, 10);
        C7729h c7729h2 = C7723b.f31609w;
        C0222c c0222c2 = AbstractC0240l.f806a;
        C0265x0 m589b3 = AbstractC0261v0.m589b(c0222c2, c7729h2, c5155q2, 48);
        i11 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q2.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q2, m10197h2);
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i3, c5155q2, m589b3);
        AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n22);
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i4);
        AbstractC5157r.m8579d0(c1386i72, c5155q2, m13360c22);
        C0269z0 c0269z02 = C0269z0.f889a;
        float f92 = 8;
        AbstractC7585p.m13184c(appNotification.getImage(), null, AbstractC10102f.m16047N(AbstractC6079e.m10222m(c7735n2, !z10 ? 64 : 58, !z10 ? 86 : 76), AbstractC1523g.m3266b(f92)), null, c1001n2, c5155q, 1572912, 4024);
        InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(c0269z02.mo536a(c7735n2, 1.0f, true), 12, 0.0f, 2);
        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
        i12 = c5155q.f20740P;
        InterfaceC5142j0 m8533n32 = c5155q.m8533n();
        InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q, m10199j2);
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i3, c5155q, m591a2);
        AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n32);
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q, i12, c1386i4);
        AbstractC5157r.m8579d0(c1386i72, c5155q, m13360c32);
        String title2 = appNotification.getTitle();
        C5115V0 c5115v032 = AbstractC4277M3.f16205a;
        C1388j c1388j32 = c1388j;
        C1386i c1386i82 = c1386i3;
        C1386i c1386i92 = c1386i4;
        C7735n c7735n52 = c7735n2;
        C1386i c1386i102 = c1386i2;
        C5115V0 c5115v042 = c5115v0;
        AbstractC4237E3.m7395b(title2, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q.m8530l(c5115v032)).f16147h, c5155q, 196608, 3120, 55262);
        c5155q3 = c5155q;
        detail = appNotification.getDetail();
        c5155q3.m8506Y(2147352456);
        if (detail != null) {
        }
        c5155q3.m8536q(false);
        if (z10) {
        }
        c5155q3.m8536q(z11);
        c5155q3.m8506Y(-247493096);
        if (!z10) {
        }
        AbstractC5147m.m8422A(c5155q3, false, z11, z11);
        z9 = z10;
        m8541v = c5155q3.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: c */
    public static final void m9555c(long j8, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        int i10;
        InterfaceC7738q interfaceC7738q3;
        c5155q.m8509a0(-752864447);
        int i11 = i8 | (c5155q.m8518f(j8) ? 4 : 2);
        int i12 = i9 & 2;
        if (i12 != 0) {
            i10 = i11 | 48;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i10 = i11 | (c5155q.m8520g(interfaceC7738q2) ? 32 : 16);
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q3 = interfaceC7738q2;
        } else {
            InterfaceC7738q interfaceC7738q4 = i12 != 0 ? C7735n.f31624m : interfaceC7738q2;
            String format = Instant.ofEpochSecond(j8).atZone(ZoneId.systemDefault()).format(f22871a);
            AbstractC5444k.m9027g(format, "format(...)");
            AbstractC4237E3.m7395b(format, AbstractC6075a.m10198i(AbstractC6065a.m10176b(interfaceC7738q4, C10548x.m17061c(0.85f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n), AbstractC1523g.m3266b(12)), 10, 4), 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 196608, 0, 65500);
            interfaceC7738q3 = interfaceC7738q4;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5761d(j8, interfaceC7738q3, i8, i9);
        }
    }

    /* renamed from: d */
    public static final void m9556d(final List list, final EnumC5776s enumC5776s, final int i8, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final float f8, final InterfaceC0251q0 interfaceC0251q0, final boolean z8, final C10257p c10257p, final C3699w c3699w, C5155q c5155q, final int i9) {
        InterfaceC5042c interfaceC5042c3;
        InterfaceC5042c interfaceC5042c4;
        InterfaceC0251q0 interfaceC0251q02;
        C10257p c10257p2;
        C3699w c3699w2;
        float f9;
        c5155q.m8509a0(-880374528);
        int i10 = (i9 & 6) == 0 ? (c5155q.m8524i(list) ? 4 : 2) | i9 : i9;
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8516e(enumC5776s.ordinal()) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8516e(i8) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            interfaceC5042c3 = interfaceC5042c;
            i10 |= c5155q.m8524i(interfaceC5042c3) ? 2048 : 1024;
        } else {
            interfaceC5042c3 = interfaceC5042c;
        }
        if ((i9 & 24576) == 0) {
            interfaceC5042c4 = interfaceC5042c2;
            i10 |= c5155q.m8524i(interfaceC5042c4) ? 16384 : 8192;
        } else {
            interfaceC5042c4 = interfaceC5042c2;
        }
        if ((196608 & i9) == 0) {
            i10 |= c5155q.m8514d(f8) ? 131072 : 65536;
        }
        if ((1572864 & i9) == 0) {
            interfaceC0251q02 = interfaceC0251q0;
            i10 |= c5155q.m8520g(interfaceC0251q02) ? 1048576 : 524288;
        } else {
            interfaceC0251q02 = interfaceC0251q0;
        }
        if ((12582912 & i9) == 0) {
            i10 |= c5155q.m8522h(z8) ? 8388608 : 4194304;
        }
        if ((100663296 & i9) == 0) {
            c10257p2 = c10257p;
            i10 |= c5155q.m8520g(c10257p2) ? 67108864 : 33554432;
        } else {
            c10257p2 = c10257p;
        }
        if ((805306368 & i9) == 0) {
            c3699w2 = c3699w;
            i10 |= c5155q.m8520g(c3699w2) ? 536870912 : 268435456;
        } else {
            c3699w2 = c3699w;
        }
        if ((i10 & 306783379) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
            f9 = f8;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (enumC5776s.m9559a((AppNotification) obj)) {
                    arrayList.add(obj);
                }
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList.get(i11);
                i11++;
                long createdAt = currentTimeMillis - ((AppNotification) obj2).getCreatedAt();
                String str = createdAt < 604800 ? "THIS WEEK" : createdAt < 2592000 ? "LAST 30 DAYS" : "OVER 1 MONTH AGO";
                Object obj3 = linkedHashMap.get(str);
                if (obj3 == null) {
                    obj3 = AbstractC5147m.m8453x(str, linkedHashMap);
                }
                ((List) obj3).add(obj2);
            }
            c5155q.m8506Y(68659687);
            if (z8) {
                int i12 = i10 << 6;
                m9558f(list, arrayList, linkedHashMap, enumC5776s, i8, interfaceC5042c3, interfaceC5042c4, f8, interfaceC0251q02, c10257p2, c3699w2, c5155q, (57344 & i12) | (i10 & 14) | (i12 & 7168) | (458752 & i12) | (3670016 & i12) | (29360128 & i12) | (234881024 & i12) | ((i10 << 3) & 1879048192), (i10 >> 27) & 14);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i13 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: Y4.e
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj4, Object obj5) {
                            switch (i13) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                                    C10257p c10257p3 = c10257p;
                                    C3699w c3699w3 = c3699w;
                                    AbstractC5773p.m9556d(list, enumC5776s, i8, interfaceC5042c, interfaceC5042c2, f8, interfaceC0251q0, z8, c10257p3, c3699w3, (C5155q) obj4, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                                    C10257p c10257p4 = c10257p;
                                    C3699w c3699w4 = c3699w;
                                    AbstractC5773p.m9556d(list, enumC5776s, i8, interfaceC5042c, interfaceC5042c2, f8, interfaceC0251q0, z8, c10257p4, c3699w4, (C5155q) obj4, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            f9 = f8;
            c5155q.m8536q(false);
            C0253r0 c0253r0 = new C0253r0(f9, interfaceC0251q0.mo566c(), f9, interfaceC0251q0.mo564a() + 32);
            C0230g m577h = AbstractC0240l.m577h(10);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(list) | ((i10 & 112) == 32) | ((i10 & 7168) == 2048) | ((i10 & 896) == 256) | c5155q.m8524i(arrayList) | c5155q.m8524i(linkedHashMap) | ((i10 & 57344) == 16384);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                Object c5763f = new C5763f(arrayList, linkedHashMap, list, enumC5776s, interfaceC5042c, i8, interfaceC5042c2);
                c5155q.m8525i0(c5763f);
                m8497O = c5763f;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(null, null, c0253r0, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24576, 235);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i14 = 1;
            final float f10 = f9;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: Y4.e
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj4, Object obj5) {
                    switch (i14) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                            C10257p c10257p3 = c10257p;
                            C3699w c3699w3 = c3699w;
                            AbstractC5773p.m9556d(list, enumC5776s, i8, interfaceC5042c, interfaceC5042c2, f10, interfaceC0251q0, z8, c10257p3, c3699w3, (C5155q) obj4, m8587h0);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                            C10257p c10257p4 = c10257p;
                            C3699w c3699w4 = c3699w;
                            AbstractC5773p.m9556d(list, enumC5776s, i8, interfaceC5042c, interfaceC5042c2, f10, interfaceC0251q0, z8, c10257p4, c3699w4, (C5155q) obj4, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: e */
    public static final void m9557e(InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C7735n c7735n, C5775r c5775r, C5155q c5155q, int i8) {
        C7735n c7735n2;
        C5775r c5775r2;
        C7735n c7735n3;
        C5775r c5775r3;
        AbstractC5444k.m9028h(interfaceC5040a, "onBack");
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        c5155q.m8509a0(-773031901);
        if (((i8 | (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | 1408) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n3 = c7735n;
            c5775r3 = c5775r;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                C7735n c7735n4 = C7735n.f31624m;
                c5155q.m8507Z(1729797275);
                InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
                if (m5542a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C5775r.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                c5155q.m8536q(false);
                c7735n2 = c7735n4;
                c5775r2 = (C5775r) m7883a0;
            } else {
                c5155q.m8500S();
                c7735n2 = c7735n;
                c5775r2 = c5775r;
            }
            c5155q.m8537r();
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C12438e.f52441f, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c5775r2.f22878d, c5155q);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(c5775r2.f22880f, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(EnumC5776s.f22881n, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m507h;
            c5155q.m8536q(false);
            C3699w m11594a = AbstractC6567a.m11594a(c5155q);
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(context);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C5770m(context, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, c0900b);
            long m13016e = AbstractC7501g.m13016e(c5155q);
            C5775r c5775r4 = c5775r2;
            C6928a m12224b = AbstractC6929b.m12224b(-58079513, new C5771n(c10257p, m11594a, interfaceC5040a, c3679c, c5775r2, m8606z3, 1), c5155q);
            C6928a m12224b2 = AbstractC6929b.m12224b(1134415154, new C3889g1(c5775r4, interfaceC5042c, c3679c, c10257p, m11594a, m8606z, m8606z2, interfaceC5122Z, m8606z3), c5155q);
            C7735n c7735n5 = c7735n2;
            AbstractC4397n2.m7496a(c7735n5, m12224b, null, null, null, 0, m13016e, 0L, null, m12224b2, c5155q, 805306422, 444);
            c7735n3 = c7735n5;
            c5775r3 = c5775r4;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4989k(interfaceC5040a, interfaceC5042c, c7735n3, c5775r3, i8, 3);
        }
    }

    /* renamed from: f */
    public static final void m9558f(final List list, final ArrayList arrayList, final LinkedHashMap linkedHashMap, final EnumC5776s enumC5776s, final int i8, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final float f8, final InterfaceC0251q0 interfaceC0251q0, final C10257p c10257p, final C3699w c3699w, C5155q c5155q, final int i9, final int i10) {
        int i11;
        int i12;
        int i13;
        c5155q.m8509a0(-2099185758);
        if ((i9 & 6) == 0) {
            i11 = (c5155q.m8524i(list) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8524i(arrayList) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8524i(linkedHashMap) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8516e(enumC5776s.ordinal()) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i12 = i8;
            i11 |= c5155q.m8516e(i12) ? 16384 : 8192;
        } else {
            i12 = i8;
        }
        if ((196608 & i9) == 0) {
            i11 |= c5155q.m8524i(interfaceC5042c) ? 131072 : 65536;
        }
        if ((i9 & 1572864) == 0) {
            i11 |= c5155q.m8524i(interfaceC5042c2) ? 1048576 : 524288;
        }
        if ((i9 & 12582912) == 0) {
            i11 |= c5155q.m8514d(f8) ? 8388608 : 4194304;
        }
        if ((i9 & 100663296) == 0) {
            i11 |= c5155q.m8520g(interfaceC0251q0) ? 67108864 : 33554432;
        }
        if ((i9 & 805306368) == 0) {
            i11 |= c5155q.m8520g(c10257p) ? 536870912 : 268435456;
        }
        if ((i10 & 6) == 0) {
            i13 = i10 | (c5155q.m8520g(c3699w) ? 4 : 2);
        } else {
            i13 = i10;
        }
        if ((i11 & 306783379) == 306783378 && (i13 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0495c c0495c = new C0495c(2);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6567a.m11596c(AbstractC6079e.f24408c, c3699w));
            C0253r0 c0253r0 = new C0253r0(f8, interfaceC0251q0.mo566c() + 6, f8, interfaceC0251q0.mo564a() + 32);
            float f9 = 14;
            C0230g m577h = AbstractC0240l.m577h(f9);
            C0230g m577h2 = AbstractC0240l.m577h(f9);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(list) | ((i11 & 7168) == 2048) | ((1879048192 & i11) == 536870912) | ((458752 & i11) == 131072) | ((57344 & i11) == 16384) | c5155q.m8524i(arrayList) | c5155q.m8524i(linkedHashMap) | ((i11 & 3670016) == 1048576);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C5764g c5764g = new C5764g(arrayList, linkedHashMap, list, enumC5776s, c10257p, interfaceC5042c, i12, interfaceC5042c2);
                c5155q.m8525i0(c5764g);
                m8497O = c5764g;
            }
            c5155q.m8536q(false);
            AbstractC4881d.m8095b(c0495c, m10182a, null, c0253r0, m577h2, m577h, null, false, (InterfaceC5042c) m8497O, c5155q, 1769472, 404);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: Y4.h
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i10);
                    ArrayList arrayList2 = arrayList;
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    C10257p c10257p2 = c10257p;
                    C3699w c3699w2 = c3699w;
                    AbstractC5773p.m9558f(list, arrayList2, linkedHashMap2, enumC5776s, i8, interfaceC5042c, interfaceC5042c2, f8, interfaceC0251q0, c10257p2, c3699w2, (C5155q) obj, m8587h0, m8587h02);
                    return C0900B.f3255a;
                }
            };
        }
    }
}
