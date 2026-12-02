package p288h2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p003A2.C0039H;
import p055G2.C1240y;
import p172U1.AbstractC4706p0;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p199X1.AbstractC5617G;

/* renamed from: h2.j */
/* loaded from: classes3.dex */
public final class C7549j {

    /* renamed from: h */
    public static final C1240y f31068h = new C1240y(3);

    /* renamed from: i */
    public static final Random f31069i = new Random();

    /* renamed from: d */
    public Object f31073d;

    /* renamed from: f */
    public String f31075f;

    /* renamed from: a */
    public final C4704o0 f31070a = new C4704o0();

    /* renamed from: b */
    public final C4700m0 f31071b = new C4700m0();

    /* renamed from: c */
    public final HashMap f31072c = new HashMap();

    /* renamed from: e */
    public AbstractC4706p0 f31074e = AbstractC4706p0.f18442a;

    /* renamed from: g */
    public long f31076g = -1;

    /* renamed from: a */
    public final synchronized boolean m13079a(C7540a c7540a, String str) {
        C7548i c7548i = (C7548i) this.f31072c.get(str);
        if (c7548i == null) {
            return false;
        }
        c7548i.m13077c(c7540a.f31031c, c7540a.f31032d);
        return c7548i.m13075a(c7540a.f31031c, c7540a.f31032d);
    }

    /* renamed from: b */
    public final void m13080b(C7548i c7548i) {
        long j8 = c7548i.f31063c;
        if (j8 != -1) {
            this.f31076g = j8;
        }
        this.f31075f = null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [h2.n, java.lang.Object] */
    /* renamed from: c */
    public final synchronized void m13081c(C7540a c7540a) {
        ?? r22;
        try {
            String str = this.f31075f;
            if (str != null) {
                C7548i c7548i = (C7548i) this.f31072c.get(str);
                c7548i.getClass();
                m13080b(c7548i);
            }
            Iterator it = this.f31072c.values().iterator();
            while (it.hasNext()) {
                C7548i c7548i2 = (C7548i) it.next();
                it.remove();
                if (c7548i2.f31065e && (r22 = this.f31073d) != 0) {
                    r22.mo13148f(c7540a, c7548i2.f31061a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public final C7548i m13082d(int i8, C0039H c0039h) {
        HashMap hashMap = this.f31072c;
        C7548i c7548i = null;
        long j8 = Long.MAX_VALUE;
        for (C7548i c7548i2 : hashMap.values()) {
            c7548i2.m13077c(i8, c0039h);
            if (c7548i2.m13075a(i8, c0039h)) {
                long j9 = c7548i2.f31063c;
                if (j9 == -1 || j9 < j8) {
                    c7548i = c7548i2;
                    j8 = j9;
                } else if (j9 == j8) {
                    String str = AbstractC5617G.f22445a;
                    if (c7548i.f31064d != null && c7548i2.f31064d != null) {
                        c7548i = c7548i2;
                    }
                }
            }
        }
        if (c7548i != null) {
            return c7548i;
        }
        String str2 = (String) f31068h.get();
        C7548i c7548i3 = new C7548i(this, str2, i8, c0039h);
        hashMap.put(str2, c7548i3);
        return c7548i3;
    }

    /* renamed from: e */
    public final synchronized String m13083e(AbstractC4706p0 abstractC4706p0, C0039H c0039h) {
        return m13082d(abstractC4706p0.mo7793g(c0039h.f77a, this.f31071b).f18397c, c0039h).f31061a;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [h2.n, java.lang.Object] */
    /* renamed from: f */
    public final void m13084f(C7540a c7540a) {
        C0039H c0039h;
        boolean m7797p = c7540a.f31030b.m7797p();
        HashMap hashMap = this.f31072c;
        if (m7797p) {
            String str = this.f31075f;
            if (str != null) {
                C7548i c7548i = (C7548i) hashMap.get(str);
                c7548i.getClass();
                m13080b(c7548i);
                return;
            }
            return;
        }
        C7548i c7548i2 = (C7548i) hashMap.get(this.f31075f);
        int i8 = c7540a.f31031c;
        C0039H c0039h2 = c7540a.f31032d;
        this.f31075f = m13082d(i8, c0039h2).f31061a;
        m13085g(c7540a);
        if (c0039h2 == null || !c0039h2.m85b()) {
            return;
        }
        long j8 = c0039h2.f80d;
        if (c7548i2 != null && c7548i2.f31063c == j8 && (c0039h = c7548i2.f31064d) != null && c0039h.f78b == c0039h2.f78b && c0039h.f79c == c0039h2.f79c) {
            return;
        }
        this.f31073d.mo13149k(m13082d(i8, new C0039H(j8, c0039h2.f77a)).f31061a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0005, B:9:0x0014, B:11:0x0018, B:13:0x0028, B:20:0x003a, B:22:0x0046, B:24:0x004c, B:28:0x002f, B:30:0x0057, B:32:0x0063, B:33:0x0067, B:35:0x006c, B:37:0x0072, B:39:0x0089, B:40:0x00db, B:42:0x00df, B:43:0x00e9, B:45:0x00f3, B:47:0x00f7), top: B:3:0x0005 }] */
    /* JADX WARN: Type inference failed for: r3v10, types: [h2.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [h2.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [h2.n, java.lang.Object] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m13085g(C7540a c7540a) {
        long j8;
        this.f31073d.getClass();
        if (c7540a.f31030b.m7797p()) {
            return;
        }
        C0039H c0039h = c7540a.f31032d;
        if (c0039h != null) {
            long j9 = c0039h.f80d;
            C7548i c7548i = (C7548i) this.f31072c.get(this.f31075f);
            if (c7548i != null) {
                j8 = c7548i.f31063c;
                if (j8 != -1) {
                    if (j9 >= j8) {
                        return;
                    }
                    C7548i c7548i2 = (C7548i) this.f31072c.get(this.f31075f);
                    if (c7548i2 != null && c7548i2.f31063c == -1 && c7548i2.f31062b != c7540a.f31031c) {
                        return;
                    }
                }
            }
            j8 = this.f31076g + 1;
            if (j9 >= j8) {
            }
        }
        C7548i m13082d = m13082d(c7540a.f31031c, c7540a.f31032d);
        if (this.f31075f == null) {
            this.f31075f = m13082d.f31061a;
        }
        C0039H c0039h2 = c7540a.f31032d;
        if (c0039h2 != null && c0039h2.m85b()) {
            C0039H c0039h3 = c7540a.f31032d;
            C0039H c0039h4 = new C0039H(c0039h3.f77a, c0039h3.f80d, c0039h3.f78b);
            C7548i m13082d2 = m13082d(c7540a.f31031c, c0039h4);
            if (!m13082d2.f31065e) {
                m13082d2.f31065e = true;
                c7540a.f31030b.mo7793g(c7540a.f31032d.f77a, this.f31071b);
                this.f31073d.mo13151o(new C7540a(c7540a.f31029a, c7540a.f31030b, c7540a.f31031c, c0039h4, Math.max(0L, AbstractC5617G.m9307m0(this.f31071b.m7782d(c7540a.f31032d.f78b)) + AbstractC5617G.m9307m0(this.f31071b.f18399e)), c7540a.f31034f, c7540a.f31035g, c7540a.f31036h, c7540a.f31037i, c7540a.f31038j), m13082d2.f31061a);
            }
        }
        if (!m13082d.f31065e) {
            m13082d.f31065e = true;
            this.f31073d.mo13151o(c7540a, m13082d.f31061a);
        }
        if (m13082d.f31061a.equals(this.f31075f) && !m13082d.f31066f) {
            m13082d.f31066f = true;
            this.f31073d.mo13150l(c7540a, m13082d.f31061a);
        }
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [h2.n, java.lang.Object] */
    /* renamed from: h */
    public final synchronized void m13086h(int i8, C7540a c7540a) {
        try {
            this.f31073d.getClass();
            boolean z8 = i8 == 0;
            Iterator it = this.f31072c.values().iterator();
            while (it.hasNext()) {
                C7548i c7548i = (C7548i) it.next();
                if (c7548i.m13076b(c7540a)) {
                    it.remove();
                    if (c7548i.f31065e) {
                        boolean equals = c7548i.f31061a.equals(this.f31075f);
                        boolean z9 = z8 && equals && c7548i.f31066f;
                        if (equals) {
                            m13080b(c7548i);
                        }
                        this.f31073d.mo13148f(c7540a, c7548i.f31061a, z9);
                    }
                }
            }
            m13084f(c7540a);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [h2.n, java.lang.Object] */
    /* renamed from: i */
    public final synchronized void m13087i(C7540a c7540a) {
        try {
            this.f31073d.getClass();
            AbstractC4706p0 abstractC4706p0 = this.f31074e;
            this.f31074e = c7540a.f31030b;
            Iterator it = this.f31072c.values().iterator();
            while (it.hasNext()) {
                C7548i c7548i = (C7548i) it.next();
                if (c7548i.m13078d(abstractC4706p0, this.f31074e) && !c7548i.m13076b(c7540a)) {
                }
                it.remove();
                if (c7548i.f31065e) {
                    if (c7548i.f31061a.equals(this.f31075f)) {
                        m13080b(c7548i);
                    }
                    this.f31073d.mo13148f(c7540a, c7548i.f31061a, false);
                }
            }
            m13084f(c7540a);
        } catch (Throwable th) {
            throw th;
        }
    }
}
