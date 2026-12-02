package p062H0;

import p041E6.C0907f;
import p044F0.AbstractC1006T;
import p070I0.C1660z;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p247c4.C6496e;
import p247c4.C6505n;
import p407v.AbstractC11375i;

/* renamed from: H0.X */
/* loaded from: classes.dex */
public final class C1367X {

    /* renamed from: a */
    public final C1351G f4782a;

    /* renamed from: c */
    public boolean f4784c;

    /* renamed from: d */
    public boolean f4785d;

    /* renamed from: i */
    public C6446a f4790i;

    /* renamed from: b */
    public final C6505n f4783b = new C6505n(2);

    /* renamed from: e */
    public final C6496e f4786e = new C6496e(3);

    /* renamed from: f */
    public final C5707d f4787f = new C5707d(new C1351G[16]);

    /* renamed from: g */
    public final long f4788g = 1;

    /* renamed from: h */
    public final C5707d f4789h = new C5707d(new C1366W[16]);

    public C1367X(C1351G c1351g) {
        this.f4782a = c1351g;
    }

    /* renamed from: b */
    public static boolean m2955b(C1351G c1351g, C6446a c6446a) {
        boolean m2923t0;
        C1351G c1351g2 = c1351g.f4667p;
        if (c1351g2 == null) {
            return false;
        }
        C1360P c1360p = c1351g.f4652K;
        if (c6446a != null) {
            if (c1351g2 != null) {
                C1357M c1357m = c1360p.f4758s;
                AbstractC5444k.m9025e(c1357m);
                m2923t0 = c1357m.m2923t0(c6446a.f25979a);
            }
            m2923t0 = false;
        } else {
            C1357M c1357m2 = c1360p.f4758s;
            C6446a c6446a2 = c1357m2 != null ? c1357m2.f4706y : null;
            if (c6446a2 != null && c1351g2 != null) {
                AbstractC5444k.m9025e(c1357m2);
                m2923t0 = c1357m2.m2923t0(c6446a2.f25979a);
            }
            m2923t0 = false;
        }
        C1351G m2879s = c1351g.m2879s();
        if (m2923t0 && m2879s != null) {
            if (m2879s.f4667p == null) {
                C1351G.m2839T(m2879s, false, 3);
                return m2923t0;
            }
            if (c1351g.m2877q() == 1) {
                C1351G.m2838R(m2879s, false, 3);
                return m2923t0;
            }
            if (c1351g.m2877q() == 2) {
                m2879s.m2856Q(false);
            }
        }
        return m2923t0;
    }

    /* renamed from: c */
    public static boolean m2956c(C1351G c1351g, C6446a c6446a) {
        boolean m2852L = c6446a != null ? c1351g.m2852L(c6446a) : C1351G.m2837M(c1351g);
        C1351G m2879s = c1351g.m2879s();
        if (m2852L && m2879s != null) {
            int i8 = c1351g.f4652K.f4757r.f4733w;
            if (i8 == 1) {
                C1351G.m2839T(m2879s, false, 3);
                return m2852L;
            }
            if (i8 == 2) {
                m2879s.m2857S(false);
            }
        }
        return m2852L;
    }

    /* renamed from: h */
    public static boolean m2957h(C1351G c1351g) {
        C1358N c1358n = c1351g.f4652K.f4757r;
        return c1358n.f4733w == 1 || c1358n.f4714G.m2975f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (r4 < r7) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2958a(boolean z8) {
        Object[] objArr;
        C6496e c6496e = this.f4786e;
        if (z8) {
            C5707d c5707d = (C5707d) c6496e.f26225n;
            c5707d.m9507g();
            C1351G c1351g = this.f4782a;
            c5707d.m9502b(c1351g);
            c1351g.f4660S = true;
        }
        C1391k0 c1391k0 = C1391k0.f4897n;
        C5707d c5707d2 = (C5707d) c6496e.f26225n;
        c5707d2.m9516p(c1391k0);
        int i8 = c5707d2.f22632o;
        C1351G[] c1351gArr = (C1351G[]) c6496e.f26226o;
        if (c1351gArr != null) {
            int length = c1351gArr.length;
            objArr = c1351gArr;
        }
        objArr = new C1351G[Math.max(16, i8)];
        c6496e.f26226o = null;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = c5707d2.f22630m[i9];
        }
        c5707d2.m9507g();
        for (int i10 = i8 - 1; -1 < i10; i10--) {
            C1351G c1351g2 = objArr[i10];
            AbstractC5444k.m9025e(c1351g2);
            if (c1351g2.f4660S) {
                C6496e.m11332o(c1351g2);
            }
        }
        c6496e.f26226o = objArr;
    }

    /* renamed from: d */
    public final void m2959d() {
        C5707d c5707d = this.f4789h;
        if (c5707d.m9512l()) {
            int i8 = c5707d.f22632o;
            if (i8 > 0) {
                Object[] objArr = c5707d.f22630m;
                int i9 = 0;
                do {
                    C1366W c1366w = (C1366W) objArr[i9];
                    if (c1366w.f4779a.m2845E()) {
                        boolean z8 = c1366w.f4780b;
                        boolean z9 = c1366w.f4781c;
                        C1351G c1351g = c1366w.f4779a;
                        if (z8) {
                            C1351G.m2838R(c1351g, z9, 2);
                        } else {
                            C1351G.m2839T(c1351g, z9, 2);
                        }
                    }
                    i9++;
                } while (i9 < i8);
            }
            c5707d.m9507g();
        }
    }

    /* renamed from: e */
    public final void m2960e(C1351G c1351g) {
        C5707d m2882v = c1351g.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if (AbstractC5444k.m9023c(c1351g2.m2847G(), Boolean.TRUE) && !c1351g2.f4661T) {
                    if (this.f4783b.m11356e(c1351g2, true)) {
                        c1351g2.m2848H();
                    }
                    m2960e(c1351g2);
                }
                i9++;
            } while (i9 < i8);
        }
    }

    /* renamed from: f */
    public final void m2961f(C1351G c1351g, boolean z8) {
        C6505n c6505n = this.f4783b;
        if (((C1417x0) ((C6496e) (z8 ? c6505n.f26245m : c6505n.f26246n)).f26226o).isEmpty()) {
            return;
        }
        if (!this.f4784c) {
            AbstractC5779a.m9577U("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (z8 ? c1351g.f4652K.f4746g : c1351g.f4652K.f4743d) {
            AbstractC5779a.m9576T("node not yet measured");
            throw null;
        }
        m2962g(c1351g, z8);
    }

    /* renamed from: g */
    public final void m2962g(C1351G c1351g, boolean z8) {
        C1357M c1357m;
        C1361Q c1361q;
        C5707d m2882v = c1351g.m2882v();
        int i8 = m2882v.f22632o;
        C6505n c6505n = this.f4783b;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if ((!z8 && m2957h(c1351g2)) || (z8 && (c1351g2.m2877q() == 1 || ((c1357m = c1351g2.f4652K.f4758s) != null && (c1361q = c1357m.f4691D) != null && c1361q.m2975f())))) {
                    boolean m3012m = AbstractC1382g.m3012m(c1351g2);
                    C1360P c1360p = c1351g2.f4652K;
                    if (m3012m && !z8) {
                        if (c1360p.f4746g && c6505n.m11356e(c1351g2, true)) {
                            m2966l(c1351g2, true, false);
                        } else {
                            m2961f(c1351g2, true);
                        }
                    }
                    if ((z8 ? c1360p.f4746g : c1360p.f4743d) && c6505n.m11356e(c1351g2, z8)) {
                        m2966l(c1351g2, z8, false);
                    }
                    if (!(z8 ? c1360p.f4746g : c1360p.f4743d)) {
                        m2962g(c1351g2, z8);
                    }
                }
                i9++;
            } while (i9 < i8);
        }
        C1360P c1360p2 = c1351g.f4652K;
        if ((z8 ? c1360p2.f4746g : c1360p2.f4743d) && c6505n.m11356e(c1351g, z8)) {
            m2966l(c1351g, z8, false);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v1 i0.p, still in use, count: 2, list:
          (r13v1 i0.p) from 0x009d: IF  (r13v1 i0.p) == (null i0.p)  -> B:90:0x009f A[HIDDEN] (LINE:158)
          (r13v1 i0.p) from 0x00a3: PHI (r13v2 i0.p) = (r13v1 i0.p) binds: [B:93:0x009d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [i0.p] */
    /* renamed from: i */
    public final boolean m2963i(p070I0.C1654x r18) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p062H0.C1367X.m2963i(I0.x):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v1 i0.p, still in use, count: 2, list:
          (r12v1 i0.p) from 0x00b3: IF  (r12v1 i0.p) == (null i0.p)  -> B:84:0x011d A[HIDDEN] (LINE:180)
          (r12v1 i0.p) from 0x00b7: PHI (r12v2 i0.p) = (r12v1 i0.p) binds: [B:91:0x00b3] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r17v0, types: [H0.G, java.lang.Object] */
    /* renamed from: j */
    public final void m2964j(p062H0.C1351G r17, long r18) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p062H0.C1367X.m2964j(H0.G, long):void");
    }

    /* renamed from: k */
    public final void m2965k() {
        C6505n c6505n = this.f4783b;
        if (c6505n.m11358i()) {
            C1351G c1351g = this.f4782a;
            if (!c1351g.m2845E()) {
                AbstractC5779a.m9576T("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!c1351g.m2846F()) {
                AbstractC5779a.m9576T("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (this.f4784c) {
                AbstractC5779a.m9576T("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f4790i != null) {
                this.f4784c = true;
                this.f4785d = false;
                try {
                    if (!((C1417x0) ((C6496e) c6505n.f26245m).f26226o).isEmpty()) {
                        if (c1351g.f4667p != null) {
                            m2968n(c1351g, true);
                        } else {
                            m2967m(c1351g);
                        }
                    }
                    m2968n(c1351g, false);
                    this.f4784c = false;
                    this.f4785d = false;
                } catch (Throwable th) {
                    this.f4784c = false;
                    this.f4785d = false;
                    throw th;
                }
            }
        }
    }

    /* renamed from: l */
    public final boolean m2966l(C1351G c1351g, boolean z8, boolean z9) {
        C6446a c6446a;
        boolean z10;
        AbstractC1006T placementScope;
        C1410u c1410u;
        C1351G m2879s;
        C1357M c1357m;
        C1361Q c1361q;
        C1357M c1357m2;
        C1361Q c1361q2;
        if (!c1351g.f4661T) {
            boolean m2846F = c1351g.m2846F();
            C1360P c1360p = c1351g.f4652K;
            if (m2846F || c1360p.f4757r.f4713F || ((c1360p.f4743d && m2957h(c1351g)) || AbstractC5444k.m9023c(c1351g.m2847G(), Boolean.TRUE) || ((c1360p.f4746g && (c1351g.m2877q() == 1 || ((c1357m2 = c1360p.f4758s) != null && (c1361q2 = c1357m2.f4691D) != null && c1361q2.m2975f()))) || c1360p.f4757r.f4714G.m2975f() || ((c1357m = c1360p.f4758s) != null && (c1361q = c1357m.f4691D) != null && c1361q.m2975f())))) {
                C1351G c1351g2 = this.f4782a;
                if (c1351g == c1351g2) {
                    c6446a = this.f4790i;
                    AbstractC5444k.m9025e(c6446a);
                } else {
                    c6446a = null;
                }
                if (z8) {
                    z10 = c1360p.f4746g ? m2955b(c1351g, c6446a) : false;
                    if (z9 && ((z10 || c1360p.f4747h) && AbstractC5444k.m9023c(c1351g.m2847G(), Boolean.TRUE))) {
                        c1351g.m2848H();
                    }
                } else {
                    boolean m2956c = c1360p.f4743d ? m2956c(c1351g, c6446a) : false;
                    if (z9 && c1360p.f4744e && (c1351g == c1351g2 || ((m2879s = c1351g.m2879s()) != null && m2879s.m2846F() && c1360p.f4757r.f4713F))) {
                        if (c1351g == c1351g2) {
                            if (c1351g.f4662U == 3) {
                                c1351g.m2867f();
                            }
                            C1351G m2879s2 = c1351g.m2879s();
                            if (m2879s2 == null || (c1410u = (C1410u) m2879s2.f4651J.f4808c) == null || (placementScope = c1410u.f4770u) == null) {
                                placementScope = ((C1660z) AbstractC1354J.m2908a(c1351g)).getPlacementScope();
                            }
                            AbstractC1006T.m2110f(0, 0, placementScope, c1360p.f4757r);
                        } else {
                            c1351g.m2855P();
                        }
                        ((C5707d) this.f4786e.f26225n).m9502b(c1351g);
                        c1351g.f4660S = true;
                    }
                    z10 = m2956c;
                }
                m2959d();
                return z10;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final void m2967m(C1351G c1351g) {
        C5707d m2882v = c1351g.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if (m2957h(c1351g2)) {
                    if (AbstractC1382g.m3012m(c1351g2)) {
                        m2968n(c1351g2, true);
                    } else {
                        m2967m(c1351g2);
                    }
                }
                i9++;
            } while (i9 < i8);
        }
    }

    /* renamed from: n */
    public final void m2968n(C1351G c1351g, boolean z8) {
        C6446a c6446a;
        if (c1351g.f4661T) {
            return;
        }
        if (c1351g == this.f4782a) {
            c6446a = this.f4790i;
            AbstractC5444k.m9025e(c6446a);
        } else {
            c6446a = null;
        }
        if (z8) {
            m2955b(c1351g, c6446a);
        } else {
            m2956c(c1351g, c6446a);
        }
    }

    /* renamed from: o */
    public final boolean m2969o(C1351G c1351g, boolean z8) {
        int m18602c = AbstractC11375i.m18602c(c1351g.f4652K.f4742c);
        if (m18602c != 0 && m18602c != 1) {
            if (m18602c == 2 || m18602c == 3) {
                this.f4789h.m9502b(new C1366W(c1351g, false, z8));
            } else {
                if (m18602c != 4) {
                    throw new C0907f();
                }
                C1360P c1360p = c1351g.f4652K;
                if (!c1360p.f4743d || z8) {
                    c1360p.f4743d = true;
                    if (c1351g.f4661T || (!c1351g.m2846F() && (!c1360p.f4743d || !m2957h(c1351g)))) {
                        return false;
                    }
                    C1351G m2879s = c1351g.m2879s();
                    if (m2879s == null || !m2879s.f4652K.f4743d) {
                        this.f4783b.m11355d(c1351g, false);
                    }
                    if (!this.f4785d) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public final void m2970p(long j8) {
        C6446a c6446a = this.f4790i;
        if (c6446a == null ? false : C6446a.m11055b(c6446a.f25979a, j8)) {
            return;
        }
        if (this.f4784c) {
            AbstractC5779a.m9576T("updateRootConstraints called while measuring");
            throw null;
        }
        this.f4790i = new C6446a(j8);
        C1351G c1351g = this.f4782a;
        C1351G c1351g2 = c1351g.f4667p;
        C1360P c1360p = c1351g.f4652K;
        if (c1351g2 != null) {
            c1360p.f4746g = true;
        }
        c1360p.f4743d = true;
        this.f4783b.m11355d(c1351g, c1351g2 != null);
    }
}
