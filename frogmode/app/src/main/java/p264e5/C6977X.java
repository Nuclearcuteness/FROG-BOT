package p264e5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.anilili.data.model.DiscoverFilters;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p026D.C0511s;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p180V0.C4871t;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: e5.X */
/* loaded from: classes3.dex */
public final class C6977X implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C7012q f28017m;

    /* renamed from: n */
    public final /* synthetic */ DiscoverFilters f28018n;

    /* renamed from: o */
    public final /* synthetic */ boolean f28019o;

    /* renamed from: p */
    public final /* synthetic */ int f28020p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f28021q;

    public C6977X(C7012q c7012q, DiscoverFilters discoverFilters, boolean z8, int i8, InterfaceC5042c interfaceC5042c) {
        this.f28017m = c7012q;
        this.f28018n = discoverFilters;
        this.f28019o = z8;
        this.f28020p = i8;
        this.f28021q = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String m8427F;
        Object obj4;
        boolean z8;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0511s) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 0.0f, 0.0f, 2, 7);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C7012q c7012q = this.f28017m;
            DiscoverFilters discoverFilters = this.f28018n;
            boolean z9 = this.f28019o;
            if (c7012q != null && c7012q.f28254c) {
                m8427F = AbstractC5147m.m8448s(new StringBuilder("Results for “"), c7012q.f28253b, "”");
            } else if (AbstractC7049p.m12354c1(discoverFilters.getQuery())) {
                String studioName = discoverFilters.getStudioName();
                m8427F = (studioName == null || AbstractC7049p.m12354c1(studioName)) ? z9 ? "Discover manga" : "Discover anime" : AbstractC5147m.m8427F("Anime by ", discoverFilters.getStudioName());
            } else {
                m8427F = AbstractC5147m.m8443n("Results for “", discoverFilters.getQuery(), "”");
            }
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16147h;
            C4871t c4871t = C4871t.f19475v;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(m8427F, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, 0L, c4871t, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, 196608, 3120, 55260);
            C5155q c5155q2 = c5155q;
            List list = z9 ? C6961I0.f27899O : C6961I0.f27901Q;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj4 = null;
                    break;
                }
                obj4 = it.next();
                if (((C6982b) obj4).f28045a.equals(discoverFilters.getSort())) {
                    break;
                }
            }
            C6982b c6982b = (C6982b) obj4;
            String str = c6982b != null ? c6982b.f28046b : null;
            String season = discoverFilters.getSeason();
            int i9 = this.f28020p;
            if ((season == null && !AbstractC5444k.m9023c(discoverFilters.getFormat(), "MOVIE") && discoverFilters.getGenres().isEmpty()) || str == null) {
                String str2 = str;
                c5155q2.m8506Y(1880839953);
                Integer valueOf = Integer.valueOf(i9);
                if (i9 <= 0) {
                    valueOf = null;
                }
                AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{valueOf != null ? AbstractC0203L.m511l(valueOf.intValue(), " results") : null, str2}), " · ", null, null, 0, null, null, 62), null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q2, 0, 0, 65530);
                c5155q2 = c5155q2;
                c5155q2.m8536q(false);
            } else {
                c5155q2.m8506Y(1880089071);
                Integer valueOf2 = i9 > 0 ? Integer.valueOf(i9) : null;
                c5155q2.m8506Y(614839286);
                if (valueOf2 == null) {
                    z8 = false;
                } else {
                    String m511l = AbstractC0203L.m511l(valueOf2.intValue(), " results");
                    C3617M c3617m2 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o;
                    long j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 6, 0.0f, 11);
                    z8 = false;
                    AbstractC4237E3.m7395b(m511l, m10201l2, j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q2, 48, 0, 65528);
                    c5155q2 = c5155q2;
                }
                c5155q2.m8536q(z8);
                AbstractC7027x0.m12295f(0, this.f28021q, c5155q2, str, discoverFilters.getSort(), list);
                c5155q2.m8536q(z8);
            }
            c5155q2.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
