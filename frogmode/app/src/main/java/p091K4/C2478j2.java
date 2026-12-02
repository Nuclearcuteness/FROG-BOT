package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UrlRequest;
import p003A2.C0052V;
import p003A2.C0064d0;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p038E3.C0767b;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1122D;
import p050F6.C1127I;
import p050F6.C1157z;
import p070I0.C1554K;
import p095L.C2770w;
import p100L4.C2792A;
import p109M4.C3057n0;
import p136P7.C3591m;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p221Z6.C5850c;
import p247c4.C6491A;
import p247c4.C6505n;
import p259d7.AbstractC6904o;
import p259d7.C6898i;
import p259d7.C6911v;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.AbstractC7635F;
import p300i5.AbstractC7972S3;
import p304j$.util.concurrent.ConcurrentHashMap;
import p311j5.AbstractC8939a;
import p349o.AbstractC10303E;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p442z0.AbstractC12295c;
import p449z7.C12472F;
import p449z7.C12504y;

/* renamed from: K4.j2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2478j2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8962m;

    /* renamed from: n */
    public final /* synthetic */ C2382c4 f8963n;

    /* renamed from: o */
    public final /* synthetic */ Media f8964o;

    /* renamed from: p */
    public final /* synthetic */ C2003A9 f8965p;

    public /* synthetic */ C2478j2(C2382c4 c2382c4, Media media, C2003A9 c2003a9, int i8) {
        this.f8962m = i8;
        this.f8963n = c2382c4;
        this.f8964o = media;
        this.f8965p = c2003a9;
    }

    /* renamed from: f */
    private final Object m4695f() {
        Object m7903z;
        StreamItem copy;
        Object m7903z2;
        int i8 = 1;
        C2382c4 c2382c4 = this.f8963n;
        Media media = this.f8964o;
        C2003A9 c2003a9 = this.f8965p;
        C2260T1 c2260t1 = c2382c4.f8629m;
        String str = c2003a9.f7233c;
        int i9 = c2003a9.f7234d;
        c2260t1.getClass();
        AbstractC5444k.m9028h(media, "media");
        C0767b c0767b = new C0767b(c2260t1.f8206c);
        C2246S1 c2246s1 = (C2246S1) c2260t1.f8207d.get(Integer.valueOf(media.getId()));
        if (c2246s1 == null) {
            c2246s1 = c2260t1.m4424f(media, c0767b);
            c2260t1.f8207d.put(Integer.valueOf(media.getId()), c2246s1);
        }
        C2246S1 c2246s12 = c2246s1;
        for (String str2 : AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(AbstractC1148q.m2345h0(c2246s12.f8147a, (String) c2260t1.f8205b.get(c2260t1.f8208e)), c2260t1.f8205b))) {
            if (c0767b.m1747U()) {
                break;
            }
            String str3 = str2 + "/watch/" + c2246s12.f8148b + "/ep-" + i9;
            try {
                m7903z = c2260t1.m4422c(str3, str2 + "/watch/" + c2246s12.f8148b);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str4 = (String) m7903z;
            if (str4 == null || AbstractC7049p.m12354c1(str4)) {
                i8 = 1;
            } else if (!AbstractC7972S3.m13579J(str4).isEmpty()) {
                C2246S1 m4426i = c2260t1.m4426i(str2, c2246s12.f8148b);
                c2260t1.f8207d.put(Integer.valueOf(media.getId()), m4426i);
                ArrayList m13579J = AbstractC7972S3.m13579J(str4);
                String str5 = "AnimeKai episode ";
                if (m13579J.isEmpty()) {
                    throw new IllegalStateException(AbstractC0165m.m414z("AnimeKai episode ", i9, " has no servers"));
                }
                List m7871M = str.equals("dub") ? AbstractC4759u.m7871M("dub") : AbstractC1148q.m2345h0("hsub", "sub", "softsub");
                ArrayList arrayList = new ArrayList();
                int size = m13579J.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = m13579J.get(i10);
                    i10 += i8;
                    if (m7871M.contains(((C2205P1) obj).f8016a)) {
                        arrayList.add(obj);
                    }
                }
                List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C1554K(5, c2260t1));
                if (m2324j1.isEmpty()) {
                    String upperCase = str.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    throw new IllegalStateException(("AnimeKai episode " + i9 + " has no " + upperCase + " servers").toString());
                }
                List<C2205P1> list = m2324j1;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC1154w.m2361v0(arrayList2, AbstractC7972S3.m13601p(((C2205P1) it.next()).f8018c));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11 += i8;
                    if (hashSet.add(((SubtitleItem) obj2).getUrl())) {
                        arrayList3.add(obj2);
                    }
                }
                for (C2205P1 c2205p1 : AbstractC1147p.m2326l1(list, 8)) {
                    if (c0767b.m1747U()) {
                        break;
                    }
                    try {
                        m7903z2 = c2260t1.m4423e(c2205p1, m4426i.f8147a, str, arrayList3);
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    SourcesResult sourcesResult = (SourcesResult) m7903z2;
                    if (sourcesResult != null) {
                        return sourcesResult;
                    }
                }
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                for (C2205P1 c2205p12 : list) {
                    C7047n c7047n = AbstractC2017B9.f7277a;
                    arrayList4.add(new StreamItem(AbstractC2017B9.m4161a(m4426i.f8147a, c2205p12.f8018c), "embed", "AnimeKai ".concat(c2205p12.f8017b), str, AbstractC5147m.m8442m(m4426i.f8147a, "/"), false, null, null, null, null, false, 0L, null, null, 16128, null));
                    str5 = str5;
                    arrayList3 = arrayList3;
                    m4426i = m4426i;
                }
                String str6 = str5;
                ArrayList arrayList5 = arrayList3;
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList6 = new ArrayList();
                int size3 = arrayList4.size();
                int i12 = 0;
                while (i12 < size3) {
                    Object obj3 = arrayList4.get(i12);
                    i12++;
                    if (hashSet2.add(((StreamItem) obj3).getUrl())) {
                        arrayList6.add(obj3);
                    }
                }
                ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(arrayList6, 10));
                int size4 = arrayList6.size();
                int i13 = 0;
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = arrayList6.get(i14);
                    i14++;
                    int i15 = i13 + 1;
                    if (i13 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    copy = r28.copy((r32 & 1) != 0 ? r28.url : null, (r32 & 2) != 0 ? r28.type : null, (r32 & 4) != 0 ? r28.quality : null, (r32 & 8) != 0 ? r28.audio : null, (r32 & 16) != 0 ? r28.referer : null, (r32 & 32) != 0 ? r28.isActive : i13 == 0, (r32 & 64) != 0 ? r28.width : null, (r32 & 128) != 0 ? r28.height : null, (r32 & 256) != 0 ? r28.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r28.headers : null, (r32 & 1024) != 0 ? r28.avoidCronet : false, (r32 & 2048) != 0 ? r28.clipStartMs : 0L, (r32 & 4096) != 0 ? r28.clipEndMs : null, (r32 & 8192) != 0 ? ((StreamItem) obj4).verifiedFile : null);
                    arrayList7.add(copy);
                    i13 = i15;
                }
                if (arrayList7.isEmpty()) {
                    throw new IllegalStateException(AbstractC0165m.m414z(str6, i9, " has no playable sources"));
                }
                return new SourcesResult(arrayList7, arrayList5, null, null, 0L, 16, null);
            }
        }
        if (c0767b.m1747U()) {
            throw new IllegalStateException("AnimeKai episode page search ran out of time");
        }
        throw new IllegalStateException("AnimeKai episode page is unavailable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v5, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* renamed from: g */
    private final Object m4696g() {
        Object obj;
        String str;
        String str2;
        ?? m7903z;
        Object m7903z2;
        C2581q7 c2581q7 = this.f8963n.f8632p;
        C2003A9 c2003a9 = this.f8965p;
        String str3 = c2003a9.f7233c;
        c2581q7.getClass();
        Media media = this.f8964o;
        AbstractC5444k.m9028h(media, "media");
        C2567p7 m4816f = c2581q7.m4816f(media);
        boolean equalsIgnoreCase = str3.equalsIgnoreCase("dub");
        String str4 = equalsIgnoreCase ? "en-US" : "ja-JP";
        Set set = m4816f.f9249c;
        if (!set.isEmpty() && !set.contains(str4)) {
            throw new IllegalStateException(("KickAssAnime has no " + (equalsIgnoreCase ? "English dub" : "Japanese audio") + " for " + m4816f.f9248b).toString());
        }
        String str5 = m4816f.f9247a;
        int i8 = c2003a9.f7234d;
        AbstractC11857n m4815d = c2581q7.m4815d(C2581q7.m4812b(str5, i8, str4));
        AbstractC5444k.m9028h(m4815d, "root");
        ArrayList m7651m = AbstractC4587d.m7651m(m4815d);
        int size = m7651m.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                obj = null;
                break;
            }
            obj = m7651m.get(i9);
            i9++;
            if (((C2539n7) obj).f9154a == i8) {
                break;
            }
        }
        C2539n7 c2539n7 = (C2539n7) obj;
        if (c2539n7 == null) {
            throw new IllegalStateException(("KickAssAnime episode " + i8 + " (" + str4 + ") was not found").toString());
        }
        String str6 = c2539n7.f9155b;
        StringBuilder m8450u = AbstractC5147m.m8450u("https://kaa.lt/api/show/", i8, str5, "/episode/ep-", "-");
        m8450u.append(str6);
        AbstractC11857n m4815d2 = c2581q7.m4815d(m8450u.toString());
        AbstractC5444k.m9028h(m4815d2, "root");
        C11869z c11869z = m4815d2 instanceof C11869z ? (C11869z) m4815d2 : null;
        Object obj2 = c11869z != null ? (AbstractC11857n) c11869z.get("servers") : null;
        Object obj3 = obj2 instanceof C11849f ? (C11849f) obj2 : null;
        Object obj4 = C1157z.f3959m;
        if (obj3 == null) {
            obj3 = obj4;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : (Iterable) obj3) {
            C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z2 != null) {
                arrayList.add(c11869z2);
            }
        }
        int size2 = arrayList.size();
        int i10 = 0;
        while (true) {
            str = "";
            if (i10 >= size2) {
                str2 = null;
                break;
            }
            Object obj5 = arrayList.get(i10);
            i10++;
            C11869z c11869z3 = (C11869z) obj5;
            String m7638P = AbstractC4587d.m7638P("name", c11869z3);
            if (m7638P == null) {
                m7638P = "";
            }
            str2 = AbstractC4587d.m7638P("src", c11869z3);
            if (str2 == null || (!m7638P.equalsIgnoreCase("VidStreaming") && !AbstractC7049p.m12340O0(str2, "source=vidstream", true))) {
                str2 = null;
            }
            if (str2 != null) {
                break;
            }
        }
        if (str2 == null) {
            throw new IllegalStateException(AbstractC0165m.m414z("KickAssAnime episode ", i8, " has no native HLS server"));
        }
        try {
            String rawQuery = new URI(str2).getRawQuery();
            if (rawQuery != null) {
                str = rawQuery;
            }
            Iterator it = AbstractC7049p.m12369r1(str, new char[]{'&'}, 0, 6).iterator();
            while (true) {
                if (!it.hasNext()) {
                    m7903z = 0;
                    break;
                }
                List m12369r1 = AbstractC7049p.m12369r1((String) it.next(), new char[]{'='}, 2, 2);
                m7903z = (String) AbstractC1147p.m2302N0(1, m12369r1);
                if (m7903z == 0 || !AbstractC5444k.m9023c(AbstractC1147p.m2301M0(m12369r1), "id") || AbstractC7049p.m12354c1(m7903z)) {
                    m7903z = 0;
                }
                if (m7903z != 0) {
                    break;
                }
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        String str7 = m7903z instanceof C0913l ? null : m7903z;
        if (str7 == null) {
            throw new IllegalStateException("KickAssAnime player did not expose a media id");
        }
        try {
            C12472F m4813e = C2581q7.m4813e(str2);
            m4813e.m19714d();
            String m4166f = AbstractC2017B9.m4166f(c2581q7.m4814c(m4813e.m19712b()));
            EnumC7048o enumC7048o = EnumC7048o.f28389n;
            m7903z2 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("\"language\":\\[0,\"([^\"]*)\"\\],\"name\":\\[0,\"([^\"]*)\"\\],\"src\":\\[0,\"([^\"]+\\.vtt)\"\\]"), m4166f), new C2394d2(23)), C2553o7.f9207t));
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        if (!(m7903z2 instanceof C0913l)) {
            obj4 = m7903z2;
        }
        return new SourcesResult(AbstractC4759u.m7871M(new StreamItem(AbstractC5147m.m8443n("https://hls.krussdomi.com/manifest/", str7, "/master.m3u8"), "hls", equalsIgnoreCase ? "KickAssAnime English" : "KickAssAnime Japanese", equalsIgnoreCase ? "dub" : "sub", "https://krussdomi.com/", true, null, null, null, null, false, 0L, null, null, 16128, null)), (List) obj4, null, null, 0L, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0146 A[LOOP:1: B:23:0x0140->B:25:0x0146, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0262  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m4697h() {
        int i8;
        Object obj;
        Throwable th;
        C1157z c1157z;
        C0913l c0913l;
        Object obj2;
        boolean z8;
        ArrayList arrayList;
        Iterator it;
        Object obj3;
        String str;
        Object host;
        ?? r3 = 0;
        boolean z9 = false;
        C2107I1 c2107i1 = this.f8963n.f8633q;
        C2003A9 c2003a9 = this.f8965p;
        c2107i1.getClass();
        Media media = this.f8964o;
        AbstractC5444k.m9028h(media, "media");
        Iterator it2 = c2107i1.m4256a(media).f7564b.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            i8 = c2003a9.f7234d;
            if (!hasNext) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((C2009B1) obj).f7254a == i8) {
                break;
            }
        }
        C2009B1 c2009b1 = (C2009B1) obj;
        if (c2009b1 == null) {
            throw new IllegalStateException(AbstractC0165m.m414z("AnimeDekho episode ", i8, " is not in the catalog"));
        }
        String m4229e = AbstractC2051E1.m4229e(c2107i1.m4257c(c2009b1.f7255b, "https://animedekho.app/"));
        if (m4229e == null) {
            throw new IllegalStateException(AbstractC0165m.m414z("AnimeDekho episode ", i8, " has no resolver id"));
        }
        C2377c c2377c = new C2377c(c2107i1, m4229e, c2009b1, i8, 1);
        List list = C2107I1.f7632d;
        boolean isEmpty = list.isEmpty();
        C1157z c1157z2 = C1157z.f3959m;
        if (isEmpty) {
            c1157z = c1157z2;
            th = null;
        } else {
            ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.min(4, list.size()));
            try {
                try {
                    List list2 = list;
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        th = null;
                        try {
                            arrayList2.add(new CallableC2065F1(c2107i1, c2377c, it3.next(), z9 ? 1 : 0));
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            newFixedThreadPool.shutdownNow();
                            c1157z = c1157z2;
                            ArrayList m2355r0 = AbstractC1149r.m2355r0(AbstractC1147p.m2297I0(c1157z));
                            host = new URI("https://animedekho.app").getHost();
                            obj2 = host;
                            if (host == null) {
                            }
                            z8 = obj2 instanceof C0913l;
                            Object obj4 = obj2;
                            if (z8) {
                            }
                            List m2324j1 = AbstractC1147p.m2324j1(AbstractC1147p.m2338x1(AbstractC1147p.m2295G0(m2355r0)), AbstractC12295c.m19534k(new C1995A1((String) obj4, 0), new C2601s(20)));
                            arrayList = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                            it = m2324j1.iterator();
                            while (it.hasNext()) {
                            }
                            if (!arrayList.isEmpty()) {
                            }
                        }
                    }
                    th = null;
                    List invokeAll = newFixedThreadPool.invokeAll(arrayList2, 6000L, TimeUnit.MILLISECONDS);
                    AbstractC5444k.m9027g(invokeAll, "invokeAll(...)");
                    List list3 = invokeAll;
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        try {
                            c0913l = ((Future) it4.next()).get();
                        } catch (Throwable th2) {
                            c0913l = AbstractC4759u.m7903z(th2);
                        }
                        if (c0913l instanceof C0913l) {
                            c0913l = null;
                        }
                        arrayList3.add(c0913l);
                    }
                    newFixedThreadPool.shutdownNow();
                    c1157z = arrayList3;
                } catch (Throwable th3) {
                    newFixedThreadPool.shutdownNow();
                    throw th3;
                }
            } catch (InterruptedException unused2) {
                th = null;
            }
        }
        ArrayList m2355r02 = AbstractC1149r.m2355r0(AbstractC1147p.m2297I0(c1157z));
        try {
            host = new URI("https://animedekho.app").getHost();
            obj2 = host;
            if (host == null) {
                obj2 = "";
            }
        } catch (Throwable th4) {
            obj2 = AbstractC4759u.m7903z(th4);
        }
        z8 = obj2 instanceof C0913l;
        Object obj42 = obj2;
        if (z8) {
            obj42 = "";
        }
        List m2324j12 = AbstractC1147p.m2324j1(AbstractC1147p.m2338x1(AbstractC1147p.m2295G0(m2355r02)), AbstractC12295c.m19534k(new C1995A1((String) obj42, 0), new C2601s(20)));
        arrayList = new ArrayList(AbstractC1149r.m2354q0(m2324j12, 10));
        it = m2324j12.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((C1122D) it.next()).f3916b);
        }
        if (!arrayList.isEmpty()) {
            throw new IllegalStateException(AbstractC0165m.m414z("AnimeDekho episode ", i8, " has no playable mirrors"));
        }
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            Object obj5 = arrayList.get(i9);
            int i11 = i9 + 1;
            int i12 = i10 + 1;
            if (i10 < 0) {
                AbstractC1148q.m2353p0();
                throw th;
            }
            String str2 = (String) obj5;
            try {
                String host2 = new URI(str2).getHost();
                if (host2 == null) {
                    host2 = "";
                }
                obj3 = AbstractC7049p.m12363l1(host2, "www.");
            } catch (Throwable th5) {
                obj3 = AbstractC4759u.m7903z(th5);
            }
            boolean z10 = obj3 instanceof C0913l;
            Object obj6 = obj3;
            if (z10) {
                obj6 = "";
            }
            String str3 = (String) obj6;
            if (AbstractC7049p.m12340O0(str3, "abyssplayer", r3)) {
                str = "AbyssPlayer";
            } else if (AbstractC7049p.m12340O0(str3, "vidmoly", r3)) {
                str = "VidMoly";
            } else if (AbstractC7049p.m12340O0(str3, "vidcloud", r3)) {
                str = "VidCloud";
            } else if (AbstractC7049p.m12340O0(str3, "emturbovid", r3)) {
                str = "TurboVid";
            } else if (AbstractC7049p.m12340O0(str3, "gdmirror", r3)) {
                str = "GDMirror";
            } else if (AbstractC7049p.m12354c1(str3)) {
                str = AbstractC10303E.m16467u(i12, "Mirror ");
            } else {
                String m12376y1 = AbstractC7049p.m12376y1('.', str3, str3);
                int length = m12376y1.length();
                str = m12376y1;
                if (length > 0) {
                    StringBuilder sb = new StringBuilder();
                    String valueOf = String.valueOf(m12376y1.charAt(r3));
                    AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = valueOf.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    sb.append((Object) upperCase);
                    String substring = m12376y1.substring(1);
                    AbstractC5444k.m9027g(substring, "substring(...)");
                    sb.append(substring);
                    str = sb.toString();
                }
            }
            arrayList4.add(new StreamItem(str2, "embed", str, "Hindi", c2009b1.f7255b, i10 == 0, null, null, null, null, false, 0L, null, null, 16128, null));
            i9 = i11;
            i10 = i12;
            r3 = 0;
        }
        return new SourcesResult(arrayList4, c1157z2, null, null, 0L, 16, null);
    }

    /* renamed from: j */
    private final Object m4698j() {
        boolean z8 = false;
        C2399d7 c2399d7 = this.f8963n.f8634r;
        int i8 = this.f8965p.f7234d;
        Media media = this.f8964o;
        c2399d7.getClass();
        AbstractC5444k.m9028h(media, "media");
        String str = (String) c2399d7.m4594c(media).f8484a.get(Integer.valueOf(i8));
        if (str == null) {
            throw new IllegalStateException(AbstractC0165m.m414z("Kartoons episode ", i8, " is not in the catalog"));
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < 3) {
            C2483j7 c2483j7 = c2399d7.f8693c;
            if (c2483j7.f8985f.compareAndSet(z8, true)) {
                AbstractC7635F.m13243x(c2483j7.f8982c, null, null, new C2469i7(c2483j7, null), 3);
            }
            C2525m7 c2525m7 = c2483j7.f8984e;
            String m4752a = c2525m7.m4752a();
            if (m4752a == null) {
                if (c2483j7.f8986g.compareAndSet(z8, true)) {
                    c2483j7.m4710b(true);
                }
                m4752a = c2525m7.m4752a();
                if (m4752a == null) {
                    throw new IllegalStateException("Kartoons has no usable account token");
                }
            }
            String encode = URLEncoder.encode(m4752a, StandardCharsets.UTF_8.name());
            AbstractC5444k.m9027g(encode, "encode(...)");
            String m8444o = AbstractC5147m.m8444o("/cloudstream/episode/", str, "/links?token=", encode);
            C2343Z6 m4596e = c2399d7.m4596e(m8444o);
            C7047n c7047n = AbstractC2317X6.f8381a;
            int i11 = m4596e.f8442c;
            String str2 = m4596e.f8441b;
            if ((i11 != 401 && i11 != 403) || !AbstractC7056w.m12391I0(AbstractC7049p.m12337I1(str2).toString(), "{", z8)) {
                int i12 = m4596e.f8442c;
                if (200 > i12 || i12 >= 300) {
                    throw new C0052V(m4596e.f8442c, m8444o);
                }
                C11862s c11862s = c2399d7.f8692b;
                String str3 = m4596e.f8441b;
                AbstractC5444k.m9028h(c11862s, "json");
                C2678x6 c2678x6 = ((C2000A6) c11862s.m19038b(str3, C2000A6.Companion.serializer())).f7224a;
                List list = c2678x6 != null ? c2678x6.f9586a : null;
                if (list == null) {
                    list = C1157z.f3959m;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!AbstractC7049p.m12354c1(((C2636u6) obj).f9459b)) {
                        arrayList.add(obj);
                    }
                }
                List m2324j1 = AbstractC1147p.m2324j1(arrayList, AbstractC12295c.m19534k(new C2394d2(18), new C2394d2(19), new C2394d2(20)));
                if (m2324j1.isEmpty()) {
                    throw new IllegalStateException(("Kartoons episode " + str + " returned no links").toString());
                }
                List list2 = m2324j1;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                int i13 = 0;
                for (Object obj2 : list2) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C2636u6 c2636u6 = (C2636u6) obj2;
                    String str4 = c2636u6.f9459b;
                    String str5 = c2636u6.f9458a;
                    if (AbstractC7049p.m12354c1(str5)) {
                        str5 = AbstractC10303E.m16467u(i14, "Odelu ");
                    }
                    arrayList2.add(new StreamItem(str4, "hls", str5, "Hindi", null, i13 == 0, null, null, null, null, false, 0L, null, null, 16128, null));
                    i13 = i14;
                }
                return new SourcesResult(arrayList2, C1157z.f3959m, null, null, 0L, 16, null);
            }
            if (AbstractC7049p.m12340O0(m4596e.f8441b, "banned", true)) {
                C2483j7 c2483j72 = c2399d7.f8693c;
                c2483j72.getClass();
                C3057n0.m5402f(C3057n0.f11008a, "provider", "kartoons.token.banned", AbstractC10303E.m16471y("token", AbstractC7049p.m12332D1(4, m4752a).concat("…")), 8);
                C2525m7 c2525m72 = c2483j72.f8984e;
                synchronized (c2525m72) {
                    C2511l7 c2511l7 = (C2511l7) c2525m72.f9115b.get(m4752a);
                    if (c2511l7 != null) {
                        c2511l7.f9069c = true;
                        if (AbstractC5444k.m9023c(c2525m72.f9116c, m4752a)) {
                            c2525m72.f9116c = null;
                        }
                    }
                }
            } else {
                c2399d7.f8693c.m4709a(m4752a);
            }
            i10++;
            i9++;
            z8 = false;
        }
        throw new IOException("Kartoons refused " + i10 + " account tokens in a row for episode " + str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0130, code lost:
    
        if (r0 != null) goto L47;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m4699k() {
        int i8;
        Object obj;
        Object m7903z;
        String m16467u;
        C2177N1 c2177n1 = this.f8963n.f8635s;
        C2003A9 c2003a9 = this.f8965p;
        c2177n1.getClass();
        Media media = this.f8964o;
        AbstractC5444k.m9028h(media, "media");
        C2163M1 m4330b = c2177n1.m4330b(media);
        Iterator it = m4330b.f7869c.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i8 = c2003a9.f7234d;
            if (!hasNext) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C2121J1) obj).f7683a == i8) {
                break;
            }
        }
        C2121J1 c2121j1 = (C2121J1) obj;
        if (c2121j1 == null) {
            throw new IllegalStateException(AbstractC0165m.m414z("AnimeHeaven episode ", i8, " is not in the catalog"));
        }
        String str = c2177n1.f7920b;
        String concat = str.concat("/gate.php");
        StringBuilder m518s = AbstractC0203L.m518s(str, "/");
        m518s.append(m4330b.f7868b);
        String sb = m518s.toString();
        StringBuilder sb2 = new StringBuilder("key=");
        String str2 = c2121j1.f7684b;
        sb2.append(str2);
        String m4333e = c2177n1.m4333e(concat, sb, sb2.toString());
        C7047n c7047n = AbstractC2149L1.f7788a;
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC2149L1.f7794g, AbstractC2149L1.f7795h.m12327g(m4333e, "")), new C2601s(22)), new C0340b(22)));
        if (str2 != null && !AbstractC7049p.m12354c1(str2)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : m12199B0) {
                if (AbstractC7049p.m12340O0((String) obj2, "?".concat(str2), true)) {
                    arrayList.add(obj2);
                }
            }
            m12199B0 = arrayList;
        }
        if (m12199B0.isEmpty()) {
            throw new IllegalStateException(AbstractC0165m.m414z("AnimeHeaven episode ", i8, " returned no video source"));
        }
        List list = m12199B0;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        int i9 = 0;
        for (Object obj3 : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            String str3 = (String) obj3;
            try {
                m7903z = new URI(str3).getHost();
                if (m7903z == null) {
                    m7903z = "";
                }
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = "";
            }
            String str4 = (String) m7903z;
            String m12376y1 = AbstractC7049p.m12376y1('.', str4, str4);
            if (AbstractC7049p.m12354c1(m12376y1)) {
                m12376y1 = null;
            }
            if (m12376y1 != null) {
                m16467u = "Mirror " + i10 + " (" + m12376y1 + ")";
            }
            m16467u = AbstractC10303E.m16467u(i10, "Mirror ");
            arrayList2.add(new StreamItem(str3, "mp4", m16467u, null, null, i9 == 0, null, null, null, null, false, 0L, null, null, 16128, null));
            i9 = i10;
        }
        return new SourcesResult(arrayList2, C1157z.f3959m, null, null, 0L, 16, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0253, code lost:
    
        if (com.anilili.data.model.PipeModelsKt.hasUsableWindow(r15) != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0169, code lost:
    
        if (r7 == null) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object, java.util.Map] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m4700m() {
        C11869z c11869z;
        SkipTimes skipTimes;
        String str;
        Object m7903z;
        C6505n c6505n = this.f8963n.f8638v;
        C2003A9 c2003a9 = this.f8965p;
        String str2 = c2003a9.f7233c;
        c6505n.getClass();
        Media media = this.f8964o;
        AbstractC5444k.m9028h(media, "media");
        int m11354j = C6505n.m11354j(media);
        String str3 = str2.equalsIgnoreCase("dub") ? "dub" : "sub";
        int i8 = c2003a9.f7234d;
        String m11360l = c6505n.m11360l(m11354j, i8, str3);
        C7047n c7047n = AbstractC2257Sc.f8190a;
        C11862s c11862s = (C11862s) c6505n.f26246n;
        int i9 = 0;
        C7045l m12323b = AbstractC2257Sc.f8190a.m12323b(m11360l, 0);
        if (m12323b != null) {
            String str4 = (String) ((C1127I) m12323b.m12317a()).get(1);
            C3591m c3591m = C3591m.f12992p;
            C3591m m5105j = C2792A.m5105j(str4);
            if (m5105j != null) {
                byte[] mo6604r = m5105j.mo6604r();
                byte[] bytes = "otaku-embed-v1".getBytes(AbstractC7034a.f28353b);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                int length = mo6604r.length;
                for (int i10 = 0; i10 < length; i10++) {
                    mo6604r[i10] = (byte) (mo6604r[i10] ^ bytes[i10 % bytes.length]);
                }
                try {
                    Object m19040d = c11862s.m19040d(new String(mo6604r, AbstractC7034a.f28352a));
                    m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                c11869z = (C11869z) m7903z;
                if (c11869z != null) {
                    throw new IllegalStateException(("Zoko has no " + (str2.equalsIgnoreCase("dub") ? "dub" : "sub") + " stream for episode " + i8).toString());
                }
                String m4412b = AbstractC2257Sc.m4412b("src", c11869z);
                if (m4412b != null) {
                    String str5 = AbstractC7056w.m12391I0(m4412b, "http", false) ? m4412b : null;
                    if (str5 != null) {
                        StreamItem streamItem = new StreamItem(str5, "hls", null, null, "https://zokoanime.video/", true, null, null, null, null, false, 0L, null, null, 16128, null);
                        Object obj = c11869z.get("subtitles");
                        Iterable<AbstractC11857n> iterable = obj instanceof C11849f ? (C11849f) obj : null;
                        if (iterable == null) {
                            iterable = C1157z.f3959m;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (AbstractC11857n abstractC11857n : iterable) {
                            C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                            if (c11869z2 != null) {
                                arrayList.add(c11869z2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj2 = arrayList.get(i11);
                            i11++;
                            String m4412b2 = AbstractC2257Sc.m4412b("src", (C11869z) obj2);
                            if (m4412b2 != null && !AbstractC7049p.m12354c1(m4412b2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        List<C11869z> m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C2228Qa(10));
                        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                        for (C11869z c11869z3 : m2324j1) {
                            String m4412b3 = AbstractC2257Sc.m4412b("label", c11869z3);
                            if (m4412b3 != null && (str = AbstractC7049p.m12333E1(m4412b3).toString()) != null) {
                                if (str.length() <= 0) {
                                    str = null;
                                }
                            }
                            str = "Subtitles";
                            String str6 = str;
                            String m4412b4 = AbstractC2257Sc.m4412b("src", c11869z3);
                            if (m4412b4 == null) {
                                m4412b4 = "";
                            }
                            String str7 = m4412b4;
                            ?? r52 = AbstractC2257Sc.f8191b;
                            String m12376y1 = AbstractC7049p.m12376y1(' ', str6, str6);
                            String lowerCase = AbstractC7049p.m12376y1('(', m12376y1, m12376y1).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            String str8 = (String) r52.get(lowerCase);
                            if (str8 == null) {
                                str8 = "und";
                            }
                            arrayList3.add(new SubtitleItem(str7, str6, str8, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null));
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        int size2 = arrayList3.size();
                        while (i9 < size2) {
                            Object obj3 = arrayList3.get(i9);
                            i9++;
                            if (hashSet.add(((SubtitleItem) obj3).getUrl())) {
                                arrayList4.add(obj3);
                            }
                        }
                        List m7871M = AbstractC4759u.m7871M(streamItem);
                        Object obj4 = c11869z.get("skip");
                        C11869z c11869z4 = obj4 instanceof C11869z ? (C11869z) obj4 : null;
                        if (c11869z4 != null) {
                            Object obj5 = c11869z4.get("intro");
                            C11869z c11869z5 = obj5 instanceof C11869z ? (C11869z) obj5 : null;
                            Object obj6 = c11869z4.get("outro");
                            C11869z c11869z6 = obj6 instanceof C11869z ? (C11869z) obj6 : null;
                            skipTimes = new SkipTimes(c11869z5 != null ? AbstractC2257Sc.m4411a("start", c11869z5) : null, c11869z5 != null ? AbstractC2257Sc.m4411a("end", c11869z5) : null, c11869z6 != null ? AbstractC2257Sc.m4411a("start", c11869z6) : null, c11869z6 != null ? AbstractC2257Sc.m4411a("end", c11869z6) : null, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null);
                        }
                        skipTimes = null;
                        return new SourcesResult(m7871M, arrayList4, skipTimes, null, 0L, 16, null);
                    }
                }
                throw new IllegalStateException("Zoko payload carried no stream");
            }
        }
        c11869z = null;
        if (c11869z != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0251, code lost:
    
        if (r4 == null) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0153  */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object, java.util.Map] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m4701n() {
        String m5032I;
        SkipTimes skipTimes;
        String m4600b;
        String str;
        String str2;
        C2770w c2770w = this.f8963n.f8639w;
        C2003A9 c2003a9 = this.f8965p;
        String str3 = c2003a9.f7233c;
        c2770w.getClass();
        Media media = this.f8964o;
        AbstractC5444k.m9028h(media, "media");
        String str4 = str3.equalsIgnoreCase("dub") ? "dub" : "sub";
        StringBuilder m16470x = AbstractC10303E.m16470x("https://ani.pm/api/anime/playback-bootstrap/anilist/", media.getId(), "?ep=");
        int i8 = c2003a9.f7234d;
        m16470x.append(i8);
        m16470x.append("&lang=");
        m16470x.append(str4);
        m16470x.append("&core=0");
        C11869z m5058r = c2770w.m5058r(m16470x.toString());
        if (m5058r == null) {
            throw new IllegalStateException(("ani.pm has no episode " + i8).toString());
        }
        String m5032I2 = C2770w.m5032I("effectiveLanguage", m5058r);
        if (!AbstractC5444k.m9023c(m5032I2, str4)) {
            StringBuilder m8450u = AbstractC5147m.m8450u("ani.pm has no ", i8, str4, " for episode ", " (offers ");
            m8450u.append(m5032I2);
            m8450u.append(")");
            throw new IllegalStateException(m8450u.toString().toString());
        }
        String m5032I3 = C2770w.m5032I("settlarSelection", m5058r);
        if (m5032I3 == null) {
            throw new IllegalStateException("ani.pm offered no selection");
        }
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://ani.pm/api/anime/settlar/session");
        C12504y m19791f = c12504y.m19777d().m19791f();
        m19791f.m19776c("selection", m5032I3);
        m19791f.m19776c("provider", "anipm");
        m19791f.m19776c("ep", String.valueOf(i8));
        m19791f.m19776c("channel", str4);
        m19791f.m19776c("telemetry", "0");
        C11869z m5058r2 = c2770w.m5058r(m19791f.m19777d().f52740i);
        if (m5058r2 == null || (m5032I = C2770w.m5032I("embedUrl", m5058r2)) == null) {
            throw new IllegalStateException("ani.pm session carried no embed");
        }
        C12504y c12504y2 = new C12504y();
        c12504y2.m19782i(null, m5032I);
        String m19793h = c12504y2.m19777d().m19793h("t");
        if (m19793h == null) {
            throw new IllegalStateException("ani.pm embed carried no token");
        }
        C12504y c12504y3 = new C12504y();
        c12504y3.m19782i(null, "https://embed.settlar.io/api/embed/session");
        C12504y m19791f2 = c12504y3.m19777d().m19791f();
        m19791f2.m19776c("t", m19793h);
        C11869z m5058r3 = c2770w.m5058r(m19791f2.m19777d().f52740i);
        if (m5058r3 == null) {
            throw new IllegalStateException("Settlar session refused");
        }
        Object obj = AbstractC2407e1.f8718a;
        Object obj2 = m5058r.get("skip");
        C11869z c11869z = obj2 instanceof C11869z ? (C11869z) obj2 : null;
        if (c11869z != null) {
            Object obj3 = c11869z.get("op");
            C11869z c11869z2 = obj3 instanceof C11869z ? (C11869z) obj3 : null;
            Object obj4 = c11869z.get("ed");
            C11869z c11869z3 = obj4 instanceof C11869z ? (C11869z) obj4 : null;
            SkipTimes skipTimes2 = new SkipTimes(c11869z2 != null ? AbstractC2407e1.m4599a("start", c11869z2) : null, c11869z2 != null ? AbstractC2407e1.m4599a("end", c11869z2) : null, c11869z3 != null ? AbstractC2407e1.m4599a("start", c11869z3) : null, c11869z3 != null ? AbstractC2407e1.m4599a("end", c11869z3) : null, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null);
            if (PipeModelsKt.hasUsableWindow(skipTimes2)) {
                skipTimes = skipTimes2;
                m4600b = AbstractC2407e1.m4600b("source", m5058r3);
                if (m4600b != null) {
                    int i9 = 0;
                    String str5 = AbstractC7056w.m12391I0(m4600b, "https://", false) ? m4600b : null;
                    if (str5 != null) {
                        String m4600b2 = AbstractC2407e1.m4600b("kind", m5058r3);
                        if (m4600b2 == null) {
                            m4600b2 = "hls";
                        }
                        StreamItem streamItem = new StreamItem(str5, m4600b2, null, null, null, true, null, null, null, null, false, 0L, null, null, 16128, null);
                        Object obj5 = m5058r3.get("subtitles");
                        Iterable<AbstractC11857n> iterable = obj5 instanceof C11849f ? (C11849f) obj5 : null;
                        if (iterable == null) {
                            iterable = C1157z.f3959m;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (AbstractC11857n abstractC11857n : iterable) {
                            C11869z c11869z4 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                            if (c11869z4 != null) {
                                arrayList.add(c11869z4);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i10 = 0;
                        while (true) {
                            Object obj6 = AbstractC2407e1.f8718a;
                            if (i10 >= size) {
                                break;
                            }
                            Object obj7 = arrayList.get(i10);
                            i10++;
                            String m4600b3 = AbstractC2407e1.m4600b("url", (C11869z) obj7);
                            if (m4600b3 != null && AbstractC7056w.m12391I0(m4600b3, "https://", false)) {
                                arrayList2.add(obj7);
                            }
                        }
                        List<C11869z> m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C2133K(5));
                        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                        for (C11869z c11869z5 : m2324j1) {
                            String m4600b4 = AbstractC2407e1.m4600b("srclang", c11869z5);
                            if (m4600b4 == null) {
                                m4600b4 = "";
                            }
                            String lowerCase = m4600b4.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            String m4600b5 = AbstractC2407e1.m4600b("url", c11869z5);
                            String str6 = m4600b5 == null ? "" : m4600b5;
                            String m4600b6 = AbstractC2407e1.m4600b("label", c11869z5);
                            if (m4600b6 != null && (str = AbstractC7049p.m12333E1(m4600b6).toString()) != null) {
                                if (str.length() <= 0) {
                                    str = null;
                                }
                            }
                            str = "Subtitles";
                            String str7 = str;
                            String str8 = (String) AbstractC2407e1.f8718a.get(lowerCase);
                            if (str8 == null) {
                                if (lowerCase.length() == 0) {
                                    lowerCase = "und";
                                }
                                str2 = lowerCase;
                            } else {
                                str2 = str8;
                            }
                            arrayList3.add(new SubtitleItem(str6, str7, str2, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null));
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        int size2 = arrayList3.size();
                        while (i9 < size2) {
                            Object obj8 = arrayList3.get(i9);
                            i9++;
                            if (hashSet.add(((SubtitleItem) obj8).getUrl())) {
                                arrayList4.add(obj8);
                            }
                        }
                        return new SourcesResult(AbstractC4759u.m7871M(streamItem), arrayList4, skipTimes, null, 0L, 16, null);
                    }
                }
                throw new IllegalStateException("Settlar session carried no stream");
            }
        }
        skipTimes = null;
        m4600b = AbstractC2407e1.m4600b("source", m5058r3);
        if (m4600b != null) {
        }
        throw new IllegalStateException("Settlar session carried no stream");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d A[SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m4702o() {
        SkipTimes skipTimes;
        SubtitleItem subtitleItem;
        String m19048e;
        String str;
        String str2;
        C2380c2 c2380c2 = this.f8963n.f8640x;
        C2003A9 c2003a9 = this.f8965p;
        String str3 = c2003a9.f7233c;
        c2380c2.getClass();
        Media media = this.f8964o;
        AbstractC5444k.m9028h(media, "media");
        if (str3.equalsIgnoreCase("dub")) {
            throw new IllegalStateException("AnimeOnsen publishes no dub");
        }
        C2312X1 m4522c = c2380c2.m4522c(media);
        int i8 = c2003a9.f7234d;
        if (1 > i8 || i8 > m4522c.f8368b) {
            throw new IllegalStateException(("AnimeOnsen has no episode " + i8).toString());
        }
        C11869z m4521a = c2380c2.m4521a("content/" + m4522c.f8367a + "/video/" + i8);
        if (m4521a == null) {
            throw new IllegalStateException(("AnimeOnsen returned no video payload for episode " + i8).toString());
        }
        C7047n c7047n = AbstractC2299W1.f8329a;
        Object obj = m4521a.get("uri");
        C11869z c11869z = obj instanceof C11869z ? (C11869z) obj : null;
        if (c11869z == null) {
            throw new IllegalStateException("AnimeOnsen video payload carried no uri");
        }
        String m4442e = AbstractC2299W1.m4442e("stream", c11869z);
        if (m4442e != null) {
            String str4 = !AbstractC7049p.m12354c1(m4442e) ? m4442e : null;
            if (str4 != null) {
                Object obj2 = c11869z.get("subtitles");
                Map map = obj2 instanceof C11869z ? (C11869z) obj2 : null;
                if (map == null) {
                    map = C1119A.f3913m;
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    String str5 = (String) entry.getKey();
                    AbstractC11857n abstractC11857n = (AbstractC11857n) entry.getValue();
                    AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                    if (abstractC11841E != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E)) != null) {
                        String str6 = !AbstractC7049p.m12354c1(m19048e) ? m19048e : null;
                        if (str6 != null) {
                            AbstractC5444k.m9028h(str5, "tag");
                            switch (str5.hashCode()) {
                                case 93023412:
                                    if (str5.equals("ar-ME")) {
                                        str2 = "Arabic";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 95406413:
                                    if (str5.equals("de-DE")) {
                                        str2 = "German";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 96598594:
                                    if (str5.equals("en-US")) {
                                        str2 = "English";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 96747053:
                                    if (str5.equals("es-ES")) {
                                        str2 = "Spanish";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 96747252:
                                    if (str5.equals("es-LA")) {
                                        str2 = "Spanish (Latin America)";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 97640813:
                                    if (str5.equals("fr-FR")) {
                                        str2 = "French";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 100471053:
                                    if (str5.equals("it-IT")) {
                                        str2 = "Italian";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 106935481:
                                    if (str5.equals("pt-BR")) {
                                        str2 = "Portuguese (Brazil)";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                case 108812813:
                                    if (str5.equals("ru-RU")) {
                                        str2 = "Russian";
                                        str = str2;
                                        break;
                                    }
                                    str = str5;
                                    break;
                                default:
                                    str = str5;
                                    break;
                            }
                            String lowerCase = AbstractC7049p.m12376y1('-', str5, str5).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            if (AbstractC7049p.m12354c1(lowerCase)) {
                                lowerCase = "und";
                            }
                            subtitleItem = new SubtitleItem(str6, str, lowerCase, "text/x-ssa", "https://www.animeonsen.xyz/", (Map) null, 32, (AbstractC5439f) null);
                            if (subtitleItem == null) {
                                arrayList.add(subtitleItem);
                            }
                        }
                    }
                    subtitleItem = null;
                    if (subtitleItem == null) {
                    }
                }
                List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C1554K(6, new C2133K(10)));
                List m7871M = AbstractC4759u.m7871M(new StreamItem(str4, "dash", "AnimeOnsen", null, "https://www.animeonsen.xyz/", true, null, null, null, null, false, 0L, null, null, 16128, null));
                Object obj3 = m4521a.get("metadata");
                C11869z c11869z2 = obj3 instanceof C11869z ? (C11869z) obj3 : null;
                AbstractC11857n abstractC11857n2 = c11869z2 != null ? (AbstractC11857n) c11869z2.get("episode") : null;
                C11849f c11849f = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
                if (c11849f != null) {
                    Object m2302N0 = AbstractC1147p.m2302N0(1, c11849f);
                    C11869z c11869z3 = m2302N0 instanceof C11869z ? (C11869z) m2302N0 : null;
                    if (c11869z3 != null) {
                        Double m4441d = AbstractC2299W1.m4441d("skipIntro_s", c11869z3);
                        Double m4441d2 = AbstractC2299W1.m4441d("skipIntro_e", c11869z3);
                        if (m4441d != null && m4441d2 != null && m4441d2.doubleValue() > m4441d.doubleValue()) {
                            skipTimes = new SkipTimes(m4441d, m4441d2, (Double) null, (Double) null, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null);
                            return new SourcesResult(m7871M, m2324j1, skipTimes, null, 0L, 16, null);
                        }
                    }
                }
                skipTimes = null;
                return new SourcesResult(m7871M, m2324j1, skipTimes, null, 0L, 16, null);
            }
        }
        throw new IllegalStateException("AnimeOnsen video payload carried no stream");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e4 A[LOOP:4: B:106:0x01e2->B:107:0x01e4, LOOP_END] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m4703p() {
        int i8;
        Object obj;
        String str;
        C2431fb c2431fb;
        String str2;
        ArrayList arrayList;
        String str3;
        int i9;
        ArrayList arrayList2;
        String str4;
        C2501kb c2501kb;
        LinkedHashMap linkedHashMap;
        C2403db c2403db;
        int size;
        int i10;
        C2403db c2403db2;
        C2501kb c2501kb2 = this.f8963n.f8616I;
        C2003A9 c2003a9 = this.f8965p;
        String str5 = c2003a9.f7233c;
        c2501kb2.getClass();
        Media media = this.f8964o;
        AbstractC5444k.m9028h(media, "media");
        String m4734n = c2501kb2.m4734n(media);
        Iterator it = c2501kb2.m4727f(m4734n).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i8 = c2003a9.f7234d;
            if (!hasNext) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C2403db) obj).f8708b == i8) {
                break;
            }
        }
        C2403db c2403db3 = (C2403db) obj;
        if (c2403db3 == null) {
            c2501kb2.f9036e.remove(m4734n);
            Iterator it2 = c2501kb2.m4727f(m4734n).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    c2403db2 = 0;
                    break;
                }
                c2403db2 = it2.next();
                if (((C2403db) c2403db2).f8708b == i8) {
                    break;
                }
            }
            c2403db3 = c2403db2;
        }
        C2403db c2403db4 = c2403db3;
        if (c2403db4 == null) {
            throw new IllegalStateException(AbstractC0165m.m414z("Rift has no episode ", i8, " for this title"));
        }
        String str6 = str5.equalsIgnoreCase("dub") ? "ar_dub" : "ar_sub";
        C5850c c5850c = C2473ib.f8947a;
        List<C2417eb> m4688b = C2473ib.m4688b(str6, c2501kb2.m4730j(m4734n, c2403db4));
        if (m4688b.isEmpty()) {
            throw new C2487jb("Rift carries no Arabic " + str5 + " for episode " + i8);
        }
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str7 = null;
        int i11 = 0;
        for (C2417eb c2417eb : m4688b) {
            int i12 = 6;
            if (arrayList3.size() >= 6) {
                break;
            }
            int i13 = 8;
            if (i11 >= 8 || (str7 != null && !c2417eb.f8756b.equals(str7))) {
                break;
            }
            try {
                str = c2501kb2.m4725d(c2403db4.f8707a, c2417eb.f8755a);
            } catch (InterruptedException e3) {
                throw e3;
            } catch (SocketTimeoutException | Exception unused) {
                str = null;
            } catch (InterruptedIOException e8) {
                throw e8;
            }
            if (str != null) {
                if (AbstractC7049p.m12354c1(str)) {
                    str = null;
                }
                if (str != null) {
                    C5850c c5850c2 = C2473ib.f8947a;
                    ArrayList arrayList4 = c2417eb.f8759e;
                    for (String str8 : arrayList4.isEmpty() ? AbstractC4759u.m7871M("720P") : AbstractC1147p.m2324j1(AbstractC1147p.m2295G0(arrayList4), new C2228Qa(3))) {
                        if (arrayList3.size() >= i12 || i11 >= i13) {
                            break;
                        }
                        int i14 = i11 + 1;
                        try {
                            c2431fb = c2501kb2.m4726e(c2417eb.f8755a, str8, str);
                        } catch (InterruptedIOException e9) {
                            throw e9;
                        } catch (InterruptedException e10) {
                            throw e10;
                        } catch (SocketTimeoutException | Exception unused2) {
                            c2431fb = null;
                        }
                        if (c2431fb != null && (str2 = c2431fb.f8801a) != null) {
                            if (AbstractC7049p.m12354c1(str2)) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                String str9 = AbstractC7049p.m12340O0(str2, ".m3u8", false) ? "hls" : "mp4";
                                C5850c c5850c3 = C2473ib.f8947a;
                                AbstractC5444k.m9028h(str8, "quality");
                                Integer m4689c = C2473ib.m4689c(str8);
                                if (m4689c == null || (str3 = AbstractC0203L.m511l(m4689c.intValue(), "p")) == null) {
                                    if (AbstractC7049p.m12354c1(str8)) {
                                        arrayList = arrayList3;
                                        str3 = null;
                                        i9 = i8;
                                        C2417eb c2417eb2 = c2417eb;
                                        arrayList2 = arrayList;
                                        str4 = str;
                                        c2501kb = c2501kb2;
                                        linkedHashMap = linkedHashMap2;
                                        c2403db = c2403db4;
                                        arrayList2.add(new StreamItem(str2, str9, str3, str5, null, arrayList.isEmpty(), null, C2473ib.m4689c(str8), null, c2431fb.f8802b, false, 0L, null, null, 15616, null));
                                        ArrayList arrayList5 = c2431fb.f8803c;
                                        size = arrayList5.size();
                                        i10 = 0;
                                        while (i10 < size) {
                                            Object obj2 = arrayList5.get(i10);
                                            i10++;
                                            SubtitleItem subtitleItem = (SubtitleItem) obj2;
                                            linkedHashMap.put(subtitleItem.getUrl(), subtitleItem);
                                        }
                                        c2417eb = c2417eb2;
                                        str7 = c2417eb.f8756b;
                                        linkedHashMap2 = linkedHashMap;
                                        arrayList3 = arrayList2;
                                        i11 = i14;
                                        c2501kb2 = c2501kb;
                                        i8 = i9;
                                        c2403db4 = c2403db;
                                        str = str4;
                                        i13 = 8;
                                        i12 = 6;
                                    } else {
                                        str3 = str8;
                                    }
                                }
                                arrayList = arrayList3;
                                i9 = i8;
                                C2417eb c2417eb22 = c2417eb;
                                arrayList2 = arrayList;
                                str4 = str;
                                c2501kb = c2501kb2;
                                linkedHashMap = linkedHashMap2;
                                c2403db = c2403db4;
                                arrayList2.add(new StreamItem(str2, str9, str3, str5, null, arrayList.isEmpty(), null, C2473ib.m4689c(str8), null, c2431fb.f8802b, false, 0L, null, null, 15616, null));
                                ArrayList arrayList52 = c2431fb.f8803c;
                                size = arrayList52.size();
                                i10 = 0;
                                while (i10 < size) {
                                }
                                c2417eb = c2417eb22;
                                str7 = c2417eb.f8756b;
                                linkedHashMap2 = linkedHashMap;
                                arrayList3 = arrayList2;
                                i11 = i14;
                                c2501kb2 = c2501kb;
                                i8 = i9;
                                c2403db4 = c2403db;
                                str = str4;
                                i13 = 8;
                                i12 = 6;
                            }
                        }
                        c2501kb = c2501kb2;
                        c2403db = c2403db4;
                        linkedHashMap = linkedHashMap2;
                        i9 = i8;
                        arrayList2 = arrayList3;
                        str4 = str;
                        linkedHashMap2 = linkedHashMap;
                        arrayList3 = arrayList2;
                        i11 = i14;
                        c2501kb2 = c2501kb;
                        i8 = i9;
                        c2403db4 = c2403db;
                        str = str4;
                        i13 = 8;
                        i12 = 6;
                    }
                }
            }
            linkedHashMap2 = linkedHashMap2;
            arrayList3 = arrayList3;
            c2501kb2 = c2501kb2;
            i8 = i8;
            c2403db4 = c2403db4;
        }
        C2403db c2403db5 = c2403db4;
        LinkedHashMap linkedHashMap3 = linkedHashMap2;
        int i15 = i8;
        ArrayList arrayList6 = arrayList3;
        if (arrayList6.isEmpty()) {
            throw new C2487jb(AbstractC10303E.m16467u(i15, "Rift returned no playable stream for episode "));
        }
        C5850c c5850c4 = C2473ib.f8947a;
        C2445gb c2445gb = c2403db5.f8709c;
        C2445gb c2445gb2 = c2403db5.f8710d;
        SkipTimes skipTimes = (c2445gb == null && c2445gb2 == null) ? null : new SkipTimes(c2445gb != null ? Double.valueOf(c2445gb.f8861a) : null, c2445gb != null ? Double.valueOf(c2445gb.f8862b) : null, c2445gb2 != null ? Double.valueOf(c2445gb2.f8861a) : null, c2445gb2 != null ? Double.valueOf(c2445gb2.f8862b) : null, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null);
        SkipTimes skipTimes2 = (skipTimes == null || !PipeModelsKt.hasUsableWindow(skipTimes)) ? null : skipTimes;
        Collection values = linkedHashMap3.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        return new SourcesResult(arrayList6, AbstractC1147p.m2332r1(values), skipTimes2, null, 0L, 16, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:245:0x0443, code lost:
    
        if (r7 == null) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x04a6, code lost:
    
        if (r2 == null) goto L279;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x048b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v64, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.lang.Object] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        Object obj;
        StreamItem copy;
        String m4896g;
        String m4896g2;
        String str;
        int i8;
        Object obj2;
        StreamItem copy2;
        List list;
        int i9;
        Object obj3;
        StreamItem streamItem;
        StreamItem copy3;
        Object obj4;
        Object obj5;
        C2144Ka c2144Ka;
        int i10;
        Object obj6;
        C2118Ic c2118Ic;
        C2132Jc c2132Jc;
        Object obj7;
        String str2;
        ArrayList arrayList;
        int i11;
        SubtitleItem subtitleItem;
        Object m7903z;
        Object obj8;
        boolean z8;
        int i12;
        Iterator it;
        boolean hasNext;
        int i13;
        Object obj9;
        C2532n0 c2532n0;
        String m8906S;
        Integer episode;
        Media media = this.f8964o;
        C2003A9 c2003a9 = this.f8965p;
        C2382c4 c2382c4 = this.f8963n;
        int i14 = 1;
        switch (this.f8962m) {
            case 0:
                C2434g0 c2434g0 = c2382c4.f8628l;
                String str3 = c2003a9.f7233c;
                c2434g0.getClass();
                AbstractC5444k.m9028h(media, "media");
                ConcurrentHashMap concurrentHashMap = c2434g0.f8814g;
                String str4 = (String) concurrentHashMap.get(Integer.valueOf(media.getId()));
                if (str4 == null) {
                    str4 = c2434g0.m4637n(str3, media).f8192a;
                    concurrentHashMap.put(Integer.valueOf(media.getId()), str4);
                }
                int i15 = c2003a9.f7234d;
                return c2434g0.m4640q(c2434g0.m4635i(str4, i15, str3), str3, i15);
            case 1:
                C0064d0 c0064d0 = c2382c4.f8641y;
                String str5 = c2003a9.f7233c;
                c0064d0.getClass();
                AbstractC5444k.m9028h(media, "media");
                C2687y1 m210f = c0064d0.m210f(media);
                int i16 = c2003a9.f7234d;
                if (!m210f.f9620b.contains(Integer.valueOf(i16))) {
                    throw new IllegalStateException(("AnimeAV1 has no episode " + i16).toString());
                }
                boolean equalsIgnoreCase = str5.equalsIgnoreCase("dub");
                List list2 = AbstractC2659w1.f9521a;
                C11869z m209e = c0064d0.m209e("media/" + m210f.f9619a + "/" + i16, new C0911j[0]);
                String str6 = equalsIgnoreCase ? "DUB" : "SUB";
                Object obj10 = m209e.get("embeds");
                C11869z c11869z = obj10 instanceof C11869z ? (C11869z) obj10 : null;
                AbstractC11857n abstractC11857n = c11869z != null ? (AbstractC11857n) c11869z.get(str6) : null;
                List list3 = abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null;
                List list4 = C1157z.f3959m;
                if (list3 == null) {
                    list3 = list4;
                }
                ArrayList arrayList2 = new ArrayList();
                for (AbstractC11857n abstractC11857n2 : list3) {
                    C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                    C2631u1 c2631u1 = (c11869z2 == null || (m4896g = AbstractC2659w1.m4896g("server", c11869z2)) == null || (m4896g2 = AbstractC2659w1.m4896g("url", c11869z2)) == null) ? null : new C2631u1(m4896g, m4896g2);
                    if (c2631u1 != null) {
                        arrayList2.add(c2631u1);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i17 = 0;
                while (i17 < size) {
                    Object obj11 = arrayList2.get(i17);
                    i17++;
                    List list5 = AbstractC2659w1.f9521a;
                    if (AbstractC2659w1.m4890a(((C2631u1) obj11).f9446a) != Integer.MAX_VALUE) {
                        arrayList3.add(obj11);
                    }
                }
                C6911v m12210w0 = AbstractC6904o.m12210w0(AbstractC1147p.m2292D0(AbstractC1147p.m2324j1(arrayList3, new C2133K(6))), new C2673x1(c0064d0, equalsIgnoreCase, 0));
                Iterator it2 = m12210w0.f27721a.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = m12210w0.f27722b.mo350c(it2.next());
                        if (!((List) obj).isEmpty()) {
                        }
                    } else {
                        obj = null;
                    }
                }
                List list6 = (List) obj;
                if (list6 == null) {
                    list6 = list4;
                }
                List list7 = list6;
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list7, 10));
                int i18 = 0;
                for (Object obj12 : list7) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    copy = r23.copy((r32 & 1) != 0 ? r23.url : null, (r32 & 2) != 0 ? r23.type : null, (r32 & 4) != 0 ? r23.quality : null, (r32 & 8) != 0 ? r23.audio : null, (r32 & 16) != 0 ? r23.referer : null, (r32 & 32) != 0 ? r23.isActive : i18 == 0, (r32 & 64) != 0 ? r23.width : null, (r32 & 128) != 0 ? r23.height : null, (r32 & 256) != 0 ? r23.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r23.headers : null, (r32 & 1024) != 0 ? r23.avoidCronet : false, (r32 & 2048) != 0 ? r23.clipStartMs : 0L, (r32 & 4096) != 0 ? r23.clipEndMs : null, (r32 & 8192) != 0 ? ((StreamItem) obj12).verifiedFile : null);
                    arrayList4.add(copy);
                    i18 = i19;
                }
                if (!arrayList4.isEmpty()) {
                    return new SourcesResult(arrayList4, list4, null, null, 0L, 16, null);
                }
                throw new IllegalStateException(("AnimeAV1 offered no resolvable host for episode " + i16 + " (" + AbstractC1147p.m2306R0(arrayList2, null, null, null, 0, null, new C2601s(17), 31) + ")").toString());
            case 2:
                C6491A c6491a = c2382c4.f8642z;
                c6491a.getClass();
                AbstractC5444k.m9028h(media, "media");
                C2450h2 m11293e = c6491a.m11293e(media);
                int i20 = c2003a9.f7234d;
                String str7 = (String) m11293e.f8879b.get(Integer.valueOf(i20));
                if (str7 == null) {
                    throw new IllegalStateException(AbstractC0165m.m414z("AnimeKhor episode ", i20, " is not in the catalog"));
                }
                C7047n c7047n = AbstractC2436g2.f8821a;
                String m11305v = c6491a.m11305v(str7);
                C7045l m12323b = AbstractC2436g2.f8827g.m12323b(m11305v, 0);
                if (m12323b != null) {
                    int m12349X0 = AbstractC7049p.m12349X0(m11305v, "</select>", m12323b.m12318b().f25936n + 1, true);
                    Integer valueOf = Integer.valueOf(m12349X0);
                    if (m12349X0 < 0) {
                        valueOf = null;
                    }
                    str = m11305v.substring(m12323b.m12318b().f25936n + 1, valueOf != null ? valueOf.intValue() : m11305v.length());
                    AbstractC5444k.m9027g(str, "substring(...)");
                } else {
                    str = "";
                }
                List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC2436g2.f8828h, str), new C2601s(29)), new C2394d2(0)));
                boolean isEmpty = m12199B0.isEmpty();
                C1157z c1157z = C1157z.f3959m;
                if (isEmpty) {
                    String m4647b = AbstractC2436g2.m4647b(m11305v);
                    m12199B0 = m4647b != null ? AbstractC4759u.m7871M(new C2408e2(AbstractC2436g2.m4646a(m4647b), m4647b)) : null;
                    if (m12199B0 == null) {
                        m12199B0 = c1157z;
                    }
                }
                if (m12199B0.isEmpty()) {
                    throw new IllegalStateException(AbstractC0165m.m414z("AnimeKhor episode ", i20, " has no playable mirrors"));
                }
                List list8 = m12199B0;
                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list8, 10));
                int i21 = 0;
                for (Object obj13 : list8) {
                    int i22 = i21 + 1;
                    if (i21 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C2408e2 c2408e2 = (C2408e2) obj13;
                    String str8 = str7;
                    arrayList5.add(new StreamItem(c2408e2.f8720b, "embed", c2408e2.f8719a, null, str8, i21 == 0, null, null, null, null, false, 0L, null, null, 16128, null));
                    i21 = i22;
                    str7 = str8;
                }
                return new SourcesResult(arrayList5, c1157z, null, null, 0L, 16, null);
            case 3:
                C2177N1 c2177n1 = c2382c4.f8609B;
                c2177n1.getClass();
                AbstractC5444k.m9028h(media, "media");
                C2062Ec m4331c = c2177n1.m4331c(media);
                Iterator it3 = m4331c.f7494c.iterator();
                while (true) {
                    boolean hasNext2 = it3.hasNext();
                    i8 = c2003a9.f7234d;
                    if (hasNext2) {
                        obj2 = it3.next();
                        if (((C2712zc) obj2).f9695a == i8) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C2712zc c2712zc = (C2712zc) obj2;
                if (c2712zc == null) {
                    throw new IllegalStateException(AbstractC0165m.m414z("ToonHub episode ", i8, " is not in the catalog"));
                }
                List list9 = c2712zc.f9696b;
                if (list9.isEmpty()) {
                    throw new IllegalStateException(AbstractC0165m.m414z("ToonHub episode ", i8, " has no playable mirrors"));
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj14 : list9) {
                    C7047n c7047n2 = C2048Dc.f7424a;
                    if (C2048Dc.m4216b(((C2020Bc) obj14).f7315a)) {
                        arrayList6.add(obj14);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                int size2 = arrayList6.size();
                int i23 = 0;
                while (true) {
                    List list10 = C1157z.f3959m;
                    if (i23 >= size2) {
                        List m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12212y0(AbstractC1147p.m2292D0(arrayList7), AbstractC6904o.m12210w0(new C6898i(new C6898i(AbstractC1147p.m2292D0(list9), false, new C2171M9(19)), false, new C2171M9(20)), new C0163k(c2177n1, 7, m4331c))), C2076Fc.f7550t));
                        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(m12199B02, 10));
                        int i24 = 0;
                        for (Object obj15 : m12199B02) {
                            int i25 = i24 + 1;
                            if (i24 < 0) {
                                AbstractC1148q.m2353p0();
                                throw null;
                            }
                            copy2 = r23.copy((r32 & 1) != 0 ? r23.url : null, (r32 & 2) != 0 ? r23.type : null, (r32 & 4) != 0 ? r23.quality : null, (r32 & 8) != 0 ? r23.audio : null, (r32 & 16) != 0 ? r23.referer : null, (r32 & 32) != 0 ? r23.isActive : i24 == 0, (r32 & 64) != 0 ? r23.width : null, (r32 & 128) != 0 ? r23.height : null, (r32 & 256) != 0 ? r23.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r23.headers : null, (r32 & 1024) != 0 ? r23.avoidCronet : false, (r32 & 2048) != 0 ? r23.clipStartMs : 0L, (r32 & 4096) != 0 ? r23.clipEndMs : null, (r32 & 8192) != 0 ? ((StreamItem) obj15).verifiedFile : null);
                            arrayList8.add(copy2);
                            i24 = i25;
                        }
                        if (arrayList8.isEmpty()) {
                            throw new IllegalStateException(AbstractC0165m.m414z("ToonHub episode ", i8, " has no playable mirrors"));
                        }
                        return new SourcesResult(arrayList8, list10, null, null, 0L, 16, null);
                    }
                    int i26 = i23 + 1;
                    try {
                        list = c2177n1.m4335h(((C2020Bc) arrayList6.get(i23)).f7315a, m4331c.f7493b);
                    } catch (Throwable th) {
                        list = AbstractC4759u.m7903z(th);
                    }
                    Throwable m1988a = C0914m.m1988a(list);
                    if (m1988a != null) {
                        AbstractC10303E.m16440D("ToonHub watch page failed ep=", i8, C3057n0.f11008a, m1988a);
                    }
                    if (!(list instanceof C0913l)) {
                        list10 = list;
                    }
                    AbstractC1154w.m2361v0(arrayList7, list10);
                    i23 = i26;
                }
            case 4:
                C2241Ra c2241Ra = c2382c4.f8610C;
                c2241Ra.getClass();
                AbstractC5444k.m9028h(media, "media");
                Iterator it4 = c2241Ra.m4395c(media).f8007b.iterator();
                while (true) {
                    boolean hasNext3 = it4.hasNext();
                    i9 = c2003a9.f7234d;
                    if (hasNext3) {
                        obj3 = it4.next();
                        if (((C2116Ia) obj3).f7669a == i9) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                C2116Ia c2116Ia = (C2116Ia) obj3;
                if (c2116Ia == null) {
                    throw new IllegalStateException(AbstractC0165m.m414z("RareAnimes episode ", i9, " is not in the catalog"));
                }
                Map map = c2116Ia.f7670b;
                ArrayList arrayList9 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    String str9 = (String) entry.getKey();
                    List list11 = (List) entry.getValue();
                    C7047n c7047n3 = C2158La.f7839a;
                    AbstractC5444k.m9028h(list11, "links");
                    List list12 = list11;
                    Iterator it5 = list12.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            obj4 = it5.next();
                            if (AbstractC7049p.m12340O0(C2158La.m4303d(((C2144Ka) obj4).f7773b), "multiquality", false)) {
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    C2144Ka c2144Ka2 = (C2144Ka) obj4;
                    if (c2144Ka2 == null) {
                        Iterator it6 = list12.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                obj5 = it6.next();
                                if (AbstractC7049p.m12340O0(C2158La.m4303d(((C2144Ka) obj5).f7773b), "multquality", false)) {
                                }
                            } else {
                                obj5 = null;
                            }
                        }
                        c2144Ka2 = (C2144Ka) obj5;
                        if (c2144Ka2 == null) {
                            Iterator it7 = list12.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    c2144Ka = it7.next();
                                    if (AbstractC7049p.m12340O0(((C2144Ka) c2144Ka).f7773b, "watch", true)) {
                                    }
                                } else {
                                    c2144Ka = 0;
                                }
                            }
                            c2144Ka2 = c2144Ka;
                            if (c2144Ka2 == null) {
                                c2144Ka2 = (C2144Ka) AbstractC1147p.m2301M0(list11);
                            }
                        }
                    }
                    C0911j c0911j = c2144Ka2 != null ? new C0911j(str9, c2144Ka2) : null;
                    if (c0911j != null) {
                        arrayList9.add(c0911j);
                    }
                }
                ArrayList m2297I0 = AbstractC1147p.m2297I0(c2241Ra.m4398g(AbstractC1147p.m2324j1(arrayList9, new C2133K(28)), 3, 6000L, new C2172Ma(c2241Ra, i9, 0)));
                if (m2297I0.isEmpty()) {
                    throw new IllegalStateException(AbstractC0165m.m414z("RareAnimes episode ", i9, " has no playable streams"));
                }
                int size3 = m2297I0.size();
                int i27 = 0;
                while (true) {
                    if (i27 < size3) {
                        ?? r3 = m2297I0.get(i27);
                        i27++;
                        if (AbstractC7056w.m12384B0(((StreamItem) r3).getAudio(), "Hindi", true)) {
                            streamItem = r3;
                        }
                    } else {
                        streamItem = null;
                    }
                }
                StreamItem streamItem2 = streamItem;
                if (streamItem2 == null) {
                    streamItem2 = (StreamItem) AbstractC1147p.m2299K0(m2297I0);
                }
                ArrayList arrayList10 = new ArrayList(AbstractC1149r.m2354q0(m2297I0, 10));
                int size4 = m2297I0.size();
                int i28 = 0;
                while (i28 < size4) {
                    Object obj16 = m2297I0.get(i28);
                    i28++;
                    StreamItem streamItem3 = (StreamItem) obj16;
                    copy3 = streamItem3.copy((r32 & 1) != 0 ? streamItem3.url : null, (r32 & 2) != 0 ? streamItem3.type : null, (r32 & 4) != 0 ? streamItem3.quality : null, (r32 & 8) != 0 ? streamItem3.audio : null, (r32 & 16) != 0 ? streamItem3.referer : null, (r32 & 32) != 0 ? streamItem3.isActive : streamItem3 == streamItem2, (r32 & 64) != 0 ? streamItem3.width : null, (r32 & 128) != 0 ? streamItem3.height : null, (r32 & 256) != 0 ? streamItem3.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem3.headers : null, (r32 & 1024) != 0 ? streamItem3.avoidCronet : false, (r32 & 2048) != 0 ? streamItem3.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem3.clipEndMs : null, (r32 & 8192) != 0 ? streamItem3.verifiedFile : null);
                    arrayList10.add(copy3);
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList11 = new ArrayList();
                int size5 = arrayList10.size();
                int i29 = 0;
                while (i29 < size5) {
                    Object obj17 = arrayList10.get(i29);
                    i29++;
                    if (hashSet.add(((StreamItem) obj17).getUrl())) {
                        arrayList11.add(obj17);
                    }
                }
                return new SourcesResult(arrayList11, C1157z.f3959m, null, null, 0L, 16, null);
            case 5:
                C6491A c6491a2 = c2382c4.f8611D;
                String str10 = c2003a9.f7233c;
                c6491a2.getClass();
                AbstractC5444k.m9028h(media, "media");
                C2174Mc m11294f = c6491a2.m11294f(media);
                ArrayList arrayList12 = m11294f.f7913b;
                int size6 = arrayList12.size();
                int i30 = 0;
                while (true) {
                    i10 = c2003a9.f7234d;
                    if (i30 < size6) {
                        obj6 = arrayList12.get(i30);
                        i30 += i14;
                        if (((C2104Hc) obj6).f7624a != i10) {
                            i14 = 1;
                        }
                    } else {
                        obj6 = null;
                    }
                }
                C2104Hc c2104Hc = (C2104Hc) obj6;
                C1157z c1157z2 = C1157z.f3959m;
                if (c2104Hc == null) {
                    List<C2160Lc> list13 = m11294f.f7912a;
                    if (list13.size() >= 2) {
                        List list14 = list13;
                        if (!(list14 instanceof Collection) || !list14.isEmpty()) {
                            Iterator it8 = list14.iterator();
                            while (it8.hasNext()) {
                                Integer num = ((C2160Lc) it8.next()).f7856d;
                                if ((num != null ? num.intValue() : 0) <= 0) {
                                    z8 = true;
                                    if (!z8) {
                                        int i31 = 1;
                                        for (C2160Lc c2160Lc : list13) {
                                            Integer num2 = c2160Lc.f7856d;
                                            AbstractC5444k.m9025e(num2);
                                            int intValue = num2.intValue() + i31;
                                            if (i31 <= i10 && i10 <= intValue + (-1)) {
                                                if (c2160Lc != null) {
                                                    c2104Hc = null;
                                                } else {
                                                    try {
                                                        m7903z = (List) c6491a2.m11278L(c2160Lc, 8).f3268m;
                                                    } catch (Throwable th2) {
                                                        m7903z = AbstractC4759u.m7903z(th2);
                                                    }
                                                    if (m7903z instanceof C0913l) {
                                                        m7903z = c1157z2;
                                                    }
                                                    Iterator it9 = ((Iterable) m7903z).iterator();
                                                    while (true) {
                                                        if (it9.hasNext()) {
                                                            obj8 = it9.next();
                                                            if (((C2104Hc) obj8).f7624a == i10) {
                                                            }
                                                        } else {
                                                            obj8 = null;
                                                        }
                                                    }
                                                    c2104Hc = (C2104Hc) obj8;
                                                }
                                                if (c2104Hc == null) {
                                                    throw new IllegalStateException(AbstractC0165m.m414z("UniqueStream episode ", i10, " is not in the catalog"));
                                                }
                                            } else {
                                                i31 = intValue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z8 = false;
                        if (!z8) {
                        }
                    }
                    c2160Lc = null;
                    if (c2160Lc != null) {
                    }
                    if (c2104Hc == null) {
                    }
                }
                C2104Hc c2104Hc2 = c2104Hc;
                String str11 = str10.equals("dub") ? "en-US" : "ja-JP";
                AbstractC11857n m19040d = ((C11862s) c6491a2.f26215o).m19040d(c6491a2.m11305v("https://anime.uniquestream.net/api/v1/episode/" + c2104Hc2.f7625b + "/media/hls/" + str11));
                C11869z c11869z3 = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                if (c11869z3 != null) {
                    Object obj18 = c11869z3.get("hls");
                    C11869z c11869z4 = obj18 instanceof C11869z ? (C11869z) obj18 : null;
                    if (c11869z4 != null) {
                        String m8094a0 = AbstractC4881d.m8094a0("media_id", c11869z3);
                        if (m8094a0 == null || AbstractC7049p.m12354c1(m8094a0)) {
                            m8094a0 = null;
                        }
                        String m8094a02 = AbstractC4881d.m8094a0("playlist", c11869z4);
                        if (m8094a02 == null || AbstractC7049p.m12354c1(m8094a02)) {
                            m8094a02 = null;
                        }
                        Object obj19 = c11869z4.get("hard_subs");
                        Iterable iterable = obj19 instanceof C11849f ? (C11849f) obj19 : null;
                        if (iterable == null) {
                            iterable = c1157z2;
                        }
                        ArrayList arrayList13 = new ArrayList();
                        Iterator it10 = iterable.iterator();
                        while (it10.hasNext()) {
                            AbstractC11857n abstractC11857n3 = (AbstractC11857n) it10.next();
                            Iterator it11 = it10;
                            C11869z c11869z5 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                            if (c11869z5 != null) {
                                arrayList13.add(c11869z5);
                            }
                            it10 = it11;
                        }
                        int size7 = arrayList13.size();
                        int i32 = 0;
                        while (true) {
                            if (i32 < size7) {
                                obj7 = arrayList13.get(i32);
                                int i33 = i32 + 1;
                                int i34 = size7;
                                if (!AbstractC5444k.m9023c(AbstractC4881d.m8094a0("locale", (C11869z) obj7), "en-US")) {
                                    size7 = i34;
                                    i32 = i33;
                                }
                            } else {
                                obj7 = null;
                            }
                        }
                        C11869z c11869z6 = (C11869z) obj7;
                        if (c11869z6 == null || (str2 = AbstractC4881d.m8094a0("playlist", c11869z6)) == null || AbstractC7049p.m12354c1(str2)) {
                            str2 = null;
                        }
                        Object obj20 = c11869z4.get("subtitles");
                        Iterable<AbstractC11857n> iterable2 = obj20 instanceof C11849f ? (C11849f) obj20 : null;
                        if (iterable2 == null) {
                            iterable2 = c1157z2;
                        }
                        ArrayList arrayList14 = new ArrayList();
                        for (AbstractC11857n abstractC11857n4 : iterable2) {
                            C11869z c11869z7 = abstractC11857n4 instanceof C11869z ? (C11869z) abstractC11857n4 : null;
                            if (c11869z7 != null) {
                                arrayList14.add(c11869z7);
                            }
                        }
                        ArrayList arrayList15 = new ArrayList();
                        int size8 = arrayList14.size();
                        int i35 = 0;
                        while (i35 < size8) {
                            Object obj21 = arrayList14.get(i35);
                            i35++;
                            C11869z c11869z8 = (C11869z) obj21;
                            String m8094a03 = AbstractC4881d.m8094a0("url", c11869z8);
                            if (m8094a03 != null) {
                                String str12 = !AbstractC7049p.m12354c1(m8094a03) ? m8094a03 : null;
                                if (str12 != null) {
                                    arrayList = arrayList14;
                                    String m8094a04 = AbstractC4881d.m8094a0("language", c11869z8);
                                    if (m8094a04 != null) {
                                        if (AbstractC7049p.m12354c1(m8094a04)) {
                                            m8094a04 = null;
                                            break;
                                        }
                                    }
                                    m8094a04 = "Subtitle";
                                    i11 = size8;
                                    String str13 = m8094a04;
                                    String lowerCase = AbstractC7049p.m12376y1('-', m8094a04, m8094a04).toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                    String m8094a05 = AbstractC4881d.m8094a0("mimeType", c11869z8);
                                    subtitleItem = new SubtitleItem(str12, str13, lowerCase, (m8094a05 == null || AbstractC7049p.m12354c1(m8094a05)) ? null : m8094a05, (String) null, (Map) null, 48, (AbstractC5439f) null);
                                    if (subtitleItem == null) {
                                        arrayList15.add(subtitleItem);
                                    }
                                    arrayList14 = arrayList;
                                    size8 = i11;
                                }
                            }
                            arrayList = arrayList14;
                            i11 = size8;
                            subtitleItem = null;
                            if (subtitleItem == null) {
                            }
                            arrayList14 = arrayList;
                            size8 = i11;
                        }
                        c2118Ic = new C2118Ic(m8094a0, m8094a02, str2, arrayList15);
                        if (c2118Ic != null) {
                            String upperCase = str10.toUpperCase(Locale.ROOT);
                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                            throw new IllegalStateException(("UniqueStream episode " + i10 + " has no " + upperCase + " stream ready").toString());
                        }
                        boolean equals = str10.equals("dub");
                        ArrayList arrayList16 = c2118Ic.f7675d;
                        String str14 = c2118Ic.f7674c;
                        String str15 = c2118Ic.f7673b;
                        if (equals) {
                            if (str15 != null) {
                                str14 = str15;
                            }
                            c2132Jc = new C2132Jc(str14, arrayList16, str15 == null);
                        } else if (str15 != null && !arrayList16.isEmpty()) {
                            c2132Jc = new C2132Jc(str15, arrayList16, false);
                        } else if (str14 != null) {
                            c2132Jc = new C2132Jc(str14, c1157z2, true);
                        } else {
                            if (str15 != null) {
                                c2132Jc = new C2132Jc(str15, arrayList16, false);
                            }
                            c2132Jc = null;
                        }
                        if (c2132Jc == null) {
                            throw new IllegalStateException(AbstractC0165m.m414z("UniqueStream episode ", i10, " has no playable HLS stream"));
                        }
                        String str16 = c2118Ic.f7672a;
                        return new SourcesResult(AbstractC4759u.m7871M(new StreamItem(c2132Jc.f7718a, "hls", "auto", str10, null, true, null, null, str16 != null ? "uniquestream:".concat(str16) : null, null, false, 0L, null, null, 15872, null)), c2132Jc.m4279a(), null, null, 0L, 16, null);
                    }
                }
                c2118Ic = null;
                if (c2118Ic != null) {
                }
                break;
            case 6:
                return m4695f();
            case 7:
                return m4696g();
            case 8:
                return m4697h();
            case 9:
                return m4698j();
            case 10:
                return m4699k();
            case 11:
                return c2382c4.f8637u.m4679c(media, c2003a9.m4158b(), c2003a9.m4159c());
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return m4700m();
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return m4701n();
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return m4702o();
            case AbstractC12295c.f51960e /* 15 */:
                return m4703p();
            default:
                C2588r0 c2588r0 = c2382c4.f8631o;
                String str17 = c2003a9.f7233c;
                c2588r0.getClass();
                AbstractC5444k.m9028h(media, "media");
                List m4824c = c2588r0.m4824c(c2588r0.m4827g(media));
                ArrayList arrayList17 = new ArrayList(AbstractC1149r.m2354q0(m4824c, 10));
                Iterator it12 = m4824c.iterator();
                while (it12.hasNext()) {
                    arrayList17.add(Integer.valueOf(((C2532n0) it12.next()).f9133b));
                }
                if (AbstractC5444k.m9023c(media.getStatus(), "RELEASING")) {
                    NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
                    if (((nextAiringEpisode == null || (episode = nextAiringEpisode.getEpisode()) == null) ? 0 : episode.intValue()) > 1) {
                        NextAiringEpisode nextAiringEpisode2 = media.getNextAiringEpisode();
                        AbstractC5444k.m9025e(nextAiringEpisode2);
                        Integer episode2 = nextAiringEpisode2.getEpisode();
                        AbstractC5444k.m9025e(episode2);
                        i12 = episode2.intValue() - 1;
                        int m8889A = AbstractC5427e.m8889A(i12, arrayList17);
                        it = m4824c.iterator();
                        while (true) {
                            hasNext = it.hasNext();
                            i13 = c2003a9.f7234d;
                            if (hasNext) {
                                obj9 = null;
                            } else {
                                obj9 = it.next();
                                if (((C2532n0) obj9).f9133b == i13 + m8889A) {
                                }
                            }
                        }
                        c2532n0 = (C2532n0) obj9;
                        if (c2532n0 != null) {
                            throw new IllegalStateException(AbstractC0165m.m414z("AniDB App episode ", i13, " was not found"));
                        }
                        C2546o0 m8903P = AbstractC5427e.m8903P(str17, c2588r0.m4828h(c2532n0));
                        if (m8903P == null) {
                            String upperCase2 = str17.toUpperCase(Locale.ROOT);
                            AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
                            throw new IllegalStateException(("AniDB App episode " + i13 + " has no " + upperCase2 + " source").toString());
                        }
                        AbstractC11857n m19040d2 = c2588r0.f9313b.m19040d(c2588r0.m4826f("episode/" + m8903P.f9192b + "/iframe"));
                        AbstractC5444k.m9028h(m19040d2, "root");
                        C11869z c11869z9 = m19040d2 instanceof C11869z ? (C11869z) m19040d2 : null;
                        String str18 = (c11869z9 == null || (m8906S = AbstractC5427e.m8906S("link", c11869z9)) == null || !AbstractC7056w.m12391I0(m8906S, "http", false)) ? null : m8906S;
                        if (str18 != null) {
                            return new SourcesResult(AbstractC4759u.m7871M(new StreamItem(str18, "hls", m8903P.f9191a.equals("dub") ? "AniDB App English" : "AniDB App Japanese", str17, null, true, null, null, null, null, false, 0L, null, null, 16128, null)), C1157z.f3959m, null, null, 0L, 16, null);
                        }
                        throw new IllegalStateException(AbstractC0165m.m414z("AniDB App episode ", i13, " returned no direct HLS stream"));
                    }
                }
                Integer episodes = media.getEpisodes();
                if ((episodes != null ? episodes.intValue() : 0) > 0) {
                    Integer episodes2 = media.getEpisodes();
                    AbstractC5444k.m9025e(episodes2);
                    i12 = episodes2.intValue();
                } else {
                    i12 = AbstractC5444k.m9023c(media.getFormat(), "MOVIE") ? 1 : 0;
                }
                int m8889A2 = AbstractC5427e.m8889A(i12, arrayList17);
                it = m4824c.iterator();
                while (true) {
                    hasNext = it.hasNext();
                    i13 = c2003a9.f7234d;
                    if (hasNext) {
                    }
                }
                c2532n0 = (C2532n0) obj9;
                if (c2532n0 != null) {
                }
                break;
        }
    }
}
