package p095L;

import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p021C3.AbstractC0449a;
import p050F6.AbstractC1149r;
import p195W6.AbstractC5444k;
import p198X0.C5607a;
import p198X0.C5608b;

/* renamed from: L.D */
/* loaded from: classes3.dex */
public final class C2744D {

    /* renamed from: a */
    public static final C2744D f9742a = new C2744D();

    /* renamed from: a */
    public final void m4925a(EditorInfo editorInfo, C5608b c5608b) {
        if (AbstractC5444k.m9023c(c5608b, C5608b.f22428o)) {
            editorInfo.hintLocales = null;
            return;
        }
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c5608b, 10));
        Iterator it = c5608b.f22429m.iterator();
        while (it.hasNext()) {
            arrayList.add(((C5607a) it.next()).f22427a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        editorInfo.hintLocales = AbstractC0449a.m1107f((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
