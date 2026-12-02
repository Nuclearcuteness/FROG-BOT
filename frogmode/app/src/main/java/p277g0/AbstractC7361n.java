package p277g0;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p035E.C0698o0;
import p035E.C0700p0;
import p050F6.AbstractC1145n;
import p050F6.C1157z;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5083F;
import p188W.C5121Y0;
import p188W.C5131e;
import p195W6.AbstractC5444k;
import p206Y.C5709f;
import p247c4.C6491A;
import p384s.C10812C;

/* renamed from: g0.n */
/* loaded from: classes.dex */
public abstract class AbstractC7361n {

    /* renamed from: a */
    public static final C6491A f30184a = new C6491A(11);

    /* renamed from: b */
    public static final Object f30185b = new Object();

    /* renamed from: c */
    public static C7358k f30186c;

    /* renamed from: d */
    public static int f30187d;

    /* renamed from: e */
    public static final C0700p0 f30188e;

    /* renamed from: f */
    public static final C0698o0 f30189f;

    /* renamed from: g */
    public static Object f30190g;

    /* renamed from: h */
    public static Object f30191h;

    /* renamed from: i */
    public static final AtomicReference f30192i;

    /* renamed from: j */
    public static final AbstractC7354g f30193j;

    /* renamed from: k */
    public static final C5131e f30194k;

    static {
        C7358k c7358k = C7358k.f30174q;
        f30186c = c7358k;
        f30187d = 2;
        C0700p0 c0700p0 = new C0700p0();
        c0700p0.f2464c = new int[16];
        c0700p0.f2465d = new int[16];
        int[] iArr = new int[16];
        int i8 = 0;
        while (i8 < 16) {
            int i9 = i8 + 1;
            iArr[i8] = i9;
            i8 = i9;
        }
        c0700p0.f2466e = iArr;
        f30188e = c0700p0;
        C0698o0 c0698o0 = new C0698o0(4, (byte) 0);
        c0698o0.f2458o = new int[16];
        c0698o0.f2459p = new C5121Y0[16];
        f30189f = c0698o0;
        C1157z c1157z = C1157z.f3959m;
        f30190g = c1157z;
        f30191h = c1157z;
        int i10 = f30187d;
        f30187d = i10 + 1;
        C7349b c7349b = new C7349b(i10, c7358k);
        f30186c = f30186c.m12710l(c7349b.f30164b);
        AtomicReference atomicReference = new AtomicReference(c7349b);
        f30192i = atomicReference;
        f30193j = (AbstractC7354g) atomicReference.get();
        f30194k = new C5131e(0);
    }

    /* renamed from: a */
    public static final void m12711a() {
        m12716f(C7359l.f30179o);
    }

    /* renamed from: b */
    public static final InterfaceC5042c m12712b(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        return (interfaceC5042c == null || interfaceC5042c2 == null || interfaceC5042c == interfaceC5042c2) ? interfaceC5042c == null ? interfaceC5042c2 : interfaceC5042c : new C7348a(interfaceC5042c, interfaceC5042c2, 2);
    }

    /* renamed from: c */
    public static final HashMap m12713c(C7350c c7350c, C7350c c7350c2, C7358k c7358k) {
        long[] jArr;
        int i8;
        C7358k c7358k2;
        long[] jArr2;
        int i9;
        C7358k c7358k3;
        char c6;
        C10812C mo12694w = c7350c2.mo12694w();
        int mo12679d = c7350c.mo12679d();
        if (mo12694w != null) {
            C7358k m12709k = c7350c2.mo12680e().m12710l(c7350c2.mo12679d()).m12709k(c7350c2.f30153j);
            Object[] objArr = mo12694w.f46015b;
            long[] jArr3 = mo12694w.f46014a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i10 = 0;
                HashMap hashMap = null;
                while (true) {
                    long j8 = jArr3[i10];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((255 & j8) < 128) {
                                InterfaceC7341A interfaceC7341A = (InterfaceC7341A) objArr[(i10 << 3) + i12];
                                AbstractC7343C mo8334a = interfaceC7341A.mo8334a();
                                c6 = '\b';
                                AbstractC7343C m12730t = m12730t(mo8334a, mo12679d, c7358k);
                                if (m12730t == null) {
                                    jArr2 = jArr3;
                                } else {
                                    jArr2 = jArr3;
                                    AbstractC7343C m12730t2 = m12730t(mo8334a, mo12679d, m12709k);
                                    if (m12730t2 != null && !m12730t.equals(m12730t2)) {
                                        i9 = mo12679d;
                                        c7358k3 = m12709k;
                                        AbstractC7343C m12730t3 = m12730t(mo8334a, c7350c2.mo12679d(), c7350c2.mo12680e());
                                        if (m12730t3 == null) {
                                            m12729s();
                                            throw null;
                                        }
                                        AbstractC7343C mo8388h = interfaceC7341A.mo8388h(m12730t2, m12730t, m12730t3);
                                        if (mo8388h == null) {
                                            return null;
                                        }
                                        if (hashMap == null) {
                                            hashMap = new HashMap();
                                        }
                                        hashMap.put(m12730t, mo8388h);
                                        hashMap = hashMap;
                                    }
                                }
                                i9 = mo12679d;
                                c7358k3 = m12709k;
                            } else {
                                jArr2 = jArr3;
                                i9 = mo12679d;
                                c7358k3 = m12709k;
                                c6 = '\b';
                            }
                            j8 >>= c6;
                            i12++;
                            jArr3 = jArr2;
                            mo12679d = i9;
                            m12709k = c7358k3;
                        }
                        jArr = jArr3;
                        i8 = mo12679d;
                        c7358k2 = m12709k;
                        if (i11 != 8) {
                            return hashMap;
                        }
                    } else {
                        jArr = jArr3;
                        i8 = mo12679d;
                        c7358k2 = m12709k;
                    }
                    if (i10 == length) {
                        return hashMap;
                    }
                    i10++;
                    jArr3 = jArr;
                    mo12679d = i8;
                    m12709k = c7358k2;
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final void m12714d(AbstractC7354g abstractC7354g) {
        int i8;
        if (f30186c.m12708j(abstractC7354g.mo12679d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(abstractC7354g.mo12679d());
        sb.append(", disposed=");
        sb.append(abstractC7354g.f30165c);
        sb.append(", applied=");
        C7350c c7350c = abstractC7354g instanceof C7350c ? (C7350c) abstractC7354g : null;
        sb.append(c7350c != null ? Boolean.valueOf(c7350c.f30156m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f30185b) {
            C0700p0 c0700p0 = f30188e;
            i8 = c0700p0.f2462a > 0 ? ((int[]) c0700p0.f2464c)[0] : -1;
        }
        sb.append(i8);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* renamed from: e */
    public static final C7358k m12715e(C7358k c7358k, int i8, int i9) {
        while (i8 < i9) {
            c7358k = c7358k.m12710l(i8);
            i8++;
        }
        return c7358k;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.List] */
    /* renamed from: f */
    public static final Object m12716f(InterfaceC5042c interfaceC5042c) {
        Object obj;
        C10812C c10812c;
        Object m12733w;
        AbstractC7354g abstractC7354g = f30193j;
        AbstractC5444k.m9026f(abstractC7354g, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f30185b) {
            try {
                obj = f30192i.get();
                c10812c = ((C7349b) obj).f30151h;
                if (c10812c != null) {
                    f30194k.addAndGet(1);
                }
                m12733w = m12733w((AbstractC7354g) obj, interfaceC5042c);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c10812c != null) {
            try {
                ?? r52 = f30190g;
                int size = r52.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((InterfaceC5044e) r52.get(i8)).mo3i(new C5709f(c10812c), obj);
                }
            } finally {
                f30194k.addAndGet(-1);
            }
        }
        synchronized (f30185b) {
            m12717g();
            if (c10812c != null) {
                Object[] objArr = c10812c.f46015b;
                long[] jArr = c10812c.f46014a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j8 = jArr[i9];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((255 & j8) < 128) {
                                    m12728r((InterfaceC7341A) objArr[(i9 << 3) + i11]);
                                }
                                j8 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length) {
                            break;
                        }
                        i9++;
                    }
                }
            }
        }
        return m12733w;
    }

    /* renamed from: g */
    public static final void m12717g() {
        C0698o0 c0698o0 = f30189f;
        int i8 = c0698o0.f2457n;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            C5121Y0 c5121y0 = ((C5121Y0[]) c0698o0.f2459p)[i9];
            Object obj = c5121y0 != null ? c5121y0.get() : null;
            if (obj != null && m12727q((InterfaceC7341A) obj)) {
                if (i10 != i9) {
                    ((C5121Y0[]) c0698o0.f2459p)[i10] = c5121y0;
                    int[] iArr = (int[]) c0698o0.f2458o;
                    iArr[i10] = iArr[i9];
                }
                i10++;
            }
            i9++;
        }
        for (int i11 = i10; i11 < i8; i11++) {
            ((C5121Y0[]) c0698o0.f2459p)[i11] = null;
            ((int[]) c0698o0.f2458o)[i11] = 0;
        }
        if (i10 != i8) {
            c0698o0.f2457n = i10;
        }
    }

    /* renamed from: h */
    public static final AbstractC7354g m12718h(AbstractC7354g abstractC7354g, InterfaceC5042c interfaceC5042c, boolean z8) {
        boolean z9 = abstractC7354g instanceof C7350c;
        if (z9 || abstractC7354g == null) {
            return new C7346F(z9 ? (C7350c) abstractC7354g : null, interfaceC5042c, null, false, z8);
        }
        return new C7347G(abstractC7354g, interfaceC5042c, z8);
    }

    /* renamed from: i */
    public static final AbstractC7343C m12719i(AbstractC7343C abstractC7343C) {
        AbstractC7343C m12730t;
        AbstractC7354g m12721k = m12721k();
        AbstractC7343C m12730t2 = m12730t(abstractC7343C, m12721k.mo12679d(), m12721k.mo12680e());
        if (m12730t2 != null) {
            return m12730t2;
        }
        synchronized (f30185b) {
            AbstractC7354g m12721k2 = m12721k();
            m12730t = m12730t(abstractC7343C, m12721k2.mo12679d(), m12721k2.mo12680e());
        }
        if (m12730t != null) {
            return m12730t;
        }
        m12729s();
        throw null;
    }

    /* renamed from: j */
    public static final AbstractC7343C m12720j(AbstractC7343C abstractC7343C, AbstractC7354g abstractC7354g) {
        AbstractC7343C m12730t = m12730t(abstractC7343C, abstractC7354g.mo12679d(), abstractC7354g.mo12680e());
        if (m12730t != null) {
            return m12730t;
        }
        m12729s();
        throw null;
    }

    /* renamed from: k */
    public static final AbstractC7354g m12721k() {
        AbstractC7354g abstractC7354g = (AbstractC7354g) f30184a.m11304u();
        return abstractC7354g == null ? (AbstractC7354g) f30192i.get() : abstractC7354g;
    }

    /* renamed from: l */
    public static final InterfaceC5042c m12722l(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8) {
        if (!z8) {
            interfaceC5042c2 = null;
        }
        return (interfaceC5042c == null || interfaceC5042c2 == null || interfaceC5042c == interfaceC5042c2) ? interfaceC5042c == null ? interfaceC5042c2 : interfaceC5042c : new C7348a(interfaceC5042c, interfaceC5042c2, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        r6 = true;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC7343C m12723m(AbstractC7343C abstractC7343C, InterfaceC7341A interfaceC7341A) {
        AbstractC7343C mo8334a = interfaceC7341A.mo8334a();
        int i8 = f30187d;
        C0700p0 c0700p0 = f30188e;
        if (c0700p0.f2462a > 0) {
            i8 = ((int[]) c0700p0.f2464c)[0];
        }
        int i9 = i8 - 1;
        AbstractC7343C abstractC7343C2 = null;
        AbstractC7343C abstractC7343C3 = null;
        while (true) {
            if (mo8334a != null) {
                int i10 = mo8334a.f30126a;
                if (i10 == 0) {
                    break;
                }
                if (i10 != 0 && i10 <= i9) {
                    if ((r6 = i10 + 0) >= 0) {
                    }
                    boolean z8 = false;
                    if (z8) {
                        continue;
                    } else if (abstractC7343C3 == null) {
                        abstractC7343C3 = mo8334a;
                    } else if (mo8334a.f30126a >= abstractC7343C3.f30126a) {
                        abstractC7343C2 = abstractC7343C3;
                    }
                }
                mo8334a = mo8334a.f30127b;
            } else {
                break;
            }
        }
        abstractC7343C2 = mo8334a;
        if (abstractC7343C2 != null) {
            abstractC7343C2.f30126a = Integer.MAX_VALUE;
            return abstractC7343C2;
        }
        AbstractC7343C mo8331b = abstractC7343C.mo8331b();
        mo8331b.f30126a = Integer.MAX_VALUE;
        mo8331b.f30127b = interfaceC7341A.mo8334a();
        interfaceC7341A.mo8337j(mo8331b);
        return mo8331b;
    }

    /* renamed from: n */
    public static final AbstractC7343C m12724n(AbstractC7343C abstractC7343C, C5083F c5083f, AbstractC7354g abstractC7354g) {
        AbstractC7343C m12723m;
        synchronized (f30185b) {
            m12723m = m12723m(abstractC7343C, c5083f);
            m12723m.mo8330a(abstractC7343C);
            m12723m.f30126a = abstractC7354g.mo12679d();
        }
        return m12723m;
    }

    /* renamed from: o */
    public static final void m12725o(AbstractC7354g abstractC7354g, InterfaceC7341A interfaceC7341A) {
        abstractC7354g.mo12691s(abstractC7354g.mo12683h() + 1);
        InterfaceC5042c mo12684i = abstractC7354g.mo12684i();
        if (mo12684i != null) {
            mo12684i.mo350c(interfaceC7341A);
        }
    }

    /* renamed from: p */
    public static final AbstractC7343C m12726p(AbstractC7343C abstractC7343C, AbstractC7342B abstractC7342B, AbstractC7354g abstractC7354g, AbstractC7343C abstractC7343C2) {
        AbstractC7343C m12723m;
        if (abstractC7354g.mo12682g()) {
            abstractC7354g.mo12688n(abstractC7342B);
        }
        int mo12679d = abstractC7354g.mo12679d();
        if (abstractC7343C2.f30126a == mo12679d) {
            return abstractC7343C2;
        }
        synchronized (f30185b) {
            m12723m = m12723m(abstractC7343C, abstractC7342B);
        }
        m12723m.f30126a = mo12679d;
        if (abstractC7343C2.f30126a != 1) {
            abstractC7354g.mo12688n(abstractC7342B);
        }
        return m12723m;
    }

    /* renamed from: q */
    public static final boolean m12727q(InterfaceC7341A interfaceC7341A) {
        AbstractC7343C abstractC7343C;
        int i8 = f30187d;
        C0700p0 c0700p0 = f30188e;
        if (c0700p0.f2462a > 0) {
            i8 = ((int[]) c0700p0.f2464c)[0];
        }
        AbstractC7343C abstractC7343C2 = null;
        AbstractC7343C abstractC7343C3 = null;
        int i9 = 0;
        for (AbstractC7343C mo8334a = interfaceC7341A.mo8334a(); mo8334a != null; mo8334a = mo8334a.f30127b) {
            int i10 = mo8334a.f30126a;
            if (i10 != 0) {
                if (i10 >= i8) {
                    i9++;
                } else if (abstractC7343C2 == null) {
                    i9++;
                    abstractC7343C2 = mo8334a;
                } else {
                    if (i10 < abstractC7343C2.f30126a) {
                        abstractC7343C = abstractC7343C2;
                        abstractC7343C2 = mo8334a;
                    } else {
                        abstractC7343C = mo8334a;
                    }
                    if (abstractC7343C3 == null) {
                        abstractC7343C3 = interfaceC7341A.mo8334a();
                        AbstractC7343C abstractC7343C4 = abstractC7343C3;
                        while (true) {
                            if (abstractC7343C3 == null) {
                                abstractC7343C3 = abstractC7343C4;
                                break;
                            }
                            int i11 = abstractC7343C3.f30126a;
                            if (i11 >= i8) {
                                break;
                            }
                            if (abstractC7343C4.f30126a < i11) {
                                abstractC7343C4 = abstractC7343C3;
                            }
                            abstractC7343C3 = abstractC7343C3.f30127b;
                        }
                    }
                    abstractC7343C2.f30126a = 0;
                    abstractC7343C2.mo8330a(abstractC7343C3);
                    abstractC7343C2 = abstractC7343C;
                }
            }
        }
        return i9 > 1;
    }

    /* renamed from: r */
    public static final void m12728r(InterfaceC7341A interfaceC7341A) {
        if (m12727q(interfaceC7341A)) {
            C0698o0 c0698o0 = f30189f;
            int i8 = c0698o0.f2457n;
            int identityHashCode = System.identityHashCode(interfaceC7341A);
            int i9 = -1;
            if (i8 > 0) {
                int i10 = c0698o0.f2457n - 1;
                int i11 = 0;
                while (true) {
                    if (i11 > i10) {
                        i9 = -(i11 + 1);
                        break;
                    }
                    int i12 = (i11 + i10) >>> 1;
                    int i13 = ((int[]) c0698o0.f2458o)[i12];
                    if (i13 < identityHashCode) {
                        i11 = i12 + 1;
                    } else if (i13 > identityHashCode) {
                        i10 = i12 - 1;
                    } else {
                        C5121Y0 c5121y0 = ((C5121Y0[]) c0698o0.f2459p)[i12];
                        if (interfaceC7341A != (c5121y0 != null ? c5121y0.get() : null)) {
                            for (int i14 = i12 - 1; -1 < i14 && ((int[]) c0698o0.f2458o)[i14] == identityHashCode; i14--) {
                                C5121Y0 c5121y02 = ((C5121Y0[]) c0698o0.f2459p)[i14];
                                if ((c5121y02 != null ? c5121y02.get() : null) == interfaceC7341A) {
                                    i9 = i14;
                                    break;
                                }
                            }
                            i12++;
                            int i15 = c0698o0.f2457n;
                            while (true) {
                                if (i12 >= i15) {
                                    i9 = -(c0698o0.f2457n + 1);
                                    break;
                                } else {
                                    if (((int[]) c0698o0.f2458o)[i12] != identityHashCode) {
                                        i9 = -(i12 + 1);
                                        break;
                                    }
                                    C5121Y0 c5121y03 = ((C5121Y0[]) c0698o0.f2459p)[i12];
                                    if ((c5121y03 != null ? c5121y03.get() : null) == interfaceC7341A) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                        }
                        i9 = i12;
                    }
                }
                if (i9 >= 0) {
                    return;
                }
            }
            int i16 = -(i9 + 1);
            C5121Y0[] c5121y0Arr = (C5121Y0[]) c0698o0.f2459p;
            int length = c5121y0Arr.length;
            if (i8 == length) {
                int i17 = length * 2;
                C5121Y0[] c5121y0Arr2 = new C5121Y0[i17];
                int[] iArr = new int[i17];
                int i18 = i16 + 1;
                AbstractC1145n.m2266Z(i18, i16, i8, c5121y0Arr, c5121y0Arr2);
                AbstractC1145n.m2269c0(0, i16, 6, (C5121Y0[]) c0698o0.f2459p, c5121y0Arr2);
                AbstractC1145n.m2265Y(i18, i16, i8, (int[]) c0698o0.f2458o, iArr);
                AbstractC1145n.m2268b0(0, i16, 6, (int[]) c0698o0.f2458o, iArr);
                c0698o0.f2459p = c5121y0Arr2;
                c0698o0.f2458o = iArr;
            } else {
                int i19 = i16 + 1;
                AbstractC1145n.m2266Z(i19, i16, i8, c5121y0Arr, c5121y0Arr);
                int[] iArr2 = (int[]) c0698o0.f2458o;
                AbstractC1145n.m2265Y(i19, i16, i8, iArr2, iArr2);
            }
            ((C5121Y0[]) c0698o0.f2459p)[i16] = new C5121Y0(interfaceC7341A);
            ((int[]) c0698o0.f2458o)[i16] = identityHashCode;
            c0698o0.f2457n++;
        }
    }

    /* renamed from: s */
    public static final void m12729s() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* renamed from: t */
    public static final AbstractC7343C m12730t(AbstractC7343C abstractC7343C, int i8, C7358k c7358k) {
        AbstractC7343C abstractC7343C2 = null;
        while (abstractC7343C != null) {
            int i9 = abstractC7343C.f30126a;
            if (i9 != 0 && i9 <= i8 && !c7358k.m12708j(i9) && (abstractC7343C2 == null || abstractC7343C2.f30126a < abstractC7343C.f30126a)) {
                abstractC7343C2 = abstractC7343C;
            }
            abstractC7343C = abstractC7343C.f30127b;
        }
        if (abstractC7343C2 != null) {
            return abstractC7343C2;
        }
        return null;
    }

    /* renamed from: u */
    public static final AbstractC7343C m12731u(AbstractC7343C abstractC7343C, InterfaceC7341A interfaceC7341A) {
        AbstractC7343C m12730t;
        AbstractC7354g m12721k = m12721k();
        InterfaceC5042c mo12681f = m12721k.mo12681f();
        if (mo12681f != null) {
            mo12681f.mo350c(interfaceC7341A);
        }
        AbstractC7343C m12730t2 = m12730t(abstractC7343C, m12721k.mo12679d(), m12721k.mo12680e());
        if (m12730t2 != null) {
            return m12730t2;
        }
        synchronized (f30185b) {
            AbstractC7354g m12721k2 = m12721k();
            AbstractC7343C mo8334a = interfaceC7341A.mo8334a();
            AbstractC5444k.m9026f(mo8334a, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            m12730t = m12730t(mo8334a, m12721k2.mo12679d(), m12721k2.mo12680e());
            if (m12730t == null) {
                m12729s();
                throw null;
            }
        }
        return m12730t;
    }

    /* renamed from: v */
    public static final void m12732v(int i8) {
        int i9;
        C0700p0 c0700p0 = f30188e;
        int i10 = ((int[]) c0700p0.f2466e)[i8];
        c0700p0.m1569b(i10, c0700p0.f2462a - 1);
        c0700p0.f2462a--;
        int[] iArr = (int[]) c0700p0.f2464c;
        int i11 = iArr[i10];
        int i12 = i10;
        while (i12 > 0) {
            int i13 = ((i12 + 1) >> 1) - 1;
            if (iArr[i13] <= i11) {
                break;
            }
            c0700p0.m1569b(i13, i12);
            i12 = i13;
        }
        int[] iArr2 = (int[]) c0700p0.f2464c;
        int i14 = c0700p0.f2462a >> 1;
        while (i10 < i14) {
            int i15 = (i10 + 1) << 1;
            int i16 = i15 - 1;
            if (i15 < c0700p0.f2462a && (i9 = iArr2[i15]) < iArr2[i16]) {
                if (i9 >= iArr2[i10]) {
                    break;
                }
                c0700p0.m1569b(i15, i10);
                i10 = i15;
            } else {
                if (iArr2[i16] >= iArr2[i10]) {
                    break;
                }
                c0700p0.m1569b(i16, i10);
                i10 = i16;
            }
        }
        ((int[]) c0700p0.f2466e)[i8] = c0700p0.f2463b;
        c0700p0.f2463b = i8;
    }

    /* renamed from: w */
    public static final Object m12733w(AbstractC7354g abstractC7354g, InterfaceC5042c interfaceC5042c) {
        Object mo350c = interfaceC5042c.mo350c(f30186c.m12707h(abstractC7354g.mo12679d()));
        synchronized (f30185b) {
            int i8 = f30187d;
            f30187d = i8 + 1;
            C7358k m12707h = f30186c.m12707h(abstractC7354g.mo12679d());
            f30186c = m12707h;
            f30192i.set(new C7349b(i8, m12707h));
            abstractC7354g.mo12678c();
            f30186c = f30186c.m12710l(i8);
        }
        return mo350c;
    }

    /* renamed from: x */
    public static final AbstractC7343C m12734x(AbstractC7343C abstractC7343C, InterfaceC7341A interfaceC7341A, AbstractC7354g abstractC7354g) {
        AbstractC7343C m12730t;
        if (abstractC7354g.mo12682g()) {
            abstractC7354g.mo12688n(interfaceC7341A);
        }
        int mo12679d = abstractC7354g.mo12679d();
        AbstractC7343C m12730t2 = m12730t(abstractC7343C, mo12679d, abstractC7354g.mo12680e());
        if (m12730t2 == null) {
            m12729s();
            throw null;
        }
        if (m12730t2.f30126a == abstractC7354g.mo12679d()) {
            return m12730t2;
        }
        synchronized (f30185b) {
            m12730t = m12730t(interfaceC7341A.mo8334a(), mo12679d, abstractC7354g.mo12680e());
            if (m12730t == null) {
                m12729s();
                throw null;
            }
            if (m12730t.f30126a != mo12679d) {
                AbstractC7343C m12723m = m12723m(m12730t, interfaceC7341A);
                m12723m.mo8330a(m12730t);
                m12723m.f30126a = abstractC7354g.mo12679d();
                m12730t = m12723m;
            }
        }
        if (m12730t2.f30126a != 1) {
            abstractC7354g.mo12688n(interfaceC7341A);
        }
        return m12730t;
    }
}
