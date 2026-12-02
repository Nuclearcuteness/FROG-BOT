package p282g5;

import java.util.HashMap;
import p013B4.C0340b;
import p041E6.C0907f;
import p100L4.EnumC2892f2;
import p100L4.EnumC2896g2;
import p100L4.EnumC2908j2;
import p129P.AbstractC3487a;
import p150R4.C3829T;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p188W.C5115V0;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p413v6.C11548a;
import p413v6.C11549b;
import p413v6.C11550c;
import p413v6.C11551d;
import p413v6.C11552e;
import p413v6.C11553f;
import p413v6.C11554g;
import p422w6.AbstractC11834a;
import p422w6.C11835b;
import p430x6.C11900b;
import p439y6.AbstractC12273a;
import p439y6.C12274b;
import p439y6.C12275c;
import p439y6.EnumC12276d;

/* renamed from: g5.h */
/* loaded from: classes.dex */
public abstract class AbstractC7502h {

    /* renamed from: a */
    public static final C5115V0 f30947a = new C5115V0(new C3829T(7));

    /* renamed from: a */
    public static final C7503i m13019a(C7511q c7511q, Integer num) {
        int longValue;
        C11835b c11835b;
        AbstractC12273a c12275c;
        EnumC2892f2 enumC2892f2 = EnumC2892f2.f10397s;
        EnumC2892f2 enumC2892f22 = c7511q.f30976b;
        boolean z8 = enumC2892f22 == enumC2892f2 && num != null;
        boolean z9 = enumC2892f22 == EnumC2892f2.f10396r || (enumC2892f22 == enumC2892f2 && num == null);
        if (z9) {
            longValue = -8355712;
        } else if (z8) {
            AbstractC5444k.m9025e(num);
            longValue = num.intValue();
        } else if (enumC2892f22 == EnumC2892f2.f10398t) {
            longValue = (-16777216) | c7511q.f30980f;
        } else {
            Long l8 = enumC2892f22.f10407o;
            AbstractC5444k.m9025e(l8);
            longValue = (int) l8.longValue();
        }
        C11835b c11835b2 = new C11835b(longValue);
        double d8 = c7511q.f30978d.f10443p;
        EnumC2908j2 enumC2908j2 = c7511q.f30977c;
        if (z9) {
            EnumC12276d enumC12276d = EnumC12276d.f51865m;
            double d9 = c11835b2.f50116b;
            AbstractC12273a c12274b = new C12274b(c11835b2, enumC12276d, d8, AbstractC8970b.m15034s(d9, 0.0d), AbstractC8970b.m15034s(d9, 0.0d), AbstractC8970b.m15034s(d9, 0.0d), AbstractC8970b.m15034s(d9, 0.0d), AbstractC8970b.m15034s(d9, 0.0d));
            c11835b = c11835b2;
            c12275c = c12274b;
        } else {
            c11835b = c11835b2;
            int ordinal = enumC2908j2.ordinal();
            if (ordinal == 0) {
                c12275c = new C12275c(c11835b, d8, 1);
            } else if (ordinal == 1) {
                c12275c = new C12275c(c11835b, d8, 3);
            } else if (ordinal == 2) {
                c12275c = new C12275c(c11835b, d8, 2);
            } else {
                if (ordinal != 3) {
                    throw new C0907f();
                }
                c12275c = new C12275c(c11835b, d8, 0);
            }
        }
        C11554g c11554g = new C11554g();
        double m6299C = AbstractC3487a.m6299C(d8, 0.0d, 1.0d);
        long m13021c = m13021c(c11554g.m18830f(), c12275c);
        long m13021c2 = m13021c(new C11549b("on_primary", new C11551d(9), new C11551d(16), false, new C11550c(c11554g, 12), new C11548a(4.5d, 7.0d, 11.0d, 21.0d), null), c12275c);
        if (!z9 && enumC2908j2 == EnumC2908j2.f10477q) {
            if (c11835b.f50118d < 40.0d) {
                longValue = AbstractC11834a.m19031f(c11835b.f50116b, c11835b.f50117c, 50.0d);
                new C11835b(longValue);
            }
            m13021c = AbstractC10513V.m16893c(longValue);
            m13021c2 = AbstractC10513V.m16914x(m13021c) > 0.3f ? m13020b(c12275c.f51856e, 10.0d) : C10548x.f44717e;
        }
        long j8 = m13021c;
        long j9 = m13021c2;
        boolean z10 = c7511q.f30975a == EnumC2896g2.f10422q;
        long m13021c3 = z10 ? C10548x.f44714b : m13021c(new C11549b("background", new C0340b(25), new C11551d(0), true, null, null, null), c12275c);
        long m13021c4 = z10 ? C10548x.f44714b : m13021c(new C11549b("surface", new C11552e(0), new C11552e(1), true, null, null, null), c12275c);
        long m13021c5 = z10 ? C10548x.f44714b : m13021c(new C11549b("surface_container_lowest", new C11552e(4), new C11552e(5), true, null, null, null), c12275c);
        C11900b c11900b = c12275c.f51859h;
        long m13020b = z10 ? m13020b(c11900b, 4.0d) : m13021c(new C11549b("surface_container_low", new C11552e(10), new C11552e(13), true, null, null, null), c12275c);
        long m13020b2 = z10 ? m13020b(c11900b, 6.0d) : m13021c(new C11549b("surface_container", new C11552e(7), new C11552e(9), true, null, null, null), c12275c);
        long m13020b3 = z10 ? m13020b(c11900b, 10.0d) : m13021c(new C11549b("surface_container_high", new C11552e(6), new C11552e(8), true, null, null, null), c12275c);
        long m13020b4 = z10 ? m13020b(c11900b, 14.0d) : m13021c(new C11549b("surface_container_highest", new C11552e(11), new C11552e(12), true, null, null, null), c12275c);
        C11900b c11900b2 = c12275c.f51860i;
        long m13020b5 = m13020b(c11900b2, (m6299C * 18.0d) + 24.0d);
        long m13020b6 = m13020b(c11900b2, (12.0d * m6299C) + 15.0d);
        long m13021c6 = m13021c(c11554g.m18831g(), c12275c);
        long m13021c7 = m13021c(new C11549b("on_primary_container", new C11551d(24), new C11550c(c11554g, 19), false, new C11550c(c11554g, 20), new C11548a(3.0d, 4.5d, 7.0d, 11.0d), null), c12275c);
        long m13021c8 = m13021c(new C11549b("inverse_primary", new C11551d(13), new C11551d(14), false, new C11551d(c11554g, 15), new C11548a(3.0d, 4.5d, 7.0d, 7.0d), null), c12275c);
        long m13021c9 = m13021c(c11554g.m18832h(), c12275c);
        long m13021c10 = m13021c(new C11549b("on_secondary", new C11553f(6), new C11553f(7), false, new C11550c(c11554g, 29), new C11548a(4.5d, 7.0d, 11.0d, 21.0d), null), c12275c);
        long m13021c11 = m13021c(c11554g.m18833i(), c12275c);
        long m13021c12 = m13021c(new C11549b("on_secondary_container", new C0340b(29), new C11550c(c11554g, 4), false, new C11550c(c11554g, 5), new C11548a(3.0d, 4.5d, 7.0d, 11.0d), null), c12275c);
        long m13021c13 = m13021c(c11554g.m18834j(), c12275c);
        long m13021c14 = m13021c(new C11549b("on_tertiary", new C11553f(2), new C11553f(3), false, new C11550c(c11554g, 28), new C11548a(4.5d, 7.0d, 11.0d, 21.0d), null), c12275c);
        long m13021c15 = m13021c(c11554g.m18835k(), c12275c);
        long m13021c16 = m13021c(new C11549b("on_tertiary_container", new C11551d(26), new C11550c(c11554g, 24), false, new C11550c(c11554g, 25), new C11548a(3.0d, 4.5d, 7.0d, 11.0d), null), c12275c);
        long m13021c17 = m13021c(new C11549b("on_background", new C11553f(8), new C11553f(9), false, new C11553f(c11554g), new C11548a(3.0d, 3.0d, 4.5d, 7.0d), null), c12275c);
        long m13021c18 = m13021c(new C11549b("on_surface", new C11551d(27), new C11551d(28), false, new C11551d(c11554g, 29), new C11548a(4.5d, 7.0d, 11.0d, 21.0d), null), c12275c);
        long m13021c19 = m13021c(new C11549b("on_surface_variant", new C11551d(10), new C11551d(11), false, new C11551d(c11554g, 12), new C11548a(3.0d, 4.5d, 7.0d, 11.0d), null), c12275c);
        long m13021c20 = m13021c(C11554g.m18826d(), c12275c);
        long m13021c21 = m13021c(new C11549b("inverse_on_surface", new C11551d(3), new C11551d(4), false, new C11551d(c11554g, 5), new C11548a(4.5d, 7.0d, 11.0d, 21.0d), null), c12275c);
        long m13021c22 = m13021c(c11554g.m18827a(), c12275c);
        long m13021c23 = m13021c(new C11549b("on_error", new C11551d(17), new C11551d(18), false, new C11550c(c11554g, 10), new C11548a(4.5d, 7.0d, 11.0d, 21.0d), null), c12275c);
        long m13021c24 = m13021c(c11554g.m18828b(), c12275c);
        long m13021c25 = m13021c(new C11549b("on_error_container", new C11551d(1), new C11551d(2), false, new C11550c(c11554g, 6), new C11548a(3.0d, 4.5d, 7.0d, 11.0d), null), c12275c);
        long j10 = C10548x.f44714b;
        long m13020b7 = z10 ? m13020b(c11900b, 18.0d) : m13021c(new C11549b("surface_bright", new C11551d(6), new C11551d(7), true, null, null, null), c12275c);
        long m13021c26 = z10 ? j10 : m13021c(new C11549b("surface_dim", new C11552e(2), new C11552e(3), true, null, null, null), c12275c);
        C5115V0 c5115v0 = AbstractC4380k0.f16860a;
        C4370i0 c4370i0 = new C4370i0(j8, j9, m13021c6, m13021c7, m13021c8, m13021c9, m13021c10, m13021c11, m13021c12, m13021c13, m13021c14, m13021c15, m13021c16, m13021c3, m13021c17, m13021c4, m13021c18, m13020b3, m13021c19, j8, m13021c20, m13021c21, m13021c22, m13021c23, m13021c24, m13021c25, m13020b5, m13020b6, j10, m13020b7, m13021c26, m13020b2, m13020b3, m13020b4, m13020b, m13021c5);
        long m13020b8 = m13020b(c11900b2, (m6299C * 14.0d) + 58.0d);
        long m13020b9 = m13020b(c11900b2, (15.0d * m6299C) + 40.0d);
        long m13020b10 = m13020b(c11900b2, (m6299C * 10.0d) + 40.0d);
        boolean z11 = c7511q.f30979e;
        return new C7503i(c4370i0, m13020b8, m13020b6, m13020b5, m13020b9, m13020b4, m13020b3, m13020b10, j8, j9, z11 ? j8 : C10548x.f44717e, z11 ? j9 : j10);
    }

    /* renamed from: b */
    public static final long m13020b(C11900b c11900b, double d8) {
        int m6301E = AbstractC3487a.m6301E((int) d8, 0, 100);
        HashMap hashMap = c11900b.f50307d;
        Integer num = (Integer) hashMap.get(Integer.valueOf(m6301E));
        if (num == null) {
            int m19031f = AbstractC11834a.m19031f(c11900b.f50304a, c11900b.f50305b, m6301E);
            new C11835b(m19031f);
            num = Integer.valueOf(m19031f);
            hashMap.put(Integer.valueOf(m6301E), num);
        }
        return AbstractC10513V.m16893c(num.intValue());
    }

    /* renamed from: c */
    public static final long m13021c(C11549b c11549b, AbstractC12273a abstractC12273a) {
        HashMap hashMap = c11549b.f49158h;
        C11835b c11835b = (C11835b) hashMap.get(abstractC12273a);
        if (c11835b == null) {
            double m18824a = c11549b.m18824a(abstractC12273a);
            C11900b c11900b = (C11900b) c11549b.f49152b.mo350c(abstractC12273a);
            c11835b = new C11835b(AbstractC11834a.m19031f(c11900b.f50304a, c11900b.f50305b, m18824a));
            if (hashMap.size() > 4) {
                hashMap.clear();
            }
            hashMap.put(abstractC12273a, c11835b);
        }
        return AbstractC10513V.m16893c(c11835b.f50115a);
    }

    /* renamed from: d */
    public static final long m13022d(EnumC2892f2 enumC2892f2, Integer num, int i8) {
        AbstractC5444k.m9028h(enumC2892f2, "<this>");
        Long l8 = enumC2892f2.f10407o;
        if (l8 != null) {
            return AbstractC10513V.m16895e(l8.longValue());
        }
        if (enumC2892f2 == EnumC2892f2.f10397s && num != null) {
            return AbstractC10513V.m16893c(num.intValue());
        }
        if (enumC2892f2 == EnumC2892f2.f10398t) {
            return AbstractC10513V.m16893c(i8);
        }
        int i9 = C10548x.f44722j;
        return C10548x.f44717e;
    }
}
