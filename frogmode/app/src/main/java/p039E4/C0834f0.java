package p039E4;

import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import p005A4.C0153a;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.C1119A;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p304j$.time.LocalDate;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p414v7.C11561E;
import p414v7.C11563G;
import p414v7.C11567K;
import p423w7.C11862s;

/* renamed from: E4.f0 */
/* loaded from: classes3.dex */
public final class C0834f0 {

    /* renamed from: a */
    public static final C0834f0 f2988a = new C0834f0();

    /* renamed from: b */
    public static final C11862s f2989b = AbstractC10102f.m16041H(new C0153a(12));

    /* renamed from: c */
    public static final C11563G f2990c = AbstractC10108l.m16109L(C11567K.f49184a, C11561E.f49173a);

    /* renamed from: d */
    public static SharedPreferences f2991d;

    /* renamed from: e */
    public static final C9528m0 f2992e;

    /* renamed from: f */
    public static final C9497U f2993f;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1119A.f3913m);
        f2992e = m15748b;
        f2993f = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static void m1887a(SharedPreferences sharedPreferences) {
        Object m7903z;
        AbstractC5444k.m9028h(sharedPreferences, "prefs");
        f2991d = sharedPreferences;
        try {
            String string = sharedPreferences.getString("watch_activity_days", null);
            m7903z = string != null ? (Map) f2989b.m19038b(string, f2990c) : null;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Object obj = (Map) m7903z;
        if (obj == null) {
            obj = C1119A.f3913m;
        }
        C9528m0 c9528m0 = f2992e;
        c9528m0.getClass();
        c9528m0.m15773k(null, obj);
    }

    /* renamed from: b */
    public static void m1888b(C0799B c0799b, double d8) {
        C0834f0 c0834f0 = f2988a;
        LocalDate now = LocalDate.now();
        synchronized (c0834f0) {
            try {
                AbstractC5444k.m9028h(now, "today");
                if (c0799b.f2864d == d8) {
                    if (!c0799b.f2871k.contains(Double.valueOf(d8))) {
                        long epochDay = now.toEpochDay();
                        C9528m0 c9528m0 = f2992e;
                        Map map = (Map) c9528m0.getValue();
                        Long valueOf = Long.valueOf(epochDay);
                        Integer num = (Integer) ((Map) c9528m0.getValue()).get(Long.valueOf(epochDay));
                        Map m2230i0 = AbstractC1125G.m2230i0(map, new C0911j(valueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1)));
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : m2230i0.entrySet()) {
                            if (((Number) entry.getKey()).longValue() > epochDay - 400) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        C9528m0 c9528m02 = f2992e;
                        c9528m02.getClass();
                        c9528m02.m15773k(null, linkedHashMap);
                        SharedPreferences sharedPreferences = f2991d;
                        if (sharedPreferences == null) {
                            AbstractC5444k.m9032l("prefs");
                            throw null;
                        }
                        sharedPreferences.edit().putString("watch_activity_days", f2989b.m19039c(f2990c, linkedHashMap)).apply();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
