package p085J7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import p120N7.InterfaceC3212d;
import p195W6.AbstractC5444k;

/* renamed from: J7.b */
/* loaded from: classes3.dex */
public final class C1955b implements InterfaceC3212d {

    /* renamed from: a */
    public final X509TrustManager f7061a;

    /* renamed from: b */
    public final Method f7062b;

    public C1955b(X509TrustManager x509TrustManager, Method method) {
        this.f7061a = x509TrustManager;
        this.f7062b = method;
    }

    @Override // p120N7.InterfaceC3212d
    /* renamed from: a */
    public final X509Certificate mo4035a(X509Certificate x509Certificate) {
        try {
            Object invoke = this.f7062b.invoke(this.f7061a, x509Certificate);
            AbstractC5444k.m9026f(invoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
            return ((TrustAnchor) invoke).getTrustedCert();
        } catch (IllegalAccessException e3) {
            throw new AssertionError("unable to get issues and signature", e3);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1955b)) {
            return false;
        }
        C1955b c1955b = (C1955b) obj;
        return AbstractC5444k.m9023c(this.f7061a, c1955b.f7061a) && AbstractC5444k.m9023c(this.f7062b, c1955b.f7062b);
    }

    public final int hashCode() {
        return this.f7062b.hashCode() + (this.f7061a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f7061a + ", findByIssuerAndSignatureMethod=" + this.f7062b + ')';
    }
}
