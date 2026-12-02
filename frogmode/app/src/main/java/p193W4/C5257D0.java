package p193W4;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.Html;
import android.util.LruCache;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p005A4.C0158f;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p042E7.C0937j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p059G6.C1329g;
import p068H7.C1497g;
import p091K4.C2313X2;
import p091K4.C2465i3;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6890a;
import p259d7.InterfaceC6902m;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p307j1.AbstractC8900l;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9300h2;
import p320k5.C9236a8;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p380r4.AbstractC10782i;
import p380r4.C10777d;
import p380r4.C10780g;
import p380r4.C10781h;
import p380r4.C10789p;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12505z;

/* renamed from: W4.D0 */
/* loaded from: classes3.dex */
public final class C5257D0 {

    /* renamed from: a */
    public static final C5257D0 f21180a = new C5257D0();

    /* renamed from: b */
    public static final ConcurrentHashMap f21181b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final C10725c f21182c = new C10725c();

    /* renamed from: d */
    public static final C10725c f21183d = new C10725c();

    /* renamed from: e */
    public static final ConcurrentHashMap f21184e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentHashMap f21185f = new ConcurrentHashMap();

    /* renamed from: g */
    public static long f21186g;

    /* renamed from: h */
    public static C0911j f21187h;

    /* renamed from: i */
    public static final C12470D f21188i;

    /* renamed from: j */
    public static final C12468B f21189j;

    /* renamed from: k */
    public static final C7047n f21190k;

    /* renamed from: l */
    public static final C7047n f21191l;

    /* renamed from: m */
    public static ArrayList f21192m;

    /* renamed from: n */
    public static volatile List f21193n;

    /* renamed from: o */
    public static final LruCache f21194o;

    /* renamed from: p */
    public static final LruCache f21195p;

    /* renamed from: q */
    public static final LruCache f21196q;

    static {
        C12469C c12469c = new C12469C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c12469c.m19706b(7L, timeUnit);
        c12469c.m19708d(10L, timeUnit);
        c12469c.m19705a(11L, timeUnit);
        f21188i = new C12470D(c12469c);
        Pattern pattern = C12468B.f52508d;
        f21189j = AbstractC12474H.m19727g("application/json; charset=utf-8");
        f21190k = new C7047n("<a[^>]+href=\"([^\"]+)\"[^>]*>(.*?)</a>", EnumC7048o.f28391p);
        f21191l = new C7047n("<[^>]+>");
        f21194o = new LruCache(48);
        f21195p = new LruCache(48);
        f21196q = new LruCache(24);
    }

    /* renamed from: a */
    public static Long m8754a(Object obj, Object obj2) {
        return (Long) C5409v0.f22008u.mo3i(obj, obj2);
    }

    /* renamed from: b */
    public static final Object m8755b(C0937j c0937j, AbstractC3103i abstractC3103i) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(abstractC3103i));
        c7691l.m13310u();
        c7691l.m13312w(new C2465i3(c0937j, 5));
        c0937j.m2009e(new C5179E(1, c7691l));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* renamed from: c */
    public static final Object m8756c(String str, AbstractC3103i abstractC3103i) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "FrogMode");
        C1497g m19712b = c12472f.m19712b();
        m8763k(((C12505z) m19712b.f5254b).f52735d);
        return AbstractC9053G4.m15176g(f21188i, m19712b, new C0158f(28, m19712b), abstractC3103i);
    }

    /* renamed from: d */
    public static final List m8757d(String str) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(f21190k, str), new C5325a0(0)), new C5325a0(1)));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum m8758e(Context context, String str, Map map, AbstractC3097c abstractC3097c) {
        C5401t0 c5401t0;
        int i8;
        AbstractC10782i abstractC10782i;
        if (abstractC3097c instanceof C5401t0) {
            c5401t0 = (C5401t0) abstractC3097c;
            int i9 = c5401t0.f21981q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c5401t0.f21981q = i9 - Integer.MIN_VALUE;
                Object obj = c5401t0.f21980p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c5401t0.f21981q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C10780g c10780g = new C10780g(context);
                    c10780g.f45883c = str;
                    c10780g.m17338b(192, 192);
                    c10780g.f45886f = str;
                    ArrayList arrayList = new ArrayList(20);
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        AbstractC5444k.m9028h(str2, "name");
                        AbstractC5444k.m9028h(str3, "value");
                        AbstractC12474H.m19723a(str2);
                        AbstractC12474H.m19724b(str3, str2);
                        arrayList.add(str2);
                        arrayList.add(AbstractC7049p.m12333E1(str3).toString());
                    }
                    c10780g.f45890j = new C12503x((String[]) arrayList.toArray(new String[0])).m19770j();
                    C10781h m17337a = c10780g.m17337a();
                    C7494k m13007a = C7484a.m13007a(context);
                    c5401t0.f21981q = 1;
                    obj = m13007a.m13011c(m17337a, c5401t0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                abstractC10782i = (AbstractC10782i) obj;
                if (!(abstractC10782i instanceof C10789p)) {
                    return null;
                }
                if (abstractC10782i instanceof C10777d) {
                    return AbstractC9300h2.m15451b(((C10777d) abstractC10782i).f45878c);
                }
                throw new C0907f();
            }
        }
        c5401t0 = new C5401t0(abstractC3097c);
        Object obj2 = c5401t0.f21980p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c5401t0.f21981q;
        if (i8 != 0) {
        }
        abstractC10782i = (AbstractC10782i) obj2;
        if (!(abstractC10782i instanceof C10789p)) {
        }
    }

    /* renamed from: f */
    public static C5414x m8759f(C5359i2 c5359i2, C5411w c5411w) {
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        C0911j c0911j = (C0911j) f21196q.get(new C0911j(c5359i2.f21756b, c5411w.f22018b));
        if (c0911j != null) {
            if (SystemClock.elapsedRealtime() - ((Number) c0911j.f3268m).longValue() >= 45000) {
                c0911j = null;
            }
            if (c0911j != null) {
                return (C5414x) c0911j.f3269n;
            }
        }
        return null;
    }

    /* renamed from: g */
    public static Object m8760g(C5257D0 c5257d0, int i8, String str, String str2, String str3, Set set, Set set2, Integer num, Integer num2, Integer num3, String str4, AbstractC3097c abstractC3097c, int i9) {
        int i10 = (i9 & 1) != 0 ? 1 : i8;
        String str5 = (i9 & 2) != 0 ? "" : str;
        String str6 = (i9 & 4) != 0 ? "" : str2;
        String str7 = (i9 & 8) != 0 ? "TRENDING_DESC" : str3;
        int i11 = i9 & 16;
        C1120B c1120b = C1120B.f3914m;
        Set set3 = i11 != 0 ? c1120b : set;
        Set set4 = (i9 & 32) != 0 ? c1120b : set2;
        Integer num4 = (i9 & 64) != 0 ? null : num;
        Integer num5 = (i9 & 128) != 0 ? null : num2;
        Integer num6 = (i9 & 256) != 0 ? null : num3;
        String str8 = (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? null : str4;
        c5257d0.getClass();
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5341e0(set3, str6, set4, i10, str5, num4, str7, num5, num6, str8, null), abstractC3097c);
    }

    /* renamed from: i */
    public static /* synthetic */ Object m8761i(int i8, String str, String str2, Integer num, Integer num2, C9236a8 c9236a8, int i9) {
        Integer num3;
        int i10;
        String str3;
        C9236a8 c9236a82;
        C5257D0 c5257d0 = f21180a;
        if ((i9 & 2) != 0) {
            str = "";
        }
        String str4 = str;
        String str5 = (i9 & 8) != 0 ? "TRENDING_DESC" : "START_DATE_DESC";
        Integer num4 = (i9 & 16) != 0 ? null : num;
        if ((i9 & 32) != 0) {
            num3 = null;
            str3 = str2;
            c9236a82 = c9236a8;
            i10 = i8;
        } else {
            num3 = num2;
            i10 = i8;
            str3 = str2;
            c9236a82 = c9236a8;
        }
        return c5257d0.m8774h(i10, str4, str3, str5, num4, num3, c9236a82);
    }

    /* renamed from: j */
    public static Object m8762j(C5359i2 c5359i2, AbstractC3103i abstractC3103i) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5349g0(c5359i2, null), abstractC3103i);
    }

    /* renamed from: k */
    public static void m8763k(String str) {
        ConcurrentHashMap concurrentHashMap = f21181b;
        Long l8 = (Long) concurrentHashMap.get(str);
        if (l8 != null) {
            if (System.currentTimeMillis() < l8.longValue()) {
                throw new IOException("Source returned HTTP 429");
            }
            concurrentHashMap.remove(str, l8);
        }
    }

    /* renamed from: l */
    public static String m8764l(String str) {
        String m12327g = f21191l.m12327g(str, " ");
        String obj = (Build.VERSION.SDK_INT >= 24 ? AbstractC8900l.m14810c(m12327g) : Html.fromHtml(m12327g)).toString();
        Pattern compile = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile, "compile(...)");
        AbstractC5444k.m9028h(obj, "input");
        String replaceAll = compile.matcher(obj).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        return AbstractC7049p.m12333E1(replaceAll).toString();
    }

    /* renamed from: m */
    public static String m8765m(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 FrogMode/1.0");
        C1497g m19712b = c12472f.m19712b();
        m8763k(((C12505z) m19712b.f5254b).f52735d);
        C12476J m2010f = f21188i.m19710b(m19712b).m2010f();
        try {
            String m8771s = m8771s(m19712b, m2010f);
            m2010f.close();
            return m8771s;
        } finally {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        if (r6.equals("mangakakalot") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
    
        if (r6.equals("mangabat") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        if (r6.equals("mangak") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
    
        if (r1 == null) goto L45;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1329g m8766n(C5359i2 c5359i2, String str) {
        Object m7903z;
        String str2;
        URI uri;
        String host;
        AbstractC5444k.m9028h(c5359i2, "source");
        String str3 = c5359i2.f21756b;
        try {
            uri = new URI(AbstractC7049p.m12376y1('#', str3, str3));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (AbstractC5444k.m9023c(uri.getScheme(), "https") && (host = uri.getHost()) != null && !AbstractC7049p.m12354c1(host)) {
            m7903z = uri.getScheme() + "://" + uri.getHost() + "/";
            String str4 = (String) (m7903z instanceof C0913l ? "" : m7903z);
            str2 = c5359i2.f21757c;
            switch (str2.hashCode()) {
                case -1081429193:
                    break;
                case 93123570:
                    if (str2.equals("asura")) {
                        str4 = "https://asurascans.com/";
                        break;
                    }
                    if (str != null) {
                        String m12376y1 = AbstractC7049p.m12376y1('#', str, str);
                        if (AbstractC7049p.m12354c1(m12376y1)) {
                            m12376y1 = null;
                        }
                        str4 = m12376y1;
                        break;
                    }
                    str4 = AbstractC7049p.m12376y1('#', str3, str3);
                    break;
                case 128625633:
                    break;
                case 128627683:
                    if (str2.equals("mangadex")) {
                        str4 = "https://mangadex.org/";
                        break;
                    }
                    if (str != null) {
                    }
                    str4 = AbstractC7049p.m12376y1('#', str3, str3);
                    break;
                case 1954992241:
                    break;
                default:
                    if (str != null) {
                    }
                    str4 = AbstractC7049p.m12376y1('#', str3, str3);
                    break;
            }
            return m8767o(str4);
        }
        m7903z = "";
        String str42 = (String) (m7903z instanceof C0913l ? "" : m7903z);
        str2 = c5359i2.f21757c;
        switch (str2.hashCode()) {
            case -1081429193:
                break;
            case 93123570:
                break;
            case 128625633:
                break;
            case 128627683:
                break;
            case 1954992241:
                break;
        }
        return m8767o(str42);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1329g m8767o(String str) {
        Object m7903z;
        URI uri;
        boolean z8;
        String host;
        AbstractC5444k.m9028h(str, "referer");
        C1329g c1329g = new C1329g();
        c1329g.put("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0 Mobile Safari/537.36");
        c1329g.put("Accept", "image/avif,image/webp,image/apng,image/svg+xml,image/*,*/*;q=0.8");
        c1329g.put("Accept-Language", "en-US,en;q=0.9");
        String m12376y1 = AbstractC7049p.m12376y1('#', str, str);
        try {
            uri = new URI(m12376y1);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (AbstractC5444k.m9023c(uri.getScheme(), "https") && (host = uri.getHost()) != null && !AbstractC7049p.m12354c1(host)) {
            z8 = true;
            m7903z = Boolean.valueOf(z8);
            Object obj = Boolean.FALSE;
            if (m7903z instanceof C0913l) {
                m7903z = obj;
            }
            if (!((Boolean) m7903z).booleanValue()) {
                m12376y1 = null;
            }
            if (m12376y1 != null) {
                c1329g.put("Referer", m12376y1);
            }
            return c1329g.m2804c();
        }
        z8 = false;
        m7903z = Boolean.valueOf(z8);
        Object obj2 = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
        }
        if (!((Boolean) m7903z).booleanValue()) {
        }
        if (m12376y1 != null) {
        }
        return c1329g.m2804c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    /* renamed from: p */
    public static List m8768p(Context context) {
        ?? m7903z;
        C5379n2 c5379n2;
        AbstractC5444k.m9028h(context, "context");
        C5371l2.f21793a.m8866a(context);
        List list = f21193n;
        if (list != null) {
            return list;
        }
        try {
            InputStream open = context.getAssets().open("manga_seed.json");
            AbstractC5444k.m9027g(open, "open(...)");
            Charset charset = AbstractC7034a.f28352a;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, charset), 8192);
            try {
                String m6318Y = AbstractC3487a.m6318Y(bufferedReader);
                bufferedReader.close();
                InputStream open2 = context.getAssets().open("manga_seed_years.json");
                AbstractC5444k.m9027g(open2, "open(...)");
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(open2, charset), 8192);
                try {
                    JSONObject jSONObject = new JSONObject(AbstractC3487a.m6318Y(bufferedReader2));
                    Iterator<String> keys = jSONObject.keys();
                    AbstractC5444k.m9027g(keys, "keys(...)");
                    InterfaceC6902m m12202o0 = AbstractC6904o.m12202o0(keys);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = ((C6890a) m12202o0).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        AbstractC5444k.m9025e(str);
                        linkedHashMap.put(Integer.valueOf(Integer.parseInt(str)), Integer.valueOf(jSONObject.optInt(str)));
                    }
                    bufferedReader2.close();
                    JSONArray jSONArray = new JSONArray(m6318Y);
                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                    m7903z = new ArrayList();
                    C6433e it2 = m6345m0.iterator();
                    while (it2.f25940o) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(it2.mo2221a());
                        if (optJSONObject != null) {
                            c5379n2 = m8770r(optJSONObject);
                            if (c5379n2.f21856m <= 0) {
                                Integer num = (Integer) linkedHashMap.get(Integer.valueOf(c5379n2.f21844a));
                                c5379n2 = C5379n2.m8868a(c5379n2, 0, null, null, null, null, null, null, 0, 0, null, 0L, null, num != null ? num.intValue() : 0, 12287);
                            }
                        } else {
                            c5379n2 = null;
                        }
                        if (c5379n2 != null) {
                            m7903z.add(c5379n2);
                        }
                    }
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C1157z c1157z = C1157z.f3959m;
        boolean z8 = m7903z instanceof C0913l;
        C1157z c1157z2 = m7903z;
        if (z8) {
            c1157z2 = c1157z;
        }
        C1157z c1157z3 = c1157z2;
        if (!c1157z3.isEmpty()) {
            f21193n = c1157z3;
        }
        return c1157z3;
    }

    /* renamed from: q */
    public static List m8769q(List list, List list2) {
        Integer valueOf;
        Object obj;
        ArrayList arrayList;
        int i8;
        int i9;
        String str;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            valueOf = Integer.valueOf(((List) it.next()).size());
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((List) it.next()).size());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 0;
        int i10 = 0;
        while (i10 < intValue) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C5379n2 c5379n2 = (C5379n2) AbstractC1147p.m2302N0(i10, (List) it2.next());
                if (c5379n2 != null) {
                    int size = arrayList2.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            i11 = -1;
                            break;
                        }
                        Object obj2 = arrayList2.get(i12);
                        i12++;
                        if (m8773v((C5379n2) obj2, c5379n2)) {
                            break;
                        }
                        i11++;
                    }
                    if (i11 >= 0) {
                        C5379n2 c5379n22 = (C5379n2) arrayList2.get(i11);
                        String str2 = c5379n22.f21846c;
                        if (AbstractC7049p.m12354c1(str2)) {
                            str2 = c5379n2.f21846c;
                        }
                        String str3 = str2;
                        String str4 = c5379n22.f21847d;
                        boolean m12354c1 = AbstractC7049p.m12354c1(str4);
                        String str5 = c5379n2.f21847d;
                        String str6 = m12354c1 ? str5 : str4;
                        String str7 = c5379n22.f21848e;
                        if (AbstractC7049p.m12354c1(str7)) {
                            str7 = c5379n2.f21848e;
                        }
                        String str8 = str7;
                        String str9 = c5379n22.f21849f;
                        if (AbstractC7049p.m12354c1(str9)) {
                            str9 = c5379n2.f21849f;
                        }
                        String str10 = str9;
                        List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(c5379n22.f21850g, c5379n2.f21850g));
                        int max = Math.max(c5379n22.f21851h, c5379n2.f21851h);
                        int max2 = Math.max(c5379n22.f21852i, c5379n2.f21852i);
                        ArrayList m2317c1 = AbstractC1147p.m2317c1(c5379n22.f21853j, c5379n2.f21853j);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = m2317c1.size();
                        int i13 = intValue;
                        int i14 = 0;
                        while (i14 < size2) {
                            int i15 = size2;
                            Object obj3 = m2317c1.get(i14);
                            int i16 = i14 + 1;
                            C0911j c0911j = (C0911j) obj3;
                            int i17 = i10;
                            Iterator it3 = it2;
                            String lowerCase = ((String) c0911j.f3268m).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            if (hashSet.add(new C0911j(lowerCase, c0911j.f3269n))) {
                                arrayList3.add(obj3);
                            }
                            size2 = i15;
                            i14 = i16;
                            i10 = i17;
                            it2 = it3;
                        }
                        int i18 = i10;
                        Iterator it4 = it2;
                        long max3 = Math.max(c5379n22.f21854k, c5379n2.f21854k);
                        String str11 = c5379n22.f21855l;
                        if (AbstractC7049p.m12354c1(str11)) {
                            String str12 = c5379n2.f21855l;
                            str = AbstractC7049p.m12354c1(str12) ? str5 : str12;
                        } else {
                            str = str11;
                        }
                        int i19 = c5379n22.f21856m;
                        Integer valueOf3 = Integer.valueOf(i19);
                        if (i19 <= 0) {
                            valueOf3 = null;
                        }
                        arrayList2.set(i11, C5379n2.m8868a(c5379n22, 0, null, str3, str6, str8, str10, m2295G0, max, max2, arrayList3, max3, str, valueOf3 != null ? valueOf3.intValue() : c5379n2.f21856m, 8195));
                        intValue = i13;
                        i10 = i18;
                        it2 = it4;
                    } else {
                        arrayList2.add(c5379n2);
                    }
                }
            }
            i10++;
        }
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size3 = arrayList2.size();
        int i20 = 0;
        while (i20 < size3) {
            Object obj4 = arrayList2.get(i20);
            int i21 = i20 + 1;
            C5379n2 c5379n23 = (C5379n2) obj4;
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it5.next();
                if (m8773v((C5379n2) obj, c5379n23)) {
                    break;
                }
            }
            C5379n2 c5379n24 = (C5379n2) obj;
            if (c5379n24 == null) {
                arrayList = arrayList2;
                i8 = size3;
                i9 = i21;
            } else {
                String str13 = c5379n24.f21845b;
                if (AbstractC7049p.m12354c1(str13)) {
                    str13 = c5379n23.f21845b;
                }
                String str14 = str13;
                String str15 = c5379n24.f21846c;
                if (AbstractC7049p.m12354c1(str15)) {
                    str15 = c5379n23.f21846c;
                }
                String str16 = str15;
                String str17 = c5379n24.f21847d;
                if (AbstractC7049p.m12354c1(str17)) {
                    str17 = c5379n23.f21847d;
                }
                String str18 = str17;
                String str19 = c5379n24.f21848e;
                if (AbstractC7049p.m12354c1(str19)) {
                    str19 = c5379n23.f21848e;
                }
                String str20 = str19;
                String str21 = c5379n24.f21849f;
                if (AbstractC7049p.m12354c1(str21)) {
                    str21 = c5379n23.f21849f;
                }
                String str22 = str21;
                List list3 = c5379n24.f21850g;
                if (list3.isEmpty()) {
                    list3 = c5379n23.f21850g;
                }
                List list4 = list3;
                int i22 = c5379n24.f21851h;
                Integer valueOf4 = Integer.valueOf(i22);
                if (i22 <= 0) {
                    valueOf4 = null;
                }
                int intValue2 = valueOf4 != null ? valueOf4.intValue() : c5379n23.f21851h;
                int max4 = Math.max(c5379n24.f21852i, c5379n23.f21852i);
                arrayList = arrayList2;
                ArrayList m2317c12 = AbstractC1147p.m2317c1(c5379n24.f21853j, c5379n23.f21853j);
                HashSet hashSet2 = new HashSet();
                i8 = size3;
                ArrayList arrayList5 = new ArrayList();
                i9 = i21;
                int size4 = m2317c12.size();
                int i23 = 0;
                while (i23 < size4) {
                    int i24 = size4;
                    Object obj5 = m2317c12.get(i23);
                    int i25 = i23 + 1;
                    ArrayList arrayList6 = m2317c12;
                    C0911j c0911j2 = (C0911j) obj5;
                    String str23 = str16;
                    String lowerCase2 = ((String) c0911j2.f3268m).toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                    if (hashSet2.add(new C0911j(lowerCase2, c0911j2.f3269n))) {
                        arrayList5.add(obj5);
                    }
                    size4 = i24;
                    m2317c12 = arrayList6;
                    i23 = i25;
                    str16 = str23;
                }
                String str24 = str16;
                long max5 = Math.max(c5379n24.f21854k, c5379n23.f21854k);
                String str25 = c5379n24.f21855l;
                if (AbstractC7049p.m12354c1(str25)) {
                    str25 = c5379n23.f21855l;
                    if (AbstractC7049p.m12354c1(str25)) {
                        str25 = c5379n23.f21847d;
                    }
                }
                String str26 = str25;
                int i26 = c5379n24.f21856m;
                Integer valueOf5 = Integer.valueOf(i26);
                if (i26 <= 0) {
                    valueOf5 = null;
                }
                c5379n23 = C5379n2.m8868a(c5379n23, c5379n24.f21844a, str14, str24, str18, str20, str22, list4, intValue2, max4, arrayList5, max5, str26, valueOf5 != null ? valueOf5.intValue() : c5379n23.f21856m, 8192);
            }
            arrayList4.add(c5379n23);
            size3 = i8;
            arrayList2 = arrayList;
            i20 = i9;
        }
        return AbstractC1147p.m2326l1(arrayList4, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0163  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5379n2 m8770r(JSONObject jSONObject) {
        String str;
        int i8;
        String optString;
        C6433e c6433e;
        JSONArray jSONArray;
        C0911j c0911j;
        JSONObject optJSONObject;
        JSONObject jSONObject2 = jSONObject.getJSONObject("title");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("coverImage");
        JSONArray optJSONArray = jSONObject.optJSONArray("genres");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("externalLinks");
        int i9 = jSONObject.getInt("id");
        String optString2 = jSONObject2.optString("english");
        AbstractC5444k.m9025e(optString2);
        if (AbstractC7049p.m12354c1(optString2) || optString2.equals("null")) {
            optString2 = null;
        }
        if (optString2 == null) {
            optString2 = jSONObject2.optString("romaji");
        }
        AbstractC5444k.m9025e(optString2);
        String optString3 = jSONObject2.optString("romaji");
        AbstractC5444k.m9027g(optString3, "optString(...)");
        if (optJSONObject2 == null || (str = optJSONObject2.optString("extraLarge")) == null || str.equals("null")) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (AbstractC7049p.m12354c1(str)) {
            str = optJSONObject2 != null ? optJSONObject2.optString("large") : null;
            if (str == null) {
                str = "";
            }
        }
        String optString4 = jSONObject.optString("bannerImage");
        if (AbstractC5444k.m9023c(optString4, "null")) {
            optString4 = null;
        }
        if (optString4 == null) {
            optString4 = "";
        }
        String optString5 = jSONObject.optString("description");
        AbstractC5444k.m9027g(optString5, "optString(...)");
        String m8764l = m8764l(optString5);
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray != null ? optJSONArray.length() : 0);
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            String optString6 = optJSONArray != null ? optJSONArray.optString(it.mo2221a()) : null;
            if (optString6 != null) {
                arrayList.add(optString6);
            }
        }
        int optInt = jSONObject.optInt("averageScore");
        int optInt2 = jSONObject.optInt("chapters");
        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray2 != null ? optJSONArray2.length() : 0);
        ArrayList arrayList2 = new ArrayList();
        C6433e it2 = m6345m02.iterator();
        String str2 = optString2;
        while (it2.f25940o) {
            int mo2221a = it2.mo2221a();
            if (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(mo2221a)) == null) {
                c6433e = it2;
                jSONArray = optJSONArray2;
                c0911j = null;
            } else {
                c6433e = it2;
                jSONArray = optJSONArray2;
                c0911j = new C0911j(optJSONObject.optString("site"), optJSONObject.optString("url"));
            }
            if (c0911j != null) {
                arrayList2.add(c0911j);
            }
            it2 = c6433e;
            optJSONArray2 = jSONArray;
        }
        long optLong = jSONObject.optLong("updatedAt");
        String optString7 = optJSONObject2 != null ? optJSONObject2.optString("large") : null;
        if (optString7 == null) {
            optString7 = "";
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("startDate");
        if (optJSONObject3 != null) {
            int optInt3 = optJSONObject3.optInt("year");
            Integer valueOf = Integer.valueOf(optInt3);
            if (optInt3 <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                i8 = valueOf.intValue();
                optString = jSONObject.optString("status");
                if (AbstractC5444k.m9023c(optString, "null")) {
                    optString = null;
                }
                return new C5379n2(i9, str2, optString3, str, optString4, m8764l, arrayList, optInt, optInt2, arrayList2, optLong, optString7, i8, optString != null ? "" : optString);
            }
        }
        i8 = 0;
        optString = jSONObject.optString("status");
        if (AbstractC5444k.m9023c(optString, "null")) {
        }
        return new C5379n2(i9, str2, optString3, str, optString4, m8764l, arrayList, optInt, optInt2, arrayList2, optLong, optString7, i8, optString != null ? "" : optString);
    }

    /* renamed from: s */
    public static String m8771s(C1497g c1497g, C12476J c12476j) {
        if (c12476j.f52603p == 429) {
            long m8805e = AbstractC5275J0.m8805e(System.currentTimeMillis(), C12476J.m19737c("Retry-After", c12476j));
            ConcurrentHashMap concurrentHashMap = f21181b;
            String str = ((C12505z) c1497g.f5254b).f52735d;
            Long valueOf = Long.valueOf(m8805e);
            C5409v0 c5409v0 = C5409v0.f22008u;
            ConcurrentMap$EL.merge(concurrentHashMap, str, valueOf, new C2313X2(2));
        }
        if (!c12476j.m19739e()) {
            throw new IOException("Source returned HTTP " + c12476j.f52603p);
        }
        AbstractC12477K abstractC12477K = c12476j.f52606s;
        if (abstractC12477K != null) {
            return abstractC12477K.m19744m();
        }
        throw new IOException("Source sent an empty response");
    }

    /* renamed from: u */
    public static boolean m8772u(String str, String str2) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        Pattern compile = Pattern.compile("[^a-z0-9]");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(lowerCase).replaceAll("");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        String lowerCase2 = str2.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
        Pattern compile2 = Pattern.compile("[^a-z0-9]");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(lowerCase2).replaceAll("");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        return replaceAll.length() > 0 && replaceAll.equals(replaceAll2);
    }

    /* renamed from: v */
    public static boolean m8773v(C5379n2 c5379n2, C5379n2 c5379n22) {
        List m2345h0 = AbstractC1148q.m2345h0(c5379n2.f21845b, c5379n2.f21846c);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m2345h0) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        List m2345h02 = AbstractC1148q.m2345h0(c5379n22.f21845b, c5379n22.f21846c);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : m2345h02) {
            if (!AbstractC7049p.m12354c1((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj3 = arrayList.get(i8);
                i8++;
                String str = (String) obj3;
                if (!arrayList2.isEmpty()) {
                    int size2 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj4 = arrayList2.get(i9);
                        i9++;
                        if (m8772u(str, (String) obj4)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8774h(int i8, String str, String str2, String str3, Integer num, Integer num2, AbstractC3097c abstractC3097c) {
        C5345f0 c5345f0;
        C5257D0 c5257d0;
        int i9;
        int i10;
        String str4;
        String str5;
        String str6;
        Integer num3;
        Integer num4;
        List m7871M;
        C5337d0 c5337d0;
        if (abstractC3097c instanceof C5345f0) {
            c5345f0 = (C5345f0) abstractC3097c;
            int i11 = c5345f0.f21687x;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5345f0.f21687x = i11 - Integer.MIN_VALUE;
                c5257d0 = this;
                C5345f0 c5345f02 = c5345f0;
                Object obj = c5345f02.f21685v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c5345f02.f21687x;
                boolean z8 = true;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c5345f02.f21680q = str;
                    c5345f02.f21681r = str2;
                    c5345f02.f21682s = str3;
                    c5345f02.f21683t = num;
                    c5345f02.f21684u = num2;
                    c5345f02.f21679p = i8;
                    c5345f02.f21687x = 1;
                    obj = m8760g(c5257d0, i8, str, str2, str3, null, null, null, num, num2, null, c5345f02, 624);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    i10 = i8;
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                    num3 = num;
                    num4 = num2;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i12 = c5345f02.f21679p;
                    Integer num5 = c5345f02.f21684u;
                    Integer num6 = c5345f02.f21683t;
                    String str7 = c5345f02.f21682s;
                    str5 = c5345f02.f21681r;
                    str4 = c5345f02.f21680q;
                    AbstractC4759u.m7881Y(obj);
                    num4 = num5;
                    num3 = num6;
                    str6 = str7;
                    i10 = i12;
                }
                List list = (List) obj;
                if (AbstractC7049p.m12354c1(str5)) {
                    str5 = null;
                }
                m7871M = str5 != null ? AbstractC4759u.m7871M(str5) : null;
                C1157z c1157z = C1157z.f3959m;
                if (m7871M == null) {
                    m7871M = c1157z;
                }
                c5337d0 = (C5337d0) f21185f.get(new C5333c0(i10, AbstractC7049p.m12333E1(str4).toString(), AbstractC1147p.m2323i1(m7871M), c1157z, null, str6, num3, num4, null));
                if (c5337d0 != null) {
                    i10 = c5337d0.f21620b;
                }
                if (c5337d0 == null) {
                    z8 = c5337d0.f21621c;
                } else if (list.size() < 24) {
                    z8 = false;
                }
                return new C5400t(list, z8, i10, c5337d0 != null ? c5337d0.f21619a : 0);
            }
        }
        c5257d0 = this;
        c5345f0 = new C5345f0(c5257d0, abstractC3097c);
        C5345f0 c5345f022 = c5345f0;
        Object obj2 = c5345f022.f21685v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c5345f022.f21687x;
        boolean z82 = true;
        if (i9 != 0) {
        }
        List list2 = (List) obj2;
        if (AbstractC7049p.m12354c1(str5)) {
        }
        if (str5 != null) {
        }
        C1157z c1157z2 = C1157z.f3959m;
        if (m7871M == null) {
        }
        c5337d0 = (C5337d0) f21185f.get(new C5333c0(i10, AbstractC7049p.m12333E1(str4).toString(), AbstractC1147p.m2323i1(m7871M), c1157z2, null, str6, num3, num4, null));
        if (c5337d0 != null) {
        }
        if (c5337d0 == null) {
        }
        return new C5400t(list2, z82, i10, c5337d0 != null ? c5337d0.f21619a : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8775t(C5359i2 c5359i2, C5411w c5411w, boolean z8, AbstractC3097c abstractC3097c) {
        C5412w0 c5412w0;
        int i8;
        C0911j c0911j;
        C5414x m8759f;
        C5414x c5414x;
        if (abstractC3097c instanceof C5412w0) {
            c5412w0 = (C5412w0) abstractC3097c;
            int i9 = c5412w0.f22022s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c5412w0.f22022s = i9 - Integer.MIN_VALUE;
                Object obj = c5412w0.f22020q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c5412w0.f22022s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0911j c0911j2 = new C0911j(c5359i2.f21756b, c5411w.f22018b);
                    if (!z8 && (m8759f = m8759f(c5359i2, c5411w)) != null) {
                        return m8759f;
                    }
                    if (AbstractC5444k.m9023c(c5359i2.f21757c, "mangadex")) {
                        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                        C5415x0 c5415x0 = new C5415x0(c5411w, null);
                        c5412w0.f22019p = c0911j2;
                        c5412w0.f22022s = 1;
                        obj = AbstractC7635F.m13216H(executorC10362d, c5415x0, c5412w0);
                        if (obj != enumC2975a) {
                            c0911j = c0911j2;
                            c5414x = (C5414x) obj;
                        }
                    } else {
                        c5412w0.f22019p = c0911j2;
                        c5412w0.f22022s = 2;
                        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5397s0(c5359i2, c5411w, null), c5412w0);
                        if (obj != enumC2975a) {
                            c0911j = c0911j2;
                            c5414x = new C5414x(2, (List) obj);
                        }
                    }
                    return enumC2975a;
                }
                if (i8 == 1) {
                    c0911j = c5412w0.f22019p;
                    AbstractC4759u.m7881Y(obj);
                    c5414x = (C5414x) obj;
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0911j = c5412w0.f22019p;
                    AbstractC4759u.m7881Y(obj);
                    c5414x = new C5414x(2, (List) obj);
                }
                if (!c5414x.f22029a.isEmpty()) {
                    f21196q.put(c0911j, new C0911j(new Long(SystemClock.elapsedRealtime()), c5414x));
                }
                return c5414x;
            }
        }
        c5412w0 = new C5412w0(this, abstractC3097c);
        Object obj2 = c5412w0.f22020q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c5412w0.f22022s;
        if (i8 != 0) {
        }
        if (!c5414x.f22029a.isEmpty()) {
        }
        return c5414x;
    }
}
