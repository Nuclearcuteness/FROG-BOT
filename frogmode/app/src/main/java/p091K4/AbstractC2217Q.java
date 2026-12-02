package p091K4;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0917p;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p059G6.C1329g;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.Q */
/* loaded from: classes.dex */
public abstract class AbstractC2217Q {

    /* renamed from: a */
    public static final C2244S f8065a = new C2244S();

    /* renamed from: a */
    public static final C2568p8 m4383a(C11869z c11869z) {
        AbstractC11857n abstractC11857n;
        Integer m19051h;
        if (c11869z == null || (abstractC11857n = (AbstractC11857n) c11869z.get("year")) == null || (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n))) == null) {
            return null;
        }
        int intValue = m19051h.intValue();
        AbstractC11857n abstractC11857n2 = (AbstractC11857n) c11869z.get("month");
        Integer m19051h2 = abstractC11857n2 != null ? AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n2)) : null;
        AbstractC11857n abstractC11857n3 = (AbstractC11857n) c11869z.get("day");
        return new C2568p8(intValue, m19051h2, abstractC11857n3 != null ? AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n3)) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List m4384b(String str) {
        ?? m7903z;
        AbstractC11857n abstractC11857n;
        String m19048e;
        AbstractC11857n abstractC11857n2;
        C1157z c1157z = C1157z.f3959m;
        try {
            Object obj = AbstractC11858o.m19053j(AbstractC11847d.f50142d.m19040d(str)).get("errors");
            Iterable<AbstractC11857n> iterable = obj instanceof C11849f ? (C11849f) obj : null;
            if (iterable == null) {
                iterable = c1157z;
            }
            m7903z = new ArrayList();
            for (AbstractC11857n abstractC11857n3 : iterable) {
                C11869z c11869z = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                if (c11869z != null && (abstractC11857n = (AbstractC11857n) c11869z.get("message")) != null && (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n))) != null) {
                    Object obj2 = c11869z.get("extensions");
                    C11869z c11869z2 = obj2 instanceof C11869z ? (C11869z) obj2 : null;
                    String m19048e2 = (c11869z2 == null || (abstractC11857n2 = (AbstractC11857n) c11869z2.get("status")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n2));
                    if (m19048e2 != null) {
                        m19048e = m19048e + " (" + m19048e2 + ")";
                    }
                    if (m19048e == null) {
                        m7903z.add(m19048e);
                    }
                }
                m19048e = null;
                if (m19048e == null) {
                }
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            c1157z = m7903z;
        }
        return c1157z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r2 != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        r0 = "CURRENT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        if (r2 != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0077, code lost:
    
        if (r2 != false) goto L36;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2457h9 m4385c(C2443g9 c2443g9, int i8, Integer num) {
        String str = null;
        if (i8 >= 1) {
            boolean z8 = false;
            if (num != null) {
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null && i8 >= num.intValue()) {
                    z8 = true;
                }
            }
            if (AbstractC5444k.m9023c(c2443g9 != null ? c2443g9.m4654e() : null, "REPEATING") && z8) {
                return new C2457h9(i8, Integer.valueOf(c2443g9.m4652c() + 1), "COMPLETED");
            }
            if (c2443g9 == null || i8 > c2443g9.m4651b()) {
                if (!AbstractC5444k.m9023c(c2443g9 != null ? c2443g9.m4654e() : null, "COMPLETED")) {
                    if (c2443g9 != null) {
                        if (!AbstractC5444k.m9023c(c2443g9.m4654e(), "PLANNING")) {
                            if (AbstractC5444k.m9023c(c2443g9.m4654e(), "CURRENT")) {
                            }
                        }
                        str = "COMPLETED";
                    }
                    return new C2457h9(i8, str);
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final C2375bb m4386d(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str2, "target");
        return (str2.equals("REPEATING") && AbstractC5444k.m9023c(str, "COMPLETED")) ? new C2375bb(2, null) : (str2.equals("COMPLETED") && AbstractC5444k.m9023c(str, "REPEATING")) ? new C2375bb(1, Integer.valueOf(i8 + 1)) : new C2375bb(3, null);
    }

    /* renamed from: e */
    public static final C0917p m4387e(C2443g9 c2443g9, Integer num) {
        C2568p8 m4650a;
        C2568p8 m4653d;
        int i8 = 0;
        C1329g c1329g = new C1329g();
        if (num != null) {
        }
        C0911j c0911j = null;
        C0911j c0911j2 = (c2443g9 == null || (m4653d = c2443g9.m4653d()) == null) ? null : new C0911j("startedAt", m4653d);
        if (c2443g9 != null && (m4650a = c2443g9.m4650a()) != null) {
            c0911j = new C0911j("completedAt", m4650a);
        }
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new C0911j[]{c0911j2, c0911j});
        int size = m2276j0.size();
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            C0911j c0911j3 = (C0911j) obj;
            String str = (String) c0911j3.f3268m;
            C2568p8 c2568p8 = (C2568p8) c0911j3.f3269n;
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16138q0(c11837a, "year", Integer.valueOf(c2568p8.m4801c()));
            Integer m4800b = c2568p8.m4800b();
            if (m4800b != null) {
                AbstractC10108l.m16138q0(c11837a, "month", Integer.valueOf(m4800b.intValue()));
            }
            Integer m4799a = c2568p8.m4799a();
            if (m4799a != null) {
                AbstractC10108l.m16138q0(c11837a, "day", Integer.valueOf(m4799a.intValue()));
            }
            c1329g.put(str, new C0911j("FuzzyDateInput", c11837a.m19033a()));
        }
        C1329g m2804c = c1329g.m2804c();
        String m2306R0 = AbstractC1147p.m2306R0(m2804c.entrySet(), "", null, null, 0, null, new C2601s(15), 30);
        String m2306R02 = AbstractC1147p.m2306R0(m2804c.keySet(), "", null, null, 0, null, new C2601s(16), 30);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(m2804c.f4590u));
        for (Map.Entry entry : m2804c.entrySet()) {
            linkedHashMap.put(entry.getKey(), (AbstractC11857n) ((C0911j) entry.getValue()).f3269n);
        }
        return new C0917p(m2306R0, m2306R02, linkedHashMap);
    }
}
