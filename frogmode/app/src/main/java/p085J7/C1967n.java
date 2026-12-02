package p085J7;

import android.util.Log;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import p002A1.C0027a;
import p094K7.AbstractC2728c;
import p094K7.C2729d;
import p120N7.C3209a;
import p120N7.C3210b;
import p120N7.InterfaceC3212d;
import p140Q3.AbstractC3656a;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p449z7.C12470D;

/* renamed from: J7.n */
/* loaded from: classes.dex */
public class C1967n {

    /* renamed from: a */
    public static volatile C1967n f7104a;

    /* renamed from: b */
    public static final Logger f7105b;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r0 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a1, code lost:
    
        if (r0 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
    
        if (r0 != null) goto L45;
     */
    static {
        C1967n m7162d;
        if (C0027a.m29k()) {
            for (Map.Entry entry : AbstractC2728c.f9712b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (AbstractC2728c.f9711a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(C2729d.f9713a);
                }
            }
            m7162d = C1954a.f7059d ? new C1954a() : null;
            if (m7162d == null) {
                boolean z8 = C1956c.f7063e;
                m7162d = AbstractC1965l.m4115k();
                AbstractC5444k.m9025e(m7162d);
            }
        } else {
            if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
                boolean z9 = C1961h.f7080d;
                m7162d = AbstractC1959f.m4095b();
            }
            if ("BC".equals(Security.getProviders()[0].getName())) {
                boolean z10 = C1958e.f7077d;
                m7162d = AbstractC1957d.m4076k();
            }
            if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                boolean z11 = C1966m.f7102d;
                m7162d = AbstractC1965l.m4116l();
            }
            boolean z12 = C1964k.f7090c;
            m7162d = AbstractC4002a.m7162d();
            if (m7162d == null && (m7162d = AbstractC3656a.m6810q()) == null) {
                m7162d = new C1967n();
            }
        }
        f7104a = m7162d;
        f7105b = Logger.getLogger(C12470D.class.getName());
    }

    /* renamed from: i */
    public static void m4131i(int i8, String str, Throwable th) {
        AbstractC5444k.m9028h(str, "message");
        f7105b.log(i8 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: j */
    public static /* synthetic */ void m4132j(C1967n c1967n, String str, int i8) {
        int i9 = (i8 & 2) != 0 ? 4 : 5;
        c1967n.getClass();
        m4131i(i9, str, null);
    }

    /* renamed from: b */
    public AbstractC4759u mo4031b(X509TrustManager x509TrustManager) {
        return new C3209a(mo4036c(x509TrustManager));
    }

    /* renamed from: c */
    public InterfaceC3212d mo4036c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        AbstractC5444k.m9027g(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C3210b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* renamed from: d */
    public void mo4032d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
    }

    /* renamed from: e */
    public void mo4037e(Socket socket, InetSocketAddress inetSocketAddress, int i8) {
        AbstractC5444k.m9028h(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i8);
    }

    /* renamed from: f */
    public String mo4033f(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: g */
    public Object mo4038g() {
        if (f7105b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    /* renamed from: h */
    public boolean mo4034h(String str) {
        AbstractC5444k.m9028h(str, "hostname");
        return true;
    }

    /* renamed from: k */
    public void mo4039k(Object obj, String str) {
        AbstractC5444k.m9028h(str, "message");
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        m4131i(5, str, (Throwable) obj);
    }

    /* renamed from: l */
    public SSLContext mo4092l() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        AbstractC5444k.m9027g(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    /* renamed from: m */
    public SSLSocketFactory mo4097m(X509TrustManager x509TrustManager) {
        try {
            SSLContext mo4092l = mo4092l();
            mo4092l.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = mo4092l.getSocketFactory();
            AbstractC5444k.m9027g(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e3) {
            throw new AssertionError("No System TLS: " + e3, e3);
        }
    }

    /* renamed from: n */
    public X509TrustManager mo4093n() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC5444k.m9025e(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC5444k.m9026f(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String arrays = Arrays.toString(trustManagers);
        AbstractC5444k.m9027g(arrays, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(arrays).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: a */
    public void mo4098a(SSLSocket sSLSocket) {
    }
}
