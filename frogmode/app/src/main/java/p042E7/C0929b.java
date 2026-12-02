package p042E7;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p016B7.AbstractC0387c;
import p076I6.C1792c;
import p195W6.AbstractC5444k;
import p445z3.C12384f;
import p449z7.C12491l;
import p449z7.C12492m;
import p449z7.C12493n;

/* renamed from: E7.b */
/* loaded from: classes.dex */
public final class C0929b {

    /* renamed from: a */
    public final List f3294a;

    /* renamed from: b */
    public int f3295b;

    /* renamed from: c */
    public boolean f3296c;

    /* renamed from: d */
    public boolean f3297d;

    public C0929b(List list) {
        AbstractC5444k.m9028h(list, "connectionSpecs");
        this.f3294a = list;
    }

    /* renamed from: a */
    public final C12493n m1993a(SSLSocket sSLSocket) {
        C12493n c12493n;
        int i8;
        boolean z8;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i9 = this.f3295b;
        List list = this.f3294a;
        int size = list.size();
        while (true) {
            if (i9 >= size) {
                c12493n = null;
                break;
            }
            c12493n = (C12493n) list.get(i9);
            if (c12493n.m19762b(sSLSocket)) {
                this.f3295b = i9 + 1;
                break;
            }
            i9++;
        }
        if (c12493n == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.f3297d);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            AbstractC5444k.m9025e(enabledProtocols2);
            String arrays = Arrays.toString(enabledProtocols2);
            AbstractC5444k.m9027g(arrays, "toString(this)");
            sb.append(arrays);
            throw new UnknownServiceException(sb.toString());
        }
        int i10 = this.f3295b;
        int size2 = list.size();
        while (true) {
            i8 = 0;
            if (i10 >= size2) {
                z8 = false;
                break;
            }
            if (((C12493n) list.get(i10)).m19762b(sSLSocket)) {
                z8 = true;
                break;
            }
            i10++;
        }
        this.f3296c = z8;
        boolean z9 = this.f3297d;
        String[] strArr = c12493n.f52697c;
        if (strArr != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            AbstractC5444k.m9027g(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = AbstractC0387c.m947q(enabledCipherSuites2, strArr, C12492m.f52674c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        String[] strArr2 = c12493n.f52698d;
        if (strArr2 != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            AbstractC5444k.m9027g(enabledProtocols3, "sslSocket.enabledProtocols");
            enabledProtocols = AbstractC0387c.m947q(enabledProtocols3, strArr2, C1792c.f6367n);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        AbstractC5444k.m9027g(supportedCipherSuites, "supportedCipherSuites");
        C12491l c12491l = C12492m.f52674c;
        byte[] bArr = AbstractC0387c.f1313a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i8 >= length) {
                i8 = -1;
                break;
            }
            if (c12491l.compare(supportedCipherSuites[i8], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i8++;
        }
        if (z9 && i8 != -1) {
            AbstractC5444k.m9027g(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i8];
            AbstractC5444k.m9027g(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] copyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            enabledCipherSuites = (String[]) copyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        C12384f c12384f = new C12384f();
        c12384f.f52274a = c12493n.f52695a;
        c12384f.f52276c = strArr;
        c12384f.f52277d = strArr2;
        c12384f.f52275b = c12493n.f52696b;
        AbstractC5444k.m9027g(enabledCipherSuites, "cipherSuitesIntersection");
        c12384f.m19622b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        AbstractC5444k.m9027g(enabledProtocols, "tlsVersionsIntersection");
        c12384f.m19624d((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        C12493n m19621a = c12384f.m19621a();
        if (m19621a.m19763c() != null) {
            sSLSocket.setEnabledProtocols(m19621a.f52698d);
        }
        if (m19621a.m19761a() != null) {
            sSLSocket.setEnabledCipherSuites(m19621a.f52697c);
        }
        return c12493n;
    }
}
