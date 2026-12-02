package p449z7;

import java.net.InetSocketAddress;
import java.net.Proxy;
import p195W6.AbstractC5444k;

/* renamed from: z7.L */
/* loaded from: classes.dex */
public final class C12478L {

    /* renamed from: a */
    public final C12480a f52614a;

    /* renamed from: b */
    public final Proxy f52615b;

    /* renamed from: c */
    public final InetSocketAddress f52616c;

    public C12478L(C12480a c12480a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        AbstractC5444k.m9028h(inetSocketAddress, "socketAddress");
        this.f52614a = c12480a;
        this.f52615b = proxy;
        this.f52616c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12478L)) {
            return false;
        }
        C12478L c12478l = (C12478L) obj;
        return AbstractC5444k.m9023c(c12478l.f52614a, this.f52614a) && AbstractC5444k.m9023c(c12478l.f52615b, this.f52615b) && AbstractC5444k.m9023c(c12478l.f52616c, this.f52616c);
    }

    public final int hashCode() {
        return this.f52616c.hashCode() + ((this.f52615b.hashCode() + ((this.f52614a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f52616c + '}';
    }
}
