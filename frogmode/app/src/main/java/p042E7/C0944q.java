package p042E7;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import p009B0.C0307x;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p449z7.AbstractC12500u;
import p449z7.C12478L;
import p449z7.C12480a;
import p449z7.C12505z;

/* renamed from: E7.q */
/* loaded from: classes.dex */
public final class C0944q {

    /* renamed from: a */
    public final C12480a f3377a;

    /* renamed from: b */
    public final C0307x f3378b;

    /* renamed from: c */
    public final C0937j f3379c;

    /* renamed from: d */
    public final AbstractC12500u f3380d;

    /* renamed from: e */
    public final List f3381e;

    /* renamed from: f */
    public int f3382f;

    /* renamed from: g */
    public Object f3383g;

    /* renamed from: h */
    public final ArrayList f3384h;

    public C0944q(C12480a c12480a, C0307x c0307x, C0937j c0937j, AbstractC12500u abstractC12500u) {
        List m943m;
        AbstractC5444k.m9028h(c0307x, "routeDatabase");
        AbstractC5444k.m9028h(c0937j, "call");
        AbstractC5444k.m9028h(abstractC12500u, "eventListener");
        this.f3377a = c12480a;
        this.f3378b = c0307x;
        this.f3379c = c0937j;
        this.f3380d = abstractC12500u;
        C1157z c1157z = C1157z.f3959m;
        this.f3381e = c1157z;
        this.f3383g = c1157z;
        this.f3384h = new ArrayList();
        C12505z c12505z = c12480a.f52631h;
        AbstractC5444k.m9028h(c12505z, "url");
        URI m19797l = c12505z.m19797l();
        if (m19797l.getHost() == null) {
            m943m = AbstractC0387c.m943m(Proxy.NO_PROXY);
        } else {
            List<Proxy> select = c12480a.f52630g.select(m19797l);
            List<Proxy> list = select;
            if (list == null || list.isEmpty()) {
                m943m = AbstractC0387c.m943m(Proxy.NO_PROXY);
            } else {
                AbstractC5444k.m9027g(select, "proxiesOrNull");
                m943m = AbstractC0387c.m955y(select);
            }
        }
        this.f3381e = m943m;
        this.f3382f = 0;
    }

    /* renamed from: a */
    public final boolean m2041a() {
        return this.f3382f < this.f3381e.size() || !this.f3384h.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    public final C0943p m2042b() {
        String str;
        int i8;
        List list;
        boolean contains;
        if (!m2041a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f3382f < this.f3381e.size()) {
            boolean z8 = this.f3382f < this.f3381e.size();
            C12480a c12480a = this.f3377a;
            if (!z8) {
                throw new SocketException("No route to " + c12480a.f52631h.f52735d + "; exhausted proxy configurations: " + this.f3381e);
            }
            List list2 = this.f3381e;
            int i9 = this.f3382f;
            this.f3382f = i9 + 1;
            Proxy proxy = (Proxy) list2.get(i9);
            ArrayList arrayList2 = new ArrayList();
            this.f3383g = arrayList2;
            if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                C12505z c12505z = c12480a.f52631h;
                str = c12505z.f52735d;
                i8 = c12505z.f52736e;
            } else {
                SocketAddress address = proxy.address();
                if (!(address instanceof InetSocketAddress)) {
                    throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
                }
                AbstractC5444k.m9027g(address, "proxyAddress");
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                AbstractC5444k.m9028h(inetSocketAddress, "<this>");
                InetAddress address2 = inetSocketAddress.getAddress();
                if (address2 == null) {
                    str = inetSocketAddress.getHostName();
                    AbstractC5444k.m9027g(str, "hostName");
                } else {
                    str = address2.getHostAddress();
                    AbstractC5444k.m9027g(str, "address.hostAddress");
                }
                i8 = inetSocketAddress.getPort();
            }
            if (1 > i8 || i8 >= 65536) {
                throw new SocketException("No route to " + str + ':' + i8 + "; port is out of range");
            }
            if (proxy.type() == Proxy.Type.SOCKS) {
                arrayList2.add(InetSocketAddress.createUnresolved(str, i8));
            } else {
                byte[] bArr = AbstractC0387c.f1313a;
                AbstractC5444k.m9028h(str, "<this>");
                if (AbstractC0387c.f1319g.m12325e(str)) {
                    list = AbstractC4759u.m7871M(InetAddress.getByName(str));
                } else {
                    AbstractC12500u abstractC12500u = this.f3380d;
                    C0937j c0937j = this.f3379c;
                    abstractC12500u.mo5323g(c0937j, str);
                    List mo426a = c12480a.f52624a.mo426a(str);
                    if (mo426a.isEmpty()) {
                        throw new UnknownHostException(c12480a.f52624a + " returned no addresses for " + str);
                    }
                    abstractC12500u.mo5322f(c0937j, str, mo426a);
                    list = mo426a;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new InetSocketAddress((InetAddress) it.next(), i8));
                }
            }
            Iterator it2 = this.f3383g.iterator();
            while (it2.hasNext()) {
                C12478L c12478l = new C12478L(this.f3377a, proxy, (InetSocketAddress) it2.next());
                C0307x c0307x = this.f3378b;
                synchronized (c0307x) {
                    contains = ((LinkedHashSet) c0307x.f990n).contains(c12478l);
                }
                if (contains) {
                    this.f3384h.add(c12478l);
                } else {
                    arrayList.add(c12478l);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            AbstractC1154w.m2361v0(arrayList, this.f3384h);
            this.f3384h.clear();
        }
        return new C0943p(0, arrayList);
    }
}
