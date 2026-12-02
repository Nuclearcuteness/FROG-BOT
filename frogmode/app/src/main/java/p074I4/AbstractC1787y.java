package p074I4;

import android.content.SharedPreferences;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import p005A4.C0153a;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p423w7.C11862s;

/* renamed from: I4.y */
/* loaded from: classes3.dex */
public abstract class AbstractC1787y {

    /* renamed from: a */
    public static final C11862s f6359a = AbstractC10102f.m16041H(new C0153a(26));

    /* renamed from: b */
    public static SharedPreferences f6360b;

    /* renamed from: c */
    public static final C9528m0 f6361c;

    /* renamed from: d */
    public static final C9497U f6362d;

    /* renamed from: e */
    public static final C9528m0 f6363e;

    /* renamed from: f */
    public static final C9497U f6364f;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f6361c = m15748b;
        f6362d = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(C1119A.f3913m);
        f6363e = m15748b2;
        f6364f = new C9497U(m15748b2);
    }

    /* renamed from: a */
    public static void m3859a() {
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = f6361c;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
        SharedPreferences sharedPreferences = f6360b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("taste_ratings").apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [E6.l] */
    /* renamed from: b */
    public static List m3860b(String str, KSerializer kSerializer) {
        List list;
        SharedPreferences sharedPreferences = f6360b;
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        String string = sharedPreferences.getString(str, null);
        if (string != null) {
            try {
                list = (List) f6359a.m19038b(string, AbstractC10108l.m16108K(kSerializer));
            } catch (Throwable th) {
                list = AbstractC4759u.m7903z(th);
            }
            r1 = list instanceof C0913l ? null : list;
        }
        return r1 == null ? C1157z.f3959m : r1;
    }

    /* renamed from: c */
    public static void m3861c(SharedPreferences sharedPreferences) {
        AbstractC5444k.m9028h(sharedPreferences, "libraryPrefs");
        f6360b = sharedPreferences;
        List<C1786x> m3860b = m3860b("taste_ratings", C1786x.Companion.serializer());
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m3860b, 10));
        for (C1786x c1786x : m3860b) {
            arrayList.add(new C1763a(c1786x.f6355a, c1786x.f6356b, c1786x.f6357c, c1786x.f6358d * 1000));
        }
        C9528m0 c9528m0 = f6361c;
        c9528m0.getClass();
        c9528m0.m15773k(null, arrayList);
        List<C1783u> m3860b2 = m3860b("taste_dice", C1783u.Companion.serializer());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1783u c1783u : m3860b2) {
            linkedHashMap.put(Integer.valueOf(c1783u.f6353a), Double.valueOf(c1783u.f6354b));
        }
        C9528m0 c9528m02 = f6363e;
        c9528m02.getClass();
        c9528m02.m15773k(null, linkedHashMap);
    }

    /* renamed from: d */
    public static void m3862d(String str, ArrayList arrayList, KSerializer kSerializer) {
        SharedPreferences sharedPreferences = f6360b;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putString(str, f6359a.m19039c(AbstractC10108l.m16108K(kSerializer), arrayList)).apply();
    }

    /* renamed from: e */
    public static void m3863e(ArrayList arrayList) {
        String obj;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            C1763a c1763a = null;
            if (i9 >= size) {
                break;
            }
            Object obj2 = arrayList.get(i9);
            i9++;
            MediaListEntry mediaListEntry = (MediaListEntry) obj2;
            Media media = mediaListEntry.getMedia();
            if (media != null) {
                int id = media.getId();
                String status = mediaListEntry.getStatus();
                if (status != null && (obj = AbstractC7049p.m12333E1(status).toString()) != null) {
                    String upperCase = obj.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    String str = upperCase.length() > 0 ? upperCase : null;
                    if (str != null) {
                        c1763a = new C1763a(id, str, mediaListEntry.getScore(), 1000 * mediaListEntry.getUpdatedAt());
                    }
                }
            }
            if (c1763a != null) {
                arrayList2.add(c1763a);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            if (hashSet.add(Integer.valueOf(((C1763a) obj3).f6291a))) {
                arrayList3.add(obj3);
            }
        }
        C9528m0 c9528m0 = f6361c;
        c9528m0.getClass();
        c9528m0.m15773k(null, arrayList3);
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
        int size3 = arrayList3.size();
        while (i8 < size3) {
            Object obj4 = arrayList3.get(i8);
            i8++;
            C1763a c1763a2 = (C1763a) obj4;
            arrayList4.add(new C1786x(c1763a2.f6291a, c1763a2.f6292b, c1763a2.f6293c, c1763a2.f6294d / 1000));
        }
        m3862d("taste_ratings", arrayList4, C1786x.Companion.serializer());
    }

    /* renamed from: f */
    public static void m3864f(int i8, boolean z8) {
        if (f6360b == null) {
            return;
        }
        C9528m0 c9528m0 = f6363e;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) c9528m0.getValue());
        linkedHashMap.remove(Integer.valueOf(i8));
        linkedHashMap.put(Integer.valueOf(i8), Double.valueOf(z8 ? 0.3d : -0.1d));
        while (linkedHashMap.size() > 300) {
            Set keySet = linkedHashMap.keySet();
            AbstractC5444k.m9027g(keySet, "<get-keys>(...)");
            linkedHashMap.remove(AbstractC1147p.m2298J0(keySet));
        }
        c9528m0.getClass();
        c9528m0.m15773k(null, linkedHashMap);
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            Double d8 = (Double) entry.getValue();
            AbstractC5444k.m9025e(num);
            int intValue = num.intValue();
            AbstractC5444k.m9025e(d8);
            arrayList.add(new C1783u(d8.doubleValue(), intValue));
        }
        m3862d("taste_dice", arrayList, C1783u.Companion.serializer());
    }
}
