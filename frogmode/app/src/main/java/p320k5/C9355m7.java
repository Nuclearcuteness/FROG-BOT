package p320k5;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p013B4.C0340b;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1127I;
import p050F6.C1157z;
import p068H7.C1497g;
import p091K4.AbstractC2017B9;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7042i;
import p266e7.C7045l;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p304j$.util.concurrent.ConcurrentHashMap;
import p375q7.AbstractC10731i;
import p375q7.C10730h;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: k5.m7 */
/* loaded from: classes3.dex */
public final class C9355m7 {

    /* renamed from: a */
    public static final C9355m7 f39447a = new C9355m7();

    /* renamed from: b */
    public static final C7047n f39448b = new C7047n("(?i)\\bhref\\s*=\\s*[\"'](/countries/[a-z]{2}/m3u)/?[\"']");

    /* renamed from: c */
    public static final C7047n f39449c = new C7047n("(?is)<pre\\b[^>]*\\baria-label\\s*=\\s*[\"']M3U playlist content[\"'][^>]*>(.*?)</pre>");

    /* renamed from: d */
    public static final C0916o f39450d = AbstractC12295c.m19507B(new C9405s3(8));

    /* renamed from: c */
    public static String m15584c(String str) {
        C7042i c7042i;
        String str2;
        String obj = AbstractC7049p.m12337I1(AbstractC7049p.m12363l1(AbstractC7049p.m12333E1(str).toString(), "\ufeff")).toString();
        if (!AbstractC7056w.m12391I0(obj, "#EXTM3U", false)) {
            C7045l m12323b = f39449c.m12323b(obj, 0);
            if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
                return null;
            }
            obj = AbstractC7049p.m12333E1(AbstractC2017B9.m4166f(str2)).toString();
        }
        if (!AbstractC7056w.m12391I0(obj, "#EXTM3U", false)) {
            return null;
        }
        Iterator it = AbstractC7049p.m12358g1(obj).iterator();
        do {
            c7042i = (C7042i) it;
            if (!c7042i.hasNext()) {
                return null;
            }
        } while (!AbstractC7056w.m12391I0((String) c7042i.next(), "#EXTINF:", false));
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15585a(String str, AbstractC3097c abstractC3097c) {
        C9305h7 c9305h7;
        int i8;
        try {
            if (abstractC3097c instanceof C9305h7) {
                c9305h7 = (C9305h7) abstractC3097c;
                int i9 = c9305h7.f39218r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9305h7.f39218r = i9 - Integer.MIN_VALUE;
                    Object obj = c9305h7.f39216p;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9305h7.f39218r;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C12472F c12472f = new C12472F();
                        c12472f.m19719i(str);
                        c12472f.m19715e("User-Agent", "FrogMode");
                        c12472f.m19715e("Accept", "application/vnd.apple.mpegurl,text/plain,text/html");
                        C1497g m19712b = c12472f.m19712b();
                        C12470D c12470d = (C12470D) f39450d.getValue();
                        C9124O3 c9124o3 = new C9124O3(23);
                        c9305h7.f39218r = 1;
                        obj = AbstractC9053G4.m15176g(c12470d, m19712b, c9124o3, c9305h7);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    return (String) obj;
                }
            }
            if (i8 != 0) {
            }
            return (String) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return null;
        }
        c9305h7 = new C9305h7(this, abstractC3097c);
        Object obj2 = c9305h7.f39216p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9305h7.f39218r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a3, code lost:
    
        if (r2 == r7) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0165 A[LOOP:2: B:53:0x0163->B:54:0x0165, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m15586b(C9370o4 c9370o4, AbstractC3097c abstractC3097c) {
        C9315i7 c9315i7;
        EnumC2975a enumC2975a;
        int i8;
        List m12199B0;
        int m2224c0;
        int size;
        int i9;
        C9345l7 c9345l7;
        ConcurrentHashMap concurrentHashMap;
        String upperCase;
        String str;
        List m12199B02;
        Collection<C9370o4> collection;
        Iterable m15549B;
        C9370o4 c9370o42 = c9370o4;
        int i10 = 24;
        if (abstractC3097c instanceof C9315i7) {
            c9315i7 = (C9315i7) abstractC3097c;
            int i11 = c9315i7.f39252t;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9315i7.f39252t = i11 - Integer.MIN_VALUE;
                Object obj = c9315i7.f39250r;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c9315i7.f39252t;
                C7047n c7047n = f39448b;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9379p4 c9379p4 = C9379p4.f39575a;
                    C9361n4 m15599b = C9379p4.m15599b(c9370o42);
                    String str2 = m15599b != null ? m15599b.f39478a : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n, str2), new C9124O3(i10)), new C0340b(22)));
                    if (m15599b == null || !m15599b.f39479b || m12199B0.isEmpty()) {
                        c9315i7.f39248p = c9370o42;
                        c9315i7.f39249q = m12199B0;
                        c9315i7.f39252t = 1;
                        obj = m15585a(c9370o42.f39537c, c9315i7);
                    }
                    List<String> list = m12199B0;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                    for (String str3 : list) {
                        String m12374w1 = AbstractC7049p.m12374w1(str3, "/countries/", str3);
                        String m12376y1 = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                        if (m12376y1.equals("uk")) {
                            upperCase = "GB";
                        } else {
                            Locale locale = Locale.ROOT;
                            AbstractC5444k.m9027g(locale, "ROOT");
                            upperCase = m12376y1.toUpperCase(locale);
                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                        }
                        String displayCountry = new Locale("", upperCase).getDisplayCountry(Locale.ENGLISH);
                        String concat = "public-iptv-".concat(m12376y1);
                        String concat2 = "https://publiciptv.com".concat(str3);
                        AbstractC5444k.m9025e(displayCountry);
                        arrayList.add(C9370o4.m15589a(c9370o42, concat, concat2, displayCountry, 50));
                    }
                    C9379p4 c9379p42 = C9379p4.f39575a;
                    m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
                    if (m2224c0 < 16) {
                        m2224c0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                    size = arrayList.size();
                    i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        linkedHashMap.put(obj2, C9379p4.m15599b((C9370o4) obj2));
                    }
                    ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        C9370o4 c9370o43 = (C9370o4) entry.getKey();
                        C9361n4 c9361n4 = (C9361n4) entry.getValue();
                        if (c9361n4 != null) {
                            concurrentHashMap2.put(c9370o43, c9361n4.f39478a);
                        }
                    }
                    int i12 = AbstractC10731i.f45674a;
                    c9345l7 = new C9345l7(linkedHashMap, new C10730h(5), concurrentHashMap2, null);
                    c9315i7.f39248p = arrayList;
                    c9315i7.f39249q = concurrentHashMap2;
                    c9315i7.f39252t = 2;
                    if (AbstractC7635F.m13218J(5000L, c9345l7, c9315i7) != enumC2975a) {
                        concurrentHashMap = concurrentHashMap2;
                        collection = arrayList;
                        ArrayList arrayList2 = new ArrayList();
                        while (r3.hasNext()) {
                        }
                        return arrayList2;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    concurrentHashMap = (ConcurrentHashMap) c9315i7.f39249q;
                    Collection collection2 = (List) c9315i7.f39248p;
                    AbstractC4759u.m7881Y(obj);
                    collection = collection2;
                    ArrayList arrayList22 = new ArrayList();
                    for (C9370o4 c9370o44 : collection) {
                        String str4 = (String) concurrentHashMap.get(c9370o44);
                        if (str4 == null) {
                            m15549B = C1157z.f3959m;
                        } else {
                            C9352m4 c9352m4 = C9352m4.f39410a;
                            m15549B = C9352m4.m15549B(str4, C9370o4.m15589a(c9370o44, "public-iptv", null, null, 62));
                        }
                        AbstractC1154w.m2361v0(arrayList22, m15549B);
                    }
                    return arrayList22;
                }
                List list2 = (List) c9315i7.f39249q;
                C9370o4 c9370o45 = (C9370o4) c9315i7.f39248p;
                AbstractC4759u.m7881Y(obj);
                m12199B0 = list2;
                c9370o42 = c9370o45;
                str = (String) obj;
                m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n, str != null ? "" : str), new C9124O3(i10)), new C0340b(22)));
                if (!m12199B02.isEmpty() && str != null) {
                    C9379p4 c9379p43 = C9379p4.f39575a;
                    C9379p4.m15598a(str, c9370o42);
                }
                if (!m12199B02.isEmpty()) {
                    m12199B0 = m12199B02;
                }
                m12199B0 = m12199B0;
                List<String> list3 = m12199B0;
                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                while (r4.hasNext()) {
                }
                C9379p4 c9379p422 = C9379p4.f39575a;
                m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList3, 10));
                if (m2224c0 < 16) {
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
                size = arrayList3.size();
                i9 = 0;
                while (i9 < size) {
                }
                ConcurrentHashMap concurrentHashMap22 = new ConcurrentHashMap();
                while (r4.hasNext()) {
                }
                int i122 = AbstractC10731i.f45674a;
                c9345l7 = new C9345l7(linkedHashMap2, new C10730h(5), concurrentHashMap22, null);
                c9315i7.f39248p = arrayList3;
                c9315i7.f39249q = concurrentHashMap22;
                c9315i7.f39252t = 2;
                if (AbstractC7635F.m13218J(5000L, c9345l7, c9315i7) != enumC2975a) {
                }
                return enumC2975a;
            }
        }
        c9315i7 = new C9315i7(this, abstractC3097c);
        Object obj3 = c9315i7.f39250r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c9315i7.f39252t;
        C7047n c7047n2 = f39448b;
        if (i8 != 0) {
        }
        str = (String) obj3;
        m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n2, str != null ? "" : str), new C9124O3(i10)), new C0340b(22)));
        if (!m12199B02.isEmpty()) {
            C9379p4 c9379p432 = C9379p4.f39575a;
            C9379p4.m15598a(str, c9370o42);
        }
        if (!m12199B02.isEmpty()) {
        }
        m12199B0 = m12199B0;
        List<String> list32 = m12199B0;
        ArrayList arrayList32 = new ArrayList(AbstractC1149r.m2354q0(list32, 10));
        while (r4.hasNext()) {
        }
        C9379p4 c9379p4222 = C9379p4.f39575a;
        m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList32, 10));
        if (m2224c0 < 16) {
        }
        LinkedHashMap linkedHashMap22 = new LinkedHashMap(m2224c0);
        size = arrayList32.size();
        i9 = 0;
        while (i9 < size) {
        }
        ConcurrentHashMap concurrentHashMap222 = new ConcurrentHashMap();
        while (r4.hasNext()) {
        }
        int i1222 = AbstractC10731i.f45674a;
        c9345l7 = new C9345l7(linkedHashMap22, new C10730h(5), concurrentHashMap222, null);
        c9315i7.f39248p = arrayList32;
        c9315i7.f39249q = concurrentHashMap222;
        c9315i7.f39252t = 2;
        if (AbstractC7635F.m13218J(5000L, c9345l7, c9315i7) != enumC2975a) {
        }
        return enumC2975a;
    }
}
