package p043F;

import java.util.LinkedHashSet;
import p035E.C0666X;
import p035E.C0698o0;
import p041E6.C0900B;
import p044F0.AbstractC1005S;
import p044F0.AbstractC1006T;
import p062H0.AbstractC1354J;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1358N;
import p062H0.C1360P;
import p062H0.C1373b0;
import p062H0.C1411u0;
import p062H0.InterfaceC1409t0;
import p070I0.C1660z;
import p121O0.C3223k;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5083F;
import p188W.C5165v;
import p195W6.AbstractC5445l;
import p195W6.C5457x;
import p206Y.C5707d;
import p218Z3.AbstractC5792c;
import p218Z3.C5790a;
import p227a4.AbstractC5914g;
import p241b7.C6434f;
import p244c1.C6454i;
import p295i0.AbstractC7737p;
import p313j7.InterfaceC8951i;
import p333m0.AbstractC10108l;
import p333m0.C10099c;
import p333m0.C10101e;
import p342n0.C10263v;
import p350o0.C10334d;
import p384s.C10812C;
import p385s0.C10849c;
import p415w.C11646P;

/* renamed from: F.k */
/* loaded from: classes.dex */
public final class C0972k extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f3524n;

    /* renamed from: o */
    public final /* synthetic */ Object f3525o;

    /* renamed from: p */
    public final /* synthetic */ Object f3526p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0972k(Object obj, int i8, Object obj2) {
        super(0);
        this.f3524n = i8;
        this.f3525o = obj;
        this.f3526p = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [Y.d] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        AbstractC1006T placementScope;
        switch (this.f3524n) {
            case 0:
                C0986y c0986y = (C0986y) ((C5083F) this.f3525o).getValue();
                C0966e c0966e = (C0966e) this.f3526p;
                return new C0987z(c0966e, c0986y, new C0698o0((C6434f) ((C0666X) c0966e.f3444c.f3314f).getValue(), c0986y));
            case 1:
                C10334d c10334d = (C10334d) this.f3525o;
                if (c10334d != null) {
                    return c10334d;
                }
                AbstractC1383g0 abstractC1383g0 = (AbstractC1383g0) this.f3526p;
                if (!abstractC1383g0.mo2825K0().f31637y) {
                    abstractC1383g0 = null;
                }
                if (abstractC1383g0 != null) {
                    return AbstractC10108l.m16111N(0L, AbstractC3487a.m6335h0(abstractC1383g0.f3640o));
                }
                return null;
            case 2:
                C1373b0 c1373b0 = ((C1351G) this.f3525o).f4651J;
                if ((((AbstractC7737p) c1373b0.f4811f).f31628p & 8) != 0) {
                    for (AbstractC7737p abstractC7737p = (C1411u0) c1373b0.f4810e; abstractC7737p != null; abstractC7737p = abstractC7737p.f31629q) {
                        if ((abstractC7737p.f31627o & 8) != 0) {
                            AbstractC1398o abstractC1398o = abstractC7737p;
                            ?? r3 = 0;
                            while (abstractC1398o != 0) {
                                if (abstractC1398o instanceof InterfaceC1409t0) {
                                    InterfaceC1409t0 interfaceC1409t0 = (InterfaceC1409t0) abstractC1398o;
                                    boolean mo1546Y = interfaceC1409t0.mo1546Y();
                                    C5457x c5457x = (C5457x) this.f3526p;
                                    if (mo1546Y) {
                                        C3223k c3223k = new C3223k();
                                        c5457x.f22113m = c3223k;
                                        c3223k.f11624o = true;
                                    }
                                    if (interfaceC1409t0.mo1547a0()) {
                                        ((C3223k) c5457x.f22113m).f11623n = true;
                                    }
                                    interfaceC1409t0.mo1548i((C3223k) c5457x.f22113m);
                                } else if ((abstractC1398o.f31627o & 8) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A;
                                    int i8 = 0;
                                    abstractC1398o = abstractC1398o;
                                    r3 = r3;
                                    while (abstractC7737p2 != null) {
                                        if ((abstractC7737p2.f31627o & 8) != 0) {
                                            i8++;
                                            r3 = r3;
                                            if (i8 == 1) {
                                                abstractC1398o = abstractC7737p2;
                                            } else {
                                                if (r3 == 0) {
                                                    r3 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r3.m9502b(abstractC1398o);
                                                    abstractC1398o = 0;
                                                }
                                                r3.m9502b(abstractC7737p2);
                                            }
                                        }
                                        abstractC7737p2 = abstractC7737p2.f31630r;
                                        abstractC1398o = abstractC1398o;
                                        r3 = r3;
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                abstractC1398o = AbstractC1382g.m3003d(r3);
                            }
                        }
                    }
                }
                return C0900B.f3255a;
            case 3:
                C1360P c1360p = (C1360P) this.f3525o;
                AbstractC1383g0 abstractC1383g02 = c1360p.m2933a().f4876z;
                if (abstractC1383g02 == null || (placementScope = abstractC1383g02.f4770u) == null) {
                    placementScope = ((C1660z) AbstractC1354J.m2908a(c1360p.f4740a)).getPlacementScope();
                }
                C1358N c1358n = (C1358N) this.f3526p;
                InterfaceC5042c interfaceC5042c = c1358n.f4721N;
                C10849c c10849c = c1358n.f4722O;
                if (c10849c != null) {
                    AbstractC1383g0 m2933a = c1360p.m2933a();
                    long j8 = c1358n.f4723P;
                    float f8 = c1358n.f4724Q;
                    placementScope.getClass();
                    AbstractC1006T.m2107a(placementScope, m2933a);
                    m2933a.mo2120g0(C6454i.m11110d(j8, m2933a.f3642q), f8, c10849c);
                } else if (interfaceC5042c == null) {
                    AbstractC1383g0 m2933a2 = c1360p.m2933a();
                    long j9 = c1358n.f4723P;
                    float f9 = c1358n.f4724Q;
                    placementScope.getClass();
                    AbstractC1006T.m2107a(placementScope, m2933a2);
                    m2933a2.mo2119e0(C6454i.m11110d(j9, m2933a2.f3642q), f9, null);
                } else {
                    AbstractC1383g0 m2933a3 = c1360p.m2933a();
                    long j10 = c1358n.f4723P;
                    float f10 = c1358n.f4724Q;
                    placementScope.getClass();
                    AbstractC1006T.m2107a(placementScope, m2933a3);
                    m2933a3.mo2119e0(C6454i.m11110d(j10, m2933a3.f3642q), f10, interfaceC5042c);
                }
                return C0900B.f3255a;
            case 4:
                C10812C c10812c = (C10812C) this.f3525o;
                Object[] objArr = c10812c.f46015b;
                long[] jArr = c10812c.f46014a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j11 = jArr[i9];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((255 & j11) < 128) {
                                    ((C5165v) this.f3526p).m8630x(objArr[(i9 << 3) + i11]);
                                }
                                j11 >>= 8;
                            }
                            if (i10 != 8) {
                            }
                        }
                        if (i9 != length) {
                            i9++;
                        }
                    }
                }
                return C0900B.f3255a;
            case 5:
                AbstractC5914g abstractC5914g = ((AbstractC5792c) this.f3525o).f22909a;
                C5790a c5790a = (C5790a) this.f3526p;
                abstractC5914g.getClass();
                synchronized (abstractC5914g.f23364c) {
                    if (((LinkedHashSet) abstractC5914g.f23366e).remove(c5790a) && ((LinkedHashSet) abstractC5914g.f23366e).isEmpty()) {
                        abstractC5914g.mo9789f();
                    }
                }
                return C0900B.f3255a;
            case 6:
                ((C10099c) this.f3525o).f43263B.mo350c((C10101e) this.f3526p);
                return C0900B.f3255a;
            case 7:
                ((C5457x) this.f3525o).f22113m = ((C10263v) this.f3526p).m16373y0();
                return C0900B.f3255a;
            case 8:
                ((InterfaceC8951i) this.f3525o).mo14943s(this.f3526p);
                return C0900B.f3255a;
            default:
                ((C5457x) this.f3525o).f22113m = AbstractC1382g.m3005f((C11646P) this.f3526p, AbstractC1005S.f3636a);
                return C0900B.f3255a;
        }
    }
}
