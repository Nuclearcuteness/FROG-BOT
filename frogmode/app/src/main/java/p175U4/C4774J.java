package p175U4;

import java.util.Comparator;
import java.util.Locale;
import p008B.AbstractC0203L;
import p125O4.C3366c2;
import p442z0.AbstractC12295c;

/* renamed from: U4.J */
/* loaded from: classes3.dex */
public final class C4774J implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f18912m;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f18912m) {
            case 0:
                String str = ((C3366c2) obj).f12135b;
                Locale locale = Locale.US;
                return AbstractC12295c.m19535l(AbstractC0203L.m516q(locale, "US", str, locale, "toLowerCase(...)"), AbstractC0203L.m516q(locale, "US", ((C3366c2) obj2).f12135b, locale, "toLowerCase(...)"));
            case 1:
                return AbstractC12295c.m19535l(Long.valueOf(((C3366c2) obj2).m6015c()), Long.valueOf(((C3366c2) obj).m6015c()));
            default:
                return AbstractC12295c.m19535l(Integer.valueOf(((C3366c2) obj2).m6014b()), Integer.valueOf(((C3366c2) obj).m6014b()));
        }
    }
}
