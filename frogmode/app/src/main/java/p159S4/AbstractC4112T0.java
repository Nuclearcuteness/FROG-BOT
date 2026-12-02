package p159S4;

import android.content.Context;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.SourceVariant;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p100L4.C2880c2;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p125O4.AbstractC3265D2;
import p125O4.AbstractC3349Z;
import p125O4.C3306O;
import p125O4.InterfaceC3294L;
import p125O4.InterfaceC3408l;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.C3880e2;
import p150R4.C3906j3;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p300i5.C8290z;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;
import p437y4.C12263z1;

/* renamed from: S4.T0 */
/* loaded from: classes.dex */
public abstract class AbstractC4112T0 {
    /* renamed from: a */
    public static final void m7289a(final String str, final String str2, final String str3, final List list, final Set set, final boolean z8, final int i8, final Category category, final InterfaceC5042c interfaceC5042c, final String str4, final InterfaceC5042c interfaceC5042c2, final SourceVariant sourceVariant, final List list2, final InterfaceC5042c interfaceC5042c3, final boolean z9, final InterfaceC5042c interfaceC5042c4, final EnumC2935s enumC2935s, final InterfaceC5042c interfaceC5042c5, final InterfaceC3408l interfaceC3408l, final InterfaceC5042c interfaceC5042c6, final boolean z10, final InterfaceC5042c interfaceC5042c7, final InterfaceC5044e interfaceC5044e, final InterfaceC5042c interfaceC5042c8, final InterfaceC5042c interfaceC5042c9, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, C5155q c5155q, final int i9) {
        int i10;
        int i11;
        AbstractC5444k.m9028h(str, "seriesTitle");
        AbstractC5444k.m9028h(str2, "scopeLabel");
        AbstractC5444k.m9028h(set, "selectedEpisodeIds");
        AbstractC5444k.m9028h(category, "category");
        AbstractC5444k.m9028h(interfaceC5042c, "onCategoryChange");
        AbstractC5444k.m9028h(str4, "preferredProvider");
        AbstractC5444k.m9028h(interfaceC5042c2, "onProviderChange");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        AbstractC5444k.m9028h(interfaceC5042c3, "onVariantChange");
        AbstractC5444k.m9028h(interfaceC5042c4, "onHardSubsOnlyChange");
        AbstractC5444k.m9028h(enumC2935s, "quality");
        AbstractC5444k.m9028h(interfaceC5042c5, "onQualityChange");
        AbstractC5444k.m9028h(interfaceC5042c6, "onUseProvider");
        AbstractC5444k.m9028h(interfaceC5042c7, "onMatchQualityChange");
        AbstractC5444k.m9028h(interfaceC5044e, "onEpisodeSelected");
        AbstractC5444k.m9028h(interfaceC5042c8, "onSelectAll");
        AbstractC5444k.m9028h(interfaceC5042c9, "onSkipFillersChange");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        AbstractC5444k.m9028h(interfaceC5040a2, "onConfirm");
        c5155q.m8509a0(-235638164);
        if ((i9 & 6) == 0) {
            i10 = i9 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8520g(str3) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8524i(list) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i10 |= c5155q.m8524i(set) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i10 |= c5155q.m8522h(z8) ? 131072 : 65536;
        }
        if ((i9 & 1572864) == 0) {
            i10 |= c5155q.m8516e(i8) ? 1048576 : 524288;
        }
        if ((i9 & 12582912) == 0) {
            i10 |= c5155q.m8516e(category.ordinal()) ? 8388608 : 4194304;
        }
        if ((100663296 & i9) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432;
        }
        if ((805306368 & i9) == 0) {
            i10 |= c5155q.m8520g(str4) ? 536870912 : 268435456;
        }
        int i12 = 12582912 | (c5155q.m8524i(interfaceC5042c2) ? 4 : 2) | (c5155q.m8516e(sourceVariant.ordinal()) ? 32 : 16) | (c5155q.m8524i(list2) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c3) ? 2048 : 1024) | (c5155q.m8522h(z9) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c4) ? 131072 : 65536) | (c5155q.m8516e(enumC2935s.ordinal()) ? 1048576 : 524288) | (c5155q.m8520g(interfaceC3408l) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5042c6) ? 536870912 : 268435456);
        int i13 = (c5155q.m8522h(z10) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c7) ? 32 : 16) | (c5155q.m8524i(interfaceC5044e) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c8) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c9) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5040a) ? 131072 : 65536) | (c5155q.m8524i(interfaceC5040a2) ? 1048576 : 524288);
        if ((i10 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i13 & 599187) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10135L, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10225c2, c5155q);
            boolean m5806f = AbstractC3265D2.m5806f(category, z9);
            boolean booleanValue = ((Boolean) m8606z.getValue()).booleanValue();
            Object obj2 = (Set) m8606z2.getValue();
            c5155q.m8506Y(-1746271574);
            boolean m8522h = c5155q.m8522h(booleanValue) | c5155q.m8520g(obj2) | c5155q.m8522h(m5806f);
            Object m8497O2 = c5155q.m8497O();
            if (m8522h || m8497O2 == obj) {
                List m7871M = AbstractC4759u.m7871M("auto");
                C12263z1 c12263z1 = C12263z1.f51811a;
                List m19475c = C12263z1.m19475c(C12263z1.m19480h(((Boolean) m8606z.getValue()).booleanValue()), (Set) m8606z2.getValue());
                ArrayList arrayList = new ArrayList();
                Iterator it = m19475c.iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    Object next = it2.next();
                    if (C12263z1.m19484l((String) next)) {
                        arrayList.add(next);
                    }
                    it = it2;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i14 = 0;
                while (i14 < size) {
                    int i15 = size;
                    Object obj3 = arrayList.get(i14);
                    i14++;
                    String str5 = (String) obj3;
                    if (!m5806f || AbstractC3265D2.m5780K(str5)) {
                        arrayList2.add(obj3);
                    }
                    size = i15;
                }
                m8497O2 = AbstractC1147p.m2317c1(m7871M, arrayList2);
                c5155q.m8525i0(m8497O2);
            }
            List list3 = (List) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = new C3906j3(7);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5042c interfaceC5042c10 = (InterfaceC5042c) m507h;
            if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 1185070631, interfaceC5122Z)).booleanValue()) {
                c5155q.m8506Y(5004770);
                Object m8497O3 = c5155q.m8497O();
                if (m8497O3 == obj) {
                    m8497O3 = new C3880e2(10, interfaceC5122Z);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC4554b0.m7595a("Download episodes", "First-choice server", list3, str4, interfaceC5042c10, interfaceC5042c2, (InterfaceC5040a) m8497O3, null, "Tried first for each episode. If unavailable, another server may be used for the selected sub or dub.", null, null, null, null, null, false, null, null, c5155q, ((i10 >> 18) & 7168) | 102260790 | ((i12 << 15) & 458752), 0, 130688);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i16 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: S4.P0
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj4, Object obj5) {
                            C5155q c5155q2 = (C5155q) obj4;
                            switch (i16) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                                    AbstractC4112T0.m7289a(str, str2, str3, list, set, z8, i8, category, interfaceC5042c, str4, interfaceC5042c2, sourceVariant, list2, interfaceC5042c3, z9, interfaceC5042c4, enumC2935s, interfaceC5042c5, interfaceC3408l, interfaceC5042c6, z10, interfaceC5042c7, interfaceC5044e, interfaceC5042c8, interfaceC5042c9, interfaceC5040a, interfaceC5040a2, c5155q2, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                                    AbstractC4112T0.m7289a(str, str2, str3, list, set, z8, i8, category, interfaceC5042c, str4, interfaceC5042c2, sourceVariant, list2, interfaceC5042c3, z9, interfaceC5042c4, enumC2935s, interfaceC5042c5, interfaceC3408l, interfaceC5042c6, z10, interfaceC5042c7, interfaceC5044e, interfaceC5042c8, interfaceC5042c9, interfaceC5040a, interfaceC5040a2, c5155q2, m8587h02);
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
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C2880c2.f10117H1, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(context);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g || m8497O4 == obj) {
                m8497O4 = C3306O.f11891a.m5880b(context);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC3294L interfaceC3294L = (InterfaceC3294L) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(context);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g2 || m8497O5 == obj) {
                m8497O5 = Long.valueOf(AbstractC3349Z.m5938b(context));
                c5155q.m8525i0(m8497O5);
            }
            long longValue = ((Number) m8497O5).longValue();
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g3 = c5155q.m8520g(interfaceC3294L);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g3 || m8497O6 == obj) {
                C3306O c3306o = C3306O.f11891a;
                m8497O6 = C3306O.m5867d(context, interfaceC3294L);
                c5155q.m8525i0(m8497O6);
            }
            Long l8 = (Long) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g4 = c5155q.m8520g(interfaceC3294L);
            Object m8497O7 = c5155q.m8497O();
            if (m8520g4 || m8497O7 == obj) {
                C3306O c3306o2 = C3306O.f11891a;
                File filesDir = context.getFilesDir();
                AbstractC5444k.m9027g(filesDir, "getFilesDir(...)");
                m8497O7 = Boolean.valueOf(C3306O.m5873m(context, interfaceC3294L, filesDir));
                c5155q.m8525i0(m8497O7);
            }
            boolean booleanValue2 = ((Boolean) m8497O7).booleanValue();
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g5 = c5155q.m8520g(interfaceC3294L);
            Object m8497O8 = c5155q.m8497O();
            if (m8520g5 || m8497O8 == obj) {
                C3306O c3306o3 = C3306O.f11891a;
                m8497O8 = C3306O.m5870g(context, interfaceC3294L);
                c5155q.m8525i0(m8497O8);
            }
            String str6 = (String) m8497O8;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g6 = c5155q.m8520g(interfaceC3294L);
            Object m8497O9 = c5155q.m8497O();
            if (m8520g6 || m8497O9 == obj) {
                C3306O c3306o4 = C3306O.f11891a;
                m8497O9 = C3306O.m5876p(context, interfaceC3294L);
                c5155q.m8525i0(m8497O9);
            }
            String str7 = (String) m8497O9;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z11 = (i12 & 3670016) == 1048576;
            Object m8497O10 = c5155q.m8497O();
            if (z11 || m8497O10 == obj) {
                Object obj4 = AbstractC3349Z.f12051a;
                m8497O10 = Long.valueOf(AbstractC3349Z.m5937a(enumC2935s.f10607o));
                c5155q.m8525i0(m8497O10);
            }
            long longValue2 = ((Number) m8497O10).longValue();
            c5155q.m8536q(false);
            int size2 = m7292d(list, set, z8).size();
            List list4 = list;
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                i11 = 0;
            } else {
                Iterator it3 = list4.iterator();
                int i17 = 0;
                while (it3.hasNext()) {
                    if (((EpisodeItem) it3.next()).getFiller() && (i17 = i17 + 1) < 0) {
                        AbstractC1148q.m2352o0();
                        throw null;
                    }
                }
                i11 = i17;
            }
            int size3 = list.size() - (z8 ? i11 : 0);
            boolean z12 = size3 > 0 && size2 == size3;
            C8290z m11690C = AbstractC6577C.m11690C(size2, longValue2, ((EnumC2932r) m8606z3.getValue()).m5222b(), ((EnumC2932r) m8606z3.getValue()).m5223c(), longValue, l8, str7, booleanValue2);
            boolean m13882c = m11690C.m13882c();
            boolean m13880a = m11690C.m13880a();
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(-1906029126, new C4104Q0(interfaceC5040a, str, str2, str3, 0), c5155q), AbstractC6929b.m12224b(1333900045, new C4106R0(size2, interfaceC5040a2, interfaceC5040a, m13882c, m13880a), c5155q), null, AbstractC6929b.m12224b(1370753551, new C4109S0(category, interfaceC5042c, interfaceC5042c10, str4, z9, interfaceC5042c4, list2, m5806f, sourceVariant, interfaceC5042c3, list, enumC2935s, interfaceC5042c5, interfaceC3408l, interfaceC5042c6, z10, interfaceC5042c7, i11, z8, interfaceC5042c9, size3, z12, interfaceC5042c8, size2, i8, context, longValue2 * size2, m11690C, m11690C.m13881b(), m13882c, c3679c, longValue2, str7, str6, m13880a, interfaceC5122Z, set, interfaceC5044e, m8606z3), c5155q), c5155q, ((i13 >> 15) & 14) | 1600512, 38);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i18 = 1;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: S4.P0
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj42, Object obj5) {
                    C5155q c5155q2 = (C5155q) obj42;
                    switch (i18) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                            AbstractC4112T0.m7289a(str, str2, str3, list, set, z8, i8, category, interfaceC5042c, str4, interfaceC5042c2, sourceVariant, list2, interfaceC5042c3, z9, interfaceC5042c4, enumC2935s, interfaceC5042c5, interfaceC3408l, interfaceC5042c6, z10, interfaceC5042c7, interfaceC5044e, interfaceC5042c8, interfaceC5042c9, interfaceC5040a, interfaceC5040a2, c5155q2, m8587h0);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                            AbstractC4112T0.m7289a(str, str2, str3, list, set, z8, i8, category, interfaceC5042c, str4, interfaceC5042c2, sourceVariant, list2, interfaceC5042c3, z9, interfaceC5042c4, enumC2935s, interfaceC5042c5, interfaceC3408l, interfaceC5042c6, z10, interfaceC5042c7, interfaceC5044e, interfaceC5042c8, interfaceC5042c9, interfaceC5040a, interfaceC5040a2, c5155q2, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final SourceVariant m7290b(SourceVariant sourceVariant, List list, Category category, boolean z8) {
        AbstractC5444k.m9028h(list, "options");
        AbstractC5444k.m9028h(category, "category");
        SourceVariant sourceVariant2 = SourceVariant.HARD_SUB;
        SourceVariant sourceVariant3 = null;
        if (!AbstractC3265D2.m5806f(category, z8) || !list.contains(sourceVariant2)) {
            sourceVariant2 = null;
        }
        if (sourceVariant2 != null) {
            return sourceVariant2;
        }
        if (sourceVariant != null) {
            if (!list.contains(sourceVariant)) {
                sourceVariant = null;
            }
            sourceVariant3 = sourceVariant;
        }
        if (sourceVariant3 != null) {
            return sourceVariant3;
        }
        SourceVariant sourceVariant4 = (SourceVariant) AbstractC1147p.m2301M0(list);
        return sourceVariant4 == null ? SourceVariant.Companion.defaultFor(category) : sourceVariant4;
    }

    /* renamed from: c */
    public static final String m7291c(int i8, String str, String str2, String str3) {
        String m511l;
        String m17932n = AbstractC10980c.m17932n(str3, "filterQuery", str3);
        if (m17932n.length() <= 0) {
            if (str2 == null || (m511l = "episodes ".concat(str2)) == null) {
                m511l = AbstractC0203L.m511l(i8, " episodes");
            }
            return AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str, m511l}), " · ", null, null, 0, null, null, 62);
        }
        return "Matching “" + m17932n + "” · " + i8 + " episodes";
    }

    /* renamed from: d */
    public static final ArrayList m7292d(List list, Set set, boolean z8) {
        AbstractC5444k.m9028h(list, "episodes");
        AbstractC5444k.m9028h(set, "selectedEpisodeIds");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            EpisodeItem episodeItem = (EpisodeItem) obj;
            if (set.contains(episodeItem.getPipeId()) && (!z8 || !episodeItem.getFiller())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
