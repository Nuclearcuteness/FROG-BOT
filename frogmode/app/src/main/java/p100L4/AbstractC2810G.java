package p100L4;

import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import java.util.ArrayList;
import java.util.List;
import p013B4.C0340b;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p266e7.AbstractC7056w;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p395t2.AbstractC10980c;
import p414v7.C11589d0;
import p423w7.C11862s;

/* renamed from: L4.G */
/* loaded from: classes.dex */
public abstract class AbstractC2810G {

    /* renamed from: a */
    public static final C11862s f9923a = AbstractC10102f.m16041H(new C0340b(11));

    /* renamed from: b */
    public static SharedPreferences f9924b;

    /* renamed from: c */
    public static final C9528m0 f9925c;

    /* renamed from: d */
    public static final C9497U f9926d;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f9925c = m15748b;
        f9926d = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static void m5122a(MiruroApp miruroApp) {
        Object m7903z;
        if (f9924b != null) {
            return;
        }
        SharedPreferences sharedPreferences = miruroApp.getApplicationContext().getSharedPreferences("anilili_settings_search_history", 0);
        f9924b = sharedPreferences;
        try {
            String string = sharedPreferences.getString("queries", null);
            m7903z = string != null ? (List) f9923a.m19038b(string, AbstractC10108l.m16108K(C11589d0.f49223a)) : null;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Object obj = (List) m7903z;
        if (obj == null) {
            obj = C1157z.f3959m;
        }
        C9528m0 c9528m0 = f9925c;
        c9528m0.getClass();
        c9528m0.m15773k(null, obj);
    }

    /* renamed from: b */
    public static void m5123b(List list) {
        SharedPreferences sharedPreferences = f9924b;
        if (sharedPreferences == null) {
            return;
        }
        try {
            sharedPreferences.edit().putString("queries", f9923a.m19039c(AbstractC10108l.m16108K(C11589d0.f49223a), list)).apply();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }

    /* renamed from: c */
    public static void m5124c(String str) {
        String m17932n = AbstractC10980c.m17932n(str, "query", str);
        if (m17932n.length() == 0) {
            return;
        }
        List m7871M = AbstractC4759u.m7871M(m17932n);
        C9528m0 c9528m0 = f9925c;
        Iterable iterable = (Iterable) c9528m0.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!AbstractC7056w.m12384B0((String) obj, m17932n, true)) {
                arrayList.add(obj);
            }
        }
        List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2317c1(m7871M, arrayList), 8);
        if (m2326l1.equals(c9528m0.getValue())) {
            return;
        }
        c9528m0.getClass();
        c9528m0.m15773k(null, m2326l1);
        m5123b(m2326l1);
    }
}
