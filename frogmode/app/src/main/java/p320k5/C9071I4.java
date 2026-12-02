package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p059G6.C1325c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p193W4.C5274J;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p273f5.C7200F0;
import p277g0.C7365r;
import p277g0.C7368u;
import p304j$.time.LocalDate;
import p349o.AbstractC10303E;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: k5.I4 */
/* loaded from: classes3.dex */
public final class C9071I4 {

    /* renamed from: a */
    public final EnumC9062H4 f37993a;

    /* renamed from: b */
    public final C7200F0 f37994b;

    /* renamed from: c */
    public final SharedPreferences f37995c;

    /* renamed from: d */
    public final C5274J f37996d;

    /* renamed from: e */
    public final C7365r f37997e;

    /* renamed from: f */
    public final C7368u f37998f;

    /* renamed from: g */
    public final C7368u f37999g;

    /* renamed from: h */
    public final C7365r f38000h;

    /* renamed from: i */
    public final C7365r f38001i;

    /* renamed from: j */
    public final C7368u f38002j;

    /* renamed from: k */
    public final C5136g0 f38003k;

    /* renamed from: l */
    public final C7365r f38004l;

    /* renamed from: m */
    public final C5136g0 f38005m;

    /* renamed from: n */
    public LinkedHashMap f38006n;

    /* renamed from: o */
    public final C7368u f38007o;

    /* renamed from: p */
    public final C5130d0 f38008p;

    public C9071I4(Context context, EnumC9062H4 enumC9062H4, C7200F0 c7200f0) {
        Integer m12394L0;
        Integer m12394L02;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        this.f37993a = enumC9062H4;
        this.f37994b = c7200f0;
        SharedPreferences m15187r = AbstractC9053G4.m15187r(context, enumC9062H4);
        this.f37995c = m15187r;
        this.f37996d = enumC9062H4 == EnumC9062H4.f37938s ? new C5274J(context) : null;
        this.f37997e = new C7365r();
        this.f37998f = new C7368u();
        this.f37999g = new C7368u();
        this.f38000h = new C7365r();
        this.f38001i = new C7365r();
        this.f38002j = new C7368u();
        Boolean valueOf = Boolean.valueOf(m15187r.getBoolean("library_alphabetical", false));
        C5112U c5112u = C5112U.f20651r;
        this.f38003k = AbstractC5157r.m8564S(valueOf, c5112u);
        this.f38004l = new C7365r();
        this.f38005m = AbstractC5157r.m8564S(C1120B.f3914m, c5112u);
        C11862s c11862s = AbstractC9220Z1.f38865a;
        List m15382a = AbstractC9220Z1.m15382a(m15187r.getString("items", null));
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15382a, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0 < 16 ? 16 : m2224c0);
        for (Object obj : m15382a) {
            linkedHashMap.put(Integer.valueOf(((C9132P2) obj).f38350a), obj);
        }
        this.f38006n = linkedHashMap;
        this.f38007o = new C7368u();
        this.f38008p = AbstractC5157r.m8562Q(this.f37995c.getInt("spins", 0));
        AbstractC1154w.m2361v0(this.f37997e, m15202a(this, "saved"));
        AbstractC1154w.m2361v0(this.f38000h, m15202a(this, "finished"));
        this.f38005m.setValue(AbstractC1147p.m2337w1(m15202a(this, "read")));
        C7365r c7365r = this.f38001i;
        String string = this.f37995c.getString("recent", "");
        List m12369r1 = AbstractC7049p.m12369r1(string == null ? "" : string, new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m12369r1) {
            if (!AbstractC7049p.m12354c1((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        AbstractC1154w.m2361v0(c7365r, arrayList);
        String string2 = this.f37995c.getString("offline", "");
        Iterator it = AbstractC7049p.m12369r1(string2 == null ? "" : string2, new char[]{','}, 0, 6).iterator();
        while (it.hasNext()) {
            List m12369r12 = AbstractC7049p.m12369r1((String) it.next(), new char[]{':'}, 0, 6);
            if (m12369r12.size() == 2) {
                C7365r c7365r2 = this.f38004l;
                Integer m12394L03 = AbstractC7056w.m12394L0((String) m12369r12.get(0));
                if (m12394L03 != null) {
                    int intValue = m12394L03.intValue();
                    Integer m12394L04 = AbstractC7056w.m12394L0((String) m12369r12.get(1));
                    if (m12394L04 != null) {
                        c7365r2.add(new C9399r6(intValue, m12394L04.intValue()));
                    }
                }
            }
        }
        String string3 = this.f37995c.getString("activity", "");
        Iterator it2 = AbstractC7049p.m12369r1(string3 == null ? "" : string3, new char[]{','}, 0, 6).iterator();
        while (it2.hasNext()) {
            List m12369r13 = AbstractC7049p.m12369r1((String) it2.next(), new char[]{':'}, 0, 6);
            if (m12369r13.size() == 2) {
                C7368u c7368u = this.f38007o;
                Long m12395M0 = AbstractC7056w.m12395M0((String) m12369r13.get(0));
                if (m12395M0 != null && (m12394L02 = AbstractC7056w.m12394L0((String) m12369r13.get(1))) != null) {
                    c7368u.put(m12395M0, m12394L02);
                }
            }
        }
        String string4 = this.f37995c.getString("progress", "");
        Iterator it3 = AbstractC7049p.m12369r1(string4 != null ? string4 : "", new char[]{';'}, 0, 6).iterator();
        while (it3.hasNext()) {
            List m12369r14 = AbstractC7049p.m12369r1((String) it3.next(), new char[]{':'}, 0, 6);
            if (m12369r14.size() == 4 && (m12394L0 = AbstractC7056w.m12394L0((String) m12369r14.get(0))) != null) {
                C7368u c7368u2 = this.f37998f;
                Integer m12394L05 = AbstractC7056w.m12394L0((String) m12369r14.get(1));
                int intValue2 = m12394L05 != null ? m12394L05.intValue() : 1;
                Float m12382x0 = AbstractC7055v.m12382x0((String) m12369r14.get(2));
                float floatValue = m12382x0 != null ? m12382x0.floatValue() : 0.0f;
                Long m12395M02 = AbstractC7056w.m12395M0((String) m12369r14.get(3));
                c7368u2.put(m12394L0, new C9295g7(floatValue, intValue2, m12395M02 != null ? m12395M02.longValue() : 0L));
            }
        }
    }

    /* renamed from: a */
    public static final ArrayList m15202a(C9071I4 c9071i4, String str) {
        String string = c9071i4.f37995c.getString(str, "");
        List m12369r1 = AbstractC7049p.m12369r1(string != null ? string : "", new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = m12369r1.iterator();
        while (it.hasNext()) {
            Integer m12394L0 = AbstractC7056w.m12394L0((String) it.next());
            if (m12394L0 != null) {
                arrayList.add(m12394L0);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final void m15203b(String str, String str2) {
        AbstractC5444k.m9028h(str, "q");
        String m12389G0 = AbstractC7056w.m12389G0(AbstractC7049p.m12333E1(str).toString(), '\n', ' ');
        if (AbstractC7049p.m12354c1(m12389G0)) {
            return;
        }
        List m7871M = AbstractC4759u.m7871M(m12389G0);
        List m15211j = m15211j(str2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m15211j) {
            if (!AbstractC7056w.m12384B0((String) obj, m12389G0, true)) {
                arrayList.add(obj);
            }
        }
        m15217p(str2, AbstractC1147p.m2326l1(AbstractC1147p.m2317c1(m7871M, arrayList), 8));
    }

    /* renamed from: c */
    public final void m15204c() {
        long epochDay = LocalDate.now().toEpochDay();
        Long valueOf = Long.valueOf(epochDay);
        Long valueOf2 = Long.valueOf(epochDay);
        C7368u c7368u = this.f38007o;
        Integer num = (Integer) c7368u.get(valueOf2);
        c7368u.put(valueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        m15205d();
    }

    /* renamed from: d */
    public final void m15205d() {
        C7368u c7368u = this.f37998f;
        ArrayList m2317c1 = AbstractC1147p.m2317c1(this.f37997e, c7368u.f30206o);
        C7365r c7365r = this.f38004l;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c7365r, 10));
        ListIterator listIterator = c7365r.listIterator();
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            if (!c1325c.hasNext()) {
                break;
            } else {
                arrayList.add(Integer.valueOf(((C9399r6) c1325c.next()).f39667a));
            }
        }
        List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(m2317c1, arrayList), this.f38000h));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = m2295G0.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            C9132P2 c9132p2 = (C9132P2) this.f37994b.mo350c(Integer.valueOf(intValue));
            if (c9132p2 == null) {
                c9132p2 = (C9132P2) this.f38006n.get(Integer.valueOf(intValue));
            }
            if (c9132p2 != null) {
                arrayList2.add(c9132p2);
            }
        }
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size = arrayList2.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList2.get(i8);
            i8++;
            linkedHashMap.put(Integer.valueOf(((C9132P2) obj).f38350a), obj);
        }
        boolean equals = linkedHashMap.equals(this.f38006n);
        SharedPreferences sharedPreferences = this.f37995c;
        if (!equals) {
            this.f38006n = linkedHashMap;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            C11862s c11862s = AbstractC9220Z1.f38865a;
            edit.putString("items", AbstractC9220Z1.m15383b(linkedHashMap.values())).apply();
        }
        sharedPreferences.edit().putString("saved", AbstractC1147p.m2306R0(this.f37997e, ",", null, null, 0, null, null, 62)).putString("finished", AbstractC1147p.m2306R0(this.f38000h, ",", null, null, 0, null, null, 62)).putString("recent", AbstractC1147p.m2306R0(this.f38001i, "\n", null, null, 0, null, null, 62)).putString("offline", AbstractC1147p.m2306R0(this.f38004l, ",", null, null, 0, null, new C9124O3(6), 30)).putString("activity", AbstractC1147p.m2306R0(this.f38007o.f30205n, ",", null, null, 0, null, new C9124O3(7), 30)).putString("progress", AbstractC1147p.m2306R0(c7368u.f30205n, ";", null, null, 0, null, new C9124O3(8), 30)).apply();
    }

    /* renamed from: e */
    public final C7365r m15206e() {
        return this.f38004l;
    }

    /* renamed from: f */
    public final C7368u m15207f() {
        return this.f37998f;
    }

    /* renamed from: g */
    public final boolean m15208g(int i8) {
        return this.f37997e.contains(Integer.valueOf(i8));
    }

    /* renamed from: h */
    public final void m15209h(Collection collection) {
        m15210i(AbstractC1130L.m2242U((Set) this.f38005m.getValue(), collection));
    }

    /* renamed from: i */
    public final void m15210i(Set set) {
        C5136g0 c5136g0 = this.f38005m;
        if (set.equals((Set) c5136g0.getValue())) {
            return;
        }
        c5136g0.setValue(set);
        this.f37995c.edit().putString("read", AbstractC1147p.m2306R0(set, ",", null, null, 0, null, null, 62)).apply();
    }

    /* renamed from: j */
    public final List m15211j(String str) {
        if (str == null) {
            return this.f38001i;
        }
        List list = (List) this.f38002j.get(str);
        if (list == null) {
            String string = this.f37995c.getString("search_".concat(str), null);
            if (string == null) {
                string = "";
            }
            List m12359h1 = AbstractC7049p.m12359h1(string);
            list = new ArrayList();
            for (Object obj : m12359h1) {
                if (!AbstractC7049p.m12354c1((String) obj)) {
                    list.add(obj);
                }
            }
        }
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        if (r13 >= 0.95f) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        if (r1.contains(java.lang.Integer.valueOf(r4)) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        r1.add(0, java.lang.Integer.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        if (r13 >= 0.95f) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        if (r13 >= 0.95f) goto L37;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m15212k(C9132P2 c9132p2, int i8, float f8, boolean z8) {
        AbstractC5444k.m9028h(c9132p2, "item");
        EnumC9062H4 enumC9062H4 = EnumC9062H4.f37940u;
        C7368u c7368u = this.f37998f;
        int i9 = c9132p2.f38350a;
        EnumC9062H4 enumC9062H42 = this.f37993a;
        if (enumC9062H42 == enumC9062H4) {
            C9295g7 c9295g7 = (C9295g7) c7368u.get(Integer.valueOf(i9));
            if (c9295g7 != null && c9295g7.f39193b >= 0.95f) {
                if (!this.f37995c.contains("tv_watched_" + i9)) {
                    m15213l(i9, c9295g7.f39192a, true);
                }
            }
            if (f8 >= 0.95f) {
                m15213l(i9, i8, true);
            }
        }
        c7368u.put(Integer.valueOf(i9), new C9295g7(AbstractC3487a.m6300D(f8, 0.0f, 1.0f), i8, System.currentTimeMillis()));
        int ordinal = enumC9062H42.ordinal();
        C7365r c7365r = this.f38000h;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 6 && ordinal != 7) {
                            if (i8 >= c9132p2.f38357h) {
                            }
                        }
                    }
                    c7365r.remove(Integer.valueOf(i9));
                }
            }
            m15205d();
        }
        if (z8) {
        }
        c7365r.remove(Integer.valueOf(i9));
        m15205d();
    }

    /* renamed from: l */
    public final void m15213l(int i8, int i9, boolean z8) {
        Set m15216o = m15216o(i8);
        Integer valueOf = Integer.valueOf(i9);
        LinkedHashSet m2243V = z8 ? AbstractC1130L.m2243V(m15216o, valueOf) : AbstractC1130L.m2240S(m15216o, valueOf);
        Integer valueOf2 = Integer.valueOf(i8);
        C7368u c7368u = this.f37999g;
        if (AbstractC5444k.m9023c(c7368u.get(valueOf2), m2243V)) {
            return;
        }
        c7368u.put(Integer.valueOf(i8), m2243V);
        SharedPreferences.Editor edit = this.f37995c.edit();
        String m16467u = AbstractC10303E.m16467u(i8, "tv_watched_");
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2243V, 10));
        Iterator it = m2243V.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        edit.putStringSet(m16467u, AbstractC1147p.m2337w1(arrayList)).apply();
    }

    /* renamed from: m */
    public final int m15214m() {
        long epochDay = LocalDate.now().toEpochDay();
        int i8 = 0;
        while (true) {
            Integer num = (Integer) this.f38007o.get(Long.valueOf(epochDay));
            if ((num != null ? num.intValue() : 0) <= 0) {
                return i8;
            }
            i8++;
            epochDay--;
        }
    }

    /* renamed from: n */
    public final void m15215n(int i8) {
        Integer valueOf = Integer.valueOf(i8);
        C7365r c7365r = this.f37997e;
        if (!c7365r.remove(valueOf)) {
            c7365r.add(0, Integer.valueOf(i8));
        }
        m15205d();
    }

    /* renamed from: o */
    public final Set m15216o(int i8) {
        Set set = (Set) this.f37999g.get(Integer.valueOf(i8));
        if (set == null) {
            Integer num = null;
            Set<String> stringSet = this.f37995c.getStringSet("tv_watched_" + i8, null);
            if (stringSet != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = stringSet.iterator();
                while (it.hasNext()) {
                    Integer m12394L0 = AbstractC7056w.m12394L0((String) it.next());
                    if (m12394L0 != null) {
                        arrayList.add(m12394L0);
                    }
                }
                set = AbstractC1147p.m2337w1(arrayList);
            } else {
                set = null;
            }
            if (set == null) {
                C9295g7 c9295g7 = (C9295g7) this.f37998f.get(Integer.valueOf(i8));
                if (c9295g7 != null) {
                    if (c9295g7.f39193b < 0.95f) {
                        c9295g7 = null;
                    }
                    if (c9295g7 != null) {
                        num = Integer.valueOf(c9295g7.f39192a);
                    }
                }
                return num != null ? AbstractC12295c.m19518M(num) : C1120B.f3914m;
            }
        }
        return set;
    }

    /* renamed from: p */
    public final void m15217p(String str, List list) {
        if (str == null) {
            C7365r c7365r = this.f38001i;
            c7365r.clear();
            c7365r.addAll(list);
        } else {
            this.f38002j.put(str, list);
        }
        this.f37995c.edit().putString(str == null ? "recent" : "search_".concat(str), AbstractC1147p.m2306R0(list, "\n", null, null, 0, null, null, 62)).apply();
    }
}
