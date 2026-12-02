package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p005A4.AbstractC0165m;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p050F6.C1157z;
import p066H4.C1471x;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.util.concurrent.ConcurrentHashMap;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p414v7.C11589d0;
import p449z7.C12470D;

/* renamed from: K4.h6 */
/* loaded from: classes.dex */
public final class C2454h6 {

    /* renamed from: d */
    public static final List f8894d = AbstractC1148q.m2345h0("en-manga-sitemap-1.xml", "en-manga-sitemap-2.xml");

    /* renamed from: a */
    public final C12470D f8895a;

    /* renamed from: b */
    public final C0358t f8896b;

    /* renamed from: c */
    public final ConcurrentHashMap f8897c = new ConcurrentHashMap();

    public C2454h6(C12470D c12470d, C0358t c0358t) {
        this.f8895a = c12470d;
        this.f8896b = c0358t;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0089 -> B:12:0x008c). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4663a(C2454h6 c2454h6, AbstractC3097c abstractC3097c) {
        C2398d6 c2398d6;
        int i8;
        Iterator it;
        Collection collection;
        Object m7903z;
        c2454h6.getClass();
        if (abstractC3097c instanceof C2398d6) {
            c2398d6 = (C2398d6) abstractC3097c;
            int i9 = c2398d6.f8689v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2398d6.f8689v = i9 - Integer.MIN_VALUE;
                Object obj = c2398d6.f8687t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2398d6.f8689v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    List list = f8894d;
                    ArrayList arrayList = new ArrayList();
                    it = list.iterator();
                    collection = arrayList;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C2384c6 c2384c6 = c2398d6.f8686s;
                    String str = c2398d6.f8685r;
                    it = c2398d6.f8684q;
                    collection = c2398d6.f8683p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    c2384c6.getClass();
                    m7903z = C2384c6.m4581c((String) obj);
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("Hentai Haven sitemap " + str + " failed", m1988a);
                    }
                    C1157z c1157z = C1157z.f3959m;
                    if (m7903z instanceof C0913l) {
                        m7903z = c1157z;
                    }
                    AbstractC1154w.m2361v0(collection, (Iterable) m7903z);
                    if (it.hasNext()) {
                        str = (String) it.next();
                        c2384c6 = C2384c6.f8644a;
                        c2398d6.f8683p = collection;
                        c2398d6.f8684q = it;
                        c2398d6.f8685r = str;
                        c2398d6.f8686s = c2384c6;
                        c2398d6.f8689v = 1;
                        obj = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new C1471x("https://hentaihaven.xxx/" + str, 2, c2454h6), c2398d6);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        c2384c6.getClass();
                        m7903z = C2384c6.m4581c((String) obj);
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 != null) {
                        }
                        C1157z c1157z2 = C1157z.f3959m;
                        if (m7903z instanceof C0913l) {
                        }
                        AbstractC1154w.m2361v0(collection, (Iterable) m7903z);
                        if (it.hasNext()) {
                            List m2295G0 = AbstractC1147p.m2295G0((List) collection);
                            AbstractC10303E.m16439C("HentaiHaven catalogue downloaded series=", m2295G0.size(), C3057n0.f11008a);
                            return m2295G0;
                        }
                    }
                }
            }
        }
        c2398d6 = new C2398d6(c2454h6, abstractC3097c);
        Object obj2 = c2398d6.f8687t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2398d6.f8689v;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0043, code lost:
    
        if (r9 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4664b(Media media, AbstractC3097c abstractC3097c) {
        C2412e6 c2412e6;
        int i8;
        String str;
        String str2;
        C2384c6 c2384c6;
        Set m4579a;
        if (abstractC3097c instanceof C2412e6) {
            c2412e6 = (C2412e6) abstractC3097c;
            int i9 = c2412e6.f8743t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2412e6.f8743t = i9 - Integer.MIN_VALUE;
                Object obj = c2412e6.f8741r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2412e6.f8743t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2412e6.f8743t = 1;
                    obj = m4665c(media, c2412e6);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2384c6 = c2412e6.f8740q;
                        str2 = c2412e6.f8739p;
                        AbstractC4759u.m7881Y(obj);
                        c2384c6.getClass();
                        m4579a = C2384c6.m4579a((String) obj, str2);
                        if (m4579a.isEmpty()) {
                            return new C2328Y4(m4579a, C1120B.f3914m);
                        }
                        throw new IllegalStateException("Hentai Haven listed no episodes for ".concat(str2).toString());
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                str = (String) obj;
                if (str != null) {
                    throw new IllegalStateException("Hentai Haven has no match for this title");
                }
                C2384c6 c2384c62 = C2384c6.f8644a;
                String m8443n = AbstractC5147m.m8443n("https://hentaihaven.xxx/watch/", str, "/");
                c2412e6.f8739p = str;
                c2412e6.f8740q = c2384c62;
                c2412e6.f8743t = 2;
                Object m13210B = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new C1471x(m8443n, 2, this), c2412e6);
                if (m13210B != obj2) {
                    str2 = str;
                    c2384c6 = c2384c62;
                    obj = m13210B;
                    c2384c6.getClass();
                    m4579a = C2384c6.m4579a((String) obj, str2);
                    if (m4579a.isEmpty()) {
                    }
                }
                return obj2;
            }
        }
        c2412e6 = new C2412e6(this, abstractC3097c);
        Object obj3 = c2412e6.f8741r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2412e6.f8743t;
        if (i8 != 0) {
        }
        str = (String) obj3;
        if (str != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(4:10|11|12|13)(2:73|74))(2:75|(1:77)(2:78|(1:80)(9:81|82|83|84|85|86|87|88|(1:90)(1:91))))|14|15|16|(8:18|(3:21|(7:23|(2:26|24)|27|28|(1:30)(1:37)|(3:32|33|34)(1:36)|35)(3:38|39|40)|19)|42|43|(1:45)(2:55|(2:57|(3:58|(1:60)|61)))|46|(1:48)(1:54)|(2:50|51)(2:52|53))(2:65|66)))|98|6|7|(0)(0)|14|15|16|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00a8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4665c(Media media, AbstractC3097c abstractC3097c) {
        C2426f6 c2426f6;
        int i8;
        ConcurrentHashMap concurrentHashMap;
        String str;
        Media media2;
        List list;
        Object m7903z;
        Throwable m1988a;
        Object next;
        if (abstractC3097c instanceof C2426f6) {
            c2426f6 = (C2426f6) abstractC3097c;
            int i9 = c2426f6.f8789t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2426f6.f8789t = i9 - Integer.MIN_VALUE;
                C2426f6 c2426f62 = c2426f6;
                Object obj = c2426f62.f8787r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2426f62.f8789t;
                ConcurrentHashMap concurrentHashMap2 = this.f8897c;
                InterfaceC2717d interfaceC2717d = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str2 = (String) concurrentHashMap2.get(new Integer(media.getId()));
                    if (str2 != null) {
                        return str2;
                    }
                    List m4359a = AbstractC2209P5.m4359a(media);
                    if (m4359a.isEmpty()) {
                        return null;
                    }
                    try {
                        c2426f62.f8785p = media;
                        c2426f62.f8786q = m4359a;
                        c2426f62.f8789t = 1;
                        str = null;
                        concurrentHashMap = concurrentHashMap2;
                    } catch (Throwable th) {
                        th = th;
                        concurrentHashMap = concurrentHashMap2;
                        str = null;
                    }
                    try {
                        obj = this.f8896b.m857f("hentaihaven-series", AbstractC10108l.m16108K(C11589d0.f49223a), 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : new C2394d2(16), (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, new C2491k1(this, interfaceC2717d, 2), c2426f62);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        media2 = media;
                        list = m4359a;
                    } catch (Throwable th2) {
                        th = th2;
                        media2 = media;
                        list = m4359a;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = c2426f62.f8786q;
                    media2 = c2426f62.f8785p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        concurrentHashMap = concurrentHashMap2;
                        str = null;
                    } catch (Throwable th3) {
                        th = th3;
                        concurrentHashMap = concurrentHashMap2;
                        str = null;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                    }
                }
                m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("Hentai Haven catalogue unavailable", m1988a);
                    return str;
                }
                ArrayList arrayList = new ArrayList();
                for (String str3 : (List) m7903z) {
                    AbstractC5444k.m9028h(str3, "slug");
                    String m12389G0 = AbstractC7056w.m12389G0(str3, '-', ' ');
                    Iterator it = list.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double m4372n = AbstractC2209P5.m4372n((String) it.next(), m12389G0);
                    while (it.hasNext()) {
                        m4372n = Math.max(m4372n, AbstractC2209P5.m4372n((String) it.next(), m12389G0));
                    }
                    Object c0911j = m4372n >= 0.85d ? new C0911j(str3, new Double(m4372n)) : str;
                    if (c0911j != null) {
                        arrayList.add(c0911j);
                    }
                }
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        double doubleValue = ((Number) ((C0911j) next).f3269n).doubleValue();
                        do {
                            Object next2 = it2.next();
                            double doubleValue2 = ((Number) ((C0911j) next2).f3269n).doubleValue();
                            if (Double.compare(doubleValue, doubleValue2) < 0) {
                                next = next2;
                                doubleValue = doubleValue2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = str;
                }
                C0911j c0911j2 = (C0911j) next;
                String str4 = c0911j2 != null ? (String) c0911j2.f3268m : str;
                if (str4 == null) {
                    return str;
                }
                concurrentHashMap.put(new Integer(media2.getId()), str4);
                return str4;
            }
        }
        c2426f6 = new C2426f6(this, abstractC3097c);
        C2426f6 c2426f622 = c2426f6;
        Object obj2 = c2426f622.f8787r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2426f622.f8789t;
        ConcurrentHashMap concurrentHashMap22 = this.f8897c;
        InterfaceC2717d interfaceC2717d2 = null;
        if (i8 != 0) {
        }
        m7903z = (List) obj2;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0056, code lost:
    
        if (r4 == r3) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4666d(Media media, int i8, AbstractC3097c abstractC3097c) {
        C2440g6 c2440g6;
        int i9;
        int i10;
        Object m4665c;
        String str;
        int i11;
        String str2;
        C2384c6 c2384c6;
        String m4580b;
        Object m7903z;
        if (abstractC3097c instanceof C2440g6) {
            c2440g6 = (C2440g6) abstractC3097c;
            int i12 = c2440g6.f8847u;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c2440g6.f8847u = i12 - Integer.MIN_VALUE;
                Object obj = c2440g6.f8845s;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2440g6.f8847u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    i10 = i8;
                    c2440g6.f8842p = i10;
                    c2440g6.f8847u = 1;
                    m4665c = m4665c(media, c2440g6);
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i11 = c2440g6.f8842p;
                        c2384c6 = c2440g6.f8844r;
                        str2 = c2440g6.f8843q;
                        AbstractC4759u.m7881Y(obj);
                        c2384c6.getClass();
                        m4580b = C2384c6.m4580b((String) obj);
                        if (m4580b != null) {
                            throw new IllegalStateException(AbstractC0165m.m414z("Hentai Haven episode ", i11, " carried no manifest"));
                        }
                        StreamItem streamItem = new StreamItem(m4580b, "hls", "Hentai Haven", null, "https://hentaihaven.xxx/", true, null, null, null, null, true, 0L, null, null, 15104, null);
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        try {
                            m7903z = new URI(m4580b).getHost();
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        String str3 = (String) m7903z;
                        if (str3 == null) {
                            str3 = "";
                        }
                        StringBuilder m8450u = AbstractC5147m.m8450u("HentaiHaven resolved slug=", i11, str2, " episode=", " host=");
                        m8450u.append(str3);
                        c3057n0.m5415e(m8450u.toString());
                        return new SourcesResult(AbstractC4759u.m7871M(streamItem), C1157z.f3959m, null, null, 0L, 16, null);
                    }
                    int i13 = c2440g6.f8842p;
                    AbstractC4759u.m7881Y(obj);
                    m4665c = obj;
                    i10 = i13;
                }
                str = (String) m4665c;
                if (str != null) {
                    throw new IllegalStateException("Hentai Haven has no match for this title");
                }
                C2384c6 c2384c62 = C2384c6.f8644a;
                c2440g6.f8843q = str;
                c2440g6.f8844r = c2384c62;
                c2440g6.f8842p = i10;
                c2440g6.f8847u = 2;
                Object m13210B = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new C1471x("https://hentaihaven.xxx/watch/" + str + "/episode-" + i10 + "/", 2, this), c2440g6);
                if (m13210B != obj2) {
                    i11 = i10;
                    obj = m13210B;
                    str2 = str;
                    c2384c6 = c2384c62;
                    c2384c6.getClass();
                    m4580b = C2384c6.m4580b((String) obj);
                    if (m4580b != null) {
                    }
                }
                return obj2;
            }
        }
        c2440g6 = new C2440g6(this, abstractC3097c);
        Object obj3 = c2440g6.f8845s;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2440g6.f8847u;
        if (i9 != 0) {
        }
        str = (String) m4665c;
        if (str != null) {
        }
    }
}
