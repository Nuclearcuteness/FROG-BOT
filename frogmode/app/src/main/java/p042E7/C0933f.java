package p042E7;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import p016B7.AbstractC0387c;
import p068H7.C1490F;
import p068H7.C1491a;
import p195W6.AbstractC5444k;
import p449z7.AbstractC12500u;
import p449z7.C12478L;
import p449z7.C12480a;
import p449z7.C12505z;

/* renamed from: E7.f */
/* loaded from: classes.dex */
public final class C0933f {

    /* renamed from: a */
    public final C0941n f3315a;

    /* renamed from: b */
    public final C12480a f3316b;

    /* renamed from: c */
    public final C0937j f3317c;

    /* renamed from: d */
    public final AbstractC12500u f3318d;

    /* renamed from: e */
    public C0943p f3319e;

    /* renamed from: f */
    public C0944q f3320f;

    /* renamed from: g */
    public int f3321g;

    /* renamed from: h */
    public int f3322h;

    /* renamed from: i */
    public int f3323i;

    /* renamed from: j */
    public C12478L f3324j;

    public C0933f(C0941n c0941n, C12480a c12480a, C0937j c0937j, AbstractC12500u abstractC12500u) {
        AbstractC5444k.m9028h(c0941n, "connectionPool");
        AbstractC5444k.m9028h(c0937j, "call");
        AbstractC5444k.m9028h(abstractC12500u, "eventListener");
        this.f3315a = c0941n;
        this.f3316b = c12480a;
        this.f3317c = c0937j;
        this.f3318d = abstractC12500u;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0940m m2001a(int i8, int i9, int i10, boolean z8, boolean z9) {
        ArrayList arrayList;
        boolean z10;
        Socket m2015k;
        while (!this.f3317c.f3331B) {
            C0940m c0940m = this.f3317c.f3343v;
            if (c0940m != null) {
                synchronized (c0940m) {
                    try {
                        if (!c0940m.f3360j && m2002b(c0940m.f3352b.f52614a.f52631h)) {
                            m2015k = null;
                        }
                        m2015k = this.f3317c.m2015k();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f3317c.f3343v != null) {
                    if (m2015k != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    z10 = z9;
                    if (c0940m.m2025j(z10)) {
                        return c0940m;
                    }
                    c0940m.m2027l();
                    if (this.f3324j == null) {
                        C0943p c0943p = this.f3319e;
                        if (c0943p != null ? c0943p.m2035e() : true) {
                            continue;
                        } else {
                            C0944q c0944q = this.f3320f;
                            if (!(c0944q != null ? c0944q.m2041a() : true)) {
                                throw new IOException("exhausted all routes");
                            }
                        }
                    }
                } else {
                    if (m2015k != null) {
                        AbstractC0387c.m935e(m2015k);
                    }
                    AbstractC12500u abstractC12500u = this.f3318d;
                    C0937j c0937j = this.f3317c;
                    abstractC12500u.getClass();
                    AbstractC5444k.m9028h(c0937j, "call");
                }
            }
            this.f3321g = 0;
            this.f3322h = 0;
            this.f3323i = 0;
            if (this.f3315a.m2029a(this.f3316b, this.f3317c, null, false)) {
                c0940m = this.f3317c.f3343v;
                AbstractC5444k.m9025e(c0940m);
                AbstractC12500u abstractC12500u2 = this.f3318d;
                C0937j c0937j2 = this.f3317c;
                abstractC12500u2.getClass();
                AbstractC5444k.m9028h(c0937j2, "call");
            } else {
                C12478L c12478l = this.f3324j;
                try {
                    if (c12478l != null) {
                        this.f3324j = null;
                    } else {
                        C0943p c0943p2 = this.f3319e;
                        if (c0943p2 == null || !c0943p2.m2035e()) {
                            C0944q c0944q2 = this.f3320f;
                            if (c0944q2 == null) {
                                C12480a c12480a = this.f3316b;
                                C0937j c0937j3 = this.f3317c;
                                c0944q2 = new C0944q(c12480a, c0937j3.f3334m.f52556N, c0937j3, this.f3318d);
                                this.f3320f = c0944q2;
                            }
                            C0943p m2042b = c0944q2.m2042b();
                            this.f3319e = m2042b;
                            arrayList = (ArrayList) m2042b.f3376o;
                            if (this.f3317c.f3331B) {
                                throw new IOException("Canceled");
                            }
                            if (this.f3315a.m2029a(this.f3316b, this.f3317c, arrayList, false)) {
                                c0940m = this.f3317c.f3343v;
                                AbstractC5444k.m9025e(c0940m);
                                AbstractC12500u abstractC12500u3 = this.f3318d;
                                C0937j c0937j4 = this.f3317c;
                                abstractC12500u3.getClass();
                                AbstractC5444k.m9028h(c0937j4, "call");
                            } else {
                                if (!m2042b.m2035e()) {
                                    throw new NoSuchElementException();
                                }
                                int i11 = m2042b.f3375n;
                                m2042b.f3375n = i11 + 1;
                                c12478l = (C12478L) ((ArrayList) m2042b.f3376o).get(i11);
                                C0940m c0940m2 = new C0940m(this.f3315a, c12478l);
                                this.f3317c.f3333D = c0940m2;
                                c0940m2.m2019c(i8, i9, i10, z8, this.f3317c, this.f3318d);
                                this.f3317c.f3333D = null;
                                this.f3317c.f3334m.f52556N.m741t(c12478l);
                                if (this.f3315a.m2029a(this.f3316b, this.f3317c, arrayList, true)) {
                                    synchronized (c0940m2) {
                                        C0941n c0941n = this.f3315a;
                                        c0941n.getClass();
                                        byte[] bArr = AbstractC0387c.f1313a;
                                        c0941n.f3371d.add(c0940m2);
                                        c0941n.f3369b.m1499c(c0941n.f3370c, 0L);
                                        this.f3317c.m2006b(c0940m2);
                                    }
                                    AbstractC12500u abstractC12500u4 = this.f3318d;
                                    C0937j c0937j5 = this.f3317c;
                                    abstractC12500u4.getClass();
                                    AbstractC5444k.m9028h(c0937j5, "call");
                                    z10 = z9;
                                    c0940m = c0940m2;
                                    if (c0940m.m2025j(z10)) {
                                    }
                                } else {
                                    c0940m = this.f3317c.f3343v;
                                    AbstractC5444k.m9025e(c0940m);
                                    this.f3324j = c12478l;
                                    Socket socket = c0940m2.f3354d;
                                    AbstractC5444k.m9025e(socket);
                                    AbstractC0387c.m935e(socket);
                                    AbstractC12500u abstractC12500u5 = this.f3318d;
                                    C0937j c0937j6 = this.f3317c;
                                    abstractC12500u5.getClass();
                                    AbstractC5444k.m9028h(c0937j6, "call");
                                }
                            }
                        } else {
                            C0943p c0943p3 = this.f3319e;
                            AbstractC5444k.m9025e(c0943p3);
                            if (!c0943p3.m2035e()) {
                                throw new NoSuchElementException();
                            }
                            int i12 = c0943p3.f3375n;
                            c0943p3.f3375n = i12 + 1;
                            c12478l = (C12478L) ((ArrayList) c0943p3.f3376o).get(i12);
                        }
                    }
                    c0940m2.m2019c(i8, i9, i10, z8, this.f3317c, this.f3318d);
                    this.f3317c.f3333D = null;
                    this.f3317c.f3334m.f52556N.m741t(c12478l);
                    if (this.f3315a.m2029a(this.f3316b, this.f3317c, arrayList, true)) {
                    }
                } catch (Throwable th2) {
                    this.f3317c.f3333D = null;
                    throw th2;
                }
                arrayList = null;
                C0940m c0940m22 = new C0940m(this.f3315a, c12478l);
                this.f3317c.f3333D = c0940m22;
            }
            z10 = z9;
            if (c0940m.m2025j(z10)) {
            }
        }
        throw new IOException("Canceled");
    }

    /* renamed from: b */
    public final boolean m2002b(C12505z c12505z) {
        AbstractC5444k.m9028h(c12505z, "url");
        C12505z c12505z2 = this.f3316b.f52631h;
        return c12505z.f52736e == c12505z2.f52736e && AbstractC5444k.m9023c(c12505z.f52735d, c12505z2.f52735d);
    }

    /* renamed from: c */
    public final void m2003c(IOException iOException) {
        AbstractC5444k.m9028h(iOException, "e");
        this.f3324j = null;
        if ((iOException instanceof C1490F) && ((C1490F) iOException).f5221m == 8) {
            this.f3321g++;
        } else if (iOException instanceof C1491a) {
            this.f3322h++;
        } else {
            this.f3323i++;
        }
    }
}
