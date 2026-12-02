package p437y4;

import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p012B3.C0331a;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p125O4.C3284I1;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p273f5.C7290q;
import p300i5.C8097f6;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p414v7.C11563G;
import p414v7.C11589d0;
import p420w4.C11826u;
import p423w7.C11862s;

/* renamed from: y4.J1 */
/* loaded from: classes3.dex */
public final class C12144J1 {

    /* renamed from: e */
    public static volatile SharedPreferences f51230e;

    /* renamed from: a */
    public static final C12144J1 f51226a = new C12144J1();

    /* renamed from: b */
    public static final C11862s f51227b = AbstractC10102f.m16041H(new C11826u(19));

    /* renamed from: c */
    public static final C11563G f51228c = AbstractC10108l.m16109L(C11589d0.f49223a, C12132F1.Companion.serializer());

    /* renamed from: d */
    public static final ConcurrentHashMap f51229d = new ConcurrentHashMap();

    /* renamed from: f */
    public static volatile C7290q f51231f = new C7290q(0, C12251v1.f51762a, C12251v1.class, "current", "current()Ljava/lang/String;", 0, 17);

    /* renamed from: a */
    public static C12132F1 m19368a(C8097f6 c8097f6, Object obj, Object obj2) {
        return (C12132F1) c8097f6.mo3i(obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m19369b(MiruroApp miruroApp) {
        Object m7903z;
        Map map;
        String string;
        if (f51230e != null) {
            return;
        }
        SharedPreferences sharedPreferences = miruroApp.getApplicationContext().getSharedPreferences("provider_speed", 0);
        try {
            string = sharedPreferences.getString("stats_v2", null);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (string != null) {
            m7903z = (Map) f51227b.m19038b(string, f51228c);
            if (m7903z == null) {
            }
            map = (Map) (m7903z instanceof C0913l ? null : m7903z);
            if (map != null) {
                f51229d.putAll(map);
            }
            f51230e = sharedPreferences;
        }
        String string2 = sharedPreferences.getString("stats_v1", null);
        m7903z = string2 != null ? AbstractC1125G.m2225d0(new C0911j("*", new C12132F1(System.currentTimeMillis(), (Map) f51227b.m19038b(string2, AbstractC10108l.m16109L(C11589d0.f49223a, C12141I1.Companion.serializer()))))) : null;
        map = (Map) (m7903z instanceof C0913l ? null : m7903z);
        if (map != null) {
        }
        f51230e = sharedPreferences;
    }

    /* renamed from: c */
    public static C12141I1 m19370c(String str) {
        C12263z1 c12263z1 = C12263z1.f51811a;
        return C12263z1.f51820j.contains(str) ? new C12141I1(6000.0d, 0.7d, 0) : C12263z1.f51824n.contains(str) ? new C12141I1(1200.0d, 0.85d, 0) : new C12141I1(3500.0d, 0.75d, 0);
    }

    /* renamed from: d */
    public static List m19371d(ArrayList arrayList) {
        return AbstractC1147p.m2324j1(arrayList, new C12246u(1, new C0331a(24)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static void m19372e(long j8, String str, boolean z8) {
        AbstractC5444k.m9028h(str, "provider");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (!z8 || j8 >= 25) {
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = AbstractC1130L.m2244W(f51231f.mo15a(), "*").iterator();
            while (it.hasNext()) {
                long j9 = j8;
                ConcurrentMap$EL.compute(f51229d, (String) it.next(), new C3284I1(new C8097f6(lowerCase, z8, j9, currentTimeMillis), 1));
                j8 = j9;
            }
            ConcurrentHashMap concurrentHashMap = f51229d;
            Set keySet = concurrentHashMap.keySet();
            AbstractC5444k.m9027g(keySet, "<get-keys>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : keySet) {
                if (!AbstractC5444k.m9023c((String) obj, "*")) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 12) {
                Iterator it2 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C0331a(23)), arrayList.size() - 12).iterator();
                while (it2.hasNext()) {
                    concurrentHashMap.remove((String) it2.next());
                }
            }
            SharedPreferences sharedPreferences = f51230e;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().putString("stats_v2", f51227b.m19039c(f51228c, new HashMap(f51229d))).remove("stats_v1").apply();
        }
    }

    /* renamed from: f */
    public static double m19373f(String str) {
        C12141I1 m19370c;
        Map map;
        Map map2;
        AbstractC5444k.m9028h(str, "provider");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        ConcurrentHashMap concurrentHashMap = f51229d;
        C12132F1 c12132f1 = (C12132F1) concurrentHashMap.get("*");
        if (c12132f1 == null || (map2 = c12132f1.f51185a) == null || (m19370c = (C12141I1) map2.get(lowerCase)) == null) {
            m19370c = m19370c(lowerCase);
        }
        double d8 = ((1.0d - m19370c.f51214b) * 6000.0d) + m19370c.f51213a;
        Object mo15a = f51231f.mo15a();
        C12141I1 c12141i1 = null;
        if (((String) mo15a).equals("*")) {
            mo15a = null;
        }
        String str2 = (String) mo15a;
        if (str2 != null) {
            C12132F1 c12132f12 = (C12132F1) concurrentHashMap.get(str2);
            if (c12132f12 != null && (map = c12132f12.f51185a) != null) {
                c12141i1 = (C12141I1) map.get(lowerCase);
            }
            if (c12141i1 != null) {
                double d9 = c12141i1.f51215c / 4.0d;
                if (d9 > 1.0d) {
                    d9 = 1.0d;
                }
                return ((1 - d9) * d8) + ((((1.0d - c12141i1.f51214b) * 6000.0d) + c12141i1.f51213a) * d9);
            }
        }
        return d8;
    }
}
