package p044F0;

import p004A3.C0109A;
import p062H0.AbstractC1354J;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.EnumC1413v0;
import p062H0.InterfaceC1415w0;
import p070I0.C1660z;
import p206Y.C5704a;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7737p;

/* renamed from: F0.E */
/* loaded from: classes.dex */
public final class C0992E implements InterfaceC1024f0 {

    /* renamed from: a */
    public final /* synthetic */ C0993F f3609a;

    /* renamed from: b */
    public final /* synthetic */ Object f3610b;

    public C0992E(C0993F c0993f, Object obj) {
        this.f3609a = c0993f;
        this.f3610b = obj;
    }

    @Override // p044F0.InterfaceC1024f0
    /* renamed from: a */
    public final void mo2066a() {
        C0993F c0993f = this.f3609a;
        c0993f.m2072b();
        C1351G c1351g = (C1351G) c0993f.f3622v.remove(this.f3610b);
        if (c1351g != null) {
            if (c0993f.f3611A <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            C1351G c1351g2 = c0993f.f3613m;
            int m9510j = ((C5704a) c1351g2.m2876p()).f22624m.m9510j(c1351g);
            int i8 = ((C5704a) c1351g2.m2876p()).f22624m.f22632o;
            int i9 = c0993f.f3611A;
            if (m9510j < i8 - i9) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            c0993f.f3626z++;
            c0993f.f3611A = i9 - 1;
            int i10 = (((C5704a) c1351g2.m2876p()).f22624m.f22632o - c0993f.f3611A) - c0993f.f3626z;
            c1351g2.f4676y = true;
            c1351g2.m2849I(m9510j, i10, 1);
            c1351g2.f4676y = false;
            c0993f.m2071a(i10);
        }
    }

    @Override // p044F0.InterfaceC1024f0
    /* renamed from: b */
    public final int mo2067b() {
        C1351G c1351g = (C1351G) this.f3609a.f3622v.get(this.f3610b);
        if (c1351g != null) {
            return ((C5704a) c1351g.m2874n()).f22624m.f22632o;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [A3.A] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p044F0.InterfaceC1024f0
    /* renamed from: c */
    public final void mo2068c(C0109A c0109a) {
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p;
        EnumC1413v0 enumC1413v0;
        C1351G c1351g = (C1351G) this.f3609a.f3622v.get(this.f3610b);
        if (c1351g == null || (c1373b0 = c1351g.f4651J) == null || (abstractC7737p = (AbstractC7737p) c1373b0.f4811f) == null) {
            return;
        }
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
            if ((abstractC7737p4.f31628p & 262144) != 0) {
                for (AbstractC7737p abstractC7737p5 = abstractC7737p4; abstractC7737p5 != null; abstractC7737p5 = abstractC7737p5.f31630r) {
                    if ((abstractC7737p5.f31627o & 262144) != 0) {
                        ?? r8 = 0;
                        AbstractC1398o abstractC1398o = abstractC7737p5;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1415w0) {
                                InterfaceC1415w0 interfaceC1415w0 = (InterfaceC1415w0) abstractC1398o;
                                boolean equals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(interfaceC1415w0.mo19q());
                                EnumC1413v0 enumC1413v02 = EnumC1413v0.f4927n;
                                if (equals) {
                                    c0109a.mo350c(interfaceC1415w0);
                                    enumC1413v0 = enumC1413v02;
                                } else {
                                    enumC1413v0 = EnumC1413v0.f4926m;
                                }
                                if (enumC1413v0 == EnumC1413v0.f4928o) {
                                    return;
                                }
                                if (enumC1413v0 == enumC1413v02) {
                                    break;
                                }
                            } else if ((abstractC1398o.f31627o & 262144) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p6 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r8 = r8;
                                while (abstractC7737p6 != null) {
                                    if ((abstractC7737p6.f31627o & 262144) != 0) {
                                        i8++;
                                        r8 = r8;
                                        if (i8 == 1) {
                                            abstractC1398o = abstractC7737p6;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r8.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r8.m9502b(abstractC7737p6);
                                        }
                                    }
                                    abstractC7737p6 = abstractC7737p6.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r8 = r8;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1398o = AbstractC1382g.m3003d(r8);
                        }
                    }
                }
            }
            AbstractC1382g.m3000a(c5707d, abstractC7737p4);
        }
    }

    @Override // p044F0.InterfaceC1024f0
    /* renamed from: d */
    public final void mo2069d(int i8, long j8) {
        C0993F c0993f = this.f3609a;
        C1351G c1351g = (C1351G) c0993f.f3622v.get(this.f3610b);
        if (c1351g == null || !c1351g.m2845E()) {
            return;
        }
        int i9 = ((C5704a) c1351g.m2874n()).f22624m.f22632o;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException("Index (" + i8 + ") is out of bound of [0, " + i9 + ')');
        }
        if (c1351g.m2846F()) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed");
        }
        C1351G c1351g2 = c0993f.f3613m;
        c1351g2.f4676y = true;
        ((C1660z) AbstractC1354J.m2908a(c1351g)).m3594x((C1351G) ((C5704a) c1351g.m2874n()).get(i8), j8);
        c1351g2.f4676y = false;
    }
}
