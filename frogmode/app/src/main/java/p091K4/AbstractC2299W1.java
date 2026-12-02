package p091K4;

import java.util.ArrayList;
import p050F6.AbstractC1145n;
import p050F6.C1127I;
import p050F6.C1157z;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.W1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2299W1 {

    /* renamed from: a */
    public static final C7047n f8329a;

    /* renamed from: b */
    public static final C7047n f8330b;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f8329a = new C7047n("<meta[^>]*\\bname=[\"']ao-search-token[\"'][^>]*\\bcontent=[\"']([^\"']+)[\"']", enumC7048o);
        f8330b = new C7047n("<meta[^>]*\\bcontent=[\"']([^\"']+)[\"'][^>]*\\bname=[\"']ao-search-token[\"']", enumC7048o);
    }

    /* renamed from: a */
    public static C2273U1 m4438a(C11869z c11869z) {
        if (c11869z == null) {
            throw new IllegalStateException("AnimeOnsen returned no detail payload");
        }
        Object obj = c11869z.get("mal_id");
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        Integer m19051h = abstractC11841E != null ? AbstractC11858o.m19051h(abstractC11841E) : null;
        Object obj2 = c11869z.get("total_episodes");
        AbstractC11841E abstractC11841E2 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
        Integer m19051h2 = abstractC11841E2 != null ? AbstractC11858o.m19051h(abstractC11841E2) : null;
        return new C2273U1(m19051h2 != null ? m19051h2.intValue() : 0, m19051h);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m4439b(C11869z c11869z) {
        String m4442e;
        C2286V1 c2286v1;
        AbstractC11857n abstractC11857n = c11869z != null ? (AbstractC11857n) c11869z.get("hits") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n2 : iterable) {
            C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
            if (c11869z2 != null && (m4442e = m4442e("content_id", c11869z2)) != null) {
                if (AbstractC7049p.m12354c1(m4442e)) {
                    m4442e = null;
                }
                if (m4442e != null) {
                    ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{m4442e("content_title", c11869z2), m4442e("content_title_en", c11869z2), m4442e("content_title_jp", c11869z2)});
                    ArrayList arrayList2 = new ArrayList();
                    int size = m2276j0.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = m2276j0.get(i8);
                        i8++;
                        if (!AbstractC7049p.m12354c1((String) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    c2286v1 = new C2286V1(m4442e, arrayList2);
                    if (c2286v1 == null) {
                        arrayList.add(c2286v1);
                    }
                }
            }
            c2286v1 = null;
            if (c2286v1 == null) {
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static String m4440c(String str) {
        C7045l m12323b = f8329a.m12323b(str, 0);
        if (m12323b == null) {
            m12323b = f8330b.m12323b(str, 0);
        }
        if (m12323b != null) {
            return (String) ((C1127I) m12323b.m12317a()).get(1);
        }
        return null;
    }

    /* renamed from: d */
    public static Double m4441d(String str, C11869z c11869z) {
        String obj;
        Object obj2 = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
        if (abstractC11841E != null) {
            C11557A c11557a = AbstractC11858o.f50173a;
            Double m12381w0 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
            if (m12381w0 != null) {
                return m12381w0;
            }
            String m19048e = AbstractC11858o.m19048e(abstractC11841E);
            if (m19048e != null && (obj = AbstractC7049p.m12333E1(m19048e).toString()) != null) {
                return AbstractC7055v.m12381w0(obj);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static String m4442e(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }
}
