package p228a5;

import com.anilili.data.model.MediaListEntry;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: a5.g */
/* loaded from: classes3.dex */
public final class C5984g implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f23746m;

    public /* synthetic */ C5984g(int i8) {
        this.f23746m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f23746m) {
            case 0:
                return AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 1:
                return AbstractC12295c.m19535l(Long.valueOf(((MediaListEntry) obj2).getUpdatedAt()), Long.valueOf(((MediaListEntry) obj).getUpdatedAt()));
            case 2:
                return AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 3:
                String str = ((C5949O0) obj).f23536b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((C5949O0) obj2).f23536b.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase, lowerCase2);
            case 4:
                return AbstractC12295c.m19535l(Long.valueOf(((C5949O0) obj2).f23545k), Long.valueOf(((C5949O0) obj).f23545k));
            case 5:
                Double d8 = ((C5949O0) obj2).f23541g;
                Double valueOf = Double.valueOf(d8 != null ? d8.doubleValue() : 0.0d);
                Double d9 = ((C5949O0) obj).f23541g;
                return AbstractC12295c.m19535l(valueOf, Double.valueOf(d9 != null ? d9.doubleValue() : 0.0d));
            default:
                Integer num = ((C5949O0) obj2).f23543i;
                Integer valueOf2 = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = ((C5949O0) obj).f23543i;
                return AbstractC12295c.m19535l(valueOf2, Integer.valueOf(num2 != null ? num2.intValue() : 0));
        }
    }
}
