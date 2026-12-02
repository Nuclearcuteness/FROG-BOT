package p436y3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: y3.p */
/* loaded from: classes3.dex */
public final class C12104p {

    /* renamed from: c */
    public static final C12104p f51059c = new C12104p(new Bundle(), null);

    /* renamed from: a */
    public final Bundle f51060a;

    /* renamed from: b */
    public List f51061b;

    public C12104p(Bundle bundle, ArrayList arrayList) {
        this.f51060a = bundle;
        this.f51061b = arrayList;
    }

    /* renamed from: b */
    public static C12104p m19329b(Bundle bundle) {
        if (bundle != null) {
            return new C12104p(bundle, null);
        }
        return null;
    }

    /* renamed from: a */
    public final void m19330a() {
        if (this.f51061b == null) {
            ArrayList<String> stringArrayList = this.f51060a.getStringArrayList("controlCategories");
            this.f51061b = stringArrayList;
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                this.f51061b = Collections.EMPTY_LIST;
            }
        }
    }

    /* renamed from: c */
    public final ArrayList m19331c() {
        m19330a();
        return new ArrayList(this.f51061b);
    }

    /* renamed from: d */
    public final boolean m19332d() {
        m19330a();
        return this.f51061b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12104p)) {
            return false;
        }
        C12104p c12104p = (C12104p) obj;
        m19330a();
        c12104p.m19330a();
        return this.f51061b.equals(c12104p.f51061b);
    }

    public final int hashCode() {
        m19330a();
        return this.f51061b.hashCode();
    }

    public final String toString() {
        return "MediaRouteSelector{ controlCategories=" + Arrays.toString(m19331c().toArray()) + " }";
    }
}
