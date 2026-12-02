package p085J7;

import java.security.KeyStore;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import p050F6.AbstractC1149r;
import p195W6.AbstractC5444k;
import p449z7.EnumC12471E;

/* renamed from: J7.h */
/* loaded from: classes3.dex */
public final class C1961h extends C1967n {

    /* renamed from: d */
    public static final boolean f7080d;

    /* renamed from: c */
    public final Provider f7081c;

    static {
        boolean z8 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, AbstractC1959f.class.getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (AbstractC1959f.m4094a()) {
                    z8 = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f7080d = z8;
    }

    public C1961h() {
        Provider newProvider = Conscrypt.newProvider();
        AbstractC5444k.m9027g(newProvider, "newProvider()");
        this.f7081c = newProvider;
    }

    @Override // p085J7.C1967n
    /* renamed from: d */
    public final void mo4032d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
        if (Conscrypt.isConscrypt(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((EnumC12471E) obj) != EnumC12471E.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                arrayList2.add(((EnumC12471E) obj2).f52578m);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) arrayList2.toArray(new String[0]));
        }
    }

    @Override // p085J7.C1967n
    /* renamed from: f */
    public final String mo4033f(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p085J7.C1967n
    /* renamed from: l */
    public final SSLContext mo4092l() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f7081c);
        AbstractC5444k.m9027g(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p085J7.C1967n
    /* renamed from: m */
    public final SSLSocketFactory mo4097m(X509TrustManager x509TrustManager) {
        SSLContext mo4092l = mo4092l();
        mo4092l.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = mo4092l.getSocketFactory();
        AbstractC5444k.m9027g(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // p085J7.C1967n
    /* renamed from: n */
    public final X509TrustManager mo4093n() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC5444k.m9025e(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC5444k.m9026f(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                Conscrypt.setHostnameVerifier(x509TrustManager, C1960g.f7079a);
                return x509TrustManager;
            }
        }
        String arrays = Arrays.toString(trustManagers);
        AbstractC5444k.m9027g(arrays, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(arrays).toString());
    }
}
