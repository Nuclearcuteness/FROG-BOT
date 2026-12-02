package p215Z0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p021C3.AbstractC0449a;
import p050F6.AbstractC1149r;
import p198X0.C5607a;
import p198X0.C5608b;
import p207Y0.C5713d;

/* renamed from: Z0.a */
/* loaded from: classes3.dex */
public final class C5785a {

    /* renamed from: a */
    public static final C5785a f22900a = new C5785a();

    /* renamed from: a */
    public final Object m9608a(C5608b c5608b) {
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c5608b, 10));
        Iterator it = c5608b.f22429m.iterator();
        while (it.hasNext()) {
            arrayList.add(((C5607a) it.next()).f22427a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return AbstractC0449a.m1110i(AbstractC0449a.m1107f((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    /* renamed from: b */
    public final void m9609b(C5713d c5713d, C5608b c5608b) {
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c5608b, 10));
        Iterator it = c5608b.f22429m.iterator();
        while (it.hasNext()) {
            arrayList.add(((C5607a) it.next()).f22427a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        c5713d.setTextLocales(AbstractC0449a.m1107f((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
