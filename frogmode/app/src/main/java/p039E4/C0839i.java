package p039E4;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7055v;
import p442z0.AbstractC12295c;

/* renamed from: E4.i */
/* loaded from: classes3.dex */
public final class C0839i implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f3002m;

    public /* synthetic */ C0839i(int i8) {
        this.f3002m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3002m) {
            case 0:
                Locale locale = Locale.ROOT;
                String lowerCase = ((String) obj).toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((String) obj2).toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase, lowerCase2);
            case 1:
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = ((String) obj).toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = ((String) obj2).toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase3, lowerCase4);
            case 2:
                return AbstractC12295c.m19535l(Long.valueOf(((C0854p0) obj2).f3050f), Long.valueOf(((C0854p0) obj).f3050f));
            case 3:
                Double m12381w0 = AbstractC7055v.m12381w0((String) ((Map.Entry) obj2).getKey());
                Double valueOf = Double.valueOf(m12381w0 != null ? m12381w0.doubleValue() : 0.0d);
                Double m12381w02 = AbstractC7055v.m12381w0((String) ((Map.Entry) obj).getKey());
                return AbstractC12295c.m19535l(valueOf, Double.valueOf(m12381w02 != null ? m12381w02.doubleValue() : 0.0d));
            default:
                return AbstractC12295c.m19535l(Double.valueOf(((C0862x) obj).f3056a), Double.valueOf(((C0862x) obj2).f3056a));
        }
    }
}
