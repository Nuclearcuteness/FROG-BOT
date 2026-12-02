package p053G0;

import java.util.HashSet;
import p001A0.C0020b;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1376d;
import p070I0.C1660z;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7737p;

/* renamed from: G0.d */
/* loaded from: classes.dex */
public final class C1179d {

    /* renamed from: a */
    public final C1660z f4010a;

    /* renamed from: b */
    public final C5707d f4011b = new C5707d(new C1376d[16]);

    /* renamed from: c */
    public final C5707d f4012c = new C5707d(new C1183h[16]);

    /* renamed from: d */
    public final C5707d f4013d = new C5707d(new C1351G[16]);

    /* renamed from: e */
    public final C5707d f4014e = new C5707d(new C1183h[16]);

    /* renamed from: f */
    public boolean f4015f;

    public C1179d(C1660z c1660z) {
        this.f4010a = c1660z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: b */
    public static void m2391b(AbstractC7737p abstractC7737p, C1183h c1183h, HashSet hashSet) {
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31625m;
        if (!abstractC7737p2.f31637y) {
            AbstractC5779a.m9577U("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C5707d c5707d = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p3 = abstractC7737p2.f31630r;
        if (abstractC7737p3 == null) {
            AbstractC1382g.m3000a(c5707d, abstractC7737p2);
        } else {
            c5707d.m9502b(abstractC7737p3);
        }
        while (c5707d.m9512l()) {
            AbstractC7737p abstractC7737p4 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
            if ((abstractC7737p4.f31628p & 32) != 0) {
                for (AbstractC7737p abstractC7737p5 = abstractC7737p4; abstractC7737p5 != null; abstractC7737p5 = abstractC7737p5.f31630r) {
                    if ((abstractC7737p5.f31627o & 32) != 0) {
                        ?? r62 = 0;
                        AbstractC1398o abstractC1398o = abstractC7737p5;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1180e) {
                                InterfaceC1180e interfaceC1180e = (InterfaceC1180e) abstractC1398o;
                                if (interfaceC1180e instanceof C1376d) {
                                    C1376d c1376d = (C1376d) interfaceC1180e;
                                    if ((c1376d.f4819z instanceof InterfaceC1178c) && c1376d.f4818B.contains(c1183h)) {
                                        hashSet.add(interfaceC1180e);
                                    }
                                }
                                if (interfaceC1180e.mo879j().mo2389m(c1183h)) {
                                    break;
                                }
                            } else if ((abstractC1398o.f31627o & 32) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p6 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r62 = r62;
                                while (abstractC7737p6 != null) {
                                    if ((abstractC7737p6.f31627o & 32) != 0) {
                                        i8++;
                                        r62 = r62;
                                        if (i8 == 1) {
                                            abstractC1398o = abstractC7737p6;
                                        } else {
                                            if (r62 == 0) {
                                                r62 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r62.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r62.m9502b(abstractC7737p6);
                                        }
                                    }
                                    abstractC7737p6 = abstractC7737p6.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r62 = r62;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1398o = AbstractC1382g.m3003d(r62);
                        }
                    }
                }
            }
            AbstractC1382g.m3000a(c5707d, abstractC7737p4);
        }
    }

    /* renamed from: a */
    public final void m2392a() {
        if (this.f4015f) {
            return;
        }
        this.f4015f = true;
        C0020b c0020b = new C0020b(7, this);
        C5707d c5707d = this.f4010a.f5760C0;
        if (c5707d.m9508h(c0020b)) {
            return;
        }
        c5707d.m9502b(c0020b);
    }
}
