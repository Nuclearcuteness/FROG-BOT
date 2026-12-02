package p308j2;

import android.net.Uri;
import java.io.IOException;
import p003A2.C0047P;
import p003A2.C0052V;
import p003A2.C0105y;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.C0737s;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p037E2.InterfaceC0735q;
import p046F2.AbstractC1061b;
import p153R7.AbstractC4002a;
import p172U1.C4670V;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p225a2.C5872G;
import p304j$.util.Objects;
import p317k2.C8974c;
import p317k2.C8991t;

/* renamed from: j2.d */
/* loaded from: classes3.dex */
public final class C8915d implements InterfaceC0728j, InterfaceC0735q {

    /* renamed from: m */
    public final /* synthetic */ int f37297m;

    /* renamed from: n */
    public final /* synthetic */ C8918g f37298n;

    public /* synthetic */ C8915d(C8918g c8918g, int i8) {
        this.f37297m = i8;
        this.f37298n = c8918g;
    }

    /* renamed from: b */
    private final /* synthetic */ void m14865b(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
    }

    /* renamed from: a */
    public void m14866a() {
        long j8;
        C8918g c8918g = this.f37298n;
        synchronized (AbstractC1061b.f3742b) {
            try {
                j8 = AbstractC1061b.f3743c ? AbstractC1061b.f3744d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        c8918g.f37333X = j8;
        c8918g.m14870C(true);
    }

    @Override // p037E2.InterfaceC0735q
    /* renamed from: c */
    public void mo1596c() {
        C8918g c8918g = this.f37298n;
        c8918g.f37322M.mo1596c();
        C0052V c0052v = c8918g.f37324O;
        if (c0052v != null) {
            throw c0052v;
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        switch (this.f37297m) {
            case 2:
                C0737s c0737s = (C0737s) interfaceC0730l;
                C8918g c8918g = this.f37298n;
                c8918g.getClass();
                long j10 = c0737s.f2572m;
                C5872G c5872g = c0737s.f2575p;
                C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
                long mo5258C = c8918g.f37343y.mo5258C(new C0047P(c0105y, iOException, i8, 3));
                C0727i c0727i = mo5258C == -9223372036854775807L ? C0734p.f2568r : new C0727i(0, mo5258C, false);
                c8918g.f37312C.m122t(c0105y, c0737s.f2574o, iOException, !c0727i.m1591a());
                return c0727i;
            default:
                C0737s c0737s2 = (C0737s) interfaceC0730l;
                C8918g c8918g2 = this.f37298n;
                c8918g2.getClass();
                long j11 = c0737s2.f2572m;
                C5872G c5872g2 = c0737s2.f2575p;
                c8918g2.f37312C.m122t(new C0105y(c5872g2.f23125o, j9, c5872g2.f23124n), c0737s2.f2574o, iOException, true);
                c8918g2.f37343y.getClass();
                c8918g2.m14869B(iOException);
                return C0734p.f2567q;
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        long j10;
        switch (this.f37297m) {
            case 2:
                C0737s c0737s = (C0737s) interfaceC0730l;
                C8918g c8918g = this.f37298n;
                c8918g.getClass();
                long j11 = c0737s.f2572m;
                C5872G c5872g = c0737s.f2575p;
                C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
                c8918g.f37343y.getClass();
                c8918g.f37312C.m119q(c0105y, c0737s.f2574o);
                C8974c c8974c = (C8974c) c0737s.f2577r;
                C8974c c8974c2 = c8918g.f37329T;
                int size = c8974c2 == null ? 0 : c8974c2.f37579m.size();
                long j12 = c8974c.m15050b(0).f37600b;
                int i8 = 0;
                while (i8 < size && c8918g.f37329T.m15050b(i8).f37600b < j12) {
                    i8++;
                }
                if (c8974c.f37570d) {
                    if (size - i8 > c8974c.f37579m.size()) {
                        AbstractC5622e.m9364k("DashMediaSource", "Loaded out of sync manifest");
                    } else {
                        long j13 = c8918g.f37335Z;
                        j10 = -9223372036854775807L;
                        if (j13 == -9223372036854775807L || c8974c.f37574h * 1000 > j13) {
                            c8918g.f37334Y = 0;
                        } else {
                            AbstractC5622e.m9364k("DashMediaSource", "Loaded stale dynamic manifest: " + c8974c.f37574h + ", " + c8918g.f37335Z);
                        }
                    }
                    int i9 = c8918g.f37334Y;
                    c8918g.f37334Y = i9 + 1;
                    if (i9 < c8918g.f37343y.m5261z(c0737s.f2574o)) {
                        c8918g.f37325P.postDelayed(c8918g.f37317H, Math.min((c8918g.f37334Y - 1) * 1000, 5000));
                        return;
                    } else {
                        c8918g.f37324O = new C0052V();
                        return;
                    }
                }
                j10 = -9223372036854775807L;
                c8918g.f37329T = c8974c;
                c8918g.f37330U = c8974c.f37570d & c8918g.f37330U;
                c8918g.f37331V = j8 - j9;
                c8918g.f37332W = j8;
                c8918g.f37336a0 += i8;
                synchronized (c8918g.f37315F) {
                    if (c0737s.f2573n.f23179a.equals(c8918g.f37327R)) {
                        Uri uri = c8918g.f37329T.f37577k;
                        if (uri == null) {
                            uri = AbstractC4002a.m7154E(c0737s.f2575p.f23125o);
                        }
                        c8918g.f37327R = uri;
                    }
                }
                C8974c c8974c3 = c8918g.f37329T;
                if (!c8974c3.f37570d || c8918g.f37333X != j10) {
                    c8918g.m14870C(true);
                    return;
                }
                C8991t c8991t = c8974c3.f37575i;
                if (c8991t == null) {
                    c8918g.m14872z();
                    return;
                }
                String str = (String) c8991t.f37638n;
                if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    try {
                        c8918g.f37333X = AbstractC5617G.m9280Y((String) c8991t.f37639o) - c8918g.f37332W;
                        c8918g.m14870C(true);
                        return;
                    } catch (C4670V e3) {
                        c8918g.m14869B(e3);
                        return;
                    }
                }
                if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                    c8918g.f37322M.m1599f(new C0737s(c8918g.f37321L, Uri.parse((String) c8991t.f37639o), 5, new C8917f()), new C8915d(c8918g, 4), 1);
                    return;
                }
                if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                    c8918g.f37322M.m1599f(new C0737s(c8918g.f37321L, Uri.parse((String) c8991t.f37639o), 5, new C5429g(25)), new C8915d(c8918g, 4), 1);
                    return;
                } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                    c8918g.m14872z();
                    return;
                } else {
                    c8918g.m14869B(new IOException("Unsupported UTC timing scheme"));
                    return;
                }
            default:
                C0737s c0737s2 = (C0737s) interfaceC0730l;
                C8918g c8918g2 = this.f37298n;
                c8918g2.getClass();
                long j14 = c0737s2.f2572m;
                C5872G c5872g2 = c0737s2.f2575p;
                C0105y c0105y2 = new C0105y(c5872g2.f23125o, j9, c5872g2.f23124n);
                c8918g2.f37343y.getClass();
                c8918g2.f37312C.m119q(c0105y2, c0737s2.f2574o);
                c8918g2.f37333X = ((Long) c0737s2.f2577r).longValue() - j8;
                c8918g2.m14870C(true);
                return;
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        C0105y c0105y;
        switch (this.f37297m) {
            case 2:
                C0737s c0737s = (C0737s) interfaceC0730l;
                C8918g c8918g = this.f37298n;
                c8918g.getClass();
                if (i8 == 0) {
                    long j10 = c0737s.f2572m;
                    c0105y = new C0105y(c0737s.f2573n);
                } else {
                    long j11 = c0737s.f2572m;
                    C5872G c5872g = c0737s.f2575p;
                    c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
                }
                c8918g.f37312C.m124v(c0105y, c0737s.f2574o, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i8);
                break;
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        switch (this.f37297m) {
            case 2:
                this.f37298n.m14868A((C0737s) interfaceC0730l, j9);
                break;
            default:
                this.f37298n.m14868A((C0737s) interfaceC0730l, j9);
                break;
        }
    }
}
