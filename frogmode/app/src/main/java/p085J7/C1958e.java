package p085J7;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import p195W6.AbstractC5444k;

/* renamed from: J7.e */
/* loaded from: classes3.dex */
public final class C1958e extends C1967n {

    /* renamed from: d */
    public static final boolean f7077d;

    /* renamed from: c */
    public final Provider f7078c = new BouncyCastleJsseProvider();

    static {
        boolean z8 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, AbstractC1957d.class.getClassLoader());
            z8 = true;
        } catch (ClassNotFoundException unused) {
        }
        f7077d = z8;
    }

    @Override // p085J7.C1967n
    /* renamed from: d */
    public final void mo4032d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
    }

    @Override // p085J7.C1967n
    /* renamed from: f */
    public final String mo4033f(SSLSocket sSLSocket) {
        return null;
    }

    @Override // p085J7.C1967n
    /* renamed from: l */
    public final SSLContext mo4092l() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f7078c);
        AbstractC5444k.m9027g(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p085J7.C1967n
    /* renamed from: n */
    public final X509TrustManager mo4093n() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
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
}
