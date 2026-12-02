package p091K4;

import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p152R6.C3998j;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p333m0.AbstractC10102f;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: K4.Dc */
/* loaded from: classes3.dex */
public final class C2048Dc {

    /* renamed from: a */
    public static final C7047n f7424a;

    /* renamed from: b */
    public static final C7047n f7425b;

    /* renamed from: c */
    public static final C7047n f7426c;

    /* renamed from: d */
    public static final C7047n f7427d;

    /* renamed from: e */
    public static final C7047n f7428e;

    /* renamed from: f */
    public static final C7047n f7429f;

    /* renamed from: g */
    public static final C7047n f7430g;

    /* renamed from: h */
    public static final C7047n f7431h;

    /* renamed from: i */
    public static final C7047n f7432i;

    /* renamed from: j */
    public static final C7047n f7433j;

    /* renamed from: k */
    public static final Set f7434k;

    /* renamed from: l */
    public static final C7047n f7435l;

    /* renamed from: m */
    public static final C11862s f7436m;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f7424a = new C7047n("<a\\b[^>]*>", enumC7048o);
        f7425b = new C7047n("<iframe\\b[^>]*>", enumC7048o);
        f7426c = new C7047n("<p\\b[^>]*>[\\s\\S]*?</p>", enumC7048o);
        f7427d = new C7047n("<span\\b[^>]*>[\\s\\S]*?</span>", enumC7048o);
        f7428e = new C7047n("^Episode\\s*0*(\\d+)\\b", enumC7048o);
        f7429f = new C7047n("\\b(2160p|1080p|720p|480p|360p|4k)\\b", enumC7048o);
        f7430g = new C7047n("\\s+");
        f7431h = new C7047n("/file/", enumC7048o);
        f7432i = new C7047n("(-\\d+x)\\d+(?=/|$)", enumC7048o);
        f7433j = new C7047n("[?&]url=([A-Za-z0-9+/=_-]+)");
        f7434k = AbstractC1130L.m2244W("youtube.com", "youtu.be", "youtube-nocookie.com");
        f7435l = new C7047n("\\s*(?:[-–—:|]\\s*)?\\b(?:Season\\s*\\d+|Episodes?|Hindi|Tamil|Telugu|Multi\\s*Audio|Dual\\s*Audio|Download|Watch|Movie|Film)\\b", enumC7048o);
        f7436m = AbstractC10102f.m16041H(new C2171M9(13));
    }

    /* renamed from: a */
    public static final int m4215a(String str) {
        if (AbstractC7049p.m12340O0(str, "short", true)) {
            return 0;
        }
        if (AbstractC7049p.m12340O0(str, "moly", true)) {
            return 1;
        }
        if (AbstractC7049p.m12340O0(str, "turbo", true)) {
            return 2;
        }
        if (AbstractC7049p.m12340O0(str, "ruby", true)) {
            return 3;
        }
        if (AbstractC7049p.m12340O0(str, "multi", true)) {
            return 4;
        }
        if (str.equalsIgnoreCase("play")) {
            return 5;
        }
        if (AbstractC7049p.m12340O0(str, "cloud", true)) {
            return 6;
        }
        if (AbstractC7049p.m12340O0(str, "strm", true)) {
            return 7;
        }
        return AbstractC7049p.m12340O0(str, "watch", true) ? 20 : 10;
    }

    /* renamed from: b */
    public static boolean m4216b(String str) {
        Object m7903z;
        AbstractC5444k.m9028h(str, "url");
        try {
            String host = new URI(str).getHost();
            if (host == null) {
                host = "";
            }
            boolean z8 = true;
            if (!AbstractC7049p.m12340O0(host, "toonstream", true) && !AbstractC7049p.m12340O0(host, "toon-stream", true)) {
                z8 = false;
            }
            m7903z = Boolean.valueOf(z8);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj;
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* renamed from: c */
    public static ArrayList m4217c(String str, String str2) {
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(f7426c, str), new C2171M9(18)));
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        int i9 = 0;
        for (Object obj : m12199B0) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C2006Ac c2006Ac = (C2006Ac) obj;
            C2006Ac c2006Ac2 = (C2006Ac) AbstractC1147p.m2302N0(i10, m12199B0);
            String substring = str.substring(c2006Ac.f7248b, c2006Ac2 != null ? c2006Ac2.f7247a : str.length());
            AbstractC5444k.m9027g(substring, "substring(...)");
            C6892c m12321c = C7047n.m12321c(f7424a, substring);
            int i11 = c2006Ac.f7249c;
            ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(m12321c, new C2172Ma(str2, i11, 1)), new C2171M9(14))), m4218d(substring, str2));
            C2712zc c2712zc = m2317c1.isEmpty() ? null : new C2712zc(i11, m2317c1);
            if (c2712zc != null) {
                arrayList.add(c2712zc);
            }
            i9 = i10;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (hashSet.add(Integer.valueOf(((C2712zc) obj2).f9695a))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* renamed from: d */
    public static List m4218d(String str, String str2) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(new C6900k(C7047n.m12321c(f7426c, str), new C1995A1(str2, 5), C6908s.f27715u), new C2171M9(15)));
    }

    /* renamed from: e */
    public static List m4219e(String str, String str2) {
        return AbstractC6904o.m12199B0(new C3998j(AbstractC6904o.m12204q0(new C3998j(AbstractC6904o.m12211x0(C7047n.m12321c(f7425b, str), new C1995A1(str2, 6)), new C2698yc(0, AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(f7427d, str), new C2171M9(16)))), 3), new C2171M9(17)), new C2228Qa(8), 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x002b A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m4220f(String str) {
        Object m7903z;
        String m19048e;
        String m19048e2;
        C2034Cc c2034Cc;
        try {
            Object m19040d = f7436m.m19040d(str);
            m7903z = m19040d instanceof C11849f ? (C11849f) m19040d : null;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        C11849f c11849f = (C11849f) m7903z;
        if (c11849f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : c11849f.f50146m) {
            C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z != null) {
                Object obj = c11869z.get("subtype");
                AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
                String m19048e3 = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
                if (m19048e3 == null || m19048e3.equalsIgnoreCase("post")) {
                    Object obj2 = c11869z.get("url");
                    AbstractC11841E abstractC11841E2 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                    if (abstractC11841E2 != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E2)) != null) {
                        if (AbstractC7049p.m12354c1(m19048e)) {
                            m19048e = null;
                        }
                        if (m19048e != null) {
                            Object obj3 = c11869z.get("title");
                            AbstractC11841E abstractC11841E3 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                            if (abstractC11841E3 != null && (m19048e2 = AbstractC11858o.m19048e(abstractC11841E3)) != null) {
                                String m4166f = AbstractC2017B9.m4166f(m19048e2);
                                if (AbstractC7049p.m12354c1(m4166f)) {
                                    m4166f = null;
                                }
                                if (m4166f != null) {
                                    c2034Cc = new C2034Cc(m19048e, m4166f);
                                    if (c2034Cc == null) {
                                        arrayList.add(c2034Cc);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            c2034Cc = null;
            if (c2034Cc == null) {
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj4 = arrayList.get(i8);
            i8++;
            if (hashSet.add(((C2034Cc) obj4).f7371a)) {
                arrayList2.add(obj4);
            }
        }
        return arrayList2;
    }

    /* renamed from: g */
    public static Integer m4221g(String str) {
        AbstractC5444k.m9028h(str, "title");
        C7047n c7047n = AbstractC2051E1.f7446a;
        return AbstractC2017B9.m4173m(str);
    }

    /* renamed from: h */
    public static String m4222h(String str) {
        C6434f m12318b;
        AbstractC5444k.m9028h(str, "title");
        C7045l m12323b = f7435l.m12323b(str, 0);
        String substring = str.substring(0, (m12323b == null || (m12318b = m12323b.m12318b()) == null) ? str.length() : m12318b.f25935m);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return AbstractC7049p.m12333E1(AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(substring).toString(), '-', 8211, 8212, ':', '|', '(', '[')).toString();
    }
}
