package p125O4;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.support.v4.media.session.C6062z;
import com.anilili.data.model.StreamItem;
import com.anilili.playback.EpisodeDownloadService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p005A4.C0158f;
import p011B2.C0320d;
import p013B4.C0340b;
import p016B7.C0385a;
import p029D2.C0585z;
import p039E4.C0863y;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1155x;
import p050F6.C1157z;
import p058G5.C1300c;
import p091K4.AbstractC2554o8;
import p091K4.C2438g4;
import p091K4.C2466i4;
import p091K4.C2485j9;
import p100L4.EnumC2935s;
import p109M4.C3026W;
import p109M4.C3057n0;
import p117N4.C3173d;
import p129P.AbstractC3487a;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p216Z1.InterfaceC5786a;
import p225a2.InterfaceC5883g;
import p236b2.C6319e;
import p236b2.C6333s;
import p236b2.C6336v;
import p247c4.C6491A;
import p247c4.C6496e;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p279g2.C7448m;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7692l0;
import p304j$.util.concurrent.ConcurrentHashMap;
import p311j5.AbstractC8939a;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p335m2.C10127h;
import p340m7.C10207e;
import p358p.C10450g1;
import p395t2.AbstractC10980c;
import p395t2.AbstractServiceC10996s;
import p395t2.C10979b;
import p395t2.C10983f;
import p395t2.C10989l;
import p395t2.C10994q;
import p423w7.C11862s;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;

/* renamed from: O4.y0 */
/* loaded from: classes.dex */
public final class C3467y0 {

    /* renamed from: A */
    public static final C12470D f12536A;

    /* renamed from: B */
    public static final C3443s0 f12537B;

    /* renamed from: C */
    public static final Set f12538C;

    /* renamed from: a */
    public static final C3467y0 f12539a = new C3467y0();

    /* renamed from: b */
    public static final C11862s f12540b = AbstractC10102f.m16041H(new C0340b(16));

    /* renamed from: c */
    public static final C10207e f12541c = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: d */
    public static final C9528m0 f12542d = AbstractC9502Z.m15748b(C1157z.f3959m);

    /* renamed from: e */
    public static final C9528m0 f12543e;

    /* renamed from: f */
    public static final C9497U f12544f;

    /* renamed from: g */
    public static final ConcurrentHashMap f12545g;

    /* renamed from: h */
    public static final ConcurrentHashMap f12546h;

    /* renamed from: i */
    public static final ConcurrentHashMap f12547i;

    /* renamed from: j */
    public static final ConcurrentHashMap f12548j;

    /* renamed from: k */
    public static final ConcurrentHashMap.KeySetView f12549k;

    /* renamed from: l */
    public static final C0320d f12550l;

    /* renamed from: m */
    public static final C6062z f12551m;

    /* renamed from: n */
    public static final C0916o f12552n;

    /* renamed from: o */
    public static final ConcurrentHashMap f12553o;

    /* renamed from: p */
    public static volatile boolean f12554p;

    /* renamed from: q */
    public static volatile String f12555q;

    /* renamed from: r */
    public static volatile String f12556r;

    /* renamed from: s */
    public static C7636F0 f12557s;

    /* renamed from: t */
    public static Context f12558t;

    /* renamed from: u */
    public static InterfaceC5786a f12559u;

    /* renamed from: v */
    public static C6336v f12560v;

    /* renamed from: w */
    public static C3424o0 f12561w;

    /* renamed from: x */
    public static C10989l f12562x;

    /* renamed from: y */
    public static String f12563y;

    /* renamed from: z */
    public static final C12470D f12564z;

    static {
        int i8 = 0;
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1119A.f3913m);
        f12543e = m15748b;
        f12544f = new C9497U(m15748b);
        f12545g = new ConcurrentHashMap();
        f12546h = new ConcurrentHashMap();
        f12547i = new ConcurrentHashMap();
        f12548j = new ConcurrentHashMap();
        ConcurrentHashMap.KeySetView newKeySet = ConcurrentHashMap.newKeySet();
        AbstractC5444k.m9027g(newKeySet, "newKeySet(...)");
        f12549k = newKeySet;
        f12550l = new C0320d(4);
        f12551m = new C6062z(11);
        f12552n = AbstractC12295c.m19507B(new C0863y(27));
        f12553o = new ConcurrentHashMap();
        C0916o c0916o = AbstractC2554o8.f9208a;
        C12469C c12469c = new C12469C();
        c12469c.f52517c.add(new C2485j9(i8));
        C12469C m4783b = AbstractC2554o8.m4783b(c12469c);
        C2466i4 c2466i4 = C2466i4.f8928b;
        m4783b.m19707c(c2466i4);
        C2438g4 c2438g4 = C2438g4.f8837a;
        m4783b.f52517c.add(c2438g4);
        C3026W c3026w = C3026W.f10909m;
        m4783b.f52519e = c3026w;
        m4783b.f52522h = true;
        m4783b.f52523i = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m4783b.m19706b(20L, timeUnit);
        m4783b.m19708d(30L, timeUnit);
        f12564z = new C12470D(m4783b);
        C12469C c12469c2 = new C12469C();
        c12469c2.f52517c.add(new C2485j9(i8));
        C12469C m4783b2 = AbstractC2554o8.m4783b(c12469c2);
        m4783b2.m19707c(c2466i4);
        m4783b2.f52517c.add(c2438g4);
        m4783b2.f52519e = c3026w;
        m4783b2.f52522h = true;
        m4783b2.f52523i = true;
        m4783b2.f52520f = true;
        m4783b2.m19706b(20L, timeUnit);
        m4783b2.m19708d(30L, timeUnit);
        f12536A = new C12470D(m4783b2);
        f12537B = new C3443s0();
        f12538C = AbstractC1130L.m2244W("vtt", "srt", "ass", "ssa", "ttml", "xml");
    }

    /* renamed from: A */
    public static File m6252A() {
        Context context = f12558t;
        if (context != null) {
            return new File(context.getFilesDir(), "episode-download-subtitles");
        }
        AbstractC5444k.m9032l("appContext");
        throw null;
    }

    /* renamed from: B */
    public static String m6253B(C3414m0 c3414m0) {
        AbstractC5444k.m9028h(c3414m0, "subtitle");
        String m6096d = c3414m0.m6096d();
        if (AbstractC7049p.m12354c1(m6096d)) {
            m6096d = null;
        }
        if (m6096d == null) {
            String m6095c = c3414m0.m6095c();
            String str = AbstractC7049p.m12354c1(m6095c) ? null : m6095c;
            m6096d = str == null ? "sub" : str;
        }
        return AbstractC7056w.m12389G0(m6268z(m6096d), ' ', '-');
    }

    /* renamed from: a */
    public static final void m6254a(C10979b c10979b) {
        C10994q c10994q = c10979b.f46637a;
        AbstractC5444k.m9027g(c10994q, "request");
        C3389h0 m6259g = m6259g(c10994q);
        if (m6259g == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = f12545g;
        C10994q c10994q2 = c10979b.f46637a;
        concurrentHashMap.put(c10994q2.f46720m, m6259g);
        ConcurrentHashMap concurrentHashMap2 = f12546h;
        Uri uri = c10994q2.f46721n;
        String uri2 = uri.toString();
        String str = c10994q2.f46720m;
        concurrentHashMap2.put(uri2, str);
        String host = uri.getHost();
        if (host != null) {
            f12547i.put(host, str);
        }
        f12548j.put(uri.toString(), c10994q2);
    }

    /* renamed from: b */
    public static final Integer m6255b(C10983f c10983f) {
        Comparable comparable;
        C1155x m2292D0 = AbstractC1147p.m2292D0(AbstractC3487a.m6345m0(0, c10983f.m17946e()));
        C0158f c0158f = new C0158f(16, c10983f);
        C6908s c6908s = C6908s.f27715u;
        C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(new C6900k(AbstractC6904o.m12205r0(new C6900k(m2292D0, c0158f, c6908s), new C3173d(8)), new C3173d(9), c6908s), new C3173d(10)));
        if (c6897h.hasNext()) {
            comparable = (Comparable) c6897h.next();
            while (c6897h.hasNext()) {
                Comparable comparable2 = (Comparable) c6897h.next();
                if (comparable.compareTo(comparable2) < 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        return (Integer) comparable;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C3374e0 m6256c(C10979b c10979b) {
        int i8;
        Float f8;
        Float valueOf;
        C10994q c10994q = c10979b.f46637a;
        AbstractC5444k.m9027g(c10994q, "request");
        C3389h0 m6259g = m6259g(c10994q);
        if (m6259g == null) {
            return null;
        }
        float m17918b = c10979b.m17918b();
        List m6087o = m6259g.m6087o();
        int i9 = 0;
        if ((m6087o instanceof Collection) && m6087o.isEmpty()) {
            i8 = 0;
        } else {
            Iterator it = m6087o.iterator();
            while (it.hasNext()) {
                String m6094b = ((C3414m0) it.next()).m6094b();
                if (m6094b != null && new File(m6252A(), m6094b).isFile() && (i9 = i9 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
            i8 = i9;
        }
        String str = c10994q.f46720m;
        AbstractC5444k.m9027g(str, "id");
        String uri = c10994q.f46721n.toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        int i10 = c10979b.f46638b;
        EnumC3399j0 enumC3399j0 = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? i10 != 7 ? EnumC3399j0.f12287m : EnumC3399j0.f12292r : EnumC3399j0.f12291q : EnumC3399j0.f12290p : EnumC3399j0.f12289o : EnumC3399j0.f12288n : EnumC3399j0.f12293s;
        if (i10 == 3) {
            valueOf = Float.valueOf(100.0f);
        } else {
            if (Math.abs(m17918b) > Float.MAX_VALUE || m17918b < 0.0f) {
                f8 = null;
                long m17917a = c10979b.m17917a();
                long j8 = c10979b.f46641e;
                return new C3374e0(str, uri, m6259g, enumC3399j0, f8, m17917a, j8 <= 0 ? Long.valueOf(j8) : null, c10979b.f46640d, m6259g.m6087o().size(), i8, f12553o.containsKey(c10994q.f46720m), c10979b.f46642f);
            }
            valueOf = Float.valueOf(AbstractC3487a.m6300D(m17918b, 0.0f, 100.0f));
        }
        f8 = valueOf;
        long m17917a2 = c10979b.m17917a();
        long j82 = c10979b.f46641e;
        return new C3374e0(str, uri, m6259g, enumC3399j0, f8, m17917a2, j82 <= 0 ? Long.valueOf(j82) : null, c10979b.f46640d, m6259g.m6087o().size(), i8, f12553o.containsKey(c10994q.f46720m), c10979b.f46642f);
    }

    /* renamed from: d */
    public static String m6257d() {
        C3389h0 c3389h0;
        String m6082j;
        String str = f12555q;
        if ((str == null && (str = f12556r) == null) || (c3389h0 = (C3389h0) f12545g.get(str)) == null || (m6082j = c3389h0.m6082j()) == null || AbstractC7049p.m12354c1(m6082j)) {
            return null;
        }
        return m6082j;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m6258f(StreamItem streamItem) {
        boolean z8;
        Object m7903z;
        if (streamItem == null || streamItem.isEmbed()) {
            return false;
        }
        if (!streamItem.isHls()) {
            if (!streamItem.isHls() && !streamItem.isEmbed()) {
                String obj = AbstractC7049p.m12333E1(streamItem.getType()).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = obj.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                if (!AbstractC1130L.m2244W("dash", "mpd", "webrtc").contains(lowerCase)) {
                    try {
                        String path = Uri.parse(streamItem.getUrl()).getPath();
                        if (path == null) {
                            path = "";
                        }
                        m7903z = path.toLowerCase(locale);
                        AbstractC5444k.m9027g(m7903z, "toLowerCase(...)");
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    z8 = !AbstractC7056w.m12383A0((String) (m7903z instanceof C0913l ? "" : m7903z), ".mpd", false);
                    if (z8) {
                        return false;
                    }
                }
            }
            z8 = false;
            if (z8) {
            }
        }
        return true;
    }

    /* renamed from: g */
    public static C3389h0 m6259g(C10994q c10994q) {
        Object m7903z;
        try {
            C11862s c11862s = f12540b;
            byte[] bArr = c10994q.f46726s;
            AbstractC5444k.m9027g(bArr, "data");
            String m12397z0 = AbstractC7056w.m12397z0(bArr);
            c11862s.getClass();
            m7903z = (C3389h0) c11862s.m19038b(m12397z0, C3389h0.Companion.serializer());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Episode download metadata invalid id=" + c10994q.f46720m, m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        return (C3389h0) m7903z;
    }

    /* renamed from: h */
    public static String m6260h(String str) {
        AbstractC5444k.m9028h(str, "seriesFolder");
        return Environment.DIRECTORY_DOWNLOADS + "/Frog Anime/" + str + "/";
    }

    /* renamed from: i */
    public static C3434q0 m6261i(StreamItem streamItem) {
        Object m7903z;
        try {
            String path = Uri.parse(streamItem.getUrl()).getPath();
            if (path == null) {
                path = "";
            }
            m7903z = path.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(m7903z, "toLowerCase(...)");
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        String str = (String) (m7903z instanceof C0913l ? "" : m7903z);
        return (AbstractC7056w.m12383A0(str, ".webm", false) || AbstractC7056w.m12384B0(streamItem.getType(), "webm", true)) ? new C3434q0("webm", "video/webm") : (AbstractC7056w.m12383A0(str, ".mkv", false) || AbstractC7056w.m12384B0(streamItem.getType(), "mkv", true)) ? new C3434q0("mkv", "video/x-matroska") : new C3434q0("mp4", "video/mp4");
    }

    /* renamed from: j */
    public static void m6262j(String str, C3389h0 c3389h0) {
        if (c3389h0.m6087o().isEmpty()) {
            return;
        }
        C7636F0 m13243x = AbstractC7635F.m13243x(f12541c, null, EnumC7633E.f31444n, new C3447t0(c3389h0, str, null), 1);
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) f12553o.put(str, m13243x);
        if (interfaceC7692l0 != null) {
            interfaceC7692l0.mo13203c(null);
        }
        m6266u();
        m13243x.start();
    }

    /* renamed from: n */
    public static void m6263n(String str) {
        Object value;
        C9528m0 c9528m0 = f12543e;
        do {
            value = c9528m0.getValue();
        } while (!c9528m0.m15771h(value, AbstractC1125G.m2227f0(str, (Map) value)));
        if (AbstractC5444k.m9023c(f12556r, str)) {
            f12556r = null;
        }
    }

    /* renamed from: o */
    public static String m6264o(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "category");
        AbstractC5444k.m9028h(str2, "episodeNumber");
        String lowerCase = AbstractC7049p.m12333E1(str).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return "episode:" + i8 + ":" + lowerCase + ":" + AbstractC7049p.m12333E1(str2).toString();
    }

    /* renamed from: s */
    public static void m6265s(int i8, EnumC2935s enumC2935s, C3389h0 c3389h0, InterfaceC5042c interfaceC5042c, StreamItem streamItem, String str) {
        C1300c c1300c = new C1300c();
        c1300c.m2682c(str);
        c1300c.m2686g(streamItem.getUrl());
        c1300c.m2683d();
        C4662M m2680a = c1300c.m2680a();
        C10127h c10127h = new C10127h(11);
        C3424o0 c3424o0 = f12561w;
        if (c3424o0 == null) {
            AbstractC5444k.m9032l("upstreamFactory");
            throw null;
        }
        c10127h.m16227H(c3424o0);
        Context context = f12558t;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        c10127h.m16228I(new C7448m(context));
        c10127h.m16240r(m2680a).m17948g(new C0585z(i8, enumC2935s, c3389h0, interfaceC5042c, streamItem, str));
    }

    /* renamed from: u */
    public static void m6266u() {
        if (f12554p) {
            AbstractC7635F.m13243x(f12541c, null, null, new C3459w0(2, null), 3);
        }
    }

    /* renamed from: v */
    public static void m6267v(String str) {
        AbstractC5444k.m9028h(str, "id");
        f12549k.remove(str);
    }

    /* renamed from: z */
    public static String m6268z(String str) {
        String m12334F1 = AbstractC7049p.m12334F1(AbstractC8939a.m14907a("\\s+").m12327g(AbstractC8939a.m14907a("[\\\\/:*?\"<>|\\p{Cntrl}]").m12327g(AbstractC7049p.m12333E1(str).toString(), "_"), " "), '.', ' ');
        return AbstractC7049p.m12354c1(m12334F1) ? "Episode" : m12334F1;
    }

    /* renamed from: e */
    public final C4662M m6269e(Context context, String str, C1300c c1300c) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "uri");
        m6273p(context);
        C10994q c10994q = (C10994q) f12548j.get(str);
        if (c10994q == null) {
            return c1300c.m2680a();
        }
        C1300c m7714a = c10994q.m17972b(c1300c).m7714a();
        m7714a.m2682c(str);
        return m7714a.m2680a();
    }

    /* renamed from: k */
    public final C9497U m6270k(Context context) {
        AbstractC5444k.m9028h(context, "context");
        m6273p(context);
        return new C9497U(f12542d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x015f, code lost:
    
        if (r12 != null) goto L42;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6271l(Context context, C3389h0 c3389h0, StreamItem streamItem, EnumC2935s enumC2935s, InterfaceC5042c interfaceC5042c) {
        Object m7903z;
        C10994q m16748a;
        Context context2;
        StreamItem streamItem2;
        String str;
        StreamItem streamItem3 = streamItem;
        EnumC2935s enumC2935s2 = enumC2935s;
        InterfaceC5042c interfaceC5042c2 = interfaceC5042c;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c3389h0, "metadata");
        AbstractC5444k.m9028h(streamItem3, "requestedStream");
        AbstractC5444k.m9028h(enumC2935s2, "quality");
        m6273p(context);
        if (!m6258f(streamItem3)) {
            interfaceC5042c2.mo350c(new C0914m(AbstractC4759u.m7903z(new IllegalArgumentException("This stream cannot be downloaded"))));
            return;
        }
        String m6264o = m6264o(c3389h0.m6077e(), c3389h0.m6074b(), c3389h0.m6078f());
        StreamItem m5859a = AbstractC3304N1.m5859a(streamItem3, m6268z(c3389h0.m6086n()) + " " + c3389h0.m6078f() + ".mp4");
        if (m5859a != null) {
            AbstractC10980c.m17938t("Kwik download taking the progressive MP4 id=", m6264o, C3057n0.f11008a);
        }
        if (m5859a != null) {
            streamItem3 = m5859a;
        }
        String playlistKey = streamItem3.getPlaylistKey();
        List m6087o = c3389h0.m6087o();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m6087o) {
            if (hashSet.add(((C3414m0) obj).m6098f())) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C3414m0 c3414m0 = (C3414m0) obj2;
            String obj3 = AbstractC7049p.m12333E1(c3414m0.m6096d()).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj3.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            String lowerCase2 = AbstractC7049p.m12333E1(c3414m0.m6095c()).toString().toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
            if (hashSet2.add(new C0911j(lowerCase, lowerCase2))) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj4 = arrayList2.get(i10);
            i10++;
            int i11 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C3414m0 c3414m02 = (C3414m0) obj4;
            String m6094b = c3414m02.m6094b();
            if (m6094b == null) {
                String m6098f = c3414m02.m6098f();
                String m6097e = c3414m02.m6097e();
                String lastPathSegment = Uri.parse(m6098f).getLastPathSegment();
                if (lastPathSegment != null) {
                    streamItem2 = streamItem3;
                    String lowerCase3 = AbstractC7049p.m12375x1('.', lastPathSegment, "").toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                    str = f12538C.contains(lowerCase3) ? lowerCase3 : null;
                } else {
                    streamItem2 = streamItem3;
                }
                str = AbstractC3452u1.m6247f(m6097e);
                if (str == null) {
                    str = "vtt";
                }
                m6094b = AbstractC3487a.m6337i0(m6264o.hashCode(), 16) + "-" + i8 + "." + str;
            } else {
                streamItem2 = streamItem3;
            }
            arrayList3.add(C3414m0.m6093a(c3414m02, m6094b));
            streamItem3 = streamItem2;
            i8 = i11;
        }
        StreamItem streamItem4 = streamItem3;
        C3389h0 m6073a = C3389h0.m6073a(c3389h0, playlistKey, arrayList3, streamItem4.isHls() ? enumC2935s2.f10606n : streamItem4.getLabel(), streamItem4.isHls() ? "hls" : "direct", enumC2935s2.f10605m, 1843199);
        f12545g.put(m6264o, m6073a);
        f12546h.put(streamItem4.getUrl(), m6264o);
        String host = Uri.parse(streamItem4.getUrl()).getHost();
        if (host != null) {
            f12547i.put(host, m6264o);
        }
        f12556r = m6264o;
        C9528m0 c9528m0 = f12543e;
        while (true) {
            Object value = c9528m0.getValue();
            if (c9528m0.m15771h(value, AbstractC1125G.m2230i0((Map) value, new C0911j(m6264o, m6073a)))) {
                break;
            }
            enumC2935s2 = enumC2935s;
            interfaceC5042c2 = interfaceC5042c;
            m6264o = m6264o;
        }
        if (streamItem4.isHls()) {
            m6265s(1, enumC2935s2, m6073a, interfaceC5042c2, streamItem4, m6264o);
            return;
        }
        try {
            C11862s c11862s = f12540b;
            c11862s.getClass();
            byte[] bytes = c11862s.m19039c(C3389h0.Companion.serializer(), m6073a).getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            C10450g1 c10450g1 = new C10450g1(Uri.parse(streamItem4.getUrl()), m6264o);
            c10450g1.m16752e(m6261i(streamItem4).m6113a());
            c10450g1.m16750c(bytes);
            m16748a = c10450g1.m16748a();
            f12548j.put(m16748a.f46721n.toString(), m16748a);
            context2 = f12558t;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (context2 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractServiceC10996s.m17977c(context2, m16748a);
        C3057n0 c3057n0 = C3057n0.f11008a;
        String m6083k = m6073a.m6083k();
        String host2 = m16748a.f46721n.getHost();
        if (host2 == null) {
            host2 = "unknown";
        }
        c3057n0.m5415e("Direct episode download queued id=" + m6264o + " provider=" + m6083k + " host=" + host2 + " quality=" + m6073a.m6084l());
        m6262j(m6264o, m6073a);
        m7903z = C0900B.f3255a;
        m6263n(m6264o);
        interfaceC5042c2.mo350c(new C0914m(m7903z));
    }

    /* renamed from: m */
    public final C6319e m6272m(Context context) {
        AbstractC5444k.m9028h(context, "context");
        m6273p(context);
        C3424o0 c3424o0 = f12561w;
        if (c3424o0 != null) {
            return m6276t(context, c3424o0);
        }
        AbstractC5444k.m9032l("upstreamFactory");
        throw null;
    }

    /* renamed from: p */
    public final void m6273p(Context context) {
        AbstractC5444k.m9028h(context, "context");
        if (f12554p) {
            return;
        }
        synchronized (this) {
            if (f12554p) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            f12558t = applicationContext;
            C3266E c3266e = C3266E.f11789b;
            if (applicationContext == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            f12559u = c3266e.m5837b(applicationContext);
            Context context2 = f12558t;
            if (context2 == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            File file = new File(context2.getFilesDir(), "episode-downloads");
            C6333s c6333s = new C6333s();
            InterfaceC5786a interfaceC5786a = f12559u;
            if (interfaceC5786a == null) {
                AbstractC5444k.m9032l("databaseProvider");
                throw null;
            }
            f12560v = new C6336v(file, c6333s, interfaceC5786a);
            f12563y = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36";
            C6491A c6491a = new C6491A(f12536A, 16);
            String str = f12563y;
            if (str == null) {
                AbstractC5444k.m9032l("userAgent");
                throw null;
            }
            c6491a.f26216p = str;
            f12561w = new C3424o0(1, new C6496e(new C3424o0(0, c6491a), 8, new C0385a(1)));
            Context context3 = f12558t;
            if (context3 == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            InterfaceC5786a interfaceC5786a2 = f12559u;
            if (interfaceC5786a2 == null) {
                AbstractC5444k.m9032l("databaseProvider");
                throw null;
            }
            C6336v c6336v = f12560v;
            if (c6336v == null) {
                AbstractC5444k.m9032l("downloadCache");
                throw null;
            }
            C3424o0 c3424o0 = f12561w;
            if (c3424o0 == null) {
                AbstractC5444k.m9032l("upstreamFactory");
                throw null;
            }
            Object value = f12552n.getValue();
            AbstractC5444k.m9027g(value, "getValue(...)");
            C10989l c10989l = new C10989l(context3, interfaceC5786a2, c6336v, c3424o0, (Executor) value);
            if (c10989l.f46708j != 1) {
                c10989l.f46708j = 1;
                c10989l.f46704f++;
                c10989l.f46701c.obtainMessage(5, 1, 0).sendToTarget();
            }
            C3443s0 c3443s0 = f12537B;
            c3443s0.getClass();
            c10989l.f46703e.add(c3443s0);
            f12562x = c10989l;
            f12554p = true;
            m6266u();
            C3057n0.f11008a.m5415e("EpisodeDownloads initialized");
            C3355a1 c3355a1 = C3355a1.f12085a;
            Context context4 = f12558t;
            if (context4 != null) {
                c3355a1.m5984g(context4);
            } else {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
        }
    }

    /* renamed from: q */
    public final void m6274q(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "id");
        m6273p(context);
        Context context2 = f12558t;
        if (context2 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractServiceC10996s.m17979e(1, context2, str);
        C3057n0.f11008a.m5415e("Episode download paused id=".concat(str));
    }

    /* renamed from: r */
    public final void m6275r(EpisodeDownloadService episodeDownloadService) {
        m6273p(episodeDownloadService);
        C10989l c10989l = f12562x;
        if (c10989l == null) {
            AbstractC5444k.m9032l("manager");
            throw null;
        }
        List list = c10989l.f46711m;
        AbstractC5444k.m9027g(list, "getCurrentDownloads(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i8 = ((C10979b) obj).f46638b;
            if (i8 == 0 || i8 == 2 || i8 == 7) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C10979b c10979b = (C10979b) obj2;
            C10989l c10989l2 = f12562x;
            if (c10989l2 == null) {
                AbstractC5444k.m9032l("manager");
                throw null;
            }
            c10989l2.m17966d(2, c10979b.f46637a.f46720m);
        }
        C3057n0.f11008a.m5415e("Episode downloads paused after foreground-service timeout");
    }

    /* renamed from: t */
    public final C6319e m6276t(Context context, InterfaceC5883g interfaceC5883g) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(interfaceC5883g, "upstream");
        C6319e c6319e = new C6319e();
        m6273p(context);
        C6336v c6336v = f12560v;
        if (c6336v == null) {
            AbstractC5444k.m9032l("downloadCache");
            throw null;
        }
        c6319e.f25517m = c6336v;
        c6319e.f25519o = interfaceC5883g;
        c6319e.f25518n = true;
        c6319e.f25520p = 2;
        return c6319e;
    }

    /* renamed from: w */
    public final void m6277w(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "id");
        m6273p(context);
        Context context2 = f12558t;
        if (context2 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractServiceC10996s.m17978d(context2, str);
        C3057n0.f11008a.m5415e("Episode download remove requested id=".concat(str));
    }

    /* renamed from: x */
    public final void m6278x(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "id");
        m6273p(context);
        Context context2 = f12558t;
        if (context2 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractServiceC10996s.m17979e(0, context2, str);
        C3057n0.f11008a.m5415e("Episode download resumed id=".concat(str));
    }

    /* renamed from: y */
    public final void m6279y(Context context, String str) {
        Object obj;
        C10994q c10994q;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "id");
        m6273p(context);
        C10989l c10989l = f12562x;
        if (c10989l == null) {
            AbstractC5444k.m9032l("manager");
            throw null;
        }
        List list = c10989l.f46711m;
        AbstractC5444k.m9027g(list, "getCurrentDownloads(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC5444k.m9023c(((C10979b) obj).f46637a.f46720m, str)) {
                    break;
                }
            }
        }
        C10979b c10979b = (C10979b) obj;
        if (c10979b == null || (c10994q = c10979b.f46637a) == null) {
            C10989l c10989l2 = f12562x;
            if (c10989l2 == null) {
                AbstractC5444k.m9032l("manager");
                throw null;
            }
            C10979b m17911d = c10989l2.f46700b.m17911d(str);
            c10994q = m17911d != null ? m17911d.f46637a : null;
        }
        if (c10994q == null) {
            C3057n0.f11008a.m5415e("Episode download retry found no request id=".concat(str));
            return;
        }
        Context context2 = f12558t;
        if (context2 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractServiceC10996s.m17977c(context2, c10994q);
        Context context3 = f12558t;
        if (context3 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractServiceC10996s.m17979e(0, context3, str);
        C3057n0.f11008a.m5415e("Episode download retry requested id=".concat(str));
    }
}
