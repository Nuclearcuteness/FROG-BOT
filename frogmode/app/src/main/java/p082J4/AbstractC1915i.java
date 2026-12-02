package p082J4;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p005A4.C0153a;
import p012B3.C0331a;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p380r4.C10780g;

/* renamed from: J4.i */
/* loaded from: classes3.dex */
public abstract class AbstractC1915i {

    /* renamed from: a */
    public static final Object f6930a = new Object();

    /* renamed from: a */
    public static boolean m3956a(Context context, int i8, int i9, String str) {
        AbstractC5444k.m9028h(context, "context");
        if (i8 <= 0 || i9 <= 0) {
            return true;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("anilili_episode_alerts", 0);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String str2 = i8 + ":" + i9;
        synchronized (f6930a) {
            Map m3957b = m3957b(sharedPreferences.getString("announced", null));
            if (m3957b.containsKey(str2)) {
                C3057n0.m5402f(C3057n0.f11008a, "episode_alert", "duplicate.skipped", AbstractC1125G.m2226e0(new C0911j("mediaId", Integer.valueOf(i8)), new C0911j("episode", Integer.valueOf(i9)), new C0911j("source", str)), 8);
                return false;
            }
            sharedPreferences.edit().putString("announced", AbstractC1147p.m2306R0(m3960e(currentTimeMillis, AbstractC1125G.m2230i0(m3957b, new C0911j(str2, Long.valueOf(currentTimeMillis)))).entrySet(), ",", null, null, 0, null, new C0153a(27), 30)).commit();
            return true;
        }
    }

    /* renamed from: b */
    public static Map m3957b(String str) {
        if (str == null) {
            str = "";
        }
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = m12369r1.iterator();
        while (it.hasNext()) {
            List m12369r12 = AbstractC7049p.m12369r1((String) it.next(), new char[]{'='}, 0, 6);
            C0911j c0911j = null;
            if (m12369r12.size() != 2) {
                m12369r12 = null;
            }
            if (m12369r12 != null) {
                String str2 = (String) m12369r12.get(0);
                Long m12395M0 = AbstractC7056w.m12395M0((String) m12369r12.get(1));
                if (m12395M0 != null) {
                    c0911j = new C0911j(str2, Long.valueOf(m12395M0.longValue()));
                }
            }
            if (c0911j != null) {
                arrayList.add(c0911j);
            }
        }
        return AbstractC1125G.m2232k0(arrayList);
    }

    /* renamed from: c */
    public static int m3958c(int i8, int i9) {
        return (i8 * 31) + i9;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:19|20))(2:21|(1:29)(3:25|26|(1:28)))|11|12|(1:17)(2:14|15)))|33|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0028, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        r7 = p174U3.AbstractC4759u.m7903z(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3959d(Context context, String str, AbstractC3097c abstractC3097c) {
        C1916j c1916j;
        int i8;
        Object m7903z;
        if (abstractC3097c instanceof C1916j) {
            c1916j = (C1916j) abstractC3097c;
            int i9 = c1916j.f6932q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1916j.f6932q = i9 - Integer.MIN_VALUE;
                Object obj = c1916j.f6931p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1916j.f6932q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (str == null || AbstractC7049p.m12354c1(str)) {
                        return null;
                    }
                    C10780g c10780g = new C10780g(context);
                    c10780g.f45883c = str;
                    c10780g.m17338b(256, 256);
                    c10780g.f45893m = Boolean.FALSE;
                    C1917k c1917k = new C1917k(context, c10780g.m17337a(), null);
                    c1916j.f6932q = 1;
                    obj = AbstractC7635F.m13218J(8000L, c1917k, c1916j);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (Bitmap) obj;
                if (m7903z instanceof C0913l) {
                    return m7903z;
                }
                return null;
            }
        }
        c1916j = new C1916j(abstractC3097c);
        Object obj2 = c1916j.f6931p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1916j.f6932q;
        if (i8 != 0) {
        }
        m7903z = (Bitmap) obj2;
        if (m7903z instanceof C0913l) {
        }
    }

    /* renamed from: e */
    public static LinkedHashMap m3960e(long j8, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (j8 - ((Number) entry.getValue()).longValue() < 1814400) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List<Map.Entry> m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(linkedHashMap.entrySet(), new C0331a(7)), 500);
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2326l1, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
        for (Map.Entry entry2 : m2326l1) {
            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
        }
        return linkedHashMap2;
    }
}
