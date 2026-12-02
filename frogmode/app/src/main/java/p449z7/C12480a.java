package p449z7;

import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p195W6.AbstractC5444k;
import p304j$.util.Objects;
import p349o.AbstractC10303E;

/* renamed from: z7.a */
/* loaded from: classes.dex */
public final class C12480a {

    /* renamed from: a */
    public final InterfaceC12497r f52624a;

    /* renamed from: b */
    public final SocketFactory f52625b;

    /* renamed from: c */
    public final SSLSocketFactory f52626c;

    /* renamed from: d */
    public final HostnameVerifier f52627d;

    /* renamed from: e */
    public final C12490k f52628e;

    /* renamed from: f */
    public final C12481b f52629f;

    /* renamed from: g */
    public final ProxySelector f52630g;

    /* renamed from: h */
    public final C12505z f52631h;

    /* renamed from: i */
    public final List f52632i;

    /* renamed from: j */
    public final List f52633j;

    public C12480a(String str, int i8, InterfaceC12497r interfaceC12497r, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C12490k c12490k, C12481b c12481b, List list, List list2, ProxySelector proxySelector) {
        AbstractC5444k.m9028h(str, "uriHost");
        AbstractC5444k.m9028h(interfaceC12497r, "dns");
        AbstractC5444k.m9028h(socketFactory, "socketFactory");
        AbstractC5444k.m9028h(c12481b, "proxyAuthenticator");
        AbstractC5444k.m9028h(list, "protocols");
        AbstractC5444k.m9028h(list2, "connectionSpecs");
        AbstractC5444k.m9028h(proxySelector, "proxySelector");
        this.f52624a = interfaceC12497r;
        this.f52625b = socketFactory;
        this.f52626c = sSLSocketFactory;
        this.f52627d = hostnameVerifier;
        this.f52628e = c12490k;
        this.f52629f = c12481b;
        this.f52630g = proxySelector;
        C12504y c12504y = new C12504y();
        c12504y.m19785l(sSLSocketFactory != null ? "https" : "http");
        c12504y.m19781h(str);
        if (1 > i8 || i8 >= 65536) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "unexpected port: ").toString());
        }
        c12504y.f52727e = i8;
        this.f52631h = c12504y.m19777d();
        this.f52632i = AbstractC0387c.m955y(list);
        this.f52633j = AbstractC0387c.m955y(list2);
    }

    /* renamed from: a */
    public final boolean m19745a(C12480a c12480a) {
        AbstractC5444k.m9028h(c12480a, "that");
        return AbstractC5444k.m9023c(this.f52624a, c12480a.f52624a) && AbstractC5444k.m9023c(this.f52629f, c12480a.f52629f) && AbstractC5444k.m9023c(this.f52632i, c12480a.f52632i) && AbstractC5444k.m9023c(this.f52633j, c12480a.f52633j) && AbstractC5444k.m9023c(this.f52630g, c12480a.f52630g) && AbstractC5444k.m9023c(this.f52626c, c12480a.f52626c) && AbstractC5444k.m9023c(this.f52627d, c12480a.f52627d) && AbstractC5444k.m9023c(this.f52628e, c12480a.f52628e) && this.f52631h.f52736e == c12480a.f52631h.f52736e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12480a)) {
            return false;
        }
        C12480a c12480a = (C12480a) obj;
        return AbstractC5444k.m9023c(this.f52631h, c12480a.f52631h) && m19745a(c12480a);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f52628e) + ((Objects.hashCode(this.f52627d) + ((Objects.hashCode(this.f52626c) + ((this.f52630g.hashCode() + AbstractC10303E.m16462p(AbstractC10303E.m16462p((this.f52629f.hashCode() + ((this.f52624a.hashCode() + AbstractC0203L.m503d(527, 31, this.f52631h.f52740i)) * 31)) * 31, 31, this.f52632i), 31, this.f52633j)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        C12505z c12505z = this.f52631h;
        sb.append(c12505z.f52735d);
        sb.append(':');
        sb.append(c12505z.f52736e);
        sb.append(", ");
        sb.append("proxySelector=" + this.f52630g);
        sb.append('}');
        return sb.toString();
    }
}
