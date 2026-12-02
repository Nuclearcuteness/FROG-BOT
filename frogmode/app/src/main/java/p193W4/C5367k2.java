package p193W4;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: W4.k2 */
/* loaded from: classes3.dex */
public final class C5367k2 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f21788m;

    /* renamed from: n */
    public final /* synthetic */ Map f21789n;

    public /* synthetic */ C5367k2(int i8, Map map) {
        this.f21788m = i8;
        this.f21789n = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Map map = this.f21789n;
        switch (this.f21788m) {
            case 0:
                C5371l2 c5371l2 = C5371l2.f21793a;
                int i8 = (Integer) map.get(C5371l2.m8864d(((C5359i2) obj).f21757c));
                if (i8 == null) {
                    i8 = Integer.MAX_VALUE;
                }
                int i9 = (Integer) map.get(C5371l2.m8864d(((C5359i2) obj2).f21757c));
                if (i9 == null) {
                    i9 = Integer.MAX_VALUE;
                }
                return AbstractC12295c.m19535l(i8, i9);
            default:
                Locale locale = Locale.ROOT;
                String lowerCase = ((String) obj2).toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                Integer num = (Integer) map.get(lowerCase);
                Integer valueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                String lowerCase2 = ((String) obj).toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                Integer num2 = (Integer) map.get(lowerCase2);
                return AbstractC12295c.m19535l(valueOf, Integer.valueOf(num2 != null ? num2.intValue() : 0));
        }
    }
}
