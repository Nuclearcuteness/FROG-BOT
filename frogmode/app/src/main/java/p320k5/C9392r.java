package p320k5;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import org.chromium.net.UrlRequest;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p050F6.C1122D;
import p193W4.C5399s2;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p442z0.AbstractC12295c;

/* renamed from: k5.r */
/* loaded from: classes3.dex */
public final class C9392r implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f39639m;

    public /* synthetic */ C9392r(int i8) {
        this.f39639m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f39639m) {
            case 0:
                return AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 1:
                C9132P2 c9132p2 = (C9132P2) obj2;
                C9132P2 c9132p22 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p2.f38360k % 9973) + (c9132p2.f38356g * 10000)), Integer.valueOf((c9132p22.f38360k % 9973) + (c9132p22.f38356g * 10000)));
            case 2:
                List list = C9085K0.f38108d;
                String optString = ((JSONObject) obj).optString("name");
                AbstractC5444k.m9027g(optString, "optString(...)");
                String m12375x1 = AbstractC7049p.m12375x1('.', optString, optString);
                Locale locale = Locale.ROOT;
                Integer valueOf = Integer.valueOf(list.indexOf(AbstractC0203L.m516q(locale, "ROOT", m12375x1, locale, "toLowerCase(...)")));
                String optString2 = ((JSONObject) obj2).optString("name");
                AbstractC5444k.m9027g(optString2, "optString(...)");
                String lowerCase = AbstractC7049p.m12375x1('.', optString2, optString2).toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                return AbstractC12295c.m19535l(valueOf, Integer.valueOf(list.indexOf(lowerCase)));
            case 3:
                return AbstractC12295c.m19535l(Integer.valueOf(((JSONObject) obj).optInt("order")), Integer.valueOf(((JSONObject) obj2).optInt("order")));
            case 4:
                C9132P2 c9132p23 = (C9132P2) obj2;
                C9132P2 c9132p24 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p23.f38360k % 1000) + (c9132p23.f38356g * 1000)), Integer.valueOf((c9132p24.f38360k % 1000) + (c9132p24.f38356g * 1000)));
            case 5:
                C9132P2 c9132p25 = (C9132P2) obj2;
                C9132P2 c9132p26 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p25.f38360k % 997) + (c9132p25.f38355f * 1000)), Integer.valueOf((c9132p26.f38360k % 997) + (c9132p26.f38355f * 1000)));
            case 6:
                return AbstractC12295c.m19535l(Integer.valueOf(((List) ((Map.Entry) obj2).getValue()).size()), Integer.valueOf(((List) ((Map.Entry) obj).getValue()).size()));
            case 7:
                C9132P2 c9132p27 = (C9132P2) obj2;
                C9132P2 c9132p28 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p27.f38356g * 10000) + c9132p27.f38351b), Integer.valueOf((c9132p28.f38356g * 10000) + c9132p28.f38351b));
            case 8:
                return AbstractC12295c.m19535l(Integer.valueOf(((C9132P2) obj).f38360k % 9973), Integer.valueOf(((C9132P2) obj2).f38360k % 9973));
            case 9:
                return AbstractC12295c.m19535l(Integer.valueOf(((C9007B3) obj2).f37705b), Integer.valueOf(((C9007B3) obj).f37705b));
            case 10:
                Iterator it = ((List) obj).iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Integer valueOf2 = Integer.valueOf(((C1122D) it.next()).f3915a);
                while (it.hasNext()) {
                    Integer valueOf3 = Integer.valueOf(((C1122D) it.next()).f3915a);
                    if (valueOf2.compareTo(valueOf3) > 0) {
                        valueOf2 = valueOf3;
                    }
                }
                Iterator it2 = ((List) obj2).iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                Integer valueOf4 = Integer.valueOf(((C1122D) it2.next()).f3915a);
                while (it2.hasNext()) {
                    Integer valueOf5 = Integer.valueOf(((C1122D) it2.next()).f3915a);
                    if (valueOf4.compareTo(valueOf5) > 0) {
                        valueOf4 = valueOf5;
                    }
                }
                return AbstractC12295c.m19535l(valueOf2, valueOf4);
            case 11:
                return AbstractC12295c.m19535l(Boolean.valueOf(!AbstractC5444k.m9023c(((C9132P2) obj).f38353d, "General")), Boolean.valueOf(!AbstractC5444k.m9023c(((C9132P2) obj2).f38353d, "General")));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C9132P2 c9132p29 = (C9132P2) obj2;
                C9132P2 c9132p210 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p29.f38360k % 997) + (c9132p29.f38356g * 10000)), Integer.valueOf((c9132p210.f38360k % 997) + (c9132p210.f38356g * 10000)));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C9132P2 c9132p211 = (C9132P2) obj2;
                C9132P2 c9132p212 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p211.f38360k % 997) + (c9132p211.f38356g * 1000)), Integer.valueOf((c9132p212.f38360k % 997) + (c9132p212.f38356g * 1000)));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C9132P2 c9132p213 = (C9132P2) obj2;
                C9132P2 c9132p214 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p213.f38360k % 997) + (c9132p213.f38356g * 10000)), Integer.valueOf((c9132p214.f38360k % 997) + (c9132p214.f38356g * 10000)));
            case AbstractC12295c.f51960e /* 15 */:
                List list2 = C9352m4.f39400B;
                int indexOf = list2.indexOf(((C9142Q3) obj).f38411e);
                if (indexOf < 0) {
                    indexOf = 99;
                }
                Integer valueOf6 = Integer.valueOf(indexOf);
                int indexOf2 = list2.indexOf(((C9142Q3) obj2).f38411e);
                return AbstractC12295c.m19535l(valueOf6, Integer.valueOf(indexOf2 >= 0 ? indexOf2 : 99));
            case 16:
                int m15695b = AbstractC9460y4.m15695b(((C9442w4) obj).f39869b);
                if (m15695b == null) {
                    m15695b = 0;
                }
                int m15695b2 = AbstractC9460y4.m15695b(((C9442w4) obj2).f39869b);
                if (m15695b2 == null) {
                    m15695b2 = 0;
                }
                return AbstractC12295c.m19535l(m15695b, m15695b2);
            case 17:
                return AbstractC12295c.m19535l(Boolean.valueOf(((C9406s4) obj).f39734f), Boolean.valueOf(((C9406s4) obj2).f39734f));
            case 18:
                return AbstractC12295c.m19535l(Double.valueOf(((JSONObject) obj2).optDouble("popularity", 0.0d)), Double.valueOf(((JSONObject) obj).optDouble("popularity", 0.0d)));
            case 19:
                String str = ((C9462y6) obj).f39948b.f38352c;
                Locale locale2 = Locale.ROOT;
                String lowerCase2 = str.toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                String lowerCase3 = ((C9462y6) obj2).f39948b.f38352c.toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase2, lowerCase3);
            case 20:
                String str2 = ((C5399s2) obj).f21973a.f21845b;
                Locale locale3 = Locale.ROOT;
                String lowerCase4 = str2.toLowerCase(locale3);
                AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
                String lowerCase5 = ((C5399s2) obj2).f21973a.f21845b.toLowerCase(locale3);
                AbstractC5444k.m9027g(lowerCase5, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase4, lowerCase5);
            case 21:
                return AbstractC12295c.m19535l(Long.valueOf(((C9171T6) obj).f38577a.f39953g), Long.valueOf(((C9171T6) obj2).f38577a.f39953g));
            default:
                return AbstractC12295c.m19535l((Integer) ((C0911j) obj2).f3268m, (Integer) ((C0911j) obj).f3268m);
        }
    }
}
