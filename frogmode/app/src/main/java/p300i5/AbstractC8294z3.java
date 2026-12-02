package p300i5;

import com.anilili.data.model.SkipTimes;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p241b7.C6429a;
import p241b7.InterfaceC6430b;
import p333m0.AbstractC10102f;
import p359p0.AbstractC10513V;
import p377r0.InterfaceC10742d;

/* renamed from: i5.z3 */
/* loaded from: classes3.dex */
public abstract class AbstractC8294z3 {

    /* renamed from: a */
    public static final long f35826a = AbstractC10513V.m16895e(4294951245L);

    /* renamed from: a */
    public static void m13883a(InterfaceC10742d interfaceC10742d, List list, float f8, float f9, float f10, float f11) {
        AbstractC5444k.m9028h(interfaceC10742d, "$this$drawPlayerSeekMarkers");
        AbstractC5444k.m9028h(list, "fractions");
        if (f9 <= 0.0f || f11 <= 0.0f) {
            return;
        }
        float f12 = f8 + f9;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6429a c6429a = (C6429a) ((InterfaceC6430b) it.next());
            float f13 = (c6429a.f25931a * f9) + f8;
            float max = Math.max((c6429a.f25932b * f9) + f8, f13 + f11);
            if (max > f12) {
                max = f12;
            }
            if (max > f13) {
                interfaceC10742d.mo2897Q(f35826a, AbstractC10102f.m16042I(f13, f10), AbstractC10102f.m16042I(max, f10), f11, (r19 & 16) != 0 ? 0 : 0);
            }
        }
    }

    /* renamed from: b */
    public static final List m13884b(long j8, List list) {
        AbstractC5444k.m9028h(list, "markers");
        if (j8 <= 0) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8284y3 c8284y3 = (C8284y3) it.next();
            float f8 = j8;
            float m6300D = AbstractC3487a.m6300D(c8284y3.f35741b / f8, 0.0f, 1.0f);
            float m6300D2 = AbstractC3487a.m6300D(c8284y3.f35742c / f8, 0.0f, 1.0f);
            C6429a c6429a = m6300D2 > m6300D ? new C6429a(m6300D, m6300D2) : null;
            if (c6429a != null) {
                arrayList.add(c6429a);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final List m13885c(SkipTimes skipTimes, long j8) {
        int i8 = 1;
        if (skipTimes == null || j8 <= 0) {
            return C1157z.f3959m;
        }
        Long m13887e = m13887e(skipTimes.getOutroStart());
        C8284y3 c8284y3 = null;
        if (m13887e != null) {
            Long valueOf = Long.valueOf(m13887e.longValue());
            Long m13887e2 = m13887e(skipTimes.getOutroEnd());
            C8284y3 m13886d = m13886d(j8, "Outro", valueOf, Long.valueOf(m13887e2 != null ? m13887e2.longValue() : j8));
            if (m13886d != null && AbstractC6689e.m11951T(j8, Long.valueOf(m13886d.f35741b), Long.valueOf(m13886d.f35742c))) {
                c8284y3 = m13886d;
            }
        }
        return AbstractC1147p.m2324j1(AbstractC1145n.m2276j0(new C8284y3[]{m13886d(j8, "Recap", m13887e(skipTimes.getRecapStart()), m13887e(skipTimes.getRecapEnd())), m13886d(j8, "Intro", m13887e(skipTimes.getIntroStart()), m13887e(skipTimes.getIntroEnd())), c8284y3}), new C7926N1(i8));
    }

    /* renamed from: d */
    public static final C8284y3 m13886d(long j8, String str, Long l8, Long l9) {
        long m6303G = AbstractC3487a.m6303G(l8 != null ? l8.longValue() : 0L, 0L, j8);
        if (l9 == null) {
            return null;
        }
        long m6303G2 = AbstractC3487a.m6303G(l9.longValue(), 0L, j8);
        if (m6303G2 > m6303G) {
            return new C8284y3(m6303G, m6303G2, str);
        }
        return null;
    }

    /* renamed from: e */
    public static final Long m13887e(Double d8) {
        if (d8 != null) {
            return Long.valueOf((long) (d8.doubleValue() * 1000.0d));
        }
        return null;
    }
}
