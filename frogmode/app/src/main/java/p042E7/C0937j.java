package p042E7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p016B7.AbstractC0387c;
import p025C7.C0470b;
import p034D7.C0641b;
import p050F6.AbstractC1154w;
import p051F7.C1158a;
import p051F7.C1159b;
import p051F7.C1164g;
import p051F7.InterfaceC1162e;
import p068H7.C1497g;
import p085J7.C1967n;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p449z7.AbstractC12500u;
import p449z7.C12470D;
import p449z7.C12476J;
import p449z7.C12505z;
import p449z7.InterfaceC12489j;

/* renamed from: E7.j */
/* loaded from: classes.dex */
public final class C0937j implements Cloneable {

    /* renamed from: A */
    public boolean f3330A;

    /* renamed from: B */
    public volatile boolean f3331B;

    /* renamed from: C */
    public volatile C0932e f3332C;

    /* renamed from: D */
    public volatile C0940m f3333D;

    /* renamed from: m */
    public final C12470D f3334m;

    /* renamed from: n */
    public final C1497g f3335n;

    /* renamed from: o */
    public final boolean f3336o;

    /* renamed from: p */
    public final C0941n f3337p;

    /* renamed from: q */
    public final AbstractC12500u f3338q;

    /* renamed from: r */
    public final C0936i f3339r;

    /* renamed from: s */
    public final AtomicBoolean f3340s;

    /* renamed from: t */
    public Object f3341t;

    /* renamed from: u */
    public C0933f f3342u;

    /* renamed from: v */
    public C0940m f3343v;

    /* renamed from: w */
    public boolean f3344w;

    /* renamed from: x */
    public C0932e f3345x;

    /* renamed from: y */
    public boolean f3346y;

    /* renamed from: z */
    public boolean f3347z;

    public C0937j(C12470D c12470d, C1497g c1497g, boolean z8) {
        AbstractC5444k.m9028h(c12470d, "client");
        AbstractC5444k.m9028h(c1497g, "originalRequest");
        this.f3334m = c12470d;
        this.f3335n = c1497g;
        this.f3336o = z8;
        this.f3337p = (C0941n) c12470d.f52558n.f52079a;
        this.f3338q = c12470d.f52561q.mo927b(this);
        C0936i c0936i = new C0936i(this);
        c0936i.mo6610g(c12470d.f52551I, TimeUnit.MILLISECONDS);
        this.f3339r = c0936i;
        this.f3340s = new AtomicBoolean();
        this.f3330A = true;
    }

    /* renamed from: a */
    public static final String m2005a(C0937j c0937j) {
        StringBuilder sb = new StringBuilder();
        sb.append(c0937j.f3331B ? "canceled " : "");
        sb.append(c0937j.f3336o ? "web socket" : "call");
        sb.append(" to ");
        sb.append(((C12505z) c0937j.f3335n.f5254b).m19795j());
        return sb.toString();
    }

    /* renamed from: b */
    public final void m2006b(C0940m c0940m) {
        byte[] bArr = AbstractC0387c.f1313a;
        if (this.f3343v != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f3343v = c0940m;
        c0940m.f3366p.add(new C0935h(this, this.f3341t));
    }

    /* renamed from: c */
    public final IOException m2007c(IOException iOException) {
        IOException iOException2;
        Socket m2015k;
        byte[] bArr = AbstractC0387c.f1313a;
        C0940m c0940m = this.f3343v;
        if (c0940m != null) {
            synchronized (c0940m) {
                m2015k = m2015k();
            }
            if (this.f3343v == null) {
                if (m2015k != null) {
                    AbstractC0387c.m935e(m2015k);
                }
                this.f3338q.getClass();
            } else if (m2015k != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.f3344w && this.f3339r.m6637j()) {
            iOException2 = new InterruptedIOException("timeout");
            if (iOException != null) {
                iOException2.initCause(iOException);
            }
        } else {
            iOException2 = iOException;
        }
        if (iOException == null) {
            this.f3338q.mo5317a(this);
            return iOException2;
        }
        AbstractC12500u abstractC12500u = this.f3338q;
        AbstractC5444k.m9025e(iOException2);
        abstractC12500u.mo5318b(this, iOException2);
        return iOException2;
    }

    public final Object clone() {
        return new C0937j(this.f3334m, this.f3335n, this.f3336o);
    }

    /* renamed from: d */
    public final void m2008d() {
        Socket socket;
        if (this.f3331B) {
            return;
        }
        this.f3331B = true;
        C0932e c0932e = this.f3332C;
        if (c0932e != null) {
            ((InterfaceC1162e) c0932e.f3313e).cancel();
        }
        C0940m c0940m = this.f3333D;
        if (c0940m != null && (socket = c0940m.f3353c) != null) {
            AbstractC0387c.m935e(socket);
        }
        this.f3338q.getClass();
    }

    /* renamed from: e */
    public final void m2009e(InterfaceC12489j interfaceC12489j) {
        RunnableC0934g runnableC0934g;
        if (!this.f3340s.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        C1967n c1967n = C1967n.f7104a;
        this.f3341t = C1967n.f7104a.mo4038g();
        this.f3338q.mo5319c(this);
        C6507p c6507p = this.f3334m.f52557m;
        RunnableC0934g runnableC0934g2 = new RunnableC0934g(this, interfaceC12489j);
        c6507p.getClass();
        synchronized (c6507p) {
            ((ArrayDeque) c6507p.f26250b).add(runnableC0934g2);
            if (!this.f3336o) {
                String str = ((C12505z) this.f3335n.f5254b).f52735d;
                Iterator it = ((ArrayDeque) c6507p.f26251c).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) c6507p.f26250b).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                runnableC0934g = null;
                                break;
                            } else {
                                runnableC0934g = (RunnableC0934g) it2.next();
                                if (AbstractC5444k.m9023c(((C12505z) runnableC0934g.f3327o.f3335n.f5254b).f52735d, str)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        runnableC0934g = (RunnableC0934g) it.next();
                        if (AbstractC5444k.m9023c(((C12505z) runnableC0934g.f3327o.f3335n.f5254b).f52735d, str)) {
                            break;
                        }
                    }
                }
                if (runnableC0934g != null) {
                    runnableC0934g2.f3326n = runnableC0934g.f3326n;
                }
            }
        }
        c6507p.m11387s();
    }

    /* renamed from: f */
    public final C12476J m2010f() {
        if (!this.f3340s.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f3339r.m6636i();
        C1967n c1967n = C1967n.f7104a;
        this.f3341t = C1967n.f7104a.mo4038g();
        this.f3338q.mo5319c(this);
        try {
            C6507p c6507p = this.f3334m.f52557m;
            synchronized (c6507p) {
                ((ArrayDeque) c6507p.f26252d).add(this);
            }
            return m2012h();
        } finally {
            C6507p c6507p2 = this.f3334m.f52557m;
            c6507p2.getClass();
            c6507p2.m11379k((ArrayDeque) c6507p2.f26252d, this);
        }
    }

    /* renamed from: g */
    public final void m2011g(boolean z8) {
        C0932e c0932e;
        synchronized (this) {
            if (!this.f3330A) {
                throw new IllegalStateException("released");
            }
        }
        if (z8 && (c0932e = this.f3332C) != null) {
            ((InterfaceC1162e) c0932e.f3313e).cancel();
            ((C0937j) c0932e.f3310b).m2013i(c0932e, true, true, null);
        }
        this.f3345x = null;
    }

    /* renamed from: h */
    public final C12476J m2012h() {
        ArrayList arrayList = new ArrayList();
        AbstractC1154w.m2361v0(arrayList, this.f3334m.f52559o);
        arrayList.add(new C1158a(this.f3334m));
        arrayList.add(new C1158a(this.f3334m.f52566v));
        arrayList.add(new C0470b(this.f3334m.f52567w));
        arrayList.add(C0928a.f3293a);
        if (!this.f3336o) {
            AbstractC1154w.m2361v0(arrayList, this.f3334m.f52560p);
        }
        arrayList.add(new C1159b(this.f3336o));
        C1497g c1497g = this.f3335n;
        C12470D c12470d = this.f3334m;
        try {
            try {
                C12476J m2381b = new C1164g(this, arrayList, 0, null, c1497g, c12470d.f52552J, c12470d.f52553K, c12470d.f52554L).m2381b(this.f3335n);
                if (this.f3331B) {
                    AbstractC0387c.m934d(m2381b);
                    throw new IOException("Canceled");
                }
                m2014j(null);
                return m2381b;
            } catch (IOException e3) {
                IOException m2014j = m2014j(e3);
                AbstractC5444k.m9026f(m2014j, "null cannot be cast to non-null type kotlin.Throwable");
                throw m2014j;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                m2014j(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:41:0x0012, B:10:0x0021, B:12:0x0025, B:13:0x0027, B:15:0x002c, B:19:0x0035, B:21:0x0039, B:7:0x001b), top: B:40:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:41:0x0012, B:10:0x0021, B:12:0x0025, B:13:0x0027, B:15:0x002c, B:19:0x0035, B:21:0x0039, B:7:0x001b), top: B:40:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException m2013i(C0932e c0932e, boolean z8, boolean z9, IOException iOException) {
        boolean z10;
        boolean z11;
        boolean z12;
        AbstractC5444k.m9028h(c0932e, "exchange");
        if (c0932e.equals(this.f3332C)) {
            synchronized (this) {
                z10 = false;
                if (z8) {
                    try {
                        if (!this.f3346y) {
                        }
                        if (z8) {
                            this.f3346y = false;
                        }
                        if (z9) {
                            this.f3347z = false;
                        }
                        z12 = this.f3346y;
                        boolean z13 = z12 && !this.f3347z;
                        if (!z12 && !this.f3347z) {
                            if (!this.f3330A) {
                                z10 = true;
                            }
                        }
                        z11 = z10;
                        z10 = z13;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z9 || !this.f3347z) {
                    z11 = false;
                }
                if (z8) {
                }
                if (z9) {
                }
                z12 = this.f3346y;
                if (z12) {
                }
                if (!z12) {
                    if (!this.f3330A) {
                    }
                }
                z11 = z10;
                z10 = z13;
            }
            if (z10) {
                this.f3332C = null;
                C0940m c0940m = this.f3343v;
                if (c0940m != null) {
                    c0940m.m2023h();
                }
            }
            if (z11) {
                return m2007c(iOException);
            }
        }
        return iOException;
    }

    /* renamed from: j */
    public final IOException m2014j(IOException iOException) {
        boolean z8;
        synchronized (this) {
            z8 = false;
            if (this.f3330A) {
                this.f3330A = false;
                if (!this.f3346y) {
                    if (!this.f3347z) {
                        z8 = true;
                    }
                }
            }
        }
        return z8 ? m2007c(iOException) : iOException;
    }

    /* renamed from: k */
    public final Socket m2015k() {
        C0940m c0940m = this.f3343v;
        AbstractC5444k.m9025e(c0940m);
        byte[] bArr = AbstractC0387c.f1313a;
        ArrayList arrayList = c0940m.f3366p;
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i8 = -1;
                break;
            }
            Object obj = arrayList.get(i9);
            i9++;
            if (AbstractC5444k.m9023c(((Reference) obj).get(), this)) {
                break;
            }
            i8++;
        }
        if (i8 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i8);
        this.f3343v = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        c0940m.f3367q = System.nanoTime();
        C0941n c0941n = this.f3337p;
        c0941n.getClass();
        byte[] bArr2 = AbstractC0387c.f1313a;
        boolean z8 = c0940m.f3360j;
        C0641b c0641b = c0941n.f3369b;
        if (!z8) {
            c0641b.m1499c(c0941n.f3370c, 0L);
            return null;
        }
        c0940m.f3360j = true;
        ConcurrentLinkedQueue concurrentLinkedQueue = c0941n.f3371d;
        concurrentLinkedQueue.remove(c0940m);
        if (concurrentLinkedQueue.isEmpty()) {
            c0641b.m1497a();
        }
        Socket socket = c0940m.f3354d;
        AbstractC5444k.m9025e(socket);
        return socket;
    }
}
