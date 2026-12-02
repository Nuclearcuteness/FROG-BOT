package p003A2;

import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p058G5.C1300c;
import p070I0.C1557L0;
import p072I2.C1741m;
import p072I2.InterfaceC1746r;
import p101L5.C2967i;
import p125O4.C3317Q2;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4650E;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4658I;
import p172U1.C4661L;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4709r;
import p172U1.C4711s;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p225a2.InterfaceC5883g;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p335m2.C10127h;
import p395t2.AbstractC10980c;
import p403u3.C11272S;

/* renamed from: A2.u */
/* loaded from: classes3.dex */
public final class C0097u implements InterfaceC0049S {

    /* renamed from: a */
    public final C0093s f361a;

    /* renamed from: b */
    public final InterfaceC5883g f362b;

    /* renamed from: c */
    public C5429g f363c;

    /* renamed from: d */
    public C3317Q2 f364d;

    /* renamed from: e */
    public final long f365e;

    /* renamed from: f */
    public final long f366f;

    /* renamed from: g */
    public final long f367g;

    /* renamed from: h */
    public final float f368h;

    /* renamed from: i */
    public final float f369i;

    /* renamed from: j */
    public boolean f370j;

    public C0097u(Context context, C1741m c1741m) {
        this(new C11272S(context, 22), c1741m);
    }

    /* renamed from: a */
    public static InterfaceC0038G m334a(Class cls, InterfaceC5883g interfaceC5883g) {
        try {
            return (InterfaceC0038G) cls.getConstructor(InterfaceC5883g.class).newInstance(interfaceC5883g);
        } catch (Exception e3) {
            throw new IllegalStateException(e3);
        }
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: b */
    public final InterfaceC0038G mo78b() {
        C0093s c0093s = this.f361a;
        c0093s.getClass();
        ((InterfaceC1746r) c0093s.f337b).mo182b();
        return this;
    }

    /* renamed from: c */
    public final C0097u m335c(AbstractC10980c abstractC10980c) {
        AbstractC3489c.m6424D(abstractC10980c, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        C0093s c0093s = this.f361a;
        c0093s.getClass();
        Iterator it = ((HashMap) c0093s.f339d).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC0038G) it.next()).mo81g(abstractC10980c);
        }
        return this;
    }

    /* renamed from: d */
    public final C0097u m336d(C3317Q2 c3317q2) {
        AbstractC3489c.m6424D(c3317q2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f364d = c3317q2;
        C0093s c0093s = this.f361a;
        c0093s.f342g = c3317q2;
        Iterator it = ((HashMap) c0093s.f339d).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC0038G) it.next()).mo83i(c3317q2);
        }
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: e */
    public final InterfaceC0038G mo79e(C5429g c5429g) {
        this.f363c = c5429g;
        C0093s c0093s = this.f361a;
        c0093s.f341f = c5429g;
        ((InterfaceC1746r) c0093s.f337b).mo185e(c5429g);
        Iterator it = ((HashMap) c0093s.f339d).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC0038G) it.next()).mo79e(c5429g);
        }
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: f */
    public final InterfaceC0038G mo80f(boolean z8) {
        this.f370j = z8;
        C0093s c0093s = this.f361a;
        c0093s.f336a = z8;
        ((InterfaceC1746r) c0093s.f337b).mo191k(z8);
        Iterator it = ((HashMap) c0093s.f339d).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC0038G) it.next()).mo80f(z8);
        }
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ InterfaceC0038G mo81g(AbstractC10980c abstractC10980c) {
        m335c(abstractC10980c);
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: h */
    public final AbstractC0057a mo82h(C4662M c4662m) {
        C4656H c4656h;
        C4662M c4662m2 = c4662m;
        int i8 = 0;
        c4662m2.f18121b.getClass();
        String scheme = c4662m2.f18121b.f18070a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(c4662m2.f18121b.f18071b, "application/x-image-uri")) {
            long j8 = c4662m2.f18121b.f18077h;
            String str = AbstractC5617G.f22445a;
            throw null;
        }
        C4656H c4656h2 = c4662m2.f18121b;
        int m9268M = AbstractC5617G.m9268M(c4656h2.f18070a, c4656h2.f18071b);
        if (c4662m2.f18121b.f18077h != -9223372036854775807L) {
            InterfaceC1746r interfaceC1746r = (InterfaceC1746r) this.f361a.f337b;
            if (interfaceC1746r instanceof C1741m) {
                C1741m c1741m = (C1741m) interfaceC1746r;
                synchronized (c1741m) {
                    c1741m.f6234p = 1;
                }
            }
        }
        try {
            InterfaceC0038G m323a = this.f361a.m323a(m9268M);
            C4652F m7695a = c4662m2.f18122c.m7695a();
            C4654G c4654g = c4662m2.f18122c;
            if (c4654g.f18057a == -9223372036854775807L) {
                m7695a.f18046a = this.f365e;
            }
            if (c4654g.f18060d == -3.4028235E38f) {
                m7695a.f18049d = this.f368h;
            }
            if (c4654g.f18061e == -3.4028235E38f) {
                m7695a.f18050e = this.f369i;
            }
            if (c4654g.f18058b == -9223372036854775807L) {
                m7695a.f18047b = this.f366f;
            }
            if (c4654g.f18059c == -9223372036854775807L) {
                m7695a.f18048c = this.f367g;
            }
            C4654G c4654g2 = new C4654G(m7695a);
            if (!c4654g2.equals(c4662m2.f18122c)) {
                C1300c m7714a = c4662m2.m7714a();
                m7714a.f4455l = c4654g2.m7695a();
                c4662m2 = m7714a.m2680a();
            }
            AbstractC0057a mo82h = m323a.mo82h(c4662m2);
            AbstractC8318Q abstractC8318Q = c4662m2.f18121b.f18076g;
            if (!abstractC8318Q.isEmpty()) {
                AbstractC0057a[] abstractC0057aArr = new AbstractC0057a[abstractC8318Q.size() + 1];
                abstractC0057aArr[0] = mo82h;
                int i9 = 0;
                while (i9 < abstractC8318Q.size()) {
                    if (this.f370j) {
                        C4709r c4709r = new C4709r();
                        c4709r.f18480m = AbstractC4668T.m7742q(((C4661L) abstractC8318Q.get(i9)).f18107b);
                        c4709r.f18471d = ((C4661L) abstractC8318Q.get(i9)).f18108c;
                        c4709r.f18472e = ((C4661L) abstractC8318Q.get(i9)).f18109d;
                        c4709r.f18473f = ((C4661L) abstractC8318Q.get(i9)).f18110e;
                        c4709r.f18469b = ((C4661L) abstractC8318Q.get(i9)).f18111f;
                        c4709r.f18468a = ((C4661L) abstractC8318Q.get(i9)).f18112g;
                        C4711s c4711s = new C4711s(c4709r);
                        C0087p c0087p = new C0087p(this, i8, c4711s);
                        InterfaceC5883g interfaceC5883g = this.f362b;
                        C0070g0 c0070g0 = new C0070g0(i8, c0087p);
                        C10127h c10127h = new C10127h(i8);
                        C2967i c2967i = new C2967i(8);
                        if (this.f363c.mo8988j(c4711s)) {
                            C4709r m7810a = c4711s.m7810a();
                            m7810a.f18480m = AbstractC4668T.m7742q("application/x-media3-cues");
                            m7810a.f18477j = c4711s.f18564n;
                            m7810a.f18464K = this.f363c.mo8996v(c4711s);
                            c4711s = new C4711s(m7810a);
                        }
                        C4711s c4711s2 = c4711s;
                        C3317Q2 c3317q2 = this.f364d;
                        C2967i c2967i2 = c3317q2 != null ? c3317q2 : c2967i;
                        int i10 = i9 + 1;
                        String uri = ((C4661L) abstractC8318Q.get(i9)).f18106a.toString();
                        C4644B c4644b = new C4644B();
                        C1557L0 c1557l0 = new C1557L0();
                        List list = Collections.EMPTY_LIST;
                        C8354n0 c8354n0 = C8354n0.f35980q;
                        C4652F c4652f = new C4652F();
                        C4658I c4658i = C4658I.f18085d;
                        Uri parse = uri == null ? null : Uri.parse(uri);
                        AbstractC3489c.m6426F(((Uri) c1557l0.f5498e) == null || ((UUID) c1557l0.f5497d) != null);
                        if (parse != null) {
                            c4656h = new C4656H(parse, null, ((UUID) c1557l0.f5497d) != null ? new C4650E(c1557l0) : null, null, list, null, c8354n0, -9223372036854775807L);
                        } else {
                            c4656h = null;
                        }
                        C4662M c4662m3 = new C4662M("", new C4648D(c4644b), c4656h, new C4654G(c4652f), C4665P.f18163K, c4658i);
                        c4656h.getClass();
                        abstractC0057aArr[i10] = new C0074i0(c4662m3, interfaceC5883g, c0070g0, c10127h.mo16230f(c4662m3), c2967i2, 1048576, c4711s2);
                    } else {
                        InterfaceC5883g interfaceC5883g2 = this.f362b;
                        interfaceC5883g2.getClass();
                        C2967i c2967i3 = new C2967i(8);
                        C3317Q2 c3317q22 = this.f364d;
                        if (c3317q22 != null) {
                            c2967i3 = c3317q22;
                        }
                        abstractC0057aArr[i9 + 1] = new C0104x0((C4661L) abstractC8318Q.get(i9), interfaceC5883g2, c2967i3);
                    }
                    i9++;
                    i8 = 0;
                }
                mo82h = new C0054X(abstractC0057aArr);
            }
            C4648D c4648d = c4662m2.f18124e;
            if (c4648d.f18021b != 0 || c4648d.f18023d != Long.MIN_VALUE || c4648d.f18025f) {
                C0067f c0067f = new C0067f(mo82h);
                C4648D c4648d2 = c4662m2.f18124e;
                long j9 = c4648d2.f18021b;
                AbstractC3489c.m6489z(j9 >= 0);
                AbstractC3489c.m6426F(!c0067f.f225h);
                c0067f.f219b = j9;
                long j10 = c4648d2.f18023d;
                AbstractC3489c.m6426F(!c0067f.f225h);
                c0067f.f220c = j10;
                boolean z8 = !c4648d2.f18026g;
                AbstractC3489c.m6426F(!c0067f.f225h);
                c0067f.f221d = z8;
                boolean z9 = c4648d2.f18024e;
                AbstractC3489c.m6426F(!c0067f.f225h);
                c0067f.f222e = z9;
                boolean z10 = c4648d2.f18025f;
                AbstractC3489c.m6426F(!c0067f.f225h);
                c0067f.f223f = z10;
                boolean z11 = c4648d2.f18027h;
                AbstractC3489c.m6426F(!c0067f.f225h);
                c0067f.f224g = z11;
                c0067f.f225h = true;
                mo82h = new C0073i(c0067f);
            }
            c4662m2.f18121b.getClass();
            if (c4662m2.f18121b.f18073d == null) {
                return mo82h;
            }
            AbstractC5622e.m9364k("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return mo82h;
        } catch (ClassNotFoundException e3) {
            throw new IllegalStateException(e3);
        }
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ InterfaceC0038G mo83i(C3317Q2 c3317q2) {
        m336d(c3317q2);
        return this;
    }

    public C0097u(InterfaceC5883g interfaceC5883g) {
        this(interfaceC5883g, new C1741m());
    }

    public C0097u(InterfaceC5883g interfaceC5883g, InterfaceC1746r interfaceC1746r) {
        this.f362b = interfaceC5883g;
        C5429g c5429g = new C5429g(15);
        this.f363c = c5429g;
        C0093s c0093s = new C0093s(interfaceC1746r, c5429g);
        this.f361a = c0093s;
        if (interfaceC5883g != ((InterfaceC5883g) c0093s.f340e)) {
            c0093s.f340e = interfaceC5883g;
            ((HashMap) c0093s.f338c).clear();
            ((HashMap) c0093s.f339d).clear();
        }
        this.f365e = -9223372036854775807L;
        this.f366f = -9223372036854775807L;
        this.f367g = -9223372036854775807L;
        this.f368h = -3.4028235E38f;
        this.f369i = -3.4028235E38f;
        this.f370j = true;
    }
}
