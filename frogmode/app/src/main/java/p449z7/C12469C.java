package p449z7;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import p009B0.C0307x;
import p016B7.AbstractC0387c;
import p016B7.C0385a;
import p120N7.C3211c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p443z1.C12325b;

/* renamed from: z7.C */
/* loaded from: classes.dex */
public final class C12469C {

    /* renamed from: A */
    public long f52513A;

    /* renamed from: B */
    public C0307x f52514B;

    /* renamed from: a */
    public C6507p f52515a = new C6507p(5);

    /* renamed from: b */
    public C12325b f52516b = new C12325b(2);

    /* renamed from: c */
    public final ArrayList f52517c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f52518d = new ArrayList();

    /* renamed from: e */
    public InterfaceC12499t f52519e = new C0385a(0);

    /* renamed from: f */
    public boolean f52520f = true;

    /* renamed from: g */
    public C12481b f52521g;

    /* renamed from: h */
    public boolean f52522h;

    /* renamed from: i */
    public boolean f52523i;

    /* renamed from: j */
    public InterfaceC12495p f52524j;

    /* renamed from: k */
    public C12486g f52525k;

    /* renamed from: l */
    public InterfaceC12497r f52526l;

    /* renamed from: m */
    public ProxySelector f52527m;

    /* renamed from: n */
    public C12481b f52528n;

    /* renamed from: o */
    public SocketFactory f52529o;

    /* renamed from: p */
    public SSLSocketFactory f52530p;

    /* renamed from: q */
    public X509TrustManager f52531q;

    /* renamed from: r */
    public List f52532r;

    /* renamed from: s */
    public List f52533s;

    /* renamed from: t */
    public C3211c f52534t;

    /* renamed from: u */
    public C12490k f52535u;

    /* renamed from: v */
    public AbstractC4759u f52536v;

    /* renamed from: w */
    public int f52537w;

    /* renamed from: x */
    public int f52538x;

    /* renamed from: y */
    public int f52539y;

    /* renamed from: z */
    public int f52540z;

    public C12469C() {
        C12481b c12481b = C12481b.f52634m;
        this.f52521g = c12481b;
        this.f52522h = true;
        this.f52523i = true;
        this.f52524j = InterfaceC12495p.f52712l;
        this.f52526l = InterfaceC12497r.f52713a;
        this.f52528n = c12481b;
        SocketFactory socketFactory = SocketFactory.getDefault();
        AbstractC5444k.m9027g(socketFactory, "getDefault()");
        this.f52529o = socketFactory;
        this.f52532r = C12470D.f52542P;
        this.f52533s = C12470D.f52541O;
        this.f52534t = C3211c.f11577a;
        this.f52535u = C12490k.f52670c;
        this.f52538x = 10000;
        this.f52539y = 10000;
        this.f52540z = 10000;
        this.f52513A = 1024L;
    }

    /* renamed from: a */
    public final void m19705a(long j8, TimeUnit timeUnit) {
        AbstractC5444k.m9028h(timeUnit, "unit");
        this.f52537w = AbstractC0387c.m932b(j8, timeUnit);
    }

    /* renamed from: b */
    public final void m19706b(long j8, TimeUnit timeUnit) {
        AbstractC5444k.m9028h(timeUnit, "unit");
        this.f52538x = AbstractC0387c.m932b(j8, timeUnit);
    }

    /* renamed from: c */
    public final void m19707c(InterfaceC12497r interfaceC12497r) {
        if (!interfaceC12497r.equals(this.f52526l)) {
            this.f52514B = null;
        }
        this.f52526l = interfaceC12497r;
    }

    /* renamed from: d */
    public final void m19708d(long j8, TimeUnit timeUnit) {
        AbstractC5444k.m9028h(timeUnit, "unit");
        this.f52539y = AbstractC0387c.m932b(j8, timeUnit);
    }
}
