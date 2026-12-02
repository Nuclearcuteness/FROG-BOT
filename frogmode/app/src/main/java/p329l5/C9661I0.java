package p329l5;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p125O4.C3366c2;
import p195W6.AbstractC5444k;
import p320k5.AbstractC9375p0;
import p320k5.C9132P2;
import p320k5.C9243b5;
import p320k5.C9273e5;
import p320k5.C9295g7;
import p442z0.AbstractC12295c;

/* renamed from: l5.I0 */
/* loaded from: classes3.dex */
public final class C9661I0 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f40775m;

    public /* synthetic */ C9661I0(int i8) {
        this.f40775m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f40775m) {
            case 0:
                return AbstractC12295c.m19535l(Long.valueOf(((C9295g7) ((Map.Entry) obj2).getValue()).f39194c), Long.valueOf(((C9295g7) ((Map.Entry) obj).getValue()).f39194c));
            case 1:
                String str = ((C9132P2) obj).f38352c;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((C9132P2) obj2).f38352c.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase, lowerCase2);
            case 2:
                String str2 = ((C3366c2) obj).f12135b;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = ((C3366c2) obj2).f12135b.toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase3, lowerCase4);
            case 3:
                return AbstractC12295c.m19535l(Boolean.valueOf(((C0911j) obj).f3269n == null), Boolean.valueOf(((C0911j) obj2).f3269n == null));
            case 4:
                return AbstractC12295c.m19535l(Boolean.valueOf(((C9765T6) obj).f41344d == null), Boolean.valueOf(((C9765T6) obj2).f41344d == null));
            case 5:
                return AbstractC12295c.m19535l(Boolean.valueOf(((C9765T6) obj).f41344d == null), Boolean.valueOf(((C9765T6) obj2).f41344d == null));
            case 6:
                return AbstractC12295c.m19535l(((C9765T6) obj2).f41344d, ((C9765T6) obj).f41344d);
            case 7:
                List list = AbstractC9674J4.f40847a;
                int indexOf = list.indexOf(((C9887g7) obj).f42159a);
                if (indexOf < 0) {
                    indexOf = Integer.MAX_VALUE;
                }
                Integer valueOf = Integer.valueOf(indexOf);
                int indexOf2 = list.indexOf(((C9887g7) obj2).f42159a);
                return AbstractC12295c.m19535l(valueOf, Integer.valueOf(indexOf2 >= 0 ? indexOf2 : Integer.MAX_VALUE));
            case 8:
                return AbstractC12295c.m19535l(Integer.valueOf(((C9273e5) obj).f39089a), Integer.valueOf(((C9273e5) obj2).f39089a));
            case 9:
                return AbstractC12295c.m19535l(Integer.valueOf(((C9243b5) obj).f38964a), Integer.valueOf(((C9243b5) obj2).f38964a));
            case 10:
                return AbstractC12295c.m19535l(Integer.valueOf(((C9243b5) obj).f38964a), Integer.valueOf(((C9243b5) obj2).f38964a));
            case 11:
                return AbstractC12295c.m19535l(Integer.valueOf(((C9132P2) obj2).f38356g), Integer.valueOf(((C9132P2) obj).f38356g));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return AbstractC12295c.m19535l(Long.valueOf(((C9295g7) ((C0911j) obj2).f3269n).f39194c), Long.valueOf(((C9295g7) ((C0911j) obj).f3269n).f39194c));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C9132P2 c9132p2 = (C9132P2) obj2;
                C9132P2 c9132p22 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p2.f38360k % 9973) + (c9132p2.f38356g * 10000)), Integer.valueOf((c9132p22.f38360k % 9973) + (c9132p22.f38356g * 10000)));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return AbstractC12295c.m19535l(Long.valueOf(((C9295g7) ((Map.Entry) obj2).getValue()).f39194c), Long.valueOf(((C9295g7) ((Map.Entry) obj).getValue()).f39194c));
            case AbstractC12295c.f51960e /* 15 */:
                return String.CASE_INSENSITIVE_ORDER.compare(((C9132P2) obj).f38352c, ((C9132P2) obj2).f38352c);
            case 16:
                return AbstractC12295c.m19535l(Long.valueOf(((C9295g7) ((Map.Entry) obj2).getValue()).f39194c), Long.valueOf(((C9295g7) ((Map.Entry) obj).getValue()).f39194c));
            case 17:
                return AbstractC12295c.m19535l(Long.valueOf(((C9295g7) ((Map.Entry) obj2).getValue()).f39194c), Long.valueOf(((C9295g7) ((Map.Entry) obj).getValue()).f39194c));
            case 18:
                String str3 = (String) AbstractC1147p.m2302N0(1, ((C9132P2) obj).f38364o);
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) AbstractC1147p.m2302N0(1, ((C9132P2) obj2).f38364o);
                return AbstractC12295c.m19535l(str3, str4 != null ? str4 : "");
            case 19:
                return AbstractC12295c.m19535l(((C9132P2) obj).f38352c, ((C9132P2) obj2).f38352c);
            case 20:
                return AbstractC12295c.m19535l(AbstractC9375p0.m15591b((C9132P2) obj), AbstractC9375p0.m15591b((C9132P2) obj2));
            case 21:
                return AbstractC12295c.m19535l(((C9132P2) obj).f38352c, ((C9132P2) obj2).f38352c);
            case 22:
                C9132P2 c9132p23 = (C9132P2) obj2;
                C9132P2 c9132p24 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p23.f38356g * 10000) + c9132p23.f38351b), Integer.valueOf((c9132p24.f38356g * 10000) + c9132p24.f38351b));
            case 23:
                C9132P2 c9132p25 = (C9132P2) obj2;
                C9132P2 c9132p26 = (C9132P2) obj;
                return AbstractC12295c.m19535l(Integer.valueOf((c9132p25.f38360k % 997) + (c9132p25.f38355f * 1000)), Integer.valueOf((c9132p26.f38360k % 997) + (c9132p26.f38355f * 1000)));
            default:
                return AbstractC12295c.m19535l(Integer.valueOf(((List) ((Map.Entry) obj2).getValue()).size()), Integer.valueOf(((List) ((Map.Entry) obj).getValue()).size()));
        }
    }
}
