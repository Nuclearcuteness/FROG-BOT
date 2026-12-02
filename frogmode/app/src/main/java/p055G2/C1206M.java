package p055G2;

import android.os.SystemClock;
import p003A2.RunnableC0045N;
import p064H2.C1426f;
import p095L.C2770w;
import p172U1.AbstractC4668T;
import p172U1.C4657H0;
import p172U1.C4709r;
import p172U1.C4711s;
import p189W0.C5197k;
import p199X1.AbstractC5617G;

/* renamed from: G2.M */
/* loaded from: classes3.dex */
public final class C1206M {

    /* renamed from: a */
    public final C2770w f4151a;

    /* renamed from: b */
    public final C1200G f4152b;

    /* renamed from: k */
    public long f4161k;

    /* renamed from: c */
    public final C1199F f4153c = new C1199F();

    /* renamed from: d */
    public final C1426f f4154d = new C1426f();

    /* renamed from: e */
    public final C1426f f4155e = new C1426f();

    /* renamed from: f */
    public final C5197k f4156f = new C5197k(1, (byte) 0);

    /* renamed from: g */
    public long f4157g = -9223372036854775807L;

    /* renamed from: j */
    public C4657H0 f4160j = C4657H0.f18078d;

    /* renamed from: h */
    public long f4158h = -9223372036854775807L;

    /* renamed from: i */
    public long f4159i = -9223372036854775807L;

    public C1206M(C2770w c2770w, C1200G c1200g) {
        this.f4151a = c2770w;
        this.f4152b = c1200g;
    }

    /* renamed from: a */
    public final void m2485a(long j8, long j9) {
        while (true) {
            C5197k c5197k = this.f4156f;
            if (c5197k.f20936d == 0) {
                return;
            }
            long m8678f = c5197k.m8678f();
            Long l8 = (Long) this.f4155e.m3125r(m8678f);
            C1200G c1200g = this.f4152b;
            if (l8 != null && l8.longValue() != this.f4161k) {
                this.f4161k = l8.longValue();
                c1200g.m2446f(2);
            }
            long j10 = this.f4161k;
            C1199F c1199f = this.f4153c;
            int m2441a = this.f4152b.m2441a(m8678f, j8, j9, j10, false, false, c1199f);
            final C2770w c2770w = this.f4151a;
            C1220e c1220e = (C1220e) c2770w.f9799o;
            if (m2441a == 0 || m2441a == 1) {
                this.f4158h = m8678f;
                boolean z8 = m2441a == 0;
                long m8681i = c5197k.m8681i();
                C4657H0 c4657h0 = (C4657H0) this.f4154d.m3125r(m8681i);
                if (c4657h0 != null && !c4657h0.equals(C4657H0.f18078d) && !c4657h0.equals(this.f4160j)) {
                    this.f4160j = c4657h0;
                    C4709r c4709r = new C4709r();
                    c4709r.f18487t = c4657h0.f18082a;
                    c4709r.f18488u = c4657h0.f18083b;
                    c4709r.f18480m = AbstractC4668T.m7742q("video/raw");
                    c2770w.f9798n = new C4711s(c4709r);
                    c1220e.f4190t.execute(new RunnableC0045N(c2770w, 3, c4657h0));
                }
                long nanoTime = z8 ? System.nanoTime() : c1199f.f4108b;
                boolean z9 = c1200g.f4113e != 3;
                c1200g.f4113e = 3;
                c1200g.f4120l.getClass();
                c1200g.f4115g = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
                if (z9 && c1220e.f4186p != null) {
                    final int i8 = 0;
                    c1220e.f4190t.execute(new Runnable() { // from class: G2.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i8) {
                                case 0:
                                    ((C1220e) c2770w.f9799o).f4189s.mo1071f();
                                    break;
                                default:
                                    ((C1220e) c2770w.f9799o).f4189s.mo1075j();
                                    break;
                            }
                        }
                    });
                }
                C4711s c4711s = (C4711s) c2770w.f9798n;
                c1220e.f4191u.mo2440j(m8681i, nanoTime, c4711s == null ? new C4711s(new C4709r()) : c4711s, null);
                ((InterfaceC1213U) c1220e.f4185o.remove()).mo2496a(nanoTime);
            } else if (m2441a == 2 || m2441a == 3) {
                this.f4158h = m8678f;
                c5197k.m8681i();
                final int i9 = 1;
                c1220e.f4190t.execute(new Runnable() { // from class: G2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                ((C1220e) c2770w.f9799o).f4189s.mo1071f();
                                break;
                            default:
                                ((C1220e) c2770w.f9799o).f4189s.mo1075j();
                                break;
                        }
                    }
                });
                ((InterfaceC1213U) c1220e.f4185o.remove()).mo2497b();
            } else {
                if (m2441a != 4) {
                    if (m2441a != 5) {
                        throw new IllegalStateException(String.valueOf(m2441a));
                    }
                    return;
                }
                this.f4158h = m8678f;
            }
        }
    }
}
