package p310j4;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import p008B.AbstractC0203L;
import p025C7.C0471c;
import p025C7.C0477i;
import p091K4.C2679x7;
import p136P7.AbstractC3580b;
import p136P7.AbstractC3603y;
import p136P7.C3565A;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.C3577M;
import p136P7.C3582d;
import p136P7.C3601w;
import p136P7.InterfaceC3573I;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p357o7.ExecutorC10362d;
import p412v4.AbstractC11539e;

/* renamed from: j4.f */
/* loaded from: classes.dex */
public final class C8936f implements Closeable, Flushable, AutoCloseable {

    /* renamed from: C */
    public static final C7047n f37444C = new C7047n("[a-z0-9_-]{1,120}");

    /* renamed from: A */
    public boolean f37445A;

    /* renamed from: B */
    public final C8934d f37446B;

    /* renamed from: m */
    public final C3565A f37447m;

    /* renamed from: n */
    public final long f37448n;

    /* renamed from: o */
    public final C3565A f37449o;

    /* renamed from: p */
    public final C3565A f37450p;

    /* renamed from: q */
    public final C3565A f37451q;

    /* renamed from: r */
    public final LinkedHashMap f37452r;

    /* renamed from: s */
    public final C10207e f37453s;

    /* renamed from: t */
    public long f37454t;

    /* renamed from: u */
    public int f37455u;

    /* renamed from: v */
    public C3567C f37456v;

    /* renamed from: w */
    public boolean f37457w;

    /* renamed from: x */
    public boolean f37458x;

    /* renamed from: y */
    public boolean f37459y;

    /* renamed from: z */
    public boolean f37460z;

    public C8936f(long j8, C3601w c3601w, C3565A c3565a, ExecutorC10362d executorC10362d) {
        this.f37447m = c3565a;
        this.f37448n = j8;
        if (j8 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f37449o = c3565a.m6552d("journal");
        this.f37450p = c3565a.m6552d("journal.tmp");
        this.f37451q = c3565a.m6552d("journal.bkp");
        this.f37452r = new LinkedHashMap(0, 0.75f, true);
        this.f37453s = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), executorC10362d.mo13353T(1)));
        this.f37446B = new C8934d(c3601w);
    }

    /* renamed from: B */
    public static void m14893B(String str) {
        if (!f37444C.m12325e(str)) {
            throw new IllegalArgumentException(AbstractC0203L.m508i('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0117, code lost:
    
        if ((r9.f37455u >= 2000) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0110 A[Catch: all -> 0x0035, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:16:0x0030, B:26:0x003e, B:28:0x0056, B:29:0x0073, B:31:0x0081, B:33:0x0088, B:36:0x005c, B:38:0x006c, B:40:0x00a8, B:42:0x00af, B:45:0x00b4, B:47:0x00c5, B:50:0x00ca, B:51:0x0105, B:53:0x0110, B:59:0x0119, B:60:0x00e2, B:62:0x00f7, B:64:0x0102, B:67:0x0098, B:69:0x011e, B:70:0x0125), top: B:2:0x0001 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m14894b(C8936f c8936f, C0471c c0471c, boolean z8) {
        synchronized (c8936f) {
            C8932b c8932b = (C8932b) c0471c.f1651c;
            if (!AbstractC5444k.m9023c(c8932b.f37436g, c0471c)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z8 || c8932b.f37435f) {
                for (int i8 = 0; i8 < 2; i8++) {
                    c8936f.f37446B.m6680b((C3565A) c8932b.f37433d.get(i8));
                }
            } else {
                for (int i9 = 0; i9 < 2; i9++) {
                    if (((boolean[]) c0471c.f1649a)[i9] && !c8936f.f37446B.m6681c((C3565A) c8932b.f37433d.get(i9))) {
                        c0471c.m1181c(false);
                        return;
                    }
                }
                for (int i10 = 0; i10 < 2; i10++) {
                    C3565A c3565a = (C3565A) c8932b.f37433d.get(i10);
                    C3565A c3565a2 = (C3565A) c8932b.f37432c.get(i10);
                    if (c8936f.f37446B.m6681c(c3565a)) {
                        c8936f.f37446B.m14892j(c3565a, c3565a2);
                    } else {
                        C8934d c8934d = c8936f.f37446B;
                        C3565A c3565a3 = (C3565A) c8932b.f37432c.get(i10);
                        if (!c8934d.m6681c(c3565a3)) {
                            AbstractC11539e.m18813a(c8934d.mo6620h(c3565a3));
                        }
                    }
                    long j8 = c8932b.f37431b[i10];
                    Long l8 = c8936f.f37446B.m6682e(c3565a2).f13002d;
                    long longValue = l8 != null ? l8.longValue() : 0L;
                    c8932b.f37431b[i10] = longValue;
                    c8936f.f37454t = (c8936f.f37454t - j8) + longValue;
                }
            }
            c8932b.f37436g = null;
            if (c8932b.f37435f) {
                c8936f.m14905z(c8932b);
                return;
            }
            c8936f.f37455u++;
            C3567C c3567c = c8936f.f37456v;
            AbstractC5444k.m9025e(c3567c);
            if (!z8 && !c8932b.f37434e) {
                c8936f.f37452r.remove(c8932b.f37430a);
                c3567c.mo6556K("REMOVE");
                c3567c.mo6560s(32);
                c3567c.mo6556K(c8932b.f37430a);
                c3567c.mo6560s(10);
                c3567c.flush();
                if (c8936f.f37454t <= c8936f.f37448n) {
                }
                c8936f.m14900l();
            }
            c8932b.f37434e = true;
            c3567c.mo6556K("CLEAN");
            c3567c.mo6560s(32);
            c3567c.mo6556K(c8932b.f37430a);
            for (long j9 : c8932b.f37431b) {
                c3567c.mo6560s(32);
                c3567c.mo6557L(j9);
            }
            c3567c.mo6560s(10);
            c3567c.flush();
            if (c8936f.f37454t <= c8936f.f37448n) {
            }
            c8936f.m14900l();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        m14905z(r1);
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14895A() {
        while (this.f37454t > this.f37448n) {
            for (C8932b c8932b : this.f37452r.values()) {
                if (!c8932b.f37435f) {
                    break;
                }
            }
            return;
        }
        this.f37460z = false;
    }

    /* renamed from: E */
    public final synchronized void m14896E() {
        Throwable th;
        try {
            C3567C c3567c = this.f37456v;
            if (c3567c != null) {
                c3567c.close();
            }
            C3567C m6624b = AbstractC3580b.m6624b(this.f37446B.mo6620h(this.f37450p));
            try {
                m6624b.mo6556K("libcore.io.DiskLruCache");
                m6624b.mo6560s(10);
                m6624b.mo6556K("1");
                m6624b.mo6560s(10);
                m6624b.mo6557L(1);
                m6624b.mo6560s(10);
                m6624b.mo6557L(2);
                m6624b.mo6560s(10);
                m6624b.mo6560s(10);
                for (C8932b c8932b : this.f37452r.values()) {
                    if (c8932b.f37436g != null) {
                        m6624b.mo6556K("DIRTY");
                        m6624b.mo6560s(32);
                        m6624b.mo6556K(c8932b.f37430a);
                        m6624b.mo6560s(10);
                    } else {
                        m6624b.mo6556K("CLEAN");
                        m6624b.mo6560s(32);
                        m6624b.mo6556K(c8932b.f37430a);
                        for (long j8 : c8932b.f37431b) {
                            m6624b.mo6560s(32);
                            m6624b.mo6557L(j8);
                        }
                        m6624b.mo6560s(10);
                    }
                }
                try {
                    m6624b.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    m6624b.close();
                } catch (Throwable th4) {
                    AbstractC7972S3.m13597l(th3, th4);
                }
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            if (this.f37446B.m6681c(this.f37449o)) {
                this.f37446B.m14892j(this.f37449o, this.f37451q);
                this.f37446B.m14892j(this.f37450p, this.f37449o);
                this.f37446B.m6680b(this.f37451q);
            } else {
                this.f37446B.m14892j(this.f37450p, this.f37449o);
            }
            this.f37456v = m14901m();
            this.f37455u = 0;
            this.f37457w = false;
            this.f37445A = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* renamed from: c */
    public final synchronized C0471c m14897c(String str) {
        try {
            if (this.f37459y) {
                throw new IllegalStateException("cache is closed");
            }
            m14893B(str);
            m14899i();
            C8932b c8932b = (C8932b) this.f37452r.get(str);
            if ((c8932b != null ? c8932b.f37436g : null) != null) {
                return null;
            }
            if (c8932b != null && c8932b.f37437h != 0) {
                return null;
            }
            if (!this.f37460z && !this.f37445A) {
                C3567C c3567c = this.f37456v;
                AbstractC5444k.m9025e(c3567c);
                c3567c.mo6556K("DIRTY");
                c3567c.mo6560s(32);
                c3567c.mo6556K(str);
                c3567c.mo6560s(10);
                c3567c.flush();
                if (this.f37457w) {
                    return null;
                }
                if (c8932b == null) {
                    c8932b = new C8932b(this, str);
                    this.f37452r.put(str, c8932b);
                }
                C0471c c0471c = new C0471c(this, c8932b);
                c8932b.f37436g = c0471c;
                return c0471c;
            }
            m14900l();
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f37458x && !this.f37459y) {
                for (C8932b c8932b : (C8932b[]) this.f37452r.values().toArray(new C8932b[0])) {
                    C0471c c0471c = c8932b.f37436g;
                    if (c0471c != null) {
                        C8932b c8932b2 = (C8932b) c0471c.f1651c;
                        if (AbstractC5444k.m9023c(c8932b2.f37436g, c0471c)) {
                            c8932b2.f37435f = true;
                        }
                    }
                }
                m14895A();
                AbstractC7635F.m13228i(this.f37453s, null);
                C3567C c3567c = this.f37456v;
                AbstractC5444k.m9025e(c3567c);
                c3567c.close();
                this.f37456v = null;
                this.f37459y = true;
                return;
            }
            this.f37459y = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: e */
    public final synchronized C8933c m14898e(String str) {
        C8933c m14891a;
        if (this.f37459y) {
            throw new IllegalStateException("cache is closed");
        }
        m14893B(str);
        m14899i();
        C8932b c8932b = (C8932b) this.f37452r.get(str);
        if (c8932b != null && (m14891a = c8932b.m14891a()) != null) {
            boolean z8 = true;
            this.f37455u++;
            C3567C c3567c = this.f37456v;
            AbstractC5444k.m9025e(c3567c);
            c3567c.mo6556K("READ");
            c3567c.mo6560s(32);
            c3567c.mo6556K(str);
            c3567c.mo6560s(10);
            if (this.f37455u < 2000) {
                z8 = false;
            }
            if (z8) {
                m14900l();
            }
            return m14891a;
        }
        return null;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f37458x) {
            if (this.f37459y) {
                throw new IllegalStateException("cache is closed");
            }
            m14895A();
            C3567C c3567c = this.f37456v;
            AbstractC5444k.m9025e(c3567c);
            c3567c.flush();
        }
    }

    /* renamed from: i */
    public final synchronized void m14899i() {
        try {
            if (this.f37458x) {
                return;
            }
            this.f37446B.m6680b(this.f37450p);
            if (this.f37446B.m6681c(this.f37451q)) {
                if (this.f37446B.m6681c(this.f37449o)) {
                    this.f37446B.m6680b(this.f37451q);
                } else {
                    this.f37446B.m14892j(this.f37451q, this.f37449o);
                }
            }
            if (this.f37446B.m6681c(this.f37449o)) {
                try {
                    m14903t();
                    m14902q();
                    this.f37458x = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        AbstractC10108l.m16120W(this.f37446B, this.f37447m);
                        this.f37459y = false;
                    } catch (Throwable th) {
                        this.f37459y = false;
                        throw th;
                    }
                }
            }
            m14896E();
            this.f37458x = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    public final void m14900l() {
        AbstractC7635F.m13243x(this.f37453s, null, null, new C8935e(this, null), 3);
    }

    /* renamed from: m */
    public final C3567C m14901m() {
        C8934d c8934d = this.f37446B;
        c8934d.getClass();
        C3565A c3565a = this.f37449o;
        AbstractC5444k.m9028h(c3565a, "file");
        c8934d.getClass();
        AbstractC5444k.m9028h(c3565a, "file");
        c8934d.f37442b.getClass();
        File m6553e = c3565a.m6553e();
        Logger logger = AbstractC3603y.f13024a;
        return AbstractC3580b.m6624b(new C0477i((InterfaceC3573I) new C3582d(new FileOutputStream(m6553e, true), 1, new C3577M()), new C2679x7(9, this)));
    }

    /* renamed from: q */
    public final void m14902q() {
        Iterator it = this.f37452r.values().iterator();
        long j8 = 0;
        while (it.hasNext()) {
            C8932b c8932b = (C8932b) it.next();
            int i8 = 0;
            if (c8932b.f37436g == null) {
                while (i8 < 2) {
                    j8 += c8932b.f37431b[i8];
                    i8++;
                }
            } else {
                c8932b.f37436g = null;
                while (i8 < 2) {
                    C3565A c3565a = (C3565A) c8932b.f37432c.get(i8);
                    C8934d c8934d = this.f37446B;
                    c8934d.m6680b(c3565a);
                    c8934d.m6680b((C3565A) c8932b.f37433d.get(i8));
                    i8++;
                }
                it.remove();
            }
        }
        this.f37454t = j8;
    }

    /* renamed from: t */
    public final void m14903t() {
        C3569E m6625c = AbstractC3580b.m6625c(this.f37446B.mo6621i(this.f37449o));
        try {
            String m6562B = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B2 = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B3 = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B4 = m6625c.m6562B(Long.MAX_VALUE);
            String m6562B5 = m6625c.m6562B(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(m6562B) || !"1".equals(m6562B2) || !AbstractC5444k.m9023c(String.valueOf(1), m6562B3) || !AbstractC5444k.m9023c(String.valueOf(2), m6562B4) || m6562B5.length() > 0) {
                throw new IOException("unexpected journal header: [" + m6562B + ", " + m6562B2 + ", " + m6562B3 + ", " + m6562B4 + ", " + m6562B5 + ']');
            }
            int i8 = 0;
            while (true) {
                try {
                    m14904u(m6625c.m6562B(Long.MAX_VALUE));
                    i8++;
                } catch (EOFException unused) {
                    this.f37455u = i8 - this.f37452r.size();
                    if (m6625c.m6569b()) {
                        this.f37456v = m14901m();
                    } else {
                        m14896E();
                    }
                    try {
                        m6625c.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th != null) {
                        throw th;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                m6625c.close();
            } catch (Throwable th3) {
                AbstractC7972S3.m13597l(th, th3);
            }
        }
    }

    /* renamed from: u */
    public final void m14904u(String str) {
        String substring;
        int m12351Z0 = AbstractC7049p.m12351Z0(str, ' ', 0, 6);
        if (m12351Z0 == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i8 = m12351Z0 + 1;
        int m12351Z02 = AbstractC7049p.m12351Z0(str, ' ', i8, 4);
        LinkedHashMap linkedHashMap = this.f37452r;
        if (m12351Z02 == -1) {
            substring = str.substring(i8);
            AbstractC5444k.m9027g(substring, "substring(...)");
            if (m12351Z0 == 6 && AbstractC7056w.m12391I0(str, "REMOVE", false)) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i8, m12351Z02);
            AbstractC5444k.m9027g(substring, "substring(...)");
        }
        Object obj = linkedHashMap.get(substring);
        if (obj == null) {
            obj = new C8932b(this, substring);
            linkedHashMap.put(substring, obj);
        }
        C8932b c8932b = (C8932b) obj;
        if (m12351Z02 == -1 || m12351Z0 != 5 || !AbstractC7056w.m12391I0(str, "CLEAN", false)) {
            if (m12351Z02 == -1 && m12351Z0 == 5 && AbstractC7056w.m12391I0(str, "DIRTY", false)) {
                c8932b.f37436g = new C0471c(this, c8932b);
                return;
            } else {
                if (m12351Z02 != -1 || m12351Z0 != 4 || !AbstractC7056w.m12391I0(str, "READ", false)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String substring2 = str.substring(m12351Z02 + 1);
        AbstractC5444k.m9027g(substring2, "substring(...)");
        List m12369r1 = AbstractC7049p.m12369r1(substring2, new char[]{' '}, 0, 6);
        c8932b.f37434e = true;
        c8932b.f37436g = null;
        int size = m12369r1.size();
        c8932b.f37438i.getClass();
        if (size != 2) {
            throw new IOException("unexpected journal line: " + m12369r1);
        }
        try {
            int size2 = m12369r1.size();
            for (int i9 = 0; i9 < size2; i9++) {
                c8932b.f37431b[i9] = Long.parseLong((String) m12369r1.get(i9));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + m12369r1);
        }
    }

    /* renamed from: z */
    public final void m14905z(C8932b c8932b) {
        C3567C c3567c;
        int i8 = c8932b.f37437h;
        String str = c8932b.f37430a;
        if (i8 > 0 && (c3567c = this.f37456v) != null) {
            c3567c.mo6556K("DIRTY");
            c3567c.mo6560s(32);
            c3567c.mo6556K(str);
            c3567c.mo6560s(10);
            c3567c.flush();
        }
        if (c8932b.f37437h > 0 || c8932b.f37436g != null) {
            c8932b.f37435f = true;
            return;
        }
        for (int i9 = 0; i9 < 2; i9++) {
            this.f37446B.m6680b((C3565A) c8932b.f37432c.get(i9));
            long j8 = this.f37454t;
            long[] jArr = c8932b.f37431b;
            this.f37454t = j8 - jArr[i9];
            jArr[i9] = 0;
        }
        this.f37455u++;
        C3567C c3567c2 = this.f37456v;
        if (c3567c2 != null) {
            c3567c2.mo6556K("REMOVE");
            c3567c2.mo6560s(32);
            c3567c2.mo6556K(str);
            c3567c2.mo6560s(10);
        }
        this.f37452r.remove(str);
        if (this.f37455u >= 2000) {
            m14900l();
        }
    }
}
