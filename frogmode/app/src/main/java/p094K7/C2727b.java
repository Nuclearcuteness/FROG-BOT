package p094K7;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: K7.b */
/* loaded from: classes.dex */
public final class C2727b extends AbstractC4759u {

    /* renamed from: n */
    public final X509TrustManager f9709n;

    /* renamed from: o */
    public final X509TrustManagerExtensions f9710o;

    public C2727b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f9709n = x509TrustManager;
        this.f9710o = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2727b) && ((C2727b) obj).f9709n == this.f9709n;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f9709n);
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: w */
    public final List mo4920w(String str, List list) {
        AbstractC5444k.m9028h(list, "chain");
        AbstractC5444k.m9028h(str, "hostname");
        try {
            List<X509Certificate> checkServerTrusted = this.f9710o.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            AbstractC5444k.m9027g(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e3) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e3.getMessage());
            sSLPeerUnverifiedException.initCause(e3);
            throw sSLPeerUnverifiedException;
        }
    }
}
