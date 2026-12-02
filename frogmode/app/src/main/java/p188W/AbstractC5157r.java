package p188W;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p017C.C0414n;
import p041E6.C0900B;
import p042E7.C0943p;
import p050F6.AbstractC1145n;
import p050F6.C1157z;
import p062H0.C1346B;
import p062H0.C1373b0;
import p062H0.C1412v;
import p093K6.C2724k;
import p093K6.InterfaceC2723j;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p197X.C5580E;
import p197X.C5581a;
import p197X.C5602v;
import p206Y.C5707d;
import p210Y3.C5755l;
import p234b0.C6294o;
import p247c4.C6491A;
import p261e0.C6931d;
import p261e0.C6932e;
import p293h7.AbstractC7635F;
import p293h7.C7625A;
import p293h7.C7698o0;
import p293h7.InterfaceC7692l0;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9524k0;
import p340m7.C10207e;
import p384s.AbstractC10816G;
import p384s.C10812C;

/* renamed from: W.r */
/* loaded from: classes.dex */
public abstract class AbstractC5157r {

    /* renamed from: a */
    public static final C5124a0 f20774a = new C5124a0("provider");

    /* renamed from: b */
    public static final C5124a0 f20775b = new C5124a0("provider");

    /* renamed from: c */
    public static final C5124a0 f20776c = new C5124a0("compositionLocalMap");

    /* renamed from: d */
    public static final C5124a0 f20777d = new C5124a0("providers");

    /* renamed from: e */
    public static final C5124a0 f20778e = new C5124a0("reference");

    /* renamed from: f */
    public static final C1346B f20779f = new C1346B(1);

    /* renamed from: g */
    public static final Object f20780g = new Object();

    /* renamed from: h */
    public static final C5089I f20781h = new C5089I();

    /* renamed from: A */
    public static final void m8546A(String str) {
        throw new C5143k(AbstractC5147m.m8443n("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* renamed from: B */
    public static final void m8547B(String str) {
        throw new C5143k(AbstractC5147m.m8443n("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* renamed from: C */
    public static final C10207e m8548C(C5155q c5155q) {
        C2724k c2724k = C2724k.f9706m;
        C7625A c7625a = C7625A.f31439n;
        InterfaceC2723j mo8465h = c5155q.f20742b.mo8465h();
        return AbstractC7635F.m13221b(mo8465h.mo3362t(new C7698o0((InterfaceC7692l0) mo8465h.mo3363z(c7625a))).mo3362t(c2724k));
    }

    /* renamed from: D */
    public static final long m8549D() {
        return Thread.currentThread().getId();
    }

    /* renamed from: E */
    public static final void m8550E(C5084F0 c5084f0, C1373b0 c1373b0) {
        int i8;
        int i9;
        int i10;
        int i11 = c5084f0.f20576t;
        int i12 = c5084f0.f20577u;
        while (i11 < i12) {
            Object m8372w = c5084f0.m8372w(i11);
            if (m8372w instanceof InterfaceC5141j) {
                c1373b0.m2988h((InterfaceC5141j) m8372w, c5084f0.m8364o() - c5084f0.m8343E(c5084f0.f20558b, c5084f0.m8365p(i11)), -1, -1);
            }
            int m8343E = c5084f0.m8343E(c5084f0.f20558b, c5084f0.m8365p(i11));
            int i13 = i11 + 1;
            int m8356f = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(i13));
            int i14 = m8343E;
            while (i14 < m8356f) {
                int i15 = i14 - m8343E;
                Object obj = c5084f0.f20559c[c5084f0.m8357g(i14)];
                boolean z8 = obj instanceof C5172y0;
                C5112U c5112u = C5145l.f20694a;
                if (z8) {
                    C5172y0 c5172y0 = (C5172y0) obj;
                    InterfaceC5170x0 interfaceC5170x0 = c5172y0.f20859a;
                    if (interfaceC5170x0 instanceof C5149n) {
                        i8 = i12;
                    } else {
                        int m8357g = c5084f0.m8357g(c5084f0.m8344F(i11, i15));
                        Object[] objArr = c5084f0.f20559c;
                        i8 = i12;
                        Object obj2 = objArr[m8357g];
                        objArr[m8357g] = c5112u;
                        if (obj != obj2) {
                            m8546A("Slot table is out of sync");
                            throw null;
                        }
                        int m8364o = c5084f0.m8364o() - i15;
                        C5127c c5127c = c5172y0.f20860b;
                        if (c5127c == null || !c5127c.m8384a()) {
                            i9 = -1;
                            i10 = -1;
                        } else {
                            i9 = c5084f0.m8353c(c5127c);
                            i10 = c5084f0.m8364o() - c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(c5084f0.m8366q(i9) + i9));
                        }
                        c1373b0.m2988h(interfaceC5170x0, m8364o, i9, i10);
                    }
                } else {
                    i8 = i12;
                    if (obj instanceof C5154p0) {
                        int m8357g2 = c5084f0.m8357g(c5084f0.m8344F(i11, i15));
                        Object[] objArr2 = c5084f0.f20559c;
                        Object obj3 = objArr2[m8357g2];
                        objArr2[m8357g2] = c5112u;
                        if (obj != obj3) {
                            m8546A("Slot table is out of sync");
                            throw null;
                        }
                        ((C5154p0) obj).m8479d();
                    } else {
                        continue;
                    }
                }
                i14++;
                i12 = i8;
            }
            i11 = i13;
        }
    }

    /* renamed from: F */
    public static final C5707d m8551F() {
        C6491A c6491a = AbstractC5096L0.f20597b;
        C5707d c5707d = (C5707d) c6491a.m11304u();
        if (c5707d != null) {
            return c5707d;
        }
        C5707d c5707d2 = new C5707d(new C5153p[0]);
        c6491a.m11283T(c5707d2);
        return c5707d2;
    }

    /* renamed from: G */
    public static final C5083F m8552G(InterfaceC5040a interfaceC5040a) {
        C6491A c6491a = AbstractC5096L0.f20596a;
        return new C5083F(interfaceC5040a, null);
    }

    /* renamed from: H */
    public static final C5083F m8553H(InterfaceC5040a interfaceC5040a, InterfaceC5094K0 interfaceC5094K0) {
        C6491A c6491a = AbstractC5096L0.f20596a;
        return new C5083F(interfaceC5040a, interfaceC5094K0);
    }

    /* renamed from: I */
    public static final int m8554I(int i8, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) >>> 1;
            int m9029i = AbstractC5444k.m9029i(((C5099N) arrayList.get(i10)).f20604b, i8);
            if (m9029i < 0) {
                i9 = i10 + 1;
            } else {
                if (m9029i <= 0) {
                    return i10;
                }
                size = i10 - 1;
            }
        }
        return -(i9 + 1);
    }

    /* renamed from: J */
    public static final int m8555J(C5155q c5155q) {
        return c5155q.f20740P;
    }

    /* renamed from: K */
    public static final Object m8556K(Object obj, Object obj2, Object obj3) {
        C5101O c5101o = obj instanceof C5101O ? (C5101O) obj : null;
        if (c5101o == null) {
            return null;
        }
        Object obj4 = c5101o.f20610a;
        boolean m9023c = AbstractC5444k.m9023c(obj4, obj2);
        Object obj5 = c5101o.f20611b;
        if (m9023c && AbstractC5444k.m9023c(obj5, obj3)) {
            return obj;
        }
        Object m8556K = m8556K(obj4, obj2, obj3);
        return m8556K == null ? m8556K(obj5, obj2, obj3) : m8556K;
    }

    /* renamed from: L */
    public static final InterfaceC5114V m8557L(InterfaceC2723j interfaceC2723j) {
        InterfaceC5114V interfaceC5114V = (InterfaceC5114V) interfaceC2723j.mo3363z(C5112U.f20647n);
        if (interfaceC5114V != null) {
            return interfaceC5114V;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    /* renamed from: M */
    public static final void m8558M() {
        throw new IllegalStateException("Invalid applier");
    }

    /* renamed from: N */
    public static final void m8559N(C5155q c5155q, InterfaceC5044e interfaceC5044e) {
        AbstractC5444k.m9026f(interfaceC5044e, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        AbstractC5433A.m9010d(2, interfaceC5044e);
        interfaceC5044e.mo3i(c5155q, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O */
    public static List m8560O(C5084F0 c5084f0, int i8, C5084F0 c5084f02, boolean z8, boolean z9, boolean z10) {
        C1157z c1157z;
        boolean m8340B;
        C5127c m8347I;
        int i9;
        int i10;
        int m8366q = c5084f0.m8366q(i8);
        int i11 = i8 + m8366q;
        int m8356f = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(i8));
        int m8356f2 = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(i11));
        int i12 = m8356f2 - m8356f;
        boolean z11 = i8 >= 0 && (c5084f0.f20558b[(c5084f0.m8365p(i8) * 5) + 1] & 201326592) != 0;
        c5084f02.m8367r(m8366q);
        c5084f02.m8368s(i12, c5084f02.f20576t);
        if (c5084f0.f20563g < i11) {
            c5084f0.m8370u(i11);
        }
        if (c5084f0.f20567k < m8356f2) {
            c5084f0.m8371v(m8356f2, i11);
        }
        int[] iArr = c5084f02.f20558b;
        int i13 = c5084f02.f20576t;
        int i14 = i13 * 5;
        AbstractC1145n.m2265Y(i14, i8 * 5, i11 * 5, c5084f0.f20558b, iArr);
        Object[] objArr = c5084f02.f20559c;
        int i15 = c5084f02.f20565i;
        AbstractC1145n.m2266Z(i15, m8356f, m8356f2, c5084f0.f20559c, objArr);
        int i16 = c5084f02.f20578v;
        iArr[i14 + 2] = i16;
        int i17 = i13 - i8;
        int i18 = i13 + m8366q;
        int m8356f3 = i15 - c5084f02.m8356f(iArr, i13);
        int i19 = c5084f02.f20569m;
        int i20 = c5084f02.f20568l;
        int length = objArr.length;
        boolean z12 = z11;
        int i21 = i19;
        int i22 = i13;
        while (i22 < i18) {
            if (i22 != i13) {
                int i23 = (i22 * 5) + 2;
                iArr[i23] = iArr[i23] + i17;
            }
            int i24 = i17;
            int m8356f4 = c5084f02.m8356f(iArr, i22) + m8356f3;
            if (i21 < i22) {
                i9 = i18;
                i10 = 0;
            } else {
                i9 = i18;
                i10 = c5084f02.f20567k;
            }
            iArr[(i22 * 5) + 4] = C5084F0.m8338h(m8356f4, i10, i20, length);
            if (i22 == i21) {
                i21++;
            }
            i22++;
            i18 = i9;
            i17 = i24;
        }
        int i25 = i17;
        int i26 = i18;
        c5084f02.f20569m = i21;
        int m8598r = m8598r(c5084f0.f20560d, i8, c5084f0.m8363n());
        int m8598r2 = m8598r(c5084f0.f20560d, i11, c5084f0.m8363n());
        if (m8598r < m8598r2) {
            ArrayList arrayList = c5084f0.f20560d;
            ArrayList arrayList2 = new ArrayList(m8598r2 - m8598r);
            for (int i27 = m8598r; i27 < m8598r2; i27++) {
                C5127c c5127c = (C5127c) arrayList.get(i27);
                c5127c.f20662a += i25;
                arrayList2.add(c5127c);
            }
            c5084f02.f20560d.addAll(m8598r(c5084f02.f20560d, c5084f02.f20576t, c5084f02.m8363n()), arrayList2);
            arrayList.subList(m8598r, m8598r2).clear();
            c1157z = arrayList2;
        } else {
            c1157z = C1157z.f3959m;
        }
        if (!c1157z.isEmpty()) {
            HashMap hashMap = c5084f0.f20561e;
            HashMap hashMap2 = c5084f02.f20561e;
            if (hashMap != null && hashMap2 != null) {
                int size = c1157z.size();
                for (int i28 = 0; i28 < size; i28++) {
                }
            }
        }
        int i29 = c5084f02.f20578v;
        HashMap hashMap3 = c5084f02.f20561e;
        if (hashMap3 != null && (m8347I = c5084f02.m8347I(i16)) != null) {
        }
        int m8373x = c5084f0.m8373x(c5084f0.f20558b, i8);
        if (!z10) {
            m8340B = false;
        } else if (z8) {
            boolean z13 = m8373x >= 0;
            if (z13) {
                c5084f0.m8345G();
                c5084f0.m8351a(m8373x - c5084f0.f20576t);
                c5084f0.m8345G();
            }
            c5084f0.m8351a(i8 - c5084f0.f20576t);
            boolean m8339A = c5084f0.m8339A();
            if (z13) {
                c5084f0.m8342D();
                c5084f0.m8358i();
                c5084f0.m8342D();
                c5084f0.m8358i();
            }
            m8340B = m8339A;
        } else {
            m8340B = c5084f0.m8340B(i8, m8366q);
            c5084f0.m8341C(m8356f, i12, i8 - 1);
        }
        if (m8340B) {
            m8546A("Unexpectedly removed anchors");
            throw null;
        }
        c5084f02.f20571o += m8597q(iArr, i13) ? 1 : m8599s(iArr, i13);
        if (z9) {
            c5084f02.f20576t = i26;
            c5084f02.f20565i = i15 + i12;
        }
        if (z12) {
            c5084f02.m8349K(i16);
        }
        return c1157z;
    }

    /* renamed from: P */
    public static final C5128c0 m8561P(float f8) {
        int i8 = AbstractC5125b.f20660b;
        return new C5128c0(f8);
    }

    /* renamed from: Q */
    public static final C5130d0 m8562Q(int i8) {
        int i9 = AbstractC5125b.f20660b;
        return new C5130d0(i8);
    }

    /* renamed from: R */
    public static final C5132e0 m8563R(long j8) {
        int i8 = AbstractC5125b.f20660b;
        return new C5132e0(j8);
    }

    /* renamed from: S */
    public static final C5136g0 m8564S(Object obj, InterfaceC5094K0 interfaceC5094K0) {
        int i8 = AbstractC5125b.f20660b;
        return new C5136g0(obj, interfaceC5094K0);
    }

    /* renamed from: T */
    public static /* synthetic */ C5136g0 m8565T(Object obj) {
        return m8564S(obj, C5112U.f20651r);
    }

    /* renamed from: U */
    public static final InterfaceC5122Z m8566U(InterfaceC5044e interfaceC5044e, C5155q c5155q, Object obj) {
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = m8564S(obj, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        C0900B c0900b = C0900B.f3255a;
        boolean m8524i = c5155q.m8524i(interfaceC5044e);
        Object m8497O2 = c5155q.m8497O();
        if (m8524i || m8497O2 == c5112u) {
            m8497O2 = new C5098M0(interfaceC5044e, interfaceC5122Z, null);
            c5155q.m8525i0(m8497O2);
        }
        m8584g((InterfaceC5044e) m8497O2, c5155q, c0900b);
        return interfaceC5122Z;
    }

    /* renamed from: V */
    public static final InterfaceC5122Z m8567V(Serializable serializable, Object obj, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = m8564S(serializable, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        boolean m8524i = c5155q.m8524i(interfaceC5044e);
        Object m8497O2 = c5155q.m8497O();
        if (m8524i || m8497O2 == c5112u) {
            m8497O2 = new C5100N0(interfaceC5044e, interfaceC5122Z, null);
            c5155q.m8525i0(m8497O2);
        }
        m8584g((InterfaceC5044e) m8497O2, c5155q, obj);
        return interfaceC5122Z;
    }

    /* renamed from: W */
    public static final InterfaceC5122Z m8568W(Object obj, Object obj2, Object obj3, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = m8564S(obj, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        boolean m8524i = c5155q.m8524i(interfaceC5044e);
        Object m8497O2 = c5155q.m8497O();
        if (m8524i || m8497O2 == c5112u) {
            m8497O2 = new C5102O0(interfaceC5044e, interfaceC5122Z, null);
            c5155q.m8525i0(m8497O2);
        }
        m8586h(obj2, obj3, (InterfaceC5044e) m8497O2, c5155q);
        return interfaceC5122Z;
    }

    /* renamed from: X */
    public static final Object m8569X(InterfaceC5142j0 interfaceC5142j0, AbstractC5148m0 abstractC5148m0) {
        AbstractC5444k.m9026f(abstractC5148m0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        C6932e c6932e = (C6932e) interfaceC5142j0;
        Object obj = c6932e.get(abstractC5148m0);
        if (obj == null) {
            obj = abstractC5148m0.mo8456b();
        }
        return ((InterfaceC5119X0) obj).mo8311a(c6932e);
    }

    /* renamed from: Y */
    public static final C5151o m8570Y(C5155q c5155q) {
        C5155q c5155q2;
        c5155q.m8503V(206, f20778e);
        if (c5155q.f20739O) {
            C5084F0 c5084f0 = c5155q.f20732H;
            int i8 = c5084f0.f20578v;
            int m8365p = c5084f0.m8365p(i8);
            int[] iArr = c5084f0.f20558b;
            int i9 = (m8365p * 5) + 1;
            int i10 = iArr[i9];
            if ((i10 & 134217728) == 0) {
                iArr[i9] = i10 | 134217728;
                if (!m8592l(iArr, m8365p)) {
                    c5084f0.m8349K(c5084f0.m8373x(c5084f0.f20558b, i8));
                }
            }
        }
        Object m8490H = c5155q.m8490H();
        C5149n c5149n = m8490H instanceof C5149n ? (C5149n) m8490H : null;
        if (c5149n == null) {
            c5155q2 = c5155q;
            c5149n = new C5149n(new C5151o(c5155q2, c5155q.f20740P, c5155q.f20756p, c5155q.f20726B, c5155q.f20747g.f20804B));
            c5155q2.m8527j0(c5149n);
        } else {
            c5155q2 = c5155q;
        }
        InterfaceC5142j0 m8533n = c5155q2.m8533n();
        C5151o c5151o = c5149n.f20698m;
        c5151o.f20710f.setValue(m8533n);
        c5155q2.m8536q(false);
        return c5151o;
    }

    /* renamed from: Z */
    public static final InterfaceC5122Z m8571Z(Object obj, C5155q c5155q) {
        Object m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
            m8497O = m8564S(obj, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        interfaceC5122Z.setValue(obj);
        return interfaceC5122Z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
    
        if (r1 == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8572a(C5150n0 c5150n0, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        InterfaceC5119X0 interfaceC5119X0;
        InterfaceC5142j0 c6932e;
        boolean z8;
        InterfaceC5142j0 interfaceC5142j0;
        C5154p0 m8541v;
        InterfaceC5142j0 interfaceC5142j02;
        InterfaceC5142j0 c6932e2;
        c5155q.m8509a0(-1350970552);
        InterfaceC5142j0 m8533n = c5155q.m8533n();
        c5155q.m8503V(201, f20775b);
        Object m8497O = c5155q.m8497O();
        if (AbstractC5444k.m9023c(m8497O, C5145l.f20694a)) {
            interfaceC5119X0 = null;
        } else {
            AbstractC5444k.m9026f(m8497O, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            interfaceC5119X0 = (InterfaceC5119X0) m8497O;
        }
        AbstractC5148m0 abstractC5148m0 = c5150n0.f20699a;
        Object m8457c = abstractC5148m0.m8457c(c5150n0, interfaceC5119X0);
        boolean equals = m8457c.equals(interfaceC5119X0);
        if (!equals) {
            c5155q.m8525i0(m8457c);
        }
        if (c5155q.f20739O) {
            if (!c5150n0.f20704f) {
                boolean containsKey = ((C6932e) m8533n).containsKey(abstractC5148m0);
                c6932e2 = m8533n;
            }
            C6932e c6932e3 = (C6932e) m8533n;
            c6932e3.getClass();
            C0943p m10866u = c6932e3.f25443m.m10866u(abstractC5148m0, abstractC5148m0.hashCode(), m8457c, 0);
            c6932e2 = c6932e3;
            if (m10866u != null) {
                c6932e2 = new C6932e((C6294o) m10866u.f3376o, c6932e3.f25444n + m10866u.f3375n);
            }
            c5155q.f20733I = true;
            interfaceC5142j02 = c6932e2;
        } else {
            C5078C0 c5078c0 = c5155q.f20730F;
            Object m8313b = c5078c0.m8313b(c5078c0.f20520b, c5078c0.f20525g);
            AbstractC5444k.m9026f(m8313b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC5142j0 interfaceC5142j03 = (InterfaceC5142j0) m8313b;
            if (!(c5155q.m8487E() && equals) && (c5150n0.f20704f || !((C6932e) m8533n).containsKey(abstractC5148m0))) {
                C6932e c6932e4 = (C6932e) m8533n;
                c6932e4.getClass();
                C0943p m10866u2 = c6932e4.f25443m.m10866u(abstractC5148m0, abstractC5148m0.hashCode(), m8457c, 0);
                c6932e = c6932e4;
                if (m10866u2 != null) {
                    c6932e = new C6932e((C6294o) m10866u2.f3376o, c6932e4.f25444n + m10866u2.f3375n);
                }
            } else {
                c6932e = interfaceC5142j03;
            }
            interfaceC5142j02 = c6932e;
            if (c5155q.f20764x || interfaceC5142j03 != c6932e) {
                z8 = true;
                interfaceC5142j0 = c6932e;
                if (z8 && !c5155q.f20739O) {
                    c5155q.m8495M(interfaceC5142j0);
                }
                boolean z9 = c5155q.f20762v;
                C1412v c1412v = c5155q.f20763w;
                c1412v.m3100b(z9 ? 1 : 0);
                c5155q.f20762v = z8;
                c5155q.f20734J = interfaceC5142j0;
                c5155q.m8501T(f20776c, 202, interfaceC5142j0, 0);
                interfaceC5044e.mo3i(c5155q, Integer.valueOf((i8 >> 3) & 14));
                c5155q.m8536q(false);
                c5155q.m8536q(false);
                c5155q.f20762v = c1412v.m3099a() != 0;
                c5155q.f20734J = null;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                    m8541v.f20721d = new C0414n(c5150n0, interfaceC5044e, i8, 7);
                    return;
                }
                return;
            }
        }
        z8 = false;
        interfaceC5142j0 = interfaceC5142j02;
        if (z8) {
            c5155q.m8495M(interfaceC5142j0);
        }
        boolean z92 = c5155q.f20762v;
        C1412v c1412v2 = c5155q.f20763w;
        c1412v2.m3100b(z92 ? 1 : 0);
        c5155q.f20762v = z8;
        c5155q.f20734J = interfaceC5142j0;
        c5155q.m8501T(f20776c, 202, interfaceC5142j0, 0);
        interfaceC5044e.mo3i(c5155q, Integer.valueOf((i8 >> 3) & 14));
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        c5155q.f20762v = c1412v2.m3099a() != 0;
        c5155q.f20734J = null;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: a0 */
    public static final void m8573a0(C5084F0 c5084f0, C1373b0 c1373b0) {
        int i8;
        int[] iArr = c5084f0.f20558b;
        int i9 = c5084f0.f20576t;
        int m8356f = c5084f0.m8356f(iArr, c5084f0.m8365p(c5084f0.m8366q(i9) + i9));
        for (int m8356f2 = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(c5084f0.f20576t)); m8356f2 < m8356f; m8356f2++) {
            Object obj = c5084f0.f20559c[c5084f0.m8357g(m8356f2)];
            int i10 = -1;
            if (obj instanceof InterfaceC5141j) {
                int m8364o = c5084f0.m8364o() - m8356f2;
                InterfaceC5141j interfaceC5141j = (InterfaceC5141j) obj;
                C10812C c10812c = (C10812C) c1373b0.f4811f;
                if (c10812c == null) {
                    int i11 = AbstractC10816G.f46022a;
                    c10812c = new C10812C();
                    c1373b0.f4811f = c10812c;
                }
                c10812c.f46015b[c10812c.m17354d(interfaceC5141j)] = interfaceC5141j;
                c1373b0.m2988h(interfaceC5141j, m8364o, -1, -1);
            }
            if (obj instanceof C5172y0) {
                int m8364o2 = c5084f0.m8364o() - m8356f2;
                C5172y0 c5172y0 = (C5172y0) obj;
                C5127c c5127c = c5172y0.f20860b;
                if (c5127c == null || !c5127c.m8384a()) {
                    i8 = -1;
                } else {
                    i10 = c5084f0.m8353c(c5127c);
                    i8 = c5084f0.m8364o() - c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(c5084f0.m8366q(i10) + i10));
                }
                c1373b0.m2988h(c5172y0.f20859a, m8364o2, i10, i8);
            }
            if (obj instanceof C5154p0) {
                ((C5154p0) obj).m8479d();
            }
        }
        c5084f0.m8339A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v4, types: [W.j0, java.lang.Object] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8574b(C5150n0[] c5150n0Arr, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        C6932e m8523h0;
        boolean z8;
        C5154p0 m8541v;
        c5155q.m8509a0(-1390796515);
        InterfaceC5142j0 m8533n = c5155q.m8533n();
        c5155q.m8503V(201, f20775b);
        if (c5155q.f20739O) {
            m8523h0 = c5155q.m8523h0(m8533n, m8589i0(c5150n0Arr, m8533n, C6932e.f27770p));
            c5155q.f20733I = true;
        } else {
            C5078C0 c5078c0 = c5155q.f20730F;
            Object m8318g = c5078c0.m8318g(c5078c0.f20525g, 0);
            AbstractC5444k.m9026f(m8318g, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            ?? r12 = (InterfaceC5142j0) m8318g;
            C5078C0 c5078c02 = c5155q.f20730F;
            Object m8318g2 = c5078c02.m8318g(c5078c02.f20525g, 1);
            AbstractC5444k.m9026f(m8318g2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC5142j0 interfaceC5142j0 = (InterfaceC5142j0) m8318g2;
            C6932e m8589i0 = m8589i0(c5150n0Arr, m8533n, interfaceC5142j0);
            if (c5155q.m8487E() && !c5155q.f20764x && interfaceC5142j0.equals(m8589i0)) {
                c5155q.f20751k = c5155q.f20730F.m8323l() + c5155q.f20751k;
                m8523h0 = r12;
            } else {
                m8523h0 = c5155q.m8523h0(m8533n, m8589i0);
                if (c5155q.f20764x || !AbstractC5444k.m9023c(m8523h0, r12)) {
                    z8 = true;
                    if (z8 && !c5155q.f20739O) {
                        c5155q.m8495M(m8523h0);
                    }
                    boolean z9 = c5155q.f20762v;
                    C1412v c1412v = c5155q.f20763w;
                    c1412v.m3100b(z9 ? 1 : 0);
                    c5155q.f20762v = z8;
                    c5155q.f20734J = m8523h0;
                    c5155q.m8501T(f20776c, 202, m8523h0, 0);
                    interfaceC5044e.mo3i(c5155q, Integer.valueOf((i8 >> 3) & 14));
                    c5155q.m8536q(false);
                    c5155q.m8536q(false);
                    c5155q.f20762v = c1412v.m3099a() != 0;
                    c5155q.f20734J = null;
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                        m8541v.f20721d = new C0414n(c5150n0Arr, interfaceC5044e, i8, 6);
                        return;
                    }
                    return;
                }
            }
        }
        z8 = false;
        if (z8) {
            c5155q.m8495M(m8523h0);
        }
        boolean z92 = c5155q.f20762v;
        C1412v c1412v2 = c5155q.f20763w;
        c1412v2.m3100b(z92 ? 1 : 0);
        c5155q.f20762v = z8;
        c5155q.f20734J = m8523h0;
        c5155q.m8501T(f20776c, 202, m8523h0, 0);
        interfaceC5044e.mo3i(c5155q, Integer.valueOf((i8 >> 3) & 14));
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        c5155q.f20762v = c1412v2.m3099a() != 0;
        c5155q.f20734J = null;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: b0 */
    public static final void m8575b0(boolean z8) {
        if (z8) {
            return;
        }
        m8546A("Check failed");
        throw null;
    }

    /* renamed from: c */
    public static final void m8576c(Object obj, InterfaceC5042c interfaceC5042c, C5155q c5155q) {
        boolean m8520g = c5155q.m8520g(obj);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            m8497O = new C5085G(interfaceC5042c);
            c5155q.m8525i0(m8497O);
        }
    }

    /* renamed from: c0 */
    public static final int m8577c0(ArrayList arrayList, int i8, int i9) {
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int i12 = ((C5127c) arrayList.get(i11)).f20662a;
            if (i12 < 0) {
                i12 += i9;
            }
            int m9029i = AbstractC5444k.m9029i(i12, i8);
            if (m9029i < 0) {
                i10 = i11 + 1;
            } else {
                if (m9029i <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* renamed from: d */
    public static final void m8578d(Object obj, Object obj2, InterfaceC5042c interfaceC5042c, C5155q c5155q) {
        boolean m8520g = c5155q.m8520g(obj) | c5155q.m8520g(obj2);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            m8497O = new C5085G(interfaceC5042c);
            c5155q.m8525i0(m8497O);
        }
    }

    /* renamed from: d0 */
    public static final void m8579d0(InterfaceC5044e interfaceC5044e, C5155q c5155q, Object obj) {
        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), obj)) {
            c5155q.m8525i0(obj);
            c5155q.m8510b(obj, interfaceC5044e);
        }
    }

    /* renamed from: e */
    public static final void m8580e(Object obj, Object obj2, Object obj3, InterfaceC5042c interfaceC5042c, C5155q c5155q) {
        boolean m8520g = c5155q.m8520g(obj) | c5155q.m8520g(obj2) | c5155q.m8520g(obj3);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            m8497O = new C5085G(interfaceC5042c);
            c5155q.m8525i0(m8497O);
        }
    }

    /* renamed from: e0 */
    public static final C5755l m8581e0(InterfaceC5040a interfaceC5040a) {
        return new C5755l(new C5109S0(interfaceC5040a, null));
    }

    /* renamed from: f */
    public static final void m8582f(Object[] objArr, InterfaceC5042c interfaceC5042c, C5155q c5155q) {
        boolean z8 = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            z8 |= c5155q.m8520g(obj);
        }
        Object m8497O = c5155q.m8497O();
        if (z8 || m8497O == C5145l.f20694a) {
            c5155q.m8525i0(new C5085G(interfaceC5042c));
        }
    }

    /* renamed from: f0 */
    public static final void m8583f0(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: g */
    public static final void m8584g(InterfaceC5044e interfaceC5044e, C5155q c5155q, Object obj) {
        InterfaceC2723j mo8465h = c5155q.f20742b.mo8465h();
        boolean m8520g = c5155q.m8520g(obj);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            m8497O = new C5105Q(mo8465h, interfaceC5044e);
            c5155q.m8525i0(m8497O);
        }
    }

    /* renamed from: g0 */
    public static final void m8585g0(String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: h */
    public static final void m8586h(Object obj, Object obj2, InterfaceC5044e interfaceC5044e, C5155q c5155q) {
        InterfaceC2723j mo8465h = c5155q.f20742b.mo8465h();
        boolean m8520g = c5155q.m8520g(obj) | c5155q.m8520g(obj2);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            m8497O = new C5105Q(mo8465h, interfaceC5044e);
            c5155q.m8525i0(m8497O);
        }
    }

    /* renamed from: h0 */
    public static final int m8587h0(int i8) {
        int i9 = 306783378 & i8;
        int i10 = 613566756 & i8;
        return (i8 & (-920350135)) | (i10 >> 1) | i9 | ((i9 << 1) & i10);
    }

    /* renamed from: i */
    public static final void m8588i(Object obj, Object obj2, Object obj3, InterfaceC5044e interfaceC5044e, C5155q c5155q) {
        InterfaceC2723j mo8465h = c5155q.f20742b.mo8465h();
        boolean m8520g = c5155q.m8520g(obj) | c5155q.m8520g(obj2) | c5155q.m8520g(obj3);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            m8497O = new C5105Q(mo8465h, interfaceC5044e);
            c5155q.m8525i0(m8497O);
        }
    }

    /* renamed from: i0 */
    public static final C6932e m8589i0(C5150n0[] c5150n0Arr, InterfaceC5142j0 interfaceC5142j0, InterfaceC5142j0 interfaceC5142j02) {
        C6932e c6932e = C6932e.f27770p;
        C6931d c6931d = new C6931d(c6932e);
        c6931d.f27769s = c6932e;
        for (C5150n0 c5150n0 : c5150n0Arr) {
            AbstractC5148m0 abstractC5148m0 = c5150n0.f20699a;
            if (c5150n0.f20704f || !((C6932e) interfaceC5142j0).containsKey(abstractC5148m0)) {
                c6931d.put(abstractC5148m0, abstractC5148m0.m8457c(c5150n0, (InterfaceC5119X0) ((C6932e) interfaceC5142j02).get(abstractC5148m0)));
            }
        }
        return c6931d.mo9607b();
    }

    /* renamed from: j */
    public static final void m8590j(Object[] objArr, InterfaceC5044e interfaceC5044e, C5155q c5155q) {
        InterfaceC2723j mo8465h = c5155q.f20742b.mo8465h();
        boolean z8 = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            z8 |= c5155q.m8520g(obj);
        }
        Object m8497O = c5155q.m8497O();
        if (z8 || m8497O == C5145l.f20694a) {
            c5155q.m8525i0(new C5105Q(mo8465h, interfaceC5044e));
        }
    }

    /* renamed from: k */
    public static final void m8591k(InterfaceC5040a interfaceC5040a, C5155q c5155q) {
        C5581a c5581a = c5155q.f20736L.f22387b;
        c5581a.getClass();
        C5602v c5602v = C5602v.f22422c;
        C5580E c5580e = c5581a.f22385e;
        c5580e.m9230q0(c5602v);
        AbstractC3487a.m6329e0(c5580e, 0, interfaceC5040a);
        int i8 = c5580e.f22383k;
        int i9 = c5602v.f22371a;
        int m9223j0 = C5580E.m9223j0(c5580e, i9);
        int i10 = c5602v.f22372b;
        if (i8 == m9223j0 && c5580e.f22384l == C5580E.m9223j0(c5580e, i10)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i11 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            if (((1 << i12) & c5580e.f22383k) != 0) {
                if (i11 > 0) {
                    sb.append(", ");
                }
                sb.append(c5602v.mo9193b(i12));
                i11++;
            }
        }
        String sb2 = sb.toString();
        StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            if (((1 << i14) & c5580e.f22384l) != 0) {
                if (i11 > 0) {
                    m8451v.append(", ");
                }
                m8451v.append(c5602v.mo9194c(i14));
                i13++;
            }
        }
        String sb3 = m8451v.toString();
        AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(c5602v);
        sb4.append(". Not all arguments were provided. Missing ");
        AbstractC5147m.m8425D(sb4, i11, " int arguments (", sb2, ") and ");
        AbstractC5147m.m8429H(sb4, i13, " object arguments (", sb3, ").");
        throw null;
    }

    /* renamed from: l */
    public static final boolean m8592l(int[] iArr, int i8) {
        return (iArr[(i8 * 5) + 1] & 67108864) != 0;
    }

    /* renamed from: m */
    public static final int m8593m(int[] iArr, int i8) {
        return iArr[(i8 * 5) + 4];
    }

    /* renamed from: n */
    public static final int m8594n(int[] iArr, int i8) {
        return iArr[(i8 * 5) + 3];
    }

    /* renamed from: o */
    public static final boolean m8595o(int[] iArr, int i8) {
        return (iArr[(i8 * 5) + 1] & 268435456) != 0;
    }

    /* renamed from: p */
    public static final boolean m8596p(int[] iArr, int i8) {
        return (iArr[(i8 * 5) + 1] & 536870912) != 0;
    }

    /* renamed from: q */
    public static final boolean m8597q(int[] iArr, int i8) {
        return (iArr[(i8 * 5) + 1] & 1073741824) != 0;
    }

    /* renamed from: r */
    public static final int m8598r(ArrayList arrayList, int i8, int i9) {
        int m8577c0 = m8577c0(arrayList, i8, i9);
        return m8577c0 >= 0 ? m8577c0 : -(m8577c0 + 1);
    }

    /* renamed from: s */
    public static final int m8599s(int[] iArr, int i8) {
        return iArr[(i8 * 5) + 1] & 67108863;
    }

    /* renamed from: t */
    public static final int m8600t(int[] iArr, int i8) {
        return iArr[(i8 * 5) + 2];
    }

    /* renamed from: u */
    public static final void m8601u(ArrayList arrayList, int i8, int i9) {
        int m8554I = m8554I(i8, arrayList);
        if (m8554I < 0) {
            m8554I = -(m8554I + 1);
        }
        while (m8554I < arrayList.size() && ((C5099N) arrayList.get(m8554I)).f20604b < i9) {
            arrayList.remove(m8554I);
        }
    }

    /* renamed from: v */
    public static final int m8602v(int[] iArr, int i8) {
        int i9 = i8 * 5;
        int i10 = iArr[i9 + 4];
        int i11 = 1;
        switch (iArr[i9 + 1] >> 28) {
            case 0:
                i11 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        return i11 + i10;
    }

    /* renamed from: w */
    public static final void m8603w(int i8, int i9, int[] iArr) {
        m8575b0(i9 >= 0);
        iArr[(i8 * 5) + 3] = i9;
    }

    /* renamed from: x */
    public static final void m8604x(int i8, int i9, int[] iArr) {
        m8575b0(i9 >= 0 && i9 < 67108863);
        int i10 = (i8 * 5) + 1;
        iArr[i10] = i9 | (iArr[i10] & (-67108864));
    }

    /* renamed from: y */
    public static final InterfaceC5122Z m8605y(InterfaceC9517h interfaceC9517h, Object obj, InterfaceC2723j interfaceC2723j, C5155q c5155q, int i8, int i9) {
        if ((i9 & 2) != 0) {
            interfaceC2723j = C2724k.f9706m;
        }
        InterfaceC2723j interfaceC2723j2 = interfaceC2723j;
        boolean m8524i = c5155q.m8524i(interfaceC2723j2) | c5155q.m8524i(interfaceC9517h);
        Object m8497O = c5155q.m8497O();
        if (m8524i || m8497O == C5145l.f20694a) {
            m8497O = new C5107R0(interfaceC2723j2, interfaceC9517h, null);
            c5155q.m8525i0(m8497O);
        }
        return m8568W(obj, interfaceC9517h, interfaceC2723j2, (InterfaceC5044e) m8497O, c5155q, ((i8 >> 3) & 14) | (i8 & 896));
    }

    /* renamed from: z */
    public static final InterfaceC5122Z m8606z(InterfaceC9524k0 interfaceC9524k0, C5155q c5155q) {
        return m8605y(interfaceC9524k0, interfaceC9524k0.getValue(), C2724k.f9706m, c5155q, 0, 0);
    }
}
