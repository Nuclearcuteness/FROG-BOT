package p042E7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p009B0.C0307x;
import p016B7.AbstractC0387c;
import p017C.C0417q;
import p025C7.C0475g;
import p034D7.C0643d;
import p050F6.AbstractC1147p;
import p051F7.C1164g;
import p051F7.InterfaceC1162e;
import p060G7.C1337e;
import p060G7.C1340h;
import p068H7.AbstractC1496f;
import p068H7.AbstractC1499i;
import p068H7.C1485A;
import p068H7.C1489E;
import p068H7.C1497g;
import p068H7.C1508r;
import p068H7.C1509s;
import p068H7.C1516z;
import p085J7.C1967n;
import p100L4.C2792A;
import p120N7.C3211c;
import p136P7.AbstractC3580b;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.C3577M;
import p136P7.C3591m;
import p188W.AbstractC5147m;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7050q;
import p300i5.AbstractC7972S3;
import p349o.AbstractC10303E;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12500u;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12478L;
import p449z7.C12480a;
import p449z7.C12490k;
import p449z7.C12493n;
import p449z7.C12502w;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.EnumC12471E;

/* renamed from: E7.m */
/* loaded from: classes.dex */
public final class C0940m extends AbstractC1499i {

    /* renamed from: b */
    public final C12478L f3352b;

    /* renamed from: c */
    public Socket f3353c;

    /* renamed from: d */
    public Socket f3354d;

    /* renamed from: e */
    public C12502w f3355e;

    /* renamed from: f */
    public EnumC12471E f3356f;

    /* renamed from: g */
    public C1508r f3357g;

    /* renamed from: h */
    public C3569E f3358h;

    /* renamed from: i */
    public C3567C f3359i;

    /* renamed from: j */
    public boolean f3360j;

    /* renamed from: k */
    public boolean f3361k;

    /* renamed from: l */
    public int f3362l;

    /* renamed from: m */
    public int f3363m;

    /* renamed from: n */
    public int f3364n;

    /* renamed from: o */
    public int f3365o;

    /* renamed from: p */
    public final ArrayList f3366p;

    /* renamed from: q */
    public long f3367q;

    public C0940m(C0941n c0941n, C12478L c12478l) {
        AbstractC5444k.m9028h(c0941n, "connectionPool");
        AbstractC5444k.m9028h(c12478l, "route");
        this.f3352b = c12478l;
        this.f3365o = 1;
        this.f3366p = new ArrayList();
        this.f3367q = Long.MAX_VALUE;
    }

    /* renamed from: d */
    public static void m2016d(C12470D c12470d, C12478L c12478l, IOException iOException) {
        AbstractC5444k.m9028h(c12470d, "client");
        AbstractC5444k.m9028h(c12478l, "failedRoute");
        AbstractC5444k.m9028h(iOException, "failure");
        if (c12478l.f52615b.type() != Proxy.Type.DIRECT) {
            C12480a c12480a = c12478l.f52614a;
            c12480a.f52630g.connectFailed(c12480a.f52631h.m19797l(), c12478l.f52615b.address(), iOException);
        }
        C0307x c0307x = c12470d.f52556N;
        synchronized (c0307x) {
            ((LinkedHashSet) c0307x.f990n).add(c12478l);
        }
    }

    @Override // p068H7.AbstractC1499i
    /* renamed from: a */
    public final synchronized void mo2017a(C1508r c1508r, C1489E c1489e) {
        AbstractC5444k.m9028h(c1508r, "connection");
        AbstractC5444k.m9028h(c1489e, "settings");
        this.f3365o = (c1489e.f5219a & 16) != 0 ? c1489e.f5220b[4] : Integer.MAX_VALUE;
    }

    @Override // p068H7.AbstractC1499i
    /* renamed from: b */
    public final void mo2018b(C1516z c1516z) {
        c1516z.m3252c(8, null);
    }

    /* renamed from: c */
    public final void m2019c(int i8, int i9, int i10, boolean z8, C0937j c0937j, AbstractC12500u abstractC12500u) {
        C12478L c12478l;
        AbstractC5444k.m9028h(c0937j, "call");
        AbstractC5444k.m9028h(abstractC12500u, "eventListener");
        if (this.f3356f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f3352b.f52614a.f52633j;
        C0929b c0929b = new C0929b(list);
        C12480a c12480a = this.f3352b.f52614a;
        if (c12480a.f52626c == null) {
            if (!list.contains(C12493n.f52694f)) {
                throw new C0942o(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f3352b.f52614a.f52631h.f52735d;
            C1967n c1967n = C1967n.f7104a;
            if (!C1967n.f7104a.mo4034h(str)) {
                throw new C0942o(new UnknownServiceException(AbstractC5147m.m8443n("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c12480a.f52632i.contains(EnumC12471E.H2_PRIOR_KNOWLEDGE)) {
            throw new C0942o(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        C0942o c0942o = null;
        do {
            try {
                C12478L c12478l2 = this.f3352b;
                if (c12478l2.f52614a.f52626c != null && c12478l2.f52615b.type() == Proxy.Type.HTTP) {
                    m2021f(i8, i9, i10, c0937j, abstractC12500u);
                    if (this.f3353c == null) {
                        c12478l = this.f3352b;
                        if (c12478l.f52614a.f52626c == null && c12478l.f52615b.type() == Proxy.Type.HTTP && this.f3353c == null) {
                            throw new C0942o(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.f3367q = System.nanoTime();
                        return;
                    }
                } else {
                    m2020e(i8, i9, c0937j, abstractC12500u);
                }
                m2022g(c0929b, c0937j, abstractC12500u);
                C12478L c12478l3 = this.f3352b;
                abstractC12500u.mo5320d(c0937j, c12478l3.f52616c, c12478l3.f52615b);
                c12478l = this.f3352b;
                if (c12478l.f52614a.f52626c == null) {
                }
                this.f3367q = System.nanoTime();
                return;
            } catch (IOException e3) {
                Socket socket = this.f3354d;
                if (socket != null) {
                    AbstractC0387c.m935e(socket);
                }
                Socket socket2 = this.f3353c;
                if (socket2 != null) {
                    AbstractC0387c.m935e(socket2);
                }
                this.f3354d = null;
                this.f3353c = null;
                this.f3358h = null;
                this.f3359i = null;
                this.f3355e = null;
                this.f3356f = null;
                this.f3357g = null;
                this.f3365o = 1;
                AbstractC5444k.m9028h(this.f3352b.f52616c, "inetSocketAddress");
                if (c0942o == null) {
                    c0942o = new C0942o(e3);
                } else {
                    AbstractC7972S3.m13597l(c0942o.f3372m, e3);
                    c0942o.f3373n = e3;
                }
                if (!z8) {
                    throw c0942o;
                }
                c0929b.f3297d = true;
                if (!c0929b.f3296c) {
                    throw c0942o;
                }
                if (e3 instanceof ProtocolException) {
                    throw c0942o;
                }
                if (e3 instanceof InterruptedIOException) {
                    throw c0942o;
                }
                if ((e3 instanceof SSLHandshakeException) && (e3.getCause() instanceof CertificateException)) {
                    throw c0942o;
                }
                if (e3 instanceof SSLPeerUnverifiedException) {
                    throw c0942o;
                }
            }
        } while (e3 instanceof SSLException);
        throw c0942o;
    }

    /* renamed from: e */
    public final void m2020e(int i8, int i9, C0937j c0937j, AbstractC12500u abstractC12500u) {
        Socket createSocket;
        C12478L c12478l = this.f3352b;
        Proxy proxy = c12478l.f52615b;
        C12480a c12480a = c12478l.f52614a;
        Proxy.Type type = proxy.type();
        int i10 = type == null ? -1 : AbstractC0938k.f3348a[type.ordinal()];
        if (i10 == 1 || i10 == 2) {
            createSocket = c12480a.f52625b.createSocket();
            AbstractC5444k.m9025e(createSocket);
        } else {
            createSocket = new Socket(proxy);
        }
        this.f3353c = createSocket;
        abstractC12500u.mo5321e(c0937j, this.f3352b.f52616c, proxy);
        createSocket.setSoTimeout(i9);
        try {
            C1967n c1967n = C1967n.f7104a;
            C1967n.f7104a.mo4037e(createSocket, this.f3352b.f52616c, i8);
            try {
                this.f3358h = AbstractC3580b.m6625c(AbstractC3580b.m6634l(createSocket));
                this.f3359i = AbstractC3580b.m6624b(AbstractC3580b.m6629g(createSocket));
            } catch (NullPointerException e3) {
                if (AbstractC5444k.m9023c(e3.getMessage(), "throw with null exception")) {
                    throw new IOException(e3);
                }
            }
        } catch (ConnectException e8) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f3352b.f52616c);
            connectException.initCause(e8);
            throw connectException;
        }
    }

    /* renamed from: f */
    public final void m2021f(int i8, int i9, int i10, C0937j c0937j, AbstractC12500u abstractC12500u) {
        C12472F c12472f = new C12472F();
        C12478L c12478l = this.f3352b;
        C12505z c12505z = c12478l.f52614a.f52631h;
        AbstractC5444k.m9028h(c12505z, "url");
        c12472f.f52579a = c12505z;
        c12472f.m19717g("CONNECT", null);
        C12480a c12480a = c12478l.f52614a;
        c12472f.m19715e("Host", AbstractC0387c.m954x(c12480a.f52631h, true));
        c12472f.m19715e("Proxy-Connection", "Keep-Alive");
        c12472f.m19715e("User-Agent", "okhttp/4.12.0");
        C1497g m19712b = c12472f.m19712b();
        C5144k0 c5144k0 = new C5144k0(4);
        c5144k0.m8417u("Proxy-Authenticate", "OkHttp-Preemptive");
        c5144k0.m8404h();
        c12480a.f52629f.getClass();
        m2020e(i8, i9, c0937j, abstractC12500u);
        String str = "CONNECT " + AbstractC0387c.m954x((C12505z) m19712b.f5254b, true) + " HTTP/1.1";
        C3569E c3569e = this.f3358h;
        AbstractC5444k.m9025e(c3569e);
        C3567C c3567c = this.f3359i;
        AbstractC5444k.m9025e(c3567c);
        C1340h c1340h = new C1340h(null, this, c3569e, c3567c);
        C3577M mo1176a = c3569e.f12941m.mo1176a();
        long j8 = i9;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mo1176a.mo6610g(j8, timeUnit);
        c3567c.f12937m.mo2816a().mo6610g(i10, timeUnit);
        c1340h.m2821l((C12503x) m19712b.f5255c, str);
        c1340h.mo2373d();
        C12475I mo2376g = c1340h.mo2376g(false);
        AbstractC5444k.m9025e(mo2376g);
        mo2376g.f52587a = m19712b;
        C12476J m19735a = mo2376g.m19735a();
        long m942l = AbstractC0387c.m942l(m19735a);
        if (m942l != -1) {
            C1337e m2819j = c1340h.m2819j(m942l);
            AbstractC0387c.m952v(m2819j, Integer.MAX_VALUE);
            m2819j.close();
        }
        int i11 = m19735a.f52603p;
        if (i11 != 200) {
            if (i11 != 407) {
                throw new IOException(AbstractC10303E.m16467u(i11, "Unexpected response code for CONNECT: "));
            }
            c12480a.f52629f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!c3569e.f12942n.m6668i() || !c3567c.f12938n.m6668i()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* renamed from: g */
    public final void m2022g(C0929b c0929b, C0937j c0937j, AbstractC12500u abstractC12500u) {
        int i8 = 1;
        C12480a c12480a = this.f3352b.f52614a;
        SSLSocketFactory sSLSocketFactory = c12480a.f52626c;
        EnumC12471E enumC12471E = EnumC12471E.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = c12480a.f52632i;
            EnumC12471E enumC12471E2 = EnumC12471E.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(enumC12471E2)) {
                this.f3354d = this.f3353c;
                this.f3356f = enumC12471E;
                return;
            } else {
                this.f3354d = this.f3353c;
                this.f3356f = enumC12471E2;
                m2028m();
                return;
            }
        }
        abstractC12500u.mo5327k(c0937j);
        C12480a c12480a2 = this.f3352b.f52614a;
        SSLSocketFactory sSLSocketFactory2 = c12480a2.f52626c;
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            AbstractC5444k.m9025e(sSLSocketFactory2);
            Socket socket = this.f3353c;
            C12505z c12505z = c12480a2.f52631h;
            Socket createSocket = sSLSocketFactory2.createSocket(socket, c12505z.f52735d, c12505z.f52736e, true);
            AbstractC5444k.m9026f(createSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) createSocket;
            try {
                C12493n m1993a = c0929b.m1993a(sSLSocket2);
                if (m1993a.f52696b) {
                    C1967n c1967n = C1967n.f7104a;
                    C1967n.f7104a.mo4032d(sSLSocket2, c12480a2.f52631h.f52735d, c12480a2.f52632i);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                AbstractC5444k.m9027g(session, "sslSocketSession");
                C12502w m19726f = AbstractC12474H.m19726f(session);
                HostnameVerifier hostnameVerifier = c12480a2.f52627d;
                AbstractC5444k.m9025e(hostnameVerifier);
                if (hostnameVerifier.verify(c12480a2.f52631h.f52735d, session)) {
                    C12490k c12490k = c12480a2.f52628e;
                    AbstractC5444k.m9025e(c12490k);
                    this.f3355e = new C12502w(m19726f.f52718a, m19726f.f52719b, m19726f.f52720c, new C0417q(c12490k, m19726f, c12480a2, i8));
                    AbstractC5444k.m9028h(c12480a2.f52631h.f52735d, "hostname");
                    Iterator it = c12490k.f52671a.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                    if (m1993a.f52696b) {
                        C1967n c1967n2 = C1967n.f7104a;
                        str = C1967n.f7104a.mo4033f(sSLSocket2);
                    }
                    this.f3354d = sSLSocket2;
                    this.f3358h = AbstractC3580b.m6625c(AbstractC3580b.m6634l(sSLSocket2));
                    this.f3359i = AbstractC3580b.m6624b(AbstractC3580b.m6629g(sSLSocket2));
                    if (str != null) {
                        enumC12471E = AbstractC12474H.m19728h(str);
                    }
                    this.f3356f = enumC12471E;
                    C1967n c1967n3 = C1967n.f7104a;
                    C1967n.f7104a.mo4098a(sSLSocket2);
                    abstractC12500u.mo5326j(c0937j);
                    if (this.f3356f == EnumC12471E.HTTP_2) {
                        m2028m();
                        return;
                    }
                    return;
                }
                List m19767a = m19726f.m19767a();
                if (m19767a.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c12480a2.f52631h.f52735d + " not verified (no certificates)");
                }
                Object obj = m19767a.get(0);
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(c12480a2.f52631h.f52735d);
                sb.append(" not verified:\n              |    certificate: ");
                C12490k c12490k2 = C12490k.f52670c;
                StringBuilder sb2 = new StringBuilder("sha256/");
                C3591m c3591m = C3591m.f12992p;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                AbstractC5444k.m9027g(encoded, "publicKey.encoded");
                sb2.append(C2792A.m5116v(encoded).mo6593d("SHA-256").mo6591a());
                sb.append(sb2.toString());
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(AbstractC1147p.m2317c1(C3211c.m5604a(x509Certificate, 7), C3211c.m5604a(x509Certificate, 2)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(AbstractC7050q.m12379u0(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C1967n c1967n4 = C1967n.f7104a;
                    C1967n.f7104a.mo4098a(sSLSocket);
                }
                if (sSLSocket != null) {
                    AbstractC0387c.m935e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: h */
    public final synchronized void m2023h() {
        this.f3363m++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b9, code lost:
    
        if (p120N7.C3211c.m5605b(r1, (java.security.cert.X509Certificate) r11) != false) goto L55;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m2024i(C12480a c12480a, List list) {
        C12502w c12502w;
        byte[] bArr = AbstractC0387c.f1313a;
        if (this.f3366p.size() < this.f3365o && !this.f3360j) {
            C12478L c12478l = this.f3352b;
            if (c12478l.f52614a.m19745a(c12480a)) {
                C12505z c12505z = c12480a.f52631h;
                String str = c12505z.f52735d;
                C12480a c12480a2 = c12478l.f52614a;
                if (AbstractC5444k.m9023c(str, c12480a2.f52631h.f52735d)) {
                    return true;
                }
                if (this.f3357g != null && list != null) {
                    List list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C12478L c12478l2 = (C12478L) it.next();
                            Proxy.Type type = c12478l2.f52615b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && c12478l.f52615b.type() == type2) {
                                if (AbstractC5444k.m9023c(c12478l.f52616c, c12478l2.f52616c)) {
                                    if (c12480a.f52627d == C3211c.f11577a) {
                                        byte[] bArr2 = AbstractC0387c.f1313a;
                                        C12505z c12505z2 = c12480a2.f52631h;
                                        if (c12505z.f52736e == c12505z2.f52736e) {
                                            String str2 = c12505z2.f52735d;
                                            String str3 = c12505z.f52735d;
                                            if (!AbstractC5444k.m9023c(str3, str2)) {
                                                if (!this.f3361k && (c12502w = this.f3355e) != null) {
                                                    List m19767a = c12502w.m19767a();
                                                    if (!m19767a.isEmpty()) {
                                                        Object obj = m19767a.get(0);
                                                        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                                    }
                                                }
                                            }
                                            try {
                                                C12490k c12490k = c12480a.f52628e;
                                                AbstractC5444k.m9025e(c12490k);
                                                C12502w c12502w2 = this.f3355e;
                                                AbstractC5444k.m9025e(c12502w2);
                                                List m19767a2 = c12502w2.m19767a();
                                                AbstractC5444k.m9028h(str3, "hostname");
                                                AbstractC5444k.m9028h(m19767a2, "peerCertificates");
                                                Iterator it2 = c12490k.f52671a.iterator();
                                                if (!it2.hasNext()) {
                                                    return true;
                                                }
                                                it2.next().getClass();
                                                throw new ClassCastException();
                                            } catch (SSLPeerUnverifiedException unused) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public final boolean m2025j(boolean z8) {
        long j8;
        byte[] bArr = AbstractC0387c.f1313a;
        long nanoTime = System.nanoTime();
        Socket socket = this.f3353c;
        AbstractC5444k.m9025e(socket);
        Socket socket2 = this.f3354d;
        AbstractC5444k.m9025e(socket2);
        AbstractC5444k.m9025e(this.f3358h);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C1508r c1508r = this.f3357g;
        if (c1508r != null) {
            return c1508r.m3233e(nanoTime);
        }
        synchronized (this) {
            j8 = nanoTime - this.f3367q;
        }
        if (j8 < 10000000000L || !z8) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !r4.m6569b();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* renamed from: k */
    public final InterfaceC1162e m2026k(C12470D c12470d, C1164g c1164g) {
        AbstractC5444k.m9028h(c12470d, "client");
        Socket socket = this.f3354d;
        AbstractC5444k.m9025e(socket);
        C3569E c3569e = this.f3358h;
        AbstractC5444k.m9025e(c3569e);
        C3567C c3567c = this.f3359i;
        AbstractC5444k.m9025e(c3567c);
        C1508r c1508r = this.f3357g;
        if (c1508r != null) {
            return new C1509s(c12470d, this, c1164g, c1508r);
        }
        int i8 = c1164g.f3973g;
        socket.setSoTimeout(i8);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c3569e.f12941m.mo1176a().mo6610g(i8, timeUnit);
        c3567c.f12937m.mo2816a().mo6610g(c1164g.f3974h, timeUnit);
        return new C1340h(c12470d, this, c3569e, c3567c);
    }

    /* renamed from: l */
    public final synchronized void m2027l() {
        this.f3360j = true;
    }

    /* renamed from: m */
    public final void m2028m() {
        Socket socket = this.f3354d;
        AbstractC5444k.m9025e(socket);
        C3569E c3569e = this.f3358h;
        AbstractC5444k.m9025e(c3569e);
        C3567C c3567c = this.f3359i;
        AbstractC5444k.m9025e(c3567c);
        socket.setSoTimeout(0);
        C0643d c0643d = C0643d.f2275h;
        C1497g c1497g = new C1497g(c0643d);
        String str = this.f3352b.f52614a.f52631h.f52735d;
        AbstractC5444k.m9028h(str, "peerName");
        c1497g.f5255c = socket;
        String str2 = AbstractC0387c.f1320h + ' ' + str;
        AbstractC5444k.m9028h(str2, "<set-?>");
        c1497g.f5256d = str2;
        c1497g.f5257e = c3569e;
        c1497g.f5258f = c3567c;
        c1497g.f5259g = this;
        C1508r c1508r = new C1508r(c1497g);
        this.f3357g = c1508r;
        C1489E c1489e = C1508r.f5284L;
        this.f3365o = (c1489e.f5219a & 16) != 0 ? c1489e.f5220b[4] : Integer.MAX_VALUE;
        C1485A c1485a = c1508r.f5293I;
        synchronized (c1485a) {
            try {
                if (c1485a.f5210p) {
                    throw new IOException("closed");
                }
                Logger logger = C1485A.f5206r;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(AbstractC0387c.m940j(">> CONNECTION " + AbstractC1496f.f5249a.mo6595f(), new Object[0]));
                }
                C3567C c3567c2 = c1485a.f5207m;
                C3591m c3591m = AbstractC1496f.f5249a;
                c3567c2.getClass();
                AbstractC5444k.m9028h(c3591m, "byteString");
                if (c3567c2.f12939o) {
                    throw new IllegalStateException("closed");
                }
                c3567c2.f12938n.m6654W(c3591m);
                c3567c2.m6558b();
                c1485a.f5207m.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        c1508r.f5293I.m3191t(c1508r.f5286B);
        if (c1508r.f5286B.m3195a() != 65535) {
            c1508r.f5293I.m3192u(0, r1 - 65535);
        }
        c0643d.m1509e().m1499c(new C0475g(c1508r.f5298o, c1508r.f5294J), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        C12478L c12478l = this.f3352b;
        sb.append(c12478l.f52614a.f52631h.f52735d);
        sb.append(':');
        sb.append(c12478l.f52614a.f52631h.f52736e);
        sb.append(", proxy=");
        sb.append(c12478l.f52615b);
        sb.append(" hostAddress=");
        sb.append(c12478l.f52616c);
        sb.append(" cipherSuite=");
        C12502w c12502w = this.f3355e;
        if (c12502w == null || (obj = c12502w.f52719b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f3356f);
        sb.append('}');
        return sb.toString();
    }
}
