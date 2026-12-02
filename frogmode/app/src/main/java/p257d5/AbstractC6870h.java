package p257d5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.ScheduleDayCount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0265x0;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3904j1;
import p150R4.C3974x1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4224C0;
import p162T.C4272L3;
import p162T.C4370i0;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p235b1.C6307i;
import p239b5.C6371W;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.DayOfWeek;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.format.TextStyle;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: d5.h */
/* loaded from: classes3.dex */
public abstract class AbstractC6870h {

    /* renamed from: a */
    public static final DateTimeFormatter f27509a = DateTimeFormatter.ofPattern("MMMM yyyy");

    /* renamed from: a */
    public static final void m12184a(final LocalDate localDate, final ScheduleDayCount scheduleDayCount, final boolean z8, final boolean z9, final boolean z10, final InterfaceC5042c interfaceC5042c, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        C1522f c1522f;
        long j8;
        long j9;
        long m17061c;
        long j10;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1458319580);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8524i(localDate) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8520g(scheduleDayCount) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8522h(z9) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q2.m8522h(z10) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q2.m8520g(interfaceC7738q) ? 1048576 : 524288;
        }
        int i10 = i9;
        if ((i10 & 599187) == 599186 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            C1522f m3266b = AbstractC1523g.m3266b(10);
            float f8 = z8 ? 1.0f : 0.45f;
            if (z9) {
                c5155q2.m8506Y(-1285764179);
                c1522f = m3266b;
                j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16769b;
                c5155q2.m8536q(false);
            } else {
                c1522f = m3266b;
                if (z10) {
                    c5155q2.m8506Y(-1285762485);
                    j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
                    c5155q2.m8536q(false);
                } else {
                    c5155q2.m8506Y(-1285760883);
                    j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16784q;
                    c5155q2.m8536q(false);
                }
            }
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            long j11 = j8;
            C1522f c1522f2 = c1522f;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(AbstractC6075a.m10197h(AbstractC6079e.m10216g(interfaceC7738q, c3679c.m6847i() ? 66 : 54), 2), m6858c, c1522f2, 0.0f, c5155q2, 0, 4), c1522f2);
            if (z9) {
                c5155q2.m8506Y(-1285750261);
                j9 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
            } else {
                c5155q2.m8506Y(-1285749013);
                j9 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16783p;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j9), AbstractC10513V.f44630a);
            float f9 = 1;
            if (z9) {
                c5155q2.m8506Y(-1285743605);
                m17061c = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
                c5155q2.m8536q(false);
            } else if (z10) {
                c5155q2.m8506Y(-1285741589);
                m17061c = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
                c5155q2.m8536q(false);
            } else {
                c5155q2.m8506Y(-1285739338);
                m17061c = C10548x.m17061c(0.5f, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16745A);
                c5155q2.m8536q(false);
            }
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f9, m6858c.m6864f(m17061c), c1522f2);
            c5155q2.m8506Y(-1633490746);
            boolean m8524i = c5155q2.m8524i(localDate) | ((i10 & 458752) == 131072);
            Object m8497O = c5155q2.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C6868f(interfaceC5042c, localDate, 0);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6065a.m10179e(m16044K, false, null, null, (InterfaceC5040a) m8497O, 7), 0.0f, 4, 1);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q2, 54);
            int i11 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            String valueOf = String.valueOf(localDate.getDayOfMonth());
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(valueOf, null, m6858c.m6864f(C10548x.m17061c(C10548x.m17063e(j11) * f8, j11)), 0L, (z10 || z9) ? C4871t.f19475v : C4871t.f19472s, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16152m, c5155q, 0, 3072, 57306);
            c5155q2 = c5155q;
            int episodes = scheduleDayCount != null ? scheduleDayCount.getEpisodes() : 0;
            c5155q2.m8506Y(-808077722);
            if (episodes > 0) {
                String valueOf2 = (scheduleDayCount == null || !scheduleDayCount.getAtLeast()) ? String.valueOf(episodes) : AbstractC0203L.m511l(episodes, "+");
                C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o;
                if (z9) {
                    c5155q2.m8506Y(-808068797);
                    j10 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16769b;
                    c5155q2.m8536q(false);
                } else {
                    c5155q2.m8506Y(-808066838);
                    j10 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                    c5155q2.m8536q(false);
                }
                AbstractC4237E3.m7395b(valueOf2, null, m6858c.m6864f(C10548x.m17061c(C10548x.m17063e(j10) * f8, j10)), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, 0, 3072, 57338);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: d5.g
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    InterfaceC5042c interfaceC5042c2 = interfaceC5042c;
                    InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                    AbstractC6870h.m12184a(LocalDate.this, scheduleDayCount, z8, z9, z10, interfaceC5042c2, interfaceC7738q2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m12185b(final YearMonth yearMonth, final List list, final LocalDate localDate, LocalDate localDate2, final Map map, final boolean z8, final DayOfWeek dayOfWeek, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, C7735n c7735n, C5155q c5155q, final int i8) {
        C5155q c5155q2;
        LocalDate localDate3;
        final C7735n c7735n2;
        YearMonth yearMonth2 = yearMonth;
        C5155q c5155q3 = c5155q;
        AbstractC5444k.m9028h(list, "days");
        AbstractC5444k.m9028h(map, "counts");
        AbstractC5444k.m9028h(dayOfWeek, "firstDayOfWeek");
        AbstractC5444k.m9028h(interfaceC5042c, "onStepMonth");
        AbstractC5444k.m9028h(interfaceC5042c2, "onSelect");
        c5155q3.m8509a0(897999232);
        int i9 = i8 | (c5155q3.m8524i(yearMonth2) ? 4 : 2) | (c5155q3.m8524i(list) ? 32 : 16) | (c5155q3.m8524i(localDate) ? 256 : 128) | (c5155q3.m8524i(localDate2) ? 2048 : 1024) | (c5155q3.m8524i(map) ? 16384 : 8192) | (c5155q3.m8522h(z8) ? 131072 : 65536) | (c5155q3.m8516e(dayOfWeek.ordinal()) ? 1048576 : 524288) | (c5155q3.m8524i(interfaceC5042c) ? 8388608 : 4194304) | (c5155q3.m8524i(interfaceC5042c2) ? 67108864 : 33554432) | 805306368;
        if ((i9 & 306783379) == 306783378 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            c7735n2 = c7735n;
            c5155q2 = c5155q3;
            localDate3 = localDate2;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            float f8 = 16;
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6075a.m10199j(AbstractC10102f.m16044K(AbstractC10102f.m16047N(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n3, 1.0f), ((C3679c) c5155q3.m8530l(AbstractC3682f.f13371a)).m6840b(), 8), AbstractC1523g.m3266b(f8)), 1, ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16745A, AbstractC1523g.m3266b(f8)), 0.0f, 6, 1));
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
            int i10 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10182a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q3, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q3, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c);
            m12186c(yearMonth2, z8, interfaceC5042c, c5155q3, (i9 & 14) | ((i9 >> 12) & 112) | ((i9 >> 15) & 896));
            float f9 = 4;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n3, 1.0f), f9, 2);
            C0222c c0222c = AbstractC0240l.f806a;
            C7729h c7729h = C7723b.f31608v;
            C0265x0 m589b = AbstractC0261v0.m589b(c0222c, c7729h, c5155q3, 0);
            int i11 = c5155q3.f20740P;
            C7735n c7735n4 = c7735n3;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10198i);
            c5155q3.m8513c0();
            C7729h c7729h2 = c7729h;
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q3, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c2);
            c5155q3.m8506Y(-1776774008);
            int i12 = 0;
            while (i12 < 7) {
                String displayName = dayOfWeek.plus(i12).getDisplayName(TextStyle.SHORT, Locale.getDefault());
                AbstractC5444k.m9027g(displayName, "getDisplayName(...)");
                C3617M c3617m = ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16154o;
                long j8 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16786s;
                float f10 = f9;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                C5155q c5155q4 = c5155q3;
                AbstractC4237E3.m7395b(displayName, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j8, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 1, 0, null, c3617m, c5155q4, 0, 3072, 56824);
                i12++;
                f9 = f10;
                c7735n4 = c7735n4;
                c5155q3 = c5155q4;
                c7729h2 = c7729h2;
            }
            c5155q2 = c5155q3;
            float f11 = f9;
            C7735n c7735n5 = c7735n4;
            C7729h c7729h3 = c7729h2;
            float f12 = 1.0f;
            boolean z9 = false;
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c5155q2.m8506Y(1330272472);
            ArrayList m2293E0 = AbstractC1147p.m2293E0(list, 7);
            int size = m2293E0.size();
            int i13 = 0;
            while (i13 < size) {
                int i14 = i13 + 1;
                List list2 = (List) m2293E0.get(i13);
                c5155q2.m8506Y(1849434622);
                Object m8497O = c5155q2.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (m8497O == c5112u) {
                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q2.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                c5155q2.m8536q(z9);
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n5, f12);
                C7735n c7735n6 = c7735n5;
                float f13 = f11;
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(m10214e, f13, 0.0f, 2);
                c5155q2.m8506Y(5004770);
                Object m8497O2 = c5155q2.m8497O();
                if (m8497O2 == c5112u) {
                    m8497O2 = new C6371W(2, interfaceC5122Z);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m13361d = AbstractC7739r.m13361d(AbstractC6093a.m10258c(m10199j, (InterfaceC5042c) m8497O2), ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f);
                C7729h c7729h4 = c7729h3;
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h4, c5155q2, 0);
                int i15 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m13361d);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n3);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i5);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c3);
                c5155q2.m8506Y(892536514);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    LocalDate localDate4 = (LocalDate) it.next();
                    ScheduleDayCount scheduleDayCount = (ScheduleDayCount) map.get(localDate4);
                    boolean m9023c = AbstractC5444k.m9023c(YearMonth.from(localDate4), yearMonth2);
                    boolean m9023c2 = AbstractC5444k.m9023c(localDate4, localDate);
                    int i16 = size;
                    boolean m9023c3 = AbstractC5444k.m9023c(localDate4, localDate2);
                    Iterator it2 = it;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    C7729h c7729h5 = c7729h4;
                    C5155q c5155q5 = c5155q2;
                    m12184a(localDate4, scheduleDayCount, m9023c, m9023c2, m9023c3, interfaceC5042c2, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c5155q5, (i9 >> 9) & 458752);
                    yearMonth2 = yearMonth;
                    m2293E0 = m2293E0;
                    c5155q2 = c5155q5;
                    it = it2;
                    size = i16;
                    c7729h4 = c7729h5;
                }
                c7729h3 = c7729h4;
                c5155q2.m8536q(false);
                c5155q2.m8536q(true);
                yearMonth2 = yearMonth;
                f11 = f13;
                m2293E0 = m2293E0;
                i13 = i14;
                size = size;
                c7735n5 = c7735n6;
                f12 = 1.0f;
                z9 = false;
            }
            localDate3 = localDate2;
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c7735n2 = c7735n5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            final LocalDate localDate5 = localDate3;
            m8541v.f20721d = new InterfaceC5044e(list, localDate, localDate5, map, z8, dayOfWeek, interfaceC5042c, interfaceC5042c2, c7735n2, i8) { // from class: d5.e

                /* renamed from: n */
                public final /* synthetic */ List f27489n;

                /* renamed from: o */
                public final /* synthetic */ LocalDate f27490o;

                /* renamed from: p */
                public final /* synthetic */ LocalDate f27491p;

                /* renamed from: q */
                public final /* synthetic */ Map f27492q;

                /* renamed from: r */
                public final /* synthetic */ boolean f27493r;

                /* renamed from: s */
                public final /* synthetic */ DayOfWeek f27494s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5042c f27495t;

                /* renamed from: u */
                public final /* synthetic */ InterfaceC5042c f27496u;

                /* renamed from: v */
                public final /* synthetic */ C7735n f27497v;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    YearMonth yearMonth3 = YearMonth.this;
                    LocalDate localDate6 = this.f27490o;
                    LocalDate localDate7 = this.f27491p;
                    InterfaceC5042c interfaceC5042c3 = this.f27496u;
                    C7735n c7735n7 = this.f27497v;
                    AbstractC6870h.m12185b(yearMonth3, this.f27489n, localDate6, localDate7, this.f27492q, this.f27493r, this.f27494s, this.f27495t, interfaceC5042c3, c7735n7, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: c */
    public static final void m12186c(YearMonth yearMonth, boolean z8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        int i9;
        C7735n c7735n;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-792718246);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8524i(yearMonth) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 256 : 128;
        }
        int i10 = i9;
        if ((i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n2, 1.0f), 4, 0.0f, 2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i11 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q2));
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n2, m6858c, c1522f, 0.0f, c5155q2, 6, 4);
            c5155q2.m8506Y(5004770);
            int i12 = i10 & 896;
            boolean z9 = i12 == 256;
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z9 || m8497O == c5112u) {
                m8497O = new C3974x1(interfaceC5042c, 16);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC6864b.f27477a, c5155q, 196608, 20);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, layoutWeightElement);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            String format = yearMonth.format(f27509a);
            AbstractC5444k.m9027g(format, "format(...)");
            AbstractC4237E3.m7395b(format, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16147h, c5155q, 196608, 3072, 57310);
            C5155q c5155q3 = c5155q;
            c5155q3.m8506Y(-1083382653);
            if (z8) {
                c7735n = c7735n2;
                AbstractC4352e2.m7457b(2, 0, 384, 24, ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, c5155q, AbstractC6079e.m10221l(c6076b.mo590a(c7735n, C7723b.f31604r), 14));
                c5155q3 = c5155q;
            } else {
                c7735n = c7735n2;
            }
            c5155q3.m8536q(false);
            c5155q3.m8536q(true);
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q3);
            C4224C0 m6866h2 = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q3));
            InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(c7735n, m6858c2, c1522f, 0.0f, c5155q3, 6, 4);
            c5155q3.m8506Y(5004770);
            boolean z10 = i12 == 256;
            Object m8497O2 = c5155q3.m8497O();
            if (z10 || m8497O2 == c5112u) {
                m8497O2 = new C3974x1(interfaceC5042c, 17);
                c5155q3.m8525i0(m8497O2);
            }
            c5155q3.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O2, m6856a2, false, m6866h2, AbstractC6864b.f27478b, c5155q, 196608, 20);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3904j1(yearMonth, z8, interfaceC5042c, i8, 2);
        }
    }
}
