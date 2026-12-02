package p079J1;

import android.util.Log;
import android.view.ViewGroup;
import p071I1.AbstractC1675M;
import p071I1.AbstractComponentCallbacksC1710u;
import p195W6.AbstractC5444k;

/* renamed from: J1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC1900d {

    /* renamed from: a */
    public static final C1899c f6856a = C1899c.f6855a;

    /* renamed from: a */
    public static C1899c m3934a(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        while (abstractComponentCallbacksC1710u != null) {
            if (abstractComponentCallbacksC1710u.f6048G != null && abstractComponentCallbacksC1710u.f6084w) {
                abstractComponentCallbacksC1710u.m3752l();
            }
            abstractComponentCallbacksC1710u = abstractComponentCallbacksC1710u.f6050I;
        }
        return f6856a;
    }

    /* renamed from: b */
    public static void m3935b(C1897a c1897a) {
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(c1897a.f6850m.getClass().getName()), c1897a);
        }
    }

    /* renamed from: c */
    public static final void m3936c(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, String str) {
        AbstractC5444k.m9028h(str, "previousFragmentId");
        m3935b(new C1897a(abstractComponentCallbacksC1710u, "Attempting to reuse fragment " + abstractComponentCallbacksC1710u + " with previous ID " + str));
        m3934a(abstractComponentCallbacksC1710u).getClass();
    }

    /* renamed from: d */
    public static final void m3937d(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, ViewGroup viewGroup) {
        m3935b(new C1897a(abstractComponentCallbacksC1710u, "Attempting to use <fragment> tag to add fragment " + abstractComponentCallbacksC1710u + " to container " + viewGroup));
        m3934a(abstractComponentCallbacksC1710u).getClass();
    }
}
