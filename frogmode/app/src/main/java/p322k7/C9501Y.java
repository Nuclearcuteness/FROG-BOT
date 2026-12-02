package p322k7;

import java.util.Arrays;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.C7625A;
import p293h7.C7685i;
import p293h7.C7691l;
import p293h7.InterfaceC7692l0;
import p313j7.EnumC8943a;
import p331l7.AbstractC10070b;
import p331l7.AbstractC10071c;
import p331l7.AbstractC10072d;
import p331l7.InterfaceC10091w;
import p340m7.C10225w;

/* renamed from: k7.Y */
/* loaded from: classes.dex */
public class C9501Y extends AbstractC10070b implements InterfaceC9494Q, InterfaceC9517h, InterfaceC10091w {

    /* renamed from: q */
    public final int f40076q;

    /* renamed from: r */
    public final int f40077r;

    /* renamed from: s */
    public final EnumC8943a f40078s;

    /* renamed from: t */
    public Object[] f40079t;

    /* renamed from: u */
    public long f40080u;

    /* renamed from: v */
    public long f40081v;

    /* renamed from: w */
    public int f40082w;

    /* renamed from: x */
    public int f40083x;

    public C9501Y(int i8, int i9, EnumC8943a enumC8943a) {
        this.f40076q = i8;
        this.f40077r = i9;
        this.f40078s = enumC8943a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0031, B:18:0x007a, B:20:0x0082, B:29:0x0095, B:32:0x009c, B:33:0x00a0, B:35:0x00a1, B:41:0x004b), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v1, types: [l7.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [k7.Y] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [k7.i] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [l7.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [k7.a0] */
    /* JADX WARN: Type inference failed for: r9v8, types: [k7.a0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00af -> B:15:0x0034). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m15730k(C9501Y c9501y, InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        C9500X c9500x;
        EnumC2975a enumC2975a;
        int i8;
        ?? r52;
        InterfaceC9519i interfaceC9519i2;
        InterfaceC7692l0 interfaceC7692l0;
        InterfaceC7692l0 interfaceC7692l02;
        InterfaceC9519i interfaceC9519i3;
        Object m15744u;
        C9504a0 c9504a0;
        try {
            try {
                if (interfaceC2717d instanceof C9500X) {
                    c9500x = (C9500X) interfaceC2717d;
                    int i9 = c9500x.f40075v;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c9500x.f40075v = i9 - Integer.MIN_VALUE;
                        Object obj = c9500x.f40073t;
                        enumC2975a = EnumC2975a.f10724m;
                        i8 = c9500x.f40075v;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            interfaceC9519i2 = interfaceC9519i;
                            interfaceC9519i = (C9504a0) c9501y.m16022c();
                        } else {
                            if (i8 != 1) {
                                if (i8 == 2) {
                                    interfaceC7692l02 = c9500x.f40072s;
                                    C9504a0 c9504a02 = c9500x.f40071r;
                                    interfaceC9519i3 = c9500x.f40070q;
                                    C9501Y c9501y2 = c9500x.f40069p;
                                    AbstractC4759u.m7881Y(obj);
                                    r52 = c9501y2;
                                    interfaceC9519i = c9504a02;
                                    do {
                                        m15744u = r52.m15744u(interfaceC9519i);
                                        if (m15744u == AbstractC9502Z.f40084a) {
                                        }
                                    } while (r52.m15733h(interfaceC9519i, c9500x) != enumC2975a);
                                    return;
                                }
                                if (i8 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC7692l02 = c9500x.f40072s;
                                C9504a0 c9504a03 = c9500x.f40071r;
                                interfaceC9519i3 = c9500x.f40070q;
                                C9501Y c9501y3 = c9500x.f40069p;
                                AbstractC4759u.m7881Y(obj);
                                C9501Y c9501y4 = c9501y3;
                                C9504a0 c9504a04 = c9504a03;
                                interfaceC9519i2 = interfaceC9519i3;
                                interfaceC7692l0 = interfaceC7692l02;
                                c9501y = c9501y4;
                                c9504a0 = c9504a04;
                                r52 = c9501y;
                                interfaceC7692l02 = interfaceC7692l0;
                                interfaceC9519i3 = interfaceC9519i2;
                                interfaceC9519i = c9504a0;
                                do {
                                    m15744u = r52.m15744u(interfaceC9519i);
                                    if (m15744u == AbstractC9502Z.f40084a) {
                                        if (interfaceC7692l02 != null && !interfaceC7692l02.mo13202b()) {
                                            throw interfaceC7692l02.mo13200B();
                                        }
                                        c9500x.f40069p = r52;
                                        c9500x.f40070q = interfaceC9519i3;
                                        c9500x.f40071r = interfaceC9519i;
                                        c9500x.f40072s = interfaceC7692l02;
                                        c9500x.f40075v = 3;
                                        c9501y4 = r52;
                                        c9504a04 = interfaceC9519i;
                                        if (interfaceC9519i3.mo2j(m15744u, c9500x) == enumC2975a) {
                                            return;
                                        }
                                        interfaceC9519i2 = interfaceC9519i3;
                                        interfaceC7692l0 = interfaceC7692l02;
                                        c9501y = c9501y4;
                                        c9504a0 = c9504a04;
                                        r52 = c9501y;
                                        interfaceC7692l02 = interfaceC7692l0;
                                        interfaceC9519i3 = interfaceC9519i2;
                                        interfaceC9519i = c9504a0;
                                        m15744u = r52.m15744u(interfaceC9519i);
                                        if (m15744u == AbstractC9502Z.f40084a) {
                                            c9500x.f40069p = r52;
                                            c9500x.f40070q = interfaceC9519i3;
                                            c9500x.f40071r = interfaceC9519i;
                                            c9500x.f40072s = interfaceC7692l02;
                                            c9500x.f40075v = 2;
                                        }
                                    }
                                } while (r52.m15733h(interfaceC9519i, c9500x) != enumC2975a);
                                return;
                            }
                            interfaceC9519i = c9500x.f40071r;
                            InterfaceC9519i interfaceC9519i4 = c9500x.f40070q;
                            C9501Y c9501y5 = c9500x.f40069p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                interfaceC9519i2 = interfaceC9519i4;
                                c9501y = c9501y5;
                                interfaceC9519i = interfaceC9519i;
                            } catch (Throwable th) {
                                th = th;
                                r52 = c9501y5;
                                r52.m16023f(interfaceC9519i);
                                throw th;
                            }
                        }
                        InterfaceC2723j interfaceC2723j = c9500x.f11112n;
                        AbstractC5444k.m9025e(interfaceC2723j);
                        interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n);
                        c9504a0 = interfaceC9519i;
                        r52 = c9501y;
                        interfaceC7692l02 = interfaceC7692l0;
                        interfaceC9519i3 = interfaceC9519i2;
                        interfaceC9519i = c9504a0;
                        do {
                            m15744u = r52.m15744u(interfaceC9519i);
                            if (m15744u == AbstractC9502Z.f40084a) {
                            }
                        } while (r52.m15733h(interfaceC9519i, c9500x) != enumC2975a);
                        return;
                    }
                }
                InterfaceC2723j interfaceC2723j2 = c9500x.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j2);
                interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j2.mo3363z(C7625A.f31439n);
                c9504a0 = interfaceC9519i;
                r52 = c9501y;
                interfaceC7692l02 = interfaceC7692l0;
                interfaceC9519i3 = interfaceC9519i2;
                interfaceC9519i = c9504a0;
                do {
                    m15744u = r52.m15744u(interfaceC9519i);
                    if (m15744u == AbstractC9502Z.f40084a) {
                    }
                } while (r52.m15733h(interfaceC9519i, c9500x) != enumC2975a);
                return;
            } catch (Throwable th2) {
                r52 = c9501y;
                th = th2;
                r52.m16023f(interfaceC9519i);
                throw th;
            }
            if (i8 != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        c9500x = new C9500X(c9501y, interfaceC2717d);
        Object obj2 = c9500x.f40073t;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c9500x.f40075v;
    }

    @Override // p331l7.InterfaceC10091w
    /* renamed from: a */
    public final InterfaceC9517h mo15729a(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return AbstractC9502Z.m15761o(this, interfaceC2723j, i8, enumC8943a);
    }

    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        m15730k(this, interfaceC9519i, interfaceC2717d);
        return EnumC2975a.f10724m;
    }

    @Override // p331l7.AbstractC10070b
    /* renamed from: d */
    public final AbstractC10072d mo15731d() {
        C9504a0 c9504a0 = new C9504a0();
        c9504a0.f40091a = -1L;
        return c9504a0;
    }

    @Override // p331l7.AbstractC10070b
    /* renamed from: e */
    public final AbstractC10072d[] mo15732e() {
        return new C9504a0[2];
    }

    /* renamed from: h */
    public final Object m15733h(C9504a0 c9504a0, C9500X c9500x) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c9500x));
        c7691l.m13310u();
        synchronized (this) {
            if (m15743t(c9504a0) < 0) {
                c9504a0.f40092b = c7691l;
            } else {
                c7691l.mo623k(C0900B.f3255a);
            }
        }
        Object m13309t = c7691l.m13309t();
        return m13309t == EnumC2975a.f10724m ? m13309t : C0900B.f3255a;
    }

    /* renamed from: i */
    public final void m15734i() {
        if (this.f40077r != 0 || this.f40083x > 1) {
            Object[] objArr = this.f40079t;
            AbstractC5444k.m9025e(objArr);
            while (this.f40083x > 0) {
                long m15738o = m15738o();
                int i8 = this.f40082w;
                int i9 = this.f40083x;
                if (objArr[(objArr.length - 1) & ((int) ((m15738o + (i8 + i9)) - 1))] != AbstractC9502Z.f40084a) {
                    return;
                }
                this.f40083x = i9 - 1;
                AbstractC9502Z.m15750d(objArr, m15738o() + this.f40082w + this.f40083x, null);
            }
        }
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        Throwable th;
        InterfaceC2717d[] m15737n;
        C9499W c9499w;
        if (m15741r(obj)) {
            return C0900B.f3255a;
        }
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        InterfaceC2717d[] interfaceC2717dArr = AbstractC10071c.f43195a;
        synchronized (this) {
            try {
                if (m15742s(obj)) {
                    try {
                        c7691l.mo623k(C0900B.f3255a);
                        m15737n = m15737n(interfaceC2717dArr);
                        c9499w = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        C9499W c9499w2 = new C9499W(this, m15738o() + this.f40082w + this.f40083x, obj, c7691l);
                        m15736m(c9499w2);
                        this.f40083x++;
                        if (this.f40077r == 0) {
                            interfaceC2717dArr = m15737n(interfaceC2717dArr);
                        }
                        m15737n = interfaceC2717dArr;
                        c9499w = c9499w2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (c9499w != null) {
                    c7691l.m13313y(new C7685i(1, c9499w));
                }
                for (InterfaceC2717d interfaceC2717d2 : m15737n) {
                    if (interfaceC2717d2 != null) {
                        interfaceC2717d2.mo623k(C0900B.f3255a);
                    }
                }
                Object m13309t = c7691l.m13309t();
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                if (m13309t != enumC2975a) {
                    m13309t = C0900B.f3255a;
                }
                return m13309t == enumC2975a ? m13309t : C0900B.f3255a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* renamed from: l */
    public final void m15735l() {
        AbstractC10072d[] abstractC10072dArr;
        Object[] objArr = this.f40079t;
        AbstractC5444k.m9025e(objArr);
        AbstractC9502Z.m15750d(objArr, m15738o(), null);
        this.f40082w--;
        long m15738o = m15738o() + 1;
        if (this.f40080u < m15738o) {
            this.f40080u = m15738o;
        }
        if (this.f40081v < m15738o) {
            if (this.f43192n != 0 && (abstractC10072dArr = this.f43191m) != null) {
                for (AbstractC10072d abstractC10072d : abstractC10072dArr) {
                    if (abstractC10072d != null) {
                        C9504a0 c9504a0 = (C9504a0) abstractC10072d;
                        long j8 = c9504a0.f40091a;
                        if (j8 >= 0 && j8 < m15738o) {
                            c9504a0.f40091a = m15738o;
                        }
                    }
                }
            }
            this.f40081v = m15738o;
        }
    }

    /* renamed from: m */
    public final void m15736m(Object obj) {
        int i8 = this.f40082w + this.f40083x;
        Object[] objArr = this.f40079t;
        if (objArr == null) {
            objArr = m15739p(null, 0, 2);
        } else if (i8 >= objArr.length) {
            objArr = m15739p(objArr, i8, objArr.length * 2);
        }
        AbstractC9502Z.m15750d(objArr, m15738o() + i8, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: n */
    public final InterfaceC2717d[] m15737n(InterfaceC2717d[] interfaceC2717dArr) {
        AbstractC10072d[] abstractC10072dArr;
        C9504a0 c9504a0;
        C7691l c7691l;
        int length = interfaceC2717dArr.length;
        if (this.f43192n != 0 && (abstractC10072dArr = this.f43191m) != null) {
            int length2 = abstractC10072dArr.length;
            int i8 = 0;
            interfaceC2717dArr = interfaceC2717dArr;
            while (i8 < length2) {
                AbstractC10072d abstractC10072d = abstractC10072dArr[i8];
                if (abstractC10072d != null && (c7691l = (c9504a0 = (C9504a0) abstractC10072d).f40092b) != null && m15743t(c9504a0) >= 0) {
                    int length3 = interfaceC2717dArr.length;
                    interfaceC2717dArr = interfaceC2717dArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(interfaceC2717dArr, Math.max(2, interfaceC2717dArr.length * 2));
                        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                        interfaceC2717dArr = copyOf;
                    }
                    interfaceC2717dArr[length] = c7691l;
                    c9504a0.f40092b = null;
                    length++;
                }
                i8++;
                interfaceC2717dArr = interfaceC2717dArr;
            }
        }
        return interfaceC2717dArr;
    }

    /* renamed from: o */
    public final long m15738o() {
        return Math.min(this.f40081v, this.f40080u);
    }

    /* renamed from: p */
    public final Object[] m15739p(Object[] objArr, int i8, int i9) {
        if (i9 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i9];
        this.f40079t = objArr2;
        if (objArr != null) {
            long m15738o = m15738o();
            for (int i10 = 0; i10 < i8; i10++) {
                long j8 = i10 + m15738o;
                AbstractC9502Z.m15750d(objArr2, j8, objArr[((int) j8) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* renamed from: q */
    public final void m15740q() {
        synchronized (this) {
            try {
                try {
                    m15745v(m15738o() + this.f40082w, this.f40081v, m15738o() + this.f40082w, m15738o() + this.f40082w + this.f40083x);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: r */
    public final boolean m15741r(Object obj) {
        int i8;
        boolean z8;
        InterfaceC2717d[] interfaceC2717dArr = AbstractC10071c.f43195a;
        synchronized (this) {
            if (m15742s(obj)) {
                interfaceC2717dArr = m15737n(interfaceC2717dArr);
                z8 = true;
            } else {
                z8 = false;
            }
        }
        for (InterfaceC2717d interfaceC2717d : interfaceC2717dArr) {
            if (interfaceC2717d != null) {
                interfaceC2717d.mo623k(C0900B.f3255a);
            }
        }
        return z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r1 != 2) goto L22;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m15742s(Object obj) {
        int i8 = this.f43192n;
        int i9 = this.f40076q;
        if (i8 != 0) {
            int i10 = this.f40082w;
            int i11 = this.f40077r;
            if (i10 >= i11 && this.f40081v <= this.f40080u) {
                int ordinal = this.f40078s.ordinal();
                if (ordinal == 0) {
                    return false;
                }
            }
            m15736m(obj);
            int i12 = this.f40082w + 1;
            this.f40082w = i12;
            if (i12 > i11) {
                m15735l();
            }
            long m15738o = m15738o() + this.f40082w;
            long j8 = this.f40080u;
            if (((int) (m15738o - j8)) > i9) {
                m15745v(1 + j8, this.f40081v, m15738o() + this.f40082w, m15738o() + this.f40082w + this.f40083x);
            }
        } else if (i9 != 0) {
            m15736m(obj);
            int i13 = this.f40082w + 1;
            this.f40082w = i13;
            if (i13 > i9) {
                m15735l();
            }
            this.f40081v = m15738o() + this.f40082w;
            return true;
        }
        return true;
    }

    /* renamed from: t */
    public final long m15743t(C9504a0 c9504a0) {
        long j8 = c9504a0.f40091a;
        if (j8 < m15738o() + this.f40082w) {
            return j8;
        }
        if (this.f40077r <= 0 && j8 <= m15738o() && this.f40083x != 0) {
            return j8;
        }
        return -1L;
    }

    /* renamed from: u */
    public final Object m15744u(C9504a0 c9504a0) {
        Object obj;
        InterfaceC2717d[] interfaceC2717dArr = AbstractC10071c.f43195a;
        synchronized (this) {
            try {
                long m15743t = m15743t(c9504a0);
                if (m15743t < 0) {
                    obj = AbstractC9502Z.f40084a;
                } else {
                    long j8 = c9504a0.f40091a;
                    Object[] objArr = this.f40079t;
                    AbstractC5444k.m9025e(objArr);
                    Object obj2 = objArr[((int) m15743t) & (objArr.length - 1)];
                    if (obj2 instanceof C9499W) {
                        obj2 = ((C9499W) obj2).f40067o;
                    }
                    c9504a0.f40091a = m15743t + 1;
                    Object obj3 = obj2;
                    interfaceC2717dArr = m15746w(j8);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC2717d interfaceC2717d : interfaceC2717dArr) {
            if (interfaceC2717d != null) {
                interfaceC2717d.mo623k(C0900B.f3255a);
            }
        }
        return obj;
    }

    /* renamed from: v */
    public final void m15745v(long j8, long j9, long j10, long j11) {
        long min = Math.min(j9, j8);
        for (long m15738o = m15738o(); m15738o < min; m15738o++) {
            Object[] objArr = this.f40079t;
            AbstractC5444k.m9025e(objArr);
            AbstractC9502Z.m15750d(objArr, m15738o, null);
        }
        this.f40080u = j8;
        this.f40081v = j9;
        this.f40082w = (int) (j10 - min);
        this.f40083x = (int) (j11 - j10);
    }

    /* renamed from: w */
    public final InterfaceC2717d[] m15746w(long j8) {
        long j9;
        long j10;
        long j11;
        InterfaceC2717d[] interfaceC2717dArr;
        InterfaceC2717d[] interfaceC2717dArr2;
        AbstractC10072d[] abstractC10072dArr;
        long j12 = this.f40081v;
        InterfaceC2717d[] interfaceC2717dArr3 = AbstractC10071c.f43195a;
        if (j8 <= j12) {
            long m15738o = m15738o();
            long j13 = this.f40082w + m15738o;
            int i8 = this.f40077r;
            if (i8 == 0 && this.f40083x > 0) {
                j13++;
            }
            int i9 = 0;
            if (this.f43192n != 0 && (abstractC10072dArr = this.f43191m) != null) {
                for (AbstractC10072d abstractC10072d : abstractC10072dArr) {
                    if (abstractC10072d != null) {
                        long j14 = ((C9504a0) abstractC10072d).f40091a;
                        if (j14 >= 0 && j14 < j13) {
                            j13 = j14;
                        }
                    }
                }
            }
            if (j13 > this.f40081v) {
                long m15738o2 = m15738o() + this.f40082w;
                int min = this.f43192n > 0 ? Math.min(this.f40083x, i8 - ((int) (m15738o2 - j13))) : this.f40083x;
                long j15 = this.f40083x + m15738o2;
                C10225w c10225w = AbstractC9502Z.f40084a;
                if (min > 0) {
                    InterfaceC2717d[] interfaceC2717dArr4 = new InterfaceC2717d[min];
                    j11 = 1;
                    Object[] objArr = this.f40079t;
                    AbstractC5444k.m9025e(objArr);
                    j9 = m15738o;
                    long j16 = m15738o2;
                    while (true) {
                        if (m15738o2 >= j15) {
                            interfaceC2717dArr2 = interfaceC2717dArr4;
                            j10 = j13;
                            break;
                        }
                        interfaceC2717dArr2 = interfaceC2717dArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) m15738o2)];
                        if (obj != c10225w) {
                            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            C9499W c9499w = (C9499W) obj;
                            int i10 = i9 + 1;
                            j10 = j13;
                            interfaceC2717dArr2[i9] = c9499w.f40068p;
                            AbstractC9502Z.m15750d(objArr, m15738o2, c10225w);
                            AbstractC9502Z.m15750d(objArr, j16, c9499w.f40067o);
                            j16++;
                            if (i10 >= min) {
                                break;
                            }
                            i9 = i10;
                        } else {
                            j10 = j13;
                        }
                        m15738o2++;
                        interfaceC2717dArr4 = interfaceC2717dArr2;
                        j13 = j10;
                    }
                    m15738o2 = j16;
                    interfaceC2717dArr = interfaceC2717dArr2;
                } else {
                    j9 = m15738o;
                    j10 = j13;
                    j11 = 1;
                    interfaceC2717dArr = interfaceC2717dArr3;
                }
                int i11 = (int) (m15738o2 - j9);
                long j17 = this.f43192n == 0 ? m15738o2 : j10;
                long max = Math.max(this.f40080u, m15738o2 - Math.min(this.f40076q, i11));
                if (i8 == 0 && max < j15) {
                    Object[] objArr2 = this.f40079t;
                    AbstractC5444k.m9025e(objArr2);
                    if (AbstractC5444k.m9023c(objArr2[((int) max) & (objArr2.length - 1)], c10225w)) {
                        m15738o2 += j11;
                        max += j11;
                    }
                }
                m15745v(max, j17, m15738o2, j15);
                m15734i();
                return interfaceC2717dArr.length == 0 ? interfaceC2717dArr : m15737n(interfaceC2717dArr);
            }
        }
        return interfaceC2717dArr3;
    }
}
