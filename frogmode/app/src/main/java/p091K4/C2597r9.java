package p091K4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p041E6.C0911j;
import p041E6.C0917p;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p070I0.C1554K;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: K4.r9 */
/* loaded from: classes3.dex */
public final class C2597r9 {

    /* renamed from: a */
    public static final C2597r9 f9341a = new C2597r9();

    /* renamed from: a */
    public static C11849f m4834a(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        if (obj instanceof C11849f) {
            return (C11849f) obj;
        }
        return null;
    }

    /* renamed from: b */
    public static String m4835b(C11869z c11869z) {
        String m19048e;
        AbstractC11857n abstractC11857n = (AbstractC11857n) c11869z.get("embed");
        if (abstractC11857n instanceof C11869z) {
            AbstractC11841E m4843j = m4843j("url", (C11869z) abstractC11857n);
            if (m4843j != null) {
                m19048e = AbstractC11858o.m19048e(m4843j);
            }
            m19048e = null;
        } else {
            if (abstractC11857n instanceof AbstractC11841E) {
                m19048e = AbstractC11858o.m19048e((AbstractC11841E) abstractC11857n);
            }
            m19048e = null;
        }
        if (m19048e == null || AbstractC7049p.m12354c1(m19048e)) {
            return null;
        }
        return m19048e;
    }

    /* renamed from: c */
    public static Integer m4836c(String str, C11869z c11869z) {
        Double m4837d = m4837d(str, c11869z);
        if (m4837d != null) {
            return Integer.valueOf((int) m4837d.doubleValue());
        }
        return null;
    }

    /* renamed from: d */
    public static Double m4837d(String str, C11869z c11869z) {
        String m19048e;
        AbstractC11841E m4843j = m4843j(str, c11869z);
        if (m4843j == null || (m19048e = AbstractC11858o.m19048e(m4843j)) == null) {
            return null;
        }
        return AbstractC7055v.m12381w0(m19048e);
    }

    /* renamed from: e */
    public static String m4838e(double d8) {
        return d8 % 1.0d == 0.0d ? String.valueOf((long) d8) : String.valueOf(d8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c7  */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m4839f(AbstractC11847d abstractC11847d, String str) {
        ?? r22;
        String str2;
        C2555o9 c2555o9;
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(str, "text");
        AbstractC11857n m19040d = abstractC11847d.m19040d(str);
        C11869z c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        C1157z c1157z = C1157z.f3959m;
        if (c11869z != null) {
            Object obj = c11869z.get("streaming");
            C11869z c11869z2 = obj instanceof C11869z ? (C11869z) obj : null;
            if (c11869z2 != null) {
                C11849f m4834a = m4834a("providerOrder", c11869z);
                if (m4834a != null) {
                    r22 = new ArrayList();
                    for (AbstractC11857n abstractC11857n : m4834a.f50146m) {
                        AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                        String m19048e = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
                        if (m19048e != null) {
                            r22.add(m19048e);
                        }
                    }
                } else {
                    r22 = 0;
                }
                if (r22 != 0) {
                    c1157z = r22;
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : c11869z2.f50184m.entrySet()) {
                    String str3 = (String) entry.getKey();
                    AbstractC11857n abstractC11857n2 = (AbstractC11857n) entry.getValue();
                    C11869z c11869z3 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                    if (c11869z3 == null) {
                        c2555o9 = null;
                    } else {
                        AbstractC11841E m4843j = m4843j("label", c11869z3);
                        String m19048e2 = m4843j != null ? AbstractC11858o.m19048e(m4843j) : null;
                        if (m19048e2 != null) {
                            if (AbstractC7049p.m12354c1(m19048e2)) {
                                m19048e2 = null;
                            }
                            if (m19048e2 != null) {
                                str2 = m19048e2;
                                AbstractC11841E m4843j2 = m4843j("visible", c11869z3);
                                Boolean m19047d = m4843j2 == null ? AbstractC11858o.m19047d(m4843j2) : null;
                                boolean booleanValue = m19047d == null ? m19047d.booleanValue() : true;
                                AbstractC11841E m4843j3 = m4843j("parent", c11869z3);
                                String m19048e3 = m4843j3 == null ? AbstractC11858o.m19048e(m4843j3) : null;
                                AbstractC11841E m4843j4 = m4843j("relationship", c11869z3);
                                boolean m9023c = AbstractC5444k.m9023c(m4843j4 == null ? AbstractC11858o.m19048e(m4843j4) : null, "embed");
                                AbstractC11841E m4843j5 = m4843j("downloadWorker", c11869z3);
                                String m19048e4 = m4843j5 == null ? AbstractC11858o.m19048e(m4843j5) : null;
                                c2555o9 = new C2555o9(str3, str2, booleanValue, m19048e3, m9023c, (m19048e4 != null || AbstractC7049p.m12354c1(m19048e4)) ? null : m19048e4);
                            }
                        }
                        str2 = str3;
                        AbstractC11841E m4843j22 = m4843j("visible", c11869z3);
                        if (m4843j22 == null) {
                        }
                        if (m19047d == null) {
                        }
                        AbstractC11841E m4843j32 = m4843j("parent", c11869z3);
                        if (m4843j32 == null) {
                        }
                        AbstractC11841E m4843j42 = m4843j("relationship", c11869z3);
                        boolean m9023c2 = AbstractC5444k.m9023c(m4843j42 == null ? AbstractC11858o.m19048e(m4843j42) : null, "embed");
                        AbstractC11841E m4843j52 = m4843j("downloadWorker", c11869z3);
                        if (m4843j52 == null) {
                        }
                        c2555o9 = new C2555o9(str3, str2, booleanValue, m19048e3, m9023c2, (m19048e4 != null || AbstractC7049p.m12354c1(m19048e4)) ? null : m19048e4);
                    }
                    if (c2555o9 != null) {
                        arrayList.add(c2555o9);
                    }
                }
                return AbstractC1147p.m2324j1(arrayList, new C1554K(11, c1157z));
            }
        }
        return c1157z;
    }

    /* renamed from: g */
    public static C0911j m4840g(String str) {
        AbstractC5444k.m9028h(str, "id");
        if (AbstractC7056w.m12391I0(str, "miruro:", false)) {
            String m12363l1 = AbstractC7049p.m12363l1(str, "miruro:");
            int m12357f1 = AbstractC7049p.m12357f1(m12363l1, ':', 0, 6);
            Integer valueOf = Integer.valueOf(m12357f1);
            if (m12357f1 <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                String substring = m12363l1.substring(0, intValue);
                AbstractC5444k.m9027g(substring, "substring(...)");
                String substring2 = m12363l1.substring(intValue + 1);
                AbstractC5444k.m9027g(substring2, "substring(...)");
                return new C0911j(substring, substring2);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0189 A[SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0911j m4841h(AbstractC11847d abstractC11847d, String str) {
        String str2;
        C1157z c1157z;
        Iterator it;
        Object obj;
        C0917p c0917p;
        C1157z c1157z2;
        Iterator it2;
        Iterator it3;
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(str, "text");
        AbstractC11857n m19040d = abstractC11847d.m19040d(str);
        C11869z c11869z = null;
        C11869z c11869z2 = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        C1157z c1157z3 = C1157z.f3959m;
        if (c11869z2 == null) {
            return new C0911j(c1157z3, null);
        }
        Iterable m4834a = m4834a("data", c11869z2);
        if (m4834a == null) {
            m4834a = c1157z3;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it4 = m4834a.iterator();
        while (it4.hasNext()) {
            AbstractC11857n abstractC11857n = (AbstractC11857n) it4.next();
            C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : c11869z;
            if (c11869z3 != null) {
                AbstractC11841E m4843j = m4843j("kind", c11869z3);
                String m19048e = m4843j != null ? AbstractC11858o.m19048e(m4843j) : c11869z;
                if (m19048e == 0 || m19048e.equalsIgnoreCase("regular")) {
                    Double m4837d = m4837d("episode_number", c11869z3);
                    if (m4837d != null) {
                        double doubleValue = m4837d.doubleValue();
                        AbstractC11841E m4843j2 = m4843j("title", c11869z3);
                        String m19048e2 = m4843j2 != null ? AbstractC11858o.m19048e(m4843j2) : c11869z;
                        AbstractC11841E m4843j3 = m4843j("thumbnail_url", c11869z3);
                        String m19048e3 = m4843j3 != null ? AbstractC11858o.m19048e(m4843j3) : c11869z;
                        AbstractC11841E m4843j4 = m4843j("aired_on", c11869z3);
                        String m19048e4 = m4843j4 != null ? AbstractC11858o.m19048e(m4843j4) : c11869z;
                        AbstractC11841E m4843j5 = m4843j("canon_type", c11869z3);
                        String m19048e5 = m4843j5 != null ? AbstractC11858o.m19048e(m4843j5) : c11869z;
                        Iterable m4834a2 = m4834a("skip_times", c11869z3);
                        if (m4834a2 == null) {
                            m4834a2 = c1157z3;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it5 = m4834a2.iterator();
                        while (it5.hasNext()) {
                            AbstractC11857n abstractC11857n2 = (AbstractC11857n) it5.next();
                            C11869z c11869z4 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                            if (c11869z4 == null) {
                                c1157z2 = c1157z3;
                                it2 = it4;
                                it3 = it5;
                                c0917p = null;
                            } else {
                                AbstractC11841E m4843j6 = m4843j("kind", c11869z4);
                                String m19048e6 = m4843j6 != null ? AbstractC11858o.m19048e(m4843j6) : null;
                                if (m19048e6 == null) {
                                    m19048e6 = "";
                                }
                                c1157z2 = c1157z3;
                                String str3 = m19048e6;
                                it2 = it4;
                                it3 = it5;
                                c0917p = new C0917p(str3, m4837d("start_seconds", c11869z4), m4837d("end_seconds", c11869z4));
                            }
                            if (c0917p != null) {
                                arrayList2.add(c0917p);
                            }
                            c1157z3 = c1157z2;
                            it4 = it2;
                            it5 = it3;
                        }
                        c1157z = c1157z3;
                        it = it4;
                        C0917p m4845l = m4845l("op", arrayList2);
                        C0917p m4845l2 = m4845l("ed", arrayList2);
                        SkipTimes skipTimes = new SkipTimes(m4845l != null ? (Double) m4845l.f3279n : null, m4845l != null ? (Double) m4845l.f3280o : null, m4845l2 != null ? (Double) m4845l2.f3279n : null, m4845l2 != null ? (Double) m4845l2.f3280o : null, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null);
                        obj = new C2541n9(doubleValue, m19048e2, m19048e3, m19048e4, m19048e5, PipeModelsKt.hasUsableWindow(skipTimes) ? skipTimes : null);
                    } else {
                        c1157z = c1157z3;
                        it = it4;
                        obj = null;
                    }
                    if (obj == null) {
                        arrayList.add(obj);
                    }
                    c1157z3 = c1157z;
                    it4 = it;
                    c11869z = null;
                }
            }
            c1157z = c1157z3;
            obj = c11869z;
            it = it4;
            if (obj == null) {
            }
            c1157z3 = c1157z;
            it4 = it;
            c11869z = null;
        }
        AbstractC11841E m4843j7 = m4843j("next_cursor", c11869z2);
        String m19048e7 = m4843j7 != null ? AbstractC11858o.m19048e(m4843j7) : null;
        if (m19048e7 != null) {
            AbstractC11841E m4843j8 = m4843j("has_more", c11869z2);
            if (AbstractC5444k.m9023c(m4843j8 != null ? AbstractC11858o.m19047d(m4843j8) : null, Boolean.TRUE)) {
                str2 = m19048e7;
                return new C0911j(arrayList, str2);
            }
        }
        str2 = null;
        return new C0911j(arrayList, str2);
    }

    /* renamed from: i */
    public static C2569p9 m4842i(String str, C11862s c11862s) {
        C11849f m4834a;
        AbstractC5444k.m9028h(str, "text");
        AbstractC11857n m19040d = c11862s.m19040d(str);
        C11869z c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        AbstractC11857n abstractC11857n = (c11869z == null || (m4834a = m4834a("data", c11869z)) == null) ? null : (AbstractC11857n) AbstractC1147p.m2301M0(m4834a);
        C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        if (c11869z2 != null) {
            AbstractC11841E m4843j = m4843j("id", c11869z2);
            String m19048e = m4843j != null ? AbstractC11858o.m19048e(m4843j) : null;
            if (m19048e != null) {
                if (AbstractC7049p.m12354c1(m19048e)) {
                    m19048e = null;
                }
                if (m19048e != null) {
                    Object obj = c11869z2.get("episode_counts");
                    C11869z c11869z3 = obj instanceof C11869z ? (C11869z) obj : null;
                    return new C2569p9(m19048e, c11869z3 != null ? m4836c("sub", c11869z3) : null, c11869z3 != null ? m4836c("dub", c11869z3) : null);
                }
            }
        }
        return null;
    }

    /* renamed from: j */
    public static AbstractC11841E m4843j(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        if (obj instanceof AbstractC11841E) {
            return (AbstractC11841E) obj;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x025b, code lost:
    
        if (r12 == null) goto L155;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x028f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0163  */
    /* JADX WARN: Type inference failed for: r2v4, types: [F6.z] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m4844k(List list, C2569p9 c2569p9, List list2, C11869z c11869z) {
        int i8;
        ArrayList arrayList;
        ArrayList arrayList2;
        C0911j c0911j;
        C2555o9 c2555o9;
        ProviderData providerData;
        LinkedHashSet linkedHashSet;
        C11849f m4834a;
        AbstractC5444k.m9028h(list, "config");
        AbstractC5444k.m9028h(c2569p9, "title");
        AbstractC5444k.m9028h(list2, "episodes");
        List list3 = list2;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
        Iterator it = list3.iterator();
        while (true) {
            i8 = 0;
            if (!it.hasNext()) {
                break;
            }
            C2541n9 c2541n9 = (C2541n9) it.next();
            String m8444o = AbstractC5147m.m8444o("miruro:", c2569p9.f9255a, ":", m4838e(c2541n9.f9160a));
            String str = c2541n9.f9164e;
            arrayList3.add(new EpisodeItem(m8444o, c2541n9.f9160a, c2541n9.f9161b, c2541n9.f9162c, (str == null || AbstractC7049p.m12354c1(str)) ? false : AbstractC7056w.m12384B0(AbstractC7049p.m12333E1(str).toString(), "filler", true), c2541n9.f9163d, (String) null, (Integer) null, (Double) null, false, (Long) null, 1984, (AbstractC5439f) null));
        }
        Integer num = c2569p9.f9256b;
        if (num != null) {
            int intValue = num.intValue();
            arrayList = new ArrayList();
            int size = arrayList3.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList3.get(i9);
                i9++;
                if (((EpisodeItem) obj).getNumber() <= intValue) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = arrayList3;
        }
        ?? r22 = C1157z.f3959m;
        Integer num2 = c2569p9.f9257c;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            arrayList2 = new ArrayList();
            int size2 = arrayList3.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList3.get(i10);
                i10++;
                if (((EpisodeItem) obj2).getNumber() <= intValue2) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = r22;
        }
        if (c11869z != null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            C11849f m4834a2 = m4834a("tracks", c11869z);
            if (m4834a2 == null) {
                m4834a2 = r22;
            }
            for (AbstractC11857n abstractC11857n : m4834a2) {
                C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                if (c11869z2 != null) {
                    AbstractC11841E m4843j = m4843j("track", c11869z2);
                    String m19048e = m4843j != null ? AbstractC11858o.m19048e(m4843j) : null;
                    if (m19048e != null) {
                        int hashCode = m19048e.hashCode();
                        if (hashCode != 99825) {
                            if (hashCode != 114240) {
                                if (hashCode == 3540205 && m19048e.equals("ssub")) {
                                    linkedHashSet = linkedHashSet2;
                                }
                            } else if (m19048e.equals("sub")) {
                                linkedHashSet = linkedHashSet2;
                            }
                            m4834a = m4834a("providers", c11869z2);
                            if (m4834a == null) {
                                m4834a = r22;
                            }
                            for (AbstractC11857n abstractC11857n2 : m4834a) {
                                C11869z c11869z3 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                                if (c11869z3 != null) {
                                    C11849f m4834a3 = m4834a("servers", c11869z3);
                                    if (m4834a3 == null) {
                                        m4834a3 = r22;
                                    }
                                    C11849f c11849f = m4834a3;
                                    if (!(c11849f instanceof Collection) || !c11849f.isEmpty()) {
                                        for (AbstractC11857n abstractC11857n3 : c11849f) {
                                            C11869z c11869z4 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                                            if (c11869z4 != null) {
                                                if (m4835b(c11869z4) == null) {
                                                    C11849f m4834a4 = m4834a("streams", c11869z4);
                                                    if (m4834a4 == null) {
                                                        m4834a4 = r22;
                                                    }
                                                    if (!m4834a4.isEmpty()) {
                                                    }
                                                }
                                                AbstractC11841E m4843j2 = m4843j("provider", c11869z3);
                                                String m19048e2 = m4843j2 != null ? AbstractC11858o.m19048e(m4843j2) : null;
                                                if (m19048e2 != null) {
                                                    linkedHashSet.add(m19048e2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (m19048e.equals("dub")) {
                            linkedHashSet = linkedHashSet3;
                            m4834a = m4834a("providers", c11869z2);
                            if (m4834a == null) {
                            }
                            while (r10.hasNext()) {
                            }
                        }
                    }
                }
            }
            c0911j = new C0911j(linkedHashSet2, linkedHashSet3);
        } else {
            c0911j = new C0911j(null, null);
        }
        Set set = (Set) c0911j.f3268m;
        Set set2 = (Set) c0911j.f3269n;
        List list4 = list;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list4, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj3 : list4) {
            linkedHashMap.put(((C2555o9) obj3).f9209a, obj3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list4) {
            if (((C2555o9) obj4).f9211c) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        while (i8 < size3) {
            Object obj5 = arrayList4.get(i8);
            i8++;
            C2555o9 c2555o92 = (C2555o9) obj5;
            if (c2555o92.f9213e) {
                String str2 = c2555o92.f9212d;
                if (str2 != null && (c2555o9 = (C2555o9) linkedHashMap.get(str2)) != null) {
                    if (!c2555o9.f9211c) {
                        c2555o9 = null;
                    }
                }
                providerData = null;
                if (providerData != null) {
                    arrayList5.add(providerData);
                }
            } else {
                c2555o9 = c2555o92;
            }
            String str3 = c2555o9.f9209a;
            ArrayList arrayList6 = (set == null || set.contains(str3)) ? arrayList : r22;
            ArrayList arrayList7 = (set2 == null || set2.contains(str3)) ? arrayList2 : r22;
            if (!arrayList6.isEmpty() || !arrayList7.isEmpty()) {
                providerData = new ProviderData(c2555o92.f9210b, arrayList6, arrayList7);
                if (providerData != null) {
                }
            }
            providerData = null;
            if (providerData != null) {
            }
        }
        return arrayList5;
    }

    /* renamed from: l */
    public static final C0917p m4845l(String str, ArrayList arrayList) {
        Object obj;
        Object obj2;
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            obj = null;
            if (i9 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i9);
            i9++;
            if (AbstractC5444k.m9023c(((C0917p) obj2).f3278m, str)) {
                break;
            }
        }
        C0917p c0917p = (C0917p) obj2;
        if (c0917p != null) {
            return c0917p;
        }
        int size2 = arrayList.size();
        while (true) {
            if (i8 >= size2) {
                break;
            }
            Object obj3 = arrayList.get(i8);
            i8++;
            if (AbstractC5444k.m9023c(((C0917p) obj3).f3278m, "mixed_".concat(str))) {
                obj = obj3;
                break;
            }
        }
        return (C0917p) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x02da, code lost:
    
        if (r7 == null) goto L153;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0343 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x029e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x038c A[EDGE_INSN: B:224:0x038c->B:225:0x038c BREAK  A[LOOP:12: B:210:0x0358->B:257:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[LOOP:12: B:210:0x0358->B:257:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[LOOP:9: B:126:0x0223->B:264:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.regex.Pattern] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.anilili.data.model.SubtitleItem] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [w7.z] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [w7.z] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [w7.z] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32, types: [w7.E] */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.String] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SourcesResult m4846m(List list, String str, SourceVariant sourceVariant, C11869z c11869z, SkipTimes skipTimes) {
        Object obj;
        Throwable th;
        C11869z c11869z2;
        ArrayList m4847n;
        ?? r22;
        ?? r3;
        ?? r16;
        String str2;
        String concat;
        Object obj2;
        Throwable subtitleItem;
        Object obj3;
        Set entrySet;
        Object obj4;
        StreamItem copy;
        Object obj5;
        Object obj6;
        String str3;
        AbstractC5444k.m9028h(list, "config");
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        AbstractC5444k.m9028h(c11869z, "play");
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC5444k.m9023c(((C2555o9) obj).f9210b, str)) {
                break;
            }
        }
        C2555o9 c2555o9 = (C2555o9) obj;
        List list3 = C1157z.f3959m;
        if (c2555o9 == null) {
            return new SourcesResult(list3, list3, skipTimes, null, 0L, 16, null);
        }
        String str4 = c2555o9.f9209a;
        boolean z8 = c2555o9.f9213e;
        if (z8 && (str3 = c2555o9.f9212d) != null) {
            str4 = str3;
        }
        Iterator it2 = (AbstractC2583q9.f9297a[sourceVariant.ordinal()] == 1 ? AbstractC1148q.m2345h0("sub", "ssub") : AbstractC4759u.m7871M(sourceVariant.getApi())).iterator();
        while (true) {
            if (!it2.hasNext()) {
                th = null;
                c11869z2 = null;
                break;
            }
            String str5 = (String) it2.next();
            List<AbstractC11857n> m4834a = m4834a("tracks", c11869z);
            if (m4834a == null) {
                m4834a = list3;
            }
            ArrayList arrayList = new ArrayList();
            for (AbstractC11857n abstractC11857n : m4834a) {
                C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                if (c11869z3 != null) {
                    arrayList.add(c11869z3);
                }
            }
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    th = null;
                    obj5 = null;
                    break;
                }
                obj5 = arrayList.get(i8);
                i8++;
                th = null;
                AbstractC11841E m4843j = m4843j("track", (C11869z) obj5);
                if (AbstractC5444k.m9023c(m4843j != null ? AbstractC11858o.m19048e(m4843j) : null, str5)) {
                    break;
                }
            }
            C11869z c11869z4 = (C11869z) obj5;
            Object m4834a2 = c11869z4 != null ? m4834a("providers", c11869z4) : th;
            if (m4834a2 == null) {
                m4834a2 = list3;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj7 : (Iterable) m4834a2) {
                Object obj8 = obj7 instanceof C11869z ? (C11869z) obj7 : th;
                if (obj8 != null) {
                    arrayList2.add(obj8);
                }
            }
            int size2 = arrayList2.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size2) {
                    obj6 = th;
                    break;
                }
                obj6 = arrayList2.get(i9);
                i9++;
                AbstractC11841E m4843j2 = m4843j("provider", (C11869z) obj6);
                if (AbstractC5444k.m9023c(m4843j2 != null ? AbstractC11858o.m19048e(m4843j2) : th, str4)) {
                    break;
                }
            }
            c11869z2 = (C11869z) obj6;
            if (c11869z2 != null) {
                break;
            }
        }
        if (c11869z2 == null) {
            return new SourcesResult(list3, list3, skipTimes, null, 0L, 16, null);
        }
        List<Object> m4834a3 = m4834a("servers", c11869z2);
        if (m4834a3 == null) {
            m4834a3 = list3;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj9 : m4834a3) {
            Object obj10 = obj9 instanceof C11869z ? (C11869z) obj9 : th;
            if (obj10 != null) {
                arrayList3.add(obj10);
            }
        }
        if (z8) {
            m4847n = m4847n(arrayList3, c2555o9, true);
        } else {
            ArrayList m4847n2 = m4847n(arrayList3, c2555o9, false);
            m4847n = m4847n2.isEmpty() ? m4847n(arrayList3, c2555o9, true) : m4847n2;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = m4847n.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj11 = m4847n.get(i10);
            i10++;
            if (hashSet.add(((StreamItem) obj11).getUrl())) {
                arrayList4.add(obj11);
            }
        }
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
        int size4 = arrayList4.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size4) {
            Object obj12 = arrayList4.get(i12);
            i12++;
            int i13 = i11 + 1;
            if (i11 < 0) {
                AbstractC1148q.m2353p0();
                throw th;
            }
            copy = r17.copy((r32 & 1) != 0 ? r17.url : null, (r32 & 2) != 0 ? r17.type : null, (r32 & 4) != 0 ? r17.quality : null, (r32 & 8) != 0 ? r17.audio : null, (r32 & 16) != 0 ? r17.referer : null, (r32 & 32) != 0 ? r17.isActive : i11 == 0, (r32 & 64) != 0 ? r17.width : null, (r32 & 128) != 0 ? r17.height : null, (r32 & 256) != 0 ? r17.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r17.headers : null, (r32 & 1024) != 0 ? r17.avoidCronet : false, (r32 & 2048) != 0 ? r17.clipStartMs : 0L, (r32 & 4096) != 0 ? r17.clipEndMs : null, (r32 & 8192) != 0 ? ((StreamItem) obj12).verifiedFile : null);
            arrayList5.add(copy);
            i11 = i13;
        }
        int size5 = arrayList3.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size5) {
                r22 = th;
                break;
            }
            Object obj13 = arrayList3.get(i14);
            i14++;
            Object obj14 = ((C11869z) obj13).get("headers");
            ?? r72 = obj14 instanceof C11869z ? (C11869z) obj14 : th;
            if (r72 != 0 && (entrySet = r72.f50184m.entrySet()) != null) {
                Iterator it3 = entrySet.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj4 = th;
                        break;
                    }
                    obj4 = it3.next();
                    if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj4).getKey(), "Referer", true)) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) obj4;
                if (entry != null) {
                    Object value = entry.getValue();
                    ?? r73 = value instanceof AbstractC11841E ? (AbstractC11841E) value : th;
                    if (r73 != 0) {
                        obj3 = AbstractC11858o.m19048e(r73);
                        if (obj3 == null) {
                            r22 = obj3;
                            break;
                        }
                    }
                }
            }
            obj3 = th;
            if (obj3 == null) {
            }
        }
        List<AbstractC11857n> m4834a4 = m4834a("subtitles", c11869z2);
        if (m4834a4 == null) {
            m4834a4 = list3;
        }
        ArrayList arrayList6 = new ArrayList();
        for (AbstractC11857n abstractC11857n2 : m4834a4) {
            ?? r32 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : th;
            if (r32 != 0) {
                AbstractC11841E m4843j3 = m4843j("file", r32);
                Object m19048e = m4843j3 != null ? AbstractC11858o.m19048e(m4843j3) : th;
                if (m19048e == null) {
                    AbstractC11841E m4843j4 = m4843j("url", r32);
                    m19048e = m4843j4 != null ? AbstractC11858o.m19048e(m4843j4) : th;
                }
                ?? r18 = m19048e;
                AbstractC11841E m4843j5 = m4843j("label", r32);
                ?? m19048e2 = m4843j5 != null ? AbstractC11858o.m19048e(m4843j5) : th;
                if (m19048e2 == 0) {
                    AbstractC11841E m4843j6 = m4843j("language", r32);
                    m19048e2 = m4843j6 != null ? AbstractC11858o.m19048e(m4843j6) : th;
                    if (m19048e2 == 0) {
                        m19048e2 = "Subtitle";
                    }
                }
                String str6 = m19048e2;
                AbstractC11841E m4843j7 = m4843j("language", r32);
                ?? m19048e3 = m4843j7 != null ? AbstractC11858o.m19048e(m4843j7) : th;
                if (m19048e3 == 0) {
                    m19048e3 = "en";
                }
                String str7 = m19048e3;
                AbstractC11841E m4843j8 = m4843j("format", r32);
                subtitleItem = new SubtitleItem((String) r18, str6, str7, (String) (AbstractC7056w.m12384B0(m4843j8 != null ? AbstractC11858o.m19048e(m4843j8) : th, "vtt", true) ? "text/vtt" : th), (String) r22, (Map) null, 32, (AbstractC5439f) null);
                if (subtitleItem == null) {
                    arrayList6.add(subtitleItem);
                }
            }
            subtitleItem = th;
            if (subtitleItem == null) {
            }
        }
        List m4834a5 = m4834a("downloads", c11869z2);
        if (m4834a5 != null) {
            list3 = m4834a5;
        }
        Iterator it4 = list3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                r3 = th;
                break;
            }
            AbstractC11857n abstractC11857n3 = (AbstractC11857n) it4.next();
            ?? r33 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : th;
            if (r33 != 0) {
                AbstractC11841E m4843j9 = m4843j("url", r33);
                r3 = m4843j9 != null ? AbstractC11858o.m19048e(m4843j9) : th;
                if (r3 != 0 && !AbstractC7049p.m12354c1(r3)) {
                    if (r3 == 0) {
                        break;
                    }
                }
            }
            r3 = th;
            if (r3 == 0) {
            }
        }
        if (r3 != 0) {
            String str8 = c2555o9.f9214f;
            ?? r23 = str8;
            if (str8 == null) {
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj2 = th;
                        break;
                    }
                    obj2 = it5.next();
                    if (AbstractC5444k.m9023c(((C2555o9) obj2).f9209a, str4)) {
                        break;
                    }
                }
                C2555o9 c2555o92 = (C2555o9) obj2;
                r23 = c2555o92 != null ? c2555o92.f9214f : th;
            }
            if (r23 != 0) {
                ?? compile = Pattern.compile("^https?://[^/]+/([A-Za-z0-9_-]+)/?$");
                AbstractC5444k.m9027g(compile, "compile(...)");
                Matcher matcher = compile.matcher(r3);
                AbstractC5444k.m9027g(matcher, "matcher(...)");
                C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, r3);
                ?? r9 = m6403k != null ? (String) ((C1127I) m6403k.m12317a()).get(1) : th;
                if (r9 != 0) {
                    concat = AbstractC5147m.m8428G(AbstractC7049p.m12336H1(r23, '/'), "/", r9);
                    str2 = concat;
                    r16 = str2;
                }
            }
            if (AbstractC7056w.m12391I0(r3, "https://pahe.win/", false)) {
                concat = "https://orange-leaf-cefa.asd-968.workers.dev/".concat(AbstractC7049p.m12363l1(r3, "https://pahe.win/"));
                str2 = concat;
                r16 = str2;
            } else {
                str2 = r3;
                r16 = str2;
            }
        } else {
            r16 = th;
        }
        return new SourcesResult(arrayList5, arrayList6, skipTimes, r16, 0L, 16, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x02ae, code lost:
    
        if (r0 == null) goto L123;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList m4847n(ArrayList arrayList, C2555o9 c2555o9, boolean z8) {
        Object obj;
        ArrayList arrayList2;
        StreamItem streamItem;
        String str;
        C0911j c0911j;
        String m19048e;
        int i8 = 2;
        boolean z9 = true;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9 += z9 ? 1 : 0;
            C11869z c11869z = (C11869z) obj2;
            AbstractC11841E m4843j = m4843j("server", c11869z);
            String m19048e2 = m4843j != null ? AbstractC11858o.m19048e(m4843j) : null;
            if (m19048e2 == null) {
                m19048e2 = "";
            }
            Object obj3 = c11869z.get("headers");
            Map map = obj3 instanceof C11869z ? (C11869z) obj3 : null;
            if (map == null) {
                map = C1119A.f3913m;
            }
            ArrayList arrayList4 = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                AbstractC11857n abstractC11857n = (AbstractC11857n) entry.getValue();
                AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                C0911j c0911j2 = (abstractC11841E == null || (m19048e = AbstractC11858o.m19048e(abstractC11841E)) == null) ? null : new C0911j(str2, m19048e);
                if (c0911j2 != null) {
                    arrayList4.add(c0911j2);
                }
            }
            Map m2232k0 = AbstractC1125G.m2232k0(arrayList4);
            Iterator it = m2232k0.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getKey(), "Referer", z9)) {
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) obj;
            String str3 = entry2 != null ? (String) entry2.getValue() : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry3 : m2232k0.entrySet()) {
                if (!AbstractC7056w.m12384B0((String) entry3.getKey(), "Referer", z9)) {
                    linkedHashMap.put(entry3.getKey(), entry3.getValue());
                }
            }
            Iterable<AbstractC11857n> m4834a = m4834a("streams", c11869z);
            if (m4834a == null) {
                m4834a = C1157z.f3959m;
            }
            ArrayList arrayList5 = new ArrayList();
            for (AbstractC11857n abstractC11857n2 : m4834a) {
                C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                if (c11869z2 != null) {
                    arrayList5.add(c11869z2);
                }
            }
            if (z8) {
                List m2347j0 = AbstractC1148q.m2347j0(m4835b(c11869z));
                ArrayList arrayList6 = new ArrayList();
                int size2 = arrayList5.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj4 = arrayList5.get(i10);
                    i10 += z9 ? 1 : 0;
                    String m4835b = m4835b((C11869z) obj4);
                    if (m4835b != null) {
                        arrayList6.add(m4835b);
                    }
                }
                List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(m2347j0, arrayList6));
                ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(m2295G0, 10));
                Iterator it2 = m2295G0.iterator();
                while (it2.hasNext()) {
                    arrayList7.add(new StreamItem((String) it2.next(), "embed", AbstractC7049p.m12333E1(c2555o9.f9210b + " " + m19048e2).toString(), null, str3, false, null, null, null, linkedHashMap, false, 0L, null, null, 15616, null));
                }
                arrayList2 = arrayList7;
            } else {
                arrayList2 = new ArrayList();
                int size3 = arrayList5.size();
                int i11 = 0;
                ?? r12 = z9;
                while (i11 < size3) {
                    Object obj5 = arrayList5.get(i11);
                    i11 += r12;
                    C11869z c11869z3 = (C11869z) obj5;
                    AbstractC11841E m4843j2 = m4843j("url", c11869z3);
                    String m19048e3 = m4843j2 != null ? AbstractC11858o.m19048e(m4843j2) : null;
                    if (m19048e3 != null) {
                        if (AbstractC7049p.m12354c1(m19048e3)) {
                            m19048e3 = null;
                        }
                        if (m19048e3 != null) {
                            AbstractC11857n abstractC11857n3 = (AbstractC11857n) c11869z3.get("resolution");
                            if (abstractC11857n3 instanceof C11869z) {
                                C11869z c11869z4 = (C11869z) abstractC11857n3;
                                c0911j = new C0911j(m4836c("width", c11869z4), m4836c("height", c11869z4));
                                str = null;
                            } else if (abstractC11857n3 instanceof AbstractC11841E) {
                                String m19048e4 = AbstractC11858o.m19048e((AbstractC11841E) abstractC11857n3);
                                if (m19048e4 != null) {
                                    char[] cArr = new char[i8];
                                    // fill-array-data instruction
                                    cArr[0] = 'x';
                                    cArr[1] = 'X';
                                    List m12369r1 = AbstractC7049p.m12369r1(m19048e4, cArr, 0, 6);
                                    if (m12369r1.size() != 2) {
                                        m12369r1 = null;
                                    }
                                    if (m12369r1 != null) {
                                        c0911j = new C0911j(AbstractC7056w.m12394L0(AbstractC7049p.m12333E1((String) m12369r1.get(0)).toString()), AbstractC7056w.m12394L0(AbstractC7049p.m12333E1((String) m12369r1.get(1)).toString()));
                                        str = null;
                                    }
                                }
                                str = null;
                                c0911j = new C0911j(null, null);
                            } else {
                                str = null;
                                c0911j = new C0911j(null, null);
                            }
                            Integer num = (Integer) c0911j.f3268m;
                            Integer num2 = (Integer) c0911j.f3269n;
                            AbstractC11841E m4843j3 = m4843j("format", c11869z3);
                            String m19048e5 = m4843j3 != null ? AbstractC11858o.m19048e(m4843j3) : str;
                            if (m19048e5 == null) {
                                m19048e5 = AbstractC7049p.m12340O0(m19048e3, ".m3u8", false) ? "hls" : "mp4";
                            }
                            String str4 = m19048e5;
                            AbstractC11841E m4843j4 = m4843j("quality", c11869z3);
                            String m19048e6 = m4843j4 != null ? AbstractC11858o.m19048e(m4843j4) : str;
                            if (m19048e6 != null) {
                                if (AbstractC7049p.m12354c1(m19048e6)) {
                                    m19048e6 = str;
                                }
                            }
                            m19048e6 = AbstractC7049p.m12354c1(m19048e2) ? str : m19048e2;
                            streamItem = new StreamItem(m19048e3, str4, m19048e6, null, str3, false, num, num2, null, linkedHashMap, false, 0L, null, null, 15616, null);
                            if (streamItem == null) {
                                arrayList2.add(streamItem);
                            }
                            i8 = 2;
                            r12 = 1;
                        }
                    }
                    streamItem = null;
                    if (streamItem == null) {
                    }
                    i8 = 2;
                    r12 = 1;
                }
            }
            AbstractC1154w.m2361v0(arrayList3, arrayList2);
            i8 = 2;
            z9 = true;
        }
        return arrayList3;
    }
}
