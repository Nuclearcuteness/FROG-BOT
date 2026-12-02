package p091K4;

import com.anilili.data.model.Media;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import org.chromium.net.UrlRequest;
import p003A2.C0064d0;
import p038E3.C0767b;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p095L.C2770w;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p221Z6.C5850c;
import p241b7.C6434f;
import p247c4.C6491A;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.concurrent.ConcurrentHashMap;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11869z;

/* renamed from: K4.i2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2464i2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8923m;

    /* renamed from: n */
    public final /* synthetic */ C2382c4 f8924n;

    /* renamed from: o */
    public final /* synthetic */ Media f8925o;

    public /* synthetic */ C2464i2(C2382c4 c2382c4, Media media, int i8) {
        this.f8923m = i8;
        this.f8924n = c2382c4;
        this.f8925o = media;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Double d8;
        Object obj;
        Boolean bool;
        boolean booleanValue = false;
        int i8 = 0;
        r5 = false;
        boolean z8 = false;
        Boolean bool2 = null;
        Set set = C1120B.f3914m;
        Media media = this.f8925o;
        C2382c4 c2382c4 = this.f8924n;
        switch (this.f8923m) {
            case 0:
                C2434g0 c2434g0 = c2382c4.f8628l;
                c2434g0.getClass();
                AbstractC5444k.m9028h(media, "media");
                C2258T m4637n = c2434g0.m4637n("sub", media);
                c2434g0.f8814g.put(Integer.valueOf(media.getId()), m4637n.f8192a);
                int i9 = m4637n.f8196e;
                Set m2337w1 = i9 > 0 ? AbstractC1147p.m2337w1(new C6434f(1, i9, 1)) : set;
                int i10 = m4637n.f8197f;
                if (i10 > 0) {
                    set = AbstractC1147p.m2337w1(new C6434f(1, i10, 1));
                }
                return new C2328Y4(m2337w1, set);
            case 1:
                C2177N1 c2177n1 = c2382c4.f8635s;
                c2177n1.getClass();
                AbstractC5444k.m9028h(media, "media");
                List list = c2177n1.m4330b(media).f7869c;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C2121J1) it.next()).f7683a));
                }
                return new C2328Y4(AbstractC1147p.m2337w1(arrayList), set);
            case 2:
                C2462i0 c2462i0 = c2382c4.f8637u;
                c2462i0.getClass();
                AbstractC5444k.m9028h(media, "media");
                C11869z c11869z = (C11869z) c2462i0.m4677a("https://anichan.to/api/watch/episodes?anilistId=" + media.getId(), null).f3269n;
                if (c11869z == null) {
                    throw new IllegalStateException("AniChan returned no episode payload");
                }
                Object obj2 = c11869z.get("episodes");
                AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                if (abstractC11841E != null) {
                    C11557A c11557a = AbstractC11858o.f50173a;
                    d8 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
                } else {
                    d8 = null;
                }
                int doubleValue = d8 != null ? (int) d8.doubleValue() : 0;
                if (doubleValue <= 0) {
                    throw new IllegalStateException("AniChan has no entry for this title");
                }
                Object obj3 = c11869z.get("dubAvailable");
                AbstractC11841E abstractC11841E2 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                int i11 = abstractC11841E2 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E2), Boolean.TRUE) : false ? doubleValue : 0;
                Set m2337w12 = doubleValue > 0 ? AbstractC1147p.m2337w1(new C6434f(1, doubleValue, 1)) : set;
                if (i11 > 0) {
                    set = AbstractC1147p.m2337w1(new C6434f(1, i11, 1));
                }
                return new C2328Y4(m2337w12, set);
            case 3:
                C2770w c2770w = c2382c4.f8639w;
                c2770w.getClass();
                AbstractC5444k.m9028h(media, "media");
                C11869z m5058r = c2770w.m5058r("https://ani.pm/api/anime/anipm-server/_packages?anilistId=" + media.getId());
                if (m5058r == null) {
                    throw new IllegalStateException("ani.pm returned no package inventory");
                }
                Object obj4 = AbstractC2407e1.f8718a;
                Object obj5 = m5058r.get("episodes");
                C11869z c11869z2 = obj5 instanceof C11869z ? (C11869z) obj5 : null;
                if (c11869z2 == null) {
                    return new C2328Y4(set, set);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                for (Map.Entry entry : c11869z2.f50184m.entrySet()) {
                    String str = (String) entry.getKey();
                    AbstractC11857n abstractC11857n = (AbstractC11857n) entry.getValue();
                    Integer m12394L0 = AbstractC7056w.m12394L0(str);
                    if (m12394L0 != null) {
                        if (m12394L0.intValue() <= 0) {
                            m12394L0 = null;
                        }
                        if (m12394L0 != null) {
                            C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                            if (c11869z3 != null) {
                                Object obj6 = c11869z3.get("sub");
                                AbstractC11841E abstractC11841E3 = obj6 instanceof AbstractC11841E ? (AbstractC11841E) obj6 : null;
                                if (abstractC11841E3 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E3), Boolean.TRUE) : false) {
                                    linkedHashSet.add(m12394L0);
                                }
                                Object obj7 = c11869z3.get("dub");
                                AbstractC11841E abstractC11841E4 = obj7 instanceof AbstractC11841E ? (AbstractC11841E) obj7 : null;
                                if (abstractC11841E4 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E4), Boolean.TRUE) : false) {
                                    linkedHashSet2.add(m12394L0);
                                }
                            }
                        }
                    }
                }
                return new C2328Y4(linkedHashSet, linkedHashSet2);
            case 4:
                C2380c2 c2380c2 = c2382c4.f8640x;
                c2380c2.getClass();
                AbstractC5444k.m9028h(media, "media");
                int m4447a = c2380c2.m4522c(media).m4447a();
                return new C2328Y4(m4447a > 0 ? AbstractC1147p.m2337w1(new C6434f(1, m4447a, 1)) : set, set);
            case 5:
                C0064d0 c0064d0 = c2382c4.f8641y;
                c0064d0.getClass();
                AbstractC5444k.m9028h(media, "media");
                C2687y1 m210f = c0064d0.m210f(media);
                List list2 = m210f.f9620b;
                if (list2.isEmpty()) {
                    throw new IllegalStateException("AnimeAV1 lists no episodes for this title");
                }
                List list3 = list2;
                int intValue = ((Number) AbstractC1147p.m2314Z0(list3)).intValue();
                try {
                    List list4 = AbstractC2659w1.f9521a;
                    obj = AbstractC2659w1.m4897h(c0064d0.m209e("media/" + m210f.f9619a + "/" + intValue, new C0911j[0]));
                } catch (Throwable th) {
                    obj = AbstractC4759u.m7903z(th);
                }
                Set set2 = (Set) (obj instanceof C0913l ? null : obj);
                if (set2 != null && set2.contains("DUB")) {
                    z8 = true;
                }
                Set m2337w13 = AbstractC1147p.m2337w1(list3);
                if (z8) {
                    set = m2337w13;
                }
                return new C2328Y4(m2337w13, set);
            case 6:
                C6491A c6491a = c2382c4.f8642z;
                c6491a.getClass();
                AbstractC5444k.m9028h(media, "media");
                return new C2328Y4(c6491a.m11293e(media).f8879b.keySet(), set);
            case 7:
                C2177N1 c2177n12 = c2382c4.f8609B;
                c2177n12.getClass();
                AbstractC5444k.m9028h(media, "media");
                List list5 = c2177n12.m4331c(media).f7494c;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list5, 10));
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(((C2712zc) it2.next()).f9695a));
                }
                return new C2328Y4(set, AbstractC1147p.m2337w1(arrayList2));
            case 8:
                C2241Ra c2241Ra = c2382c4.f8610C;
                c2241Ra.getClass();
                AbstractC5444k.m9028h(media, "media");
                List m4340a = c2241Ra.m4395c(media).m4340a();
                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m4340a, 10));
                Iterator it3 = m4340a.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(Integer.valueOf(((C2116Ia) it3.next()).f7669a));
                }
                return new C2328Y4(set, AbstractC1147p.m2337w1(arrayList3));
            case 9:
                C6491A c6491a2 = c2382c4.f8611D;
                c6491a2.getClass();
                AbstractC5444k.m9028h(media, "media");
                ArrayList arrayList4 = c6491a2.m11294f(media).f7913b;
                if (arrayList4.isEmpty()) {
                    throw new IllegalStateException("UniqueStream returned no episode catalog");
                }
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList4.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj8 = arrayList4.get(i12);
                    i12++;
                    if (((C2104Hc) obj8).f7626c.contains("ja-JP")) {
                        arrayList5.add(obj8);
                    }
                }
                ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
                int size2 = arrayList5.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj9 = arrayList5.get(i13);
                    i13++;
                    arrayList6.add(Integer.valueOf(((C2104Hc) obj9).f7624a));
                }
                Set m2337w14 = AbstractC1147p.m2337w1(arrayList6);
                ArrayList arrayList7 = new ArrayList();
                int size3 = arrayList4.size();
                int i14 = 0;
                while (i14 < size3) {
                    Object obj10 = arrayList4.get(i14);
                    i14++;
                    if (((C2104Hc) obj10).f7626c.contains("en-US")) {
                        arrayList7.add(obj10);
                    }
                }
                ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(arrayList7, 10));
                int size4 = arrayList7.size();
                while (i8 < size4) {
                    Object obj11 = arrayList7.get(i8);
                    i8++;
                    arrayList8.add(Integer.valueOf(((C2104Hc) obj11).f7624a));
                }
                return new C2328Y4(m2337w14, AbstractC1147p.m2337w1(arrayList8));
            case 10:
                C2260T1 c2260t1 = c2382c4.f8629m;
                c2260t1.getClass();
                AbstractC5444k.m9028h(media, "media");
                C0767b c0767b = new C0767b(c2260t1.f8206c);
                ConcurrentHashMap concurrentHashMap = c2260t1.f8207d;
                C2246S1 c2246s1 = (C2246S1) concurrentHashMap.get(Integer.valueOf(media.getId()));
                if (c2246s1 == null) {
                    c2246s1 = c2260t1.m4424f(media, c0767b);
                    concurrentHashMap.put(Integer.valueOf(media.getId()), c2246s1);
                }
                StringBuilder sb = new StringBuilder();
                String str2 = c2246s1.f8147a;
                sb.append(str2);
                sb.append("/watch/");
                sb.append(c2246s1.f8148b);
                String m4422c = c2260t1.m4422c(sb.toString(), str2 + "/");
                C7047n c7047n = AbstractC2017B9.f7277a;
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                Matcher matcher = AbstractC2017B9.f7291o.f28388m.matcher(m4422c);
                while (matcher.find()) {
                    String group = matcher.group();
                    AbstractC5444k.m9025e(group);
                    Integer m12394L02 = AbstractC7056w.m12394L0(AbstractC2017B9.m4164d(group, "data-num"));
                    if (m12394L02 != null || (m12394L02 = AbstractC7056w.m12394L0(AbstractC2017B9.m4164d(group, "data-slug"))) != null) {
                        int intValue2 = m12394L02.intValue();
                        if (AbstractC2017B9.m4164d(group, "data-sub").equals("1") || AbstractC2017B9.m4164d(group, "data-hsub").equals("1")) {
                            linkedHashSet3.add(Integer.valueOf(intValue2));
                        }
                        if (AbstractC2017B9.m4164d(group, "data-dub").equals("1")) {
                            linkedHashSet4.add(Integer.valueOf(intValue2));
                        }
                    }
                }
                C2328Y4 c2328y4 = new C2328Y4(linkedHashSet3, linkedHashSet4);
                if (linkedHashSet3.isEmpty() && linkedHashSet4.isEmpty()) {
                    throw new IllegalStateException("AnimeKai returned no episode catalog");
                }
                return c2328y4;
            case 11:
                C2581q7 c2581q7 = c2382c4.f8632p;
                c2581q7.getClass();
                AbstractC5444k.m9028h(media, "media");
                C2567p7 m4816f = c2581q7.m4816f(media);
                Set set3 = m4816f.f9249c;
                Set set4 = (set3.isEmpty() || set3.contains("ja-JP")) ? set3 : null;
                String str3 = m4816f.f9247a;
                Set m7650l = set4 != null ? AbstractC4587d.m7650l(c2581q7.m4815d(C2581q7.m4812b(str3, 1, "ja-JP"))) : null;
                if (m7650l == null) {
                    m7650l = set;
                }
                if (!set3.contains("en-US")) {
                    set3 = null;
                }
                Set m7650l2 = set3 != null ? AbstractC4587d.m7650l(c2581q7.m4815d(C2581q7.m4812b(str3, 1, "en-US"))) : null;
                if (m7650l2 != null) {
                    set = m7650l2;
                }
                return new C2328Y4(m7650l, set);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C2107I1 c2107i1 = c2382c4.f8633q;
                c2107i1.getClass();
                AbstractC5444k.m9028h(media, "media");
                List list6 = c2107i1.m4256a(media).f7564b;
                ArrayList arrayList9 = new ArrayList(AbstractC1149r.m2354q0(list6, 10));
                Iterator it4 = list6.iterator();
                while (it4.hasNext()) {
                    arrayList9.add(Integer.valueOf(((C2009B1) it4.next()).f7254a));
                }
                return new C2328Y4(set, AbstractC1147p.m2337w1(arrayList9));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C2399d7 c2399d7 = c2382c4.f8634r;
                c2399d7.getClass();
                AbstractC5444k.m9028h(media, "media");
                return new C2328Y4(set, AbstractC1147p.m2337w1(c2399d7.m4594c(media).f8484a.keySet()));
            default:
                C2501kb c2501kb = c2382c4.f8616I;
                c2501kb.getClass();
                AbstractC5444k.m9028h(media, "media");
                String m4734n = c2501kb.m4734n(media);
                List m4727f = c2501kb.m4727f(m4734n);
                if (m4727f.isEmpty()) {
                    throw new IllegalStateException("Rift returned no episode list for this title");
                }
                List list7 = m4727f;
                ArrayList arrayList10 = new ArrayList(AbstractC1149r.m2354q0(list7, 10));
                Iterator it5 = list7.iterator();
                while (it5.hasNext()) {
                    arrayList10.add(Integer.valueOf(((C2403db) it5.next()).f8708b));
                }
                TreeSet treeSet = new TreeSet();
                AbstractC1147p.m2329o1(arrayList10, treeSet);
                ConcurrentHashMap concurrentHashMap2 = c2501kb.f9037f;
                Boolean bool3 = (Boolean) concurrentHashMap2.get(m4734n);
                if (bool3 != null) {
                    booleanValue = bool3.booleanValue();
                } else {
                    try {
                        C5850c c5850c = C2473ib.f8947a;
                        bool = Boolean.valueOf(!C2473ib.m4688b("ar_dub", c2501kb.m4730j(m4734n, (C2403db) AbstractC1147p.m2299K0(m4727f))).isEmpty());
                    } catch (InterruptedIOException e3) {
                        throw e3;
                    } catch (InterruptedException e8) {
                        throw e8;
                    } catch (SocketTimeoutException | Exception unused) {
                        bool = null;
                    }
                    if (bool != null) {
                        concurrentHashMap2.put(m4734n, bool);
                        bool2 = bool;
                    }
                    if (bool2 != null) {
                        booleanValue = bool2.booleanValue();
                    }
                }
                if (booleanValue) {
                    set = treeSet;
                }
                return new C2328Y4(treeSet, set);
        }
    }
}
