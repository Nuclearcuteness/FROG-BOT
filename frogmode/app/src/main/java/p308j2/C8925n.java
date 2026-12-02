package p308j2;

import android.os.Handler;
import p003A2.C0078k0;
import p003A2.C0086o0;
import p037E2.C0723e;
import p072I2.C1723H;
import p072I2.InterfaceC1724I;
import p148R2.C3752a;
import p165T2.C4484a;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4711s;
import p172U1.InterfaceC4691i;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p403u3.C11272S;

/* renamed from: j2.n */
/* loaded from: classes3.dex */
public final class C8925n implements InterfaceC1724I {

    /* renamed from: a */
    public final C0086o0 f37377a;

    /* renamed from: b */
    public final C11272S f37378b = new C11272S(27, false);

    /* renamed from: c */
    public final C3752a f37379c = new C3752a(1);

    /* renamed from: d */
    public long f37380d = -9223372036854775807L;

    /* renamed from: e */
    public final /* synthetic */ C8926o f37381e;

    public C8925n(C8926o c8926o, C0723e c0723e) {
        this.f37381e = c8926o;
        this.f37377a = new C0086o0(c0723e, null, null);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: a */
    public final int mo293a(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        return mo297e(interfaceC4691i, i8, z8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: b */
    public final void mo294b(long j8, int i8, int i9, int i10, C1723H c1723h) {
        long m301i;
        long j9;
        this.f37377a.mo294b(j8, i8, i9, i10, c1723h);
        while (this.f37377a.m316x(false)) {
            C3752a c3752a = this.f37379c;
            c3752a.mo12234f();
            if (this.f37377a.m286C(this.f37378b, c3752a, 0, false) == -4) {
                c3752a.m12237i();
            } else {
                c3752a = null;
            }
            if (c3752a != null) {
                long j10 = c3752a.f27788s;
                C4667S m8121m = this.f37381e.f37384o.m8121m(c3752a);
                if (m8121m != null) {
                    C4484a c4484a = (C4484a) m8121m.f18235a[0];
                    String str = c4484a.f17366a;
                    String str2 = c4484a.f17367b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j9 = AbstractC5617G.m9280Y(AbstractC5617G.m9311q(c4484a.f17370e));
                        } catch (C4670V unused) {
                            j9 = -9223372036854775807L;
                        }
                        if (j9 != -9223372036854775807L) {
                            C8924m c8924m = new C8924m(j10, j9);
                            Handler handler = this.f37381e.f37385p;
                            handler.sendMessage(handler.obtainMessage(1, c8924m));
                        }
                    }
                }
            }
        }
        C0086o0 c0086o0 = this.f37377a;
        C0078k0 c0078k0 = c0086o0.f302a;
        synchronized (c0086o0) {
            int i11 = c0086o0.f320s;
            m301i = i11 == 0 ? -1L : c0086o0.m301i(i11);
        }
        c0078k0.m279b(m301i);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: c */
    public final void mo295c(C5642y c5642y, int i8, int i9) {
        C0086o0 c0086o0 = this.f37377a;
        c0086o0.getClass();
        c0086o0.mo295c(c5642y, i8, 0);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: d */
    public final void mo296d(int i8, C5642y c5642y) {
        mo295c(c5642y, i8, 0);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: e */
    public final int mo297e(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        C0086o0 c0086o0 = this.f37377a;
        c0086o0.getClass();
        return c0086o0.mo297e(interfaceC4691i, i8, z8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: f */
    public final void mo298f(C4711s c4711s) {
        this.f37377a.mo298f(c4711s);
    }
}
