package p091K4;

import android.app.ActivityManager;
import android.os.SystemClock;
import android.support.v4.media.session.C6062z;
import com.anilili.MiruroApp;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.Serializable;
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
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.KSerializer;
import org.chromium.net.UrlRequest;
import p003A2.C0064d0;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p009B0.C0307x;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p070I0.C1554K;
import p078J.C1799C0;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p152R6.C3998j;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p195W6.C5457x;
import p222a.AbstractC5852a;
import p247c4.C6491A;
import p247c4.C6496e;
import p247c4.C6505n;
import p259d7.AbstractC6904o;
import p259d7.C6901l;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p293h7.C7716x0;
import p293h7.InterfaceC7641I;
import p293h7.InterfaceC7692l0;
import p304j$.util.DesugarCollections;
import p304j$.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.function.BiConsumer$CC;
import p311j5.AbstractC8939a;
import p329l5.C9950n7;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;
import p375q7.AbstractC10731i;
import p375q7.C10730h;
import p414v7.C11557A;
import p414v7.C11588d;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: K4.c4 */
/* loaded from: classes.dex */
public final class C2382c4 {

    /* renamed from: J */
    public static final Set f8607J = AbstractC12295c.m19518M(new C0911j(113415, 2));

    /* renamed from: A */
    public final C2243Rc f8608A;

    /* renamed from: B */
    public final C2177N1 f8609B;

    /* renamed from: C */
    public final C2241Ra f8610C;

    /* renamed from: D */
    public final C6491A f8611D;

    /* renamed from: E */
    public final C2316X5 f8612E;

    /* renamed from: F */
    public final C2454h6 f8613F;

    /* renamed from: G */
    public final C2621t5 f8614G;

    /* renamed from: H */
    public final C2519m1 f8615H;

    /* renamed from: I */
    public final C2501kb f8616I;

    /* renamed from: a */
    public final C11862s f8617a;

    /* renamed from: b */
    public final C2379c1 f8618b;

    /* renamed from: c */
    public final C0358t f8619c;

    /* renamed from: d */
    public final C2211P7 f8620d;

    /* renamed from: e */
    public final C12470D f8621e;

    /* renamed from: f */
    public final C10730h f8622f;

    /* renamed from: g */
    public final C10207e f8623g;

    /* renamed from: h */
    public final ConcurrentHashMap f8624h;

    /* renamed from: i */
    public final C6491A f8625i;

    /* renamed from: j */
    public final Map f8626j;

    /* renamed from: k */
    public final C2152L4 f8627k;

    /* renamed from: l */
    public final C2434g0 f8628l;

    /* renamed from: m */
    public final C2260T1 f8629m;

    /* renamed from: n */
    public final C6496e f8630n;

    /* renamed from: o */
    public final C2588r0 f8631o;

    /* renamed from: p */
    public final C2581q7 f8632p;

    /* renamed from: q */
    public final C2107I1 f8633q;

    /* renamed from: r */
    public final C2399d7 f8634r;

    /* renamed from: s */
    public final C2177N1 f8635s;

    /* renamed from: t */
    public final C6062z f8636t;

    /* renamed from: u */
    public final C2462i0 f8637u;

    /* renamed from: v */
    public final C6505n f8638v;

    /* renamed from: w */
    public final C2770w f8639w;

    /* renamed from: x */
    public final C2380c2 f8640x;

    /* renamed from: y */
    public final C0064d0 f8641y;

    /* renamed from: z */
    public final C6491A f8642z;

    public C2382c4(MiruroApp miruroApp, C12470D c12470d, C11862s c11862s, C2379c1 c2379c1, C0358t c0358t, C2211P7 c2211p7) {
        this.f8617a = c11862s;
        this.f8618b = c2379c1;
        this.f8619c = c0358t;
        this.f8620d = c2211p7;
        C12469C m19709a = c12470d.m19709a();
        C2276U4 c2276u4 = new C2276U4();
        ArrayList arrayList = m19709a.f52517c;
        arrayList.add(c2276u4);
        arrayList.add(new C2485j9(1));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        m19709a.m19706b(15000L, timeUnit);
        m19709a.m19708d(15000L, timeUnit);
        m19709a.m19705a(15000L, timeUnit);
        C12470D c12470d2 = new C12470D(m19709a);
        this.f8621e = c12470d2;
        Object systemService = miruroApp.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        boolean z8 = activityManager != null && activityManager.isLowRamDevice();
        int largeMemoryClass = activityManager != null ? activityManager.getLargeMemoryClass() : 0;
        C7047n c7047n = AbstractC2410e4.f8727a;
        int i8 = (z8 || (1 <= largeMemoryClass && largeMemoryClass < 257)) ? 2 : 4;
        int i9 = AbstractC10731i.f45674a;
        this.f8622f = new C10730h(i8);
        C10207e m13221b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));
        this.f8623g = m13221b;
        this.f8624h = new ConcurrentHashMap();
        Object systemService2 = miruroApp.getSystemService("activity");
        ActivityManager activityManager2 = systemService2 instanceof ActivityManager ? (ActivityManager) systemService2 : null;
        this.f8625i = new C6491A(c12470d2, c11862s, new C2040D4(c12470d2, c11862s, m13221b, !(activityManager2 != null && activityManager2.isLowRamDevice())), 6);
        Map synchronizedMap = DesugarCollections.synchronizedMap(new C2300W2(100, 0.75f, true, 0));
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
        this.f8626j = synchronizedMap;
        this.f8627k = new C2152L4(miruroApp, c0358t, c11862s);
        this.f8628l = new C2434g0(c12470d2, c11862s, new C0307x(miruroApp.getApplicationContext()));
        this.f8629m = new C2260T1(c12470d2);
        this.f8630n = new C6496e(c11862s);
        this.f8631o = new C2588r0(c12470d2, c11862s);
        this.f8632p = new C2581q7(c12470d2, c11862s);
        this.f8633q = new C2107I1(c12470d2);
        this.f8634r = new C2399d7(c12470d2, c11862s, new C2483j7(c12470d2, c11862s, m13221b));
        this.f8635s = new C2177N1(c12470d2, 0);
        this.f8636t = new C6062z(new C2689y3(this));
        this.f8637u = new C2462i0(c12470d2, c11862s);
        this.f8638v = new C6505n(c12470d2, c11862s);
        this.f8639w = new C2770w(c12470d2, 14, c11862s);
        this.f8640x = new C2380c2(c12470d2, c11862s);
        this.f8641y = new C0064d0(c12470d2, c11862s);
        this.f8642z = new C6491A(c12470d2, 5);
        this.f8608A = new C2243Rc(c12470d2, c11862s);
        this.f8609B = new C2177N1(c12470d2, 1);
        this.f8610C = new C2241Ra(c12470d2);
        this.f8611D = new C6491A(c12470d2, c11862s);
        this.f8612E = new C2316X5(miruroApp, c12470d2, c11862s, c0358t);
        this.f8613F = new C2454h6(c12470d2, c0358t);
        this.f8614G = new C2621t5(c12470d2, c11862s, c0358t);
        this.f8615H = new C2519m1(c12470d2, c11862s, c0358t);
        this.f8616I = new C2501kb(miruroApp, c12470d2, c11862s);
    }

    /* renamed from: A */
    public static String m4525A(String str) {
        String encode = URLEncoder.encode(str, StandardCharsets.UTF_8.name());
        AbstractC5444k.m9027g(encode, "encode(...)");
        return encode;
    }

    /* renamed from: C */
    public static Object m4526C(C2382c4 c2382c4, int i8, Media media, List list, boolean z8, C9950n7 c9950n7, AbstractC3103i abstractC3103i, int i9) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2381c3((i9 & 8) != 0 ? 15000L : 6000L, media, c2382c4, i8, list, (i9 & 16) != 0 ? false : z8, (i9 & 32) != 0 ? null : c9950n7, null), abstractC3103i);
    }

    /* renamed from: G */
    public static String m4527G(AbstractC11857n abstractC11857n) {
        String m19048e;
        if (!(abstractC11857n instanceof C11869z)) {
            return (!(abstractC11857n instanceof AbstractC11841E) || (m19048e = AbstractC11858o.m19048e((AbstractC11841E) abstractC11857n)) == null) ? "" : m19048e;
        }
        C11869z c11869z = (C11869z) abstractC11857n;
        String m4534V = m4534V("html", c11869z);
        if (m4534V != null) {
            return m4534V;
        }
        String m4534V2 = m4534V("result", c11869z);
        return m4534V2 == null ? m4527G((AbstractC11857n) c11869z.get("result")) : m4534V2;
    }

    /* renamed from: H */
    public static String m4528H(String str) {
        if (str == null) {
            return "und";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String str2 = "en";
        if (!AbstractC7049p.m12340O0(lowerCase, "english", false) && !lowerCase.equals("en")) {
            str2 = "ja";
            if (!AbstractC7049p.m12340O0(lowerCase, "japanese", false) && !lowerCase.equals("ja")) {
                str2 = "id";
                if (!AbstractC7049p.m12340O0(lowerCase, "indonesian", false) && !lowerCase.equals("id")) {
                    str2 = "th";
                    if (!AbstractC7049p.m12340O0(lowerCase, "thai", false) && !lowerCase.equals("th")) {
                        str2 = "ar";
                        if (!AbstractC7049p.m12340O0(lowerCase, "arabic", false) && !lowerCase.equals("ar")) {
                            str2 = "fr";
                            if (!AbstractC7049p.m12340O0(lowerCase, "french", false) && !lowerCase.equals("fr")) {
                                str2 = "de";
                                if (!AbstractC7049p.m12340O0(lowerCase, "german", false) && !lowerCase.equals("de")) {
                                    str2 = "es";
                                    if (!AbstractC7049p.m12340O0(lowerCase, "spanish", false) && !lowerCase.equals("es")) {
                                        str2 = "pt";
                                        if (!AbstractC7049p.m12340O0(lowerCase, "portuguese", false) && !lowerCase.equals("pt")) {
                                            str2 = "it";
                                            if (!AbstractC7049p.m12340O0(lowerCase, "italian", false) && !lowerCase.equals("it")) {
                                                return (AbstractC7049p.m12340O0(lowerCase, "russian", false) || lowerCase.equals("ru")) ? "ru" : "und";
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return str2;
    }

    /* renamed from: J */
    public static boolean m4529J(String str) {
        if (AbstractC7049p.m12354c1(str)) {
            return false;
        }
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        if (AbstractC8939a.m14909c("<title>\\s*Error\\b|\\berror-container\\b").m12322a(str)) {
            return false;
        }
        return m4549z(str) != null || AbstractC8939a.m14909c("<iframe\\b[^>]*src=[\"'][^\"']+[\"']").m12322a(str);
    }

    /* renamed from: O */
    public static Double m4530O(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E == null) {
            return null;
        }
        C11557A c11557a = AbstractC11858o.f50173a;
        return AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
    }

    /* renamed from: P */
    public static String m4531P(String str) {
        Object m7903z;
        try {
            URI uri = new URI(str);
            m7903z = uri.getScheme() + "://" + uri.getAuthority();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object m12376y1 = AbstractC7049p.m12376y1('/', str, "");
        if (m7903z instanceof C0913l) {
            m7903z = m12376y1;
        }
        return (String) m7903z;
    }

    /* renamed from: T */
    public static final C0911j m4532T(C11869z c11869z, C2382c4 c2382c4, String str) {
        Double d8;
        Double d9 = null;
        AbstractC11857n abstractC11857n = c11869z != null ? (AbstractC11857n) c11869z.get(str) : null;
        C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        if (c11869z2 != null) {
            c2382c4.getClass();
            d8 = m4530O("start", c11869z2);
        } else {
            d8 = null;
        }
        if (c11869z2 != null) {
            c2382c4.getClass();
            d9 = m4530O("end", c11869z2);
        }
        return new C0911j(d8, d9);
    }

    /* renamed from: U */
    public static StreamItem m4533U(String str, String str2, String str3, String str4, boolean z8) {
        return new StreamItem(str, str2, str3, null, str4, z8, null, null, null, null, false, 0L, null, null, 16128, null);
    }

    /* renamed from: V */
    public static String m4534V(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* renamed from: W */
    public static List m4535W(Media media) {
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: Y */
    public static final void m4536Y(AtomicBoolean atomicBoolean, C2382c4 c2382c4) {
        if (atomicBoolean.compareAndSet(true, false)) {
            c2382c4.f8622f.m17205c();
        }
    }

    /* renamed from: a */
    public static final ArrayList m4537a(C2382c4 c2382c4, String str, Media media, String str2, Set set) {
        c2382c4.getClass();
        List m2323i1 = AbstractC1147p.m2323i1(set);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2323i1, 10));
        Iterator it = m2323i1.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            StringBuilder m8450u = AbstractC5147m.m8450u("watch/", media.getId(), str, "/", "/");
            AbstractC0203L.m525z(m8450u, str2, "/", str, "-");
            m8450u.append(intValue);
            arrayList.add(new EpisodeItem(m8450u.toString(), intValue, AbstractC10303E.m16467u(intValue, "Episode "), (String) null, false, (String) null, (String) null, (Integer) null, (Double) null, false, (Long) null, 2016, (AbstractC5439f) null));
        }
        return arrayList;
    }

    /* renamed from: a0 */
    public static Map m4538a0(String str) {
        return AbstractC1125G.m2226e0(new C0911j("Referer", str), new C0911j("X-Requested-With", "XMLHttpRequest"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ac, code lost:
    
        if (r7 == r10) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ae, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        if (r7 == r10) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0065, code lost:
    
        if (r7 == r10) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ac -> B:12:0x0034). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4539b(C2382c4 c2382c4, int i8, InterfaceC5044e interfaceC5044e, AbstractC3097c abstractC3097c) {
        C2493k3 c2493k3;
        Object obj;
        int i9;
        InterfaceC5044e interfaceC5044e2;
        int i10;
        int i11;
        if (abstractC3097c instanceof C2493k3) {
            c2493k3 = (C2493k3) abstractC3097c;
            int i12 = c2493k3.f9008v;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c2493k3.f9008v = i12 - Integer.MIN_VALUE;
                obj = c2493k3.f9006t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2493k3.f9008v;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (i8 > 0) {
                        Integer num = new Integer(1);
                        c2493k3.f9005s = interfaceC5044e;
                        c2493k3.f9002p = i8;
                        c2493k3.f9008v = 1;
                        obj = interfaceC5044e.mo3i(num, c2493k3);
                    }
                    return new Integer(0);
                }
                if (i9 == 1) {
                    i8 = c2493k3.f9002p;
                    interfaceC5044e = c2493k3.f9005s;
                    AbstractC4759u.m7881Y(obj);
                } else {
                    if (i9 == 2) {
                        i8 = c2493k3.f9002p;
                        interfaceC5044e = c2493k3.f9005s;
                        AbstractC4759u.m7881Y(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            interfaceC5044e2 = interfaceC5044e;
                            i10 = 1;
                            i11 = i8 - 1;
                            if (i10 < i11) {
                            }
                        }
                        return new Integer(i8);
                    }
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c2493k3.f9004r;
                    i11 = c2493k3.f9003q;
                    i10 = c2493k3.f9002p;
                    interfaceC5044e2 = c2493k3.f9005s;
                    AbstractC4759u.m7881Y(obj);
                    int i14 = i10;
                    i10 = i13;
                    if (!((Boolean) obj).booleanValue()) {
                        i11 = i10 - 1;
                        i10 = i14;
                    }
                    if (i10 < i11) {
                        return new Integer(i10);
                    }
                    i13 = ((i10 + i11) + 1) / 2;
                    Integer num2 = new Integer(i13);
                    c2493k3.f9005s = interfaceC5044e2;
                    c2493k3.f9002p = i10;
                    c2493k3.f9003q = i11;
                    c2493k3.f9004r = i13;
                    c2493k3.f9008v = 3;
                    obj = interfaceC5044e2.mo3i(num2, c2493k3);
                }
                if (((Boolean) obj).booleanValue()) {
                    if (i8 != 1) {
                        Integer num3 = new Integer(i8);
                        c2493k3.f9005s = interfaceC5044e;
                        c2493k3.f9002p = i8;
                        c2493k3.f9008v = 2;
                        obj = interfaceC5044e.mo3i(num3, c2493k3);
                    }
                    return new Integer(i8);
                }
                return new Integer(0);
            }
        }
        c2493k3 = new C2493k3(c2382c4, abstractC3097c);
        obj = c2493k3.f9006t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2493k3.f9008v;
        if (i9 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return new Integer(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0278, code lost:
    
        if (r12 == r0) goto L263;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0485 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4540c(int i8, C2382c4 c2382c4, AbstractC3097c abstractC3097c, Media media, String str) {
        C2605s3 c2605s3;
        C2605s3 c2605s32;
        Media media2;
        Object m4563Z;
        if (abstractC3097c instanceof C2605s3) {
            c2605s3 = (C2605s3) abstractC3097c;
            int i9 = c2605s3.f9362s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2605s3.f9362s = i9 - Integer.MIN_VALUE;
                c2605s32 = c2605s3;
                Object obj = c2605s32.f9360q;
                Object obj2 = EnumC2975a.f10724m;
                InterfaceC2717d interfaceC2717d = null;
                switch (c2605s32.f9362s) {
                    case 0:
                        AbstractC4759u.m7881Y(obj);
                        switch (str.hashCode()) {
                            case -1224572660:
                                if (str.equals("hanime")) {
                                    c2605s32.f9362s = 30;
                                    Object m4451c = c2382c4.f8612E.m4451c(media, c2605s32);
                                    return m4451c == obj2 ? obj2 : m4451c;
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -1140028133:
                                if (str.equals("toonhub")) {
                                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                    C2464i2 c2464i2 = new C2464i2(c2382c4, media, 7);
                                    c2605s32.f9362s = 21;
                                    Object m13210B = AbstractC7635F.m13210B(executorC10362d, c2464i2, c2605s32);
                                    if (m13210B != obj2) {
                                        return m13210B;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -1014802015:
                                if (str.equals("rareanimes")) {
                                    ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i22 = new C2464i2(c2382c4, media, 8);
                                    c2605s32.f9362s = 22;
                                    Object m13210B2 = AbstractC7635F.m13210B(executorC10362d2, c2464i22, c2605s32);
                                    if (m13210B2 != obj2) {
                                        return m13210B2;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -857227474:
                                if (str.equals("anichan")) {
                                    ExecutorC10362d executorC10362d3 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i23 = new C2464i2(c2382c4, media, 2);
                                    c2605s32.f9362s = 11;
                                    Object m13210B3 = AbstractC7635F.m13210B(executorC10362d3, c2464i23, c2605s32);
                                    if (m13210B3 != obj2) {
                                        return m13210B3;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -856981829:
                                if (str.equals("anikoto")) {
                                    c2605s32.f9362s = 3;
                                    Object m13230k = AbstractC7635F.m13230k(new C2066F2(i8, c2382c4, null, media), c2605s32);
                                    if (m13230k != obj2) {
                                        return m13230k;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -856932268:
                                if (str.equals("animegg")) {
                                    c2605s32.f9362s = 27;
                                    Object m4570o = c2382c4.m4570o(media, c2605s32);
                                    if (m4570o != obj2) {
                                        return m4570o;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -856902345:
                                if (str.equals("anineko")) {
                                    c2605s32.f9362s = 28;
                                    Object m4564h = c2382c4.m4564h(media, c2605s32);
                                    if (m4564h != obj2) {
                                        return m4564h;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -856535160:
                                if (str.equals("anizone")) {
                                    c2605s32.f9362s = 26;
                                    Object m4574s = c2382c4.m4574s(media, i8, c2605s32);
                                    if (m4574s != obj2) {
                                        return m4574s;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -803502969:
                                if (str.equals("anidbapp")) {
                                    InterfaceC5042c c2287v2 = new C2287V2(c2382c4, media, i8, interfaceC2717d, 1);
                                    c2605s32.f9362s = 2;
                                    C2588r0 c2588r0 = c2382c4.f8631o;
                                    Object m4563Z2 = c2382c4.m4563Z("anidbapp", media, new C1799C0(1, c2588r0), new C2221Q3(0, c2588r0), new C1799C0(2, c2588r0), new C2394d2(2), c2287v2, c2605s32);
                                    if (m4563Z2 != obj2) {
                                        return m4563Z2;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -795101784:
                                if (str.equals("animeav1")) {
                                    ExecutorC10362d executorC10362d4 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i24 = new C2464i2(c2382c4, media, 5);
                                    c2605s32.f9362s = 15;
                                    Object m13210B4 = AbstractC7635F.m13210B(executorC10362d4, c2464i24, c2605s32);
                                    if (m13210B4 != obj2) {
                                        return m13210B4;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case -795092769:
                                if (str.equals("animekai")) {
                                    ExecutorC10362d executorC10362d5 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i25 = new C2464i2(c2382c4, media, 10);
                                    c2605s32.f9362s = 5;
                                    Object m13210B5 = AbstractC7635F.m13210B(executorC10362d5, c2464i25, c2605s32);
                                    if (m13210B5 != obj2) {
                                        return m13210B5;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 105931:
                                if (str.equals("kaa")) {
                                    ExecutorC10362d executorC10362d6 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i26 = new C2464i2(c2382c4, media, 11);
                                    c2605s32.f9362s = 6;
                                    Object m13210B6 = AbstractC7635F.m13210B(executorC10362d6, c2464i26, c2605s32);
                                    if (m13210B6 != obj2) {
                                        return m13210B6;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 3500357:
                                if (str.equals("rift")) {
                                    InterfaceC5042c c2619t3 = new C2619t3(c2382c4, media, (InterfaceC2717d) null, 0);
                                    c2605s32.f9362s = 24;
                                    C2501kb c2501kb = c2382c4.f8616I;
                                    Object m4563Z3 = c2382c4.m4563Z("rift", media, new C1799C0(3, c2501kb), new C2221Q3(1, c2501kb), new C1799C0(4, c2501kb), new C2394d2(3), c2619t3, c2605s32);
                                    if (m4563Z3 != obj2) {
                                        return m4563Z3;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 3676151:
                                if (str.equals("xfdm")) {
                                    int id = media.getId();
                                    c2605s32.f9359p = media;
                                    c2605s32.f9362s = 17;
                                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2141K7(id, c2382c4.f8620d, null), c2605s32);
                                    break;
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 3744601:
                                if (str.equals("zoko")) {
                                    c2605s32.f9362s = 12;
                                    Object m13230k2 = AbstractC7635F.m13230k(new C2368b4(i8, c2382c4, null, media), c2605s32);
                                    if (m13230k2 != obj2) {
                                        return m13230k2;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 53641103:
                                if (str.equals("animeheaven")) {
                                    ExecutorC10362d executorC10362d7 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i27 = new C2464i2(c2382c4, media, 1);
                                    c2605s32.f9362s = 9;
                                    Object m13210B7 = AbstractC7635F.m13210B(executorC10362d7, c2464i27, c2605s32);
                                    if (m13210B7 != obj2) {
                                        return m13210B7;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 92963033:
                                if (str.equals("anipm")) {
                                    ExecutorC10362d executorC10362d8 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i28 = new C2464i2(c2382c4, media, 3);
                                    c2605s32.f9362s = 13;
                                    Object m13210B8 = AbstractC7635F.m13210B(executorC10362d8, c2464i28, c2605s32);
                                    if (m13210B8 != obj2) {
                                        return m13210B8;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 413687453:
                                if (str.equals("animedekho")) {
                                    ExecutorC10362d executorC10362d9 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i29 = new C2464i2(c2382c4, media, 12);
                                    c2605s32.f9362s = 7;
                                    Object m13210B9 = AbstractC7635F.m13210B(executorC10362d9, c2464i29, c2605s32);
                                    if (m13210B9 != obj2) {
                                        return m13210B9;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 424121897:
                                if (str.equals("animeonsen")) {
                                    ExecutorC10362d executorC10362d10 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i210 = new C2464i2(c2382c4, media, 4);
                                    c2605s32.f9362s = 14;
                                    Object m13210B10 = AbstractC7635F.m13210B(executorC10362d10, c2464i210, c2605s32);
                                    if (m13210B10 != obj2) {
                                        return m13210B10;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1064924605:
                                if (str.equals("kartoons")) {
                                    ExecutorC10362d executorC10362d11 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i211 = new C2464i2(c2382c4, media, 13);
                                    c2605s32.f9362s = 8;
                                    Object m13210B11 = AbstractC7635F.m13210B(executorC10362d11, c2464i211, c2605s32);
                                    if (m13210B11 != obj2) {
                                        return m13210B11;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1080711713:
                                if (str.equals("reanime")) {
                                    c2605s32.f9362s = 25;
                                    Object m4560R = c2382c4.m4560R(media, c2605s32);
                                    if (m4560R != obj2) {
                                        return m4560R;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1082505186:
                                if (str.equals("recloud")) {
                                    C2675x3 c2675x3 = new C2675x3(i8, c2382c4, null, media);
                                    c2605s32.f9362s = 10;
                                    Object m13230k3 = AbstractC7635F.m13230k(c2675x3, c2605s32);
                                    if (m13230k3 != obj2) {
                                        return m13230k3;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1121934964:
                                if (str.equals("animekhor")) {
                                    ExecutorC10362d executorC10362d12 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i212 = new C2464i2(c2382c4, media, 6);
                                    c2605s32.f9362s = 16;
                                    Object m13210B12 = AbstractC7635F.m13210B(executorC10362d12, c2464i212, c2605s32);
                                    if (m13210B12 != obj2) {
                                        return m13210B12;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1122076962:
                                if (str.equals("animepahe")) {
                                    c2605s32.f9362s = 1;
                                    C6496e c6496e = c2382c4.f8630n;
                                    c6496e.getClass();
                                    Object m4773l = C2542na.f9166a.m4773l(new C2591r3(c6496e, media, (InterfaceC2717d) null), c2605s32);
                                    if (m4773l != obj2) {
                                        return m4773l;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1180564113:
                                if (str.equals("uniquestream")) {
                                    ExecutorC10362d executorC10362d13 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i213 = new C2464i2(c2382c4, media, 9);
                                    c2605s32.f9362s = 23;
                                    Object m13210B13 = AbstractC7635F.m13210B(executorC10362d13, c2464i213, c2605s32);
                                    if (m13210B13 != obj2) {
                                        return m13210B13;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1214079464:
                                if (str.equals("hstream")) {
                                    c2605s32.f9362s = 32;
                                    Object m4866b = c2382c4.f8614G.m4866b(media, c2605s32);
                                    if (m4866b != obj2) {
                                        return m4866b;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1527012578:
                                if (str.equals("2dhive")) {
                                    c2605s32.f9362s = 29;
                                    Object m13230k4 = AbstractC7635F.m13230k(new C2207P3(i8, c2382c4, null, media), c2605s32);
                                    if (m13230k4 != obj2) {
                                        return m13230k4;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1772290043:
                                if (str.equals("hentaihaven")) {
                                    c2605s32.f9362s = 31;
                                    Object m4664b = c2382c4.f8613F.m4664b(media, c2605s32);
                                    if (m4664b != obj2) {
                                        return m4664b;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            case 1799938931:
                                if (str.equals("allanime")) {
                                    ExecutorC10362d executorC10362d14 = AbstractC7655P.f31476b;
                                    C2464i2 c2464i214 = new C2464i2(c2382c4, media, 0);
                                    c2605s32.f9362s = 4;
                                    Object m13210B14 = AbstractC7635F.m13210B(executorC10362d14, c2464i214, c2605s32);
                                    if (m13210B14 != obj2) {
                                        return m13210B14;
                                    }
                                }
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                            default:
                                throw new IllegalStateException("Unsupported native provider catalog: ".concat(str).toString());
                        }
                    case 1:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 2:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 3:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 4:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 5:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 6:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 7:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 8:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 9:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 10:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 11:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case AbstractC12295c.f51960e /* 15 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 16:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 17:
                        media = c2605s32.f9359p;
                        AbstractC4759u.m7881Y(obj);
                        C2414e8 c2414e8 = (C2414e8) obj;
                        if (c2414e8 != null) {
                            ExecutorC10362d executorC10362d15 = AbstractC7655P.f31476b;
                            C2492k2 c2492k2 = new C2492k2(c2382c4, media, c2414e8, 0);
                            c2605s32.f9359p = null;
                            c2605s32.f9362s = 18;
                            Object m13210B15 = AbstractC7635F.m13210B(executorC10362d15, c2492k2, c2605s32);
                            if (m13210B15 != obj2) {
                                return m13210B15;
                            }
                        } else {
                            c2605s32.f9359p = media;
                            c2605s32.f9362s = 19;
                            obj = c2382c4.m4576w(media, c2605s32);
                            if (obj != obj2) {
                                media2 = media;
                                Media media3 = media2;
                                InterfaceC5042c c2591r3 = new C2591r3(c2382c4, media3, (C2665w7) obj, interfaceC2717d, 0);
                                c2605s32.f9359p = null;
                                c2605s32.f9362s = 20;
                                C2243Rc c2243Rc = c2382c4.f8608A;
                                m4563Z = c2382c4.m4563Z("xfdm", media3, new C1799C0(5, c2243Rc), new C2221Q3(2, c2243Rc), new C1799C0(6, c2243Rc), new C2394d2(2), c2591r3, c2605s32);
                                if (m4563Z == obj2) {
                                    return m4563Z;
                                }
                            }
                        }
                    case 18:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 19:
                        Media media4 = c2605s32.f9359p;
                        AbstractC4759u.m7881Y(obj);
                        media2 = media4;
                        Media media32 = media2;
                        InterfaceC5042c c2591r32 = new C2591r3(c2382c4, media32, (C2665w7) obj, interfaceC2717d, 0);
                        c2605s32.f9359p = null;
                        c2605s32.f9362s = 20;
                        C2243Rc c2243Rc2 = c2382c4.f8608A;
                        m4563Z = c2382c4.m4563Z("xfdm", media32, new C1799C0(5, c2243Rc2), new C2221Q3(2, c2243Rc2), new C1799C0(6, c2243Rc2), new C2394d2(2), c2591r32, c2605s32);
                        if (m4563Z == obj2) {
                        }
                        break;
                    case 20:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 21:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 22:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 23:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 24:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 25:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 26:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 27:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 28:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 29:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 30:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 31:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 32:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c2605s3 = new C2605s3(c2382c4, abstractC3097c);
        c2605s32 = c2605s3;
        Object obj3 = c2605s32.f9360q;
        Object obj22 = EnumC2975a.f10724m;
        InterfaceC2717d interfaceC2717d2 = null;
        switch (c2605s32.f9362s) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|(1:(3:10|11|12)(2:21|22))(12:23|(4:26|(2:31|32)(1:34)|33|24)|36|37|(2:40|38)|41|42|(2:45|43)|46|47|(9:53|(8:56|(4:58|(1:60)(1:99)|61|(2:98|71))(1:100)|63|(1:65)(1:97)|66|(14:72|(1:74)|75|(1:77)(1:96)|78|(1:80)(1:95)|81|(1:83)(1:94)|84|(1:86)(1:93)|87|(1:89)(1:92)|90|91)(1:70)|71|54)|101|102|(9:105|(1:107)|108|(1:110)(1:119)|111|112|(2:114|115)(2:117|118)|116|103)|120|121|122|(1:124)(1:125))|18)|13|14|15|(1:17)|18))|128|6|7|(0)(0)|13|14|15|(0)|18) */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x004b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0427, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4541d(C2382c4 c2382c4, int i8, Media media, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, Map map, List list, AbstractC3097c abstractC3097c) {
        C2011B3 c2011b3;
        int i9;
        Throwable m1988a;
        char c6;
        char c8;
        LinkedHashMap m2229h0;
        Media media2;
        List list2;
        C2534n2 c2534n2;
        String str;
        C2534n2 c2534n22;
        C2382c4 c2382c42 = c2382c4;
        int i10 = i8;
        if (abstractC3097c instanceof C2011B3) {
            c2011b3 = (C2011B3) abstractC3097c;
            int i11 = c2011b3.f7268w;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2011b3.f7268w = i11 - Integer.MIN_VALUE;
                Object obj = c2011b3.f7266u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2011b3.f7268w;
                C0900B c0900b = C0900B.f3255a;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        C2328Y4 c2328y4 = (C2328Y4) entry.getValue();
                        if (!c2328y4.m4471c().isEmpty() || !c2328y4.m4470b().isEmpty()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    c6 = 2;
                    c8 = 0;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(linkedHashMap.size()));
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        Object key = entry2.getKey();
                        C2328Y4 c2328y42 = (C2328Y4) entry2.getValue();
                        linkedHashMap2.put(key, new C2534n2(AbstractC1147p.m2323i1(c2328y42.m4471c()), AbstractC1147p.m2323i1(c2328y42.m4470b())));
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC1125G.m2224c0(concurrentHashMap2.size()));
                    for (Map.Entry entry3 : concurrentHashMap2.entrySet()) {
                        Object key2 = entry3.getKey();
                        C2328Y4 c2328y43 = (C2328Y4) entry3.getValue();
                        linkedHashMap3.put(key2, new C2534n2(AbstractC1147p.m2323i1(c2328y43.m4471c()), AbstractC1147p.m2323i1(c2328y43.m4470b())));
                    }
                    if (!linkedHashMap2.isEmpty() || !linkedHashMap3.isEmpty() || !list.isEmpty()) {
                        Iterator it = linkedHashMap2.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry4 = (Map.Entry) it.next();
                            String str2 = (String) entry4.getKey();
                            C2534n2 c2534n23 = (C2534n2) entry4.getValue();
                            C2534n2 c2534n24 = (C2534n2) map.get(str2);
                            Iterator it2 = it;
                            if (c2534n24 == null) {
                                C0911j m4293b = c2382c42.f8627k.m4293b(i10, str2);
                                c2534n2 = c2534n23;
                                if (m4293b != null) {
                                    str = "UNKNOWN";
                                    c2534n22 = new C2534n2(AbstractC1147p.m2323i1((Set) m4293b.f3268m), AbstractC1147p.m2323i1((Set) m4293b.f3269n));
                                } else {
                                    str = "UNKNOWN";
                                    c2534n22 = null;
                                }
                                c2534n24 = c2534n22;
                                if (c2534n24 == null) {
                                    it = it2;
                                }
                            } else {
                                c2534n2 = c2534n23;
                                str = "UNKNOWN";
                            }
                            boolean z8 = map.get(str2) == null;
                            if (!AbstractC5444k.m9023c(c2534n24.m4757b(), c2534n2.m4757b()) || !AbstractC5444k.m9023c(c2534n24.m4756a(), c2534n2.m4756a())) {
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                C0911j c0911j = new C0911j("provider", str2);
                                C0911j c0911j2 = new C0911j("anilistId", new Integer(i10));
                                String status = media.getStatus();
                                if (status == null) {
                                    status = str;
                                }
                                boolean z9 = z8;
                                C0911j c0911j3 = new C0911j("status", status);
                                C0911j c0911j4 = new C0911j("from", z9 ? "seed" : "disk");
                                Integer num = (Integer) AbstractC1147p.m2309U0(c2534n24.m4757b());
                                C0911j c0911j5 = new C0911j("wasSub", new Integer(num != null ? num.intValue() : 0));
                                Integer num2 = (Integer) AbstractC1147p.m2309U0(c2534n2.m4757b());
                                C0911j c0911j6 = new C0911j("nowSub", new Integer(num2 != null ? num2.intValue() : 0));
                                Integer num3 = (Integer) AbstractC1147p.m2309U0(c2534n24.m4756a());
                                C0911j c0911j7 = new C0911j("wasDub", new Integer(num3 != null ? num3.intValue() : 0));
                                Integer num4 = (Integer) AbstractC1147p.m2309U0(c2534n2.m4756a());
                                C3057n0.m5402f(c3057n0, "catalog", "catalog.availability.changed", AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, new C0911j("nowDub", new Integer(num4 != null ? num4.intValue() : 0))), 8);
                            }
                            it = it2;
                        }
                        Iterator it3 = linkedHashMap2.entrySet().iterator();
                        while (it3.hasNext()) {
                            Map.Entry entry5 = (Map.Entry) it3.next();
                            String str3 = (String) entry5.getKey();
                            C2534n2 c2534n25 = (C2534n2) entry5.getValue();
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            Iterator it4 = it3;
                            C0911j c0911j8 = new C0911j("provider", str3);
                            C0911j c0911j9 = new C0911j("anilistId", new Integer(i10));
                            String status2 = media.getStatus();
                            if (status2 == null) {
                                status2 = "UNKNOWN";
                            }
                            C0911j c0911j10 = new C0911j("status", status2);
                            Integer num5 = (Integer) AbstractC1147p.m2309U0(c2534n25.m4757b());
                            C0911j c0911j11 = new C0911j("sub", new Integer(num5 != null ? num5.intValue() : 0));
                            Integer num6 = (Integer) AbstractC1147p.m2309U0(c2534n25.m4756a());
                            C3057n0.m5402f(c3057n02, "catalog", "catalog.availability.learned", AbstractC1125G.m2226e0(c0911j8, c0911j9, c0911j10, c0911j11, new C0911j("dub", new Integer(num6 != null ? num6.intValue() : 0))), 8);
                            it3 = it4;
                        }
                        m2229h0 = AbstractC1125G.m2229h0(AbstractC1125G.m2229h0(map, linkedHashMap3), linkedHashMap2);
                        C0358t c0358t = c2382c42.f8619c;
                        C7047n c7047n = AbstractC2410e4.f8727a;
                        Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("avail:v2:" + i10, c2382c42.f8617a.m19039c(C2576q2.Companion.serializer(), new C2576q2(AbstractC1147p.m2323i1(list), m2229h0))));
                        long m4547u = m4547u(media);
                        media2 = media;
                        c2011b3.f7262q = media2;
                        c2011b3.f7263r = list;
                        c2011b3.f7264s = m2229h0;
                        c2011b3.f7265t = c2382c42;
                        c2011b3.f7261p = i10;
                        c2011b3.f7268w = 1;
                        if (c0358t.m859i(m2225d0, m4547u, c2011b3) == enumC2975a) {
                            return enumC2975a;
                        }
                        list2 = list;
                    }
                    return c0900b;
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c2011b3.f7261p;
                c2382c42 = c2011b3.f7265t;
                m2229h0 = c2011b3.f7264s;
                list2 = c2011b3.f7263r;
                Media media3 = c2011b3.f7262q;
                AbstractC4759u.m7881Y(obj);
                media2 = media3;
                c6 = 2;
                c8 = 0;
                C3057n0 c3057n03 = C3057n0.f11008a;
                C0911j c0911j12 = new C0911j("anilistId", new Integer(i10));
                C0911j c0911j13 = new C0911j("providers", new Integer(m2229h0.size()));
                C0911j c0911j14 = new C0911j("slow", new Integer(list2.size()));
                c2382c42.getClass();
                C0911j c0911j15 = new C0911j("ttlMs", new Long(m4547u(media2)));
                C0911j[] c0911jArr = new C0911j[4];
                c0911jArr[c8] = c0911j12;
                c0911jArr[1] = c0911j13;
                c0911jArr[c6] = c0911j14;
                c0911jArr[3] = c0911j15;
                C3057n0.m5402f(c3057n03, "catalog", "catalog.availability.stored", AbstractC1125G.m2226e0(c0911jArr), 8);
                Object m7903z = c0900b;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC10303E.m16440D("Catalogue availability not stored id=", i10, C3057n0.f11008a, m1988a);
                }
                return c0900b;
            }
        }
        c2011b3 = new C2011B3(c2382c42, abstractC3097c);
        Object obj2 = c2011b3.f7266u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2011b3.f7268w;
        C0900B c0900b2 = C0900B.f3255a;
        if (i9 != 0) {
        }
        C3057n0 c3057n032 = C3057n0.f11008a;
        C0911j c0911j122 = new C0911j("anilistId", new Integer(i10));
        C0911j c0911j132 = new C0911j("providers", new Integer(m2229h0.size()));
        C0911j c0911j142 = new C0911j("slow", new Integer(list2.size()));
        c2382c42.getClass();
        C0911j c0911j152 = new C0911j("ttlMs", new Long(m4547u(media2)));
        C0911j[] c0911jArr2 = new C0911j[4];
        c0911jArr2[c8] = c0911j122;
        c0911jArr2[1] = c0911j132;
        c0911jArr2[c6] = c0911j142;
        c0911jArr2[3] = c0911j152;
        C3057n0.m5402f(c3057n032, "catalog", "catalog.availability.stored", AbstractC1125G.m2226e0(c0911jArr2), 8);
        Object m7903z2 = c0900b2;
        m1988a = C0914m.m1988a(m7903z2);
        if (m1988a != null) {
        }
        return c0900b2;
    }

    /* renamed from: e */
    public static final C2660w2 m4542e(C2382c4 c2382c4, String str, int i8, Map map) {
        C2534n2 c2534n2 = (C2534n2) map.get(str);
        if (c2534n2 != null) {
            return new C2660w2(new C2328Y4(AbstractC1147p.m2337w1(c2534n2.m4757b()), AbstractC1147p.m2337w1(c2534n2.m4756a())), "disk");
        }
        C0911j m4293b = c2382c4.f8627k.m4293b(i8, str);
        if (m4293b != null) {
            return new C2660w2(new C2328Y4((Set) m4293b.f3268m, (Set) m4293b.f3269n), "seed");
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(2:3|(13:5|6|7|(1:(2:10|11)(2:34|35))(3:36|37|(1:39))|12|13|(1:15)|16|(1:32)(1:20)|21|(1:25)|26|(2:28|29)(1:31)))|42|6|7|(0)(0)|12|13|(0)|16|(1:18)|32|21|(2:23|25)|26|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0029, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x005c, code lost:
    
        r7 = p174U3.AbstractC4759u.m7903z(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4543f(C2382c4 c2382c4, int i8, AbstractC3097c abstractC3097c) {
        C2025C3 c2025c3;
        int i9;
        Object m7903z;
        C2576q2 c2576q2;
        int i10;
        List m4808b;
        Map m4807a;
        if (abstractC3097c instanceof C2025C3) {
            c2025c3 = (C2025C3) abstractC3097c;
            int i11 = c2025c3.f7346s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2025c3.f7346s = i11 - Integer.MIN_VALUE;
                Object obj = c2025c3.f7344q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2025c3.f7346s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0358t c0358t = c2382c4.f8619c;
                    C7047n c7047n = AbstractC2410e4.f8727a;
                    KSerializer serializer = C2576q2.Companion.serializer();
                    c2025c3.f7343p = i8;
                    c2025c3.f7346s = 1;
                    obj = c0358t.m856e("avail:v2:" + i8, serializer, c2025c3);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c2025c3.f7343p;
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (C2576q2) obj;
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                c2576q2 = (C2576q2) m7903z;
                C3057n0 c3057n0 = C3057n0.f11008a;
                C0911j c0911j = new C0911j("anilistId", new Integer(i8));
                i10 = -1;
                C0911j c0911j2 = new C0911j("providers", new Integer((c2576q2 != null || (m4807a = c2576q2.m4807a()) == null) ? -1 : m4807a.size()));
                if (c2576q2 != null && (m4808b = c2576q2.m4808b()) != null) {
                    i10 = m4808b.size();
                }
                C3057n0.m5402f(c3057n0, "catalog", "catalog.availability.row", AbstractC1125G.m2226e0(c0911j, c0911j2, new C0911j("slow", new Integer(i10))), 8);
                return c2576q2 != null ? new C2576q2() : c2576q2;
            }
        }
        c2025c3 = new C2025C3(c2382c4, abstractC3097c);
        Object obj2 = c2025c3.f7344q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2025c3.f7346s;
        if (i9 != 0) {
        }
        m7903z = (C2576q2) obj2;
        if (m7903z instanceof C0913l) {
        }
        c2576q2 = (C2576q2) m7903z;
        C3057n0 c3057n02 = C3057n0.f11008a;
        C0911j c0911j3 = new C0911j("anilistId", new Integer(i8));
        i10 = -1;
        C0911j c0911j22 = new C0911j("providers", new Integer((c2576q2 != null || (m4807a = c2576q2.m4807a()) == null) ? -1 : m4807a.size()));
        if (c2576q2 != null) {
            i10 = m4808b.size();
        }
        C3057n0.m5402f(c3057n02, "catalog", "catalog.availability.row", AbstractC1125G.m2226e0(c0911j3, c0911j22, new C0911j("slow", new Integer(i10))), 8);
        if (c2576q2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4544g(C2382c4 c2382c4, long j8, C2339Z2 c2339z2, AbstractC3097c abstractC3097c) {
        C2234R3 c2234r3;
        int i8;
        AtomicBoolean atomicBoolean;
        C5457x c5457x;
        C5457x c5457x2;
        InterfaceC7692l0 interfaceC7692l0;
        InterfaceC7692l0 interfaceC7692l02;
        InterfaceC7692l0 interfaceC7692l03;
        InterfaceC7692l0 interfaceC7692l04;
        if (abstractC3097c instanceof C2234R3) {
            c2234r3 = (C2234R3) abstractC3097c;
            int i9 = c2234r3.f8112u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2234r3.f8112u = i9 - Integer.MIN_VALUE;
                C2234R3 c2234r32 = c2234r3;
                Object obj = c2234r32.f8110s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2234r32.f8112u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                    C5457x c5457x3 = new C5457x();
                    C5457x c5457x4 = new C5457x();
                    try {
                        C2275U3 c2275u3 = new C2275U3(c2382c4, atomicBoolean2, c5457x4, c2339z2, c5457x3, null);
                        c2234r32.f8107p = atomicBoolean2;
                        c2234r32.f8108q = c5457x3;
                        c2234r32.f8109r = c5457x4;
                        c2234r32.f8112u = 1;
                        obj = AbstractC7635F.m13218J(j8, c2275u3, c2234r32);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        atomicBoolean = atomicBoolean2;
                        c5457x = c5457x4;
                        c5457x2 = c5457x3;
                    } catch (Throwable th) {
                        th = th;
                        atomicBoolean = atomicBoolean2;
                        c5457x = c5457x4;
                        c5457x2 = c5457x3;
                        interfaceC7692l0 = (InterfaceC7692l0) c5457x.f22113m;
                        if (interfaceC7692l0 != null) {
                            interfaceC7692l0.mo13203c(null);
                        }
                        m4536Y(atomicBoolean, c2382c4);
                        interfaceC7692l02 = (InterfaceC7641I) c5457x2.f22113m;
                        if (interfaceC7692l02 != null) {
                            ((C7716x0) interfaceC7692l02).mo13203c(null);
                        }
                        throw th;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5457x = c2234r32.f8109r;
                    c5457x2 = c2234r32.f8108q;
                    atomicBoolean = c2234r32.f8107p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC7692l0 = (InterfaceC7692l0) c5457x.f22113m;
                        if (interfaceC7692l0 != null) {
                        }
                        m4536Y(atomicBoolean, c2382c4);
                        interfaceC7692l02 = (InterfaceC7641I) c5457x2.f22113m;
                        if (interfaceC7692l02 != null) {
                        }
                        throw th;
                    }
                }
                interfaceC7692l03 = (InterfaceC7692l0) c5457x.f22113m;
                if (interfaceC7692l03 != null) {
                    interfaceC7692l03.mo13203c(null);
                }
                m4536Y(atomicBoolean, c2382c4);
                interfaceC7692l04 = (InterfaceC7641I) c5457x2.f22113m;
                if (interfaceC7692l04 != null) {
                    ((C7716x0) interfaceC7692l04).mo13203c(null);
                }
                return obj;
            }
        }
        c2234r3 = new C2234R3(c2382c4, abstractC3097c);
        C2234R3 c2234r322 = c2234r3;
        Object obj2 = c2234r322.f8110s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2234r322.f8112u;
        if (i8 != 0) {
        }
        interfaceC7692l03 = (InterfaceC7692l0) c5457x.f22113m;
        if (interfaceC7692l03 != null) {
        }
        m4536Y(atomicBoolean, c2382c4);
        interfaceC7692l04 = (InterfaceC7641I) c5457x2.f22113m;
        if (interfaceC7692l04 != null) {
        }
        return obj2;
    }

    /* renamed from: n */
    public static final C0911j m4545n(String str, C11869z c11869z) {
        Double d8;
        Double d9 = null;
        AbstractC11857n abstractC11857n = c11869z != null ? (AbstractC11857n) c11869z.get(str) : null;
        C11849f c11849f = abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null;
        if (c11849f == null) {
            return new C0911j(null, null);
        }
        Object m2302N0 = AbstractC1147p.m2302N0(0, c11849f);
        AbstractC11841E abstractC11841E = m2302N0 instanceof AbstractC11841E ? (AbstractC11841E) m2302N0 : null;
        if (abstractC11841E != null) {
            C11557A c11557a = AbstractC11858o.f50173a;
            d8 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
        } else {
            d8 = null;
        }
        Object m2302N02 = AbstractC1147p.m2302N0(1, c11849f);
        AbstractC11841E abstractC11841E2 = m2302N02 instanceof AbstractC11841E ? (AbstractC11841E) m2302N02 : null;
        if (abstractC11841E2 != null) {
            C11557A c11557a2 = AbstractC11858o.f50173a;
            d9 = AbstractC7055v.m12381w0(abstractC11841E2.mo19035a());
        }
        return new C0911j(d8, d9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public static AbstractC11857n m4546t(AbstractC11857n abstractC11857n) {
        String m19048e;
        Integer m12394L0;
        if (abstractC11857n instanceof C11849f) {
            C11849f c11849f = (C11849f) abstractC11857n;
            if (c11849f.f50146m.size() >= 2) {
                AbstractC11857n abstractC11857n2 = c11849f.get(0);
                AbstractC11841E abstractC11841E = abstractC11857n2 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n2 : null;
                if (abstractC11841E == null || (m19048e = AbstractC11858o.m19048e(abstractC11841E)) == null || (m12394L0 = AbstractC7056w.m12394L0(m19048e)) == null) {
                    return abstractC11857n;
                }
                int intValue = m12394L0.intValue();
                AbstractC11857n abstractC11857n3 = c11849f.get(1);
                if (intValue != 0) {
                    if (intValue != 1 || !(abstractC11857n3 instanceof C11849f)) {
                        return abstractC11857n3;
                    }
                    Iterable iterable = (Iterable) abstractC11857n3;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(m4546t((AbstractC11857n) it.next()));
                    }
                    return new C11849f(arrayList);
                }
                if (!(abstractC11857n3 instanceof C11869z)) {
                    return abstractC11857n3;
                }
                Map map = (Map) abstractC11857n3;
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), m4546t((AbstractC11857n) entry.getValue()));
                }
                return new C11869z(linkedHashMap);
            }
        }
        if (!(abstractC11857n instanceof C11869z)) {
            return abstractC11857n;
        }
        Map map2 = (Map) abstractC11857n;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), m4546t((AbstractC11857n) entry2.getValue()));
        }
        return new C11869z(linkedHashMap2);
    }

    /* renamed from: u */
    public static long m4547u(Media media) {
        String status = media.getStatus();
        if (status == null) {
            return 21600000L;
        }
        int hashCode = status.hashCode();
        return hashCode != -1418760476 ? hashCode != -1031784143 ? (hashCode == 108966002 && status.equals("FINISHED")) ? 2592000000L : 21600000L : !status.equals("CANCELLED") ? 21600000L : 2592000000L : !status.equals("RELEASING") ? 21600000L : 3600000L;
    }

    /* renamed from: y */
    public static double m4548y(Media media, C2590r2 c2590r2) {
        Double valueOf;
        Double valueOf2;
        Iterator it = m4535W(media).iterator();
        if (it.hasNext()) {
            String str = (String) it.next();
            C7047n c7047n = AbstractC2017B9.f7277a;
            double m4176p = AbstractC2017B9.m4176p(str, c2590r2.m4830b());
            while (it.hasNext()) {
                String str2 = (String) it.next();
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str2, c2590r2.m4830b()));
            }
            valueOf = Double.valueOf(m4176p);
        } else {
            valueOf = null;
        }
        double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
        Iterator it2 = m4535W(media).iterator();
        if (it2.hasNext()) {
            String str3 = (String) it2.next();
            C7047n c7047n3 = AbstractC2017B9.f7277a;
            double m4176p2 = AbstractC2017B9.m4176p(str3, c2590r2.m4829a());
            while (it2.hasNext()) {
                String str4 = (String) it2.next();
                C7047n c7047n4 = AbstractC2017B9.f7277a;
                m4176p2 = Math.max(m4176p2, AbstractC2017B9.m4176p(str4, c2590r2.m4829a()));
            }
            valueOf2 = Double.valueOf(m4176p2);
        } else {
            valueOf2 = null;
        }
        double max = Math.max(doubleValue, valueOf2 != null ? valueOf2.doubleValue() : 0.0d);
        Integer seasonYear = media.getSeasonYear();
        if (seasonYear != null) {
            int intValue = seasonYear.intValue();
            C7045l m12323b = AbstractC8939a.m14907a("\\b(19|20)\\d{2}\\b").m12323b(c2590r2.m4830b(), 0);
            Integer m12394L0 = m12323b != null ? AbstractC7056w.m12394L0(m12323b.m12319c()) : null;
            if (m12394L0 != null) {
                max *= m12394L0.intValue() == intValue ? 1.15d : 0.55d;
            }
        }
        if (max > 1.0d) {
            return 1.0d;
        }
        return max;
    }

    /* renamed from: z */
    public static String m4549z(String str) {
        String str2;
        String quote = Pattern.quote("id");
        String m378A = AbstractC0165m.m378A(quote, "quote(...)", "data-", quote, "=[\"']([^\"']*)[\"']");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        AbstractC5444k.m9028h(m378A, "pattern");
        Pattern compile = Pattern.compile(m378A, C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        AbstractC5444k.m9028h(str, "input");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (m6403k == null || (str2 = (String) ((C1127I) m6403k.m12317a()).get(1)) == null) {
            return null;
        }
        return AbstractC2017B9.m4166f(str2);
    }

    /* renamed from: B */
    public final C11869z m4550B(String str) {
        int m12352a1 = AbstractC7049p.m12352a1(str, "prefetchedHls", 0, false, 6);
        if (m12352a1 >= 0) {
            int m12356e1 = AbstractC7049p.m12356e1(m12352a1, 4, str, "props=\"");
            Integer valueOf = Integer.valueOf(m12356e1);
            if (m12356e1 < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue() + 7;
                int m12351Z0 = AbstractC7049p.m12351Z0(str, '\"', intValue, 4);
                Integer valueOf2 = Integer.valueOf(m12351Z0);
                if (m12351Z0 <= intValue) {
                    valueOf2 = null;
                }
                if (valueOf2 != null) {
                    int intValue2 = valueOf2.intValue();
                    C7047n c7047n = AbstractC2017B9.f7277a;
                    String substring = str.substring(intValue, intValue2);
                    AbstractC5444k.m9027g(substring, "substring(...)");
                    AbstractC11857n m19040d = this.f8617a.m19040d(AbstractC2017B9.m4166f(substring));
                    C11869z c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                    if (c11869z != null) {
                        Map map = c11869z.f50184m;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            linkedHashMap.put(entry.getKey(), m4546t((AbstractC11857n) entry.getValue()));
                        }
                        return new C11869z(linkedHashMap);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4551D(String str, Map map, AbstractC3097c abstractC3097c) {
        C2395d3 c2395d3;
        int i8;
        C11862s c11862s;
        if (abstractC3097c instanceof C2395d3) {
            c2395d3 = (C2395d3) abstractC3097c;
            int i9 = c2395d3.f8680s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2395d3.f8680s = i9 - Integer.MIN_VALUE;
                Object obj = c2395d3.f8678q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2395d3.f8680s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Map m2230i0 = AbstractC1125G.m2230i0(map, new C0911j("Accept", "application/json, */*"));
                    C11862s c11862s2 = this.f8617a;
                    c2395d3.f8677p = c11862s2;
                    c2395d3.f8680s = 1;
                    Object m4553F = m4553F(c2395d3, str, m2230i0);
                    if (m4553F == obj2) {
                        return obj2;
                    }
                    obj = m4553F;
                    c11862s = c11862s2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11862s = c2395d3.f8677p;
                    AbstractC4759u.m7881Y(obj);
                }
                return c11862s.m19040d((String) obj);
            }
        }
        c2395d3 = new C2395d3(this, abstractC3097c);
        Object obj3 = c2395d3.f8678q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2395d3.f8680s;
        if (i8 != 0) {
        }
        return c11862s.m19040d((String) obj3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x036c, code lost:
    
        if (r2 != r9) goto L40;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4552E(String str, Media media, boolean z8, AbstractC3097c abstractC3097c) {
        C2437g3 c2437g3;
        C2437g3 c2437g32;
        C2003A9 m4167g;
        boolean z9;
        String m4160d;
        C2003A9 c2003a9;
        Media media2;
        C2665w7 c2665w7;
        if (abstractC3097c instanceof C2437g3) {
            c2437g3 = (C2437g3) abstractC3097c;
            int i8 = c2437g3.f8836v;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c2437g3.f8836v = i8 - Integer.MIN_VALUE;
                c2437g32 = c2437g3;
                Object obj = c2437g32.f8834t;
                Object obj2 = EnumC2975a.f10724m;
                InterfaceC2717d interfaceC2717d = null;
                switch (c2437g32.f8836v) {
                    case 0:
                        AbstractC4759u.m7881Y(obj);
                        m4167g = AbstractC2017B9.m4167g(str);
                        if (m4167g == null) {
                            throw new IllegalStateException("Invalid native provider episode id: ".concat(str).toString());
                        }
                        if (AbstractC5444k.m9023c(m4167g.m4160d(), "onepace")) {
                            String m4158b = m4167g.m4158b();
                            int m4159c = m4167g.m4159c();
                            c2437g32.f8836v = 1;
                            Object m4751g = this.f8615H.m4751g(m4159c, c2437g32, m4158b);
                            if (m4751g != obj2) {
                                return m4751g;
                            }
                        } else {
                            if (media != null) {
                                this.f8626j.put(new Integer(m4167g.m4157a()), media);
                            }
                            int m4157a = m4167g.m4157a();
                            c2437g32.f8831q = m4167g;
                            c2437g32.f8830p = z8;
                            c2437g32.f8836v = 2;
                            Object m4554I = m4554I(m4157a, c2437g32);
                            if (m4554I != obj2) {
                                obj = m4554I;
                                z9 = z8;
                                Media media3 = (Media) obj;
                                m4160d = m4167g.m4160d();
                                switch (m4160d.hashCode()) {
                                    case -1224572660:
                                        if (m4160d.equals("hanime")) {
                                            int m4159c2 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 32;
                                            Object m4454f = this.f8612E.m4454f(media3, m4159c2, c2437g32);
                                            if (m4454f != obj2) {
                                                return m4454f;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -1140028133:
                                        if (m4160d.equals("toonhub")) {
                                            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                            C2478j2 c2478j2 = new C2478j2(this, media3, m4167g, 3);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 23;
                                            Object m13210B = AbstractC7635F.m13210B(executorC10362d, c2478j2, c2437g32);
                                            if (m13210B != obj2) {
                                                return m13210B;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -1014802015:
                                        if (m4160d.equals("rareanimes")) {
                                            ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j22 = new C2478j2(this, media3, m4167g, 4);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 24;
                                            Object m13210B2 = AbstractC7635F.m13210B(executorC10362d2, c2478j22, c2437g32);
                                            if (m13210B2 != obj2) {
                                                return m13210B2;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -857227474:
                                        if (m4160d.equals("anichan")) {
                                            ExecutorC10362d executorC10362d3 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j23 = new C2478j2(this, media3, m4167g, 11);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 14;
                                            Object m13210B3 = AbstractC7635F.m13210B(executorC10362d3, c2478j23, c2437g32);
                                            if (m13210B3 != obj2) {
                                                return m13210B3;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -856981829:
                                        if (m4160d.equals("anikoto")) {
                                            String m4158b2 = m4167g.m4158b();
                                            int m4159c3 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 5;
                                            Object m4565i = m4565i(media3, m4158b2, m4159c3, c2437g32);
                                            if (m4565i != obj2) {
                                                return m4565i;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -856932268:
                                        if (m4160d.equals("animegg")) {
                                            String m4158b3 = m4167g.m4158b();
                                            int m4159c4 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 29;
                                            Object m4571p = m4571p(media3, m4158b3, m4159c4, c2437g32);
                                            if (m4571p != obj2) {
                                                return m4571p;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -856902345:
                                        if (m4160d.equals("anineko")) {
                                            String m4158b4 = m4167g.m4158b();
                                            int m4159c5 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 30;
                                            Object m4572q = m4572q(media3, m4158b4, m4159c5, c2437g32);
                                            if (m4572q != obj2) {
                                                return m4572q;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -856535160:
                                        if (m4160d.equals("anizone")) {
                                            int m4159c6 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 28;
                                            Object m4573r = m4573r(media3, m4159c6, c2437g32);
                                            if (m4573r != obj2) {
                                                return m4573r;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -803502969:
                                        if (m4160d.equals("anidbapp")) {
                                            InterfaceC5042c c2451h3 = new C2451h3(this, media3, m4167g, interfaceC2717d, 1);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 4;
                                            C2588r0 c2588r0 = this.f8631o;
                                            Object m4563Z = m4563Z("anidbapp", media3, new C1799C0(1, c2588r0), new C2221Q3(0, c2588r0), new C1799C0(2, c2588r0), new C2394d2(2), c2451h3, c2437g32);
                                            if (m4563Z != obj2) {
                                                return m4563Z;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -795101784:
                                        if (m4160d.equals("animeav1")) {
                                            ExecutorC10362d executorC10362d4 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j24 = new C2478j2(this, media3, m4167g, 1);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 18;
                                            Object m13210B4 = AbstractC7635F.m13210B(executorC10362d4, c2478j24, c2437g32);
                                            if (m13210B4 != obj2) {
                                                return m13210B4;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case -795092769:
                                        if (m4160d.equals("animekai")) {
                                            ExecutorC10362d executorC10362d5 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j25 = new C2478j2(this, media3, m4167g, 6);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 8;
                                            Object m13210B5 = AbstractC7635F.m13210B(executorC10362d5, c2478j25, c2437g32);
                                            if (m13210B5 != obj2) {
                                                return m13210B5;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 105931:
                                        if (m4160d.equals("kaa")) {
                                            ExecutorC10362d executorC10362d6 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j26 = new C2478j2(this, media3, m4167g, 7);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 9;
                                            Object m13210B6 = AbstractC7635F.m13210B(executorC10362d6, c2478j26, c2437g32);
                                            if (m13210B6 != obj2) {
                                                return m13210B6;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 3500357:
                                        if (m4160d.equals("rift")) {
                                            InterfaceC5042c c2451h32 = new C2451h3(this, media3, m4167g, interfaceC2717d, 0);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 26;
                                            C2501kb c2501kb = this.f8616I;
                                            Object m4563Z2 = m4563Z("rift", media3, new C1799C0(3, c2501kb), new C2221Q3(1, c2501kb), new C1799C0(4, c2501kb), new C2394d2(3), c2451h32, c2437g32);
                                            if (m4563Z2 != obj2) {
                                                return m4563Z2;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 3676151:
                                        if (m4160d.equals("xfdm")) {
                                            c2437g32.f8831q = m4167g;
                                            c2437g32.f8832r = media3;
                                            c2437g32.f8836v = 20;
                                            Object m4576w = m4576w(media3, c2437g32);
                                            if (m4576w != obj2) {
                                                c2003a9 = m4167g;
                                                media2 = media3;
                                                obj = m4576w;
                                                c2665w7 = (C2665w7) obj;
                                                int id = media2.getId();
                                                c2437g32.f8831q = c2003a9;
                                                c2437g32.f8832r = media2;
                                                c2437g32.f8833s = c2665w7;
                                                c2437g32.f8836v = 21;
                                                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2141K7(id, this.f8620d, null), c2437g32);
                                                break;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 3744601:
                                        if (m4160d.equals("zoko")) {
                                            ExecutorC10362d executorC10362d7 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j27 = new C2478j2(this, media3, m4167g, 12);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 15;
                                            Object m13210B7 = AbstractC7635F.m13210B(executorC10362d7, c2478j27, c2437g32);
                                            if (m13210B7 != obj2) {
                                                return m13210B7;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 53641103:
                                        if (m4160d.equals("animeheaven")) {
                                            ExecutorC10362d executorC10362d8 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j28 = new C2478j2(this, media3, m4167g, 10);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 12;
                                            Object m13210B8 = AbstractC7635F.m13210B(executorC10362d8, c2478j28, c2437g32);
                                            if (m13210B8 != obj2) {
                                                return m13210B8;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 92963033:
                                        if (m4160d.equals("anipm")) {
                                            ExecutorC10362d executorC10362d9 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j29 = new C2478j2(this, media3, m4167g, 13);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 16;
                                            Object m13210B9 = AbstractC7635F.m13210B(executorC10362d9, c2478j29, c2437g32);
                                            if (m13210B9 != obj2) {
                                                return m13210B9;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 413687453:
                                        if (m4160d.equals("animedekho")) {
                                            ExecutorC10362d executorC10362d10 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j210 = new C2478j2(this, media3, m4167g, 8);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 10;
                                            Object m13210B10 = AbstractC7635F.m13210B(executorC10362d10, c2478j210, c2437g32);
                                            if (m13210B10 != obj2) {
                                                return m13210B10;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 424121897:
                                        if (m4160d.equals("animeonsen")) {
                                            ExecutorC10362d executorC10362d11 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j211 = new C2478j2(this, media3, m4167g, 14);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 17;
                                            Object m13210B11 = AbstractC7635F.m13210B(executorC10362d11, c2478j211, c2437g32);
                                            if (m13210B11 != obj2) {
                                                return m13210B11;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1064924605:
                                        if (m4160d.equals("kartoons")) {
                                            ExecutorC10362d executorC10362d12 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j212 = new C2478j2(this, media3, m4167g, 9);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 11;
                                            Object m13210B12 = AbstractC7635F.m13210B(executorC10362d12, c2478j212, c2437g32);
                                            if (m13210B12 != obj2) {
                                                return m13210B12;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1080711713:
                                        if (m4160d.equals("reanime")) {
                                            String m4158b5 = m4167g.m4158b();
                                            int m4159c7 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 27;
                                            Object m4559Q = m4559Q(media3, m4158b5, m4159c7, c2437g32);
                                            if (m4559Q != obj2) {
                                                return m4559Q;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1082505186:
                                        if (m4160d.equals("recloud")) {
                                            int id2 = media3.getId();
                                            int m4159c8 = m4167g.m4159c();
                                            String m4158b6 = m4167g.m4158b();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 13;
                                            Object m10090a0 = this.f8636t.m10090a0(id2, m4159c8, m4158b6, c2437g32);
                                            if (m10090a0 != obj2) {
                                                return m10090a0;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1121934964:
                                        if (m4160d.equals("animekhor")) {
                                            ExecutorC10362d executorC10362d13 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j213 = new C2478j2(this, media3, m4167g, 2);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 19;
                                            Object m13210B13 = AbstractC7635F.m13210B(executorC10362d13, c2478j213, c2437g32);
                                            if (m13210B13 != obj2) {
                                                return m13210B13;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1122076962:
                                        if (m4160d.equals("animepahe")) {
                                            String m4158b7 = m4167g.m4158b();
                                            int m4159c9 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 3;
                                            C6496e c6496e = this.f8630n;
                                            c6496e.getClass();
                                            Object m4773l = C2542na.f9166a.m4773l(new C2696ya(c6496e, media3, m4159c9, m4158b7, null), c2437g32);
                                            if (m4773l != obj2) {
                                                return m4773l;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1180564113:
                                        if (m4160d.equals("uniquestream")) {
                                            ExecutorC10362d executorC10362d14 = AbstractC7655P.f31476b;
                                            C2478j2 c2478j214 = new C2478j2(this, media3, m4167g, 5);
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 25;
                                            Object m13210B14 = AbstractC7635F.m13210B(executorC10362d14, c2478j214, c2437g32);
                                            if (m13210B14 != obj2) {
                                                return m13210B14;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1214079464:
                                        if (m4160d.equals("hstream")) {
                                            int m4159c10 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 34;
                                            Object m4868d = this.f8614G.m4868d(media3, m4159c10, c2437g32);
                                            if (m4868d != obj2) {
                                                return m4868d;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1527012578:
                                        if (m4160d.equals("2dhive")) {
                                            String m4158b8 = m4167g.m4158b();
                                            int m4159c11 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 31;
                                            Object m4562X = m4562X(media3, m4158b8, m4159c11, c2437g32);
                                            if (m4562X != obj2) {
                                                return m4562X;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1772290043:
                                        if (m4160d.equals("hentaihaven")) {
                                            int m4159c12 = m4167g.m4159c();
                                            c2437g32.f8831q = null;
                                            c2437g32.f8836v = 33;
                                            Object m4666d = this.f8613F.m4666d(media3, m4159c12, c2437g32);
                                            if (m4666d != obj2) {
                                                return m4666d;
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    case 1799938931:
                                        if (m4160d.equals("allanime")) {
                                            if (z9) {
                                                String m4158b9 = m4167g.m4158b();
                                                int m4159c13 = m4167g.m4159c();
                                                c2437g32.f8831q = null;
                                                c2437g32.f8836v = 6;
                                                Object m4641r = this.f8628l.m4641r(media3, m4158b9, m4159c13, c2437g32);
                                                if (m4641r != obj2) {
                                                    return m4641r;
                                                }
                                            } else {
                                                ExecutorC10362d executorC10362d15 = AbstractC7655P.f31476b;
                                                C2478j2 c2478j215 = new C2478j2(this, media3, m4167g, 0);
                                                c2437g32.f8831q = null;
                                                c2437g32.f8836v = 7;
                                                Object m13210B15 = AbstractC7635F.m13210B(executorC10362d15, c2478j215, c2437g32);
                                                if (m13210B15 != obj2) {
                                                    return m13210B15;
                                                }
                                            }
                                        }
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                    default:
                                        throw new IllegalStateException(("Unsupported native provider: " + m4167g.m4160d()).toString());
                                }
                            }
                        }
                    case 1:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 2:
                        z9 = c2437g32.f8830p;
                        m4167g = c2437g32.f8831q;
                        AbstractC4759u.m7881Y(obj);
                        Media media32 = (Media) obj;
                        m4160d = m4167g.m4160d();
                        switch (m4160d.hashCode()) {
                            case -1224572660:
                                break;
                            case -1140028133:
                                break;
                            case -1014802015:
                                break;
                            case -857227474:
                                break;
                            case -856981829:
                                break;
                            case -856932268:
                                break;
                            case -856902345:
                                break;
                            case -856535160:
                                break;
                            case -803502969:
                                break;
                            case -795101784:
                                break;
                            case -795092769:
                                break;
                            case 105931:
                                break;
                            case 3500357:
                                break;
                            case 3676151:
                                break;
                            case 3744601:
                                break;
                            case 53641103:
                                break;
                            case 92963033:
                                break;
                            case 413687453:
                                break;
                            case 424121897:
                                break;
                            case 1064924605:
                                break;
                            case 1080711713:
                                break;
                            case 1082505186:
                                break;
                            case 1121934964:
                                break;
                            case 1122076962:
                                break;
                            case 1180564113:
                                break;
                            case 1214079464:
                                break;
                            case 1527012578:
                                break;
                            case 1772290043:
                                break;
                            case 1799938931:
                                break;
                        }
                    case 3:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 4:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 5:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 6:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 7:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 8:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 9:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 10:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 11:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case AbstractC12295c.f51960e /* 15 */:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 16:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 17:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 18:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 19:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 20:
                        Media media4 = c2437g32.f8832r;
                        C2003A9 c2003a92 = c2437g32.f8831q;
                        AbstractC4759u.m7881Y(obj);
                        c2003a9 = c2003a92;
                        media2 = media4;
                        c2665w7 = (C2665w7) obj;
                        int id3 = media2.getId();
                        c2437g32.f8831q = c2003a9;
                        c2437g32.f8832r = media2;
                        c2437g32.f8833s = c2665w7;
                        c2437g32.f8836v = 21;
                        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2141K7(id3, this.f8620d, null), c2437g32);
                        break;
                    case 21:
                        c2665w7 = c2437g32.f8833s;
                        media2 = c2437g32.f8832r;
                        c2003a9 = c2437g32.f8831q;
                        AbstractC4759u.m7881Y(obj);
                        Media media5 = media2;
                        InterfaceC5042c c2423f3 = new C2423f3(this, media5, c2665w7, (C2414e8) obj, c2003a9, null);
                        c2437g32.f8831q = null;
                        c2437g32.f8832r = null;
                        c2437g32.f8833s = null;
                        c2437g32.f8836v = 22;
                        C2243Rc c2243Rc = this.f8608A;
                        Object m4563Z3 = m4563Z("xfdm", media5, new C1799C0(5, c2243Rc), new C2221Q3(2, c2243Rc), new C1799C0(6, c2243Rc), new C2394d2(2), c2423f3, c2437g32);
                        return m4563Z3 == obj2 ? obj2 : m4563Z3;
                    case 22:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 23:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 24:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 25:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 26:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 27:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 28:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 29:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 30:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 31:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 32:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 33:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 34:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c2437g3 = new C2437g3(this, abstractC3097c);
        c2437g32 = c2437g3;
        Object obj3 = c2437g32.f8834t;
        Object obj22 = EnumC2975a.f10724m;
        InterfaceC2717d interfaceC2717d2 = null;
        switch (c2437g32.f8836v) {
        }
    }

    /* renamed from: F */
    public final Object m4553F(InterfaceC2717d interfaceC2717d, String str, Map map) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/json,*/*");
        final C2007B c2007b = new C2007B(c12472f, 2);
        Map.EL.forEach(map, new BiConsumer() { // from class: K4.d4
            @Override // java.util.function.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                C2007B.this.mo3i(obj, obj2);
            }

            public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
        });
        c12472f.m19714d();
        C0937j m19710b = this.f8621e.m19710b(c12472f.m19712b());
        c7691l.m13312w(new C2465i3(m19710b, 0));
        m19710b.m2009e(new C2479j3(c7691l, str, 0));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4554I(int i8, AbstractC3097c abstractC3097c) {
        C2507l3 c2507l3;
        int i9;
        Media media;
        Media media2;
        if (abstractC3097c instanceof C2507l3) {
            c2507l3 = (C2507l3) abstractC3097c;
            int i10 = c2507l3.f9057s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2507l3.f9057s = i10 - Integer.MIN_VALUE;
                Object obj = c2507l3.f9055q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2507l3.f9057s;
                media = null;
                java.util.Map map = this.f8626j;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Media media3 = (Media) map.get(new Integer(i8));
                    if (media3 != null) {
                        return media3;
                    }
                    c2507l3.f9054p = i8;
                    c2507l3.f9057s = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2672x0(this.f8618b, i8, null), c2507l3);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c2507l3.f9054p;
                    AbstractC4759u.m7881Y(obj);
                }
                media2 = (Media) obj;
                if (media2 != null) {
                    map.put(new Integer(i8), media2);
                    media = media2;
                }
                if (media == null) {
                    return media;
                }
                throw new IllegalStateException(AbstractC0165m.m414z("Anime ", i8, " was not found on AniList"));
            }
        }
        c2507l3 = new C2507l3(this, abstractC3097c);
        Object obj2 = c2507l3.f9055q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2507l3.f9057s;
        media = null;
        java.util.Map map2 = this.f8626j;
        if (i9 != 0) {
        }
        media2 = (Media) obj2;
        if (media2 != null) {
        }
        if (media == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4555K(String str, String str2, AbstractC3097c abstractC3097c) {
        C2521m3 c2521m3;
        int i8;
        if (abstractC3097c instanceof C2521m3) {
            c2521m3 = (C2521m3) abstractC3097c;
            int i9 = c2521m3.f9097s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2521m3.f9097s = i9 - Integer.MIN_VALUE;
                Object obj = c2521m3.f9095q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2521m3.f9097s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2535n3 c2535n3 = new C2535n3(this, str2, null);
                    c2521m3.f9094p = str;
                    c2521m3.f9097s = 1;
                    obj = AbstractC5852a.m9655R(str, c2535n3, c2521m3);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c2521m3.f9094p;
                    AbstractC4759u.m7881Y(obj);
                }
                String str3 = (String) obj;
                C3057n0.f11008a.m5415e("MegaPlay manifest using=".concat(str3 != null ? "unavailable" : str3.equals(str) ? "master" : "legacy"));
                return str3;
            }
        }
        c2521m3 = new C2521m3(this, abstractC3097c);
        Object obj2 = c2521m3.f9095q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2521m3.f9097s;
        if (i8 != 0) {
        }
        String str32 = (String) obj2;
        C3057n0.f11008a.m5415e("MegaPlay manifest using=".concat(str32 != null ? "unavailable" : str32.equals(str) ? "master" : "legacy"));
        return str32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x016a, code lost:
    
        if (r0.isEmpty() == false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0108 -> B:12:0x010c). Please report as a decompilation issue!!! */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4556L(String str, String str2, String str3, AbstractC3097c abstractC3097c) {
        C2549o3 c2549o3;
        int i8;
        String str4;
        Object m7903z;
        Iterator it;
        Object m7903z2;
        List list;
        String str5 = str2;
        int i9 = 3;
        if (abstractC3097c instanceof C2549o3) {
            c2549o3 = (C2549o3) abstractC3097c;
            int i10 = c2549o3.f9198u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2549o3.f9198u = i10 - Integer.MIN_VALUE;
                Object obj = c2549o3.f9196s;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2549o3.f9198u;
                ConcurrentHashMap concurrentHashMap = this.f8624h;
                List list2 = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    str4 = str;
                    C2632u2 c2632u2 = (C2632u2) concurrentHashMap.get(str4);
                    if (c2632u2 != null) {
                        if (SystemClock.elapsedRealtime() >= c2632u2.m4879a()) {
                            c2632u2 = null;
                        }
                        if (c2632u2 != null) {
                            return c2632u2.m4880b();
                        }
                    }
                    C7047n c7047n = AbstractC2410e4.f8727a;
                    AbstractC5444k.m9028h(str3, "pageHtml");
                    AbstractC5444k.m9028h(str5, "embedUrl");
                    try {
                        URI uri = new URI(str5);
                        m7903z = uri.getScheme() + "://" + uri.getAuthority();
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    it = AbstractC1147p.m2326l1(AbstractC6904o.m12199B0(new C3998j(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC2410e4.f8729c, str3), new C1995A1(str5, 2)), new C1995A1((String) m7903z, i9)), new C0340b(22)), new C2133K(13), 1)), 3).iterator();
                    if (it.hasNext()) {
                    }
                    if (list2 == null) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Iterator it2 = c2549o3.f9195r;
                    String str6 = c2549o3.f9194q;
                    String str7 = c2549o3.f9193p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    m7903z2 = (String) obj;
                    String str8 = str6;
                    it = it2;
                    str5 = str8;
                    str4 = str7;
                    Throwable m1988a = C0914m.m1988a(m7903z2);
                    if (m1988a == null && (m1988a instanceof CancellationException)) {
                        throw m1988a;
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    String str9 = (String) m7903z2;
                    if (str9 != null) {
                        list = AbstractC6904o.m12199B0(new C3998j(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC2410e4.f8728b, str9), new C2394d2(10)), new C0340b(22)), new C1554K(9, new C2133K(14)), 1));
                    }
                    list = null;
                    if (list != null) {
                        list2 = list;
                        if (list2 == null) {
                            return AbstractC4759u.m7871M("stream/getSources");
                        }
                        List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2318d1(list2, "stream/getSources"));
                        concurrentHashMap.put(str4, new C2632u2(SystemClock.elapsedRealtime() + 1800000, m2295G0));
                        return m2295G0;
                    }
                    if (it.hasNext()) {
                        String str10 = (String) it.next();
                        try {
                        } catch (Throwable th3) {
                            Iterator it3 = it;
                            str6 = str5;
                            it2 = it3;
                            str7 = str4;
                            m7903z2 = AbstractC4759u.m7903z(th3);
                        }
                        java.util.Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("Referer", str5));
                        c2549o3.f9193p = str4;
                        c2549o3.f9194q = str5;
                        c2549o3.f9195r = it;
                        c2549o3.f9198u = 1;
                        obj = m4553F(c2549o3, str10, m2225d0);
                        if (obj == obj2) {
                            return obj2;
                        }
                        Iterator it4 = it;
                        str6 = str5;
                        it2 = it4;
                        str7 = str4;
                        m7903z2 = (String) obj;
                        String str82 = str6;
                        it = it2;
                        str5 = str82;
                        str4 = str7;
                        Throwable m1988a2 = C0914m.m1988a(m7903z2);
                        if (m1988a2 == null) {
                        }
                        if (m7903z2 instanceof C0913l) {
                        }
                        String str92 = (String) m7903z2;
                        if (str92 != null) {
                        }
                        list = null;
                        if (list != null) {
                        }
                        if (it.hasNext()) {
                        }
                    }
                    if (list2 == null) {
                    }
                }
            }
        }
        c2549o3 = new C2549o3(this, abstractC3097c);
        Object obj3 = c2549o3.f9196s;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2549o3.f9198u;
        ConcurrentHashMap concurrentHashMap2 = this.f8624h;
        List list22 = null;
        if (i8 != 0) {
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x02ae -> B:141:0x02b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:175:0x02ca -> B:145:0x02ce). Please report as a decompilation issue!!! */
    /* renamed from: M */
    public final java.lang.Object m4557M(p091K4.C2604s2 r35, p111M6.AbstractC3097c r36) {
        /*
            Method dump skipped, instructions count: 1772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p091K4.C2382c4.m4557M(K4.s2, M6.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4558N(C2618t2 c2618t2, String str, AbstractC3097c abstractC3097c) {
        C2577q3 c2577q3;
        int i8;
        Object obj;
        String concat;
        Throwable th;
        String str2;
        C2618t2 c2618t22;
        String str3;
        Object m7903z;
        Throwable m1988a;
        C2618t2 c2618t23;
        Object obj2;
        if (abstractC3097c instanceof C2577q3) {
            c2577q3 = (C2577q3) abstractC3097c;
            int i9 = c2577q3.f9277u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2577q3.f9277u = i9 - Integer.MIN_VALUE;
                Object obj3 = c2577q3.f9275s;
                Object obj4 = EnumC2975a.f10724m;
                i8 = c2577q3.f9277u;
                long j8 = 0;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    Iterator it = c2618t2.m4863d().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((StreamItem) obj).isHls()) {
                            break;
                        }
                    }
                    StreamItem streamItem = (StreamItem) obj;
                    String m4601a = AbstractC2410e4.m4601a(streamItem != null ? streamItem.getUrl() : null);
                    if (m4601a == null) {
                        return new Long(0L);
                    }
                    SubtitleItem subtitleItem = (SubtitleItem) AbstractC1147p.m2301M0(c2618t2.m4864e());
                    String m4601a2 = AbstractC2410e4.m4601a(subtitleItem != null ? subtitleItem.getUrl() : null);
                    if (m4601a2 == null) {
                        return new Long(0L);
                    }
                    if (m4601a.equals(m4601a2)) {
                        return new Long(0L);
                    }
                    String m4861b = c2618t2.m4861b();
                    if (!AbstractC7056w.m12383A0(m4861b, "/dub", false)) {
                        m4861b = null;
                    }
                    if (m4861b == null || (concat = AbstractC7049p.m12344S0(3, m4861b).concat("sub")) == null) {
                        return new Long(0L);
                    }
                    try {
                        C2604s2 c2604s2 = new C2604s2(concat, str, null);
                        c2577q3.f9272p = c2618t2;
                        c2577q3.f9273q = m4601a;
                        c2577q3.f9274r = m4601a2;
                        c2577q3.f9277u = 1;
                        Object m4557M = m4557M(c2604s2, c2577q3);
                        if (m4557M == obj4) {
                            return obj4;
                        }
                        obj3 = m4557M;
                        str2 = m4601a;
                        c2618t22 = c2618t2;
                        str3 = m4601a2;
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = m4601a;
                        c2618t22 = c2618t2;
                        str3 = m4601a2;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        c2618t23 = (C2618t2) m7903z;
                        if (c2618t23 != null) {
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = c2577q3.f9274r;
                    str2 = c2577q3.f9273q;
                    c2618t22 = c2577q3.f9272p;
                    try {
                        AbstractC4759u.m7881Y(obj3);
                    } catch (Throwable th3) {
                        th = th3;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        c2618t23 = (C2618t2) m7903z;
                        if (c2618t23 != null) {
                        }
                    }
                }
                m7903z = (C2618t2) obj3;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                c2618t23 = (C2618t2) m7903z;
                if (c2618t23 != null) {
                    return new Long(0L);
                }
                Iterator it2 = c2618t23.m4863d().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    if (((StreamItem) obj2).isHls()) {
                        break;
                    }
                }
                StreamItem streamItem2 = (StreamItem) obj2;
                if (!AbstractC5444k.m9023c(AbstractC2410e4.m4601a(streamItem2 != null ? streamItem2.getUrl() : null), str3)) {
                    return new Long(0L);
                }
                SkipTimes m4862c = c2618t22.m4862c();
                Double introStart = m4862c != null ? m4862c.getIntroStart() : null;
                SkipTimes m4862c2 = c2618t23.m4862c();
                Double introStart2 = m4862c2 != null ? m4862c2.getIntroStart() : null;
                if (introStart != null) {
                    double doubleValue = introStart.doubleValue();
                    if (introStart2 != null) {
                        long doubleValue2 = (long) ((doubleValue - introStart2.doubleValue()) * 1000.0d);
                        long abs = Math.abs(doubleValue2);
                        if (1000 <= abs && abs < 60001) {
                            j8 = doubleValue2;
                        }
                    }
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                StringBuilder m519t = AbstractC0203L.m519t("MegaPlay borrowed subtitles stream=", str2, " subs=", str3, " offsetMs=");
                m519t.append(j8);
                c3057n0.m5415e(m519t.toString());
                return new Long(j8);
            }
        }
        c2577q3 = new C2577q3(this, abstractC3097c);
        Object obj32 = c2577q3.f9275s;
        Object obj42 = EnumC2975a.f10724m;
        i8 = c2577q3.f9277u;
        long j82 = 0;
        if (i8 != 0) {
        }
        m7903z = (C2618t2) obj32;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
        if (m7903z instanceof C0913l) {
        }
        c2618t23 = (C2618t2) m7903z;
        if (c2618t23 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00fd A[Catch: all -> 0x0100, TRY_LEAVE, TryCatch #0 {all -> 0x0100, blocks: (B:106:0x00f9, B:108:0x00fd, B:212:0x00d1), top: B:211:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* JADX WARN: Type inference failed for: r36v0, types: [K4.c4] */
    /* JADX WARN: Type inference failed for: r40v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r40v21 */
    /* JADX WARN: Type inference failed for: r40v22 */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4559Q(Media media, String str, int i8, AbstractC3097c abstractC3097c) {
        C2703z3 c2703z3;
        Object obj;
        int i9;
        C11869z c11869z;
        String str2;
        Throwable th;
        Object m7903z;
        C11869z c11869z2;
        String str3;
        String str4;
        Throwable m1988a;
        Object obj2;
        int size;
        int i10;
        int size2;
        int i11;
        List m2324j1;
        List list;
        C2646v2 c2646v2;
        Set set;
        ArrayList arrayList;
        Object obj3;
        String m4534V;
        Object m7903z2;
        C11869z c11869z3;
        String str5;
        C2646v2 c2646v22;
        Throwable m1988a2;
        List m4479g;
        SkipTimes m4478f;
        String str6;
        List list2;
        List list3;
        SkipTimes skipTimes;
        Object m7903z3;
        ?? r40;
        Throwable m1988a3;
        C2495k5 c2495k5;
        int size3;
        int i12;
        StreamItem copy;
        String str7 = str;
        int i13 = i8;
        if (abstractC3097c instanceof C2703z3) {
            c2703z3 = (C2703z3) abstractC3097c;
            int i14 = c2703z3.f9665x;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c2703z3.f9665x = i14 - Integer.MIN_VALUE;
                C2703z3 c2703z32 = c2703z3;
                obj = c2703z32.f9663v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2703z32.f9665x;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC5444k.m9023c(str7, "dub")) {
                        c11869z = null;
                        if (f8607J.contains(new C0911j(new Integer(media.getId()), new Integer(i13)))) {
                            throw new IllegalStateException(AbstractC0165m.m414z("ReAnime episode ", i13, " DUB has a known unsynchronized audio track"));
                        }
                    } else {
                        c11869z = null;
                    }
                    str2 = "https://reanime.to";
                    try {
                        String str8 = "https://reanime.to/api/flix/" + media.getId() + "/" + i13;
                        c2703z32.f9657p = str7;
                        c2703z32.f9658q = "https://reanime.to";
                        c2703z32.f9662u = i13;
                        c2703z32.f9665x = 1;
                        obj = m4551D(str8, C1119A.f3913m, c2703z32);
                        c11869z = c11869z;
                    } catch (Throwable th2) {
                        th = th2;
                        m7903z = AbstractC4759u.m7903z(th);
                        c11869z2 = c11869z;
                        str3 = str2;
                        str4 = str7;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        C11869z c11869z4 = (C11869z) m7903z;
                        if (c11869z4 == null) {
                        }
                        if (!(r0 instanceof C11849f)) {
                        }
                        if (obj2 == null) {
                        }
                        ArrayList arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        if (!AbstractC5444k.m9023c(str4, "dub")) {
                        }
                        ArrayList arrayList3 = new ArrayList();
                        size = arrayList2.size();
                        i10 = 0;
                        while (i10 < size) {
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        size2 = arrayList3.size();
                        i11 = 0;
                        while (i11 < size2) {
                        }
                        m2324j1 = AbstractC1147p.m2324j1(arrayList4, new C1554K(8, new C2133K(12)));
                        if (!m2324j1.isEmpty()) {
                        }
                    }
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            skipTimes = c2703z32.f9661t;
                            list3 = (List) c2703z32.f9660s;
                            c2646v22 = (C2646v2) c2703z32.f9659r;
                            list2 = (List) c2703z32.f9658q;
                            str6 = c2703z32.f9657p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                c11869z3 = null;
                                try {
                                    m7903z3 = (C2495k5) obj;
                                    r40 = c11869z3;
                                } catch (Throwable th3) {
                                    th = th3;
                                    m7903z3 = AbstractC4759u.m7903z(th);
                                    r40 = c11869z3;
                                    C2646v2 c2646v23 = c2646v22;
                                    SkipTimes skipTimes2 = skipTimes;
                                    List list4 = list3;
                                    m1988a3 = C0914m.m1988a(m7903z3);
                                    if (m1988a3 == null) {
                                    }
                                    if (m7903z3 instanceof C0913l) {
                                    }
                                    c2495k5 = (C2495k5) m7903z3;
                                    ArrayList arrayList5 = new ArrayList();
                                    if (c2495k5 != null) {
                                    }
                                    int i15 = 0;
                                    while (r0.hasNext()) {
                                    }
                                    HashSet hashSet2 = new HashSet();
                                    ArrayList arrayList6 = new ArrayList();
                                    size3 = arrayList5.size();
                                    i12 = 0;
                                    while (i12 < size3) {
                                    }
                                    return new SourcesResult(arrayList6, list4, skipTimes2, null, 0L, 16, null);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c11869z3 = null;
                                m7903z3 = AbstractC4759u.m7903z(th);
                                r40 = c11869z3;
                                C2646v2 c2646v232 = c2646v22;
                                SkipTimes skipTimes22 = skipTimes;
                                List list42 = list3;
                                m1988a3 = C0914m.m1988a(m7903z3);
                                if (m1988a3 == null) {
                                }
                                if (m7903z3 instanceof C0913l) {
                                }
                                c2495k5 = (C2495k5) m7903z3;
                                ArrayList arrayList52 = new ArrayList();
                                if (c2495k5 != null) {
                                }
                                int i152 = 0;
                                while (r0.hasNext()) {
                                }
                                HashSet hashSet22 = new HashSet();
                                ArrayList arrayList62 = new ArrayList();
                                size3 = arrayList52.size();
                                i12 = 0;
                                while (i12 < size3) {
                                }
                                return new SourcesResult(arrayList62, list42, skipTimes22, null, 0L, 16, null);
                            }
                            C2646v2 c2646v2322 = c2646v22;
                            SkipTimes skipTimes222 = skipTimes;
                            List list422 = list3;
                            m1988a3 = C0914m.m1988a(m7903z3);
                            if (m1988a3 == null && (m1988a3 instanceof CancellationException)) {
                                throw m1988a3;
                            }
                            if (m7903z3 instanceof C0913l) {
                                m7903z3 = r40;
                            }
                            c2495k5 = (C2495k5) m7903z3;
                            ArrayList arrayList522 = new ArrayList();
                            if (c2495k5 != null) {
                                copy = r17.copy((r32 & 1) != 0 ? r17.url : null, (r32 & 2) != 0 ? r17.type : null, (r32 & 4) != 0 ? r17.quality : null, (r32 & 8) != 0 ? r17.audio : null, (r32 & 16) != 0 ? r17.referer : null, (r32 & 32) != 0 ? r17.isActive : false, (r32 & 64) != 0 ? r17.width : null, (r32 & 128) != 0 ? r17.height : null, (r32 & 256) != 0 ? r17.playlistKey : c2495k5.m4715a(), (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r17.headers : null, (r32 & 1024) != 0 ? r17.avoidCronet : false, (r32 & 2048) != 0 ? r17.clipStartMs : 0L, (r32 & 4096) != 0 ? r17.clipEndMs : null, (r32 & 8192) != 0 ? m4533U(c2495k5.m4716b(), "hls", AbstractC5147m.m8442m(c2646v2322.m4884a(), " native"), AbstractC5147m.m8442m(m4531P(c2646v2322.m4885b()), "/"), true).verifiedFile : null);
                                arrayList522.add(copy);
                            }
                            int i1522 = 0;
                            for (Object obj4 : AbstractC1147p.m2326l1(list2, 4)) {
                                int i16 = i1522 + 1;
                                if (i1522 < 0) {
                                    AbstractC1148q.m2353p0();
                                    throw r40;
                                }
                                C2646v2 c2646v24 = (C2646v2) obj4;
                                arrayList522.add(m4533U(c2646v24.m4885b(), "embed", AbstractC5147m.m8442m(c2646v24.m4884a(), " embed"), AbstractC5147m.m8442m(str6, "/"), arrayList522.isEmpty() && i1522 == 0));
                                i1522 = i16;
                            }
                            HashSet hashSet222 = new HashSet();
                            ArrayList arrayList622 = new ArrayList();
                            size3 = arrayList522.size();
                            i12 = 0;
                            while (i12 < size3) {
                                Object obj5 = arrayList522.get(i12);
                                i12++;
                                if (hashSet222.add(((StreamItem) obj5).getUrl())) {
                                    arrayList622.add(obj5);
                                }
                            }
                            return new SourcesResult(arrayList622, list422, skipTimes222, null, 0L, 16, null);
                        }
                        c2646v2 = (C2646v2) c2703z32.f9660s;
                        list = (List) c2703z32.f9659r;
                        str3 = (String) c2703z32.f9658q;
                        str4 = c2703z32.f9657p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            c11869z2 = null;
                            try {
                                m7903z2 = (String) obj;
                                c11869z3 = c11869z2;
                            } catch (Throwable th5) {
                                th = th5;
                                m7903z2 = AbstractC4759u.m7903z(th);
                                c11869z3 = c11869z2;
                                str5 = str3;
                                c2646v22 = c2646v2;
                                m1988a2 = C0914m.m1988a(m7903z2);
                                if (m1988a2 == null) {
                                }
                                if (m7903z2 instanceof C0913l) {
                                }
                                String str9 = (String) m7903z2;
                                Object obj6 = C2334Ya.f8418a;
                                m4479g = C2334Ya.m4479g(str9, str4);
                                m4478f = C2334Ya.m4478f(str9);
                                try {
                                    C2481j5 c2481j5 = C2481j5.f8970a;
                                    String m4885b = c2646v22.m4885b();
                                    String str10 = str5 + "/";
                                    c2703z32.f9657p = str5;
                                    c2703z32.f9658q = list;
                                    c2703z32.f9659r = c2646v22;
                                    c2703z32.f9660s = m4479g;
                                    c2703z32.f9661t = m4478f;
                                    c2703z32.f9665x = 3;
                                    obj = c2481j5.m4708e(m4885b, str10, AbstractC10102f.f43275g ? 5000L : 12000L, c2703z32);
                                    if (obj != enumC2975a) {
                                    }
                                    return enumC2975a;
                                } catch (Throwable th6) {
                                    th = th6;
                                    str6 = str5;
                                    list2 = list;
                                    list3 = m4479g;
                                    skipTimes = m4478f;
                                    m7903z3 = AbstractC4759u.m7903z(th);
                                    r40 = c11869z3;
                                    C2646v2 c2646v23222 = c2646v22;
                                    SkipTimes skipTimes2222 = skipTimes;
                                    List list4222 = list3;
                                    m1988a3 = C0914m.m1988a(m7903z3);
                                    if (m1988a3 == null) {
                                    }
                                    if (m7903z3 instanceof C0913l) {
                                    }
                                    c2495k5 = (C2495k5) m7903z3;
                                    ArrayList arrayList5222 = new ArrayList();
                                    if (c2495k5 != null) {
                                    }
                                    int i15222 = 0;
                                    while (r0.hasNext()) {
                                    }
                                    HashSet hashSet2222 = new HashSet();
                                    ArrayList arrayList6222 = new ArrayList();
                                    size3 = arrayList5222.size();
                                    i12 = 0;
                                    while (i12 < size3) {
                                    }
                                    return new SourcesResult(arrayList6222, list4222, skipTimes2222, null, 0L, 16, null);
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            c11869z2 = null;
                            m7903z2 = AbstractC4759u.m7903z(th);
                            c11869z3 = c11869z2;
                            str5 = str3;
                            c2646v22 = c2646v2;
                            m1988a2 = C0914m.m1988a(m7903z2);
                            if (m1988a2 == null) {
                            }
                            if (m7903z2 instanceof C0913l) {
                            }
                            String str92 = (String) m7903z2;
                            Object obj62 = C2334Ya.f8418a;
                            m4479g = C2334Ya.m4479g(str92, str4);
                            m4478f = C2334Ya.m4478f(str92);
                            C2481j5 c2481j52 = C2481j5.f8970a;
                            String m4885b2 = c2646v22.m4885b();
                            String str102 = str5 + "/";
                            c2703z32.f9657p = str5;
                            c2703z32.f9658q = list;
                            c2703z32.f9659r = c2646v22;
                            c2703z32.f9660s = m4479g;
                            c2703z32.f9661t = m4478f;
                            c2703z32.f9665x = 3;
                            obj = c2481j52.m4708e(m4885b2, str102, AbstractC10102f.f43275g ? 5000L : 12000L, c2703z32);
                            if (obj != enumC2975a) {
                            }
                            return enumC2975a;
                        }
                        str5 = str3;
                        c2646v22 = c2646v2;
                        m1988a2 = C0914m.m1988a(m7903z2);
                        if (m1988a2 == null && (m1988a2 instanceof CancellationException)) {
                            throw m1988a2;
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = "";
                        }
                        String str922 = (String) m7903z2;
                        Object obj622 = C2334Ya.f8418a;
                        m4479g = C2334Ya.m4479g(str922, str4);
                        m4478f = C2334Ya.m4478f(str922);
                        C2481j5 c2481j522 = C2481j5.f8970a;
                        String m4885b22 = c2646v22.m4885b();
                        String str1022 = str5 + "/";
                        c2703z32.f9657p = str5;
                        c2703z32.f9658q = list;
                        c2703z32.f9659r = c2646v22;
                        c2703z32.f9660s = m4479g;
                        c2703z32.f9661t = m4478f;
                        c2703z32.f9665x = 3;
                        obj = c2481j522.m4708e(m4885b22, str1022, AbstractC10102f.f43275g ? 5000L : 12000L, c2703z32);
                        if (obj != enumC2975a) {
                            str6 = str5;
                            list2 = list;
                            list3 = m4479g;
                            skipTimes = m4478f;
                            c11869z3 = c11869z3;
                            m7903z3 = (C2495k5) obj;
                            r40 = c11869z3;
                            C2646v2 c2646v232222 = c2646v22;
                            SkipTimes skipTimes22222 = skipTimes;
                            List list42222 = list3;
                            m1988a3 = C0914m.m1988a(m7903z3);
                            if (m1988a3 == null) {
                            }
                            if (m7903z3 instanceof C0913l) {
                            }
                            c2495k5 = (C2495k5) m7903z3;
                            ArrayList arrayList52222 = new ArrayList();
                            if (c2495k5 != null) {
                            }
                            int i152222 = 0;
                            while (r0.hasNext()) {
                            }
                            HashSet hashSet22222 = new HashSet();
                            ArrayList arrayList62222 = new ArrayList();
                            size3 = arrayList52222.size();
                            i12 = 0;
                            while (i12 < size3) {
                            }
                            return new SourcesResult(arrayList62222, list42222, skipTimes22222, null, 0L, 16, null);
                        }
                        return enumC2975a;
                    }
                    int i17 = c2703z32.f9662u;
                    String str11 = (String) c2703z32.f9658q;
                    String str12 = c2703z32.f9657p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        str2 = str11;
                        c11869z = null;
                        i13 = i17;
                        str7 = str12;
                    } catch (Throwable th8) {
                        th = th8;
                        str2 = str11;
                        c11869z = null;
                        i13 = i17;
                        str7 = str12;
                        m7903z = AbstractC4759u.m7903z(th);
                        c11869z2 = c11869z;
                        str3 = str2;
                        str4 = str7;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        C11869z c11869z42 = (C11869z) m7903z;
                        if (c11869z42 == null) {
                        }
                        if (!(r0 instanceof C11849f)) {
                        }
                        if (obj2 == null) {
                        }
                        ArrayList arrayList22 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        if (!AbstractC5444k.m9023c(str4, "dub")) {
                        }
                        ArrayList arrayList32 = new ArrayList();
                        size = arrayList22.size();
                        i10 = 0;
                        while (i10 < size) {
                        }
                        HashSet hashSet3 = new HashSet();
                        ArrayList arrayList42 = new ArrayList();
                        size2 = arrayList32.size();
                        i11 = 0;
                        while (i11 < size2) {
                        }
                        m2324j1 = AbstractC1147p.m2324j1(arrayList42, new C1554K(8, new C2133K(12)));
                        if (!m2324j1.isEmpty()) {
                        }
                    }
                }
                if (obj instanceof C11869z) {
                    m7903z = c11869z;
                    c11869z2 = c11869z;
                } else {
                    m7903z = (C11869z) obj;
                    c11869z2 = c11869z;
                }
                str3 = str2;
                str4 = str7;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = c11869z2;
                }
                C11869z c11869z422 = (C11869z) m7903z;
                AbstractC11857n abstractC11857n = c11869z422 == null ? (AbstractC11857n) c11869z422.get("servers") : c11869z2;
                obj2 = !(abstractC11857n instanceof C11849f) ? (C11849f) abstractC11857n : c11869z2;
                if (obj2 == null) {
                    obj2 = C1157z.f3959m;
                }
                ArrayList arrayList222 = new ArrayList();
                for (AbstractC11857n abstractC11857n2 : (Iterable) obj2) {
                    C11869z c11869z5 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : c11869z2;
                    if (c11869z5 != null) {
                        arrayList222.add(c11869z5);
                    }
                }
                Set m2244W = !AbstractC5444k.m9023c(str4, "dub") ? AbstractC1130L.m2244W("dub", "s-dub") : AbstractC1130L.m2244W("sub", "s-sub");
                ArrayList arrayList322 = new ArrayList();
                size = arrayList222.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj7 = arrayList222.get(i10);
                    i10++;
                    C11869z c11869z6 = (C11869z) obj7;
                    String m4534V2 = m4534V("dataType", c11869z6);
                    if (m4534V2 != null) {
                        arrayList = arrayList222;
                        String lowerCase = m4534V2.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        if (m2244W.contains(lowerCase) && (m4534V = m4534V("dataLink", c11869z6)) != null) {
                            if (AbstractC5444k.m9023c(str4, "dub") && !AbstractC8939a.m14907a("[?&]a=").m12322a(m4534V)) {
                                m4534V = m4534V.concat(AbstractC7049p.m12341P0(m4534V, '?') ? "&a=1" : "?a=1");
                            }
                            set = m2244W;
                            String m4534V3 = m4534V("serverName", c11869z6);
                            if (m4534V3 == null) {
                                m4534V3 = "ReAnime";
                            }
                            obj3 = new C2646v2(m4534V, m4534V3);
                        } else {
                            obj3 = c11869z2;
                            set = m2244W;
                        }
                    } else {
                        set = m2244W;
                        arrayList = arrayList222;
                        obj3 = c11869z2;
                    }
                    if (obj3 != null) {
                        arrayList322.add(obj3);
                    }
                    arrayList222 = arrayList;
                    m2244W = set;
                }
                HashSet hashSet32 = new HashSet();
                ArrayList arrayList422 = new ArrayList();
                size2 = arrayList322.size();
                i11 = 0;
                while (i11 < size2) {
                    Object obj8 = arrayList322.get(i11);
                    i11++;
                    if (hashSet32.add(((C2646v2) obj8).m4885b())) {
                        arrayList422.add(obj8);
                    }
                }
                m2324j1 = AbstractC1147p.m2324j1(arrayList422, new C1554K(8, new C2133K(12)));
                if (!m2324j1.isEmpty()) {
                    String upperCase = str4.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    throw new IllegalStateException(("ReAnime episode " + i13 + " has no " + upperCase + " servers").toString());
                }
                C2646v2 c2646v25 = (C2646v2) AbstractC1147p.m2299K0(m2324j1);
                try {
                    String m4885b3 = c2646v25.m4885b();
                    java.util.Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("Referer", str3 + "/"));
                    c2703z32.f9657p = str4;
                    c2703z32.f9658q = str3;
                    c2703z32.f9659r = m2324j1;
                    c2703z32.f9660s = c2646v25;
                    c2703z32.f9665x = 2;
                    obj = m4553F(c2703z32, m4885b3, m2225d0);
                } catch (Throwable th9) {
                    th = th9;
                    list = m2324j1;
                    c2646v2 = c2646v25;
                    m7903z2 = AbstractC4759u.m7903z(th);
                    c11869z3 = c11869z2;
                    str5 = str3;
                    c2646v22 = c2646v2;
                    m1988a2 = C0914m.m1988a(m7903z2);
                    if (m1988a2 == null) {
                    }
                    if (m7903z2 instanceof C0913l) {
                    }
                    String str9222 = (String) m7903z2;
                    Object obj6222 = C2334Ya.f8418a;
                    m4479g = C2334Ya.m4479g(str9222, str4);
                    m4478f = C2334Ya.m4478f(str9222);
                    C2481j5 c2481j5222 = C2481j5.f8970a;
                    String m4885b222 = c2646v22.m4885b();
                    String str10222 = str5 + "/";
                    c2703z32.f9657p = str5;
                    c2703z32.f9658q = list;
                    c2703z32.f9659r = c2646v22;
                    c2703z32.f9660s = m4479g;
                    c2703z32.f9661t = m4478f;
                    c2703z32.f9665x = 3;
                    obj = c2481j5222.m4708e(m4885b222, str10222, AbstractC10102f.f43275g ? 5000L : 12000L, c2703z32);
                    if (obj != enumC2975a) {
                    }
                    return enumC2975a;
                }
                if (obj != enumC2975a) {
                    list = m2324j1;
                    c2646v2 = c2646v25;
                    c11869z2 = c11869z2;
                    m7903z2 = (String) obj;
                    c11869z3 = c11869z2;
                    str5 = str3;
                    c2646v22 = c2646v2;
                    m1988a2 = C0914m.m1988a(m7903z2);
                    if (m1988a2 == null) {
                    }
                    if (m7903z2 instanceof C0913l) {
                    }
                    String str92222 = (String) m7903z2;
                    Object obj62222 = C2334Ya.f8418a;
                    m4479g = C2334Ya.m4479g(str92222, str4);
                    m4478f = C2334Ya.m4478f(str92222);
                    C2481j5 c2481j52222 = C2481j5.f8970a;
                    String m4885b2222 = c2646v22.m4885b();
                    String str102222 = str5 + "/";
                    c2703z32.f9657p = str5;
                    c2703z32.f9658q = list;
                    c2703z32.f9659r = c2646v22;
                    c2703z32.f9660s = m4479g;
                    c2703z32.f9661t = m4478f;
                    c2703z32.f9665x = 3;
                    obj = c2481j52222.m4708e(m4885b2222, str102222, AbstractC10102f.f43275g ? 5000L : 12000L, c2703z32);
                    if (obj != enumC2975a) {
                    }
                }
                return enumC2975a;
            }
        }
        c2703z3 = new C2703z3(this, abstractC3097c);
        C2703z3 c2703z322 = c2703z3;
        obj = c2703z322.f9663v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2703z322.f9665x;
        if (i9 != 0) {
        }
        if (obj instanceof C11869z) {
        }
        str3 = str2;
        str4 = str7;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
        if (m7903z instanceof C0913l) {
        }
        C11869z c11869z4222 = (C11869z) m7903z;
        if (c11869z4222 == null) {
        }
        if (!(abstractC11857n instanceof C11849f)) {
        }
        if (obj2 == null) {
        }
        ArrayList arrayList2222 = new ArrayList();
        while (r0.hasNext()) {
        }
        if (!AbstractC5444k.m9023c(str4, "dub")) {
        }
        ArrayList arrayList3222 = new ArrayList();
        size = arrayList2222.size();
        i10 = 0;
        while (i10 < size) {
        }
        HashSet hashSet322 = new HashSet();
        ArrayList arrayList4222 = new ArrayList();
        size2 = arrayList3222.size();
        i11 = 0;
        while (i11 < size2) {
        }
        m2324j1 = AbstractC1147p.m2324j1(arrayList4222, new C1554K(8, new C2133K(12)));
        if (!m2324j1.isEmpty()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:11:0x0031, B:12:0x00a2, B:14:0x00a6), top: B:10:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r21v0, types: [K4.c4] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x009a -> B:12:0x00a2). Please report as a decompilation issue!!! */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4560R(Media media, AbstractC3097c abstractC3097c) {
        C1997A3 c1997a3;
        int i8;
        ArrayList arrayList;
        String str;
        Iterator it;
        C1997A3 c1997a32;
        Media media2;
        Object m7903z;
        Iterator it2;
        Media media3;
        Object obj;
        Double d8;
        Object obj2;
        String str2;
        Double d9;
        Object obj3;
        if (abstractC3097c instanceof C1997A3) {
            c1997a3 = (C1997A3) abstractC3097c;
            int i9 = c1997a3.f7218v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1997a3.f7218v = i9 - Integer.MIN_VALUE;
                Object obj4 = c1997a3.f7216t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1997a3.f7218v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj4);
                    List m4535W = m4535W(media);
                    arrayList = new ArrayList();
                    str = "https://reanime.to";
                    it = m4535W.iterator();
                    c1997a32 = c1997a3;
                    media2 = media;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Iterator it3 = c1997a3.f7215s;
                    Collection collection = c1997a3.f7214r;
                    String str3 = c1997a3.f7213q;
                    Media media4 = c1997a3.f7212p;
                    try {
                        AbstractC4759u.m7881Y(obj4);
                        collection = collection;
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    m7903z = !(obj4 instanceof C11869z) ? (C11869z) obj4 : null;
                    Iterator it4 = it3;
                    c1997a32 = c1997a3;
                    media2 = media4;
                    str = str3;
                    arrayList = collection;
                    it = it4;
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a == null && (m1988a instanceof CancellationException)) {
                        throw m1988a;
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C11869z c11869z = (C11869z) m7903z;
                    AbstractC11857n abstractC11857n = c11869z == null ? (AbstractC11857n) c11869z.get("results") : null;
                    Iterable<AbstractC11857n> iterable = !(abstractC11857n instanceof C11849f) ? (C11849f) abstractC11857n : null;
                    if (iterable == null) {
                        iterable = C1157z.f3959m;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (AbstractC11857n abstractC11857n2 : iterable) {
                        C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                        if (c11869z2 != null) {
                            arrayList2.add(c11869z2);
                        }
                    }
                    AbstractC1154w.m2361v0(arrayList, arrayList2);
                    if (it.hasNext()) {
                        try {
                        } catch (Throwable th2) {
                            String str4 = str;
                            media4 = media2;
                            c1997a3 = c1997a32;
                            it3 = it;
                            collection = arrayList;
                            str3 = str4;
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                        String str5 = str + "/api/v1/search?q=" + m4525A((String) it.next()) + "&limit=20&offset=0";
                        c1997a32.f7212p = media2;
                        c1997a32.f7213q = str;
                        c1997a32.f7214r = arrayList;
                        c1997a32.f7215s = it;
                        c1997a32.f7218v = 1;
                        obj4 = m4551D(str5, C1119A.f3913m, c1997a32);
                        if (obj4 == enumC2975a) {
                            return enumC2975a;
                        }
                        String str6 = str;
                        media4 = media2;
                        c1997a3 = c1997a32;
                        it3 = it;
                        collection = arrayList;
                        str3 = str6;
                        if (!(obj4 instanceof C11869z)) {
                        }
                        Iterator it42 = it3;
                        c1997a32 = c1997a3;
                        media2 = media4;
                        str = str3;
                        arrayList = collection;
                        it = it42;
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        C11869z c11869z3 = (C11869z) m7903z;
                        if (c11869z3 == null) {
                        }
                        if (!(abstractC11857n instanceof C11849f)) {
                        }
                        if (iterable == null) {
                        }
                        ArrayList arrayList22 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        AbstractC1154w.m2361v0(arrayList, arrayList22);
                        if (it.hasNext()) {
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj5 : arrayList) {
                                if (hashSet.add(m4534V("anime_id", (C11869z) obj5))) {
                                    arrayList3.add(obj5);
                                }
                            }
                            Iterator it5 = arrayList3.iterator();
                            if (it5.hasNext()) {
                                Object next = it5.next();
                                if (it5.hasNext()) {
                                    String str7 = "title";
                                    Object obj6 = ((C11869z) next).get("title");
                                    C11869z c11869z4 = obj6 instanceof C11869z ? (C11869z) obj6 : null;
                                    Iterator it6 = m4535W(media2).iterator();
                                    if (it6.hasNext()) {
                                        String str8 = (String) it6.next();
                                        C7047n c7047n = AbstractC2017B9.f7277a;
                                        String m4534V = c11869z4 != null ? m4534V("english", c11869z4) : null;
                                        if (m4534V == null) {
                                            m4534V = "";
                                        }
                                        double m4176p = AbstractC2017B9.m4176p(str8, m4534V);
                                        String m4534V2 = c11869z4 != null ? m4534V("romaji", c11869z4) : null;
                                        if (m4534V2 == null) {
                                            m4534V2 = "";
                                        }
                                        double m4176p2 = AbstractC2017B9.m4176p(str8, m4534V2);
                                        String m4534V3 = c11869z4 != null ? m4534V("native", c11869z4) : null;
                                        if (m4534V3 == null) {
                                            m4534V3 = "";
                                        }
                                        it2 = it5;
                                        double max = Math.max(m4176p, Math.max(m4176p2, AbstractC2017B9.m4176p(str8, m4534V3)));
                                        while (it6.hasNext()) {
                                            String str9 = (String) it6.next();
                                            C7047n c7047n2 = AbstractC2017B9.f7277a;
                                            String m4534V4 = c11869z4 != null ? m4534V("english", c11869z4) : null;
                                            if (m4534V4 == null) {
                                                m4534V4 = "";
                                            }
                                            double m4176p3 = AbstractC2017B9.m4176p(str9, m4534V4);
                                            String m4534V5 = c11869z4 != null ? m4534V("romaji", c11869z4) : null;
                                            if (m4534V5 == null) {
                                                m4534V5 = "";
                                            }
                                            double m4176p4 = AbstractC2017B9.m4176p(str9, m4534V5);
                                            String m4534V6 = c11869z4 != null ? m4534V("native", c11869z4) : null;
                                            if (m4534V6 == null) {
                                                m4534V6 = "";
                                            }
                                            max = Math.max(max, Math.max(m4176p3, Math.max(m4176p4, AbstractC2017B9.m4176p(str9, m4534V6))));
                                            media2 = media2;
                                            next = next;
                                        }
                                        media3 = media2;
                                        obj = next;
                                        d8 = new Double(max);
                                    } else {
                                        it2 = it5;
                                        media3 = media2;
                                        obj = next;
                                        d8 = null;
                                    }
                                    double doubleValue = d8 != null ? d8.doubleValue() : 0.0d;
                                    while (true) {
                                        Object next2 = it2.next();
                                        Object obj7 = ((C11869z) next2).get(str7);
                                        C11869z c11869z5 = obj7 instanceof C11869z ? (C11869z) obj7 : null;
                                        Iterator it7 = m4535W(media3).iterator();
                                        if (it7.hasNext()) {
                                            String str10 = (String) it7.next();
                                            C7047n c7047n3 = AbstractC2017B9.f7277a;
                                            String m4534V7 = c11869z5 != null ? m4534V("english", c11869z5) : null;
                                            if (m4534V7 == null) {
                                                m4534V7 = "";
                                            }
                                            double m4176p5 = AbstractC2017B9.m4176p(str10, m4534V7);
                                            String m4534V8 = c11869z5 != null ? m4534V("romaji", c11869z5) : null;
                                            if (m4534V8 == null) {
                                                m4534V8 = "";
                                            }
                                            double m4176p6 = AbstractC2017B9.m4176p(str10, m4534V8);
                                            String m4534V9 = c11869z5 != null ? m4534V("native", c11869z5) : null;
                                            if (m4534V9 == null) {
                                                m4534V9 = "";
                                            }
                                            obj2 = next2;
                                            str2 = str7;
                                            double max2 = Math.max(m4176p5, Math.max(m4176p6, AbstractC2017B9.m4176p(str10, m4534V9)));
                                            while (it7.hasNext()) {
                                                String str11 = (String) it7.next();
                                                C7047n c7047n4 = AbstractC2017B9.f7277a;
                                                String m4534V10 = c11869z5 != null ? m4534V("english", c11869z5) : null;
                                                if (m4534V10 == null) {
                                                    m4534V10 = "";
                                                }
                                                double m4176p7 = AbstractC2017B9.m4176p(str11, m4534V10);
                                                String m4534V11 = c11869z5 != null ? m4534V("romaji", c11869z5) : null;
                                                if (m4534V11 == null) {
                                                    m4534V11 = "";
                                                }
                                                Iterator it8 = it7;
                                                double m4176p8 = AbstractC2017B9.m4176p(str11, m4534V11);
                                                String m4534V12 = c11869z5 != null ? m4534V("native", c11869z5) : null;
                                                if (m4534V12 == null) {
                                                    m4534V12 = "";
                                                }
                                                max2 = Math.max(max2, Math.max(m4176p7, Math.max(m4176p8, AbstractC2017B9.m4176p(str11, m4534V12))));
                                                it7 = it8;
                                            }
                                            d9 = new Double(max2);
                                        } else {
                                            obj2 = next2;
                                            str2 = str7;
                                            d9 = null;
                                        }
                                        double doubleValue2 = d9 != null ? d9.doubleValue() : 0.0d;
                                        if (Double.compare(doubleValue, doubleValue2) < 0) {
                                            doubleValue = doubleValue2;
                                            obj = obj2;
                                        }
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        str7 = str2;
                                    }
                                    obj3 = obj;
                                } else {
                                    media3 = media2;
                                    obj3 = next;
                                }
                            } else {
                                media3 = media2;
                                obj3 = null;
                            }
                            C11869z c11869z6 = (C11869z) obj3;
                            if (c11869z6 == null) {
                                throw new IllegalStateException("ReAnime match not found");
                            }
                            Double m4530O = m4530O("subbed", c11869z6);
                            int doubleValue3 = m4530O != null ? (int) m4530O.doubleValue() : 0;
                            Double m4530O2 = m4530O("dubbed", c11869z6);
                            C2328Y4 m4448a = C2315X4.m4448a(doubleValue3, m4530O2 != null ? (int) m4530O2.doubleValue() : 0);
                            Set m4470b = m4448a.m4470b();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj8 : m4470b) {
                                if (!f8607J.contains(new C0911j(new Integer(media3.getId()), new Integer(((Number) obj8).intValue())))) {
                                    arrayList4.add(obj8);
                                }
                            }
                            return C2328Y4.m4469a(m4448a, AbstractC1147p.m2337w1(arrayList4));
                        }
                    }
                }
            }
        }
        c1997a3 = new C1997A3(this, abstractC3097c);
        Object obj42 = c1997a3.f7216t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1997a3.f7218v;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x015e, code lost:
    
        if (r3.m4292a(r13, r0, r6, r15) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x006f, code lost:
    
        if (r15 == r1) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ab -> B:20:0x00af). Please report as a decompilation issue!!! */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4561S(String str, Media media, InterfaceC5044e interfaceC5044e, AbstractC3097c abstractC3097c) {
        C2039D3 c2039d3;
        int i8;
        String str2;
        Media media2;
        Collection arrayList;
        String str3;
        Iterator it;
        Object m7903z;
        Object next;
        C2590r2 c2590r2;
        if (abstractC3097c instanceof C2039D3) {
            c2039d3 = (C2039D3) abstractC3097c;
            int i9 = c2039d3.f7392w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2039d3.f7392w = i9 - Integer.MIN_VALUE;
                Object obj = c2039d3.f7390u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2039d3.f7392w;
                C2152L4 c2152l4 = this.f8627k;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    int id = media.getId();
                    c2039d3.f7385p = str;
                    c2039d3.f7386q = media;
                    c2039d3.f7387r = interfaceC5044e;
                    c2039d3.f7392w = 1;
                    obj = c2152l4.m4294c(id, c2039d3, str);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c2590r2 = (C2590r2) c2039d3.f7385p;
                            AbstractC4759u.m7881Y(obj);
                            return c2590r2.m4829a();
                        }
                        it = c2039d3.f7389t;
                        arrayList = c2039d3.f7388s;
                        interfaceC5044e = c2039d3.f7387r;
                        media2 = c2039d3.f7386q;
                        str3 = (String) c2039d3.f7385p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        m7903z = (List) obj;
                        Throwable m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null && (m1988a instanceof CancellationException)) {
                            throw m1988a;
                        }
                        C1157z c1157z = C1157z.f3959m;
                        if (m7903z instanceof C0913l) {
                            m7903z = c1157z;
                        }
                        AbstractC1154w.m2361v0(arrayList, (Iterable) m7903z);
                        if (it.hasNext()) {
                            String str4 = (String) it.next();
                            c2039d3.f7385p = str3;
                            c2039d3.f7386q = media2;
                            c2039d3.f7387r = interfaceC5044e;
                            c2039d3.f7388s = arrayList;
                            c2039d3.f7389t = it;
                            c2039d3.f7392w = 2;
                            obj = interfaceC5044e.mo3i(str4, c2039d3);
                            if (obj == enumC2975a) {
                            }
                            m7903z = (List) obj;
                            Throwable m1988a2 = C0914m.m1988a(m7903z);
                            if (m1988a2 == null) {
                            }
                            C1157z c1157z2 = C1157z.f3959m;
                            if (m7903z instanceof C0913l) {
                            }
                            AbstractC1154w.m2361v0(arrayList, (Iterable) m7903z);
                            if (it.hasNext()) {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : (List) arrayList) {
                                    if (hashSet.add(((C2590r2) obj2).m4829a())) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                Iterator it2 = arrayList2.iterator();
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (it2.hasNext()) {
                                        double m4548y = m4548y(media2, (C2590r2) next);
                                        do {
                                            Object next2 = it2.next();
                                            double m4548y2 = m4548y(media2, (C2590r2) next2);
                                            if (Double.compare(m4548y, m4548y2) < 0) {
                                                next = next2;
                                                m4548y = m4548y2;
                                            }
                                        } while (it2.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                c2590r2 = (C2590r2) next;
                                if (c2590r2 == null) {
                                    C12263z1 c12263z1 = C12263z1.f51811a;
                                    throw new IllegalStateException((C12263z1.m19477e(str3) + " match not found").toString());
                                }
                                if (m4548y(media2, c2590r2) < 0.28d) {
                                    C12263z1 c12263z12 = C12263z1.f51811a;
                                    throw new IllegalStateException((C12263z1.m19477e(str3) + " title match was too weak").toString());
                                }
                                int id2 = media2.getId();
                                String m4829a = c2590r2.m4829a();
                                c2039d3.f7385p = c2590r2;
                                c2039d3.f7386q = null;
                                c2039d3.f7387r = null;
                                c2039d3.f7388s = null;
                                c2039d3.f7389t = null;
                                c2039d3.f7392w = 3;
                            }
                        }
                        return enumC2975a;
                    }
                    interfaceC5044e = c2039d3.f7387r;
                    media = c2039d3.f7386q;
                    str = (String) c2039d3.f7385p;
                    AbstractC4759u.m7881Y(obj);
                }
                str2 = (String) obj;
                if (str2 == null) {
                    return str2;
                }
                List m4535W = m4535W(media);
                media2 = media;
                arrayList = new ArrayList();
                str3 = str;
                it = m4535W.iterator();
                if (it.hasNext()) {
                }
                return enumC2975a;
            }
        }
        c2039d3 = new C2039D3(this, abstractC3097c);
        Object obj3 = c2039d3.f7390u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2039d3.f7392w;
        C2152L4 c2152l42 = this.f8627k;
        if (i8 != 0) {
        }
        str2 = (String) obj3;
        if (str2 == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:157|(1:158)|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|(8:175|131|132|(1:134)(1:206)|(1:136)(1:205)|137|138|(7:143|(1:145)|146|(1:204)(3:150|(1:152)(1:203)|153)|154|155|(2:193|(3:196|197|(7:199|95|96|(1:98)(1:121)|99|100|(16:105|(1:107)|108|(1:110)(1:119)|(3:112|113|(6:115|51|52|53|54|(3:59|(1:61)|62)(1:58)))|64|(1:66)|(1:71)|72|73|74|(1:76)|77|78|79|(6:81|19|20|21|22|(6:27|(1:29)|30|(4:32|(1:34)|35|(2:37|(2:40|12)))|13|14)(1:26)))(1:104)))(8:195|73|74|(0)|77|78|79|(0)))(0))(1:142))) */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0362, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x035c, code lost:
    
        r15 = r14;
        r14 = r10;
        r10 = r15;
        r15 = r8;
        r8 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0367, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0364, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0369, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x036b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x036c, code lost:
    
        r12 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x04ac, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() == false) goto L232;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0448 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0346 A[Catch: all -> 0x0349, TryCatch #8 {all -> 0x0349, blocks: (B:132:0x0342, B:134:0x0346, B:136:0x034e), top: B:131:0x0342 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x034e A[Catch: all -> 0x0349, TRY_LEAVE, TryCatch #8 {all -> 0x0349, blocks: (B:132:0x0342, B:134:0x0346, B:136:0x034e), top: B:131:0x0342 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x025e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0410 A[Catch: all -> 0x0413, TRY_LEAVE, TryCatch #16 {all -> 0x0413, blocks: (B:96:0x040c, B:98:0x0410), top: B:95:0x040c }] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:175:0x033d -> B:131:0x0342). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x0373 -> B:137:0x0356). Please report as a decompilation issue!!! */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4562X(Media media, String str, int i8, AbstractC3097c abstractC3097c) {
        C2053E3 c2053e3;
        String str2;
        String m509j;
        List arrayList;
        List arrayList2;
        String str3;
        int i9;
        int i10;
        Object m4553F;
        Object obj;
        C2382c4 c2382c4;
        int i11;
        Object m7903z;
        String str4;
        String str5;
        String str6;
        List list;
        List list2;
        String str7;
        Throwable m1988a;
        String str8;
        Iterable iterable;
        Iterator it;
        int size;
        String str9;
        int i12;
        String str10;
        String str11;
        List list3;
        Serializable m4575v;
        String str12;
        Object obj2;
        List list4;
        int i13;
        int i14;
        boolean z8;
        C11869z c11869z;
        String str13;
        int i15;
        int i16;
        String str14;
        Iterator it2;
        List list5;
        List list6;
        String str15;
        Iterator it3;
        Throwable th;
        Object m7903z2;
        String str16;
        List list7;
        List list8;
        String str17;
        List list9;
        String str18;
        List list10;
        Object m4551D;
        Throwable m1988a2;
        String str19;
        int i17;
        Object m7903z3;
        String str20;
        Throwable m1988a3;
        C11869z c11869z2;
        String m4534V;
        List list11;
        String str21;
        Object m7903z4;
        String str22;
        C5456w c5456w;
        List list12;
        List list13;
        String str23;
        String str24;
        String m4534V2;
        Throwable m1988a4;
        Object m7903z5;
        Object obj3;
        List list14;
        Throwable m1988a5;
        C2618t2 c2618t2;
        C5456w c5456w2;
        if (abstractC3097c instanceof C2053E3) {
            c2053e3 = (C2053E3) abstractC3097c;
            int i18 = c2053e3.f7459A;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                c2053e3.f7459A = i18 - Integer.MIN_VALUE;
                Object obj4 = c2053e3.f7469y;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                String str25 = "sub";
                String str26 = "Referer";
                switch (c2053e3.f7459A) {
                    case 0:
                        AbstractC4759u.m7881Y(obj4);
                        Integer idMal = media.getIdMal();
                        if (idMal == null) {
                            throw new IllegalStateException("2Dhive needs a MyAnimeList id");
                        }
                        int intValue = idMal.intValue();
                        str2 = "https://2dhive.com";
                        m509j = AbstractC0203L.m509j(intValue, i8, "https://2dhive.com/episode?anime=", "&ep_num=");
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        str3 = str;
                        try {
                            c2053e3.f7460p = str3;
                            c2053e3.f7461q = "https://2dhive.com";
                            c2053e3.f7462r = m509j;
                            c2053e3.f7463s = arrayList;
                            c2053e3.f7464t = arrayList2;
                            c2053e3.f7465u = this;
                            c2053e3.f7467w = i8;
                            c2053e3.f7468x = intValue;
                            c2053e3.f7459A = 1;
                            m4553F = m4553F(c2053e3, m509j, C1119A.f3913m);
                        } catch (Throwable th2) {
                            th = th2;
                            i9 = intValue;
                            i10 = i8;
                            List list15 = arrayList2;
                            m7903z = AbstractC4759u.m7903z(th);
                            str4 = str3;
                            str5 = str2;
                            str6 = m509j;
                            list = arrayList;
                            list2 = list15;
                            str7 = "hls";
                            m1988a = C0914m.m1988a(m7903z);
                            str8 = "&ep_num=";
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            C11869z c11869z3 = (C11869z) m7903z;
                            if (c11869z3 != null) {
                            }
                            if (r6 instanceof C11849f) {
                            }
                            if (iterable == null) {
                            }
                            ArrayList arrayList3 = new ArrayList();
                            it = iterable.iterator();
                            while (it.hasNext()) {
                            }
                            ArrayList arrayList4 = new ArrayList();
                            size = arrayList3.size();
                            str9 = "dub";
                            i12 = 0;
                            while (i12 < size) {
                            }
                            str10 = str25;
                            str11 = str26;
                            list3 = list;
                            boolean isEmpty = list.isEmpty();
                            c2053e3.f7460p = str4;
                            c2053e3.f7461q = str5;
                            c2053e3.f7462r = str6;
                            c2053e3.f7463s = list;
                            c2053e3.f7464t = list2;
                            c2053e3.f7465u = arrayList4;
                            c2053e3.f7466v = list3;
                            c2053e3.f7467w = i10;
                            c2053e3.f7468x = i9;
                            c2053e3.f7459A = 2;
                            m4575v = m4575v(arrayList3, str6, isEmpty, c2053e3);
                            if (m4575v != enumC2975a) {
                            }
                            return enumC2975a;
                        }
                        if (m4553F != enumC2975a) {
                            obj = m4553F;
                            c2382c4 = this;
                            i11 = intValue;
                            i10 = i8;
                            try {
                                List list16 = arrayList2;
                                m7903z = c2382c4.m4550B((String) obj);
                                str4 = str3;
                                str5 = str2;
                                str6 = m509j;
                                list = arrayList;
                                list2 = list16;
                                i9 = i11;
                            } catch (Throwable th3) {
                                th = th3;
                                i9 = i11;
                                List list152 = arrayList2;
                                m7903z = AbstractC4759u.m7903z(th);
                                str4 = str3;
                                str5 = str2;
                                str6 = m509j;
                                list = arrayList;
                                list2 = list152;
                                str7 = "hls";
                                m1988a = C0914m.m1988a(m7903z);
                                str8 = "&ep_num=";
                                if (m1988a == null) {
                                }
                                if (m7903z instanceof C0913l) {
                                }
                                C11869z c11869z32 = (C11869z) m7903z;
                                if (c11869z32 != null) {
                                }
                                if (r6 instanceof C11849f) {
                                }
                                if (iterable == null) {
                                }
                                ArrayList arrayList32 = new ArrayList();
                                it = iterable.iterator();
                                while (it.hasNext()) {
                                }
                                ArrayList arrayList42 = new ArrayList();
                                size = arrayList32.size();
                                str9 = "dub";
                                i12 = 0;
                                while (i12 < size) {
                                }
                                str10 = str25;
                                str11 = str26;
                                list3 = list;
                                boolean isEmpty2 = list.isEmpty();
                                c2053e3.f7460p = str4;
                                c2053e3.f7461q = str5;
                                c2053e3.f7462r = str6;
                                c2053e3.f7463s = list;
                                c2053e3.f7464t = list2;
                                c2053e3.f7465u = arrayList42;
                                c2053e3.f7466v = list3;
                                c2053e3.f7467w = i10;
                                c2053e3.f7468x = i9;
                                c2053e3.f7459A = 2;
                                m4575v = m4575v(arrayList32, str6, isEmpty2, c2053e3);
                                if (m4575v != enumC2975a) {
                                }
                                return enumC2975a;
                            }
                            str7 = "hls";
                            m1988a = C0914m.m1988a(m7903z);
                            str8 = "&ep_num=";
                            if (m1988a == null && (m1988a instanceof CancellationException)) {
                                throw m1988a;
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            C11869z c11869z322 = (C11869z) m7903z;
                            AbstractC11857n abstractC11857n = c11869z322 != null ? (AbstractC11857n) c11869z322.get("servers") : null;
                            iterable = abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null;
                            if (iterable == null) {
                                iterable = C1157z.f3959m;
                            }
                            ArrayList arrayList322 = new ArrayList();
                            it = iterable.iterator();
                            while (it.hasNext()) {
                                AbstractC11857n abstractC11857n2 = (AbstractC11857n) it.next();
                                Iterator it4 = it;
                                C11869z c11869z4 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                                if (c11869z4 != null) {
                                    AbstractC11857n abstractC11857n3 = (AbstractC11857n) c11869z4.get("dub");
                                    C11869z c11869z5 = c11869z4;
                                    if (abstractC11857n3 != null) {
                                        AbstractC11841E abstractC11841E = abstractC11857n3 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n3 : null;
                                        Boolean m19047d = abstractC11841E != null ? AbstractC11858o.m19047d(abstractC11841E) : null;
                                        if (m19047d != null) {
                                            z8 = m19047d.booleanValue();
                                            if (z8 == AbstractC5444k.m9023c(str4, "dub")) {
                                                c11869z = c11869z5;
                                                if (c11869z == null) {
                                                    arrayList322.add(c11869z);
                                                }
                                                it = it4;
                                            }
                                        }
                                    }
                                    z8 = false;
                                    if (z8 == AbstractC5444k.m9023c(str4, "dub")) {
                                    }
                                }
                                c11869z = null;
                                if (c11869z == null) {
                                }
                                it = it4;
                            }
                            ArrayList arrayList422 = new ArrayList();
                            size = arrayList322.size();
                            str9 = "dub";
                            i12 = 0;
                            while (i12 < size) {
                                Object obj5 = arrayList322.get(i12);
                                int i19 = i12 + 1;
                                int i20 = size;
                                C11869z c11869z6 = (C11869z) obj5;
                                String str27 = str25;
                                String str28 = str26;
                                String m4534V3 = AbstractC7056w.m12384B0(m4534V("server_name", c11869z6), "HAdfree", true) ? m4534V("slug", c11869z6) : null;
                                if (m4534V3 != null) {
                                    arrayList422.add(m4534V3);
                                }
                                size = i20;
                                i12 = i19;
                                str25 = str27;
                                str26 = str28;
                            }
                            str10 = str25;
                            str11 = str26;
                            list3 = list;
                            boolean isEmpty22 = list.isEmpty();
                            c2053e3.f7460p = str4;
                            c2053e3.f7461q = str5;
                            c2053e3.f7462r = str6;
                            c2053e3.f7463s = list;
                            c2053e3.f7464t = list2;
                            c2053e3.f7465u = arrayList422;
                            c2053e3.f7466v = list3;
                            c2053e3.f7467w = i10;
                            c2053e3.f7468x = i9;
                            c2053e3.f7459A = 2;
                            m4575v = m4575v(arrayList322, str6, isEmpty22, c2053e3);
                            if (m4575v != enumC2975a) {
                                int i21 = i9;
                                str12 = str4;
                                obj2 = m4575v;
                                list4 = arrayList422;
                                i13 = i10;
                                i14 = i21;
                                AbstractC1154w.m2361v0(list3, (Iterable) obj2);
                                Iterator it5 = AbstractC1147p.m2326l1(list4, 3).iterator();
                                str13 = str12;
                                i15 = i14;
                                i16 = i13;
                                str14 = str5;
                                it2 = it5;
                                if (!it2.hasNext()) {
                                    try {
                                    } catch (Throwable th4) {
                                        th = th4;
                                        str26 = str11;
                                        break;
                                    }
                                    String str29 = str14 + "/api/hadfree?slug=" + m4525A((String) it2.next());
                                    str26 = str11;
                                    java.util.Map m2225d0 = AbstractC1125G.m2225d0(new C0911j(str26, str6));
                                    c2053e3.f7460p = str13;
                                    c2053e3.f7461q = str14;
                                    c2053e3.f7462r = str6;
                                    c2053e3.f7463s = list;
                                    c2053e3.f7464t = list2;
                                    c2053e3.f7465u = it2;
                                    c2053e3.f7466v = null;
                                    c2053e3.f7467w = i16;
                                    c2053e3.f7468x = i15;
                                    c2053e3.f7459A = 3;
                                    m4551D = m4551D(str29, m2225d0, c2053e3);
                                    if (m4551D != enumC2975a) {
                                        String str30 = str6;
                                        list6 = list;
                                        str15 = str30;
                                        list5 = list2;
                                        it3 = it2;
                                        try {
                                        } catch (Throwable th5) {
                                            th = th5;
                                            m7903z2 = AbstractC4759u.m7903z(th);
                                            List list17 = list6;
                                            str6 = str15;
                                            list = list17;
                                            it2 = it3;
                                            list2 = list5;
                                            m1988a2 = C0914m.m1988a(m7903z2);
                                            if (m1988a2 == null) {
                                            }
                                            if (m7903z2 instanceof C0913l) {
                                            }
                                            str19 = (String) m7903z2;
                                            if (str19 != null) {
                                            }
                                            i17 = i15;
                                            i15 = i17;
                                            str11 = str26;
                                            if (!it2.hasNext()) {
                                            }
                                            return enumC2975a;
                                        }
                                        C11869z c11869z7 = !(m4551D instanceof C11869z) ? (C11869z) m4551D : null;
                                        m7903z2 = c11869z7 == null ? m4534V("streamUrl", c11869z7) : null;
                                        List list172 = list6;
                                        str6 = str15;
                                        list = list172;
                                        it2 = it3;
                                        list2 = list5;
                                        m1988a2 = C0914m.m1988a(m7903z2);
                                        if (m1988a2 == null && (m1988a2 instanceof CancellationException)) {
                                            throw m1988a2;
                                        }
                                        if (m7903z2 instanceof C0913l) {
                                            m7903z2 = null;
                                        }
                                        str19 = (String) m7903z2;
                                        if (str19 != null || AbstractC7049p.m12354c1(str19)) {
                                            i17 = i15;
                                        } else {
                                            i17 = i15;
                                            list.add(m4533U(str19, AbstractC7049p.m12340O0(str19, ".m3u8", true) ? str7 : "video", "2Dhive HAdfree", str6, list.isEmpty()));
                                        }
                                        i15 = i17;
                                        str11 = str26;
                                        if (!it2.hasNext()) {
                                            str16 = str10;
                                            str26 = str11;
                                            if (AbstractC5444k.m9023c(str13, str16)) {
                                                try {
                                                    String str31 = str14 + "/api/hianime?mal_id=" + i15 + str8 + i16;
                                                    java.util.Map m2225d02 = AbstractC1125G.m2225d0(new C0911j(str26, str6));
                                                    c2053e3.f7460p = str13;
                                                    c2053e3.f7461q = str6;
                                                    c2053e3.f7462r = list;
                                                    c2053e3.f7463s = list2;
                                                    c2053e3.f7464t = null;
                                                    c2053e3.f7465u = null;
                                                    c2053e3.f7466v = null;
                                                    c2053e3.f7467w = i16;
                                                    c2053e3.f7468x = i15;
                                                    c2053e3.f7459A = 4;
                                                    obj4 = m4551D(str31, m2225d02, c2053e3);
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    list7 = list2;
                                                    list8 = list;
                                                    str17 = str6;
                                                    m7903z3 = AbstractC4759u.m7903z(th);
                                                    String str32 = str13;
                                                    list9 = list7;
                                                    list10 = list8;
                                                    str18 = str32;
                                                    str20 = str17;
                                                    m1988a3 = C0914m.m1988a(m7903z3);
                                                    if (m1988a3 == null) {
                                                    }
                                                    if (m7903z3 instanceof C0913l) {
                                                    }
                                                    c11869z2 = (C11869z) m7903z3;
                                                    if (c11869z2 != null) {
                                                    }
                                                    if (m4534V != null) {
                                                    }
                                                    str24 = null;
                                                    if (str24 != null) {
                                                    }
                                                    if (str24 != null) {
                                                    }
                                                    str6 = str20;
                                                    str22 = str9;
                                                    if (AbstractC5444k.m9023c(str18, str22)) {
                                                    }
                                                    StringBuilder m517r = AbstractC0203L.m517r(i15, i16, "https://megaplay.buzz/stream/mal/", "/", "/");
                                                    m517r.append(str16);
                                                    String sb = m517r.toString();
                                                    c5456w = new C5456w();
                                                    try {
                                                        C2604s2 c2604s2 = new C2604s2(sb, str6, null);
                                                        c2053e3.f7460p = str18;
                                                        c2053e3.f7461q = str6;
                                                        c2053e3.f7462r = list10;
                                                        c2053e3.f7463s = list9;
                                                        c2053e3.f7464t = c5456w;
                                                        c2053e3.f7465u = null;
                                                        c2053e3.f7466v = null;
                                                        c2053e3.f7459A = 6;
                                                        obj4 = m4557M(c2604s2, c2053e3);
                                                        if (obj4 != enumC2975a) {
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        list12 = list10;
                                                        list13 = list9;
                                                        str23 = str6;
                                                        m7903z5 = AbstractC4759u.m7903z(th);
                                                        obj3 = m7903z5;
                                                        C2053E3 c2053e32 = c2053e3;
                                                        list14 = list12;
                                                        m1988a5 = C0914m.m1988a(obj3);
                                                        if (m1988a5 == null) {
                                                        }
                                                        if (obj3 instanceof C0913l) {
                                                        }
                                                        c2618t2 = (C2618t2) obj3;
                                                        if (c2618t2 != null) {
                                                        }
                                                        return new SourcesResult(list14, list13, null, null, c5456w.f22112m);
                                                    }
                                                    return enumC2975a;
                                                }
                                                if (obj4 != enumC2975a) {
                                                    list7 = list2;
                                                    list8 = list;
                                                    str17 = str6;
                                                    try {
                                                        m7903z3 = !(obj4 instanceof C11869z) ? (C11869z) obj4 : null;
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        m7903z3 = AbstractC4759u.m7903z(th);
                                                        String str322 = str13;
                                                        list9 = list7;
                                                        list10 = list8;
                                                        str18 = str322;
                                                        str20 = str17;
                                                        m1988a3 = C0914m.m1988a(m7903z3);
                                                        if (m1988a3 == null) {
                                                        }
                                                        if (m7903z3 instanceof C0913l) {
                                                        }
                                                        c11869z2 = (C11869z) m7903z3;
                                                        if (c11869z2 != null) {
                                                        }
                                                        if (m4534V != null) {
                                                        }
                                                        str24 = null;
                                                        if (str24 != null) {
                                                        }
                                                        if (str24 != null) {
                                                        }
                                                        str6 = str20;
                                                        str22 = str9;
                                                        if (AbstractC5444k.m9023c(str18, str22)) {
                                                        }
                                                        StringBuilder m517r2 = AbstractC0203L.m517r(i15, i16, "https://megaplay.buzz/stream/mal/", "/", "/");
                                                        m517r2.append(str16);
                                                        String sb2 = m517r2.toString();
                                                        c5456w = new C5456w();
                                                        C2604s2 c2604s22 = new C2604s2(sb2, str6, null);
                                                        c2053e3.f7460p = str18;
                                                        c2053e3.f7461q = str6;
                                                        c2053e3.f7462r = list10;
                                                        c2053e3.f7463s = list9;
                                                        c2053e3.f7464t = c5456w;
                                                        c2053e3.f7465u = null;
                                                        c2053e3.f7466v = null;
                                                        c2053e3.f7459A = 6;
                                                        obj4 = m4557M(c2604s22, c2053e3);
                                                        if (obj4 != enumC2975a) {
                                                        }
                                                        return enumC2975a;
                                                    }
                                                    String str3222 = str13;
                                                    list9 = list7;
                                                    list10 = list8;
                                                    str18 = str3222;
                                                    str20 = str17;
                                                    m1988a3 = C0914m.m1988a(m7903z3);
                                                    if (m1988a3 == null && (m1988a3 instanceof CancellationException)) {
                                                        throw m1988a3;
                                                    }
                                                    if (m7903z3 instanceof C0913l) {
                                                        m7903z3 = null;
                                                    }
                                                    c11869z2 = (C11869z) m7903z3;
                                                    m4534V = c11869z2 != null ? m4534V("m3u8", c11869z2) : null;
                                                    if (m4534V != null) {
                                                        try {
                                                            java.util.Map m2225d03 = AbstractC1125G.m2225d0(new C0911j(str26, str20));
                                                            c2053e3.f7460p = str18;
                                                            c2053e3.f7461q = str20;
                                                            c2053e3.f7462r = list10;
                                                            c2053e3.f7463s = list9;
                                                            c2053e3.f7464t = c11869z2;
                                                            c2053e3.f7465u = m4534V;
                                                            c2053e3.f7466v = null;
                                                            c2053e3.f7467w = i16;
                                                            c2053e3.f7468x = i15;
                                                            c2053e3.f7459A = 5;
                                                            obj4 = m4553F(c2053e3, m4534V, m2225d03);
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            list11 = list10;
                                                            str21 = m4534V;
                                                            m7903z4 = AbstractC4759u.m7903z(th);
                                                            str24 = str21;
                                                            list10 = list11;
                                                            m1988a4 = C0914m.m1988a(m7903z4);
                                                            if (m1988a4 == null) {
                                                            }
                                                            Boolean bool = Boolean.FALSE;
                                                            if (m7903z4 instanceof C0913l) {
                                                            }
                                                            break;
                                                        }
                                                        if (obj4 != enumC2975a) {
                                                            list11 = list10;
                                                            str21 = m4534V;
                                                            try {
                                                                m7903z4 = Boolean.valueOf(AbstractC7056w.m12391I0(AbstractC7049p.m12337I1((String) obj4).toString(), "#EXTM3U", false));
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                m7903z4 = AbstractC4759u.m7903z(th);
                                                                str24 = str21;
                                                                list10 = list11;
                                                                m1988a4 = C0914m.m1988a(m7903z4);
                                                                if (m1988a4 == null) {
                                                                }
                                                                Boolean bool2 = Boolean.FALSE;
                                                                if (m7903z4 instanceof C0913l) {
                                                                }
                                                            }
                                                            str24 = str21;
                                                            list10 = list11;
                                                            m1988a4 = C0914m.m1988a(m7903z4);
                                                            if (m1988a4 == null && (m1988a4 instanceof CancellationException)) {
                                                                throw m1988a4;
                                                            }
                                                            Boolean bool22 = Boolean.FALSE;
                                                            if (m7903z4 instanceof C0913l) {
                                                                m7903z4 = bool22;
                                                            }
                                                        }
                                                    }
                                                    str24 = null;
                                                    if (str24 != null) {
                                                        list10.add(m4533U(str24, str7, "2Dhive hiAnime", str20, list10.isEmpty()));
                                                    }
                                                    if (str24 != null && c11869z2 != null && (m4534V2 = m4534V("subtitle", c11869z2)) != null) {
                                                        list9.add(new SubtitleItem(m4534V2, "English", "en", (String) null, (String) null, (java.util.Map) null, 56, (AbstractC5439f) null));
                                                    }
                                                    str6 = str20;
                                                    str22 = str9;
                                                    if (AbstractC5444k.m9023c(str18, str22)) {
                                                        str16 = str22;
                                                    }
                                                    StringBuilder m517r22 = AbstractC0203L.m517r(i15, i16, "https://megaplay.buzz/stream/mal/", "/", "/");
                                                    m517r22.append(str16);
                                                    String sb22 = m517r22.toString();
                                                    c5456w = new C5456w();
                                                    C2604s2 c2604s222 = new C2604s2(sb22, str6, null);
                                                    c2053e3.f7460p = str18;
                                                    c2053e3.f7461q = str6;
                                                    c2053e3.f7462r = list10;
                                                    c2053e3.f7463s = list9;
                                                    c2053e3.f7464t = c5456w;
                                                    c2053e3.f7465u = null;
                                                    c2053e3.f7466v = null;
                                                    c2053e3.f7459A = 6;
                                                    obj4 = m4557M(c2604s222, c2053e3);
                                                    if (obj4 != enumC2975a) {
                                                        list12 = list10;
                                                        list13 = list9;
                                                        str23 = str6;
                                                        try {
                                                            m7903z5 = (C2618t2) obj4;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            m7903z5 = AbstractC4759u.m7903z(th);
                                                            obj3 = m7903z5;
                                                            C2053E3 c2053e322 = c2053e3;
                                                            list14 = list12;
                                                            m1988a5 = C0914m.m1988a(obj3);
                                                            if (m1988a5 == null) {
                                                            }
                                                            if (obj3 instanceof C0913l) {
                                                            }
                                                            c2618t2 = (C2618t2) obj3;
                                                            if (c2618t2 != null) {
                                                            }
                                                            return new SourcesResult(list14, list13, null, null, c5456w.f22112m);
                                                        }
                                                        obj3 = m7903z5;
                                                        C2053E3 c2053e3222 = c2053e3;
                                                        list14 = list12;
                                                        m1988a5 = C0914m.m1988a(obj3);
                                                        if (m1988a5 == null && (m1988a5 instanceof CancellationException)) {
                                                            throw m1988a5;
                                                        }
                                                        if (obj3 instanceof C0913l) {
                                                            obj3 = null;
                                                        }
                                                        c2618t2 = (C2618t2) obj3;
                                                        if (c2618t2 != null) {
                                                            List list18 = list14;
                                                            AbstractC1154w.m2361v0(list18, c2618t2.m4863d());
                                                            AbstractC1154w.m2361v0(list13, c2618t2.m4864e());
                                                            if (c2618t2.m4860a()) {
                                                                list18.add(m4533U(c2618t2.m4861b(), "embed", "2Dhive MegaPlay", "https://hianimes.re/", list14.isEmpty()));
                                                            }
                                                            if (AbstractC5444k.m9023c(str18, str22)) {
                                                                c2053e3222.f7460p = list14;
                                                                c2053e3222.f7461q = list13;
                                                                c2053e3222.f7462r = c5456w;
                                                                c2053e3222.f7463s = c5456w;
                                                                c2053e3222.f7464t = null;
                                                                c2053e3222.f7465u = null;
                                                                c2053e3222.f7466v = null;
                                                                c2053e3222.f7459A = 7;
                                                                obj4 = m4558N(c2618t2, str23, c2053e3222);
                                                                if (obj4 != enumC2975a) {
                                                                    c5456w2 = c5456w;
                                                                    c5456w.f22112m = ((Number) obj4).longValue();
                                                                    c5456w = c5456w2;
                                                                }
                                                            }
                                                        }
                                                        return new SourcesResult(list14, list13, null, null, c5456w.f22112m);
                                                    }
                                                }
                                            } else {
                                                String str33 = str13;
                                                list9 = list2;
                                                str18 = str33;
                                                list10 = list;
                                                str22 = str9;
                                                if (AbstractC5444k.m9023c(str18, str22)) {
                                                }
                                                StringBuilder m517r222 = AbstractC0203L.m517r(i15, i16, "https://megaplay.buzz/stream/mal/", "/", "/");
                                                m517r222.append(str16);
                                                String sb222 = m517r222.toString();
                                                c5456w = new C5456w();
                                                C2604s2 c2604s2222 = new C2604s2(sb222, str6, null);
                                                c2053e3.f7460p = str18;
                                                c2053e3.f7461q = str6;
                                                c2053e3.f7462r = list10;
                                                c2053e3.f7463s = list9;
                                                c2053e3.f7464t = c5456w;
                                                c2053e3.f7465u = null;
                                                c2053e3.f7466v = null;
                                                c2053e3.f7459A = 6;
                                                obj4 = m4557M(c2604s2222, c2053e3);
                                                if (obj4 != enumC2975a) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return enumC2975a;
                    case 1:
                        obj = obj4;
                        i9 = c2053e3.f7468x;
                        i10 = c2053e3.f7467w;
                        c2382c4 = (C2382c4) c2053e3.f7465u;
                        arrayList2 = (List) c2053e3.f7464t;
                        arrayList = (List) c2053e3.f7463s;
                        m509j = (String) c2053e3.f7462r;
                        str2 = (String) c2053e3.f7461q;
                        str3 = (String) c2053e3.f7460p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            i11 = i9;
                            List list162 = arrayList2;
                            m7903z = c2382c4.m4550B((String) obj);
                            str4 = str3;
                            str5 = str2;
                            str6 = m509j;
                            list = arrayList;
                            list2 = list162;
                            i9 = i11;
                        } catch (Throwable th12) {
                            th = th12;
                            List list1522 = arrayList2;
                            m7903z = AbstractC4759u.m7903z(th);
                            str4 = str3;
                            str5 = str2;
                            str6 = m509j;
                            list = arrayList;
                            list2 = list1522;
                            str7 = "hls";
                            m1988a = C0914m.m1988a(m7903z);
                            str8 = "&ep_num=";
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            C11869z c11869z3222 = (C11869z) m7903z;
                            if (c11869z3222 != null) {
                            }
                            if (abstractC11857n instanceof C11849f) {
                            }
                            if (iterable == null) {
                            }
                            ArrayList arrayList3222 = new ArrayList();
                            it = iterable.iterator();
                            while (it.hasNext()) {
                            }
                            ArrayList arrayList4222 = new ArrayList();
                            size = arrayList3222.size();
                            str9 = "dub";
                            i12 = 0;
                            while (i12 < size) {
                            }
                            str10 = str25;
                            str11 = str26;
                            list3 = list;
                            boolean isEmpty222 = list.isEmpty();
                            c2053e3.f7460p = str4;
                            c2053e3.f7461q = str5;
                            c2053e3.f7462r = str6;
                            c2053e3.f7463s = list;
                            c2053e3.f7464t = list2;
                            c2053e3.f7465u = arrayList4222;
                            c2053e3.f7466v = list3;
                            c2053e3.f7467w = i10;
                            c2053e3.f7468x = i9;
                            c2053e3.f7459A = 2;
                            m4575v = m4575v(arrayList3222, str6, isEmpty222, c2053e3);
                            if (m4575v != enumC2975a) {
                            }
                            return enumC2975a;
                        }
                        str7 = "hls";
                        m1988a = C0914m.m1988a(m7903z);
                        str8 = "&ep_num=";
                        if (m1988a == null) {
                            break;
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        C11869z c11869z32222 = (C11869z) m7903z;
                        if (c11869z32222 != null) {
                        }
                        if (abstractC11857n instanceof C11849f) {
                        }
                        if (iterable == null) {
                        }
                        ArrayList arrayList32222 = new ArrayList();
                        it = iterable.iterator();
                        while (it.hasNext()) {
                        }
                        ArrayList arrayList42222 = new ArrayList();
                        size = arrayList32222.size();
                        str9 = "dub";
                        i12 = 0;
                        while (i12 < size) {
                        }
                        str10 = str25;
                        str11 = str26;
                        list3 = list;
                        boolean isEmpty2222 = list.isEmpty();
                        c2053e3.f7460p = str4;
                        c2053e3.f7461q = str5;
                        c2053e3.f7462r = str6;
                        c2053e3.f7463s = list;
                        c2053e3.f7464t = list2;
                        c2053e3.f7465u = arrayList42222;
                        c2053e3.f7466v = list3;
                        c2053e3.f7467w = i10;
                        c2053e3.f7468x = i9;
                        c2053e3.f7459A = 2;
                        m4575v = m4575v(arrayList32222, str6, isEmpty2222, c2053e3);
                        if (m4575v != enumC2975a) {
                        }
                        return enumC2975a;
                    case 2:
                        int i22 = c2053e3.f7468x;
                        int i23 = c2053e3.f7467w;
                        Collection collection = c2053e3.f7466v;
                        list4 = (List) c2053e3.f7465u;
                        list2 = (List) c2053e3.f7464t;
                        list = (List) c2053e3.f7463s;
                        str6 = (String) c2053e3.f7462r;
                        str5 = (String) c2053e3.f7461q;
                        String str34 = (String) c2053e3.f7460p;
                        AbstractC4759u.m7881Y(obj4);
                        str12 = str34;
                        obj2 = obj4;
                        str7 = "hls";
                        i13 = i23;
                        str10 = "sub";
                        str11 = "Referer";
                        str9 = "dub";
                        list3 = collection;
                        i14 = i22;
                        str8 = "&ep_num=";
                        AbstractC1154w.m2361v0(list3, (Iterable) obj2);
                        Iterator it52 = AbstractC1147p.m2326l1(list4, 3).iterator();
                        str13 = str12;
                        i15 = i14;
                        i16 = i13;
                        str14 = str5;
                        it2 = it52;
                        if (!it2.hasNext()) {
                        }
                        return enumC2975a;
                    case 3:
                        i15 = c2053e3.f7468x;
                        i16 = c2053e3.f7467w;
                        it3 = (Iterator) c2053e3.f7465u;
                        list5 = (List) c2053e3.f7464t;
                        list6 = (List) c2053e3.f7463s;
                        str15 = (String) c2053e3.f7462r;
                        str14 = (String) c2053e3.f7461q;
                        String str35 = (String) c2053e3.f7460p;
                        try {
                            AbstractC4759u.m7881Y(obj4);
                            str8 = "&ep_num=";
                            str13 = str35;
                            str10 = "sub";
                            str9 = "dub";
                            m4551D = obj4;
                            str7 = "hls";
                        } catch (Throwable th13) {
                            th = th13;
                            str8 = "&ep_num=";
                            str13 = str35;
                            str7 = "hls";
                            str10 = "sub";
                            str9 = "dub";
                            m7903z2 = AbstractC4759u.m7903z(th);
                            List list1722 = list6;
                            str6 = str15;
                            list = list1722;
                            it2 = it3;
                            list2 = list5;
                            m1988a2 = C0914m.m1988a(m7903z2);
                            if (m1988a2 == null) {
                            }
                            if (m7903z2 instanceof C0913l) {
                            }
                            str19 = (String) m7903z2;
                            if (str19 != null) {
                            }
                            i17 = i15;
                            i15 = i17;
                            str11 = str26;
                            if (!it2.hasNext()) {
                            }
                            return enumC2975a;
                        }
                        if (!(m4551D instanceof C11869z)) {
                        }
                        if (c11869z7 == null) {
                        }
                        List list17222 = list6;
                        str6 = str15;
                        list = list17222;
                        it2 = it3;
                        list2 = list5;
                        m1988a2 = C0914m.m1988a(m7903z2);
                        if (m1988a2 == null) {
                            break;
                        }
                        if (m7903z2 instanceof C0913l) {
                        }
                        str19 = (String) m7903z2;
                        if (str19 != null) {
                            break;
                        }
                        i17 = i15;
                        i15 = i17;
                        str11 = str26;
                        if (!it2.hasNext()) {
                        }
                        return enumC2975a;
                    case 4:
                        i15 = c2053e3.f7468x;
                        i16 = c2053e3.f7467w;
                        list7 = (List) c2053e3.f7463s;
                        list8 = (List) c2053e3.f7462r;
                        str17 = (String) c2053e3.f7461q;
                        str13 = (String) c2053e3.f7460p;
                        try {
                            AbstractC4759u.m7881Y(obj4);
                            str7 = "hls";
                            str16 = "sub";
                            str9 = "dub";
                            if (!(obj4 instanceof C11869z)) {
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            str7 = "hls";
                            str16 = "sub";
                            str9 = "dub";
                            m7903z3 = AbstractC4759u.m7903z(th);
                            String str32222 = str13;
                            list9 = list7;
                            list10 = list8;
                            str18 = str32222;
                            str20 = str17;
                            m1988a3 = C0914m.m1988a(m7903z3);
                            if (m1988a3 == null) {
                            }
                            if (m7903z3 instanceof C0913l) {
                            }
                            c11869z2 = (C11869z) m7903z3;
                            if (c11869z2 != null) {
                            }
                            if (m4534V != null) {
                            }
                            str24 = null;
                            if (str24 != null) {
                            }
                            if (str24 != null) {
                            }
                            str6 = str20;
                            str22 = str9;
                            if (AbstractC5444k.m9023c(str18, str22)) {
                            }
                            StringBuilder m517r2222 = AbstractC0203L.m517r(i15, i16, "https://megaplay.buzz/stream/mal/", "/", "/");
                            m517r2222.append(str16);
                            String sb2222 = m517r2222.toString();
                            c5456w = new C5456w();
                            C2604s2 c2604s22222 = new C2604s2(sb2222, str6, null);
                            c2053e3.f7460p = str18;
                            c2053e3.f7461q = str6;
                            c2053e3.f7462r = list10;
                            c2053e3.f7463s = list9;
                            c2053e3.f7464t = c5456w;
                            c2053e3.f7465u = null;
                            c2053e3.f7466v = null;
                            c2053e3.f7459A = 6;
                            obj4 = m4557M(c2604s22222, c2053e3);
                            if (obj4 != enumC2975a) {
                            }
                            return enumC2975a;
                        }
                        String str322222 = str13;
                        list9 = list7;
                        list10 = list8;
                        str18 = str322222;
                        str20 = str17;
                        m1988a3 = C0914m.m1988a(m7903z3);
                        if (m1988a3 == null) {
                            break;
                        }
                        if (m7903z3 instanceof C0913l) {
                        }
                        c11869z2 = (C11869z) m7903z3;
                        if (c11869z2 != null) {
                        }
                        if (m4534V != null) {
                        }
                        str24 = null;
                        if (str24 != null) {
                        }
                        if (str24 != null) {
                            list9.add(new SubtitleItem(m4534V2, "English", "en", (String) null, (String) null, (java.util.Map) null, 56, (AbstractC5439f) null));
                            break;
                        }
                        str6 = str20;
                        str22 = str9;
                        if (AbstractC5444k.m9023c(str18, str22)) {
                        }
                        StringBuilder m517r22222 = AbstractC0203L.m517r(i15, i16, "https://megaplay.buzz/stream/mal/", "/", "/");
                        m517r22222.append(str16);
                        String sb22222 = m517r22222.toString();
                        c5456w = new C5456w();
                        C2604s2 c2604s222222 = new C2604s2(sb22222, str6, null);
                        c2053e3.f7460p = str18;
                        c2053e3.f7461q = str6;
                        c2053e3.f7462r = list10;
                        c2053e3.f7463s = list9;
                        c2053e3.f7464t = c5456w;
                        c2053e3.f7465u = null;
                        c2053e3.f7466v = null;
                        c2053e3.f7459A = 6;
                        obj4 = m4557M(c2604s222222, c2053e3);
                        if (obj4 != enumC2975a) {
                        }
                        return enumC2975a;
                    case 5:
                        i15 = c2053e3.f7468x;
                        i16 = c2053e3.f7467w;
                        str21 = (String) c2053e3.f7465u;
                        c11869z2 = (C11869z) c2053e3.f7464t;
                        list9 = (List) c2053e3.f7463s;
                        list11 = (List) c2053e3.f7462r;
                        str20 = (String) c2053e3.f7461q;
                        str18 = (String) c2053e3.f7460p;
                        try {
                            AbstractC4759u.m7881Y(obj4);
                            str7 = "hls";
                            str16 = "sub";
                            str9 = "dub";
                            m7903z4 = Boolean.valueOf(AbstractC7056w.m12391I0(AbstractC7049p.m12337I1((String) obj4).toString(), "#EXTM3U", false));
                        } catch (Throwable th15) {
                            th = th15;
                            str7 = "hls";
                            str16 = "sub";
                            str9 = "dub";
                            m7903z4 = AbstractC4759u.m7903z(th);
                            str24 = str21;
                            list10 = list11;
                            m1988a4 = C0914m.m1988a(m7903z4);
                            if (m1988a4 == null) {
                            }
                            Boolean bool222 = Boolean.FALSE;
                            if (m7903z4 instanceof C0913l) {
                            }
                            break;
                        }
                        str24 = str21;
                        list10 = list11;
                        m1988a4 = C0914m.m1988a(m7903z4);
                        if (m1988a4 == null) {
                            break;
                        }
                        Boolean bool2222 = Boolean.FALSE;
                        if (m7903z4 instanceof C0913l) {
                        }
                        break;
                    case 6:
                        c5456w = (C5456w) c2053e3.f7464t;
                        list13 = (List) c2053e3.f7463s;
                        list12 = (List) c2053e3.f7462r;
                        str23 = (String) c2053e3.f7461q;
                        str18 = (String) c2053e3.f7460p;
                        try {
                            AbstractC4759u.m7881Y(obj4);
                            str22 = "dub";
                            m7903z5 = (C2618t2) obj4;
                        } catch (Throwable th16) {
                            th = th16;
                            str22 = "dub";
                            m7903z5 = AbstractC4759u.m7903z(th);
                            obj3 = m7903z5;
                            C2053E3 c2053e32222 = c2053e3;
                            list14 = list12;
                            m1988a5 = C0914m.m1988a(obj3);
                            if (m1988a5 == null) {
                            }
                            if (obj3 instanceof C0913l) {
                            }
                            c2618t2 = (C2618t2) obj3;
                            if (c2618t2 != null) {
                            }
                            return new SourcesResult(list14, list13, null, null, c5456w.f22112m);
                        }
                        obj3 = m7903z5;
                        C2053E3 c2053e322222 = c2053e3;
                        list14 = list12;
                        m1988a5 = C0914m.m1988a(obj3);
                        if (m1988a5 == null) {
                            break;
                        }
                        if (obj3 instanceof C0913l) {
                        }
                        c2618t2 = (C2618t2) obj3;
                        if (c2618t2 != null) {
                        }
                        return new SourcesResult(list14, list13, null, null, c5456w.f22112m);
                    case 7:
                        c5456w = (C5456w) c2053e3.f7463s;
                        c5456w2 = (C5456w) c2053e3.f7462r;
                        list13 = (List) c2053e3.f7461q;
                        list14 = (List) c2053e3.f7460p;
                        AbstractC4759u.m7881Y(obj4);
                        c5456w.f22112m = ((Number) obj4).longValue();
                        c5456w = c5456w2;
                        return new SourcesResult(list14, list13, null, null, c5456w.f22112m);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c2053e3 = new C2053E3(this, abstractC3097c);
        Object obj42 = c2053e3.f7469y;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        String str252 = "sub";
        String str262 = "Referer";
        switch (c2053e3.f7459A) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(2:3|(13:5|6|7|(1:(1:(1:(1:(1:(2:14|15)(2:17|18))(5:19|20|21|22|(2:24|(1:26)(1:27))(1:28)))(2:29|30))(7:31|32|33|34|21|22|(0)(0)))(1:52))(2:67|(3:69|(1:71)|26)(7:72|65|58|59|60|(5:62|34|21|22|(0)(0))|26))|53|(1:55)(1:66)|(6:57|58|59|60|(0)|26)|65|58|59|60|(0)|26))|7|(0)(0)|53|(0)(0)|(0)|65|58|59|60|(0)|26) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4563Z(String str, Media media, InterfaceC5042c interfaceC5042c, InterfaceC5044e interfaceC5044e, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, AbstractC3097c abstractC3097c) {
        C2288V3 c2288v3;
        Object obj;
        EnumC2975a enumC2975a;
        int i8;
        char c6;
        char c8;
        String str2;
        InterfaceC5042c interfaceC5042c5;
        Media media2;
        InterfaceC5042c interfaceC5042c6;
        InterfaceC5042c interfaceC5042c7;
        InterfaceC5042c interfaceC5042c8;
        InterfaceC5044e interfaceC5044e2;
        InterfaceC5042c interfaceC5042c9;
        InterfaceC5042c interfaceC5042c10;
        Media media3;
        InterfaceC5042c interfaceC5042c11;
        int i9;
        InterfaceC5042c interfaceC5042c12;
        String str3;
        String str4;
        InterfaceC5042c interfaceC5042c13;
        Media media4;
        String str5;
        String str6;
        String str7;
        try {
            if (abstractC3097c instanceof C2288V3) {
                c2288v3 = (C2288V3) abstractC3097c;
                int i10 = c2288v3.f8283z;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c2288v3.f8283z = i10 - Integer.MIN_VALUE;
                    obj = c2288v3.f8281x;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c2288v3.f8283z;
                    C2152L4 c2152l4 = this.f8627k;
                    if (i8 != 0) {
                        c6 = 0;
                        AbstractC4759u.m7881Y(obj);
                        if (interfaceC5042c.mo350c(new Integer(media.getId())) == null) {
                            int id = media.getId();
                            c2288v3.f8273p = str;
                            c2288v3.f8274q = media;
                            c2288v3.f8275r = interfaceC5042c;
                            interfaceC5044e2 = interfaceC5044e;
                            c2288v3.f8276s = interfaceC5044e2;
                            c2288v3.f8277t = interfaceC5042c2;
                            c2288v3.f8278u = interfaceC5042c3;
                            c2288v3.f8279v = interfaceC5042c4;
                            c2288v3.f8283z = 1;
                            obj = c2152l4.m4294c(id, c2288v3, str);
                            if (obj != enumC2975a) {
                                str2 = str;
                                interfaceC5042c5 = interfaceC5042c4;
                                media2 = media;
                                interfaceC5042c6 = interfaceC5042c2;
                                interfaceC5042c7 = interfaceC5042c;
                                interfaceC5042c8 = interfaceC5042c3;
                            }
                        }
                        c8 = 1;
                        str2 = str;
                        interfaceC5042c5 = interfaceC5042c4;
                        media2 = media;
                        interfaceC5042c6 = interfaceC5042c2;
                        interfaceC5042c7 = interfaceC5042c;
                        interfaceC5042c8 = interfaceC5042c3;
                        interfaceC5042c9 = interfaceC5042c6;
                        interfaceC5042c10 = interfaceC5042c7;
                        media3 = media2;
                        interfaceC5042c11 = interfaceC5042c8;
                        i9 = 0;
                        interfaceC5042c12 = interfaceC5042c5;
                        c2288v3.f8273p = str2;
                        c2288v3.f8274q = media3;
                        c2288v3.f8275r = interfaceC5042c10;
                        c2288v3.f8276s = interfaceC5042c9;
                        c2288v3.f8277t = interfaceC5042c11;
                        c2288v3.f8278u = interfaceC5042c12;
                        c2288v3.f8279v = null;
                        c2288v3.f8280w = i9;
                        c2288v3.f8283z = 2;
                        obj = interfaceC5042c12.mo350c(c2288v3);
                        if (obj != enumC2975a) {
                            str3 = str2;
                            str6 = str3;
                            Object obj2 = obj;
                            str7 = (String) interfaceC5042c10.mo350c(new Integer(media3.getId()));
                            if (str7 != null) {
                            }
                        }
                    }
                    if (i8 == 1) {
                        c6 = 0;
                        interfaceC5042c5 = c2288v3.f8279v;
                        interfaceC5042c8 = c2288v3.f8278u;
                        interfaceC5042c6 = c2288v3.f8277t;
                        interfaceC5044e2 = (InterfaceC5044e) c2288v3.f8276s;
                        interfaceC5042c7 = c2288v3.f8275r;
                        media2 = c2288v3.f8274q;
                        str2 = (String) c2288v3.f8273p;
                        AbstractC4759u.m7881Y(obj);
                    } else {
                        if (i8 != 2) {
                            if (i8 == 3) {
                                Exception exc = (Exception) c2288v3.f8273p;
                                AbstractC4759u.m7881Y(obj);
                                throw exc;
                            }
                            if (i8 != 4) {
                                if (i8 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Object obj3 = c2288v3.f8273p;
                                AbstractC4759u.m7881Y(obj);
                                return obj3;
                            }
                            interfaceC5042c13 = c2288v3.f8275r;
                            media4 = c2288v3.f8274q;
                            str5 = (String) c2288v3.f8273p;
                            AbstractC4759u.m7881Y(obj);
                            media3 = media4;
                            str6 = str5;
                            interfaceC5042c10 = interfaceC5042c13;
                            Object obj22 = obj;
                            str7 = (String) interfaceC5042c10.mo350c(new Integer(media3.getId()));
                            if (str7 != null) {
                                return obj22;
                            }
                            int id2 = media3.getId();
                            c2288v3.f8273p = obj22;
                            c2288v3.f8274q = null;
                            c2288v3.f8275r = null;
                            c2288v3.f8276s = null;
                            c2288v3.f8277t = null;
                            c2288v3.f8278u = null;
                            c2288v3.f8283z = 5;
                            return c2152l4.m4292a(id2, c2288v3, str6, str7) == enumC2975a ? enumC2975a : obj22;
                        }
                        i9 = c2288v3.f8280w;
                        interfaceC5042c12 = c2288v3.f8278u;
                        interfaceC5042c11 = c2288v3.f8277t;
                        InterfaceC5042c interfaceC5042c14 = (InterfaceC5042c) c2288v3.f8276s;
                        c6 = 0;
                        interfaceC5042c10 = c2288v3.f8275r;
                        media3 = c2288v3.f8274q;
                        str3 = (String) c2288v3.f8273p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            str6 = str3;
                        } catch (Exception e3) {
                            e = e3;
                            interfaceC5042c9 = interfaceC5042c14;
                            str2 = str3;
                            c8 = 1;
                            if (!((Boolean) interfaceC5042c11.mo350c(e)).booleanValue()) {
                                String str8 = (String) interfaceC5042c10.mo350c(new Integer(media3.getId()));
                                if (str8 == null) {
                                    throw e;
                                }
                                int id3 = media3.getId();
                                c2288v3.f8273p = e;
                                c2288v3.f8274q = null;
                                c2288v3.f8275r = null;
                                c2288v3.f8276s = null;
                                c2288v3.f8277t = null;
                                c2288v3.f8278u = null;
                                c2288v3.f8279v = null;
                                c2288v3.f8283z = 3;
                                if (c2152l4.m4292a(id3, c2288v3, str2, str8) != enumC2975a) {
                                    throw e;
                                }
                            } else {
                                if (i9 == 0) {
                                    throw e;
                                }
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                C0911j c0911j = new C0911j("provider", str2);
                                C0911j c0911j2 = new C0911j("anilistId", new Integer(media3.getId()));
                                C0911j[] c0911jArr = new C0911j[2];
                                c0911jArr[c6] = c0911j;
                                c0911jArr[c8] = c0911j2;
                                C3057n0.m5402f(c3057n0, "catalog", "catalog.identity.rejected", AbstractC1125G.m2226e0(c0911jArr), 8);
                                interfaceC5042c9.mo350c(new Integer(media3.getId()));
                                c2288v3.f8273p = str2;
                                c2288v3.f8274q = media3;
                                c2288v3.f8275r = interfaceC5042c10;
                                c2288v3.f8276s = null;
                                c2288v3.f8277t = null;
                                c2288v3.f8278u = null;
                                c2288v3.f8279v = null;
                                c2288v3.f8283z = 4;
                                obj = interfaceC5042c12.mo350c(c2288v3);
                                if (obj != enumC2975a) {
                                    interfaceC5042c13 = interfaceC5042c10;
                                    media4 = media3;
                                    str5 = str2;
                                    media3 = media4;
                                    str6 = str5;
                                    interfaceC5042c10 = interfaceC5042c13;
                                    Object obj222 = obj;
                                    str7 = (String) interfaceC5042c10.mo350c(new Integer(media3.getId()));
                                    if (str7 != null) {
                                    }
                                }
                            }
                        }
                        Object obj2222 = obj;
                        str7 = (String) interfaceC5042c10.mo350c(new Integer(media3.getId()));
                        if (str7 != null) {
                        }
                    }
                    str4 = (String) obj;
                    c8 = 1;
                    if (str4 == null) {
                        interfaceC5044e2.mo3i(new Integer(media2.getId()), str4);
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        interfaceC5042c9 = interfaceC5042c6;
                        interfaceC5042c10 = interfaceC5042c7;
                        media3 = media2;
                        interfaceC5042c11 = interfaceC5042c8;
                        i9 = 1;
                        interfaceC5042c12 = interfaceC5042c5;
                        c2288v3.f8273p = str2;
                        c2288v3.f8274q = media3;
                        c2288v3.f8275r = interfaceC5042c10;
                        c2288v3.f8276s = interfaceC5042c9;
                        c2288v3.f8277t = interfaceC5042c11;
                        c2288v3.f8278u = interfaceC5042c12;
                        c2288v3.f8279v = null;
                        c2288v3.f8280w = i9;
                        c2288v3.f8283z = 2;
                        obj = interfaceC5042c12.mo350c(c2288v3);
                        if (obj != enumC2975a) {
                        }
                    }
                    interfaceC5042c9 = interfaceC5042c6;
                    interfaceC5042c10 = interfaceC5042c7;
                    media3 = media2;
                    interfaceC5042c11 = interfaceC5042c8;
                    i9 = 0;
                    interfaceC5042c12 = interfaceC5042c5;
                    c2288v3.f8273p = str2;
                    c2288v3.f8274q = media3;
                    c2288v3.f8275r = interfaceC5042c10;
                    c2288v3.f8276s = interfaceC5042c9;
                    c2288v3.f8277t = interfaceC5042c11;
                    c2288v3.f8278u = interfaceC5042c12;
                    c2288v3.f8279v = null;
                    c2288v3.f8280w = i9;
                    c2288v3.f8283z = 2;
                    obj = interfaceC5042c12.mo350c(c2288v3);
                    if (obj != enumC2975a) {
                    }
                }
            }
            if (i8 != 0) {
            }
            str4 = (String) obj;
            c8 = 1;
            if (str4 == null) {
            }
            if (str4 != null) {
            }
            interfaceC5042c9 = interfaceC5042c6;
            interfaceC5042c10 = interfaceC5042c7;
            media3 = media2;
            interfaceC5042c11 = interfaceC5042c8;
            i9 = 0;
            interfaceC5042c12 = interfaceC5042c5;
            c2288v3.f8273p = str2;
            c2288v3.f8274q = media3;
            c2288v3.f8275r = interfaceC5042c10;
            c2288v3.f8276s = interfaceC5042c9;
            c2288v3.f8277t = interfaceC5042c11;
            c2288v3.f8278u = interfaceC5042c12;
            c2288v3.f8279v = null;
            c2288v3.f8280w = i9;
            c2288v3.f8283z = 2;
            obj = interfaceC5042c12.mo350c(c2288v3);
            if (obj != enumC2975a) {
            }
        } catch (CancellationException e8) {
            throw e8;
        }
        c2288v3 = new C2288V3(this, abstractC3097c);
        obj = c2288v3.f8281x;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c2288v3.f8283z;
        C2152L4 c2152l42 = this.f8627k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r8 != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4564h(Media media, AbstractC3097c abstractC3097c) {
        C2674x2 c2674x2;
        int i8;
        C2382c4 c2382c4;
        if (abstractC3097c instanceof C2674x2) {
            c2674x2 = (C2674x2) abstractC3097c;
            int i9 = c2674x2.f9572s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2674x2.f9572s = i9 - Integer.MIN_VALUE;
                Object obj = c2674x2.f9570q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2674x2.f9572s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2674x2.f9569p = this;
                    c2674x2.f9572s = 1;
                    obj = m4561S("anineko", media, new C2688y2(this, null), c2674x2);
                    if (obj != enumC2975a) {
                        c2382c4 = this;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    C2328Y4 m4162b = AbstractC2017B9.m4162b((String) obj);
                    if (m4162b.m4471c().isEmpty() && m4162b.m4470b().isEmpty()) {
                        throw new IllegalStateException("AniNeko returned no episode catalog");
                    }
                    return m4162b;
                }
                c2382c4 = c2674x2.f9569p;
                AbstractC4759u.m7881Y(obj);
                c2674x2.f9569p = null;
                c2674x2.f9572s = 2;
                obj = c2382c4.m4553F(c2674x2, "https://anineko.to/watch/" + obj, C1119A.f3913m);
            }
        }
        c2674x2 = new C2674x2(this, abstractC3097c);
        Object obj2 = c2674x2.f9570q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2674x2.f9572s;
        if (i8 != 0) {
        }
        c2674x2.f9569p = null;
        c2674x2.f9572s = 2;
        obj2 = c2382c4.m4553F(c2674x2, "https://anineko.to/watch/" + obj2, C1119A.f3913m);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(10:5|6|7|8|(1:(1:(1:(1:(1:(11:15|16|17|18|(4:21|(3:23|24|25)(1:27)|26|19)|28|29|(4:32|(3:34|35|36)(1:38)|37|30)|39|40|41)(2:43|44))(5:45|46|47|48|(5:53|(1:55)|56|(2:58|(3:60|(3:63|(1:65)(1:77)|61)|78))|79)(1:52)))(4:81|82|83|(10:85|(2:87|75)|47|48|(1:50)|53|(0)|56|(0)|79)(8:88|48|(0)|53|(0)|56|(0)|79)))(8:89|90|(4:92|(2:94|75)|83|(0)(0))|67|68|(1:70)|71|(1:73)(10:76|17|18|(1:19)|28|29|(1:30)|39|40|41)))(1:95))(3:110|(1:112)|75)|96|(3:98|(3:101|(2:103|104)(1:105)|99)|106)|107|(8:109|90|(0)|67|68|(0)|71|(0)(0))|75))|115|6|7|8|(0)(0)|96|(0)|107|(0)|75) */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0060, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x013b, code lost:
    
        r3 = p174U3.AbstractC4759u.m7903z(r0);
        r2 = r2;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0177, code lost:
    
        if (r3 == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b0, code lost:
    
        if (r3 == r7) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0128 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:46:0x005b, B:47:0x0136, B:82:0x006d, B:83:0x0124, B:85:0x0128, B:92:0x0114), top: B:8:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114 A[Catch: all -> 0x0060, TRY_ENTER, TryCatch #0 {all -> 0x0060, blocks: (B:46:0x005b, B:47:0x0136, B:82:0x006d, B:83:0x0124, B:85:0x0128, B:92:0x0114), top: B:8:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00df  */
    /* JADX WARN: Type inference failed for: r17v0, types: [K4.c4] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [K4.t2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v22, types: [K4.t2] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4565i(Media media, String str, int i8, AbstractC3097c abstractC3097c) {
        C2702z2 c2702z2;
        EnumC2975a enumC2975a;
        ?? r42;
        Object m7903z;
        String str2;
        ?? r22;
        long j8;
        C2618t2 c2618t2;
        Throwable m1988a;
        C2618t2 c2618t22;
        Collection collection;
        C2618t2 c2618t23;
        Collection collection2;
        Object obj;
        Media media2;
        int i9;
        String str3;
        List m4863d;
        Object m4566j;
        int i10;
        Media media3;
        C2618t2 c2618t24;
        String str4;
        ?? r23;
        C2604s2 c2604s2;
        int i11 = i8;
        if (abstractC3097c instanceof C2702z2) {
            c2702z2 = (C2702z2) abstractC3097c;
            int i12 = c2702z2.f9656v;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c2702z2.f9656v = i12 - Integer.MIN_VALUE;
                C2702z2 c2702z22 = c2702z2;
                Object obj2 = c2702z22.f9654t;
                enumC2975a = EnumC2975a.f10724m;
                r42 = c2702z22.f9656v;
                if (r42 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    StringBuilder m517r = AbstractC0203L.m517r(media.getId(), i11 == true ? 1 : 0, "https://megaplay.buzz/stream/ani/", "/", "/");
                    m517r.append(str);
                    C2604s2 c2604s22 = new C2604s2(m517r.toString(), "https://hianimes.re/", null);
                    c2702z22.f9650p = media;
                    c2702z22.f9651q = str;
                    c2702z22.f9652r = "https://megaplay.buzz";
                    c2702z22.f9653s = i11 == true ? 1 : 0;
                    c2702z22.f9656v = 1;
                    Object m4557M = m4557M(c2604s22, c2702z22);
                    if (m4557M != enumC2975a) {
                        obj = m4557M;
                        media2 = media;
                        str2 = str;
                        i9 = i11 == true ? 1 : 0;
                        str3 = "https://megaplay.buzz";
                    }
                    return enumC2975a;
                }
                if (r42 == 1) {
                    i9 = c2702z22.f9653s;
                    str3 = (String) c2702z22.f9652r;
                    String str5 = (String) c2702z22.f9651q;
                    Media media4 = (Media) c2702z22.f9650p;
                    AbstractC4759u.m7881Y(obj2);
                    obj = obj2;
                    media2 = media4;
                    str2 = str5;
                } else if (r42 == 2) {
                    i10 = c2702z22.f9653s;
                    C2618t2 c2618t25 = (C2618t2) c2702z22.f9652r;
                    String str6 = (String) c2702z22.f9651q;
                    media3 = (Media) c2702z22.f9650p;
                    AbstractC4759u.m7881Y(obj2);
                    c2618t24 = c2618t25;
                    str2 = str6;
                    c2618t2 = (C2618t2) obj2;
                    if (c2618t2 == null) {
                        c2702z22.f9650p = str2;
                        c2702z22.f9651q = c2618t24;
                        c2702z22.f9652r = null;
                        c2702z22.f9656v = 3;
                        obj2 = m4568l(media3, str2, i10, c2702z22);
                        r23 = c2618t24;
                        str4 = str2;
                        if (obj2 == enumC2975a) {
                            return enumC2975a;
                        }
                        c2604s2 = (C2604s2) obj2;
                        if (c2604s2 == null) {
                        }
                    }
                    r22 = c2618t2;
                    ArrayList m2334t1 = AbstractC1147p.m2334t1(r22.m4863d());
                    if (r22.m4860a()) {
                        m2334t1.add(m4533U(r22.m4861b(), "embed", "MegaPlay embed", "https://hianimes.re/", m2334t1.isEmpty()));
                    }
                    if (AbstractC5444k.m9023c(str2, "dub")) {
                        j8 = 0;
                        collection = m2334t1;
                        c2618t22 = r22;
                        long j9 = j8;
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        List m4864e = c2618t22.m4864e();
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        return new SourcesResult(arrayList, arrayList2, c2618t22.m4862c(), null, j9);
                    }
                    c2702z22.f9650p = r22;
                    c2702z22.f9651q = m2334t1;
                    c2702z22.f9652r = null;
                    c2702z22.f9656v = 5;
                    obj2 = m4558N(r22, "https://hianimes.re/", c2702z22);
                    collection2 = m2334t1;
                    c2618t23 = r22;
                } else if (r42 == 3) {
                    C2618t2 c2618t26 = (C2618t2) c2702z22.f9651q;
                    String str7 = (String) c2702z22.f9650p;
                    AbstractC4759u.m7881Y(obj2);
                    r23 = c2618t26;
                    str4 = str7;
                    c2604s2 = (C2604s2) obj2;
                    if (c2604s2 == null) {
                        c2702z22.f9650p = str4;
                        c2702z22.f9651q = r23;
                        c2702z22.f9656v = 4;
                        obj2 = m4557M(c2604s2, c2702z22);
                        i11 = r23;
                        r42 = str4;
                        if (obj2 == enumC2975a) {
                            return enumC2975a;
                        }
                        m7903z = (C2618t2) obj2;
                        r22 = i11;
                        str2 = r42;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        c2618t2 = (C2618t2) m7903z;
                        if (c2618t2 != null) {
                        }
                        c2618t2 = null;
                    } else {
                        m7903z = null;
                        r22 = r23;
                        str2 = str4;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        c2618t2 = (C2618t2) m7903z;
                        if (c2618t2 != null) {
                        }
                        c2618t2 = null;
                    }
                } else {
                    if (r42 != 4) {
                        if (r42 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Collection collection3 = (List) c2702z22.f9651q;
                        C2618t2 c2618t27 = (C2618t2) c2702z22.f9650p;
                        AbstractC4759u.m7881Y(obj2);
                        collection2 = collection3;
                        c2618t23 = c2618t27;
                        j8 = ((Number) obj2).longValue();
                        collection = collection2;
                        c2618t22 = c2618t23;
                        long j92 = j8;
                        HashSet hashSet3 = new HashSet();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : collection) {
                            if (hashSet3.add(((StreamItem) obj3).getUrl())) {
                                arrayList3.add(obj3);
                            }
                        }
                        List m4864e2 = c2618t22.m4864e();
                        HashSet hashSet22 = new HashSet();
                        ArrayList arrayList22 = new ArrayList();
                        for (Object obj4 : m4864e2) {
                            if (hashSet22.add(((SubtitleItem) obj4).getUrl())) {
                                arrayList22.add(obj4);
                            }
                        }
                        return new SourcesResult(arrayList3, arrayList22, c2618t22.m4862c(), null, j92);
                    }
                    ?? r24 = (C2618t2) c2702z22.f9651q;
                    String str8 = (String) c2702z22.f9650p;
                    AbstractC4759u.m7881Y(obj2);
                    i11 = r24;
                    r42 = str8;
                    m7903z = (C2618t2) obj2;
                    r22 = i11;
                    str2 = r42;
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a == null && (m1988a instanceof CancellationException)) {
                        throw m1988a;
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    c2618t2 = (C2618t2) m7903z;
                    if (c2618t2 != null) {
                        List m4863d2 = c2618t2.m4863d();
                        if (!m4863d2.isEmpty()) {
                            Iterator it = m4863d2.iterator();
                            while (it.hasNext()) {
                                if (((StreamItem) it.next()).isHls()) {
                                    break;
                                }
                            }
                        }
                    }
                    c2618t2 = null;
                }
                C2618t2 c2618t28 = (C2618t2) obj;
                m4863d = c2618t28.m4863d();
                if (!m4863d.isEmpty()) {
                    Iterator it2 = m4863d.iterator();
                    while (it2.hasNext()) {
                        if (((StreamItem) it2.next()).isHls()) {
                            r22 = c2618t28;
                            break;
                        }
                    }
                }
                c2702z22.f9650p = media2;
                c2702z22.f9651q = str2;
                c2702z22.f9652r = c2618t28;
                c2702z22.f9653s = i9;
                c2702z22.f9656v = 2;
                int i13 = i9;
                m4566j = m4566j(str3, media2, str2, i13, c2702z22);
                if (m4566j != enumC2975a) {
                    Media media5 = media2;
                    obj2 = m4566j;
                    i10 = i13;
                    media3 = media5;
                    c2618t24 = c2618t28;
                    str2 = str2;
                    c2618t2 = (C2618t2) obj2;
                    if (c2618t2 == null) {
                    }
                    r22 = c2618t2;
                    ArrayList m2334t12 = AbstractC1147p.m2334t1(r22.m4863d());
                    if (r22.m4860a()) {
                    }
                    if (AbstractC5444k.m9023c(str2, "dub")) {
                    }
                }
                return enumC2975a;
            }
        }
        c2702z2 = new C2702z2(this, abstractC3097c);
        C2702z2 c2702z222 = c2702z2;
        Object obj22 = c2702z222.f9654t;
        enumC2975a = EnumC2975a.f10724m;
        r42 = c2702z222.f9656v;
        if (r42 != 0) {
        }
        C2618t2 c2618t282 = (C2618t2) obj;
        m4863d = c2618t282.m4863d();
        if (!m4863d.isEmpty()) {
        }
        c2702z222.f9650p = media2;
        c2702z222.f9651q = str2;
        c2702z222.f9652r = c2618t282;
        c2702z222.f9653s = i9;
        c2702z222.f9656v = 2;
        int i132 = i9;
        m4566j = m4566j(str3, media2, str2, i132, c2702z222);
        if (m4566j != enumC2975a) {
        }
        return enumC2975a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:39|40))(2:41|(3:43|44|(1:46))(1:47))|11|12|(4:18|(1:20)|21|(2:23|(1:36)(4:25|(3:28|(3:30|31|32)(1:33)|26)|34|35))(1:37))(1:16)))|50|6|7|(0)(0)|11|12|(1:14)|18|(0)|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x006e, code lost:
    
        r10 = p174U3.AbstractC4759u.m7903z(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4566j(String str, Media media, String str2, int i8, AbstractC3097c abstractC3097c) {
        C2080G2 c2080g2;
        int i9;
        Object m7903z;
        Throwable m1988a;
        C2618t2 c2618t2;
        if (abstractC3097c instanceof C2080G2) {
            c2080g2 = (C2080G2) abstractC3097c;
            int i10 = c2080g2.f7567r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2080g2.f7567r = i10 - Integer.MIN_VALUE;
                Object obj = c2080g2.f7565p;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2080g2.f7567r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Integer idMal = media.getIdMal();
                    if (idMal == null) {
                        return null;
                    }
                    int intValue = idMal.intValue();
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("/stream/mal/");
                    sb.append(intValue);
                    sb.append("/");
                    sb.append(i8);
                    C2604s2 c2604s2 = new C2604s2(AbstractC5147m.m8448s(sb, "/", str2), "https://hianimes.re/", null);
                    c2080g2.f7567r = 1;
                    obj = m4557M(c2604s2, c2080g2);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (C2618t2) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                c2618t2 = (C2618t2) m7903z;
                if (c2618t2 != null) {
                    return null;
                }
                List m4863d = c2618t2.m4863d();
                if (m4863d.isEmpty()) {
                    return null;
                }
                Iterator it = m4863d.iterator();
                while (it.hasNext()) {
                    if (((StreamItem) it.next()).isHls()) {
                        return c2618t2;
                    }
                }
                return null;
            }
        }
        c2080g2 = new C2080G2(this, abstractC3097c);
        Object obj3 = c2080g2.f7565p;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2080g2.f7567r;
        if (i9 != 0) {
        }
        m7903z = (C2618t2) obj3;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
        if (m7903z instanceof C0913l) {
        }
        c2618t2 = (C2618t2) m7903z;
        if (c2618t2 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [K4.c4] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x009b -> B:12:0x009f). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m4567k(String str, Media media, AbstractC3097c abstractC3097c) {
        C2094H2 c2094h2;
        int i8;
        ArrayList arrayList;
        String str2;
        Iterator it;
        Object m7903z;
        if (abstractC3097c instanceof C2094H2) {
            c2094h2 = (C2094H2) abstractC3097c;
            int i9 = c2094h2.f7599u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2094h2.f7599u = i9 - Integer.MIN_VALUE;
                Object obj = c2094h2.f7597s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2094h2.f7599u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    List m4535W = m4535W(media);
                    arrayList = new ArrayList();
                    Iterator it2 = m4535W.iterator();
                    str2 = str;
                    it = it2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = c2094h2.f7596r;
                    Collection collection = c2094h2.f7595q;
                    String str3 = c2094h2.f7594p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        collection = collection;
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    m7903z = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14908b("<a\\b([^>]*href=[\"'][^\"']*/watch/[^\"']+[\"'][^>]*)>([\\s\\S]*?)</a>", AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p)), m4527G((AbstractC11857n) obj)), new C2394d2(5)));
                    C2094H2 c2094h22 = c2094h2;
                    ArrayList arrayList2 = collection;
                    str2 = str3;
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a == null && (m1988a instanceof CancellationException)) {
                        throw m1988a;
                    }
                    C1157z c1157z = C1157z.f3959m;
                    if (m7903z instanceof C0913l) {
                        m7903z = c1157z;
                    }
                    AbstractC1154w.m2361v0(arrayList2, (Iterable) m7903z);
                    arrayList = arrayList2;
                    c2094h2 = c2094h22;
                    if (it.hasNext()) {
                        try {
                        } catch (Throwable th2) {
                            str3 = str2;
                            collection = arrayList;
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                        String str4 = str2 + "/ajax/anime/search?keyword=" + m4525A((String) it.next());
                        java.util.Map m4538a0 = m4538a0(str2 + "/");
                        c2094h2.f7594p = str2;
                        c2094h2.f7595q = arrayList;
                        c2094h2.f7596r = it;
                        c2094h2.f7599u = 1;
                        Object m4551D = m4551D(str4, m4538a0, c2094h2);
                        if (m4551D == enumC2975a) {
                            return enumC2975a;
                        }
                        str3 = str2;
                        collection = arrayList;
                        obj = m4551D;
                        m7903z = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14908b("<a\\b([^>]*href=[\"'][^\"']*/watch/[^\"']+[\"'][^>]*)>([\\s\\S]*?)</a>", AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p)), m4527G((AbstractC11857n) obj)), new C2394d2(5)));
                        C2094H2 c2094h222 = c2094h2;
                        ArrayList arrayList22 = collection;
                        str2 = str3;
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 == null) {
                        }
                        C1157z c1157z2 = C1157z.f3959m;
                        if (m7903z instanceof C0913l) {
                        }
                        AbstractC1154w.m2361v0(arrayList22, (Iterable) m7903z);
                        arrayList = arrayList22;
                        c2094h2 = c2094h222;
                        if (it.hasNext()) {
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : arrayList) {
                                if (hashSet.add(((C2590r2) obj2).m4829a())) {
                                    arrayList3.add(obj2);
                                }
                            }
                            return arrayList3;
                        }
                    }
                }
            }
        }
        c2094h2 = new C2094H2(this, abstractC3097c);
        Object obj3 = c2094h2.f7597s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2094h2.f7599u;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:17|(3:18|19|20)|21|22|23|24|(4:29|(1:31)|32|(2:34|(1:36)(1:37))(3:38|39|(8:41|42|43|44|45|46|(10:48|21|22|23|24|(1:26)|29|(0)|32|(0)(0))|36)(1:56)))(1:28)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:41|(1:42)|43|44|45|46|(10:48|21|22|23|24|(1:26)|29|(0)|32|(0)(0))|36) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x016b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0163, code lost:
    
        r14 = r4;
        r3 = r6;
        r4 = r12;
        r6 = r2;
        r2 = r7;
        r7 = r5;
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0161, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0150 -> B:21:0x0157). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0170 -> B:23:0x0159). Please report as a decompilation issue!!! */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4568l(Media media, String str, int i8, AbstractC3097c abstractC3097c) {
        C2108I2 c2108i2;
        EnumC2975a enumC2975a;
        int i9;
        Media media2;
        String str2;
        int i10;
        String str3;
        List m7871M;
        Serializable m4567k;
        Collection collection;
        String str4;
        Media media3;
        int i11;
        int size;
        int i12;
        Iterator it;
        Media media4;
        C2108I2 c2108i22;
        String str5;
        String str6;
        int i13;
        Throwable th;
        Object m7903z;
        Throwable m1988a;
        C2604s2 c2604s2;
        C2382c4 c2382c4 = this;
        if (abstractC3097c instanceof C2108I2) {
            c2108i2 = (C2108I2) abstractC3097c;
            int i14 = c2108i2.f7644x;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c2108i2.f7644x = i14 - Integer.MIN_VALUE;
                Object obj = c2108i2.f7642v;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c2108i2.f7644x;
                C2152L4 c2152l4 = c2382c4.f8627k;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    int id = media.getId();
                    media2 = media;
                    c2108i2.f7636p = media2;
                    str2 = str;
                    c2108i2.f7637q = str2;
                    c2108i2.f7638r = "https://anikototv.to";
                    i10 = i8;
                    c2108i2.f7641u = i10;
                    c2108i2.f7644x = 1;
                    obj = c2152l4.m4294c(id, c2108i2, "anikoto-site");
                    if (obj != enumC2975a) {
                        str3 = "https://anikototv.to";
                    }
                }
                if (i9 == 1) {
                    int i15 = c2108i2.f7641u;
                    str3 = c2108i2.f7638r;
                    str2 = c2108i2.f7637q;
                    Media media5 = (Media) c2108i2.f7636p;
                    AbstractC4759u.m7881Y(obj);
                    i10 = i15;
                    media2 = media5;
                } else {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C2604s2 c2604s22 = (C2604s2) c2108i2.f7636p;
                            AbstractC4759u.m7881Y(obj);
                            return c2604s22;
                        }
                        int i16 = c2108i2.f7641u;
                        C2590r2 c2590r2 = c2108i2.f7640t;
                        Iterator it2 = (Iterator) c2108i2.f7639s;
                        String str7 = c2108i2.f7638r;
                        String str8 = c2108i2.f7637q;
                        Media media6 = (Media) c2108i2.f7636p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            m7903z = AbstractC4759u.m7903z(th);
                            C2590r2 c2590r22 = c2590r2;
                            it = it2;
                            str6 = str8;
                            media4 = media6;
                            c2108i22 = c2108i2;
                            str5 = str7;
                            i13 = i16;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            c2604s2 = (C2604s2) m7903z;
                            if (c2604s2 != null) {
                            }
                        }
                        m7903z = (C2604s2) obj;
                        C2590r2 c2590r222 = c2590r2;
                        it = it2;
                        str6 = str8;
                        media4 = media6;
                        c2108i22 = c2108i2;
                        str5 = str7;
                        i13 = i16;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null && (m1988a instanceof CancellationException)) {
                            throw m1988a;
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        c2604s2 = (C2604s2) m7903z;
                        if (c2604s2 != null) {
                            int id2 = media4.getId();
                            String m4829a = c2590r222.m4829a();
                            c2108i22.f7636p = c2604s2;
                            c2108i22.f7637q = null;
                            c2108i22.f7638r = null;
                            c2108i22.f7639s = null;
                            c2108i22.f7640t = null;
                            c2108i22.f7644x = 4;
                            return c2152l4.m4292a(id2, c2108i22, "anikoto-site", m4829a) == enumC2975a ? enumC2975a : c2604s2;
                        }
                        c2382c4 = this;
                        if (!it.hasNext()) {
                            return null;
                        }
                        C2590r2 c2590r23 = (C2590r2) it.next();
                        try {
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        String m4829a2 = c2590r23.m4829a();
                        c2108i22.f7636p = media4;
                        c2108i22.f7637q = str6;
                        c2108i22.f7638r = str5;
                        c2108i22.f7639s = it;
                        c2108i22.f7640t = c2590r23;
                        c2108i22.f7641u = i13;
                        c2108i22.f7644x = 3;
                        obj = c2382c4.m4569m(str5, m4829a2, media4, str6, i13, c2108i22);
                        if (obj != enumC2975a) {
                            media6 = media4;
                            i16 = i13;
                            c2590r2 = c2590r23;
                            str7 = str5;
                            c2108i2 = c2108i22;
                            str8 = str6;
                            it2 = it;
                            m7903z = (C2604s2) obj;
                            C2590r2 c2590r2222 = c2590r2;
                            it = it2;
                            str6 = str8;
                            media4 = media6;
                            c2108i22 = c2108i2;
                            str5 = str7;
                            i13 = i16;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            c2604s2 = (C2604s2) m7903z;
                            if (c2604s2 != null) {
                            }
                        }
                    }
                    i11 = c2108i2.f7641u;
                    collection = (Collection) c2108i2.f7639s;
                    str4 = c2108i2.f7638r;
                    str2 = c2108i2.f7637q;
                    media3 = (Media) c2108i2.f7636p;
                    AbstractC4759u.m7881Y(obj);
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(collection, (Iterable) obj);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    size = m2317c1.size();
                    i12 = 0;
                    while (i12 < size) {
                        Object obj2 = m2317c1.get(i12);
                        i12++;
                        if (hashSet.add(((C2590r2) obj2).m4829a())) {
                            arrayList.add(obj2);
                        }
                    }
                    it = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C2574q0(c2382c4, 3, media3)), 12).iterator();
                    media4 = media3;
                    c2108i22 = c2108i2;
                    str5 = str4;
                    str6 = str2;
                    i13 = i11;
                    if (!it.hasNext()) {
                    }
                }
                String str9 = (String) obj;
                m7871M = str9 == null ? AbstractC4759u.m7871M(new C2590r2(str9, AbstractC7056w.m12389G0(str9, '-', ' '))) : null;
                if (m7871M == null) {
                    m7871M = C1157z.f3959m;
                }
                List list = m7871M;
                c2108i2.f7636p = media2;
                c2108i2.f7637q = str2;
                c2108i2.f7638r = str3;
                c2108i2.f7639s = list;
                c2108i2.f7641u = i10;
                c2108i2.f7644x = 2;
                m4567k = c2382c4.m4567k(str3, media2, c2108i2);
                if (m4567k != enumC2975a) {
                    String str10 = str3;
                    collection = list;
                    obj = m4567k;
                    str4 = str10;
                    media3 = media2;
                    i11 = i10;
                    ArrayList m2317c12 = AbstractC1147p.m2317c1(collection, (Iterable) obj);
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    size = m2317c12.size();
                    i12 = 0;
                    while (i12 < size) {
                    }
                    it = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList2, new C2574q0(c2382c4, 3, media3)), 12).iterator();
                    media4 = media3;
                    c2108i22 = c2108i2;
                    str5 = str4;
                    str6 = str2;
                    i13 = i11;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
        c2108i2 = new C2108I2(c2382c4, abstractC3097c);
        Object obj3 = c2108i2.f7642v;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c2108i2.f7644x;
        C2152L4 c2152l42 = c2382c4.f8627k;
        if (i9 != 0) {
        }
        String str92 = (String) obj3;
        if (str92 == null) {
        }
        if (m7871M == null) {
        }
        List list2 = m7871M;
        c2108i2.f7636p = media2;
        c2108i2.f7637q = str2;
        c2108i2.f7638r = str3;
        c2108i2.f7639s = list2;
        c2108i2.f7641u = i10;
        c2108i2.f7644x = 2;
        m4567k = c2382c4.m4567k(str3, media2, c2108i2);
        if (m4567k != enumC2975a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0184, code lost:
    
        if (r5.equals("1") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02cd, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r3) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x02f0, code lost:
    
        if (r3 == r7) goto L130;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0113  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4569m(String str, String str2, Media media, String str3, int i8, AbstractC3097c abstractC3097c) {
        C2122J2 c2122j2;
        Object obj;
        Object obj2;
        int i9;
        String str4;
        int i10;
        String str5;
        String str6;
        Media media2;
        C7045l m12323b;
        String str7;
        Media media3;
        String str8;
        C11869z c11869z;
        String str9;
        String str10;
        Object obj3;
        C11869z c11869z2;
        Object obj4;
        List m12199B0;
        String str11;
        Object obj5;
        if (abstractC3097c instanceof C2122J2) {
            c2122j2 = (C2122J2) abstractC3097c;
            int i11 = c2122j2.f7692w;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2122j2.f7692w = i11 - Integer.MIN_VALUE;
                obj = c2122j2.f7690u;
                obj2 = EnumC2975a.f10724m;
                i9 = c2122j2.f7692w;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str12 = str + "/watch/" + str2 + "/ep-" + i8;
                    java.util.Map m16471y = AbstractC10303E.m16471y("Referer", AbstractC5147m.m8442m(str, "/"));
                    c2122j2.f7685p = str;
                    c2122j2.f7686q = media;
                    c2122j2.f7687r = str3;
                    c2122j2.f7688s = str12;
                    c2122j2.f7689t = i8;
                    c2122j2.f7692w = 1;
                    Object m4553F = m4553F(c2122j2, str12, m16471y);
                    if (m4553F != obj2) {
                        str4 = str;
                        i10 = i8;
                        str5 = str12;
                        obj = m4553F;
                        str6 = str3;
                        media2 = media;
                    }
                    return obj2;
                }
                if (i9 != 1) {
                    if (i9 == 2) {
                        i10 = c2122j2.f7689t;
                        str5 = c2122j2.f7688s;
                        str6 = c2122j2.f7687r;
                        media3 = (Media) c2122j2.f7686q;
                        str8 = c2122j2.f7685p;
                        AbstractC4759u.m7881Y(obj);
                        c11869z = !(obj instanceof C11869z) ? (C11869z) obj : null;
                        if (c11869z != null) {
                            String m4527G = m4527G(c11869z);
                            Integer idMal = media3.getIdMal();
                            String num = idMal != null ? idMal.toString() : null;
                            String str13 = AbstractC5444k.m9023c(str6, "dub") ? "data-dub" : "data-sub";
                            C7047n c7047n = AbstractC2410e4.f8734h;
                            ArrayList arrayList = new ArrayList();
                            Matcher matcher = c7047n.f28388m.matcher(m4527G);
                            while (matcher.find()) {
                                String group = matcher.group();
                                C7047n c7047n2 = AbstractC2017B9.f7277a;
                                AbstractC5444k.m9025e(group);
                                Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC2017B9.m4164d(group, "data-num"));
                                Integer m12394L02 = AbstractC7056w.m12394L0(AbstractC2017B9.m4164d(group, "data-slug"));
                                if ((m12394L0 != null && m12394L0.intValue() == i10) || (m12394L02 != null && m12394L02.intValue() == i10)) {
                                    String m4164d = AbstractC2017B9.m4164d(group, str13);
                                    if (!AbstractC7049p.m12354c1(m4164d)) {
                                    }
                                    if (group == null) {
                                        arrayList.add(group);
                                    }
                                }
                                group = null;
                                if (group == null) {
                                }
                            }
                            if (num != null) {
                                int size = arrayList.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= size) {
                                        obj3 = null;
                                        break;
                                    }
                                    obj3 = arrayList.get(i12);
                                    i12++;
                                    if (AbstractC2017B9.m4164d((String) obj3, "data-mal").equals(num)) {
                                        break;
                                    }
                                }
                                str9 = (String) obj3;
                            } else {
                                str9 = (String) AbstractC1147p.m2301M0(arrayList);
                            }
                            if (str9 != null) {
                                String m4164d2 = AbstractC2017B9.m4164d(str9, "data-ids");
                                if (AbstractC7049p.m12354c1(m4164d2)) {
                                    m4164d2 = null;
                                }
                                if (m4164d2 != null) {
                                    String m8428G = AbstractC5147m.m8428G(str8, "/ajax/server/list?servers=", m4525A(m4164d2));
                                    java.util.Map m4538a0 = m4538a0(str5);
                                    c2122j2.f7685p = str8;
                                    c2122j2.f7686q = str6;
                                    c2122j2.f7687r = str5;
                                    c2122j2.f7688s = null;
                                    c2122j2.f7692w = 3;
                                    obj = m4551D(m8428G, m4538a0, c2122j2);
                                    if (obj != obj2) {
                                        str10 = str8;
                                        if (!(obj instanceof C11869z)) {
                                        }
                                        if (c11869z2 != null) {
                                        }
                                    }
                                    return obj2;
                                }
                            }
                        }
                        return null;
                    }
                    if (i9 != 3) {
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str10 = c2122j2.f7685p;
                        AbstractC4759u.m7881Y(obj);
                        C11869z c11869z3 = obj instanceof C11869z ? (C11869z) obj : null;
                        if (c11869z3 != null) {
                            Object obj6 = c11869z3.get("result");
                            C11869z c11869z4 = obj6 instanceof C11869z ? (C11869z) obj6 : null;
                            if (c11869z4 != null) {
                                c11869z3 = c11869z4;
                            }
                            String m4534V = m4534V("url", c11869z3);
                            if (m4534V != null) {
                                String m8442m = AbstractC5147m.m8442m(str10, "/");
                                Object obj7 = c11869z3.get("skip_data");
                                C11869z c11869z5 = obj7 instanceof C11869z ? (C11869z) obj7 : null;
                                C0911j m4545n = m4545n("intro", c11869z5);
                                C0911j m4545n2 = m4545n("outro", c11869z5);
                                Object obj8 = m4545n.f3269n;
                                Object obj9 = m4545n.f3268m;
                                Object obj10 = m4545n2.f3269n;
                                Object obj11 = m4545n2.f3268m;
                                return new C2604s2(m4534V, m8442m, (obj9 == null && obj8 == null && obj11 == null && obj10 == null) ? null : new SkipTimes((Double) obj9, (Double) obj8, (Double) obj11, (Double) obj10, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null));
                            }
                        }
                        return null;
                    }
                    String str14 = c2122j2.f7687r;
                    String str15 = (String) c2122j2.f7686q;
                    String str16 = c2122j2.f7685p;
                    AbstractC4759u.m7881Y(obj);
                    str5 = str14;
                    str10 = str16;
                    str6 = str15;
                    c11869z2 = !(obj instanceof C11869z) ? (C11869z) obj : null;
                    if (c11869z2 != null) {
                        String m4527G2 = m4527G(c11869z2);
                        C7047n c7047n3 = AbstractC2410e4.f8727a;
                        AbstractC5444k.m9028h(m4527G2, "html");
                        AbstractC5444k.m9028h(str6, "audio");
                        List m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC2410e4.f8732f, m4527G2), new C2394d2(11)));
                        if (m12199B02.isEmpty()) {
                            m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC2410e4.f8733g, m4527G2), new C2394d2(12)));
                        } else {
                            Iterator it = m12199B02.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj4 = null;
                                    break;
                                }
                                obj4 = it.next();
                                if (AbstractC7056w.m12384B0(AbstractC7049p.m12333E1((String) ((C0911j) obj4).f3268m).toString(), str6, true)) {
                                    break;
                                }
                            }
                            C0911j c0911j = (C0911j) obj4;
                            if (c0911j != null) {
                                m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC2410e4.f8733g, (String) c0911j.f3269n), new C2394d2(12)));
                            }
                            str11 = null;
                            if (str11 != null) {
                                String m8428G2 = AbstractC5147m.m8428G(str10, "/ajax/server?get=", m4525A(str11));
                                java.util.Map m4538a02 = m4538a0(str5);
                                c2122j2.f7685p = str10;
                                c2122j2.f7686q = null;
                                c2122j2.f7687r = null;
                                c2122j2.f7692w = 4;
                                obj = m4551D(m8428G2, m4538a02, c2122j2);
                            }
                        }
                        Iterator it2 = m12199B0.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj5 = null;
                                break;
                            }
                            obj5 = it2.next();
                            String str17 = (String) obj5;
                            if (AbstractC2017B9.m4164d(str17, "data-sv-id").equalsIgnoreCase("e54") || AbstractC7049p.m12340O0(str17, "Vidstream", true)) {
                                break;
                            }
                        }
                        String str18 = (String) obj5;
                        if (str18 == null) {
                            str18 = (String) AbstractC1147p.m2301M0(m12199B0);
                        }
                        if (str18 != null) {
                            str11 = AbstractC2017B9.m4164d(str18, "data-link-id");
                        }
                        str11 = null;
                        if (str11 != null) {
                        }
                    }
                    return null;
                }
                i10 = c2122j2.f7689t;
                str5 = c2122j2.f7688s;
                str6 = c2122j2.f7687r;
                media2 = (Media) c2122j2.f7686q;
                str4 = c2122j2.f7685p;
                AbstractC4759u.m7881Y(obj);
                EnumC7048o enumC7048o = EnumC7048o.f28389n;
                m12323b = AbstractC8939a.m14909c("data-anime-id=[\"'](\\d+)[\"']").m12323b((String) obj, 0);
                if (m12323b != null && (str7 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                    String m8428G3 = AbstractC5147m.m8428G(str4, "/ajax/episode/list/", str7);
                    java.util.Map m4538a03 = m4538a0(str5);
                    c2122j2.f7685p = str4;
                    c2122j2.f7686q = media2;
                    c2122j2.f7687r = str6;
                    c2122j2.f7688s = str5;
                    c2122j2.f7689t = i10;
                    c2122j2.f7692w = 2;
                    obj = m4551D(m8428G3, m4538a03, c2122j2);
                    if (obj != obj2) {
                        media3 = media2;
                        str8 = str4;
                        if (!(obj instanceof C11869z)) {
                        }
                        if (c11869z != null) {
                        }
                    }
                    return obj2;
                }
                return null;
            }
        }
        c2122j2 = new C2122J2(this, abstractC3097c);
        obj = c2122j2.f7690u;
        obj2 = EnumC2975a.f10724m;
        i9 = c2122j2.f7692w;
        if (i9 != 0) {
        }
        EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
        m12323b = AbstractC8939a.m14909c("data-anime-id=[\"'](\\d+)[\"']").m12323b((String) obj, 0);
        if (m12323b != null) {
            String m8428G32 = AbstractC5147m.m8428G(str4, "/ajax/episode/list/", str7);
            java.util.Map m4538a032 = m4538a0(str5);
            c2122j2.f7685p = str4;
            c2122j2.f7686q = media2;
            c2122j2.f7687r = str6;
            c2122j2.f7688s = str5;
            c2122j2.f7689t = i10;
            c2122j2.f7692w = 2;
            obj = m4551D(m8428G32, m4538a032, c2122j2);
            if (obj != obj2) {
            }
            return obj2;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r8 != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4570o(Media media, AbstractC3097c abstractC3097c) {
        C2136K2 c2136k2;
        int i8;
        C2382c4 c2382c4;
        if (abstractC3097c instanceof C2136K2) {
            c2136k2 = (C2136K2) abstractC3097c;
            int i9 = c2136k2.f7732s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2136k2.f7732s = i9 - Integer.MIN_VALUE;
                Object obj = c2136k2.f7730q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2136k2.f7732s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2136k2.f7729p = this;
                    c2136k2.f7732s = 1;
                    obj = m4561S("animegg", media, new C2150L2(this, null), c2136k2);
                    if (obj != enumC2975a) {
                        c2382c4 = this;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    C2328Y4 m4163c = AbstractC2017B9.m4163c((String) obj);
                    if (m4163c.m4471c().isEmpty() && m4163c.m4470b().isEmpty()) {
                        throw new IllegalStateException("AnimeGG returned no episode catalog");
                    }
                    return m4163c;
                }
                c2382c4 = c2136k2.f7729p;
                AbstractC4759u.m7881Y(obj);
                c2136k2.f7729p = null;
                c2136k2.f7732s = 2;
                obj = c2382c4.m4553F(c2136k2, "https://www.animegg.org/series/" + obj, C1119A.f3913m);
            }
        }
        c2136k2 = new C2136K2(this, abstractC3097c);
        Object obj2 = c2136k2.f7730q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2136k2.f7732s;
        if (i8 != 0) {
        }
        c2136k2.f7729p = null;
        c2136k2.f7732s = 2;
        obj2 = c2382c4.m4553F(c2136k2, "https://www.animegg.org/series/" + obj2, C1119A.f3913m);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:55|56|57|58|59|60|(18:63|16|17|18|(1:20)|24|(0)|27|(1:28)|31|32|(1:33)|36|37|(1:39)|96|42|(0)(1:44))|62) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00a8, code lost:
    
        if (r7 == r6) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01db, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01dc, code lost:
    
        r14 = r8;
        r8 = r11;
        r11 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02d9, code lost:
    
        if (p311j5.AbstractC8939a.m14909c("<iframe\\b[^>]*src=[\"'][^\"']+[\"']").m12322a(r0) == false) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x013d A[EDGE_INSN: B:118:0x013d->B:119:0x013d BREAK  A[LOOP:3: B:108:0x00d5->B:125:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[LOOP:3: B:108:0x00d5->B:125:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x013b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0210 A[LOOP:0: B:28:0x020a->B:30:0x0210, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0263 A[LOOP:1: B:33:0x025d->B:35:0x0263, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01cf -> B:16:0x01d6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01e8 -> B:18:0x01ec). Please report as a decompilation issue!!! */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4571p(Media media, String str, int i8, AbstractC3097c abstractC3097c) {
        C2164M2 c2164m2;
        EnumC2975a enumC2975a;
        int i9;
        String str2;
        String str3;
        int i10;
        Object m4561S;
        Object m4553F;
        String str4;
        Matcher matcher;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer m12394L0;
        String str9;
        List arrayList;
        Iterator it;
        int i11;
        Throwable th;
        int i12;
        Iterator it2;
        Throwable th2;
        Object m7903z;
        Throwable m1988a;
        Iterator it3;
        Iterator it4;
        boolean z8;
        C2382c4 c2382c4 = this;
        int i13 = 1;
        if (abstractC3097c instanceof C2164M2) {
            c2164m2 = (C2164M2) abstractC3097c;
            int i14 = c2164m2.f7879y;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c2164m2.f7879y = i14 - Integer.MIN_VALUE;
                Object obj = c2164m2.f7877w;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c2164m2.f7879y;
                Throwable th3 = null;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    str2 = str;
                    c2164m2.f7870p = str2;
                    str3 = "https://www.animegg.org";
                    c2164m2.f7871q = "https://www.animegg.org";
                    i10 = i8;
                    c2164m2.f7875u = i10;
                    c2164m2.f7879y = 1;
                    m4561S = c2382c4.m4561S("animegg", media, new C2150L2(c2382c4, null), c2164m2);
                } else if (i9 == 1) {
                    i10 = c2164m2.f7875u;
                    str3 = (String) c2164m2.f7871q;
                    String str10 = c2164m2.f7870p;
                    AbstractC4759u.m7881Y(obj);
                    m4561S = obj;
                    str2 = str10;
                } else {
                    if (i9 == 2) {
                        i10 = c2164m2.f7875u;
                        str3 = (String) c2164m2.f7871q;
                        str4 = c2164m2.f7870p;
                        AbstractC4759u.m7881Y(obj);
                        matcher = AbstractC2410e4.f8735i.f28388m.matcher((String) obj);
                        while (true) {
                            if (matcher.find()) {
                                str5 = null;
                                break;
                            }
                            String group = matcher.group(1);
                            if (group == null) {
                                group = "";
                            }
                            if (AbstractC7049p.m12340O0(group, "anm_det_pop", false)) {
                                C7045l m12323b = AbstractC2410e4.f8736j.m12323b(group, 0);
                                if (m12323b != null && (str8 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null && (m12394L0 = AbstractC7056w.m12394L0(str8)) != null) {
                                    if (m12394L0.intValue() != i10) {
                                        str5 = null;
                                    } else {
                                        C7045l m12323b2 = AbstractC2410e4.f8737k.m12323b(group, 0);
                                        if (m12323b2 != null) {
                                            String m12338J1 = AbstractC7049p.m12338J1(AbstractC2017B9.m4164d(m12323b2.m12319c(), "href"), '/');
                                            str5 = AbstractC7049p.m12376y1('#', m12338J1, m12338J1);
                                        }
                                    }
                                    if (str5 == null) {
                                        break;
                                    }
                                }
                            }
                            str5 = null;
                            if (str5 == null) {
                            }
                        }
                        if (str5 != null) {
                            throw new IllegalStateException(AbstractC0165m.m414z("AnimeGG episode ", i10, " was not found"));
                        }
                        String m8428G = AbstractC5147m.m8428G(str3, "/", str5);
                        java.util.Map m16471y = AbstractC10303E.m16471y("Referer", str3);
                        c2164m2.f7870p = str4;
                        c2164m2.f7871q = str3;
                        c2164m2.f7879y = 3;
                        obj = c2382c4.m4553F(c2164m2, m8428G, m16471y);
                        if (obj != enumC2975a) {
                            str6 = str3;
                            str7 = str4;
                            EnumC7048o enumC7048o = EnumC7048o.f28389n;
                            List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14909c("<a\\b[^>]*data-toggle=[\"']tab[\"'][^>]*>"), (String) obj), new C1995A1(str7, i13)));
                            str9 = str6;
                            arrayList = new ArrayList();
                            it = AbstractC1147p.m2326l1(m12199B0, 4).iterator();
                            i11 = 0;
                            if (!it.hasNext()) {
                            }
                        }
                        return enumC2975a;
                    }
                    if (i9 == 3) {
                        str6 = (String) c2164m2.f7871q;
                        str7 = c2164m2.f7870p;
                        AbstractC4759u.m7881Y(obj);
                        EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
                        List m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14909c("<a\\b[^>]*data-toggle=[\"']tab[\"'][^>]*>"), (String) obj), new C1995A1(str7, i13)));
                        str9 = str6;
                        arrayList = new ArrayList();
                        it = AbstractC1147p.m2326l1(m12199B02, 4).iterator();
                        i11 = 0;
                        if (!it.hasNext()) {
                        }
                    } else {
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i11 = c2164m2.f7876v;
                        int i15 = c2164m2.f7875u;
                        String str11 = c2164m2.f7874t;
                        String str12 = c2164m2.f7873s;
                        Iterator it5 = c2164m2.f7872r;
                        arrayList = (List) c2164m2.f7871q;
                        str9 = c2164m2.f7870p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            th = null;
                            it2 = it5;
                            i12 = 2;
                        } catch (Throwable th4) {
                            th2 = th4;
                            th = null;
                            it2 = it5;
                            i12 = 2;
                            m7903z = AbstractC4759u.m7903z(th2);
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            String str13 = (String) m7903z;
                            List m4168h = AbstractC2017B9.m4168h(str13);
                            it3 = m4168h.iterator();
                            while (it3.hasNext()) {
                            }
                            List list = arrayList;
                            C2164M2 c2164m22 = c2164m2;
                            EnumC7048o enumC7048o3 = EnumC7048o.f28389n;
                            List m12199B03 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("file:\\s*[\"']([^\"']+\\.mp4[^\"']*)[\"']"), str13), new C2394d2(4)));
                            it4 = m12199B03.iterator();
                            while (it4.hasNext()) {
                            }
                            if (m4168h.isEmpty()) {
                            }
                            C7047n c7047n = AbstractC2410e4.f8727a;
                            if (!z8) {
                            }
                            list.add(m4533U(str11, "embed", AbstractC5147m.m8442m(str12, " embed"), str11, !list.isEmpty() && i11 == 0));
                            c2382c4 = this;
                            arrayList = list;
                            c2164m2 = c2164m22;
                            i11 = i15;
                            it = it2;
                            th3 = th;
                            if (!it.hasNext()) {
                            }
                        }
                        try {
                        } catch (Throwable th5) {
                            th2 = th5;
                            m7903z = AbstractC4759u.m7903z(th2);
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            String str132 = (String) m7903z;
                            List m4168h2 = AbstractC2017B9.m4168h(str132);
                            it3 = m4168h2.iterator();
                            while (it3.hasNext()) {
                            }
                            List list2 = arrayList;
                            C2164M2 c2164m222 = c2164m2;
                            EnumC7048o enumC7048o32 = EnumC7048o.f28389n;
                            List m12199B032 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("file:\\s*[\"']([^\"']+\\.mp4[^\"']*)[\"']"), str132), new C2394d2(4)));
                            it4 = m12199B032.iterator();
                            while (it4.hasNext()) {
                            }
                            if (m4168h2.isEmpty()) {
                            }
                            C7047n c7047n2 = AbstractC2410e4.f8727a;
                            if (!z8) {
                            }
                            list2.add(m4533U(str11, "embed", AbstractC5147m.m8442m(str12, " embed"), str11, !list2.isEmpty() && i11 == 0));
                            c2382c4 = this;
                            arrayList = list2;
                            c2164m2 = c2164m222;
                            i11 = i15;
                            it = it2;
                            th3 = th;
                            if (!it.hasNext()) {
                            }
                        }
                        m7903z = (String) obj;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null && (m1988a instanceof CancellationException)) {
                            throw m1988a;
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = "";
                        }
                        String str1322 = (String) m7903z;
                        List m4168h22 = AbstractC2017B9.m4168h(str1322);
                        it3 = m4168h22.iterator();
                        while (it3.hasNext()) {
                            List list3 = arrayList;
                            arrayList.add(m4533U(AbstractC2017B9.m4161a(str9, (String) it3.next()), "hls", str12, str11, list3.isEmpty()));
                            arrayList = list3;
                            c2164m2 = c2164m2;
                        }
                        List list22 = arrayList;
                        C2164M2 c2164m2222 = c2164m2;
                        EnumC7048o enumC7048o322 = EnumC7048o.f28389n;
                        List m12199B0322 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("file:\\s*[\"']([^\"']+\\.mp4[^\"']*)[\"']"), str1322), new C2394d2(4)));
                        it4 = m12199B0322.iterator();
                        while (it4.hasNext()) {
                            list22.add(m4533U(AbstractC2017B9.m4161a(str9, (String) it4.next()), "video", str12, str11, list22.isEmpty()));
                            m12199B0322 = m12199B0322;
                        }
                        z8 = m4168h22.isEmpty() || !m12199B0322.isEmpty();
                        C7047n c7047n22 = AbstractC2410e4.f8727a;
                        if (!z8) {
                            if (!AbstractC7049p.m12354c1(str1322)) {
                                EnumC7048o enumC7048o4 = EnumC7048o.f28389n;
                                Pattern compile = Pattern.compile("\\b(?:var|let|const)\\s+videoSources\\s*=\\s*\\[\\s*]\\s*;?", C2792A.m5099a(i12));
                                AbstractC5444k.m9027g(compile, "compile(...)");
                                if (!compile.matcher(str1322).find()) {
                                    if (!AbstractC7049p.m12340O0(str1322, "jwplayer", true)) {
                                    }
                                }
                            }
                            c2382c4 = this;
                            arrayList = list22;
                            c2164m2 = c2164m2222;
                            i11 = i15;
                            it = it2;
                            th3 = th;
                            if (!it.hasNext()) {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : arrayList) {
                                    if (hashSet.add(((StreamItem) obj2).getUrl())) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                return new SourcesResult(arrayList2, C1157z.f3959m, null, null, 0L, 16, null);
                            }
                            Object next = it.next();
                            int i16 = i11 + 1;
                            if (i11 < 0) {
                                Throwable th6 = th3;
                                AbstractC1148q.m2353p0();
                                throw th6;
                            }
                            C0911j c0911j = (C0911j) next;
                            String str14 = (String) c0911j.f3268m;
                            th = th3;
                            String str15 = (String) c0911j.f3269n;
                            String m8428G2 = AbstractC5147m.m8428G(str9, "/embed/", str14);
                            try {
                            } catch (Throwable th7) {
                                th2 = th7;
                                i12 = 2;
                            }
                            java.util.Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("Referer", str9));
                            c2164m2.f7870p = str9;
                            c2164m2.f7871q = arrayList;
                            c2164m2.f7872r = it;
                            c2164m2.f7873s = str15;
                            c2164m2.f7874t = m8428G2;
                            c2164m2.f7875u = i16;
                            c2164m2.f7876v = i11;
                            i12 = 2;
                            c2164m2.f7879y = 4;
                            obj = c2382c4.m4553F(c2164m2, m8428G2, m2225d0);
                            if (obj != enumC2975a) {
                                str12 = str15;
                                it2 = it;
                                i15 = i16;
                                str11 = m8428G2;
                                m7903z = (String) obj;
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a == null) {
                                }
                                if (m7903z instanceof C0913l) {
                                }
                                String str13222 = (String) m7903z;
                                List m4168h222 = AbstractC2017B9.m4168h(str13222);
                                it3 = m4168h222.iterator();
                                while (it3.hasNext()) {
                                }
                                List list222 = arrayList;
                                C2164M2 c2164m22222 = c2164m2;
                                EnumC7048o enumC7048o3222 = EnumC7048o.f28389n;
                                List m12199B03222 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("file:\\s*[\"']([^\"']+\\.mp4[^\"']*)[\"']"), str13222), new C2394d2(4)));
                                it4 = m12199B03222.iterator();
                                while (it4.hasNext()) {
                                }
                                if (m4168h222.isEmpty()) {
                                }
                                C7047n c7047n222 = AbstractC2410e4.f8727a;
                                if (!z8) {
                                }
                            }
                            return enumC2975a;
                        }
                        list222.add(m4533U(str11, "embed", AbstractC5147m.m8442m(str12, " embed"), str11, !list222.isEmpty() && i11 == 0));
                        c2382c4 = this;
                        arrayList = list222;
                        c2164m2 = c2164m22222;
                        i11 = i15;
                        it = it2;
                        th3 = th;
                        if (!it.hasNext()) {
                        }
                    }
                }
                String m8428G3 = AbstractC5147m.m8428G(str3, "/series/", (String) m4561S);
                c2164m2.f7870p = str2;
                c2164m2.f7871q = str3;
                c2164m2.f7875u = i10;
                c2164m2.f7879y = 2;
                m4553F = c2382c4.m4553F(c2164m2, m8428G3, C1119A.f3913m);
                if (m4553F != enumC2975a) {
                    str4 = str2;
                    obj = m4553F;
                    matcher = AbstractC2410e4.f8735i.f28388m.matcher((String) obj);
                    while (true) {
                        if (matcher.find()) {
                        }
                    }
                    if (str5 != null) {
                    }
                }
                return enumC2975a;
            }
        }
        c2164m2 = new C2164M2(c2382c4, abstractC3097c);
        Object obj3 = c2164m2.f7877w;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c2164m2.f7879y;
        Throwable th32 = null;
        if (i9 != 0) {
        }
        String m8428G32 = AbstractC5147m.m8428G(str3, "/series/", (String) m4561S);
        c2164m2.f7870p = str2;
        c2164m2.f7871q = str3;
        c2164m2.f7875u = i10;
        c2164m2.f7879y = 2;
        m4553F = c2382c4.m4553F(c2164m2, m8428G32, C1119A.f3913m);
        if (m4553F != enumC2975a) {
        }
        return enumC2975a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x01bb, code lost:
    
        if (r0 == r5) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02f8  */
    /* JADX WARN: Type inference failed for: r18v1, types: [com.anilili.data.model.SubtitleItem] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x01bb -> B:15:0x01be). Please report as a decompilation issue!!! */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4572q(Media media, String str, int i8, AbstractC3097c abstractC3097c) {
        C2178N2 c2178n2;
        Object obj;
        EnumC2975a enumC2975a;
        int i9;
        char c6;
        String str2;
        String str3;
        int i10;
        String str4;
        String str5;
        C6901l c6901l;
        List arrayList;
        List arrayList2;
        Iterator it;
        int i11;
        Throwable th;
        Object m7903z;
        Iterable iterable;
        String str6;
        Throwable subtitleItem;
        Object c0911j;
        C2382c4 c2382c4 = this;
        if (abstractC3097c instanceof C2178N2) {
            c2178n2 = (C2178N2) abstractC3097c;
            int i12 = c2178n2.f7932y;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c2178n2.f7932y = i12 - Integer.MIN_VALUE;
                obj = c2178n2.f7930w;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c2178n2.f7932y;
                Throwable th2 = null;
                int i13 = 3;
                if (i9 != 0) {
                    c6 = 0;
                    AbstractC4759u.m7881Y(obj);
                    c2178n2.f7923p = str;
                    c2178n2.f7924q = "https://anineko.to";
                    c2178n2.f7928u = i8;
                    c2178n2.f7932y = 1;
                    Object m4561S = c2382c4.m4561S("anineko", media, new C2688y2(c2382c4, null), c2178n2);
                    if (m4561S != enumC2975a) {
                        str2 = str;
                        obj = m4561S;
                        str3 = "https://anineko.to";
                        i10 = i8;
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    c6 = 0;
                    i10 = c2178n2.f7928u;
                    str3 = (String) c2178n2.f7924q;
                    str2 = c2178n2.f7923p;
                    AbstractC4759u.m7881Y(obj);
                } else if (i9 == 2) {
                    c6 = 0;
                    str4 = (String) c2178n2.f7924q;
                    str5 = c2178n2.f7923p;
                    AbstractC4759u.m7881Y(obj);
                    ArrayList arrayList3 = new ArrayList();
                    EnumC7048o enumC7048o = EnumC7048o.f28389n;
                    c6901l = new C6901l(C7047n.m12321c(AbstractC8939a.m14909c("<div\\b[^>]*class=[\"'][^\"']*nv-server-grid[^\"']*[\"'][^>]*data-id=[\"']([^\"']+)[\"'][^>]*>([\\s\\S]*?)(?=<div\\b[^>]*class=[\"'][^\"']*nv-server-grid|$)"), (String) obj));
                    while (c6901l.hasNext()) {
                        C7045l c7045l = (C7045l) c6901l.next();
                        if ((AbstractC7049p.m12340O0((CharSequence) ((C1127I) c7045l.m12317a()).get(1), "dub", true) ? "dub" : "sub").equals(str5)) {
                            EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
                            C6901l c6901l2 = new C6901l(C7047n.m12321c(AbstractC8939a.m14909c("data-video=[\"']([^\"']+)[\"']"), (CharSequence) ((C1127I) c7045l.m12317a()).get(2)));
                            while (c6901l2.hasNext()) {
                                C7045l c7045l2 = (C7045l) c6901l2.next();
                                C7047n c7047n = AbstractC2017B9.f7277a;
                                arrayList3.add(AbstractC2017B9.m4166f((String) ((C1127I) c7045l2.m12317a()).get(1)));
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    it = AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList3), 4).iterator();
                    i11 = 0;
                    if (!it.hasNext()) {
                    }
                } else {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = c2178n2.f7929v;
                    int i14 = c2178n2.f7928u;
                    String str7 = c2178n2.f7927t;
                    it = c2178n2.f7926s;
                    arrayList2 = c2178n2.f7925r;
                    arrayList = (List) c2178n2.f7924q;
                    c6 = 0;
                    str4 = c2178n2.f7923p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        th = null;
                    } catch (Throwable th3) {
                        th = th2;
                        m7903z = AbstractC4759u.m7903z(th3);
                    }
                    try {
                    } catch (Throwable th4) {
                        m7903z = AbstractC4759u.m7903z(th4);
                    }
                    m7903z = (String) obj;
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null && (m1988a instanceof CancellationException)) {
                        throw m1988a;
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = "";
                    }
                    Iterator it2 = AbstractC2017B9.m4168h((String) m7903z).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(m4533U((String) it2.next(), "hls", "AniNeko", str7, arrayList.isEmpty()));
                        it2 = it2;
                        str4 = str4;
                    }
                    String str8 = str4;
                    List list = arrayList2;
                    String m12373v1 = AbstractC7049p.m12373v1('?', str7, "");
                    if (AbstractC7049p.m12354c1(m12373v1)) {
                        iterable = C1157z.f3959m;
                    } else {
                        char[] cArr = new char[1];
                        cArr[c6] = '&';
                        int i15 = 6;
                        int i16 = 0;
                        List m12369r1 = AbstractC7049p.m12369r1(m12373v1, cArr, 0, 6);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it3 = m12369r1.iterator();
                        while (it3.hasNext()) {
                            String str9 = (String) it3.next();
                            Iterator it4 = it3;
                            int m12351Z0 = AbstractC7049p.m12351Z0(str9, '=', i16, i15);
                            if (m12351Z0 <= 0) {
                                c0911j = th;
                            } else {
                                String substring = str9.substring(i16, m12351Z0);
                                AbstractC5444k.m9027g(substring, "substring(...)");
                                String substring2 = str9.substring(m12351Z0 + 1);
                                AbstractC5444k.m9027g(substring2, "substring(...)");
                                c0911j = new C0911j(substring, substring2);
                            }
                            if (c0911j != null) {
                                arrayList4.add(c0911j);
                            }
                            it3 = it4;
                            i15 = 6;
                            i16 = 0;
                        }
                        java.util.Map m2232k0 = AbstractC1125G.m2232k0(arrayList4);
                        ArrayList arrayList5 = new ArrayList();
                        int size = arrayList4.size();
                        int i17 = 0;
                        while (i17 < size) {
                            Object obj2 = arrayList4.get(i17);
                            i17++;
                            ArrayList arrayList6 = arrayList4;
                            C0911j c0911j2 = (C0911j) obj2;
                            C2178N2 c2178n22 = c2178n2;
                            String str10 = (String) c0911j2.f3268m;
                            String str11 = (String) c0911j2.f3269n;
                            EnumC2975a enumC2975a2 = enumC2975a;
                            int i18 = i11;
                            if (AbstractC7056w.m12391I0(str11, "http", false)) {
                                if (AbstractC5444k.m9023c(str10, "sub")) {
                                    str6 = "English";
                                } else if (AbstractC7056w.m12391I0(str10, "caption", false)) {
                                    str6 = (String) m2232k0.get("sub".concat(AbstractC7049p.m12363l1(str10, "caption")));
                                    if (str6 == null) {
                                        str6 = "Subtitle";
                                    }
                                }
                                String str12 = str6;
                                subtitleItem = new SubtitleItem(str11, str12, m4528H(str12), (String) null, (String) null, (java.util.Map) null, 56, (AbstractC5439f) null);
                                if (subtitleItem == null) {
                                    arrayList5.add(subtitleItem);
                                }
                                arrayList4 = arrayList6;
                                c2178n2 = c2178n22;
                                enumC2975a = enumC2975a2;
                                i11 = i18;
                            }
                            subtitleItem = th;
                            if (subtitleItem == null) {
                            }
                            arrayList4 = arrayList6;
                            c2178n2 = c2178n22;
                            enumC2975a = enumC2975a2;
                            i11 = i18;
                        }
                        iterable = arrayList5;
                    }
                    C2178N2 c2178n23 = c2178n2;
                    EnumC2975a enumC2975a3 = enumC2975a;
                    int i19 = i11;
                    AbstractC1154w.m2361v0(list, iterable);
                    arrayList.add(m4533U(str7, "embed", "AniNeko embed", str7, arrayList.isEmpty() && i19 == 0));
                    c2382c4 = this;
                    str4 = str8;
                    c2178n2 = c2178n23;
                    th2 = th;
                    i11 = i14;
                    enumC2975a = enumC2975a3;
                    i13 = 3;
                    c6 = 0;
                    if (!it.hasNext()) {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj3 : arrayList) {
                            if (hashSet.add(((StreamItem) obj3).getUrl())) {
                                arrayList7.add(obj3);
                            }
                        }
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj4 : arrayList2) {
                            if (hashSet2.add(((SubtitleItem) obj4).getUrl())) {
                                arrayList8.add(obj4);
                            }
                        }
                        return new SourcesResult(arrayList7, arrayList8, null, null, 0L, 16, null);
                    }
                    Object next = it.next();
                    i14 = i11 + 1;
                    if (i11 < 0) {
                        Throwable th5 = th2;
                        AbstractC1148q.m2353p0();
                        throw th5;
                    }
                    str7 = (String) next;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str4);
                    th = th2;
                    sb.append("/");
                    java.util.Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("Referer", sb.toString()));
                    c2178n2.f7923p = str4;
                    c2178n2.f7924q = arrayList;
                    c2178n2.f7925r = arrayList2;
                    c2178n2.f7926s = it;
                    c2178n2.f7927t = str7;
                    c2178n2.f7928u = i14;
                    c2178n2.f7929v = i11;
                    c2178n2.f7932y = i13;
                    obj = c2382c4.m4553F(c2178n2, str7, m2225d0);
                }
                String str13 = (String) obj;
                String str14 = str3 + "/watch/" + str13 + "/ep-" + i10;
                java.util.Map m16471y = AbstractC10303E.m16471y("Referer", AbstractC5147m.m8428G(str3, "/watch/", str13));
                c2178n2.f7923p = str2;
                c2178n2.f7924q = str3;
                c2178n2.f7932y = 2;
                obj = c2382c4.m4553F(c2178n2, str14, m16471y);
                if (obj != enumC2975a) {
                    str4 = str3;
                    str5 = str2;
                    ArrayList arrayList32 = new ArrayList();
                    EnumC7048o enumC7048o3 = EnumC7048o.f28389n;
                    c6901l = new C6901l(C7047n.m12321c(AbstractC8939a.m14909c("<div\\b[^>]*class=[\"'][^\"']*nv-server-grid[^\"']*[\"'][^>]*data-id=[\"']([^\"']+)[\"'][^>]*>([\\s\\S]*?)(?=<div\\b[^>]*class=[\"'][^\"']*nv-server-grid|$)"), (String) obj));
                    while (c6901l.hasNext()) {
                    }
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    it = AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList32), 4).iterator();
                    i11 = 0;
                    if (!it.hasNext()) {
                    }
                }
                return enumC2975a;
            }
        }
        c2178n2 = new C2178N2(c2382c4, abstractC3097c);
        obj = c2178n2.f7930w;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c2178n2.f7932y;
        Throwable th22 = null;
        int i132 = 3;
        if (i9 != 0) {
        }
        String str132 = (String) obj;
        String str142 = str3 + "/watch/" + str132 + "/ep-" + i10;
        java.util.Map m16471y2 = AbstractC10303E.m16471y("Referer", AbstractC5147m.m8428G(str3, "/watch/", str132));
        c2178n2.f7923p = str2;
        c2178n2.f7924q = str3;
        c2178n2.f7932y = 2;
        obj = c2382c4.m4553F(c2178n2, str142, m16471y2);
        if (obj != enumC2975a) {
        }
        return enumC2975a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4573r(Media media, int i8, AbstractC3097c abstractC3097c) {
        C2192O2 c2192o2;
        Object obj;
        Object obj2;
        int i9;
        int i10;
        String str;
        int i11;
        String str2;
        String str3;
        String str4;
        C7045l m12323b;
        String str5;
        String str6;
        String str7;
        if (abstractC3097c instanceof C2192O2) {
            c2192o2 = (C2192O2) abstractC3097c;
            int i12 = c2192o2.f7989u;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c2192o2.f7989u = i12 - Integer.MIN_VALUE;
                obj = c2192o2.f7987s;
                obj2 = EnumC2975a.f10724m;
                i9 = c2192o2.f7989u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2192o2.f7985q = "https://anizone.to";
                    i10 = i8;
                    c2192o2.f7984p = i10;
                    c2192o2.f7989u = 1;
                    Object m4561S = m4561S("anizone", media, new C2220Q2(this, null), c2192o2);
                    if (m4561S != obj2) {
                        str = "https://anizone.to";
                        obj = m4561S;
                    }
                    return obj2;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = c2192o2.f7984p;
                    str3 = c2192o2.f7986r;
                    str2 = c2192o2.f7985q;
                    AbstractC4759u.m7881Y(obj);
                    str4 = (String) obj;
                    EnumC7048o enumC7048o = EnumC7048o.f28389n;
                    m12323b = AbstractC8939a.m14909c("<media-player[^>]+src=[\"']([^\"']+\\.m3u8[^\"']*)[\"']").m12323b(str4, 0);
                    if (m12323b != null || (str7 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
                        str5 = (String) AbstractC1147p.m2301M0(AbstractC2017B9.m4168h(str4));
                        if (str5 != null) {
                            throw new IllegalStateException(AbstractC0165m.m414z("AniZone episode ", i11, " has no HLS stream"));
                        }
                        str6 = str5;
                    } else {
                        str6 = AbstractC2017B9.m4166f(str7);
                    }
                    return new SourcesResult(AbstractC4759u.m7871M(m4533U(str6, "hls", "AniZone", str3, true)), AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14909c("<track\\b([^>]*)>"), str4), new C0163k(4, this, str2))), null, null, 0L, 16, null);
                }
                i10 = c2192o2.f7984p;
                str = c2192o2.f7985q;
                AbstractC4759u.m7881Y(obj);
                String str8 = (String) obj;
                String str9 = str + "/anime/" + str8 + "/" + i10;
                java.util.Map m16471y = AbstractC10303E.m16471y("Referer", AbstractC5147m.m8428G(str, "/anime/", str8));
                c2192o2.f7985q = str;
                c2192o2.f7986r = str9;
                c2192o2.f7984p = i10;
                c2192o2.f7989u = 2;
                obj = m4553F(c2192o2, str9, m16471y);
                if (obj != obj2) {
                    i11 = i10;
                    str2 = str;
                    str3 = str9;
                    str4 = (String) obj;
                    EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
                    m12323b = AbstractC8939a.m14909c("<media-player[^>]+src=[\"']([^\"']+\\.m3u8[^\"']*)[\"']").m12323b(str4, 0);
                    if (m12323b != null) {
                    }
                    str5 = (String) AbstractC1147p.m2301M0(AbstractC2017B9.m4168h(str4));
                    if (str5 != null) {
                    }
                }
                return obj2;
            }
        }
        c2192o2 = new C2192O2(this, abstractC3097c);
        obj = c2192o2.f7987s;
        obj2 = EnumC2975a.f10724m;
        i9 = c2192o2.f7989u;
        if (i9 != 0) {
        }
        String str82 = (String) obj;
        String str92 = str + "/anime/" + str82 + "/" + i10;
        java.util.Map m16471y2 = AbstractC10303E.m16471y("Referer", AbstractC5147m.m8428G(str, "/anime/", str82));
        c2192o2.f7985q = str;
        c2192o2.f7986r = str92;
        c2192o2.f7984p = i10;
        c2192o2.f7989u = 2;
        obj = m4553F(c2192o2, str92, m16471y2);
        if (obj != obj2) {
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4574s(Media media, int i8, AbstractC3097c abstractC3097c) {
        C2206P2 c2206p2;
        Object obj;
        EnumC2975a enumC2975a;
        int i9;
        C2382c4 c2382c4;
        int i10;
        Integer m4169i;
        if (abstractC3097c instanceof C2206P2) {
            c2206p2 = (C2206P2) abstractC3097c;
            int i11 = c2206p2.f8023t;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2206p2.f8023t = i11 - Integer.MIN_VALUE;
                obj = c2206p2.f8021r;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c2206p2.f8023t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2206p2.f8020q = this;
                    c2206p2.f8019p = i8;
                    c2206p2.f8023t = 1;
                    obj = m4561S("anizone", media, new C2220Q2(this, null), c2206p2);
                    if (obj != enumC2975a) {
                        c2382c4 = this;
                    }
                    return enumC2975a;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c2206p2.f8019p;
                    AbstractC4759u.m7881Y(obj);
                    m4169i = AbstractC2017B9.m4169i((String) obj);
                    if (m4169i == null) {
                        return C2315X4.m4448a(Math.min(m4169i.intValue(), i10), 0);
                    }
                    throw new IllegalStateException("AniZone returned no episode count");
                }
                i8 = c2206p2.f8019p;
                c2382c4 = c2206p2.f8020q;
                AbstractC4759u.m7881Y(obj);
                c2206p2.f8020q = null;
                c2206p2.f8019p = i8;
                c2206p2.f8023t = 2;
                obj = c2382c4.m4553F(c2206p2, "https://anizone.to/anime/" + obj, C1119A.f3913m);
                if (obj != enumC2975a) {
                    i10 = i8;
                    m4169i = AbstractC2017B9.m4169i((String) obj);
                    if (m4169i == null) {
                    }
                }
                return enumC2975a;
            }
        }
        c2206p2 = new C2206P2(this, abstractC3097c);
        obj = c2206p2.f8021r;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c2206p2.f8023t;
        if (i9 != 0) {
        }
        c2206p2.f8020q = null;
        c2206p2.f8019p = i8;
        c2206p2.f8023t = 2;
        obj = c2382c4.m4553F(c2206p2, "https://anizone.to/anime/" + obj, C1119A.f3913m);
        if (obj != enumC2975a) {
        }
        return enumC2975a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00d5 -> B:12:0x00dd). Please report as a decompilation issue!!! */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m4575v(ArrayList arrayList, String str, boolean z8, AbstractC3097c abstractC3097c) {
        C2233R2 c2233r2;
        int i8;
        List list;
        Iterator it;
        ArrayList arrayList2;
        boolean z9;
        C2233R2 c2233r22;
        String str2;
        Object m7903z;
        if (abstractC3097c instanceof C2233R2) {
            c2233r2 = (C2233R2) abstractC3097c;
            int i9 = c2233r2.f8106w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2233r2.f8106w = i9 - Integer.MIN_VALUE;
                Object obj = c2233r2.f8104u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2233r2.f8106w;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        String m4534V = m4534V("slug", (C11869z) obj2);
                        if (m4534V != null) {
                            arrayList3.add(m4534V);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj3 = arrayList3.get(i11);
                        i11++;
                        if (AbstractC2410e4.f8730d.m12322a((String) obj3)) {
                            arrayList4.add(obj3);
                        }
                    }
                    List m2295G0 = AbstractC1147p.m2295G0(arrayList4);
                    if (m2295G0.isEmpty()) {
                        return C1157z.f3959m;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    list = m2295G0;
                    it = m2295G0.iterator();
                    arrayList2 = arrayList5;
                    z9 = z8;
                    c2233r22 = c2233r2;
                    str2 = str;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z9 = c2233r2.f8103t;
                    Iterator it2 = c2233r2.f8102s;
                    Collection collection = c2233r2.f8101r;
                    List list2 = c2233r2.f8100q;
                    String str3 = c2233r2.f8099p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        collection = collection;
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    m7903z = (C2592r4) obj;
                    Iterator it3 = it2;
                    c2233r22 = c2233r2;
                    str2 = str3;
                    list = list2;
                    arrayList2 = collection;
                    it = it3;
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a == null && (m1988a instanceof CancellationException)) {
                        throw m1988a;
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C2592r4 c2592r4 = (C2592r4) m7903z;
                    if (c2592r4 != null) {
                        arrayList2.add(c2592r4);
                    }
                    if (it.hasNext()) {
                        String str4 = (String) it.next();
                        try {
                        } catch (Throwable th2) {
                            List list3 = list;
                            str3 = str2;
                            c2233r2 = c2233r22;
                            it2 = it;
                            collection = arrayList2;
                            list2 = list3;
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                        C6491A c6491a = this.f8625i;
                        c2233r22.f8099p = str2;
                        c2233r22.f8100q = list;
                        c2233r22.f8101r = arrayList2;
                        c2233r22.f8102s = it;
                        c2233r22.f8103t = z9;
                        c2233r22.f8106w = 1;
                        obj = c6491a.m11281Q(str4, str2, c2233r22);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        List list4 = list;
                        str3 = str2;
                        c2233r2 = c2233r22;
                        it2 = it;
                        collection = arrayList2;
                        list2 = list4;
                        m7903z = (C2592r4) obj;
                        Iterator it32 = it2;
                        c2233r22 = c2233r2;
                        str2 = str3;
                        list = list2;
                        arrayList2 = collection;
                        it = it32;
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        C2592r4 c2592r42 = (C2592r4) m7903z;
                        if (c2592r42 != null) {
                        }
                        if (it.hasNext()) {
                            ArrayList arrayList6 = arrayList2;
                            ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(arrayList6, 10));
                            int i12 = 0;
                            for (Object obj4 : arrayList6) {
                                int i13 = i12 + 1;
                                if (i12 < 0) {
                                    AbstractC1148q.m2353p0();
                                    throw null;
                                }
                                C2592r4 c2592r43 = (C2592r4) obj4;
                                arrayList7.add(m4533U(c2592r43.m4833c(), c2592r43.m4832b(), "BabaStream", AbstractC5147m.m8442m(c2592r43.m4831a(), "/"), z9 && i12 == 0));
                                i12 = i13;
                            }
                            List<String> list5 = list;
                            ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(list5, 10));
                            for (String str5 : list5) {
                                arrayList8.add(m4533U(str5, "embed", "BabaStream embed", str2, z9 && arrayList7.isEmpty() && AbstractC5444k.m9023c(str5, AbstractC1147p.m2299K0(list))));
                            }
                            return AbstractC1147p.m2317c1(arrayList7, arrayList8);
                        }
                    }
                }
            }
        }
        c2233r2 = new C2233R2(this, abstractC3097c);
        Object obj5 = c2233r2.f8104u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2233r2.f8106w;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(1:10)(2:22|23))(3:24|25|(1:27))|11|(1:13)(1:21)|14|(1:19)(2:16|17)))|30|6|7|(0)(0)|11|(0)(0)|14|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
    
        r6 = p174U3.AbstractC4759u.m7903z(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {all -> 0x0028, blocks: (B:10:0x0024, B:11:0x0044, B:13:0x0048, B:25:0x0035), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4576w(Media media, AbstractC3097c abstractC3097c) {
        C2247S2 c2247s2;
        int i8;
        Object m7903z;
        if (abstractC3097c instanceof C2247S2) {
            c2247s2 = (C2247S2) abstractC3097c;
            int i9 = c2247s2.f8151r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2247s2.f8151r = i9 - Integer.MIN_VALUE;
                Object obj = c2247s2.f8149p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2247s2.f8151r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2211P7 c2211p7 = this.f8620d;
                    int id = media.getId();
                    c2247s2.f8151r = 1;
                    obj = c2211p7.m4373a(id, c2247s2);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C2252S7 c2252s7 = (C2252S7) obj;
                m7903z = c2252s7 == null ? c2252s7.f8174n : null;
                if (m7903z instanceof C0913l) {
                    return m7903z;
                }
                return null;
            }
        }
        c2247s2 = new C2247S2(this, abstractC3097c);
        Object obj2 = c2247s2.f8149p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2247s2.f8151r;
        if (i8 != 0) {
        }
        C2252S7 c2252s72 = (C2252S7) obj2;
        if (c2252s72 == null) {
        }
        if (m7903z instanceof C0913l) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|8|(1:(1:11)(2:20|21))(3:22|23|(1:25)(1:26))|12|13|(2:15|16)(1:18)))|29|6|7|8|(0)(0)|12|13|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4577x(Media media, int i8, AbstractC3097c abstractC3097c) {
        C2261T2 c2261t2;
        int i9;
        Object m857f;
        if (abstractC3097c instanceof C2261T2) {
            c2261t2 = (C2261T2) abstractC3097c;
            int i10 = c2261t2.f8211r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2261t2.f8211r = i10 - Integer.MIN_VALUE;
                C2261T2 c2261t22 = c2261t2;
                Object obj = c2261t22.f8209p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2261t22.f8211r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0358t c0358t = this.f8619c;
                    String str = "borrowedsubs:v1:" + media.getId() + ":" + i8;
                    C11588d m16108K = AbstractC10108l.m16108K(SubtitleItem.Companion.serializer());
                    C2287V2 c2287v2 = new C2287V2(this, media, i8, null, 0);
                    c2261t22.f8211r = 1;
                    m857f = c0358t.m857f(str, m16108K, 259200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2287v2, c2261t22);
                    if (m857f == enumC2975a) {
                        return enumC2975a;
                    }
                    obj = m857f;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Object m7903z = (List) obj;
                return !(m7903z instanceof C0913l) ? C1157z.f3959m : m7903z;
            }
        }
        c2261t2 = new C2261T2(this, abstractC3097c);
        C2261T2 c2261t222 = c2261t2;
        Object obj2 = c2261t222.f8209p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2261t222.f8211r;
        if (i9 != 0) {
        }
        Object m7903z2 = (List) obj2;
        if (!(m7903z2 instanceof C0913l)) {
        }
    }
}
