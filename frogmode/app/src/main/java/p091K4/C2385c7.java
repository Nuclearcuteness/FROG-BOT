package p091K4;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p003A2.C0047P;
import p003A2.C0052V;
import p026D.C0482E;
import p042E7.C0937j;
import p072I2.C1726K;
import p072I2.InterfaceC1745q;
import p091K4.C2385c7;
import p172U1.C4662M;
import p172U1.C4679c;
import p172U1.C4719w;
import p172U1.InterfaceC4717v;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.C5615E;
import p199X1.C5642y;
import p246c3.C6483m;
import p270f2.C7124f;
import p270f2.C7126g;
import p270f2.C7135k0;
import p270f2.C7147q0;
import p270f2.InterfaceC7098J;
import p270f2.InterfaceC7100L;
import p270f2.InterfaceC7145p0;
import p279g2.C7402D;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p304j$.util.Objects;
import p335m2.C10127h;
import p362p3.C10583D;
import p362p3.C10584E;
import p362p3.C10585F;
import p362p3.InterfaceC10580A;
import p362p3.InterfaceC10586G;
import p411v3.C11534z;
import p411v3.InterfaceC11496d;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: K4.c7 */
/* loaded from: classes3.dex */
public final class C2385c7 implements InterfaceC12489j, InterfaceC7098J, InterfaceC10580A, InterfaceC11496d {

    /* renamed from: m */
    public int f8647m;

    /* renamed from: n */
    public Object f8648n;

    /* renamed from: o */
    public Object f8649o;

    /* renamed from: p */
    public Object f8650p;

    /* renamed from: q */
    public Object f8651q;

    public /* synthetic */ C2385c7(Object obj, Object obj2, Serializable serializable, Object[] objArr, int i8) {
        this.f8648n = obj;
        this.f8649o = obj2;
        this.f8650p = serializable;
        this.f8651q = objArr;
        this.f8647m = i8;
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: A */
    public /* synthetic */ void mo808A(C4719w c4719w) {
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: R */
    public synchronized void mo810R() {
        C7135k0 c7135k0 = (C7135k0) ((ArrayDeque) this.f8651q).poll();
        if (c7135k0 == null) {
            this.f8647m++;
            return;
        }
        ((C7147q0) this.f8650p).m12480f(new C7124f(this, 4, c7135k0), true);
        C7135k0 c7135k02 = (C7135k0) ((ArrayDeque) this.f8651q).peek();
        if (c7135k02 != null && c7135k02.f28711b == Long.MIN_VALUE) {
            C7147q0 c7147q0 = (C7147q0) this.f8650p;
            InterfaceC7100L interfaceC7100L = (InterfaceC7100L) this.f8649o;
            Objects.requireNonNull(interfaceC7100L);
            c7147q0.m12480f(new C7126g(interfaceC7100L, 1), true);
            ((ArrayDeque) this.f8651q).remove();
        }
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: a */
    public void mo4582a() {
        ((C7402D) this.f8651q).m12804q1();
        this.f8647m = 0;
    }

    @Override // p362p3.InterfaceC10580A
    /* renamed from: c */
    public void mo4584c(C5642y c5642y) {
        C5615E c5615e;
        SparseBooleanArray sparseBooleanArray;
        SparseArray sparseArray;
        C5615E c5615e2;
        int i8;
        int i9;
        C5615E c5615e3;
        int i10;
        int i11;
        if (c5642y.m9396B() != 2) {
            return;
        }
        C10583D c10583d = (C10583D) this.f8651q;
        int i12 = c10583d.f44951a;
        int i13 = 0;
        List list = c10583d.f44953c;
        if (i12 == 1 || i12 == 2 || c10583d.f44964n == 1) {
            c5615e = (C5615E) list.get(0);
        } else {
            c5615e = new C5615E(((C5615E) list.get(0)).m9251d());
            list.add(c5615e);
        }
        if ((c5642y.m9396B() & 128) == 0) {
            return;
        }
        c5642y.m9409O(1);
        int m9402H = c5642y.m9402H();
        int i14 = 3;
        c5642y.m9409O(3);
        C1726K c1726k = (C1726K) this.f8648n;
        c5642y.m9418l(c1726k.f6136b, 0, 2);
        c1726k.m3784q(0);
        c1726k.m3787t(3);
        c10583d.f44970t = c1726k.m3776i(13);
        c5642y.m9418l(c1726k.f6136b, 0, 2);
        c1726k.m3784q(0);
        c1726k.m3787t(4);
        c5642y.m9409O(c1726k.m3776i(12));
        C0482E c0482e = c10583d.f44956f;
        int i15 = c10583d.f44951a;
        if (i15 == 2 && c10583d.f44968r == null) {
            InterfaceC10586G m1247q = c0482e.m1247q(21, new C6483m(21, null, 0, null, AbstractC5617G.f22446b));
            c10583d.f44968r = m1247q;
            if (m1247q != null) {
                m1247q.mo17100b(c5615e, c10583d.f44963m, new C10585F(m9402H, 21, 8192));
            }
        }
        SparseArray sparseArray2 = (SparseArray) this.f8649o;
        sparseArray2.clear();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f8650p;
        sparseIntArray.clear();
        int m9410a = c5642y.m9410a();
        while (true) {
            sparseBooleanArray = c10583d.f44959i;
            if (m9410a <= 0) {
                break;
            }
            c5642y.m9418l(c1726k.f6136b, i13, 5);
            c1726k.m3784q(i13);
            int m3776i = c1726k.m3776i(8);
            c1726k.m3787t(i14);
            int m3776i2 = c1726k.m3776i(13);
            c1726k.m3787t(4);
            int m3776i3 = c1726k.m3776i(12);
            int i16 = c5642y.f22536b;
            int i17 = i16 + m3776i3;
            String str = null;
            ArrayList arrayList = null;
            int i18 = -1;
            int i19 = 0;
            C1726K c1726k2 = c1726k;
            while (true) {
                if (c5642y.f22536b >= i17) {
                    i9 = m9410a;
                    break;
                }
                int m9396B = c5642y.m9396B();
                i9 = m9410a;
                int m9396B2 = c5642y.f22536b + c5642y.m9396B();
                if (m9396B2 > i17) {
                    break;
                }
                if (m9396B == 5) {
                    long m9398D = c5642y.m9398D();
                    if (m9398D == 1094921523) {
                        i18 = 129;
                    } else if (m9398D == 1161904947) {
                        i18 = 135;
                    } else {
                        if (m9398D != 1094921524) {
                            if (m9398D == 1212503619) {
                                i18 = 36;
                            }
                        }
                        i18 = 172;
                    }
                    c5615e3 = c5615e;
                    i10 = m9402H;
                    i11 = m9396B2;
                    c5642y.m9409O(i11 - c5642y.f22536b);
                    c5615e = c5615e3;
                    m9410a = i9;
                    m9402H = i10;
                } else {
                    if (m9396B == 106) {
                        c5615e3 = c5615e;
                        i10 = m9402H;
                        i11 = m9396B2;
                        i18 = 129;
                    } else if (m9396B == 122) {
                        c5615e3 = c5615e;
                        i10 = m9402H;
                        i11 = m9396B2;
                        i18 = 135;
                    } else {
                        if (m9396B == 127) {
                            int m9396B3 = c5642y.m9396B();
                            if (m9396B3 != 21) {
                                if (m9396B3 == 14) {
                                    i18 = 136;
                                } else if (m9396B3 == 33) {
                                    i18 = 139;
                                }
                            }
                            i18 = 172;
                        } else if (m9396B == 123) {
                            c5615e3 = c5615e;
                            i10 = m9402H;
                            i11 = m9396B2;
                            i18 = 138;
                        } else if (m9396B == 10) {
                            String trim = c5642y.m9432z(3, StandardCharsets.UTF_8).trim();
                            i19 = c5642y.m9396B();
                            str = trim;
                        } else if (m9396B == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (c5642y.f22536b < m9396B2) {
                                String trim2 = c5642y.m9432z(3, StandardCharsets.UTF_8).trim();
                                c5642y.m9396B();
                                C5615E c5615e4 = c5615e;
                                byte[] bArr = new byte[4];
                                c5642y.m9418l(bArr, 0, 4);
                                arrayList2.add(new C10584E(trim2, bArr));
                                c5615e = c5615e4;
                                m9396B2 = m9396B2;
                                m9402H = m9402H;
                            }
                            c5615e3 = c5615e;
                            i10 = m9402H;
                            i11 = m9396B2;
                            arrayList = arrayList2;
                            i18 = 89;
                        } else {
                            c5615e3 = c5615e;
                            i10 = m9402H;
                            i11 = m9396B2;
                            if (m9396B == 111) {
                                i18 = Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY;
                            }
                        }
                        c5615e3 = c5615e;
                        i10 = m9402H;
                        i11 = m9396B2;
                    }
                    c5642y.m9409O(i11 - c5642y.f22536b);
                    c5615e = c5615e3;
                    m9410a = i9;
                    m9402H = i10;
                }
            }
            C5615E c5615e5 = c5615e;
            int i20 = m9402H;
            c5642y.m9408N(i17);
            C6483m c6483m = new C6483m(i18, str, i19, arrayList, Arrays.copyOfRange(c5642y.f22535a, i16, i17));
            if (m3776i == 6 || m3776i == 5) {
                m3776i = i18;
            }
            int i21 = i9 - (m3776i3 + 5);
            int i22 = i15 == 2 ? m3776i : m3776i2;
            if (!sparseBooleanArray.get(i22)) {
                InterfaceC10586G m1247q2 = (i15 == 2 && m3776i == 21) ? c10583d.f44968r : c0482e.m1247q(m3776i, c6483m);
                if (i15 != 2 || m3776i2 < sparseIntArray.get(i22, 8192)) {
                    sparseIntArray.put(i22, m3776i2);
                    sparseArray2.put(i22, m1247q2);
                }
            }
            m9410a = i21;
            c5615e = c5615e5;
            c1726k = c1726k2;
            m9402H = i20;
            i13 = 0;
            i14 = 3;
        }
        C5615E c5615e6 = c5615e;
        int i23 = m9402H;
        int size = sparseIntArray.size();
        int i24 = 0;
        while (true) {
            sparseArray = c10583d.f44958h;
            if (i24 >= size) {
                break;
            }
            int keyAt = sparseIntArray.keyAt(i24);
            int valueAt = sparseIntArray.valueAt(i24);
            sparseBooleanArray.put(keyAt, true);
            c10583d.f44960j.put(valueAt, true);
            InterfaceC10586G interfaceC10586G = (InterfaceC10586G) sparseArray2.valueAt(i24);
            if (interfaceC10586G != null) {
                if (interfaceC10586G != c10583d.f44968r) {
                    InterfaceC1745q interfaceC1745q = c10583d.f44963m;
                    i8 = i23;
                    C10585F c10585f = new C10585F(i8, keyAt, 8192);
                    c5615e2 = c5615e6;
                    interfaceC10586G.mo17100b(c5615e2, interfaceC1745q, c10585f);
                } else {
                    c5615e2 = c5615e6;
                    i8 = i23;
                }
                sparseArray.put(valueAt, interfaceC10586G);
            } else {
                c5615e2 = c5615e6;
                i8 = i23;
            }
            i24++;
            c5615e6 = c5615e2;
            i23 = i8;
        }
        if (i15 == 2) {
            if (c10583d.f44965o) {
                return;
            }
            c10583d.f44963m.mo243i();
            c10583d.f44964n = 0;
            c10583d.f44965o = true;
            return;
        }
        sparseArray.remove(this.f8647m);
        int i25 = i15 == 1 ? 0 : c10583d.f44964n - 1;
        c10583d.f44964n = i25;
        if (i25 == 0) {
            c10583d.f44963m.mo243i();
            c10583d.f44965o = true;
        }
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: d */
    public AbstractC8321U mo4585d() {
        C0047P c0047p = new C0047P(4, 11);
        C10127h c10127h = (C10127h) this.f8650p;
        String str = (String) c10127h.f43375o;
        if (str != null) {
            c0047p.mo96C(1, str);
        }
        String str2 = (String) c10127h.f43376p;
        if (str2 != null) {
            c0047p.mo96C(2, str2);
        }
        return c0047p.mo106c();
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: e */
    public int mo4586e(C4679c c4679c) {
        if (this.f8647m == 2) {
            C7402D c7402d = (C7402D) this.f8651q;
            long mo5731q0 = c7402d.mo5731q0();
            c4679c.f18300a = AbstractC5617G.m9283a0(Math.min(c7402d.mo5670L0(), mo5731q0), mo5731q0);
        }
        return this.f8647m;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        AtomicReference atomicReference;
        AbstractC5444k.m9028h(c0937j, "call");
        do {
            atomicReference = (AtomicReference) this.f8648n;
            if (atomicReference.compareAndSet(null, iOException)) {
                break;
            }
        } while (atomicReference.get() == null);
        ((CountDownLatch) this.f8649o).countDown();
    }

    /* renamed from: g */
    public synchronized void m4587g(final C4719w c4719w, final long j8) {
        try {
            if (this.f8647m > 0) {
                ((C7147q0) this.f8650p).m12480f(new InterfaceC7145p0() { // from class: f2.G
                    @Override // p270f2.InterfaceC7145p0
                    public final void run() {
                        C2385c7 c2385c7 = C2385c7.this;
                        ((InterfaceC7100L) c2385c7.f8649o).mo12431g((InterfaceC4717v) c2385c7.f8648n, c4719w, j8);
                    }
                }, true);
                this.f8647m--;
            } else {
                ((ArrayDeque) this.f8651q).add(new C7135k0(c4719w, j8));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: h */
    public synchronized void m4588h() {
        try {
            if (((ArrayDeque) this.f8651q).isEmpty()) {
                C7147q0 c7147q0 = (C7147q0) this.f8650p;
                InterfaceC7100L interfaceC7100L = (InterfaceC7100L) this.f8649o;
                Objects.requireNonNull(interfaceC7100L);
                c7147q0.m12480f(new C7126g(interfaceC7100L, 1), true);
            } else {
                ((ArrayDeque) this.f8651q).add(new C7135k0(C4719w.f18688e, Long.MIN_VALUE));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        CountDownLatch countDownLatch = (CountDownLatch) this.f8649o;
        AbstractC5444k.m9028h(c0937j, "call");
        try {
            String str = (String) this.f8650p;
            String[] strArr = (String[]) this.f8651q;
            int i8 = this.f8647m;
            int i9 = c12476j.f52603p;
            try {
                if (200 > i9 || i9 >= 300) {
                    throw new C0052V(i9, str);
                }
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                strArr[i8] = m19744m;
                c12476j.close();
            } finally {
            }
        } catch (IOException e3) {
            AtomicReference atomicReference = (AtomicReference) this.f8648n;
            while (!atomicReference.compareAndSet(null, e3) && atomicReference.get() == null) {
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    @Override // p411v3.InterfaceC11496d
    public void start() {
        C4662M c4662m = ((C11534z) this.f8649o).f49111a;
        C7402D c7402d = (C7402D) this.f8651q;
        c7402d.getClass();
        c7402d.mo5666J0(AbstractC8318Q.m13924t(c4662m));
        c7402d.mo5702c();
        this.f8647m = 1;
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: u */
    public synchronized void mo817u() {
        this.f8647m = 0;
        ((ArrayDeque) this.f8651q).clear();
    }

    public C2385c7(InterfaceC4717v interfaceC4717v, InterfaceC7100L interfaceC7100L, C7147q0 c7147q0) {
        this.f8648n = interfaceC4717v;
        this.f8649o = interfaceC7100L;
        this.f8650p = c7147q0;
        this.f8651q = new ArrayDeque();
    }

    @Override // p362p3.InterfaceC10580A
    /* renamed from: b */
    public void mo4583b(C5615E c5615e, InterfaceC1745q interfaceC1745q, C10585F c10585f) {
    }
}
