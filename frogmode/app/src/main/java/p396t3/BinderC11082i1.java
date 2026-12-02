package p396t3;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p003A2.C0064d0;
import p003A2.C0070g0;
import p003A2.C0087p;
import p129P.AbstractC3489c;
import p133P4.RunnableC3522m;
import p159S4.C4115U0;
import p164T1.C4472b;
import p164T1.C4474d;
import p164T1.C4475e;
import p164T1.C4476f;
import p164T1.C4477g;
import p164T1.C4478h;
import p172U1.AbstractC4686f0;
import p172U1.BinderC4685f;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4673Y;
import p172U1.C4681d;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4716u0;
import p172U1.C4718v0;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.InterfaceC5627j;
import p271f3.C7170n;
import p279g2.C7462t;
import p279g2.C7468w;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8310I;
import p301i6.C8316O;
import p301i6.C8352m0;
import p320k5.C9091K6;
import p339m6.C10162B;
import p339m6.C10173M;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p384s.C10825e;
import p403u3.C11274U;
import p403u3.C11277X;

/* renamed from: t3.i1 */
/* loaded from: classes3.dex */
public final class BinderC11082i1 extends Binder implements InterfaceC11095n {

    /* renamed from: j */
    public static final /* synthetic */ int f47107j = 0;

    /* renamed from: e */
    public final WeakReference f47108e;

    /* renamed from: f */
    public final C0064d0 f47109f;

    /* renamed from: g */
    public final Set f47110g;

    /* renamed from: h */
    public C8352m0 f47111h;

    /* renamed from: i */
    public int f47112i;

    public BinderC11082i1(C11008B0 c11008b0) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.f47108e = new WeakReference(c11008b0);
        this.f47109f = new C0064d0(c11008b0);
        this.f47110g = Collections.synchronizedSet(new HashSet());
        this.f47111h = C8352m0.f35968u;
    }

    /* renamed from: P1 */
    public static InterfaceFutureC10167G m18224P1(C11008B0 c11008b0, C11114t0 c11114t0, int i8, InterfaceC11079h1 interfaceC11079h1, InterfaceC5627j interfaceC5627j) {
        if (c11008b0.m18003k()) {
            return C10162B.f43500n;
        }
        InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) interfaceC11079h1.mo319f(c11008b0, c11114t0, i8);
        C10173M c10173m = new C10173M();
        interfaceFutureC10167G.mo11832c(new RunnableC3522m(c11008b0, c10173m, interfaceC5627j, interfaceFutureC10167G, 9), EnumC10198w.f43564m);
        return c10173m;
    }

    /* renamed from: T1 */
    public static void m18225T1(C11008B0 c11008b0, C11114t0 c11114t0, int i8, C11124w1 c11124w1) {
        try {
            InterfaceC11111s0 interfaceC11111s0 = c11114t0.f47312e;
            AbstractC3489c.m6427G(interfaceC11111s0);
            interfaceC11111s0.mo15113h(i8, c11124w1);
            c11008b0.f46790c.m18396a(true, true);
        } catch (RemoteException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Failed to send result to controller " + c11114t0, e3);
        }
    }

    /* renamed from: U1 */
    public static C11053Y0 m18226U1(InterfaceC5627j interfaceC5627j) {
        return new C11053Y0(0, new C11053Y0(1, interfaceC5627j));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: A0 */
    public final void mo18227A0(InterfaceC11089l interfaceC11089l, int i8, final int i9, final int i10, final int i11) {
        if (interfaceC11089l == null || i9 < 0 || i10 < i9 || i11 < 0) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 20, m18226U1(new InterfaceC5627j() { // from class: t3.V0
            @Override // p199X1.InterfaceC5627j
            public final void accept(Object obj) {
                ((C11100o1) obj).mo5721l0(i9, i10, i11);
            }
        }));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: B1 */
    public final void mo18228B1(InterfaceC11089l interfaceC11089l, int i8, int i9, Bundle bundle) {
        if (interfaceC11089l == null || bundle == null || i9 < 0) {
            return;
        }
        try {
            int i10 = 1;
            m18245R1(interfaceC11089l, i8, 20, new C11061b1(new C0087p(new C4472b(i10, C4662M.m7713b(bundle)), 29, new C11043T0(this, i9, i10)), 1));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: C1 */
    public final void mo18229C1(InterfaceC11089l interfaceC11089l, int i8, final long j8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 5, m18226U1(new InterfaceC5627j() { // from class: t3.X0
            @Override // p199X1.InterfaceC5627j
            public final void accept(Object obj) {
                ((C11100o1) obj).mo5720l(j8);
            }
        }));
    }

    /* renamed from: D0 */
    public final C11094m1 m18230D0(C11094m1 c11094m1) {
        AbstractC8318Q abstractC8318Q = c11094m1.f47203D.f18708a;
        AbstractC8367u.m13979g(4, "initialCapacity");
        C8310I c8310i = new C8310I(4, 11);
        int i8 = 0;
        Object[] objArr = new Object[4];
        int i9 = 0;
        while (i8 < abstractC8318Q.size()) {
            C4720w0 c4720w0 = (C4720w0) abstractC8318Q.get(i8);
            C4708q0 c4708q0 = c4720w0.f18698b;
            String str = (String) this.f47111h.get(c4708q0);
            if (str == null) {
                StringBuilder sb = new StringBuilder();
                int i10 = this.f47112i;
                this.f47112i = i10 + 1;
                String str2 = AbstractC5617G.f22445a;
                sb.append(Integer.toString(i10, 36));
                sb.append("-");
                sb.append(c4708q0.f18450b);
                str = sb.toString();
            }
            c8310i.m13900L(c4708q0, str);
            C4720w0 c4720w02 = new C4720w0(new C4708q0(str, c4720w0.f18698b.f18452d), c4720w0.f18699c, c4720w0.f18700d, c4720w0.f18701e);
            int i11 = i9 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i11);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i9] = c4720w02;
            i8++;
            i9 = i11;
        }
        this.f47111h = c8310i.mo106c();
        C11094m1 m18301b = c11094m1.m18301b(new C4722x0(AbstractC8318Q.m13920n(i9, objArr)));
        C4718v0 c4718v0 = m18301b.f47204E;
        if (c4718v0.f18660D.isEmpty()) {
            return m18301b;
        }
        C4716u0 mo1392c = c4718v0.mo1404a().mo1392c();
        AbstractC8303B0 it = c4718v0.f18660D.values().iterator();
        while (it.hasNext()) {
            C4710r0 c4710r0 = (C4710r0) it.next();
            C4708q0 c4708q02 = c4710r0.f18496a;
            String str3 = (String) this.f47111h.get(c4708q02);
            if (str3 != null) {
                mo1392c.mo1390a(new C4710r0(new C4708q0(str3, c4708q02.f18452d), c4710r0.f18497b));
            } else {
                mo1392c.mo1390a(c4710r0);
            }
        }
        return m18301b.m18314o(mo1392c.mo1391b());
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: E */
    public final void mo18231E(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        if (interfaceC11089l == null) {
            return;
        }
        if (i9 == 2 || i9 == 0 || i9 == 1) {
            m18245R1(interfaceC11089l, i8, 15, m18226U1(new C4476f(i9, 8)));
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: F1 */
    public final void mo18232F1(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        if (interfaceC11089l == null || i9 < 0) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 10, new C11053Y0(0, new C11043T0(this, i9, 0)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: H */
    public final void mo18233H(InterfaceC11089l interfaceC11089l) {
        if (interfaceC11089l == null) {
            return;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C11008B0 c11008b0 = (C11008B0) this.f47108e.get();
            if (c11008b0 != null && !c11008b0.m18003k()) {
                C11114t0 m219o = this.f47109f.m219o(interfaceC11089l.asBinder());
                if (m219o != null) {
                    AbstractC5617G.m9285b0(c11008b0.f46799l, new RunnableC11039R0(this, 1, m219o));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: H0 */
    public final void mo18234H0(InterfaceC11089l interfaceC11089l, int i8, Surface surface) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 27, m18226U1(new C0070g0(29, surface)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: I0 */
    public final void mo18235I0(InterfaceC11089l interfaceC11089l, int i8, boolean z8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 1, m18226U1(new C4478h(4, z8)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: K */
    public final void mo18236K(InterfaceC11089l interfaceC11089l, int i8) {
        C11114t0 m219o;
        if (interfaceC11089l == null || (m219o = this.f47109f.m219o(interfaceC11089l.asBinder())) == null) {
            return;
        }
        m18246S1(m219o, i8, 9, m18226U1(new C9091K6(29)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: M0 */
    public final void mo18237M0(InterfaceC11089l interfaceC11089l, int i8) {
        C11114t0 m219o;
        if (interfaceC11089l == null || (m219o = this.f47109f.m219o(interfaceC11089l.asBinder())) == null) {
            return;
        }
        m18246S1(m219o, i8, 12, m18226U1(new C9091K6(28)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: N0 */
    public final void mo18238N0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            m18245R1(interfaceC11089l, i8, 13, m18226U1(new C4474d(new C4673Y(bundle.getFloat(C4673Y.f18256e, 1.0f), bundle.getFloat(C4673Y.f18257f, 1.0f)), 3)));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: O */
    public final void mo18239O(InterfaceC11089l interfaceC11089l, int i8) {
        C11114t0 m219o;
        if (interfaceC11089l == null || (m219o = this.f47109f.m219o(interfaceC11089l.asBinder())) == null) {
            return;
        }
        m18246S1(m219o, i8, 7, m18226U1(new C9091K6(25)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: O1 */
    public final void mo18240O1(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 8, m18226U1(new C9091K6(22)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Q */
    public final void mo18241Q(InterfaceC11089l interfaceC11089l, int i8, IBinder iBinder, boolean z8) {
        int i9 = 1;
        if (interfaceC11089l == null || iBinder == null) {
            return;
        }
        try {
            AbstractC8318Q m7767a = BinderC4685f.m7767a(iBinder);
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i10 = 0;
            int i11 = 0;
            while (i10 < m7767a.size()) {
                Bundle bundle = (Bundle) m7767a.get(i10);
                bundle.getClass();
                C4662M m7713b = C4662M.m7713b(bundle);
                int i12 = i11 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i11] = m7713b;
                i10++;
                i11 = i12;
            }
            m18245R1(interfaceC11089l, i8, 20, new C11061b1(new C0087p(new C11045U0(AbstractC8318Q.m13920n(i11, objArr), z8, 2), 28, new C11049W0(11)), i9));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Q0 */
    public final void mo18242Q0(InterfaceC11089l interfaceC11089l, int i8, boolean z8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 14, m18226U1(new C4478h(6, z8)));
    }

    /* renamed from: Q1 */
    public final int m18243Q1(C11114t0 c11114t0, C11100o1 c11100o1, int i8) {
        if (c11100o1.mo5680Q0(17)) {
            C0064d0 c0064d0 = this.f47109f;
            if (!c0064d0.m229y(c11114t0, 17) && c0064d0.m229y(c11114t0, 16)) {
                return c11100o1.mo5699a0() + i8;
            }
        }
        return i8;
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: R */
    public final void mo18244R(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 26, m18226U1(new C9091K6(23)));
    }

    /* renamed from: R1 */
    public final void m18245R1(InterfaceC11089l interfaceC11089l, int i8, int i9, InterfaceC11079h1 interfaceC11079h1) {
        C11114t0 m219o = this.f47109f.m219o(interfaceC11089l.asBinder());
        if (m219o != null) {
            m18246S1(m219o, i8, i9, interfaceC11079h1);
        }
    }

    /* renamed from: S1 */
    public final void m18246S1(final C11114t0 c11114t0, final int i8, final int i9, final InterfaceC11079h1 interfaceC11079h1) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final C11008B0 c11008b0 = (C11008B0) this.f47108e.get();
            if (c11008b0 != null && !c11008b0.m18003k()) {
                AbstractC5617G.m9285b0(c11008b0.f46799l, new Runnable() { // from class: t3.a1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0064d0 c0064d0 = BinderC11082i1.this.f47109f;
                        final C11114t0 c11114t02 = c11114t0;
                        int i10 = i9;
                        boolean m229y = c0064d0.m229y(c11114t02, i10);
                        final C11008B0 c11008b02 = c11008b0;
                        final int i11 = i8;
                        if (!m229y) {
                            BinderC11082i1.m18225T1(c11008b02, c11114t02, i11, new C11124w1(-4));
                            return;
                        }
                        c11008b02.m18012u(c11114t02);
                        c11008b02.f46792e.getClass();
                        final InterfaceC11079h1 interfaceC11079h12 = interfaceC11079h1;
                        if (i10 != 27) {
                            c0064d0.m206b(c11114t02, i10, new InterfaceC11071f() { // from class: t3.d1
                                @Override // p396t3.InterfaceC11071f
                                public final InterfaceFutureC10167G run() {
                                    return (InterfaceFutureC10167G) InterfaceC11079h1.this.mo319f(c11008b02, c11114t02, i11);
                                }
                            });
                        } else {
                            interfaceC11079h12.mo319f(c11008b02, c11114t02, i11);
                            c0064d0.m206b(c11114t02, i10, new C11064c1());
                        }
                    }
                });
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: T */
    public final void mo18247T(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, boolean z8) {
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            m18245R1(interfaceC11089l, i8, 35, m18226U1(new C11045U0(C4681d.m7760a(bundle), z8, 1)));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: T0 */
    public final void mo18248T0(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10) {
        if (interfaceC11089l == null || i9 < 0) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 33, m18226U1(new C7468w(i9, i10, 2)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: U */
    public final void mo18249U(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        C11074g c11074g;
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            C11124w1 m18392a = C11124w1.m18392a(bundle);
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                C0064d0 c0064d0 = this.f47109f;
                IBinder asBinder = interfaceC11089l.asBinder();
                synchronized (c0064d0.f163n) {
                    try {
                        C11114t0 m219o = c0064d0.m219o(asBinder);
                        c11074g = m219o != null ? (C11074g) ((C10825e) c0064d0.f165p).get(m219o) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C4115U0 c4115u0 = c11074g != null ? c11074g.f47073b : null;
                if (c4115u0 == null) {
                    return;
                }
                c4115u0.m7298B(i8, m18392a);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: U0 */
    public final void mo18250U0(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 2, m18226U1(new C11049W0(6)));
    }

    /* renamed from: W */
    public final void m18251W(InterfaceC11089l interfaceC11089l, C11114t0 c11114t0) {
        if (interfaceC11089l == null) {
            AbstractC11085j1.m18292g(interfaceC11089l);
            return;
        }
        C11008B0 c11008b0 = (C11008B0) this.f47108e.get();
        if (c11008b0 == null || c11008b0.m18003k()) {
            AbstractC11085j1.m18292g(interfaceC11089l);
            return;
        }
        this.f47110g.add(c11114t0);
        AbstractC5617G.m9285b0(c11008b0.f46799l, new RunnableC3522m(this, c11114t0, c11008b0, interfaceC11089l, 8));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: W0 */
    public final void mo18252W0(InterfaceC11089l interfaceC11089l, int i8, float f8) {
        if (interfaceC11089l == null || f8 <= 0.0f) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 13, m18226U1(new C4475e(3, f8)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: X0 */
    public final void mo18253X0(InterfaceC11089l interfaceC11089l, int i8) {
        C11114t0 m219o;
        if (interfaceC11089l == null || (m219o = this.f47109f.m219o(interfaceC11089l.asBinder())) == null) {
            return;
        }
        m18246S1(m219o, i8, 1, m18226U1(new C0087p(this, 26, m219o)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Y0 */
    public final void mo18254Y0(InterfaceC11089l interfaceC11089l, int i8, float f8) {
        if (interfaceC11089l == null || f8 < 0.0f || f8 > 1.0f) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 24, m18226U1(new C4475e(4, f8)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Z0 */
    public final void mo18255Z0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, boolean z8) {
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            m18245R1(interfaceC11089l, i8, 31, new C11061b1(new C0087p(new C11045U0(C4662M.m7713b(bundle), z8, 0), 28, new C11049W0(11)), 1));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: a0 */
    public final void mo18256a0(InterfaceC11089l interfaceC11089l, int i8, int i9, long j8) {
        if (interfaceC11089l == null || i9 < 0) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 10, new C11053Y0(0, new C7170n(j8, this, i9)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: b0 */
    public final void mo18257b0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        if (interfaceC11089l == null || i9 < 0) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 20, new C11053Y0(0, new C11043T0(this, i9, 4)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: b1 */
    public final void mo18258b1(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            C11077h m18221a = C11077h.m18221a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            long clearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = m18221a.f47089d;
            }
            try {
                C11274U c11274u = new C11274U(callingPid, callingUid, m18221a.f47088c);
                C11008B0 c11008b0 = (C11008B0) this.f47108e.get();
                boolean z8 = c11008b0 != null && C11277X.m18523a(c11008b0.f46793f).m18524b(c11274u);
                int i9 = m18221a.f47086a;
                int i10 = m18221a.f47087b;
                m18251W(interfaceC11089l, new C11114t0(c11274u, i9, i10, z8, new C11070e1(interfaceC11089l, i10), m18221a.f47090e));
                Binder.restoreCallingIdentity(clearCallingIdentity);
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(clearCallingIdentity);
                throw th;
            }
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: c1 */
    public final void mo18259c1(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 4, m18226U1(new C11049W0(7)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: d0 */
    public final void mo18260d0(InterfaceC11089l interfaceC11089l, int i8, int i9, Bundle bundle) {
        if (interfaceC11089l == null || bundle == null || i9 < 0) {
            return;
        }
        try {
            int i10 = 2;
            m18245R1(interfaceC11089l, i8, 20, new C11061b1(new C0087p(new C4472b(i10, C4662M.m7713b(bundle)), 29, new C11043T0(this, i9, i10)), 1));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: g1 */
    public final void mo18261g1(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10) {
        if (interfaceC11089l == null || i9 < 0 || i10 < i9) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 20, new C11053Y0(0, new C11038Q0(this, i9, i10)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: j0 */
    public final void mo18262j0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        if (interfaceC11089l == null || i9 < 0) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 25, m18226U1(new C4476f(i9, 9)));
    }

    /* renamed from: k0 */
    public final void m18263k0(InterfaceC11089l interfaceC11089l, final int i8, final C11112s1 c11112s1, final int i9, final InterfaceC11079h1 interfaceC11079h1) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final C11008B0 c11008b0 = (C11008B0) this.f47108e.get();
            if (c11008b0 != null && !c11008b0.m18003k()) {
                final C11114t0 m219o = this.f47109f.m219o(interfaceC11089l.asBinder());
                if (m219o == null) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                } else {
                    AbstractC5617G.m9285b0(c11008b0.f46799l, new Runnable() { // from class: t3.Z0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0064d0 c0064d0 = BinderC11082i1.this.f47109f;
                            C11114t0 c11114t0 = m219o;
                            if (c0064d0.m228x(c11114t0)) {
                                C11008B0 c11008b02 = c11008b0;
                                C11112s1 c11112s12 = c11112s1;
                                int i10 = i8;
                                if (c11112s12 != null) {
                                    if (!c0064d0.m196A(c11114t0, c11112s12)) {
                                        BinderC11082i1.m18225T1(c11008b02, c11114t0, i10, new C11124w1(-4));
                                        return;
                                    }
                                } else if (!c0064d0.m230z(c11114t0, i9)) {
                                    BinderC11082i1.m18225T1(c11008b02, c11114t0, i10, new C11124w1(-4));
                                    return;
                                }
                                interfaceC11079h1.mo319f(c11008b02, c11114t0, i10);
                            }
                        }
                    });
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: l0 */
    public final void mo18264l0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, Bundle bundle2) {
        if (interfaceC11089l == null || bundle == null || bundle2 == null) {
            return;
        }
        try {
            C11112s1 m18367a = C11112s1.m18367a(bundle);
            m18263k0(interfaceC11089l, i8, m18367a, 0, new C11061b1(new C0087p(m18367a, 25, bundle2), 1));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: l1 */
    public final void mo18265l1(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 26, m18226U1(new C11049W0(1)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: m1 */
    public final void mo18266m1(InterfaceC11089l interfaceC11089l, int i8) {
        C11114t0 m219o;
        if (interfaceC11089l == null || (m219o = this.f47109f.m219o(interfaceC11089l.asBinder())) == null) {
            return;
        }
        m18246S1(m219o, i8, 11, m18226U1(new C9091K6(24)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: n0 */
    public final void mo18267n0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            m18245R1(interfaceC11089l, i8, 29, m18226U1(new C0087p(this, 24, C4718v0.m7816b(bundle))));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: o0 */
    public final void mo18268o0(InterfaceC11089l interfaceC11089l, int i8) {
        C11114t0 m219o;
        if (interfaceC11089l == null || (m219o = this.f47109f.m219o(interfaceC11089l.asBinder())) == null) {
            return;
        }
        m18246S1(m219o, i8, 1, m18226U1(new C9091K6(21)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: o1 */
    public final void mo18269o1(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10) {
        if (interfaceC11089l == null || i9 < 0 || i10 < 0) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 20, m18226U1(new C7468w(i9, i10, 3)));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 >= 1 && i8 <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i8 == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i8) {
            case 3002:
                mo18254Y0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                mo18262j0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3004:
                mo18244R(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3005:
                mo18265l1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3006:
                mo18277v0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3007:
                mo18255Z0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                mo18279x0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR), parcel.readLong());
                return true;
            case 3009:
                mo18255Z0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                mo18241Q(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                mo18241Q(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                mo18274s1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                mo18235I0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3014:
                mo18249U(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR));
                return true;
            case 3015:
                mo18258b1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                InterfaceC11089l m18204W = BinderC11075g0.m18204W(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                mo18264l0(m18204W, readInt, (Bundle) AbstractC11085j1.m18287b(parcel, creator), (Bundle) AbstractC11085j1.m18287b(parcel, creator));
                return true;
            case 3017:
                mo18231E(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3018:
                mo18242Q0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3019:
                mo18257b0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3020:
                mo18261g1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3021:
                mo18278w(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3022:
                mo18269o1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3023:
                mo18227A0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3024:
                mo18253X0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3025:
                mo18268o0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3026:
                mo18250U0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3027:
                mo18238N0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR));
                return true;
            case 3028:
                mo18252W0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3029:
                InterfaceC11089l m18204W2 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                Bundle bundle = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                if (m18204W2 != null && bundle != null) {
                    try {
                        m18245R1(m18204W2, readInt2, 20, new C11061b1(new C0087p(new C4472b(3, C4662M.m7713b(bundle)), 29, new C11049W0(2)), 1));
                    } catch (RuntimeException e3) {
                        AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
                    }
                }
                return true;
            case 3030:
                mo18228B1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR));
                return true;
            case 3031:
                mo18282z(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3032:
                mo18276v(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3033:
                mo18270p0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR));
                return true;
            case 3034:
                mo18271q0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3035:
                mo18280x1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3036:
                mo18259c1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3037:
                mo18232F1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3038:
                mo18229C1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                return true;
            case 3039:
                mo18256a0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                return true;
            case 3040:
                mo18266m1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3041:
                mo18237M0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3042:
                mo18283z1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3043:
                mo18240O1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3044:
                mo18234H0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Surface) AbstractC11085j1.m18287b(parcel, Surface.CREATOR));
                return true;
            case 3045:
                mo18233H(BinderC11075g0.m18204W(parcel.readStrongBinder()));
                return true;
            case 3046:
                mo18239O(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3047:
                mo18236K(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3048:
                mo18267n0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR));
                return true;
            case 3049:
                InterfaceC11089l m18204W3 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle2 = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                if (m18204W3 != null && readString != null && bundle2 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        AbstractC5622e.m9364k("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            m18263k0(m18204W3, readInt3, null, 40010, new C11061b1(new C0087p(readString, 27, AbstractC4686f0.m7768a(bundle2)), 1));
                        } catch (RuntimeException e8) {
                            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for Rating", e8);
                        }
                    }
                }
                return true;
            case 3050:
                InterfaceC11089l m18204W4 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                Bundle bundle3 = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                if (m18204W4 != null && bundle3 != null) {
                    try {
                        m18263k0(m18204W4, readInt4, null, 40010, new C11061b1(new C11053Y0(2, AbstractC4686f0.m7768a(bundle3)), 1));
                    } catch (RuntimeException e9) {
                        AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for Rating", e9);
                    }
                }
                return true;
            case 3051:
                mo18248T0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3052:
                mo18281y0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3053:
                mo18275u0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3054:
                mo18273r1(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                return true;
            case 3055:
                mo18260d0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR));
                return true;
            case 3056:
                mo18272r0(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3057:
                mo18247T(BinderC11075g0.m18204W(parcel.readStrongBinder()), parcel.readInt(), (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            default:
                switch (i8) {
                    case 4001:
                        InterfaceC11089l m18204W5 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                        int readInt5 = parcel.readInt();
                        Bundle bundle4 = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                        if (m18204W5 != null) {
                            if (bundle4 != null) {
                                try {
                                    C11078h0.m18223a(bundle4);
                                } catch (RuntimeException e10) {
                                    AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                }
                            }
                            m18263k0(m18204W5, readInt5, null, 50000, new C11061b1(new C11049W0(5), 0));
                        }
                        return true;
                    case 4002:
                        InterfaceC11089l m18204W6 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                        int readInt6 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (m18204W6 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                AbstractC5622e.m9364k("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            m18263k0(m18204W6, readInt6, null, 50004, new C11061b1(new C9091K6(27), 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        InterfaceC11089l m18204W7 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                        int readInt7 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt8 = parcel.readInt();
                        int readInt9 = parcel.readInt();
                        Bundle bundle5 = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                        if (m18204W7 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                AbstractC5622e.m9364k("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt8 < 0) {
                                AbstractC5622e.m9364k("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt9 < 1) {
                                AbstractC5622e.m9364k("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle5 != null) {
                                    try {
                                        C11078h0.m18223a(bundle5);
                                    } catch (RuntimeException e11) {
                                        AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                    }
                                }
                                m18263k0(m18204W7, readInt7, null, 50003, new C11061b1(new C9091K6(20), 0));
                            }
                        }
                        return true;
                    case 4004:
                        InterfaceC11089l m18204W8 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                        int readInt10 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle6 = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                        if (m18204W8 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                AbstractC5622e.m9364k("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle6 != null) {
                                    try {
                                        C11078h0.m18223a(bundle6);
                                    } catch (RuntimeException e12) {
                                        AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                    }
                                }
                                m18263k0(m18204W8, readInt10, null, 50005, new C11061b1(new C11049W0(10), 0));
                            }
                        }
                        return true;
                    case 4005:
                        InterfaceC11089l m18204W9 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                        int readInt11 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt12 = parcel.readInt();
                        int readInt13 = parcel.readInt();
                        Bundle bundle7 = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                        if (m18204W9 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                AbstractC5622e.m9364k("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt12 < 0) {
                                AbstractC5622e.m9364k("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt13 < 1) {
                                AbstractC5622e.m9364k("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle7 != null) {
                                    try {
                                        C11078h0.m18223a(bundle7);
                                    } catch (RuntimeException e13) {
                                        AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e13);
                                    }
                                }
                                m18263k0(m18204W9, readInt11, null, 50006, new C11061b1(new C11049W0(3), 0));
                            }
                        }
                        return true;
                    case 4006:
                        InterfaceC11089l m18204W10 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                        int readInt14 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle8 = (Bundle) AbstractC11085j1.m18287b(parcel, Bundle.CREATOR);
                        if (m18204W10 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                AbstractC5622e.m9364k("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle8 != null) {
                                    try {
                                        C11078h0.m18223a(bundle8);
                                    } catch (RuntimeException e14) {
                                        AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e14);
                                    }
                                }
                                m18263k0(m18204W10, readInt14, null, 50001, new C11061b1(new C11049W0(8), 0));
                            }
                        }
                        return true;
                    case 4007:
                        InterfaceC11089l m18204W11 = BinderC11075g0.m18204W(parcel.readStrongBinder());
                        int readInt15 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (m18204W11 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                AbstractC5622e.m9364k("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            m18263k0(m18204W11, readInt15, null, 50002, new C11061b1(new C9091K6(19), 0));
                            return true;
                        }
                        return true;
                    default:
                        return super.onTransact(i8, parcel, parcel2, i9);
                }
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: p0 */
    public final void mo18270p0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            m18245R1(interfaceC11089l, i8, 19, m18226U1(new C7462t(C4665P.m7721b(bundle), 2)));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: q0 */
    public final void mo18271q0(InterfaceC11089l interfaceC11089l, int i8) {
        C11114t0 m219o;
        if (interfaceC11089l == null || (m219o = this.f47109f.m219o(interfaceC11089l.asBinder())) == null) {
            return;
        }
        m18246S1(m219o, i8, 3, m18226U1(new C11049W0(4)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: r0 */
    public final void mo18272r0(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10, IBinder iBinder) {
        int i11 = 0;
        int i12 = 1;
        if (interfaceC11089l == null || iBinder == null || i9 < 0 || i10 < i9) {
            return;
        }
        try {
            AbstractC8318Q m7767a = BinderC4685f.m7767a(iBinder);
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i13 = 0;
            int i14 = 0;
            while (i13 < m7767a.size()) {
                Bundle bundle = (Bundle) m7767a.get(i13);
                bundle.getClass();
                C4662M m7713b = C4662M.m7713b(bundle);
                int i15 = i14 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i15);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i14] = m7713b;
                i13++;
                i14 = i15;
            }
            m18245R1(interfaceC11089l, i8, 20, new C11061b1(new C0087p(new C11041S0(i11, AbstractC8318Q.m13920n(i14, objArr)), 29, new C11038Q0(this, i9, i10)), i12));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: r1 */
    public final void mo18273r1(InterfaceC11089l interfaceC11089l, int i8, boolean z8, int i9) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 34, m18226U1(new C4477g(i9, 3, z8)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: s1 */
    public final void mo18274s1(InterfaceC11089l interfaceC11089l, int i8, IBinder iBinder, int i9, long j8) {
        int i10 = 1;
        if (interfaceC11089l == null || iBinder == null) {
            return;
        }
        if (i9 == -1 || i9 >= 0) {
            try {
                AbstractC8318Q m7767a = BinderC4685f.m7767a(iBinder);
                C8316O c8316o = AbstractC8318Q.f35904n;
                AbstractC8367u.m13979g(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i11 = 0;
                int i12 = 0;
                while (i11 < m7767a.size()) {
                    Bundle bundle = (Bundle) m7767a.get(i11);
                    bundle.getClass();
                    C4662M m7713b = C4662M.m7713b(bundle);
                    int i13 = i12 + 1;
                    int m13903g = AbstractC8312K.m13903g(objArr.length, i13);
                    if (m13903g > objArr.length) {
                        objArr = Arrays.copyOf(objArr, m13903g);
                    }
                    objArr[i12] = m7713b;
                    i11++;
                    i12 = i13;
                }
                m18245R1(interfaceC11089l, i8, 20, new C11061b1(new C0087p(new C7170n(j8, AbstractC8318Q.m13920n(i12, objArr), i9), 28, new C11049W0(11)), i10));
            } catch (RuntimeException e3) {
                AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
            }
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: u0 */
    public final void mo18275u0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 34, m18226U1(new C4476f(i9, 6)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: v */
    public final void mo18276v(InterfaceC11089l interfaceC11089l, int i8, int i9, IBinder iBinder) {
        int i10 = 1;
        if (interfaceC11089l == null || iBinder == null || i9 < 0) {
            return;
        }
        try {
            AbstractC8318Q m7767a = BinderC4685f.m7767a(iBinder);
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i11 = 0;
            int i12 = 0;
            while (i11 < m7767a.size()) {
                Bundle bundle = (Bundle) m7767a.get(i11);
                bundle.getClass();
                C4662M m7713b = C4662M.m7713b(bundle);
                int i13 = i12 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i13);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i12] = m7713b;
                i11++;
                i12 = i13;
            }
            m18245R1(interfaceC11089l, i8, 20, new C11061b1(new C0087p(new C11041S0(i10, AbstractC8318Q.m13920n(i12, objArr)), 29, new C11043T0(this, i9, 3)), i10));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: v0 */
    public final void mo18277v0(InterfaceC11089l interfaceC11089l, int i8, boolean z8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 26, m18226U1(new C4478h(5, z8)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: w */
    public final void mo18278w(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 20, m18226U1(new C11049W0(9)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: x0 */
    public final void mo18279x0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, long j8) {
        if (interfaceC11089l == null || bundle == null) {
            return;
        }
        try {
            m18245R1(interfaceC11089l, i8, 31, new C11061b1(new C0087p(new C11031N(j8, C4662M.m7713b(bundle)), 28, new C11049W0(11)), 1));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: x1 */
    public final void mo18280x1(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C11008B0 c11008b0 = (C11008B0) this.f47108e.get();
            if (c11008b0 != null && !c11008b0.m18003k()) {
                AbstractC5617G.m9285b0(c11008b0.f46799l, new RunnableC11039R0(this, 0, interfaceC11089l));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: y0 */
    public final void mo18281y0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 34, m18226U1(new C4476f(i9, 7)));
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: z */
    public final void mo18282z(InterfaceC11089l interfaceC11089l, int i8, IBinder iBinder) {
        int i9 = 0;
        int i10 = 1;
        if (interfaceC11089l == null || iBinder == null) {
            return;
        }
        try {
            AbstractC8318Q m7767a = BinderC4685f.m7767a(iBinder);
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i11 = 0;
            int i12 = 0;
            while (i11 < m7767a.size()) {
                Bundle bundle = (Bundle) m7767a.get(i11);
                bundle.getClass();
                C4662M m7713b = C4662M.m7713b(bundle);
                int i13 = i12 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i13);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i12] = m7713b;
                i11++;
                i12 = i13;
            }
            m18245R1(interfaceC11089l, i8, 20, new C11061b1(new C0087p(new C11041S0(2, AbstractC8318Q.m13920n(i12, objArr)), 29, new C11049W0(i9)), i10));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: z1 */
    public final void mo18283z1(InterfaceC11089l interfaceC11089l, int i8) {
        if (interfaceC11089l == null) {
            return;
        }
        m18245R1(interfaceC11089l, i8, 6, m18226U1(new C9091K6(26)));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
