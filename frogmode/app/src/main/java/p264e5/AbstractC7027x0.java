package p264e5;

import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.focus.AbstractC6095c;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.DiscoverOptions;
import com.anilili.data.model.MediaTag;
import com.anilili.data.model.WatchedFilter;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0209Q;
import p008B.AbstractC0220b;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0265x0;
import p015B6.C0367e;
import p015B6.C0377o;
import p026D.AbstractC0491N;
import p026D.C0488K;
import p041E6.C0900B;
import p043F.AbstractC0959O;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1134c;
import p050F6.C1157z;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1519c;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1599e1;
import p091K4.C1995A1;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2947w;
import p106M1.C2996a;
import p109M4.C3016L;
import p109M4.C3018N;
import p109M4.C3036d;
import p114N1.AbstractC3166b;
import p117N4.C3172c;
import p119N6.C3208b;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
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
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3853Z;
import p150R4.AbstractC3923n0;
import p150R4.AbstractC3980y2;
import p150R4.C3819Q0;
import p150R4.C3850Y0;
import p150R4.C3867c;
import p150R4.C3869c1;
import p150R4.C3870c2;
import p150R4.C3905j2;
import p150R4.C3920m2;
import p150R4.C3926n3;
import p150R4.C3930o2;
import p150R4.C3952t;
import p150R4.C3954t1;
import p150R4.C3979y1;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p159S4.C4079I;
import p159S4.C4088L;
import p159S4.C4192u1;
import p159S4.C4198w1;
import p159S4.C4201x1;
import p162T.AbstractC4219B0;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.AbstractC4389m;
import p162T.AbstractC4416r1;
import p162T.C4221B2;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p162T.C4417r2;
import p167T4.AbstractC4554b0;
import p174U3.AbstractC4759u;
import p175U4.C4793r;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p184V4.C4911E;
import p184V4.C4914F;
import p184V4.C4983i;
import p184V4.C4989k;
import p184V4.C5001o;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5280L;
import p193W4.C5284M0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p222a.AbstractC5852a;
import p228a5.C5963W;
import p228a5.C6022z;
import p235b1.C6307i;
import p239b5.C6367S;
import p244c1.AbstractC6453h;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p248c5.C6548m;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p282g5.AbstractC7501g;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.Year;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: e5.x0 */
/* loaded from: classes3.dex */
public abstract class AbstractC7027x0 {

    /* renamed from: a */
    public static final float f28337a = 56;

    /* renamed from: b */
    public static final float f28338b = 128;

    /* renamed from: a */
    public static final void m12290a(final C6961I0 c6961i0, C5155q c5155q, final int i8) {
        String str;
        Object obj;
        String m2306R0;
        int i9 = 8;
        int i10 = 7;
        int i11 = 3;
        int i12 = 2;
        int i13 = 0;
        int i14 = 1;
        c5155q.m8509a0(1553764745);
        if ((((c5155q.m8524i(c6961i0) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Object m12260k = c6961i0.m12260k();
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(m12260k);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8520g || m8497O == obj2) {
                DiscoverFilters m12260k2 = c6961i0.m12260k();
                C1326d m7859A = AbstractC4759u.m7859A();
                for (String str2 : AbstractC1147p.m2323i1(m12260k2.getGenres())) {
                    m7859A.add(new C6980a(AbstractC5147m.m8427F("genre-", str2), str2, new C7026x(c6961i0, str2, i13)));
                }
                for (String str3 : AbstractC1147p.m2323i1(m12260k2.getTags())) {
                    m7859A.add(new C6980a(AbstractC5147m.m8427F("tag-", str3), str3, new C7026x(c6961i0, str3, i14)));
                }
                for (String str4 : AbstractC1147p.m2323i1(m12260k2.getExcludedGenres())) {
                    m7859A.add(new C6980a(AbstractC5147m.m8427F("not-genre-", str4), AbstractC5147m.m8427F("Not ", str4), new C7026x(c6961i0, str4, i12)));
                }
                for (String str5 : AbstractC1147p.m2323i1(m12260k2.getExcludedTags())) {
                    m7859A.add(new C6980a(AbstractC5147m.m8427F("not-tag-", str5), AbstractC5147m.m8427F("Not ", str5), new C7026x(c6961i0, str5, i11)));
                }
                String studioName = m12260k2.getStudioName();
                if (studioName != null) {
                    if (AbstractC7049p.m12354c1(studioName)) {
                        studioName = null;
                    }
                    if (studioName != null) {
                        m7859A.add(new C6980a("studio", studioName, new C7028y(c6961i0, 5)));
                    }
                }
                if (m12260k2.getSeason() != null || m12260k2.getYear() != null) {
                    String season = m12260k2.getSeason();
                    String m12278c = season != null ? AbstractC6963J0.m12278c(season, null) : null;
                    Integer year = m12260k2.getYear();
                    m7859A.add(new C6980a("season", AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m12278c, year != null ? year.toString() : null}), " ", null, null, 0, null, null, 62), new C7028y(c6961i0, 6)));
                }
                if (m12260k2.getYearFrom() != null || m12260k2.getYearTo() != null) {
                    Integer yearFrom = m12260k2.getYearFrom();
                    Integer yearTo = m12260k2.getYearTo();
                    List list = AbstractC6963J0.f27949a;
                    if (yearFrom == null && yearTo == null) {
                        str = "Any year";
                    } else if (yearFrom == null) {
                        AbstractC5444k.m9025e(yearTo);
                        str = AbstractC10303E.m16467u(yearTo.intValue() + 1, "Before ");
                    } else if (yearTo == null) {
                        str = yearFrom + "+";
                    } else {
                        if (yearFrom.intValue() % 10 == 0) {
                            if (yearTo.intValue() == yearFrom.intValue() + 9) {
                                str = yearFrom + "s";
                            }
                        }
                        str = yearFrom + "–" + yearTo;
                    }
                    m7859A.add(new C6980a("year-range", str, new C7028y(c6961i0, i10)));
                }
                String status = m12260k2.getStatus();
                if (status != null) {
                    m7859A.add(new C6980a("status", m12309t(status, C6961I0.f27903S), new C7028y(c6961i0, i9)));
                }
                String format = m12260k2.getFormat();
                if (format != null) {
                    m7859A.add(new C6980a("format", m12309t(format, C6961I0.f27904T), new C7028y(c6961i0, 9)));
                }
                String country = m12260k2.getCountry();
                if (country != null) {
                    m7859A.add(new C6980a("country", m12309t(country, C6961I0.f27906V), new C7028y(c6961i0, 10)));
                }
                String source = m12260k2.getSource();
                if (source != null) {
                    m7859A.add(new C6980a("source", m12309t(source, C6961I0.f27907W), new C7028y(c6961i0, 0)));
                }
                if (m12260k2.getEpisodesMin() != null || m12260k2.getEpisodesMax() != null) {
                    Integer episodesMin = m12260k2.getEpisodesMin();
                    Integer episodesMax = m12260k2.getEpisodesMax();
                    Iterator it = C6961I0.f27908X.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        C7010p c7010p = (C7010p) obj;
                        if (AbstractC5444k.m9023c(c7010p.f28248b, episodesMin) && AbstractC5444k.m9023c(c7010p.f28249c, episodesMax)) {
                            break;
                        }
                    }
                    C7010p c7010p2 = (C7010p) obj;
                    if (c7010p2 == null || (m2306R0 = c7010p2.f28247a) == null) {
                        m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{episodesMin != null ? episodesMin.toString() : null, episodesMax != null ? episodesMax.toString() : null}), "–", null, null, 0, null, null, 62);
                    }
                    m7859A.add(new C6980a("episodes", m2306R0, new C7028y(c6961i0, 1)));
                }
                Integer minimumScore = m12260k2.getMinimumScore();
                if (minimumScore != null) {
                    m7859A.add(new C6980a("score", AbstractC0203L.m511l(minimumScore.intValue(), "%+"), new C7028y(c6961i0, 2)));
                }
                if (m12260k2.getDubbedOnly()) {
                    m7859A.add(new C6980a("dubbed", "Dubbed", new C7028y(c6961i0, i11)));
                }
                if (m12260k2.getHideWatched() != WatchedFilter.OFF) {
                    m7859A.add(new C6980a("watched", m12260k2.getHideWatched() == WatchedFilter.COMPLETED ? "Not completed" : "Not watched", new C7028y(c6961i0, 4)));
                }
                m8497O = AbstractC4759u.m7898t(m7859A);
                c5155q.m8525i0(m8497O);
            }
            List list2 = (List) m8497O;
            final int i15 = 0;
            c5155q.m8536q(false);
            if (list2.isEmpty()) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e(c6961i0, i8, i15) { // from class: e5.v

                        /* renamed from: m */
                        public final /* synthetic */ int f28317m;

                        /* renamed from: n */
                        public final /* synthetic */ C6961I0 f28318n;

                        {
                            this.f28317m = i15;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj3, Object obj4) {
                            int i16 = this.f28317m;
                            C5155q c5155q2 = (C5155q) obj3;
                            ((Integer) obj4).getClass();
                            switch (i16) {
                                case 0:
                                    AbstractC7027x0.m12290a(this.f28318n, c5155q2, AbstractC5157r.m8587h0(1));
                                    break;
                                default:
                                    AbstractC7027x0.m12290a(this.f28318n, c5155q2, AbstractC5157r.m8587h0(1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6075a.m10201l(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 8, 0.0f, 0.0f, 13));
            C0230g m577h = AbstractC0240l.m577h(7);
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(list2);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj2) {
                m8497O2 = new C4914F(1, list2);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10182a, null, null, false, m577h, null, null, false, (InterfaceC5042c) m8497O2, c5155q, 24582, 238);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i16 = 1;
            m8541v2.f20721d = new InterfaceC5044e(c6961i0, i8, i16) { // from class: e5.v

                /* renamed from: m */
                public final /* synthetic */ int f28317m;

                /* renamed from: n */
                public final /* synthetic */ C6961I0 f28318n;

                {
                    this.f28317m = i16;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    int i162 = this.f28317m;
                    C5155q c5155q2 = (C5155q) obj3;
                    ((Integer) obj4).getClass();
                    switch (i162) {
                        case 0:
                            AbstractC7027x0.m12290a(this.f28318n, c5155q2, AbstractC5157r.m8587h0(1));
                            break;
                        default:
                            AbstractC7027x0.m12290a(this.f28318n, c5155q2, AbstractC5157r.m8587h0(1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m12291b(int i8, InterfaceC5042c interfaceC5042c, C5155q c5155q, String str, String str2, List list) {
        Object obj;
        c5155q.m8509a0(1512208916);
        if ((((c5155q.m8524i(list) ? 32 : 16) | i8 | (c5155q.m8520g(str2) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024)) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((C6982b) obj).f28045a.equals(str2)) {
                        break;
                    }
                }
            }
            C6982b c6982b = (C6982b) obj;
            m12293d(str, c6982b != null ? c6982b.f28046b : "Any", AbstractC6929b.m12224b(-1930261332, new C3819Q0(str2, interfaceC5042c, list, 3), c5155q), c5155q, 390);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7020u(str, list, str2, interfaceC5042c, i8);
        }
    }

    /* renamed from: c */
    public static final void m12292c(String str, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-1478400237);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 4, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q, (i9 & 14) | 48, 0, 65528);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4201x1(i8, 6, str);
        }
    }

    /* renamed from: d */
    public static final void m12293d(String str, String str2, C6928a c6928a, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1295452223);
        int i9 = i8 | (c5155q2.m8520g(str2) ? 32 : 16);
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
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
            C6076b c6076b = C6076b.f24403a;
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C6367S(25, interfaceC5122Z2);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            AbstractC4554b0.m7596b(str, null, null, str2, (InterfaceC5040a) m8497O2, false, false, false, false, null, null, null, c5155q2, ((i9 << 6) & 7168) | 24582, 0, 8166);
            InterfaceC7738q mo590a = c6076b.mo590a(c7735n, C7723b.f31607u);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, mo590a);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
            c5155q2.m8506Y(5004770);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                m8497O3 = new C6367S(26, interfaceC5122Z);
                c5155q2.m8525i0(m8497O3);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q2.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O3, AbstractC6079e.m10218i(c7735n, 0.0f, 420, 1), 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(-398959822, new C3905j2(c6928a, interfaceC5122Z, 1), c5155q2), c5155q, 432, 2040);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(str, str2, c6928a, i8, 20);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [W.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v5, types: [i0.q] */
    /* JADX WARN: Type inference failed for: r1v3, types: [e0.a] */
    /* renamed from: e */
    public static final void m12294e(final DiscoverOptions discoverOptions, final C6961I0 c6961i0, final InterfaceC5040a interfaceC5040a, C5155q c5155q, final int i8) {
        InterfaceC5122Z interfaceC5122Z;
        Object obj;
        Iterable iterable;
        int i9;
        InterfaceC5040a interfaceC5040a2;
        C7735n c7735n;
        String str;
        ?? r15 = c5155q;
        r15.m8509a0(2025590825);
        int i10 = (i8 & 6) == 0 ? (r15.m8524i(discoverOptions) ? 4 : 2) | i8 : i8;
        if ((i8 & 48) == 0) {
            i10 |= r15.m8524i(c6961i0) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= r15.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && r15.m8487E()) {
            r15.m8500S();
        } else {
            DiscoverFilters m12260k = c6961i0.m12260k();
            C3679c c3679c = (C3679c) r15.m8530l(AbstractC3682f.f13371a);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c6961i0.f27912D, r15);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c6961i0.f27914F, r15);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(c6961i0.f27943w, r15);
            InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) r15.m8530l(AbstractC1652w0.f5734n);
            InterfaceC10248g interfaceC10248g = (InterfaceC10248g) r15.m8530l(AbstractC1652w0.f5727g);
            r15.m8506Y(1849434622);
            Object m8497O = r15.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8497O == obj2) {
                m8497O = AbstractC0203L.m520u(r15);
            }
            C10257p c10257p = (C10257p) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, r15, false);
            C5112U c5112u = C5112U.f20651r;
            if (m507h == obj2) {
                m507h = AbstractC5157r.m8564S(Boolean.valueOf(!c3679c.m6847i()), c5112u);
                r15.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, r15, false);
            if (m507h2 == obj2) {
                m507h2 = AbstractC5157r.m8564S("", c5112u);
                r15.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, r15, false);
            if (m507h3 == obj2) {
                m507h3 = Integer.valueOf(Year.now().getValue());
                r15.m8525i0(m507h3);
            }
            int intValue = ((Number) m507h3).intValue();
            r15.m8536q(false);
            Integer year = m12260k.getYear();
            r15.m8506Y(5004770);
            boolean m8520g = r15.m8520g(year);
            Object m8497O2 = r15.m8497O();
            if (m8520g || m8497O2 == obj2) {
                List list = C6961I0.f27902R;
                interfaceC5122Z = interfaceC5122Z3;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C6982b c6982b = (C6982b) it.next();
                    String str2 = c6982b.f28046b;
                    Iterator it2 = it;
                    Integer year2 = m12260k.getYear();
                    if (year2 != null) {
                        str2 = str2 + " " + year2;
                    }
                    String str3 = c6982b.f28045a;
                    AbstractC5444k.m9028h(str2, "label");
                    arrayList.add(new C6982b(str3, str2));
                    it = it2;
                }
                r15.m8525i0(arrayList);
                obj = arrayList;
            } else {
                interfaceC5122Z = interfaceC5122Z3;
                obj = m8497O2;
            }
            List list2 = (List) obj;
            r15.m8536q(false);
            List<MediaTag> tags = discoverOptions.getTags();
            Set<String> tags2 = m12260k.getTags();
            Set<String> excludedTags = m12260k.getExcludedTags();
            String str4 = (String) interfaceC5122Z.getValue();
            r15.m8506Y(-1224400529);
            boolean m8520g2 = r15.m8520g(tags) | r15.m8520g(tags2) | r15.m8520g(excludedTags) | r15.m8520g(str4);
            Object m8497O3 = r15.m8497O();
            if (m8520g2 || m8497O3 == obj2) {
                List<MediaTag> tags3 = discoverOptions.getTags();
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = tags3.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    MediaTag mediaTag = (MediaTag) next;
                    Iterator it4 = it3;
                    if (m12260k.getTags().contains(mediaTag.getName()) || m12260k.getExcludedTags().contains(mediaTag.getName())) {
                        arrayList2.add(next);
                    }
                    it3 = it4;
                }
                if (AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue())) {
                    iterable = C1157z.f3959m;
                } else {
                    List<MediaTag> tags4 = discoverOptions.getTags();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it5 = tags4.iterator();
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        Iterator it6 = it5;
                        int i11 = i10;
                        if (AbstractC7049p.m12340O0(((MediaTag) next2).getName(), (String) interfaceC5122Z.getValue(), true)) {
                            arrayList3.add(next2);
                        }
                        i10 = i11;
                        it5 = it6;
                    }
                    iterable = arrayList3;
                }
                i9 = i10;
                ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList2, iterable);
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size = m2317c1.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj3 = m2317c1.get(i12);
                    i12++;
                    ArrayList arrayList5 = m2317c1;
                    if (hashSet.add(((MediaTag) obj3).getName())) {
                        arrayList4.add(obj3);
                    }
                    m2317c1 = arrayList5;
                }
                m8497O3 = AbstractC1147p.m2326l1(arrayList4, 36);
                r15.m8525i0(m8497O3);
            } else {
                i9 = i10;
            }
            List list3 = (List) m8497O3;
            r15.m8536q(false);
            Boolean valueOf = Boolean.valueOf(c3679c.m6847i());
            r15.m8506Y(-1746271574);
            boolean m8520g3 = r15.m8520g(c3679c);
            Object m8497O4 = r15.m8497O();
            if (m8520g3 || m8497O4 == obj2) {
                m8497O4 = new C6954F(c3679c, c10257p, interfaceC5122Z2, null);
                r15.m8525i0(m8497O4);
            }
            r15.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, r15, valueOf);
            Object m8497O5 = r15.m8497O();
            if (m8497O5 == obj2) {
                m8497O5 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(r15), r15);
            }
            C10207e c10207e = ((C5171y) m8497O5).f20858m;
            ?? m12224b = AbstractC6929b.m12224b(1959901488, new C3920m2(c6961i0, c3679c, m8606z3, 10), r15);
            C6928a m12224b2 = AbstractC6929b.m12224b(-77631638, new C5280L(1, interfaceC5040a), r15);
            C6928a m12224b3 = AbstractC6929b.m12224b(-483016439, new C6973T(c6961i0, m12260k, list2, c3679c, discoverOptions, interfaceC10248g, list3, interfaceC1599e1, intValue, interfaceC5122Z, interfaceC5122Z2, m8606z2, m8606z), r15);
            boolean z8 = !discoverOptions.getTags().isEmpty();
            r15.m8506Y(-1633490746);
            boolean z9 = c6961i0.f27922b;
            boolean m8522h = r15.m8522h(z8) | r15.m8522h(z9);
            Object m8497O6 = r15.m8497O();
            if (m8522h || m8497O6 == obj2) {
                if (z9) {
                    m8497O6 = AbstractC1148q.m2345h0(EnumC7008o.f28237n, EnumC7008o.f28238o, EnumC7008o.f28239p);
                } else {
                    C3208b c3208b = EnumC7008o.f28242s;
                    ArrayList arrayList6 = new ArrayList();
                    c3208b.getClass();
                    C1134c c1134c = new C1134c(0, c3208b);
                    while (c1134c.hasNext()) {
                        Object next3 = c1134c.next();
                        if (((EnumC7008o) next3) != EnumC7008o.f28240q || !discoverOptions.getTags().isEmpty()) {
                            arrayList6.add(next3);
                        }
                    }
                    m8497O6 = arrayList6;
                }
                r15.m8525i0(m8497O6);
            }
            List list4 = (List) m8497O6;
            r15.m8536q(false);
            r15.m8506Y(973141428);
            if (c3679c.m6847i()) {
                AbstractC3489c.m6447a(false, interfaceC5040a, r15, (i9 >> 3) & 112, 1);
                r15.m8506Y(1849434622);
                Object m8497O7 = r15.m8497O();
                if (m8497O7 == obj2) {
                    m8497O7 = AbstractC5157r.m8562Q(0);
                    r15.m8525i0(m8497O7);
                }
                C5130d0 c5130d0 = (C5130d0) m8497O7;
                r15.m8536q(false);
                C7735n c7735n2 = C7735n.f31624m;
                InterfaceC7738q m13361d = AbstractC7739r.m13361d(AbstractC6079e.f24408c, 20.0f);
                long m17061c = C10548x.m17061c(0.58f, C10548x.f44714b);
                C2792A c2792a = AbstractC10513V.f44630a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(m13361d, m17061c, c2792a);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                int i13 = r15.f20740P;
                InterfaceC5142j0 m8533n = r15.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(r15, m10176b);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                r15.m8513c0();
                if (r15.f20739O) {
                    r15.m8532m(c1388j);
                } else {
                    r15.m8531l0();
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, r15, m587e);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, r15, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (r15.f20739O || !AbstractC5444k.m9023c(r15.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, r15, i13, c1386i3);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, r15, m13360c);
                DiscoverFilters discoverFilters = m12260k;
                InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC6079e.m10214e(AbstractC6079e.m10212c(C6076b.f24403a.mo590a(c7735n2, C7723b.f31604r), 1.0f), 0.72f), ((C4370i0) r15.m8530l(AbstractC4380k0.f16860a)).f16783p, c2792a);
                r15.m8506Y(1849434622);
                Object m8497O8 = r15.m8497O();
                if (m8497O8 == obj2) {
                    m8497O8 = new C5963W(16);
                    r15.m8525i0(m8497O8);
                }
                r15.m8536q(false);
                InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6093a.m10256a(m10176b2, (InterfaceC5042c) m8497O8));
                r15.m8506Y(1849434622);
                Object m8497O9 = r15.m8497O();
                if (m8497O9 == obj2) {
                    m8497O9 = new C5963W(18);
                    r15.m8525i0(m8497O9);
                }
                r15.m8536q(false);
                InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10182a, false, (InterfaceC5042c) m8497O9);
                float f8 = 24;
                InterfaceC7738q m10200k = AbstractC6075a.m10200k(m5612a, f8, 20, f8, f8);
                C0222c c0222c = AbstractC0240l.f808c;
                C7728g c7728g = C7723b.f31611y;
                C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, r15, 0);
                int i14 = r15.f20740P;
                InterfaceC5142j0 m8533n2 = r15.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(r15, m10200k);
                r15.m8513c0();
                if (r15.f20739O) {
                    r15.m8532m(c1388j);
                } else {
                    r15.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, r15, m591a);
                AbstractC5157r.m8579d0(c1386i2, r15, m8533n2);
                if (r15.f20739O || !AbstractC5444k.m9023c(r15.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, r15, i14, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, r15, m13360c2);
                C0183B c0183b = C0183B.f648a;
                m12224b.mo3i(r15, 6);
                InterfaceC7738q m10182a2 = AbstractC6070f.m10182a(AbstractC6095c.m10263a(AbstractC6075a.m10201l(c7735n2, 0.0f, 10, 0.0f, 0.0f, 13)));
                float f9 = 6;
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f9), C7723b.f31608v, r15, 6);
                int i15 = r15.f20740P;
                InterfaceC5142j0 m8533n3 = r15.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(r15, m10182a2);
                r15.m8513c0();
                if (r15.f20739O) {
                    r15.m8532m(c1388j);
                } else {
                    r15.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, r15, m589b);
                AbstractC5157r.m8579d0(c1386i2, r15, m8533n3);
                if (r15.f20739O || !AbstractC5444k.m9023c(r15.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, r15, i15, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, r15, m13360c3);
                r15.m8506Y(-1265522932);
                int i16 = 0;
                C5155q c5155q2 = r15;
                for (Object obj4 : list4) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    EnumC7008o enumC7008o = (EnumC7008o) obj4;
                    String str5 = enumC7008o.f28243m;
                    DiscoverFilters discoverFilters2 = discoverFilters;
                    int m12286a = enumC7008o.m12286a(discoverFilters2);
                    boolean z10 = c5130d0.m8389f() == i16;
                    c5155q2.m8506Y(-1633490746);
                    boolean m8516e = c5155q2.m8516e(i16);
                    Object m8497O10 = c5155q2.m8497O();
                    if (m8516e || m8497O10 == obj2) {
                        m8497O10 = new C4793r(i16, c5130d0, 2);
                        c5155q2.m8525i0(m8497O10);
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O10;
                    c5155q2.m8536q(false);
                    if (i16 == 0) {
                        interfaceC5040a2 = interfaceC5040a3;
                        c7735n = AbstractC6093a.m10257b(c7735n2, c10257p);
                        str = str5;
                    } else {
                        interfaceC5040a2 = interfaceC5040a3;
                        c7735n = c7735n2;
                        str = str5;
                    }
                    C5155q c5155q3 = c5155q2;
                    m12305p(m12286a, 0, interfaceC5040a2, c5155q3, c7735n, str, z10);
                    c5155q2 = c5155q3;
                    i16 = i17;
                    discoverFilters = discoverFilters2;
                }
                C5155q c5155q4 = c5155q2;
                c5155q4.m8536q(false);
                c5155q4.m8536q(true);
                c5155q4.m8504W(-2081237560, Integer.valueOf(c5130d0.m8389f()));
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC8970b.m15015T(AbstractC6079e.m10214e(AbstractC0165m.m388K(c7735n2), 1.0f), AbstractC8970b.m15009J(c5155q4)), 0.0f, 12, 1);
                C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(f9), c7728g, c5155q4, 6);
                int i18 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q4.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q4, m10199j);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j2);
                } else {
                    c5155q4.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m591a2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n4);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i18))) {
                    AbstractC10303E.m16437A(i18, c5155q4, i18, c1386i5);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c4);
                m12224b3.mo358l(c0183b, list4.get(AbstractC3487a.m6301E(c5130d0.m8389f(), 0, AbstractC1148q.m2344g0(list4))), c5155q4, 390);
                c5155q4.m8536q(true);
                c5155q4.m8536q(false);
                m12224b2.mo3i(c5155q4, 6);
                c5155q4.m8536q(true);
                c5155q4.m8536q(true);
                c5155q4.m8536q(false);
                C5154p0 m8541v = c5155q4.m8541v();
                if (m8541v != null) {
                    final int i19 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: e5.z
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj5, Object obj6) {
                            int i20 = i19;
                            C5155q c5155q5 = (C5155q) obj5;
                            ((Integer) obj6).intValue();
                            switch (i20) {
                                case 0:
                                    AbstractC7027x0.m12294e(discoverOptions, c6961i0, interfaceC5040a, c5155q5, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                default:
                                    AbstractC7027x0.m12294e(discoverOptions, c6961i0, interfaceC5040a, c5155q5, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            r15.m8536q(false);
            C4221B2 m7507f = AbstractC4416r1.m7507f(6, 2, r15);
            r15.m8506Y(5004770);
            boolean m8524i = r15.m8524i(list4);
            Object m8497O11 = r15.m8497O();
            if (m8524i || m8497O11 == obj2) {
                m8497O11 = new C4911E(1, list4);
                r15.m8525i0(m8497O11);
            }
            r15.m8536q(false);
            AbstractC4416r1.m7502a(interfaceC5040a, null, m7507f, 0.0f, null, ((C4370i0) r15.m8530l(AbstractC4380k0.f16860a)).f16783p, 0L, 0.0f, 0L, null, null, null, AbstractC6929b.m12224b(962021382, new C6960I(m12224b, AbstractC0959O.m2060b(0, (InterfaceC5040a) m8497O11, r15, 3), m12224b2, list4, m12260k, c10207e, m12224b3), r15), c5155q, (i9 >> 6) & 14, 4058);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i20 = 1;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: e5.z
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj5, Object obj6) {
                    int i202 = i20;
                    C5155q c5155q5 = (C5155q) obj5;
                    ((Integer) obj6).intValue();
                    switch (i202) {
                        case 0:
                            AbstractC7027x0.m12294e(discoverOptions, c6961i0, interfaceC5040a, c5155q5, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                        default:
                            AbstractC7027x0.m12294e(discoverOptions, c6961i0, interfaceC5040a, c5155q5, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: f */
    public static final void m12295f(int i8, InterfaceC5042c interfaceC5042c, C5155q c5155q, String str, String str2, List list) {
        InterfaceC5122Z interfaceC5122Z;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1782918934);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q2.m8520g(str2) ? 32 : 16) | (c5155q2.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q2.m8524i(list) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8502U();
            if ((i8 & 1) != 0 && !c5155q2.m8485C()) {
                c5155q2.m8500S();
            }
            c5155q2.m8537r();
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C1522f m3265a = AbstractC1523g.m3265a();
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j8 = ((C4370i0) c5155q2.m8530l(c5115v0)).f16785r;
            long j9 = ((C4370i0) c5155q2.m8530l(c5115v0)).f16786s;
            c5155q2.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O2 = c5155q2.m8497O();
            if (z8 || m8497O2 == c5112u) {
                m8497O2 = new C1995A1(str, 15);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(c7735n, false, (InterfaceC5042c) m8497O2);
            c5155q2.m8506Y(5004770);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C6367S(27, interfaceC5122Z2);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            AbstractC4358f3.m7463b((InterfaceC5040a) m8497O3, m5612a, false, m3265a, j8, j9, 0.0f, null, null, AbstractC6929b.m12224b(-176618631, new C3018N(str, 9), c5155q2), c5155q2, 6, 964);
            boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
            c5155q2.m8506Y(5004770);
            Object m8497O4 = c5155q2.m8497O();
            if (m8497O4 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                m8497O4 = new C6367S(28, interfaceC5122Z);
                c5155q2.m8525i0(m8497O4);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q2.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(780854751, new C3869c1(6, list, str2, interfaceC5042c, interfaceC5122Z, false), c5155q2), c5155q, 48, 2044);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7020u(str, str2, interfaceC5042c, list, i8);
        }
    }

    /* renamed from: g */
    public static final void m12296g(final List list, final DiscoverFilters discoverFilters, final int i8, final C7012q c7012q, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5042c interfaceC5042c, final C0488K c0488k, final float f8, final float f9, final boolean z8, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final InterfaceC5040a interfaceC5040a5, final InterfaceC5040a interfaceC5040a6, final boolean z9, final InterfaceC5042c interfaceC5042c2, final boolean z10, final InterfaceC5042c interfaceC5042c3, final InterfaceC5042c interfaceC5042c4, final InterfaceC5040a interfaceC5040a7, C5155q c5155q, final int i9) {
        float f10;
        boolean z11;
        C5155q c5155q2;
        c5155q.m8509a0(624256767);
        int i10 = i9 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8524i(discoverFilters) ? 32 : 16) | (c5155q.m8516e(i8) ? 256 : 128) | (c5155q.m8520g(c7012q) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5040a2) ? 131072 : 65536) | (c5155q.m8524i(interfaceC5042c) ? 1048576 : 524288) | (c5155q.m8520g(c0488k) ? 8388608 : 4194304) | (c5155q.m8514d(f8) ? 67108864 : 33554432) | (c5155q.m8514d(f9) ? 536870912 : 268435456);
        int i11 = (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a3) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a4) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a5) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a6) ? 16384 : 8192) | (c5155q.m8522h(z9) ? 131072 : 65536) | (c5155q.m8524i(interfaceC5042c2) ? 1048576 : 524288) | (c5155q.m8522h(z10) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5042c3) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5042c4) ? 536870912 : 268435456);
        if ((i10 & 306783379) == 306783378 && (i11 & 306783379) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5112U c5112u = C5145l.f20694a;
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            if (c3679c.m6847i()) {
                f10 = f28338b;
            } else {
                f10 = c3679c.m6847i() ? 145 : c3679c.m6845g() ? 150 : c3679c.m6846h() ? 132 : 100;
            }
            c5155q.m8506Y(-1384623482);
            if (list.isEmpty()) {
                InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10135L, c5155q);
                C7735n c7735n = C7735n.f31624m;
                InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6075a.m10201l(AbstractC6079e.f24408c, 0.0f, f8, 0.0f, 0.0f, 13), 24);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                int i12 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q, 48);
                int i13 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q, i13, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                AbstractC4237E3.m7395b("Nothing matched", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16147h, c5155q, 196614, 0, 65502);
                AbstractC4237E3.m7395b("Try removing a filter or searching another title.", AbstractC6075a.m10201l(c7735n, 0.0f, 4, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16151l, c5155q, 54, 0, 65528);
                c5155q.m8506Y(936913725);
                if (!z10 && discoverFilters.getDubbedOnly()) {
                    AbstractC4237E3.m7395b("The dub filter only shows titles a dub has been found for.", AbstractC6075a.m10201l(c7735n, 0.0f, 10, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16151l, c5155q, 54, 0, 65016);
                }
                c5155q.m8536q(false);
                c5155q.m8506Y(936931993);
                if (!z10 && discoverFilters.getHideWatched() != WatchedFilter.OFF) {
                    AbstractC4237E3.m7395b("Titles you've already watched are hidden. Change \"Already watched\" in the filters to see them.", AbstractC6075a.m10201l(c7735n, 0.0f, 10, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16151l, c5155q, 54, 0, 65016);
                }
                c5155q.m8536q(false);
                if (z10 || !((Boolean) m8606z.getValue()).booleanValue()) {
                    z11 = false;
                    if (z10 || !z9) {
                        c5155q2 = c5155q;
                        c5155q2.m8506Y(-1015589972);
                        c5155q2.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1017813726);
                        AbstractC4237E3.m7395b("Your AniList account hides explicit titles, and applies that to everything this app asks for.", AbstractC6075a.m10201l(c7735n, 0.0f, 18, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16151l, c5155q, 48, 0, 65016);
                        float f11 = 2;
                        AbstractC4237E3.m7395b("Turn on adult content at anilist.co/settings/media.", AbstractC6075a.m10201l(c7735n, 0.0f, f11, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16151l, c5155q, 54, 0, 65016);
                        C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                        AbstractC4362g2.m7470e(interfaceC5040a6, AbstractC3692p.m6856a(AbstractC6075a.m10201l(c7735n, 0.0f, f11, 0.0f, 0.0f, 13), m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q)), null, AbstractC6990f.f28152n, c5155q, ((i11 >> 12) & 14) | 805306368, 492);
                        c5155q2 = c5155q;
                        c5155q2.m8536q(false);
                    }
                } else {
                    c5155q.m8506Y(-1018922968);
                    AbstractC4237E3.m7395b("Explicit titles are hidden by your settings.", AbstractC6075a.m10201l(c7735n, 0.0f, 18, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16151l, c5155q, 54, 0, 65528);
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
                    C4228D m6860b = m6858c2.m6860b(AbstractC4233E.m7393h(c5155q));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6075a.m10201l(c7735n, 0.0f, 2, 0.0f, 0.0f, 13), m6858c2, AbstractC1523g.m3266b(20), 0.0f, c5155q, 6, 4);
                    c5155q.m8506Y(5004770);
                    boolean z12 = (i11 & 57344) == 16384;
                    Object m8497O = c5155q.m8497O();
                    if (z12 || m8497O == c5112u) {
                        m8497O = new C3954t1(6, interfaceC5040a6);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    z11 = false;
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O, m6856a, false, null, m6860b, null, AbstractC6990f.f28151m, c5155q, 805306368, 492);
                    c5155q.m8536q(false);
                    c5155q2 = c5155q;
                }
                c5155q2.m8536q(true);
                c5155q2.m8536q(true);
                c5155q2.m8536q(z11);
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    final int i14 = 0;
                    m8541v.f20721d = new InterfaceC5044e(list, discoverFilters, i8, c7012q, interfaceC5040a, interfaceC5040a2, interfaceC5042c, c0488k, f8, f9, z8, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5040a6, z9, interfaceC5042c2, z10, interfaceC5042c3, interfaceC5042c4, interfaceC5040a7, i9, i14) { // from class: e5.t

                        /* renamed from: A */
                        public final /* synthetic */ InterfaceC5040a f28278A;

                        /* renamed from: B */
                        public final /* synthetic */ InterfaceC5040a f28279B;

                        /* renamed from: C */
                        public final /* synthetic */ boolean f28280C;

                        /* renamed from: D */
                        public final /* synthetic */ InterfaceC5042c f28281D;

                        /* renamed from: E */
                        public final /* synthetic */ boolean f28282E;

                        /* renamed from: F */
                        public final /* synthetic */ InterfaceC5042c f28283F;

                        /* renamed from: G */
                        public final /* synthetic */ InterfaceC5042c f28284G;

                        /* renamed from: H */
                        public final /* synthetic */ InterfaceC5040a f28285H;

                        /* renamed from: m */
                        public final /* synthetic */ int f28286m;

                        /* renamed from: n */
                        public final /* synthetic */ List f28287n;

                        /* renamed from: o */
                        public final /* synthetic */ DiscoverFilters f28288o;

                        /* renamed from: p */
                        public final /* synthetic */ int f28289p;

                        /* renamed from: q */
                        public final /* synthetic */ C7012q f28290q;

                        /* renamed from: r */
                        public final /* synthetic */ InterfaceC5040a f28291r;

                        /* renamed from: s */
                        public final /* synthetic */ InterfaceC5040a f28292s;

                        /* renamed from: t */
                        public final /* synthetic */ InterfaceC5042c f28293t;

                        /* renamed from: u */
                        public final /* synthetic */ C0488K f28294u;

                        /* renamed from: v */
                        public final /* synthetic */ float f28295v;

                        /* renamed from: w */
                        public final /* synthetic */ float f28296w;

                        /* renamed from: x */
                        public final /* synthetic */ boolean f28297x;

                        /* renamed from: y */
                        public final /* synthetic */ InterfaceC5040a f28298y;

                        /* renamed from: z */
                        public final /* synthetic */ InterfaceC5040a f28299z;

                        {
                            this.f28286m = i14;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            C5155q c5155q3 = (C5155q) obj;
                            switch (this.f28286m) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(1);
                                    AbstractC7027x0.m12296g(this.f28287n, this.f28288o, this.f28289p, this.f28290q, this.f28291r, this.f28292s, this.f28293t, this.f28294u, this.f28295v, this.f28296w, this.f28297x, this.f28298y, this.f28299z, this.f28278A, this.f28279B, this.f28280C, this.f28281D, this.f28282E, this.f28283F, this.f28284G, this.f28285H, c5155q3, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(1);
                                    AbstractC7027x0.m12296g(this.f28287n, this.f28288o, this.f28289p, this.f28290q, this.f28291r, this.f28292s, this.f28293t, this.f28294u, this.f28295v, this.f28296w, this.f28297x, this.f28298y, this.f28299z, this.f28278A, this.f28279B, this.f28280C, this.f28281D, this.f28282E, this.f28283F, this.f28284G, this.f28285H, c5155q3, m8587h02);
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
            float f12 = c3679c.m6847i() ? 18 : 9;
            c3679c.m6847i();
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC0203L.m520u(c5155q);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19524a(AbstractC6079e.f24408c, null, false, AbstractC6929b.m12224b(-654118955, new C6985c0(c3679c, f10, f12, c0488k, list, interfaceC5040a3, f8, f9, discoverFilters, interfaceC5040a7, c7012q, z10, i8, interfaceC5042c2, interfaceC5040a, interfaceC5040a5, interfaceC5040a2, interfaceC5042c, interfaceC5040a4, interfaceC5042c4, interfaceC5042c3, z8, (C10257p) m8497O2), c5155q), c5155q, 3078, 6);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i15 = 1;
            m8541v2.f20721d = new InterfaceC5044e(list, discoverFilters, i8, c7012q, interfaceC5040a, interfaceC5040a2, interfaceC5042c, c0488k, f8, f9, z8, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5040a6, z9, interfaceC5042c2, z10, interfaceC5042c3, interfaceC5042c4, interfaceC5040a7, i9, i15) { // from class: e5.t

                /* renamed from: A */
                public final /* synthetic */ InterfaceC5040a f28278A;

                /* renamed from: B */
                public final /* synthetic */ InterfaceC5040a f28279B;

                /* renamed from: C */
                public final /* synthetic */ boolean f28280C;

                /* renamed from: D */
                public final /* synthetic */ InterfaceC5042c f28281D;

                /* renamed from: E */
                public final /* synthetic */ boolean f28282E;

                /* renamed from: F */
                public final /* synthetic */ InterfaceC5042c f28283F;

                /* renamed from: G */
                public final /* synthetic */ InterfaceC5042c f28284G;

                /* renamed from: H */
                public final /* synthetic */ InterfaceC5040a f28285H;

                /* renamed from: m */
                public final /* synthetic */ int f28286m;

                /* renamed from: n */
                public final /* synthetic */ List f28287n;

                /* renamed from: o */
                public final /* synthetic */ DiscoverFilters f28288o;

                /* renamed from: p */
                public final /* synthetic */ int f28289p;

                /* renamed from: q */
                public final /* synthetic */ C7012q f28290q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f28291r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5040a f28292s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5042c f28293t;

                /* renamed from: u */
                public final /* synthetic */ C0488K f28294u;

                /* renamed from: v */
                public final /* synthetic */ float f28295v;

                /* renamed from: w */
                public final /* synthetic */ float f28296w;

                /* renamed from: x */
                public final /* synthetic */ boolean f28297x;

                /* renamed from: y */
                public final /* synthetic */ InterfaceC5040a f28298y;

                /* renamed from: z */
                public final /* synthetic */ InterfaceC5040a f28299z;

                {
                    this.f28286m = i15;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    C5155q c5155q3 = (C5155q) obj;
                    switch (this.f28286m) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(1);
                            AbstractC7027x0.m12296g(this.f28287n, this.f28288o, this.f28289p, this.f28290q, this.f28291r, this.f28292s, this.f28293t, this.f28294u, this.f28295v, this.f28296w, this.f28297x, this.f28298y, this.f28299z, this.f28278A, this.f28279B, this.f28280C, this.f28281D, this.f28282E, this.f28283F, this.f28284G, this.f28285H, c5155q3, m8587h0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(1);
                            AbstractC7027x0.m12296g(this.f28287n, this.f28288o, this.f28289p, this.f28290q, this.f28291r, this.f28292s, this.f28293t, this.f28294u, this.f28295v, this.f28296w, this.f28297x, this.f28298y, this.f28299z, this.f28278A, this.f28279B, this.f28280C, this.f28281D, this.f28282E, this.f28283F, this.f28284G, this.f28285H, c5155q3, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x06b9, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r12.m8497O(), java.lang.Integer.valueOf(r7)) == false) goto L284;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0a31  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0afe  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x046b  */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v6, types: [W.q] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22, types: [W.q] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v77, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v78 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12297h(final InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC7738q interfaceC7738q, C6961I0 c6961i0, C3699w c3699w, Integer num, String str, String str2, String str3, C5155q c5155q, final int i8, final int i9) {
        InterfaceC5042c interfaceC5042c4;
        int i10;
        InterfaceC5042c interfaceC5042c5;
        int i11;
        C3699w c3699w2;
        int i12;
        Object obj;
        int i13;
        Object obj2;
        int i14;
        Object obj3;
        int i15;
        String str4;
        int i16;
        InterfaceC5042c interfaceC5042c6;
        InterfaceC5042c interfaceC5042c7;
        C5155q c5155q2;
        C5112U c5112u;
        C3699w c3699w3;
        int i17;
        InterfaceC5042c interfaceC5042c8;
        C3699w c3699w4;
        ?? r12;
        C6961I0 c6961i02;
        ?? r14;
        ?? r15;
        InterfaceC7738q interfaceC7738q2;
        String str5;
        ?? r52;
        boolean z8;
        InterfaceC5113U0 interfaceC5113U0;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean m6847i;
        boolean z12;
        boolean z13;
        ?? r02;
        InterfaceC5122Z interfaceC5122Z;
        C0377o c0377o;
        C0377o c0377o2;
        float f8;
        boolean m8522h;
        Object m8497O;
        boolean z14;
        boolean z15;
        boolean m8520g;
        Object m8497O2;
        C3679c c3679c;
        boolean z16;
        C3699w c3699w5;
        InterfaceC5122Z interfaceC5122Z2;
        boolean m8524i;
        Object m8497O3;
        boolean m8524i2;
        Object m8497O4;
        boolean m8524i3;
        Object m8497O5;
        C5155q c5155q3;
        InterfaceC7738q interfaceC7738q3;
        int i18;
        boolean z17;
        C6928a c6928a;
        C7735n c7735n;
        C10257p c10257p;
        C6961I0 c6961i03;
        InterfaceC5122Z interfaceC5122Z3;
        int i19;
        InterfaceC3532w interfaceC3532w;
        InterfaceC5122Z interfaceC5122Z4;
        C7735n c7735n2;
        C5112U c5112u2;
        InterfaceC5042c interfaceC5042c9;
        C6928a c6928a2;
        InterfaceC5122Z interfaceC5122Z5;
        C6076b c6076b;
        boolean z18;
        C6961I0 c6961i04;
        C0488K c0488k;
        C3679c c3679c2;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        ?? r9;
        ?? r42;
        C5155q c5155q4;
        C5155q c5155q5;
        C5112U c5112u3;
        InterfaceC5122Z interfaceC5122Z9;
        int i20;
        int i21;
        C6961I0 c6961i05;
        C5155q c5155q6;
        final C6961I0 c6961i06;
        final InterfaceC5042c interfaceC5042c10;
        final ?? r72;
        final ?? r92;
        final String str6;
        final ?? r8;
        final C3699w c3699w6;
        final InterfaceC7738q interfaceC7738q4;
        final InterfaceC5042c interfaceC5042c11;
        int i22;
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        c5155q.m8509a0(531419584);
        int i23 = i8 | (c5155q.m8524i(interfaceC5042c) ? 4 : 2);
        int i24 = i9 & 2;
        if (i24 != 0) {
            i10 = i23 | 48;
            interfaceC5042c4 = interfaceC5042c2;
        } else {
            interfaceC5042c4 = interfaceC5042c2;
            i10 = i23 | (c5155q.m8524i(interfaceC5042c4) ? 32 : 16);
        }
        int i25 = i9 & 4;
        if (i25 != 0) {
            i11 = i10 | 384;
            interfaceC5042c5 = interfaceC5042c3;
        } else {
            interfaceC5042c5 = interfaceC5042c3;
            i11 = i10 | (c5155q.m8524i(interfaceC5042c5) ? 256 : 128);
        }
        C6961I0 c6961i07 = c6961i0;
        int i26 = i11 | 3072 | (((i9 & 16) == 0 && c5155q.m8524i(c6961i07)) ? 16384 : 8192);
        int i27 = i9 & 32;
        if (i27 != 0) {
            i12 = i26 | 196608;
            c3699w2 = c3699w;
        } else {
            c3699w2 = c3699w;
            i12 = i26 | (c5155q.m8520g(c3699w2) ? 131072 : 65536);
        }
        int i28 = i9 & 64;
        if (i28 != 0) {
            i13 = i12 | 1572864;
            obj = num;
        } else {
            obj = num;
            i13 = i12 | (c5155q.m8520g(obj) ? 1048576 : 524288);
        }
        int i29 = 128 & i9;
        if (i29 != 0) {
            i14 = i13 | 12582912;
            obj2 = str;
        } else {
            obj2 = str;
            i14 = i13 | (c5155q.m8520g(obj2) ? 8388608 : 4194304);
        }
        int i30 = 256 & i9;
        if (i30 != 0) {
            i15 = i14 | 100663296;
            obj3 = str2;
        } else {
            obj3 = str2;
            i15 = i14 | (c5155q.m8520g(obj3) ? 67108864 : 33554432);
        }
        int i31 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i31 != 0) {
            i16 = i15 | 805306368;
            str4 = str3;
        } else {
            str4 = str3;
            i16 = i15 | (c5155q.m8520g(str4) ? 536870912 : 268435456);
        }
        int i32 = i16;
        if ((i32 & 306783379) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5042c11 = interfaceC5042c4;
            interfaceC5042c10 = interfaceC5042c5;
            r92 = obj3;
            r8 = obj2;
            c6961i06 = c6961i07;
            interfaceC7738q4 = interfaceC7738q;
            str6 = str4;
            c3699w6 = c3699w2;
            c5155q6 = c5155q;
            r72 = obj;
        } else {
            c5155q.m8502U();
            int i33 = i8 & 1;
            C5112U c5112u4 = C5145l.f20694a;
            C7735n c7735n3 = C7735n.f31624m;
            if (i33 == 0 || c5155q.m8485C()) {
                if (i24 != 0) {
                    c5155q.m8506Y(1849434622);
                    Object m8497O6 = c5155q.m8497O();
                    if (m8497O6 == c5112u4) {
                        m8497O6 = new C5963W(20);
                        c5155q.m8525i0(m8497O6);
                    }
                    interfaceC5042c6 = (InterfaceC5042c) m8497O6;
                    c5155q.m8536q(false);
                } else {
                    interfaceC5042c6 = interfaceC5042c4;
                }
                if (i25 != 0) {
                    c5155q.m8506Y(1849434622);
                    Object m8497O7 = c5155q.m8497O();
                    if (m8497O7 == c5112u4) {
                        m8497O7 = C6989e0.f28138m;
                        c5155q.m8525i0(m8497O7);
                    }
                    c5155q.m8536q(false);
                    interfaceC5042c7 = (InterfaceC5042c) m8497O7;
                } else {
                    interfaceC5042c7 = interfaceC5042c5;
                }
                if ((i9 & 16) != 0) {
                    c5155q.m8507Z(1729797275);
                    InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
                    if (m5542a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    c5112u = c5112u4;
                    AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C6961I0.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                    C5155q c5155q7 = c5155q;
                    c5155q7.m8536q(false);
                    i32 &= -57345;
                    c6961i07 = (C6961I0) m7883a0;
                    c3699w3 = null;
                    c5155q2 = c5155q7;
                } else {
                    c5155q2 = c5155q;
                    c5112u = c5112u4;
                    c3699w3 = null;
                }
                i17 = 0;
                if (i27 != 0) {
                    c3699w2 = c3699w3;
                }
                if (i28 != 0) {
                    obj = c3699w3;
                }
                if (i29 != 0) {
                    obj2 = c3699w3;
                }
                if (i30 != 0) {
                    obj3 = c3699w3;
                }
                C3699w c3699w7 = c3699w2;
                interfaceC5042c8 = interfaceC5042c6;
                c3699w4 = c3699w7;
                r12 = obj3;
                c6961i02 = c6961i07;
                r14 = obj;
                r15 = obj2;
                interfaceC7738q2 = c7735n3;
                r52 = c5155q2;
                str5 = i31 != 0 ? c3699w3 : str3;
            } else {
                c5155q.m8500S();
                if ((i9 & 16) != 0) {
                    i32 &= -57345;
                }
                interfaceC5042c7 = interfaceC5042c5;
                r52 = c5155q;
                c5112u = c5112u4;
                r12 = obj3;
                c3699w4 = c3699w2;
                c6961i02 = c6961i07;
                r14 = obj;
                i17 = 0;
                str5 = str3;
                interfaceC5042c8 = interfaceC5042c4;
                r15 = obj2;
                interfaceC7738q2 = interfaceC7738q;
            }
            r52.m8537r();
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c6961i02.f27935o, r52);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c6961i02.f27939s, r52);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(c6961i02.f27941u, r52);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(c6961i02.f27945y, r52);
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(c6961i02.f27937q, r52);
            InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(c6961i02.f27909A, r52);
            InterfaceC5122Z m8606z7 = AbstractC5157r.m8606z(c6961i02.f27943w, r52);
            InterfaceC5122Z m8606z8 = AbstractC5157r.m8606z(c6961i02.f27932l, r52);
            C3679c c3679c3 = (C3679c) r52.m8530l(AbstractC3682f.f13371a);
            C0488K m1263a = AbstractC0491N.m1263a(i17, 3, r52);
            r52.m8506Y(1849434622);
            Object m8497O8 = r52.m8497O();
            C5112U c5112u5 = C5112U.f20651r;
            C5112U c5112u6 = c5112u;
            if (m8497O8 == c5112u6) {
                m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u5);
                r52.m8525i0(m8497O8);
            }
            InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) m8497O8;
            C3699w c3699w8 = c3699w4;
            Object m507h = AbstractC0203L.m507h(1849434622, r52, false);
            if (m507h == c5112u6) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u5);
                r52.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) m507h;
            r52.m8536q(false);
            Object m8497O9 = r52.m8497O();
            if (m8497O9 == c5112u6) {
                m8497O9 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(r52), r52);
            }
            C10207e c10207e = ((C5171y) m8497O9).f20858m;
            r52.m8506Y(1849434622);
            Object m8497O10 = r52.m8497O();
            if (m8497O10 == c5112u6) {
                m8497O10 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u5);
                r52.m8525i0(m8497O10);
            }
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) m8497O10;
            Object m507h2 = AbstractC0203L.m507h(1849434622, r52, false);
            if (m507h2 == c5112u6) {
                m507h2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u5);
                r52.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, r52, false);
            if (m507h3 == c5112u6) {
                m507h3 = AbstractC0203L.m520u(r52);
            }
            C10257p c10257p2 = (C10257p) m507h3;
            r52.m8536q(false);
            boolean z19 = c3679c3.m6847i() && ((DiscoverFilters) m8606z5.getValue()).getSeason() != null;
            r52.m8506Y(1052079214);
            r52.m8506Y(5004770);
            boolean m8520g2 = r52.m8520g(m1263a);
            Object m8497O11 = r52.m8497O();
            if (m8520g2 || m8497O11 == c5112u6) {
                m8497O11 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u5);
                r52.m8525i0(m8497O11);
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m8497O11;
            r52.m8536q(false);
            r52.m8506Y(5004770);
            boolean m8520g3 = r52.m8520g(m1263a);
            Object m8497O12 = r52.m8497O();
            if (m8520g3 || m8497O12 == c5112u6) {
                z8 = false;
                m8497O12 = AbstractC5157r.m8552G(new C7014r(m1263a, false ? 1 : 0));
                r52.m8525i0(m8497O12);
            } else {
                z8 = false;
            }
            InterfaceC5113U0 interfaceC5113U02 = (InterfaceC5113U0) m8497O12;
            r52.m8536q(z8);
            r52.m8506Y(-1633490746);
            boolean m8520g4 = r52.m8520g(m1263a) | r52.m8520g(interfaceC5122Z14);
            Object m8497O13 = r52.m8497O();
            if (m8520g4 || m8497O13 == c5112u6) {
                interfaceC5113U0 = interfaceC5113U02;
                m8497O13 = new C7025w0(m1263a, interfaceC5122Z14, null);
                r52.m8525i0(m8497O13);
            } else {
                interfaceC5113U0 = interfaceC5113U02;
            }
            r52.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O13, r52, m1263a);
            boolean z20 = ((Boolean) interfaceC5113U0.getValue()).booleanValue() || ((Boolean) interfaceC5122Z14.getValue()).booleanValue();
            r52.m8536q(false);
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) r52.m8530l(AbstractC1652w0.f5726f);
            r52.m8506Y(1849434622);
            Object m8497O14 = r52.m8497O();
            if (m8497O14 == c5112u6) {
                z9 = z20;
                m8497O14 = AbstractC5157r.m8564S(new C6450e(0), c5112u5);
                r52.m8525i0(m8497O14);
            } else {
                z9 = z20;
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m8497O14;
            r52.m8536q(false);
            int mo611N = interfaceC6447b.mo611N(((C6450e) interfaceC5122Z15.getValue()).f25985m);
            r52.m8506Y(-1633490746);
            boolean m8520g5 = r52.m8520g(m1263a) | r52.m8516e(mo611N);
            Object m8497O15 = r52.m8497O();
            if (m8520g5 || m8497O15 == c5112u6) {
                z10 = false;
                m8497O15 = AbstractC5157r.m8552G(new C6944A(m1263a, mo611N, false ? 1 : 0));
                r52.m8525i0(m8497O15);
            } else {
                z10 = false;
            }
            InterfaceC5113U0 interfaceC5113U03 = (InterfaceC5113U0) m8497O15;
            r52.m8536q(z10);
            boolean booleanValue = c3679c3.m6847i() ? ((Boolean) interfaceC5122Z12.getValue()).booleanValue() : z9 || (!c3679c3.m6847i() && ((Boolean) interfaceC5113U03.getValue()).booleanValue());
            if (c3699w8 != null && c3699w8.m6868a()) {
                z11 = true;
                m6847i = c3679c3.m6847i();
                z12 = !m6847i;
                boolean z21 = z11;
                r52.m8506Y(-406761351);
                r52.m8506Y(-406761263);
                z13 = m6847i && AbstractC3923n0.m7114d(EnumC2947w.f10647s, r52);
                r52.m8536q(false);
                if (z13) {
                    r02 = 0;
                    interfaceC5122Z = interfaceC5122Z15;
                    c0377o = null;
                } else {
                    r52.m8506Y(1849434622);
                    Object m8497O16 = r52.m8497O();
                    if (m8497O16 == c5112u6) {
                        m8497O16 = new C0377o();
                        r52.m8525i0(m8497O16);
                    }
                    C0377o c0377o3 = (C0377o) m8497O16;
                    r02 = 0;
                    r52.m8536q(false);
                    interfaceC5122Z = interfaceC5122Z15;
                    c0377o = c0377o3;
                }
                r52.m8536q(r02);
                if (m6847i) {
                    f8 = ((C6450e) interfaceC5122Z.getValue()).f25985m;
                    c0377o2 = c0377o;
                } else {
                    c0377o2 = c0377o;
                    f8 = (float) r02;
                }
                float f9 = (!c3679c3.m6847i() || ((DiscoverFilters) m8606z5.getValue()).getSeason() == null) ? 0 : f28337a + 12;
                InterfaceC10248g interfaceC10248g = (InterfaceC10248g) r52.m8530l(AbstractC1652w0.f5727g);
                InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) r52.m8530l(AbstractC1652w0.f5734n);
                Boolean valueOf = Boolean.valueOf(z12);
                Boolean valueOf2 = Boolean.valueOf(booleanValue);
                InterfaceC5042c interfaceC5042c12 = interfaceC5042c8;
                r52.m8506Y(-1224400529);
                m8522h = r52.m8522h(z12) | r52.m8522h(booleanValue) | r52.m8520g(interfaceC1599e1) | r52.m8524i(interfaceC10248g);
                m8497O = r52.m8497O();
                if (!m8522h || m8497O == c5112u6) {
                    boolean z22 = booleanValue;
                    z14 = z12;
                    m8497O = new C6991f0(z14, z22, interfaceC1599e1, interfaceC10248g, null);
                    z15 = z22;
                    r52.m8525i0(m8497O);
                } else {
                    z14 = z12;
                    z15 = booleanValue;
                }
                r52.m8536q(false);
                AbstractC5157r.m8586h(valueOf, valueOf2, (InterfaceC5044e) m8497O, r52);
                Boolean valueOf3 = Boolean.valueOf(c3679c3.m6847i());
                Boolean valueOf4 = Boolean.valueOf(z15);
                Boolean bool = (Boolean) interfaceC5122Z13.getValue();
                bool.getClass();
                Object[] objArr = {valueOf3, valueOf4, bool, Boolean.valueOf(z21)};
                r52.m8506Y(-1224400529);
                m8520g = r52.m8520g(c3679c3) | r52.m8522h(z15) | ((i32 & 458752) != 131072);
                m8497O2 = r52.m8497O();
                if (!m8520g || m8497O2 == c5112u6) {
                    boolean z23 = z15;
                    m8497O2 = new C6993g0(c3679c3, z23, c3699w8, interfaceC5122Z13, null);
                    c3679c = c3679c3;
                    z16 = z23;
                    c3699w5 = c3699w8;
                    interfaceC5122Z2 = interfaceC5122Z13;
                    r52.m8525i0(m8497O2);
                } else {
                    c3699w5 = c3699w8;
                    interfaceC5122Z2 = interfaceC5122Z13;
                    c3679c = c3679c3;
                    z16 = z15;
                }
                r52.m8536q(false);
                AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O2, r52);
                r52.m8506Y(-1633490746);
                m8524i = ((i32 & 234881024) != 67108864) | r52.m8524i(c6961i02);
                m8497O3 = r52.m8497O();
                if (!m8524i || m8497O3 == c5112u6) {
                    m8497O3 = new C6995h0(null, c6961i02, r12);
                    r52.m8525i0(m8497O3);
                }
                r52.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, r52, r12);
                r52.m8506Y(-1633490746);
                m8524i2 = ((i32 & 1879048192) != 536870912) | r52.m8524i(c6961i02);
                m8497O4 = r52.m8497O();
                if (!m8524i2 || m8497O4 == c5112u6) {
                    m8497O4 = new C6997i0(null, c6961i02, str5);
                    r52.m8525i0(m8497O4);
                }
                r52.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, r52, str5);
                r52.m8506Y(-1746271574);
                m8524i3 = ((i32 & 3670016) != 1048576) | ((i32 & 29360128) != 8388608) | r52.m8524i(c6961i02);
                m8497O5 = r52.m8497O();
                if (!m8524i3 || m8497O5 == c5112u6) {
                    m8497O5 = new C6999j0(r14, r15, c6961i02, null);
                    r52.m8525i0(m8497O5);
                }
                r52.m8536q(false);
                AbstractC5157r.m8586h(r14, r15, (InterfaceC5044e) m8497O5, r52);
                Object obj4 = r12;
                C6961I0 c6961i08 = c6961i02;
                InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z2;
                c5155q3 = r52;
                String str7 = str5;
                Object obj5 = r14;
                Object obj6 = r15;
                C0377o c0377o4 = c0377o2;
                C3699w c3699w9 = c3699w5;
                C6928a m12224b = AbstractC6929b.m12224b(-468762855, new C7013q0(interfaceC6447b, z14, c0377o4, c6961i08, interfaceC5122Z, c3699w5, interfaceC5042c, m8606z4, interfaceC5122Z10, interfaceC5122Z11), c5155q3);
                FillElement fillElement = AbstractC6079e.f24408c;
                InterfaceC7738q m13013b = AbstractC7501g.m13013b(interfaceC7738q2.mo483j(fillElement).mo483j(m6847i ? c7735n3 : AbstractC0220b.m551m(c7735n3)));
                C7730i c7730i = C7723b.f31599m;
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                int i34 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n = c5155q3.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m13013b);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8531l0();
                } else {
                    c5155q3.m8532m(c1388j);
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q3, m587e);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (c5155q3.f20739O) {
                    interfaceC7738q3 = interfaceC7738q2;
                } else {
                    interfaceC7738q3 = interfaceC7738q2;
                }
                AbstractC10303E.m16437A(i34, c5155q3, i34, c1386i3);
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c);
                C6076b c6076b2 = C6076b.f24403a;
                AbstractC3780G1.m7023g(0, 1, c5155q3, null, c6961i08.f27922b);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
                i18 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, fillElement);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8531l0();
                } else {
                    c5155q3.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i, c5155q3, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n2);
                if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i18))) {
                    AbstractC10303E.m16437A(i18, c5155q3, i18, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c2);
                c5155q3.m8506Y(1418708591);
                if (m6847i) {
                    z17 = false;
                } else {
                    z17 = false;
                    AbstractC6063a.m10170c(z16, null, null, null, null, AbstractC6929b.m12224b(-915345999, new C7001k0(m12224b, false ? 1 : 0), c5155q3), c5155q3, 1572870);
                }
                c5155q3.m8536q(z17);
                c5155q3.m8506Y(1418712998);
                if (z19) {
                    c6928a = m12224b;
                    c7735n = c7735n3;
                    c10257p = c10257p2;
                    c6961i03 = c6961i08;
                    interfaceC5122Z3 = interfaceC5122Z16;
                } else {
                    c5155q3.m8506Y(-1633490746);
                    Object m8497O17 = c5155q3.m8497O();
                    if (m8497O17 == c5112u6) {
                        interfaceC5122Z3 = interfaceC5122Z16;
                        i22 = 10;
                        m8497O17 = new C6022z(interfaceC5122Z12, interfaceC5122Z3, i22);
                        c5155q3.m8525i0(m8497O17);
                    } else {
                        interfaceC5122Z3 = interfaceC5122Z16;
                        i22 = 10;
                    }
                    c5155q3.m8536q(false);
                    c6928a = m12224b;
                    c7735n = c7735n3;
                    m12307r(c6961i08, c10257p2, (InterfaceC5040a) m8497O17, AbstractC6075a.m10201l(AbstractC6075a.m10199j(c7735n, c3679c.m6840b(), 0.0f, 2), 0.0f, i22, 0.0f, 4, 5), c5155q3, ((i32 >> 12) & 14) | 432);
                    c6961i03 = c6961i08;
                    c10257p = c10257p2;
                }
                c5155q3.m8536q(false);
                InterfaceC7738q mo483j = AbstractC0165m.m388K(AbstractC6079e.m10214e(c7735n, 1.0f)).mo483j(c0377o4 == null ? AbstractC4002a.m7181w(c7735n, c0377o4) : c7735n);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                i19 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, mo483j);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8531l0();
                } else {
                    c5155q3.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i, c5155q3, m587e2);
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n3);
                if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i19))) {
                    AbstractC10303E.m16437A(i19, c5155q3, i19, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c3);
                interfaceC3532w = (InterfaceC3532w) m8606z.getValue();
                if (interfaceC3532w instanceof C3530u) {
                    C7735n c7735n4 = c7735n;
                    float f10 = f8;
                    if (interfaceC3532w instanceof C3529t) {
                        c5155q3.m8506Y(-1587531537);
                        C3172c c3172c = ((C3529t) interfaceC3532w).f12818a;
                        c5155q3.m8506Y(5004770);
                        boolean m8524i4 = c5155q3.m8524i(c6961i03);
                        Object m8497O18 = c5155q3.m8497O();
                        if (m8524i4 || m8497O18 == c5112u6) {
                            m8497O18 = new C0367e(0, c6961i03, C6961I0.class, "retry", "retry()V", 0, 20);
                            c5155q3.m8525i0(m8497O18);
                        }
                        c5155q3.m8536q(false);
                        AbstractC3488b.m6394f(c3172c, (InterfaceC5040a) ((AbstractC5442i) m8497O18), AbstractC6075a.m10201l(c7735n4, 0.0f, f10, 0.0f, 0.0f, 13), c5155q3, 0, 0);
                        c5155q3.m8536q(false);
                        interfaceC5122Z4 = interfaceC5122Z10;
                        c5155q4 = c5155q3;
                        c6961i04 = c6961i03;
                        c7735n2 = c7735n4;
                        interfaceC5122Z7 = interfaceC5122Z3;
                        c5112u2 = c5112u6;
                    } else {
                        if (!(interfaceC3532w instanceof C3531v)) {
                            throw AbstractC0165m.m411w(-1587533847, c5155q3, false);
                        }
                        c5155q3.m8506Y(-1587521837);
                        boolean booleanValue2 = ((Boolean) m8606z2.getValue()).booleanValue();
                        c5155q3.m8506Y(5004770);
                        boolean m8524i5 = c5155q3.m8524i(c6961i03);
                        Object m8497O19 = c5155q3.m8497O();
                        if (m8524i5 || m8497O19 == c5112u6) {
                            m8497O19 = new C0367e(0, c6961i03, C6961I0.class, "refresh", "refresh()V", 0, 21);
                            c5155q3.m8525i0(m8497O19);
                        }
                        c5155q3.m8536q(false);
                        interfaceC5122Z4 = interfaceC5122Z10;
                        c7735n2 = c7735n4;
                        InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z3;
                        c5112u2 = c5112u6;
                        interfaceC5042c9 = interfaceC5042c7;
                        c6928a2 = c6928a;
                        C3679c c3679c4 = c3679c;
                        interfaceC5122Z5 = m8606z5;
                        c6076b = c6076b2;
                        z18 = z16;
                        C7007n0 c7007n0 = new C7007n0((C3531v) interfaceC3532w, c6961i03, interfaceC5042c, m1263a, f10, f9, c3679c4, z19, interfaceC5042c12, interfaceC5042c9, interfaceC5122Z5, m8606z7, m8606z8, m8606z3, interfaceC5122Z12, c10257p, interfaceC5122Z17, m8606z6, interfaceC5122Z11);
                        c6961i04 = c6961i03;
                        c0488k = m1263a;
                        c3679c2 = c3679c4;
                        interfaceC5122Z6 = interfaceC5122Z12;
                        interfaceC5122Z7 = interfaceC5122Z17;
                        interfaceC5122Z8 = interfaceC5122Z11;
                        C5155q c5155q8 = c5155q;
                        AbstractC3980y2.m7129a(booleanValue2, (InterfaceC5040a) ((AbstractC5442i) m8497O19), fillElement, f10, 0.0f, null, AbstractC6929b.m12224b(277078121, c7007n0, c5155q8), c5155q8, 1573248, 48);
                        r9 = 0;
                        c5155q8.m8536q(false);
                        r42 = 1;
                        c5155q5 = c5155q8;
                        c5155q5.m8536q(r42);
                        c5155q5.m8536q(r42);
                        c5155q5.m8506Y(1549147929);
                        if (!c3679c2.m6847i() || ((DiscoverFilters) interfaceC5122Z5.getValue()).getSeason() == null) {
                            c5112u3 = c5112u2;
                            interfaceC5122Z9 = interfaceC5122Z4;
                            i20 = 48;
                            i21 = 5004770;
                        } else {
                            i21 = 5004770;
                            c5155q5.m8506Y(5004770);
                            Object m8497O20 = c5155q5.m8497O();
                            c5112u3 = c5112u2;
                            if (m8497O20 == c5112u3) {
                                interfaceC5122Z9 = interfaceC5122Z4;
                                m8497O20 = new C6367S(29, interfaceC5122Z9);
                                c5155q5.m8525i0(m8497O20);
                            } else {
                                interfaceC5122Z9 = interfaceC5122Z4;
                            }
                            c5155q5.m8536q(r9);
                            i20 = 48;
                            m12301l(c6961i04, (InterfaceC5040a) m8497O20, AbstractC6075a.m10201l(AbstractC6075a.m10199j(c6076b.mo590a(c7735n2, C7723b.f31606t), c3679c2.m6840b(), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((C6450e) c5155q5.m8530l(AbstractC3853Z.f14016c)).f25985m + 12, 7), c5155q5, ((i32 >> 12) & 14) | 48);
                        }
                        c5155q5.m8536q(r9);
                        c5155q5.m8506Y(1549161155);
                        if (!m6847i) {
                            AbstractC3853Z.m7069b(z18, AbstractC6929b.m12224b(-449368795, new C3926n3(c6928a2, 4), c5155q5), c5155q5, i20, r9);
                        }
                        c5155q5.m8536q(r9);
                        c5155q5.m8536q(r42);
                        c5155q5.m8506Y(-406413966);
                        if (((Boolean) interfaceC5122Z9.getValue()).booleanValue()) {
                            DiscoverOptions discoverOptions = (DiscoverOptions) m8606z4.getValue();
                            c5155q5.m8506Y(i21);
                            Object m8497O21 = c5155q5.m8497O();
                            if (m8497O21 == c5112u3) {
                                m8497O21 = new C6946B(r9, interfaceC5122Z9);
                                c5155q5.m8525i0(m8497O21);
                            }
                            c5155q5.m8536q(r9);
                            m12294e(discoverOptions, c6961i04, (InterfaceC5040a) m8497O21, c5155q5, ((i32 >> 9) & 112) | 384);
                        }
                        c5155q5.m8536q(r9);
                        if (((Boolean) interfaceC5122Z8.getValue()).booleanValue()) {
                            DiscoverFilters m12260k = c6961i04.m12260k();
                            c5155q5.m8506Y(-1224400529);
                            boolean m8524i6 = c5155q5.m8524i(c6961i04) | c5155q5.m8524i(c10207e) | c5155q5.m8520g(c0488k) | c5155q5.m8520g(c3679c2);
                            Object m8497O22 = c5155q5.m8497O();
                            if (m8524i6 || m8497O22 == c5112u3) {
                                C6961I0 c6961i09 = c6961i04;
                                m8497O22 = new C5284M0(c6961i09, c10207e, c3679c2, c0488k, interfaceC5122Z6, interfaceC5122Z7);
                                c6961i05 = c6961i09;
                                c5155q5.m8525i0(m8497O22);
                            } else {
                                c6961i05 = c6961i04;
                            }
                            InterfaceC5042c interfaceC5042c13 = (InterfaceC5042c) m8497O22;
                            Object m507h4 = AbstractC0203L.m507h(i21, c5155q5, r9);
                            if (m507h4 == c5112u3) {
                                m507h4 = new C6946B(r42, interfaceC5122Z8);
                                c5155q5.m8525i0(m507h4);
                            }
                            c5155q5.m8536q(r9);
                            AbstractC6453h.m11083c(m12260k, c6961i05.f27922b, interfaceC5042c13, (InterfaceC5040a) m507h4, c5155q5, 3072);
                        } else {
                            c6961i05 = c6961i04;
                        }
                        c5155q6 = c5155q;
                        c6961i06 = c6961i05;
                        interfaceC5042c10 = interfaceC5042c9;
                        r72 = obj5;
                        r92 = obj4;
                        str6 = str7;
                        r8 = obj6;
                        c3699w6 = c3699w9;
                        interfaceC7738q4 = interfaceC7738q3;
                        interfaceC5042c11 = interfaceC5042c12;
                    }
                } else {
                    c5155q3.m8506Y(-1587534762);
                    C7735n c7735n5 = c7735n;
                    AbstractC3488b.m6396g(0, 2, c5155q3, AbstractC6075a.m10201l(c7735n5, 0.0f, f8, 0.0f, 0.0f, 13), null);
                    c5155q3.m8536q(false);
                    interfaceC5122Z4 = interfaceC5122Z10;
                    c6961i04 = c6961i03;
                    c7735n2 = c7735n5;
                    interfaceC5122Z7 = interfaceC5122Z3;
                    c5112u2 = c5112u6;
                    c5155q4 = c5155q3;
                }
                interfaceC5122Z6 = interfaceC5122Z12;
                interfaceC5042c9 = interfaceC5042c7;
                c6928a2 = c6928a;
                c3679c2 = c3679c;
                interfaceC5122Z5 = m8606z5;
                interfaceC5122Z8 = interfaceC5122Z11;
                c6076b = c6076b2;
                z18 = z16;
                c0488k = m1263a;
                r42 = 1;
                r9 = 0;
                c5155q5 = c5155q4;
                c5155q5.m8536q(r42);
                c5155q5.m8536q(r42);
                c5155q5.m8506Y(1549147929);
                if (c3679c2.m6847i()) {
                }
                c5112u3 = c5112u2;
                interfaceC5122Z9 = interfaceC5122Z4;
                i20 = 48;
                i21 = 5004770;
                c5155q5.m8536q(r9);
                c5155q5.m8506Y(1549161155);
                if (!m6847i) {
                }
                c5155q5.m8536q(r9);
                c5155q5.m8536q(r42);
                c5155q5.m8506Y(-406413966);
                if (((Boolean) interfaceC5122Z9.getValue()).booleanValue()) {
                }
                c5155q5.m8536q(r9);
                if (((Boolean) interfaceC5122Z8.getValue()).booleanValue()) {
                }
                c5155q6 = c5155q;
                c6961i06 = c6961i05;
                interfaceC5042c10 = interfaceC5042c9;
                r72 = obj5;
                r92 = obj4;
                str6 = str7;
                r8 = obj6;
                c3699w6 = c3699w9;
                interfaceC7738q4 = interfaceC7738q3;
                interfaceC5042c11 = interfaceC5042c12;
            }
            z11 = false;
            m6847i = c3679c3.m6847i();
            z12 = !m6847i;
            boolean z212 = z11;
            r52.m8506Y(-406761351);
            r52.m8506Y(-406761263);
            if (m6847i) {
            }
            r52.m8536q(false);
            if (z13) {
            }
            r52.m8536q(r02);
            if (m6847i) {
            }
            float f92 = (!c3679c3.m6847i() || ((DiscoverFilters) m8606z5.getValue()).getSeason() == null) ? 0 : f28337a + 12;
            InterfaceC10248g interfaceC10248g2 = (InterfaceC10248g) r52.m8530l(AbstractC1652w0.f5727g);
            InterfaceC1599e1 interfaceC1599e12 = (InterfaceC1599e1) r52.m8530l(AbstractC1652w0.f5734n);
            Boolean valueOf5 = Boolean.valueOf(z12);
            Boolean valueOf22 = Boolean.valueOf(booleanValue);
            InterfaceC5042c interfaceC5042c122 = interfaceC5042c8;
            r52.m8506Y(-1224400529);
            m8522h = r52.m8522h(z12) | r52.m8522h(booleanValue) | r52.m8520g(interfaceC1599e12) | r52.m8524i(interfaceC10248g2);
            m8497O = r52.m8497O();
            if (m8522h) {
            }
            boolean z222 = booleanValue;
            z14 = z12;
            m8497O = new C6991f0(z14, z222, interfaceC1599e12, interfaceC10248g2, null);
            z15 = z222;
            r52.m8525i0(m8497O);
            r52.m8536q(false);
            AbstractC5157r.m8586h(valueOf5, valueOf22, (InterfaceC5044e) m8497O, r52);
            Boolean valueOf32 = Boolean.valueOf(c3679c3.m6847i());
            Boolean valueOf42 = Boolean.valueOf(z15);
            Boolean bool2 = (Boolean) interfaceC5122Z13.getValue();
            bool2.getClass();
            Object[] objArr2 = {valueOf32, valueOf42, bool2, Boolean.valueOf(z212)};
            r52.m8506Y(-1224400529);
            m8520g = r52.m8520g(c3679c3) | r52.m8522h(z15) | ((i32 & 458752) != 131072);
            m8497O2 = r52.m8497O();
            if (m8520g) {
            }
            boolean z232 = z15;
            m8497O2 = new C6993g0(c3679c3, z232, c3699w8, interfaceC5122Z13, null);
            c3679c = c3679c3;
            z16 = z232;
            c3699w5 = c3699w8;
            interfaceC5122Z2 = interfaceC5122Z13;
            r52.m8525i0(m8497O2);
            r52.m8536q(false);
            AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O2, r52);
            r52.m8506Y(-1633490746);
            m8524i = ((i32 & 234881024) != 67108864) | r52.m8524i(c6961i02);
            m8497O3 = r52.m8497O();
            if (!m8524i) {
            }
            m8497O3 = new C6995h0(null, c6961i02, r12);
            r52.m8525i0(m8497O3);
            r52.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, r52, r12);
            r52.m8506Y(-1633490746);
            m8524i2 = ((i32 & 1879048192) != 536870912) | r52.m8524i(c6961i02);
            m8497O4 = r52.m8497O();
            if (!m8524i2) {
            }
            m8497O4 = new C6997i0(null, c6961i02, str5);
            r52.m8525i0(m8497O4);
            r52.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, r52, str5);
            r52.m8506Y(-1746271574);
            m8524i3 = ((i32 & 3670016) != 1048576) | ((i32 & 29360128) != 8388608) | r52.m8524i(c6961i02);
            m8497O5 = r52.m8497O();
            if (!m8524i3) {
            }
            m8497O5 = new C6999j0(r14, r15, c6961i02, null);
            r52.m8525i0(m8497O5);
            r52.m8536q(false);
            AbstractC5157r.m8586h(r14, r15, (InterfaceC5044e) m8497O5, r52);
            Object obj42 = r12;
            C6961I0 c6961i082 = c6961i02;
            InterfaceC5122Z interfaceC5122Z162 = interfaceC5122Z2;
            c5155q3 = r52;
            String str72 = str5;
            Object obj52 = r14;
            Object obj62 = r15;
            C0377o c0377o42 = c0377o2;
            C3699w c3699w92 = c3699w5;
            C6928a m12224b2 = AbstractC6929b.m12224b(-468762855, new C7013q0(interfaceC6447b, z14, c0377o42, c6961i082, interfaceC5122Z, c3699w5, interfaceC5042c, m8606z4, interfaceC5122Z10, interfaceC5122Z11), c5155q3);
            FillElement fillElement2 = AbstractC6079e.f24408c;
            InterfaceC7738q m13013b2 = AbstractC7501g.m13013b(interfaceC7738q2.mo483j(fillElement2).mo483j(m6847i ? c7735n3 : AbstractC0220b.m551m(c7735n3)));
            C7730i c7730i2 = C7723b.f31599m;
            InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i2, false);
            int i342 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q3.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, m13013b2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
            }
            C1386i c1386i5 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m587e3);
            C1386i c1386i22 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i22, c5155q3, m8533n4);
            C1386i c1386i32 = C1390k.f4896g;
            if (c5155q3.f20739O) {
            }
            AbstractC10303E.m16437A(i342, c5155q3, i342, c1386i32);
            C1386i c1386i42 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c4);
            C6076b c6076b22 = C6076b.f24403a;
            AbstractC3780G1.m7023g(0, 1, c5155q3, null, c6961i082.f27922b);
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
            i18 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n22 = c5155q3.m8533n();
            InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q3, fillElement2);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m591a2);
            AbstractC5157r.m8579d0(c1386i22, c5155q3, m8533n22);
            if (!c5155q3.f20739O) {
            }
            AbstractC10303E.m16437A(i18, c5155q3, i18, c1386i32);
            AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c22);
            c5155q3.m8506Y(1418708591);
            if (m6847i) {
            }
            c5155q3.m8536q(z17);
            c5155q3.m8506Y(1418712998);
            if (z19) {
            }
            c5155q3.m8536q(false);
            InterfaceC7738q mo483j2 = AbstractC0165m.m388K(AbstractC6079e.m10214e(c7735n, 1.0f)).mo483j(c0377o42 == null ? AbstractC4002a.m7181w(c7735n, c0377o42) : c7735n);
            InterfaceC0997J m587e22 = AbstractC0254s.m587e(c7730i2, false);
            i19 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n32 = c5155q3.m8533n();
            InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q3, mo483j2);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m587e22);
            AbstractC5157r.m8579d0(c1386i22, c5155q3, m8533n32);
            if (!c5155q3.f20739O) {
            }
            AbstractC10303E.m16437A(i19, c5155q3, i19, c1386i32);
            AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c32);
            interfaceC3532w = (InterfaceC3532w) m8606z.getValue();
            if (interfaceC3532w instanceof C3530u) {
            }
            interfaceC5122Z6 = interfaceC5122Z12;
            interfaceC5042c9 = interfaceC5042c7;
            c6928a2 = c6928a;
            c3679c2 = c3679c;
            interfaceC5122Z5 = m8606z5;
            interfaceC5122Z8 = interfaceC5122Z11;
            c6076b = c6076b22;
            z18 = z16;
            c0488k = m1263a;
            r42 = 1;
            r9 = 0;
            c5155q5 = c5155q4;
            c5155q5.m8536q(r42);
            c5155q5.m8536q(r42);
            c5155q5.m8506Y(1549147929);
            if (c3679c2.m6847i()) {
            }
            c5112u3 = c5112u2;
            interfaceC5122Z9 = interfaceC5122Z4;
            i20 = 48;
            i21 = 5004770;
            c5155q5.m8536q(r9);
            c5155q5.m8506Y(1549161155);
            if (!m6847i) {
            }
            c5155q5.m8536q(r9);
            c5155q5.m8536q(r42);
            c5155q5.m8506Y(-406413966);
            if (((Boolean) interfaceC5122Z9.getValue()).booleanValue()) {
            }
            c5155q5.m8536q(r9);
            if (((Boolean) interfaceC5122Z8.getValue()).booleanValue()) {
            }
            c5155q6 = c5155q;
            c6961i06 = c6961i05;
            interfaceC5042c10 = interfaceC5042c9;
            r72 = obj52;
            r92 = obj42;
            str6 = str72;
            r8 = obj62;
            c3699w6 = c3699w92;
            interfaceC7738q4 = interfaceC7738q3;
            interfaceC5042c11 = interfaceC5042c122;
        }
        C5154p0 m8541v = c5155q6.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(interfaceC5042c11, interfaceC5042c10, interfaceC7738q4, c6961i06, c3699w6, r72, r8, r92, str6, i8, i9) { // from class: e5.C

                /* renamed from: n */
                public final /* synthetic */ InterfaceC5042c f27826n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5042c f27827o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC7738q f27828p;

                /* renamed from: q */
                public final /* synthetic */ C6961I0 f27829q;

                /* renamed from: r */
                public final /* synthetic */ C3699w f27830r;

                /* renamed from: s */
                public final /* synthetic */ Integer f27831s;

                /* renamed from: t */
                public final /* synthetic */ String f27832t;

                /* renamed from: u */
                public final /* synthetic */ String f27833u;

                /* renamed from: v */
                public final /* synthetic */ String f27834v;

                /* renamed from: w */
                public final /* synthetic */ int f27835w;

                {
                    this.f27835w = i9;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    String str8 = this.f27834v;
                    int i35 = this.f27835w;
                    AbstractC7027x0.m12297h(InterfaceC5042c.this, this.f27826n, this.f27827o, this.f27828p, this.f27829q, this.f27830r, this.f27831s, this.f27832t, this.f27833u, str8, (C5155q) obj7, m8587h0, i35);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: i */
    public static final void m12298i(List list, List list2, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C5155q c5155q, int i8) {
        c5155q.m8509a0(1426437771);
        if (((i8 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8524i(list2) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c3) ? 16384 : 8192)) & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List m2326l1 = AbstractC1147p.m2326l1(list, 8);
            List m2326l12 = AbstractC1147p.m2326l1(list2, 8 - m2326l1.size());
            AbstractC6063a.m10171d((m2326l1.isEmpty() && m2326l12.isEmpty()) ? false : true, null, null, null, null, AbstractC6929b.m12224b(676825955, new C3930o2((Object) m2326l1, (Object) m2326l12, interfaceC5042c, (Object) interfaceC5042c3, (Object) interfaceC5042c2, 3), c5155q), c5155q, 196608, 30);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7024w(list, list2, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, i8, 0);
        }
    }

    /* renamed from: j */
    public static final void m12299j(C6961I0 c6961i0, DiscoverOptions discoverOptions, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C3699w c3699w, InterfaceC5042c interfaceC5042c, boolean z8, C5155q c5155q, int i8) {
        c5155q.m8509a0(494818516);
        if (((i8 | (c5155q.m8524i(c6961i0) ? 4 : 2) | (c5155q.m8524i(discoverOptions) ? 32 : 16) | (c5155q.m8520g(c3699w) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c) ? 131072 : 65536)) & 74899) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) c5155q.m8530l(AbstractC1652w0.f5734n);
            InterfaceC10248g interfaceC10248g = (InterfaceC10248g) c5155q.m8530l(AbstractC1652w0.f5727g);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            c5155q.m8536q(false);
            AbstractC4358f3.m7462a(null, null, C10548x.f44720h, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16782o, 0, 0.0f, null, AbstractC6929b.m12224b(-607333287, new C7021u0(c6961i0, c3679c, interfaceC1599e1, interfaceC10248g, interfaceC5040a2, interfaceC5042c, discoverOptions, c3699w, (C10257p) m8497O, interfaceC5040a), c5155q), c5155q, 12607872, 99);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6548m(c6961i0, discoverOptions, interfaceC5040a, interfaceC5040a2, c3699w, interfaceC5042c, z8, i8);
        }
    }

    /* renamed from: k */
    public static final void m12300k(String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        Object obj;
        Object obj2;
        Object obj3;
        c5155q.m8509a0(-1607547665);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            obj = interfaceC5040a;
            i9 |= c5155q.m8524i(obj) ? 32 : 16;
        } else {
            obj = interfaceC5040a;
        }
        if ((i8 & 384) == 0) {
            obj2 = interfaceC5040a2;
            i9 |= c5155q.m8524i(obj2) ? 256 : 128;
        } else {
            obj2 = interfaceC5040a2;
        }
        if ((i8 & 3072) == 0) {
            obj3 = interfaceC5040a3;
            i9 |= c5155q.m8524i(obj3) ? 2048 : 1024;
        } else {
            obj3 = interfaceC5040a3;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 16384 : 8192;
        }
        if ((i9 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4370i0 c4370i0 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
            float f8 = 14;
            Object obj4 = obj3;
            AbstractC4358f3.m7462a(interfaceC7738q, AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10), c4370i0.f16770c, c4370i0.f16771d, 0, 6, null, AbstractC6929b.m12224b(-1533741110, new C3850Y0(str, obj, obj2, obj4, 7), c5155q), c5155q, ((i9 >> 12) & 14) | 12804096, 64);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3867c(str, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC7738q, i8);
        }
    }

    /* renamed from: l */
    public static final void m12301l(final C6961I0 c6961i0, final InterfaceC5040a interfaceC5040a, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        final C6961I0 c6961i02;
        int i10;
        C5155q c5155q2;
        final InterfaceC5040a interfaceC5040a2;
        final InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(714007040);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c6961i0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6961i02 = c6961i0;
            interfaceC5040a2 = interfaceC5040a;
            interfaceC7738q2 = interfaceC7738q;
            c5155q2 = c5155q;
            i10 = i8;
        } else {
            String season = c6961i0.m12260k().getSeason();
            if (season == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i11 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: e5.D
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i12 = i11;
                            C5155q c5155q3 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i12) {
                                case 0:
                                    AbstractC7027x0.m12301l(c6961i0, interfaceC5040a, interfaceC7738q, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                default:
                                    AbstractC7027x0.m12301l(c6961i0, interfaceC5040a, interfaceC7738q, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c6961i02 = c6961i0;
            i10 = i8;
            String m12278c = AbstractC6963J0.m12278c(season, c6961i02.m12260k().getYear());
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c6961i02);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                m8497O = new C7028y(c6961i02, 11);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(c6961i02);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == c5112u) {
                m8497O2 = new C7028y(c6961i02, 12);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            c5155q2 = c5155q;
            m12300k(m12278c, interfaceC5040a3, (InterfaceC5040a) m8497O2, interfaceC5040a, interfaceC7738q, c5155q2, (i9 << 6) & 64512);
            interfaceC5040a2 = interfaceC5040a;
            interfaceC7738q2 = interfaceC7738q;
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            final int i13 = i10;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: e5.D
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i122 = i12;
                    C5155q c5155q3 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i122) {
                        case 0:
                            AbstractC7027x0.m12301l(c6961i02, interfaceC5040a2, interfaceC7738q2, c5155q3, AbstractC5157r.m8587h0(i13 | 1));
                            break;
                        default:
                            AbstractC7027x0.m12301l(c6961i02, interfaceC5040a2, interfaceC7738q2, c5155q3, AbstractC5157r.m8587h0(i13 | 1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: m */
    public static final void m12302m(C7012q c7012q, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        long j8;
        boolean z8;
        C5155q c5155q2;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-536541086);
        if (((i8 | (c5155q3.m8520g(c7012q) ? 4 : 2) | (c5155q3.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q3.m8524i(interfaceC5040a2) ? 256 : 128) | (c5155q3.m8520g(interfaceC7738q) ? 2048 : 1024)) & 1171) == 1170 && c5155q3.m8487E()) {
            c5155q3.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
            long j9 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16786s;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 0.0f, 0.0f, 2, 7);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
            int i9 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q3, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
            c5155q3.m8506Y(420206555);
            if (c7012q.f28254c) {
                j8 = j9;
                z8 = false;
                AbstractC4237E3.m7395b(AbstractC5147m.m8448s(new StringBuilder("Showing results for “"), c7012q.f28253b, "”"), null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 196608, 0, 65502);
                c5155q2 = c5155q;
            } else {
                j8 = j9;
                z8 = false;
                c5155q2 = c5155q3;
            }
            c5155q2.m8536q(z8);
            c5155q3 = c5155q;
            AbstractC0209Q.m529a(null, null, AbstractC0240l.f810e, 0, 0, null, AbstractC6929b.m12224b(-1078119833, new C7023v0(c7012q, j8, interfaceC5040a, interfaceC5040a2, m6858c, interfaceC7738q), c5155q2), c5155q3, 1573248, 59);
            c5155q3.m8536q(true);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4989k(c7012q, interfaceC5040a, interfaceC5040a2, interfaceC7738q, i8, 7);
        }
    }

    /* renamed from: n */
    public static final void m12303n(String str, C11428g c11428g, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        String str2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1880796414);
        int i9 = (c5155q2.m8520g(str) ? 4 : 2) | i8 | (c5155q2.m8520g(c11428g) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a2) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            str2 = str;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC6079e.m10214e(c7735n, 1.0f), false, null, null, interfaceC5040a, 7), 14, 11);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i10 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, 18);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            int i11 = i9;
            AbstractC4239F0.m7398b(c11428g, null, m10221l, ((C4370i0) c5155q2.m8530l(c5115v0)).f16786s, c5155q, ((i9 >> 3) & 14) | 432, 0);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 12, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, i11 & 14, 3120, 55292);
            str2 = str;
            c5155q.m8506Y(1658106112);
            if (interfaceC5040a2 != null) {
                c5155q2 = c5155q;
                AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), AbstractC5147m.m8427F("Remove ", str2), AbstractC6075a.m10197h(AbstractC6065a.m10179e(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 30), AbstractC1523g.f5359a), false, null, null, interfaceC5040a2, 7), 6), ((C4370i0) c5155q.m8530l(c5115v0)).f16786s, c5155q2, 0, 0);
            } else {
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(str2, (Object) c11428g, (Object) interfaceC5040a, (Object) interfaceC5040a2, i8, 5);
        }
    }

    /* renamed from: o */
    public static final void m12304o(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, String str, boolean z8, boolean z9) {
        C3693q c3693q;
        C5155q c5155q2;
        boolean z10;
        C4417r2 m6863e;
        c5155q.m8509a0(-191622100);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8522h(z9) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            if (z9) {
                c5155q.m8506Y(-602228861);
                float f8 = AbstractC4219B0.f15810a;
                C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                c3693q = m6858c;
                z10 = false;
                c5155q2 = c5155q;
                m6863e = c3693q.m6863e(AbstractC4219B0.m7374c(0L, 0L, ((C4370i0) c5155q.m8530l(c5115v0)).f16792y, ((C4370i0) c5155q.m8530l(c5115v0)).f16793z, c5155q, 3455));
                c5155q2.m8536q(false);
            } else {
                c3693q = m6858c;
                c5155q2 = c5155q;
                z10 = false;
                c5155q2.m8506Y(-601956309);
                m6863e = c3693q.m6863e(AbstractC4219B0.m7373b(c5155q2));
                c5155q2.m8536q(false);
            }
            C4417r2 c4417r2 = m6863e;
            if (z8 || z9) {
                z10 = true;
            }
            AbstractC4365h0.m7478c(z10, interfaceC5040a, AbstractC6929b.m12224b(-881757153, new C5001o(z9, str, 2), c5155q2), AbstractC3692p.m6856a(C7735n.f31624m, c3693q, AbstractC1523g.m3266b(8), 0.0f, c5155q2, 6, 4), false, z8 ? AbstractC6990f.f28161w : null, null, null, c4417r2, null, null, c5155q, ((i9 >> 6) & 112) | 384, 3792);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4983i(str, z8, z9, interfaceC5040a, i8);
        }
    }

    /* renamed from: p */
    public static final void m12305p(int i8, int i9, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8) {
        long j8;
        c5155q.m8509a0(-311829293);
        int i10 = i9 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8522h(z8) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q.m8520g(interfaceC7738q) ? 16384 : 8192);
        if ((i10 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1522f m3265a = AbstractC1523g.m3265a();
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            String m7231q = i8 > 0 ? AbstractC4069E1.m7231q(str, i8, " · ") : str;
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m;
            C4871t c4871t = z8 ? C4871t.f19475v : C4871t.f19473t;
            if (z8) {
                c5155q.m8506Y(979776519);
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16776i;
            } else {
                c5155q.m8506Y(979778179);
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s;
            }
            c5155q.m8536q(false);
            long m6864f = m6858c.m6864f(j8);
            c5155q.m8506Y(5004770);
            boolean z9 = (i10 & 7168) == 2048;
            Object m8497O = c5155q.m8497O();
            if (z9 || m8497O == C5145l.f20694a) {
                m8497O = new C3952t(5, interfaceC5040a);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(AbstractC6093a.m10258c(interfaceC7738q, (InterfaceC5042c) m8497O), m6858c, m3265a, 0.0f, c5155q, 0, 4), m3265a);
            c5155q.m8506Y(979785988);
            long j9 = z8 ? ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16775h : C10548x.f44720h;
            c5155q.m8536q(false);
            AbstractC4237E3.m7395b(m7231q, AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j9), AbstractC10513V.f44630a), false, null, null, interfaceC5040a, 7), 16, 8), m6864f, 0L, c4871t, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, 0, 3072, 57304);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4192u1(str, i8, z8, interfaceC5040a, interfaceC7738q, i9, 2);
        }
    }

    /* renamed from: q */
    public static final void m12306q(List list, List list2, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C5155q c5155q, int i8) {
        c5155q.m8509a0(149640873);
        if (((i8 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8524i(list2) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c3) ? 16384 : 8192)) & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC6063a.m10171d(!list2.isEmpty(), null, null, null, null, AbstractC6929b.m12224b(1327191425, new C3016L(list2, 13, interfaceC5042c2), c5155q), c5155q, 196608, 30);
            AbstractC6063a.m10171d(!list.isEmpty(), null, null, null, null, AbstractC6929b.m12224b(41585016, new C4079I((Object) list, interfaceC5042c, (Object) interfaceC5042c3, 8), c5155q), c5155q, 196608, 30);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7024w(list, list2, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, i8, 1);
        }
    }

    /* renamed from: r */
    public static final void m12307r(final C6961I0 c6961i0, final C10257p c10257p, final InterfaceC5040a interfaceC5040a, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        C6961I0 c6961i02;
        C10257p c10257p2;
        InterfaceC5040a interfaceC5040a2;
        c5155q.m8509a0(-1180924150);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c6961i0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(c10257p) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        int i10 = i9;
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6961i02 = c6961i0;
            c10257p2 = c10257p;
            interfaceC5040a2 = interfaceC5040a;
        } else {
            String season = c6961i0.m12260k().getSeason();
            if (season == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i11 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: e5.s
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            switch (i11) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    C6961I0 c6961i03 = c6961i0;
                                    InterfaceC5040a interfaceC5040a3 = interfaceC5040a;
                                    InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                                    AbstractC7027x0.m12307r(c6961i03, c10257p, interfaceC5040a3, interfaceC7738q2, (C5155q) obj, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                    C6961I0 c6961i04 = c6961i0;
                                    InterfaceC5040a interfaceC5040a4 = interfaceC5040a;
                                    InterfaceC7738q interfaceC7738q3 = interfaceC7738q;
                                    AbstractC7027x0.m12307r(c6961i04, c10257p, interfaceC5040a4, interfaceC7738q3, (C5155q) obj, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c6961i02 = c6961i0;
            c10257p2 = c10257p;
            interfaceC5040a2 = interfaceC5040a;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            float f8 = 14;
            C1519c m9664c = AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10);
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6093a.m10257b(interfaceC7738q, c10257p2), m6858c, m9664c, 1.02f, c5155q, 3072, 0);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(c6961i02) | ((i10 & 896) == 256);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C4088L(c6961i02, 2, interfaceC5040a2);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4358f3.m7462a(AbstractC6070f.m10184c(AbstractC6097a.m10269b(m6856a, (InterfaceC5042c) m8497O), false, 3), m9664c, m6858c.m6859a(AbstractC3692p.f13404a), m6858c.m6864f(C10548x.f44717e), 0, 0.0f, null, AbstractC6929b.m12224b(17900581, new C3979y1(season, 10, c6961i02), c5155q), c5155q, 12607488, 96);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            final C6961I0 c6961i03 = c6961i02;
            final C10257p c10257p3 = c10257p2;
            final InterfaceC5040a interfaceC5040a3 = interfaceC5040a2;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: e5.s
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    switch (i12) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            C6961I0 c6961i032 = c6961i03;
                            InterfaceC5040a interfaceC5040a32 = interfaceC5040a3;
                            InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                            AbstractC7027x0.m12307r(c6961i032, c10257p3, interfaceC5040a32, interfaceC7738q2, (C5155q) obj, m8587h0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                            C6961I0 c6961i04 = c6961i03;
                            InterfaceC5040a interfaceC5040a4 = interfaceC5040a3;
                            InterfaceC7738q interfaceC7738q3 = interfaceC7738q;
                            AbstractC7027x0.m12307r(c6961i04, c10257p3, interfaceC5040a4, interfaceC7738q3, (C5155q) obj, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: s */
    public static final void m12308s(String str, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1934857472);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 0.0f, 0.0f, 6, 7), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 54, 0, 65528);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 7, str);
        }
    }

    /* renamed from: t */
    public static final String m12309t(String str, List list) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C6982b) obj).f28045a.equals(str)) {
                break;
            }
        }
        C6982b c6982b = (C6982b) obj;
        return c6982b != null ? c6982b.f28046b : str;
    }
}
