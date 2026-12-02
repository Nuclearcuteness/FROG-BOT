package p070I0;

import android.R;
import java.util.LinkedHashMap;
import p121O0.AbstractC3222j;
import p121O0.C3213a;
import p121O0.C3228p;
import p121O0.C3235w;
import p401u1.C11209d;
import p401u1.C11212g;

/* renamed from: I0.E */
/* loaded from: classes.dex */
public abstract class AbstractC1536E {
    /* renamed from: a */
    public static final void m3276a(C11212g c11212g, C3228p c3228p) {
        if (AbstractC1577W.m3483i(c3228p)) {
            C3235w c3235w = AbstractC3222j.f11618w;
            LinkedHashMap linkedHashMap = c3228p.f11631d.f11622m;
            Object obj = linkedHashMap.get(c3235w);
            if (obj == null) {
                obj = null;
            }
            C3213a c3213a = (C3213a) obj;
            if (c3213a != null) {
                c11212g.m18430b(new C11209d(null, R.id.accessibilityActionPageUp, c3213a.f11578a, null));
            }
            Object obj2 = linkedHashMap.get(AbstractC3222j.f11620y);
            if (obj2 == null) {
                obj2 = null;
            }
            C3213a c3213a2 = (C3213a) obj2;
            if (c3213a2 != null) {
                c11212g.m18430b(new C11209d(null, R.id.accessibilityActionPageDown, c3213a2.f11578a, null));
            }
            Object obj3 = linkedHashMap.get(AbstractC3222j.f11619x);
            if (obj3 == null) {
                obj3 = null;
            }
            C3213a c3213a3 = (C3213a) obj3;
            if (c3213a3 != null) {
                c11212g.m18430b(new C11209d(null, R.id.accessibilityActionPageLeft, c3213a3.f11578a, null));
            }
            Object obj4 = linkedHashMap.get(AbstractC3222j.f11621z);
            if (obj4 == null) {
                obj4 = null;
            }
            C3213a c3213a4 = (C3213a) obj4;
            if (c3213a4 != null) {
                c11212g.m18430b(new C11209d(null, R.id.accessibilityActionPageRight, c3213a4.f11578a, null));
            }
        }
    }
}
