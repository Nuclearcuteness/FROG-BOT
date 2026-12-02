package p057G4;

import java.util.Comparator;
import java.util.Locale;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: G4.C */
/* loaded from: classes3.dex */
public final class C1245C implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = ((C1285n) obj).f4404a;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String lowerCase2 = ((C1285n) obj2).f4404a.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
        return AbstractC12295c.m19535l(lowerCase, lowerCase2);
    }
}
