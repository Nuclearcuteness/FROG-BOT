package p068H7;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p035E.C0698o0;
import p042E7.C0940m;
import p051F7.AbstractC1163f;
import p051F7.C1164g;
import p051F7.InterfaceC1162e;
import p136P7.C3591m;
import p136P7.InterfaceC3573I;
import p136P7.InterfaceC3575K;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12474H;
import p449z7.C12470D;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.EnumC12471E;

/* renamed from: H7.s */
/* loaded from: classes.dex */
public final class C1509s implements InterfaceC1162e {

    /* renamed from: g */
    public static final List f5310g = AbstractC0387c.m943m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h */
    public static final List f5311h = AbstractC0387c.m943m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a */
    public final C0940m f5312a;

    /* renamed from: b */
    public final C1164g f5313b;

    /* renamed from: c */
    public final C1508r f5314c;

    /* renamed from: d */
    public volatile C1516z f5315d;

    /* renamed from: e */
    public final EnumC12471E f5316e;

    /* renamed from: f */
    public volatile boolean f5317f;

    public C1509s(C12470D c12470d, C0940m c0940m, C1164g c1164g, C1508r c1508r) {
        AbstractC5444k.m9028h(c12470d, "client");
        AbstractC5444k.m9028h(c0940m, "connection");
        AbstractC5444k.m9028h(c1508r, "http2Connection");
        this.f5312a = c0940m;
        this.f5313b = c1164g;
        this.f5314c = c1508r;
        EnumC12471E enumC12471E = EnumC12471E.H2_PRIOR_KNOWLEDGE;
        this.f5316e = c12470d.f52547E.contains(enumC12471E) ? enumC12471E : EnumC12471E.HTTP_2;
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: a */
    public final InterfaceC3575K mo2370a(C12476J c12476j) {
        C1516z c1516z = this.f5315d;
        AbstractC5444k.m9025e(c1516z);
        return c1516z.f5347i;
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: b */
    public final InterfaceC3573I mo2371b(C1497g c1497g, long j8) {
        AbstractC5444k.m9028h(c1497g, "request");
        C1516z c1516z = this.f5315d;
        AbstractC5444k.m9025e(c1516z);
        return c1516z.m3256g();
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: c */
    public final long mo2372c(C12476J c12476j) {
        if (AbstractC1163f.m2378a(c12476j)) {
            return AbstractC0387c.m942l(c12476j);
        }
        return 0L;
    }

    @Override // p051F7.InterfaceC1162e
    public final void cancel() {
        this.f5317f = true;
        C1516z c1516z = this.f5315d;
        if (c1516z != null) {
            c1516z.m3254e(9);
        }
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: d */
    public final void mo2373d() {
        C1516z c1516z = this.f5315d;
        AbstractC5444k.m9025e(c1516z);
        c1516z.m3256g().close();
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: e */
    public final void mo2374e() {
        this.f5314c.flush();
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: f */
    public final void mo2375f(C1497g c1497g) {
        int i8;
        C1516z c1516z;
        AbstractC5444k.m9028h(c1497g, "request");
        if (this.f5315d != null) {
            return;
        }
        boolean z8 = true;
        boolean z9 = ((AbstractC12474H) c1497g.f5257e) != null;
        C12503x c12503x = (C12503x) c1497g.f5255c;
        ArrayList arrayList = new ArrayList(c12503x.size() + 4);
        arrayList.add(new C1492b(C1492b.f5224f, (String) c1497g.f5256d));
        C3591m c3591m = C1492b.f5225g;
        C12505z c12505z = (C12505z) c1497g.f5254b;
        AbstractC5444k.m9028h(c12505z, "url");
        String m19787b = c12505z.m19787b();
        String m19789d = c12505z.m19789d();
        if (m19789d != null) {
            m19787b = m19787b + '?' + m19789d;
        }
        arrayList.add(new C1492b(c3591m, m19787b));
        String m19768a = ((C12503x) c1497g.f5255c).m19768a("Host");
        if (m19768a != null) {
            arrayList.add(new C1492b(C1492b.f5227i, m19768a));
        }
        arrayList.add(new C1492b(C1492b.f5226h, c12505z.f52732a));
        int size = c12503x.size();
        for (int i9 = 0; i9 < size; i9++) {
            String m19769h = c12503x.m19769h(i9);
            Locale locale = Locale.US;
            String m516q = AbstractC0203L.m516q(locale, "US", m19769h, locale, "this as java.lang.String).toLowerCase(locale)");
            if (!f5310g.contains(m516q) || (m516q.equals("te") && AbstractC5444k.m9023c(c12503x.m19772l(i9), "trailers"))) {
                arrayList.add(new C1492b(m516q, c12503x.m19772l(i9)));
            }
        }
        C1508r c1508r = this.f5314c;
        c1508r.getClass();
        boolean z10 = !z9;
        synchronized (c1508r.f5293I) {
            synchronized (c1508r) {
                try {
                    if (c1508r.f5300q > 1073741823) {
                        c1508r.m3235l(8);
                    }
                    if (c1508r.f5301r) {
                        throw new C1491a();
                    }
                    i8 = c1508r.f5300q;
                    c1508r.f5300q = i8 + 2;
                    c1516z = new C1516z(i8, c1508r, z10, false, null);
                    if (z9 && c1508r.f5290F < c1508r.f5291G && c1516z.f5343e < c1516z.f5344f) {
                        z8 = false;
                    }
                    if (c1516z.m3258i()) {
                        c1508r.f5297n.put(Integer.valueOf(i8), c1516z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c1508r.f5293I.m3188l(i8, arrayList, z10);
        }
        if (z8) {
            c1508r.f5293I.flush();
        }
        this.f5315d = c1516z;
        if (this.f5317f) {
            C1516z c1516z2 = this.f5315d;
            AbstractC5444k.m9025e(c1516z2);
            c1516z2.m3254e(9);
            throw new IOException("Canceled");
        }
        C1516z c1516z3 = this.f5315d;
        AbstractC5444k.m9025e(c1516z3);
        C1515y c1515y = c1516z3.f5349k;
        long j8 = this.f5313b.f3973g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c1515y.mo6610g(j8, timeUnit);
        C1516z c1516z4 = this.f5315d;
        AbstractC5444k.m9025e(c1516z4);
        c1516z4.f5350l.mo6610g(this.f5313b.f3974h, timeUnit);
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: g */
    public final C12475I mo2376g(boolean z8) {
        C12503x c12503x;
        C1516z c1516z = this.f5315d;
        if (c1516z == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (c1516z) {
            c1516z.f5349k.m6636i();
            while (c1516z.f5345g.isEmpty() && c1516z.f5351m == 0) {
                try {
                    c1516z.m3261l();
                } catch (Throwable th) {
                    c1516z.f5349k.m3249l();
                    throw th;
                }
            }
            c1516z.f5349k.m3249l();
            if (c1516z.f5345g.isEmpty()) {
                IOException iOException = c1516z.f5352n;
                if (iOException != null) {
                    throw iOException;
                }
                int i8 = c1516z.f5351m;
                AbstractC5147m.m8454y(i8);
                throw new C1490F(i8);
            }
            Object removeFirst = c1516z.f5345g.removeFirst();
            AbstractC5444k.m9027g(removeFirst, "headersQueue.removeFirst()");
            c12503x = (C12503x) removeFirst;
        }
        EnumC12471E enumC12471E = this.f5316e;
        AbstractC5444k.m9028h(enumC12471E, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = c12503x.size();
        C0698o0 c0698o0 = null;
        for (int i9 = 0; i9 < size; i9++) {
            String m19769h = c12503x.m19769h(i9);
            String m19772l = c12503x.m19772l(i9);
            if (AbstractC5444k.m9023c(m19769h, ":status")) {
                c0698o0 = AbstractC12295c.m19514I("HTTP/1.1 " + m19772l);
            } else if (!f5311h.contains(m19769h)) {
                AbstractC5444k.m9028h(m19769h, "name");
                AbstractC5444k.m9028h(m19772l, "value");
                arrayList.add(m19769h);
                arrayList.add(AbstractC7049p.m12333E1(m19772l).toString());
            }
        }
        if (c0698o0 == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C12475I c12475i = new C12475I();
        c12475i.f52588b = enumC12471E;
        c12475i.f52589c = c0698o0.f2457n;
        c12475i.f52590d = (String) c0698o0.f2459p;
        c12475i.m19736c(new C12503x((String[]) arrayList.toArray(new String[0])));
        if (z8 && c12475i.f52589c == 100) {
            return null;
        }
        return c12475i;
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: h */
    public final C0940m mo2377h() {
        return this.f5312a;
    }
}
