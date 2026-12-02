package p091K4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;
import p442z0.AbstractC12295c;

/* renamed from: K4.Pc */
/* loaded from: classes3.dex */
public abstract class AbstractC2216Pc {

    /* renamed from: a */
    public static final C7047n f8058a;

    /* renamed from: b */
    public static final C7047n f8059b;

    /* renamed from: c */
    public static final C7047n f8060c;

    /* renamed from: d */
    public static final C7047n f8061d;

    /* renamed from: e */
    public static final C7047n f8062e;

    /* renamed from: f */
    public static final C7047n f8063f;

    /* renamed from: g */
    public static final C7047n f8064g;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f8058a = new C7047n("<div\\b[^>]*\\bclass\\s*=\\s*['\"][^'\"]*\\bpublic-list-box\\b[^'\"]*\\bsearch-box\\b", enumC7048o);
        f8059b = new C7047n("/pic/cover/[^\"'\\s)]*?/(\\d+)_[^\"'\\s)]*\\.(?:jpg|jpeg|png|webp)", enumC7048o);
        f8060c = new C7047n("href\\s*=\\s*['\"](/bangumi/\\d+\\.html)['\"]", enumC7048o);
        f8061d = new C7047n("<a\\b[^>]*\\bhref\\s*=\\s*['\"](/watch/\\d+/(\\d+)/\\d+\\.html)['\"][^>]*>([\\s\\S]*?)</a>", enumC7048o);
        f8062e = new C7047n("第\\s*0*(\\d+)\\s*[话話集]");
        f8063f = new C7047n("player_\\w+\\s*=\\s*(\\{[\\s\\S]*?\\})\\s*[;<]", enumC7048o);
        f8064g = new C7047n("[\"']url[\"']\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
    }

    /* renamed from: a */
    public static List m4379a(String str) {
        C2202Oc c2202Oc;
        String str2;
        Integer m12394L0;
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f8061d.f28388m.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            if (group == null) {
                group = "";
            }
            String group2 = matcher.group(2);
            if (group2 == null) {
                group2 = "";
            }
            String group3 = matcher.group(3);
            C7045l m12323b = f8062e.m12323b(AbstractC2017B9.m4174n(group3 != null ? group3 : ""), 0);
            if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null || (m12394L0 = AbstractC7056w.m12394L0(str2)) == null) {
                c2202Oc = null;
            } else {
                int intValue = m12394L0.intValue();
                Integer m12394L02 = AbstractC7056w.m12394L0(group2);
                c2202Oc = new C2202Oc(intValue, m12394L02 != null ? m12394L02.intValue() : 0, group);
            }
            if (c2202Oc != null) {
                arrayList.add(c2202Oc);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C2202Oc c2202Oc2 = (C2202Oc) obj;
            if (hashSet.add(new C0911j(Integer.valueOf(c2202Oc2.f8009b), Integer.valueOf(c2202Oc2.f8008a)))) {
                arrayList2.add(obj);
            }
        }
        return AbstractC1147p.m2324j1(arrayList2, AbstractC12295c.m19534k(new C2171M9(22), new C2171M9(23)));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[LOOP:1: B:23:0x0048->B:42:?, LOOP_END, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m4380b(C11869z c11869z, int i8) {
        Integer m19051h;
        String m513n;
        String valueOf = String.valueOf(i8);
        AbstractC11857n abstractC11857n = c11869z != null ? (AbstractC11857n) c11869z.get("list") : null;
        C11849f c11849f = abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null;
        if (c11849f != null) {
            ArrayList arrayList = new ArrayList();
            for (AbstractC11857n abstractC11857n2 : c11849f.f50146m) {
                C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                if (c11869z2 != null) {
                    arrayList.add(c11869z2);
                }
            }
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList.get(i9);
                i9++;
                C11869z c11869z3 = (C11869z) obj;
                Object obj2 = c11869z3.get("pic");
                AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                String m19048e = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
                if (m19048e == null) {
                    m19048e = "";
                }
                C7045l m12323b = f8059b.m12323b(m19048e, 0);
                if (AbstractC5444k.m9023c(m12323b != null ? (String) ((C1127I) m12323b.m12317a()).get(1) : null, valueOf)) {
                    Object obj3 = c11869z3.get("id");
                    AbstractC11841E abstractC11841E2 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                    if (abstractC11841E2 != null && (m19051h = AbstractC11858o.m19051h(abstractC11841E2)) != null) {
                        m513n = AbstractC0203L.m513n("/bangumi/", m19051h.intValue(), ".html");
                        if (m513n == null) {
                            return m513n;
                        }
                    }
                }
                m513n = null;
                if (m513n == null) {
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m4381c(int i8, String str) {
        C7045l m12323b;
        String valueOf = String.valueOf(i8);
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(f8058a, str), new C2171M9(21)));
        List list = m12199B0;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            int intValue = ((Number) obj).intValue();
            Integer num = (Integer) AbstractC1147p.m2302N0(i10, m12199B0);
            String substring = str.substring(intValue, num != null ? num.intValue() : str.length());
            AbstractC5444k.m9027g(substring, "substring(...)");
            arrayList.add(substring);
            i9 = i10;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            String str2 = (String) obj2;
            C7045l m12323b2 = f8059b.m12323b(str2, 0);
            String str3 = (AbstractC5444k.m9023c(m12323b2 != null ? (String) ((C1127I) m12323b2.m12317a()).get(1) : null, valueOf) && (m12323b = f8060c.m12323b(str2, 0)) != null) ? (String) ((C1127I) m12323b.m12317a()).get(1) : null;
            if (str3 != null) {
                return str3;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static String m4382d(String str) {
        String str2;
        C7045l m12323b;
        String str3;
        C7045l m12323b2 = f8063f.m12323b(str, 0);
        if (m12323b2 == null || (str2 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null || (m12323b = f8064g.m12323b(str2, 0)) == null || (str3 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            return null;
        }
        String obj = AbstractC7049p.m12333E1(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str3, "\\/", "/", false), "\\\\", "\\", false)).toString();
        if (AbstractC7056w.m12391I0(obj, "http", false)) {
            return obj;
        }
        return null;
    }
}
