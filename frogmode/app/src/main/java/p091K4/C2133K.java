package p091K4;

import com.anilili.data.model.MediaTag;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p041E6.C0911j;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p300i5.AbstractC7972S3;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11869z;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: K4.K */
/* loaded from: classes3.dex */
public final class C2133K implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f7721m;

    public /* synthetic */ C2133K(int i8) {
        this.f7721m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f7721m) {
            case 0:
                return AbstractC12295c.m19535l(Boolean.valueOf(AbstractC7049p.m12340O0((String) obj2, "/chunks/", false)), Boolean.valueOf(AbstractC7049p.m12340O0((String) obj, "/chunks/", false)));
            case 1:
                return AbstractC12295c.m19535l(Double.valueOf(((C2545o) obj2).f9189e), Double.valueOf(((C2545o) obj).f9189e));
            case 2:
                Object obj3 = ((C11869z) obj).get("rank");
                AbstractC11841E abstractC11841E = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                Double m19049f = abstractC11841E != null ? AbstractC11858o.m19049f(abstractC11841E) : null;
                Integer valueOf = Integer.valueOf(m19049f != null ? (int) m19049f.doubleValue() : Integer.MAX_VALUE);
                Object obj4 = ((C11869z) obj2).get("rank");
                AbstractC11841E abstractC11841E2 = obj4 instanceof AbstractC11841E ? (AbstractC11841E) obj4 : null;
                Double m19049f2 = abstractC11841E2 != null ? AbstractC11858o.m19049f(abstractC11841E2) : null;
                return AbstractC12295c.m19535l(valueOf, Integer.valueOf(m19049f2 != null ? (int) m19049f2.doubleValue() : Integer.MAX_VALUE));
            case 3:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2532n0) obj).f9133b), Integer.valueOf(((C2532n0) obj2).f9133b));
            case 4:
                return AbstractC12295c.m19535l(((MediaTag) obj).getName(), ((MediaTag) obj2).getName());
            case 5:
                Object obj5 = ((C11869z) obj2).get("default");
                AbstractC11841E abstractC11841E3 = obj5 instanceof AbstractC11841E ? (AbstractC11841E) obj5 : null;
                Boolean valueOf2 = Boolean.valueOf(abstractC11841E3 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E3), Boolean.TRUE) : false);
                Object obj6 = ((C11869z) obj).get("default");
                AbstractC11841E abstractC11841E4 = obj6 instanceof AbstractC11841E ? (AbstractC11841E) obj6 : null;
                return AbstractC12295c.m19535l(valueOf2, Boolean.valueOf(abstractC11841E4 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E4), Boolean.TRUE) : false));
            case 6:
                List list = AbstractC2659w1.f9521a;
                return AbstractC12295c.m19535l(Integer.valueOf(AbstractC2659w1.m4890a(((C2631u1) obj).f9446a)), Integer.valueOf(AbstractC2659w1.m4890a(((C2631u1) obj2).f9446a)));
            case 7:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2009B1) obj).f7254a), Integer.valueOf(((C2009B1) obj2).f7254a));
            case 8:
                return AbstractC12295c.m19535l(Double.valueOf(((Number) ((C0911j) obj2).f3269n).doubleValue()), Double.valueOf(((Number) ((C0911j) obj).f3269n).doubleValue()));
            case 9:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2121J1) obj).f7683a), Integer.valueOf(((C2121J1) obj2).f7683a));
            case 10:
                return AbstractC12295c.m19535l(Boolean.valueOf(AbstractC5444k.m9023c(((SubtitleItem) obj2).getLanguage(), "en")), Boolean.valueOf(AbstractC5444k.m9023c(((SubtitleItem) obj).getLanguage(), "en")));
            case 11:
                return AbstractC12295c.m19535l(Double.valueOf(((Number) ((C0911j) obj2).f3269n).doubleValue()), Double.valueOf(((Number) ((C0911j) obj).f3269n).doubleValue()));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return AbstractC12295c.m19535l(AbstractC7056w.m12384B0(((C2646v2) obj).f9491b, "HD-2", true) ? 0 : 1, AbstractC7056w.m12384B0(((C2646v2) obj2).f9491b, "HD-2", true) ? 0 : 1);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return AbstractC12295c.m19535l(Boolean.valueOf(AbstractC7049p.m12340O0((String) obj2, "newclient", true)), Boolean.valueOf(AbstractC7049p.m12340O0((String) obj, "newclient", true)));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return AbstractC12295c.m19535l(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case AbstractC12295c.f51960e /* 15 */:
                return AbstractC12295c.m19535l((Integer) ((C0911j) obj).f3268m, (Integer) ((C0911j) obj2).f3268m);
            case 16:
                return AbstractC12295c.m19535l((String) ((Map.Entry) obj).getValue(), (String) ((Map.Entry) obj2).getValue());
            case 17:
                Integer num = ((C2027C5) obj2).f7357e;
                Integer valueOf3 = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = ((C2027C5) obj).f7357e;
                return AbstractC12295c.m19535l(valueOf3, Integer.valueOf(num2 != null ? num2.intValue() : 0));
            case 18:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2370b6) obj).m4499a()), Integer.valueOf(((C2370b6) obj2).m4499a()));
            case 19:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2370b6) obj).m4499a()), Integer.valueOf(((C2370b6) obj2).m4499a()));
            case 20:
                return AbstractC12295c.m19535l((Comparable) ((C0911j) obj2).f3269n, (Comparable) ((C0911j) obj).f3269n);
            case 21:
                Integer height = ((StreamItem) obj2).getHeight();
                Integer valueOf4 = Integer.valueOf(height != null ? height.intValue() : 0);
                Integer height2 = ((StreamItem) obj).getHeight();
                return AbstractC12295c.m19535l(valueOf4, Integer.valueOf(height2 != null ? height2.intValue() : 0));
            case 22:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2370b6) obj).m4499a()), Integer.valueOf(((C2370b6) obj2).m4499a()));
            case 23:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2182N6) obj).f7948b), Integer.valueOf(((C2182N6) obj2).f7948b));
            case 24:
                return AbstractC12295c.m19535l(Double.valueOf(((Number) ((C0911j) obj2).f3269n).doubleValue()), Double.valueOf(((Number) ((C0911j) obj).f3269n).doubleValue()));
            case 25:
                return AbstractC12295c.m19535l(Integer.valueOf(AbstractC7972S3.m13596k((String) ((Map.Entry) obj2).getValue())), Integer.valueOf(AbstractC7972S3.m13596k((String) ((Map.Entry) obj).getValue())));
            case 26:
                Integer num3 = ((C2115I9) obj2).f7668b;
                Integer valueOf5 = Integer.valueOf(num3 != null ? num3.intValue() : 0);
                Integer num4 = ((C2115I9) obj).f7668b;
                return AbstractC12295c.m19535l(valueOf5, Integer.valueOf(num4 != null ? num4.intValue() : 0));
            case 27:
                C12263z1 c12263z1 = C12263z1.f51811a;
                return AbstractC12295c.m19535l(Integer.valueOf(C12263z1.m19481i(((ProviderData) obj).getName())), Integer.valueOf(C12263z1.m19481i(((ProviderData) obj2).getName())));
            case 28:
                String str = (String) ((C0911j) obj).f3268m;
                List list2 = C2241Ra.f8128e;
                Integer valueOf6 = Integer.valueOf(list2.indexOf(str));
                if (valueOf6.intValue() < 0) {
                    valueOf6 = null;
                }
                Integer valueOf7 = Integer.valueOf(valueOf6 != null ? valueOf6.intValue() : list2.size());
                Integer valueOf8 = Integer.valueOf(list2.indexOf((String) ((C0911j) obj2).f3268m));
                Integer num5 = valueOf8.intValue() >= 0 ? valueOf8 : null;
                return AbstractC12295c.m19535l(valueOf7, Integer.valueOf(num5 != null ? num5.intValue() : list2.size()));
            default:
                return AbstractC12295c.m19535l((Integer) ((C0911j) obj).f3268m, (Integer) ((C0911j) obj2).f3268m);
        }
    }
}
