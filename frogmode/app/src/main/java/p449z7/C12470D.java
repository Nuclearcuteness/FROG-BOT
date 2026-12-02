package p449z7;

import java.net.ProxySelector;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import p009B0.C0307x;
import p016B7.AbstractC0387c;
import p042E7.C0937j;
import p050F6.AbstractC1154w;
import p068H7.C1497g;
import p085J7.C1967n;
import p103L7.C2980a;
import p120N7.C3211c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p443z1.C12325b;

/* renamed from: z7.D */
/* loaded from: classes.dex */
public final class C12470D implements Cloneable, InterfaceC12488i {

    /* renamed from: O */
    public static final List f52541O = AbstractC0387c.m943m(EnumC12471E.HTTP_2, EnumC12471E.HTTP_1_1);

    /* renamed from: P */
    public static final List f52542P = AbstractC0387c.m943m(C12493n.f52693e, C12493n.f52694f);

    /* renamed from: A */
    public final SocketFactory f52543A;

    /* renamed from: B */
    public final SSLSocketFactory f52544B;

    /* renamed from: C */
    public final X509TrustManager f52545C;

    /* renamed from: D */
    public final List f52546D;

    /* renamed from: E */
    public final List f52547E;

    /* renamed from: F */
    public final C3211c f52548F;

    /* renamed from: G */
    public final C12490k f52549G;

    /* renamed from: H */
    public final AbstractC4759u f52550H;

    /* renamed from: I */
    public final int f52551I;

    /* renamed from: J */
    public final int f52552J;

    /* renamed from: K */
    public final int f52553K;

    /* renamed from: L */
    public final int f52554L;

    /* renamed from: M */
    public final long f52555M;

    /* renamed from: N */
    public final C0307x f52556N;

    /* renamed from: m */
    public final C6507p f52557m;

    /* renamed from: n */
    public final C12325b f52558n;

    /* renamed from: o */
    public final List f52559o;

    /* renamed from: p */
    public final List f52560p;

    /* renamed from: q */
    public final InterfaceC12499t f52561q;

    /* renamed from: r */
    public final boolean f52562r;

    /* renamed from: s */
    public final C12481b f52563s;

    /* renamed from: t */
    public final boolean f52564t;

    /* renamed from: u */
    public final boolean f52565u;

    /* renamed from: v */
    public final InterfaceC12495p f52566v;

    /* renamed from: w */
    public final C12486g f52567w;

    /* renamed from: x */
    public final InterfaceC12497r f52568x;

    /* renamed from: y */
    public final ProxySelector f52569y;

    /* renamed from: z */
    public final C12481b f52570z;

    /* JADX WARN: Removed duplicated region for block: B:16:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C12470D(C12469C c12469c) {
        List list;
        this.f52557m = c12469c.f52515a;
        this.f52558n = c12469c.f52516b;
        this.f52559o = AbstractC0387c.m955y(c12469c.f52517c);
        this.f52560p = AbstractC0387c.m955y(c12469c.f52518d);
        this.f52561q = c12469c.f52519e;
        this.f52562r = c12469c.f52520f;
        this.f52563s = c12469c.f52521g;
        this.f52564t = c12469c.f52522h;
        this.f52565u = c12469c.f52523i;
        this.f52566v = c12469c.f52524j;
        this.f52567w = c12469c.f52525k;
        this.f52568x = c12469c.f52526l;
        ProxySelector proxySelector = c12469c.f52527m;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.f52569y = proxySelector == null ? C2980a.f10734a : proxySelector;
        this.f52570z = c12469c.f52528n;
        this.f52543A = c12469c.f52529o;
        List list2 = c12469c.f52532r;
        this.f52546D = list2;
        this.f52547E = c12469c.f52533s;
        this.f52548F = c12469c.f52534t;
        this.f52551I = c12469c.f52537w;
        this.f52552J = c12469c.f52538x;
        this.f52553K = c12469c.f52539y;
        this.f52554L = c12469c.f52540z;
        this.f52555M = c12469c.f52513A;
        C0307x c0307x = c12469c.f52514B;
        this.f52556N = c0307x == null ? new C0307x(4) : c0307x;
        List list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((C12493n) it.next()).f52695a) {
                    SSLSocketFactory sSLSocketFactory = c12469c.f52530p;
                    if (sSLSocketFactory != null) {
                        this.f52544B = sSLSocketFactory;
                        AbstractC4759u abstractC4759u = c12469c.f52536v;
                        AbstractC5444k.m9025e(abstractC4759u);
                        this.f52550H = abstractC4759u;
                        X509TrustManager x509TrustManager = c12469c.f52531q;
                        AbstractC5444k.m9025e(x509TrustManager);
                        this.f52545C = x509TrustManager;
                        C12490k c12490k = c12469c.f52535u;
                        c12490k.getClass();
                        this.f52549G = AbstractC5444k.m9023c(c12490k.f52672b, abstractC4759u) ? c12490k : new C12490k(c12490k.f52671a, abstractC4759u);
                    } else {
                        C1967n c1967n = C1967n.f7104a;
                        X509TrustManager mo4093n = C1967n.f7104a.mo4093n();
                        this.f52545C = mo4093n;
                        this.f52544B = C1967n.f7104a.mo4097m(mo4093n);
                        AbstractC4759u mo4031b = C1967n.f7104a.mo4031b(mo4093n);
                        this.f52550H = mo4031b;
                        C12490k c12490k2 = c12469c.f52535u;
                        c12490k2.getClass();
                        this.f52549G = AbstractC5444k.m9023c(c12490k2.f52672b, mo4031b) ? c12490k2 : new C12490k(c12490k2.f52671a, mo4031b);
                    }
                    list = this.f52559o;
                    AbstractC5444k.m9026f(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
                    if (!list.contains(null)) {
                        throw new IllegalStateException(("Null interceptor: " + list).toString());
                    }
                    List list4 = this.f52560p;
                    AbstractC5444k.m9026f(list4, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
                    if (list4.contains(null)) {
                        throw new IllegalStateException(("Null network interceptor: " + list4).toString());
                    }
                    List list5 = this.f52546D;
                    boolean z8 = list5 instanceof Collection;
                    X509TrustManager x509TrustManager2 = this.f52545C;
                    AbstractC4759u abstractC4759u2 = this.f52550H;
                    SSLSocketFactory sSLSocketFactory2 = this.f52544B;
                    if (!z8 || !list5.isEmpty()) {
                        Iterator it2 = list5.iterator();
                        while (it2.hasNext()) {
                            if (((C12493n) it2.next()).f52695a) {
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("sslSocketFactory == null");
                                }
                                if (abstractC4759u2 == null) {
                                    throw new IllegalStateException("certificateChainCleaner == null");
                                }
                                if (x509TrustManager2 == null) {
                                    throw new IllegalStateException("x509TrustManager == null");
                                }
                                return;
                            }
                        }
                    }
                    if (sSLSocketFactory2 != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (abstractC4759u2 != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (x509TrustManager2 != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!AbstractC5444k.m9023c(this.f52549G, C12490k.f52670c)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    return;
                }
            }
        }
        this.f52544B = null;
        this.f52550H = null;
        this.f52545C = null;
        this.f52549G = C12490k.f52670c;
        list = this.f52559o;
        AbstractC5444k.m9026f(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!list.contains(null)) {
        }
    }

    /* renamed from: a */
    public final C12469C m19709a() {
        C12469C c12469c = new C12469C();
        c12469c.f52515a = this.f52557m;
        c12469c.f52516b = this.f52558n;
        AbstractC1154w.m2361v0(c12469c.f52517c, this.f52559o);
        AbstractC1154w.m2361v0(c12469c.f52518d, this.f52560p);
        c12469c.f52519e = this.f52561q;
        c12469c.f52520f = this.f52562r;
        c12469c.f52521g = this.f52563s;
        c12469c.f52522h = this.f52564t;
        c12469c.f52523i = this.f52565u;
        c12469c.f52524j = this.f52566v;
        c12469c.f52525k = this.f52567w;
        c12469c.f52526l = this.f52568x;
        c12469c.f52527m = this.f52569y;
        c12469c.f52528n = this.f52570z;
        c12469c.f52529o = this.f52543A;
        c12469c.f52530p = this.f52544B;
        c12469c.f52531q = this.f52545C;
        c12469c.f52532r = this.f52546D;
        c12469c.f52533s = this.f52547E;
        c12469c.f52534t = this.f52548F;
        c12469c.f52535u = this.f52549G;
        c12469c.f52536v = this.f52550H;
        c12469c.f52537w = this.f52551I;
        c12469c.f52538x = this.f52552J;
        c12469c.f52539y = this.f52553K;
        c12469c.f52540z = this.f52554L;
        c12469c.f52513A = this.f52555M;
        c12469c.f52514B = this.f52556N;
        return c12469c;
    }

    /* renamed from: b */
    public final C0937j m19710b(C1497g c1497g) {
        AbstractC5444k.m9028h(c1497g, "request");
        return new C0937j(this, c1497g, false);
    }

    public final Object clone() {
        return super.clone();
    }
}
