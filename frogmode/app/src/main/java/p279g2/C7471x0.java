package p279g2;

import p003A2.InterfaceC0088p0;
import p020C2.C0448h;
import p029D2.C0559E;
import p029D2.InterfaceC0583x;
import p055G2.C1235t;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p387s2.C10875c;

/* renamed from: g2.x0 */
/* loaded from: classes3.dex */
public final class C7471x0 {

    /* renamed from: a */
    public final InterfaceC7461s0 f30771a;

    /* renamed from: b */
    public final int f30772b;

    /* renamed from: c */
    public final InterfaceC7461s0 f30773c;

    /* renamed from: d */
    public int f30774d = 0;

    /* renamed from: e */
    public boolean f30775e = false;

    /* renamed from: f */
    public boolean f30776f = false;

    public C7471x0(InterfaceC7461s0 interfaceC7461s0, InterfaceC7461s0 interfaceC7461s02, int i8) {
        this.f30771a = interfaceC7461s0;
        this.f30772b = i8;
        this.f30773c = interfaceC7461s02;
    }

    /* renamed from: g */
    public static boolean m12974g(InterfaceC7461s0 interfaceC7461s0) {
        return interfaceC7461s0.mo5917d() != 0;
    }

    /* renamed from: k */
    public static void m12975k(InterfaceC7461s0 interfaceC7461s0, long j8) {
        interfaceC7461s0.mo5924v();
        if (interfaceC7461s0 instanceof C0448h) {
            C0448h c0448h = (C0448h) interfaceC7461s0;
            AbstractC3489c.m6426F(c0448h.f30594z);
            c0448h.f1573W = j8;
        }
    }

    /* renamed from: a */
    public final void m12976a(InterfaceC7461s0 interfaceC7461s0, C1235t c1235t) {
        AbstractC3489c.m6426F(this.f30771a == interfaceC7461s0 || this.f30773c == interfaceC7461s0);
        if (m12974g(interfaceC7461s0)) {
            if (interfaceC7461s0 == ((InterfaceC7461s0) c1235t.f4283q)) {
                c1235t.f4284r = null;
                c1235t.f4283q = null;
                c1235t.f4279m = true;
            }
            if (interfaceC7461s0.mo5917d() == 2) {
                interfaceC7461s0.stop();
            }
            interfaceC7461s0.mo5915b();
        }
    }

    /* renamed from: b */
    public final int m12977b() {
        boolean m12974g = m12974g(this.f30771a);
        InterfaceC7461s0 interfaceC7461s0 = this.f30773c;
        return (m12974g ? 1 : 0) + ((interfaceC7461s0 == null || !m12974g(interfaceC7461s0)) ? 0 : 1);
    }

    /* renamed from: c */
    public final InterfaceC7461s0 m12978c(C7417T c7417t) {
        if (c7417t != null) {
            InterfaceC0088p0[] interfaceC0088p0Arr = c7417t.f30490c;
            int i8 = this.f30772b;
            if (interfaceC0088p0Arr[i8] != null) {
                InterfaceC7461s0 interfaceC7461s0 = this.f30771a;
                if (interfaceC7461s0.mo5923t() == interfaceC0088p0Arr[i8]) {
                    return interfaceC7461s0;
                }
                InterfaceC7461s0 interfaceC7461s02 = this.f30773c;
                if (interfaceC7461s02 != null && interfaceC7461s02.mo5923t() == interfaceC0088p0Arr[i8]) {
                    return interfaceC7461s02;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r9.mo5926x() >= r1.m12895e()) goto L32;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m12979d(C7417T c7417t, InterfaceC7461s0 interfaceC7461s0) {
        if (interfaceC7461s0 != null) {
            InterfaceC0088p0[] interfaceC0088p0Arr = c7417t.f30490c;
            int i8 = this.f30772b;
            InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr[i8];
            if (interfaceC7461s0.mo5923t() != null) {
                if (interfaceC7461s0.mo5923t() == interfaceC0088p0) {
                    if (interfaceC0088p0 != null && !interfaceC7461s0.mo5920n()) {
                        C7417T c7417t2 = c7417t.f30500m;
                        if (c7417t.f30494g.f30510g) {
                            if (c7417t2 != null) {
                                if (c7417t2.f30492e) {
                                    if (!(interfaceC7461s0 instanceof C0448h)) {
                                        if (!(interfaceC7461s0 instanceof C10875c)) {
                                        }
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                }
                C7417T c7417t3 = c7417t.f30500m;
                if (c7417t3 == null || c7417t3.f30490c[i8] != interfaceC7461s0.mo5923t()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m12980e() {
        int i8 = this.f30774d;
        return i8 == 2 || i8 == 4 || i8 == 3;
    }

    /* renamed from: f */
    public final boolean m12981f() {
        int i8 = this.f30774d;
        if (i8 == 0 || i8 == 2 || i8 == 4) {
            return m12974g(this.f30771a);
        }
        InterfaceC7461s0 interfaceC7461s0 = this.f30773c;
        interfaceC7461s0.getClass();
        return interfaceC7461s0.mo5917d() != 0;
    }

    /* renamed from: h */
    public final void m12982h(boolean z8) {
        if (z8) {
            if (this.f30775e) {
                this.f30771a.mo5916c();
                this.f30775e = false;
                return;
            }
            return;
        }
        if (this.f30776f) {
            InterfaceC7461s0 interfaceC7461s0 = this.f30773c;
            interfaceC7461s0.getClass();
            interfaceC7461s0.mo5916c();
            this.f30776f = false;
        }
    }

    /* renamed from: i */
    public final int m12983i(InterfaceC7461s0 interfaceC7461s0, C7417T c7417t, C0559E c0559e, C1235t c1235t) {
        InterfaceC7461s0 interfaceC7461s02;
        int i8;
        if (interfaceC7461s0 == null || interfaceC7461s0.mo5917d() == 0 || (interfaceC7461s0 == (interfaceC7461s02 = this.f30771a) && ((i8 = this.f30774d) == 2 || i8 == 4))) {
            return 1;
        }
        if (interfaceC7461s0 == this.f30773c && this.f30774d == 3) {
            return 1;
        }
        InterfaceC0088p0 mo5923t = interfaceC7461s0.mo5923t();
        InterfaceC0088p0[] interfaceC0088p0Arr = c7417t.f30490c;
        int i9 = this.f30772b;
        boolean z8 = mo5923t != interfaceC0088p0Arr[i9];
        boolean m1382b = c0559e.m1382b(i9);
        if (!m1382b || z8) {
            if (!interfaceC7461s0.mo5910A()) {
                InterfaceC0583x interfaceC0583x = c0559e.f1947c[i9];
                int length = interfaceC0583x != null ? interfaceC0583x.length() : 0;
                C4711s[] c4711sArr = new C4711s[length];
                for (int i10 = 0; i10 < length; i10++) {
                    interfaceC0583x.getClass();
                    c4711sArr[i10] = interfaceC0583x.mo138e(i10);
                }
                InterfaceC0088p0 interfaceC0088p0 = c7417t.f30490c[i9];
                interfaceC0088p0.getClass();
                interfaceC7461s0.mo5919m(c4711sArr, interfaceC0088p0, c7417t.m12895e(), c7417t.f30503p, c7417t.f30494g.f30504a);
                return 3;
            }
            if (!interfaceC7461s0.mo1095f()) {
                return 0;
            }
            m12976a(interfaceC7461s0, c1235t);
            if (!m1382b || m12980e()) {
                m12982h(interfaceC7461s0 == interfaceC7461s02);
                return 1;
            }
        }
        return 1;
    }

    /* renamed from: j */
    public final void m12984j() {
        if (!m12974g(this.f30771a)) {
            m12982h(true);
        }
        InterfaceC7461s0 interfaceC7461s0 = this.f30773c;
        if (interfaceC7461s0 == null || interfaceC7461s0.mo5917d() != 0) {
            return;
        }
        m12982h(false);
    }

    /* renamed from: l */
    public final void m12985l() {
        InterfaceC7461s0 interfaceC7461s0 = this.f30771a;
        if (interfaceC7461s0.mo5917d() == 1 && this.f30774d != 4) {
            interfaceC7461s0.start();
            return;
        }
        InterfaceC7461s0 interfaceC7461s02 = this.f30773c;
        if (interfaceC7461s02 == null || interfaceC7461s02.mo5917d() != 1 || this.f30774d == 3) {
            return;
        }
        interfaceC7461s02.start();
    }
}
