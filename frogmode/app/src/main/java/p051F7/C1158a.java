package p051F7;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import p016B7.AbstractC0387c;
import p042E7.C0932e;
import p042E7.C0933f;
import p042E7.C0937j;
import p042E7.C0940m;
import p042E7.C0941n;
import p042E7.C0942o;
import p042E7.C0943p;
import p042E7.C0944q;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p068H7.C1491a;
import p068H7.C1497g;
import p120N7.C3211c;
import p136P7.AbstractC3580b;
import p136P7.C3598t;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p300i5.AbstractC7972S3;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12478L;
import p449z7.C12480a;
import p449z7.C12490k;
import p449z7.C12494o;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.InterfaceC12467A;
import p449z7.InterfaceC12495p;

/* renamed from: F7.a */
/* loaded from: classes.dex */
public final class C1158a implements InterfaceC12467A {

    /* renamed from: a */
    public final /* synthetic */ int f3960a = 1;

    /* renamed from: b */
    public final Object f3961b;

    public C1158a(InterfaceC12495p interfaceC12495p) {
        AbstractC5444k.m9028h(interfaceC12495p, "cookieJar");
        this.f3961b = interfaceC12495p;
    }

    /* renamed from: d */
    public static int m2366d(C12476J c12476j, int i8) {
        String m19737c = C12476J.m19737c("Retry-After", c12476j);
        if (m19737c == null) {
            return i8;
        }
        Pattern compile = Pattern.compile("\\d+");
        AbstractC5444k.m9027g(compile, "compile(...)");
        if (!compile.matcher(m19737c).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(m19737c);
        AbstractC5444k.m9027g(valueOf, "valueOf(header)");
        return valueOf.intValue();
    }

    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    public final C12476J mo1178a(C1164g c1164g) {
        boolean z8;
        AbstractC12477K abstractC12477K;
        SSLSocketFactory sSLSocketFactory;
        C3211c c3211c;
        C12490k c12490k;
        switch (this.f3960a) {
            case 0:
                C1497g c1497g = c1164g.f3971e;
                C12472F m3225k = c1497g.m3225k();
                long j8 = -1;
                AbstractC12474H abstractC12474H = (AbstractC12474H) c1497g.f5257e;
                if (abstractC12474H != null) {
                    C12468B mo19721d = abstractC12474H.mo19721d();
                    if (mo19721d != null) {
                        m3225k.m19715e("Content-Type", mo19721d.f52510a);
                    }
                    long mo19720c = abstractC12474H.mo19720c();
                    if (mo19720c != -1) {
                        m3225k.m19715e("Content-Length", String.valueOf(mo19720c));
                        m3225k.f52581c.m8416t("Transfer-Encoding");
                    } else {
                        m3225k.m19715e("Transfer-Encoding", "chunked");
                        m3225k.f52581c.m8416t("Content-Length");
                    }
                }
                C12503x c12503x = (C12503x) c1497g.f5255c;
                String m19768a = c12503x.m19768a("Host");
                int i8 = 0;
                C12505z c12505z = (C12505z) c1497g.f5254b;
                if (m19768a == null) {
                    m3225k.m19715e("Host", AbstractC0387c.m954x(c12505z, false));
                }
                if (c12503x.m19768a("Connection") == null) {
                    m3225k.m19715e("Connection", "Keep-Alive");
                }
                if (c12503x.m19768a("Accept-Encoding") == null && c12503x.m19768a("Range") == null) {
                    m3225k.m19715e("Accept-Encoding", "gzip");
                    z8 = true;
                } else {
                    z8 = false;
                }
                InterfaceC12495p interfaceC12495p = (InterfaceC12495p) this.f3961b;
                List mo8657b = interfaceC12495p.mo8657b(c12505z);
                if (!mo8657b.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    for (Object obj : mo8657b) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C12494o c12494o = (C12494o) obj;
                        if (i8 > 0) {
                            sb.append("; ");
                        }
                        sb.append(c12494o.m19764a());
                        sb.append('=');
                        sb.append(c12494o.m19765b());
                        i8 = i9;
                    }
                    String sb2 = sb.toString();
                    AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
                    m3225k.m19715e("Cookie", sb2);
                }
                if (c12503x.m19768a("User-Agent") == null) {
                    m3225k.m19715e("User-Agent", "okhttp/4.12.0");
                }
                C12476J m2381b = c1164g.m2381b(m3225k.m19712b());
                C12503x c12503x2 = m2381b.f52605r;
                AbstractC1163f.m2379b(interfaceC12495p, c12505z, c12503x2);
                C12475I m19740i = m2381b.m19740i();
                m19740i.f52587a = c1497g;
                if (z8 && "gzip".equalsIgnoreCase(C12476J.m19737c("Content-Encoding", m2381b)) && AbstractC1163f.m2378a(m2381b) && (abstractC12477K = m2381b.f52606s) != null) {
                    C3598t c3598t = new C3598t(abstractC12477K.mo2384l());
                    C5144k0 m19770j = c12503x2.m19770j();
                    m19770j.m8416t("Content-Encoding");
                    m19770j.m8416t("Content-Length");
                    m19740i.m19736c(m19770j.m8404h());
                    m19740i.f52593g = new C1165h(C12476J.m19737c("Content-Type", m2381b), j8, AbstractC3580b.m6625c(c3598t), 0);
                }
                return m19740i.m19735a();
            default:
                C1497g c1497g2 = c1164g.f3971e;
                C0937j c0937j = c1164g.f3967a;
                List list = C1157z.f3959m;
                C12476J c12476j = null;
                int i10 = 0;
                C1497g c1497g3 = c1497g2;
                while (true) {
                    boolean z9 = true;
                    while (true) {
                        c0937j.getClass();
                        AbstractC5444k.m9028h(c1497g3, "request");
                        if (c0937j.f3345x != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        synchronized (c0937j) {
                            try {
                                if (c0937j.f3347z) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (c0937j.f3346y) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z9) {
                            C0941n c0941n = c0937j.f3337p;
                            C12505z c12505z2 = (C12505z) c1497g3.f5254b;
                            boolean z10 = c12505z2.f52741j;
                            C12470D c12470d = c0937j.f3334m;
                            if (z10) {
                                SSLSocketFactory sSLSocketFactory2 = c12470d.f52544B;
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("CLEARTEXT-only client");
                                }
                                C3211c c3211c2 = c12470d.f52548F;
                                c12490k = c12470d.f52549G;
                                sSLSocketFactory = sSLSocketFactory2;
                                c3211c = c3211c2;
                            } else {
                                sSLSocketFactory = null;
                                c3211c = null;
                                c12490k = null;
                            }
                            c0937j.f3342u = new C0933f(c0941n, new C12480a(c12505z2.f52735d, c12505z2.f52736e, c12470d.f52568x, c12470d.f52543A, sSLSocketFactory, c3211c, c12490k, c12470d.f52570z, c12470d.f52547E, c12470d.f52546D, c12470d.f52569y), c0937j, c0937j.f3338q);
                        }
                        try {
                            if (c0937j.f3331B) {
                                throw new IOException("Canceled");
                            }
                            try {
                                C12476J m2381b2 = c1164g.m2381b(c1497g3);
                                if (c12476j != null) {
                                    C12475I m19740i2 = m2381b2.m19740i();
                                    C12475I m19740i3 = c12476j.m19740i();
                                    m19740i3.f52593g = null;
                                    C12476J m19735a = m19740i3.m19735a();
                                    if (m19735a.f52606s != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                    m19740i2.f52596j = m19735a;
                                    m2381b2 = m19740i2.m19735a();
                                }
                                c12476j = m2381b2;
                                c1497g3 = m2367b(c12476j, c0937j.f3345x);
                                if (c1497g3 == null) {
                                    c0937j.m2011g(false);
                                    return c12476j;
                                }
                                AbstractC12477K abstractC12477K2 = c12476j.f52606s;
                                if (abstractC12477K2 != null) {
                                    AbstractC0387c.m934d(abstractC12477K2);
                                }
                                i10++;
                                if (i10 > 20) {
                                    throw new ProtocolException("Too many follow-up requests: " + i10);
                                }
                                c0937j.m2011g(true);
                            } catch (C0942o e3) {
                                if (!m2368c(e3.f3373n, c0937j, c1497g3, false)) {
                                    IOException iOException = e3.f3372m;
                                    AbstractC5444k.m9028h(iOException, "<this>");
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        AbstractC7972S3.m13597l(iOException, (Exception) it.next());
                                    }
                                    throw iOException;
                                }
                                list = AbstractC1147p.m2318d1(list, e3.f3372m);
                                c0937j.m2011g(true);
                            } catch (IOException e8) {
                                if (!m2368c(e8, c0937j, c1497g3, !(e8 instanceof C1491a))) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC7972S3.m13597l(e8, (Exception) it2.next());
                                    }
                                    throw e8;
                                }
                                list = AbstractC1147p.m2318d1(list, e8);
                                c0937j.m2011g(true);
                            }
                        } catch (Throwable th2) {
                            c0937j.m2011g(true);
                            throw th2;
                        }
                        z9 = false;
                    }
                }
        }
    }

    /* renamed from: b */
    public C1497g m2367b(C12476J c12476j, C0932e c0932e) {
        String m19737c;
        C12476J c12476j2;
        C0940m c0940m;
        C12478L c12478l = (c0932e == null || (c0940m = (C0940m) c0932e.f3314f) == null) ? null : c0940m.f3352b;
        int i8 = c12476j.f52603p;
        String str = (String) c12476j.f52600m.f5256d;
        if (i8 != 307 && i8 != 308) {
            if (i8 == 401) {
                ((C12470D) this.f3961b).f52563s.getClass();
                return null;
            }
            if (i8 != 421) {
                if (i8 == 503) {
                    C12476J c12476j3 = c12476j.f52609v;
                    if ((c12476j3 == null || c12476j3.f52603p != 503) && m2366d(c12476j, Integer.MAX_VALUE) == 0) {
                        return c12476j.f52600m;
                    }
                } else {
                    if (i8 == 407) {
                        AbstractC5444k.m9025e(c12478l);
                        if (c12478l.f52615b.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        ((C12470D) this.f3961b).f52570z.getClass();
                        return null;
                    }
                    if (i8 != 408) {
                        switch (i8) {
                        }
                    } else if (((C12470D) this.f3961b).f52562r && (((c12476j2 = c12476j.f52609v) == null || c12476j2.f52603p != 408) && m2366d(c12476j, 0) <= 0)) {
                        return c12476j.f52600m;
                    }
                }
            } else if (c0932e != null && !AbstractC5444k.m9023c(((C0933f) c0932e.f3312d).f3316b.f52631h.f52735d, ((C0940m) c0932e.f3314f).f3352b.f52614a.f52631h.f52735d)) {
                C0940m c0940m2 = (C0940m) c0932e.f3314f;
                synchronized (c0940m2) {
                    c0940m2.f3361k = true;
                }
                return c12476j.f52600m;
            }
            return null;
        }
        C12470D c12470d = (C12470D) this.f3961b;
        if (c12470d.f52564t && (m19737c = C12476J.m19737c("Location", c12476j)) != null) {
            C1497g c1497g = c12476j.f52600m;
            C12505z m19796k = ((C12505z) c1497g.f5254b).m19796k(m19737c);
            if (m19796k != null) {
                if (AbstractC5444k.m9023c(m19796k.f52732a, ((C12505z) c1497g.f5254b).f52732a) || c12470d.f52565u) {
                    C12472F m3225k = c1497g.m3225k();
                    if (AbstractC5779a.m9567J(str)) {
                        boolean equals = str.equals("PROPFIND");
                        int i9 = c12476j.f52603p;
                        boolean z8 = equals || i9 == 308 || i9 == 307;
                        if (str.equals("PROPFIND") || i9 == 308 || i9 == 307) {
                            m3225k.m19717g(str, z8 ? (AbstractC12474H) c1497g.f5257e : null);
                        } else {
                            m3225k.m19717g("GET", null);
                        }
                        if (!z8) {
                            m3225k.f52581c.m8416t("Transfer-Encoding");
                            m3225k.f52581c.m8416t("Content-Length");
                            m3225k.f52581c.m8416t("Content-Type");
                        }
                    }
                    if (!AbstractC0387c.m931a((C12505z) c1497g.f5254b, m19796k)) {
                        m3225k.f52581c.m8416t("Authorization");
                    }
                    m3225k.f52579a = m19796k;
                    return m3225k.m19712b();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001f, code lost:
    
        if (r7 == false) goto L26;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m2368c(IOException iOException, C0937j c0937j, C1497g c1497g, boolean z8) {
        boolean z9;
        C0944q c0944q;
        C0940m c0940m;
        if (!((C12470D) this.f3961b).f52562r || ((z8 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (iOException instanceof SocketTimeoutException) {
            }
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        C0933f c0933f = c0937j.f3342u;
        AbstractC5444k.m9025e(c0933f);
        int i8 = c0933f.f3321g;
        if (i8 == 0 && c0933f.f3322h == 0 && c0933f.f3323i == 0) {
            z9 = false;
        } else {
            if (c0933f.f3324j == null) {
                C12478L c12478l = null;
                if (i8 <= 1 && c0933f.f3322h <= 1 && c0933f.f3323i <= 0 && (c0940m = c0933f.f3317c.f3343v) != null) {
                    synchronized (c0940m) {
                        if (c0940m.f3362l == 0) {
                            if (AbstractC0387c.m931a(c0940m.f3352b.f52614a.f52631h, c0933f.f3316b.f52631h)) {
                                c12478l = c0940m.f3352b;
                            }
                        }
                    }
                }
                if (c12478l != null) {
                    c0933f.f3324j = c12478l;
                } else {
                    C0943p c0943p = c0933f.f3319e;
                    if ((c0943p == null || !c0943p.m2035e()) && (c0944q = c0933f.f3320f) != null) {
                        z9 = c0944q.m2041a();
                    }
                }
            }
            z9 = true;
        }
        return z9;
    }

    public C1158a(C12470D c12470d) {
        AbstractC5444k.m9028h(c12470d, "client");
        this.f3961b = c12470d;
    }
}
