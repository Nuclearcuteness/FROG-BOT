package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p395t2.AbstractC10980c;

/* renamed from: W4.f2 */
/* loaded from: classes3.dex */
public abstract class AbstractC5347f2 {

    /* renamed from: a */
    public static SharedPreferences f21702a;

    /* renamed from: b */
    public static final C9528m0 f21703b;

    /* renamed from: c */
    public static final C9497U f21704c;

    /* renamed from: d */
    public static final C9528m0 f21705d;

    /* renamed from: e */
    public static final C9497U f21706e;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f21703b = m15748b;
        f21704c = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(Boolean.FALSE);
        f21705d = m15748b2;
        f21706e = new C9497U(m15748b2);
    }

    /* renamed from: a */
    public static C9497U m8832a() {
        return f21706e;
    }

    /* renamed from: b */
    public static C9497U m8833b() {
        return f21704c;
    }

    /* renamed from: c */
    public static void m8834c(Context context) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        if (f21702a != null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("frog_manga_search_history", 0);
        f21702a = sharedPreferences;
        Boolean valueOf = Boolean.valueOf(sharedPreferences.getBoolean("header_collapsed", false));
        C9528m0 c9528m0 = f21705d;
        c9528m0.getClass();
        c9528m0.m15773k(null, valueOf);
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("queries", "[]"));
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                String optString = jSONArray.optString(it.mo2221a());
                if (AbstractC7049p.m12354c1(optString)) {
                    optString = null;
                }
                if (optString != null) {
                    arrayList.add(optString);
                }
            }
            m7903z = AbstractC1147p.m2326l1(arrayList, 12);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C1157z c1157z = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
            m7903z = c1157z;
        }
        C9528m0 c9528m02 = f21703b;
        c9528m02.getClass();
        c9528m02.m15773k(null, m7903z);
    }

    /* renamed from: d */
    public static void m8835d(String str) {
        String m17932n = AbstractC10980c.m17932n(str, "query", str);
        if (m17932n.length() == 0) {
            return;
        }
        List m7871M = AbstractC4759u.m7871M(m17932n);
        Iterable iterable = (Iterable) f21703b.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!AbstractC7056w.m12384B0((String) obj, m17932n, true)) {
                arrayList.add(obj);
            }
        }
        m8837f(AbstractC1147p.m2326l1(AbstractC1147p.m2317c1(m7871M, arrayList), 12));
    }

    /* renamed from: e */
    public static void m8836e(String str) {
        AbstractC5444k.m9028h(str, "query");
        Iterable iterable = (Iterable) f21703b.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!AbstractC7056w.m12384B0((String) obj, str, true)) {
                arrayList.add(obj);
            }
        }
        m8837f(arrayList);
    }

    /* renamed from: f */
    public static void m8837f(List list) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        C9528m0 c9528m0 = f21703b;
        if (list.equals(c9528m0.getValue())) {
            return;
        }
        c9528m0.getClass();
        c9528m0.m15773k(null, list);
        SharedPreferences sharedPreferences = f21702a;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putString = edit.putString("queries", new JSONArray((Collection) list).toString())) == null) {
            return;
        }
        putString.apply();
    }
}
