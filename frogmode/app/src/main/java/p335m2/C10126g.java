package p335m2;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.HandlerC6053q;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p029D2.C0575p;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4687g;
import p172U1.C4699m;
import p172U1.C4701n;
import p172U1.C4711s;
import p194W5.C5429g;
import p199X1.AbstractC5622e;
import p270f2.RunnableC7125f0;
import p288h2.C7541b;
import p288h2.C7557r;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8323W;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p320k5.C9091K6;

/* renamed from: m2.g */
/* loaded from: classes3.dex */
public final class C10126g implements InterfaceC10135p {

    /* renamed from: A */
    public int f43350A;

    /* renamed from: B */
    public InterfaceC10140u f43351B;

    /* renamed from: C */
    public C10121b f43352C;

    /* renamed from: D */
    public C10121b f43353D;

    /* renamed from: E */
    public Looper f43354E;

    /* renamed from: F */
    public Handler f43355F;

    /* renamed from: G */
    public byte[] f43356G;

    /* renamed from: H */
    public C7557r f43357H;

    /* renamed from: I */
    public volatile HandlerC6053q f43358I;

    /* renamed from: m */
    public final UUID f43359m;

    /* renamed from: n */
    public final C9091K6 f43360n;

    /* renamed from: o */
    public final C0575p f43361o;

    /* renamed from: p */
    public final HashMap f43362p;

    /* renamed from: q */
    public final boolean f43363q;

    /* renamed from: r */
    public final int[] f43364r;

    /* renamed from: s */
    public final boolean f43365s;

    /* renamed from: t */
    public final C7541b f43366t;

    /* renamed from: u */
    public final C2967i f43367u;

    /* renamed from: v */
    public final C10122c f43368v;

    /* renamed from: w */
    public final long f43369w;

    /* renamed from: x */
    public final ArrayList f43370x;

    /* renamed from: y */
    public final Set f43371y;

    /* renamed from: z */
    public final Set f43372z;

    public C10126g(UUID uuid, C0575p c0575p, HashMap hashMap, boolean z8, int[] iArr, boolean z9, C2967i c2967i) {
        C9091K6 c9091k6 = C10143x.f43398p;
        uuid.getClass();
        AbstractC3489c.m6488y("Use C.CLEARKEY_UUID instead", !AbstractC4687g.f18335b.equals(uuid));
        this.f43359m = uuid;
        this.f43360n = c9091k6;
        this.f43361o = c0575p;
        this.f43362p = hashMap;
        this.f43363q = z8;
        this.f43364r = iArr;
        this.f43365s = z9;
        this.f43367u = c2967i;
        this.f43366t = new C7541b();
        this.f43368v = new C10122c(this);
        this.f43370x = new ArrayList();
        this.f43371y = Collections.newSetFromMap(new IdentityHashMap());
        this.f43372z = Collections.newSetFromMap(new IdentityHashMap());
        this.f43369w = 300000L;
    }

    /* renamed from: d */
    public static boolean m16212d(C10121b c10121b) {
        c10121b.m16209p();
        if (c10121b.f43333o != 1) {
            return false;
        }
        C10128i mo16200g = c10121b.mo16200g();
        mo16200g.getClass();
        Throwable cause = mo16200g.getCause();
        return (cause instanceof ResourceBusyException) || AbstractC6689e.m11949R(cause);
    }

    /* renamed from: h */
    public static ArrayList m16213h(C4701n c4701n, UUID uuid, boolean z8) {
        ArrayList arrayList = new ArrayList(c4701n.f18405p);
        for (int i8 = 0; i8 < c4701n.f18405p; i8++) {
            C4699m c4699m = c4701n.f18402m[i8];
            if ((c4699m.m7778a(uuid) || (AbstractC4687g.f18336c.equals(uuid) && c4699m.m7778a(AbstractC4687g.f18335b))) && (c4699m.f18389q != null || z8)) {
                arrayList.add(c4699m);
            }
        }
        return arrayList;
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: F */
    public final int mo8963F(C4711s c4711s) {
        m16218j(false);
        InterfaceC10140u interfaceC10140u = this.f43351B;
        interfaceC10140u.getClass();
        int mo8971Q = interfaceC10140u.mo8971Q();
        C4701n c4701n = c4711s.f18568r;
        if (c4701n == null) {
            int m7734i = AbstractC4668T.m7734i(c4711s.f18564n);
            int i8 = 0;
            while (true) {
                int[] iArr = this.f43364r;
                if (i8 >= iArr.length) {
                    i8 = -1;
                    break;
                }
                if (iArr[i8] == m7734i) {
                    break;
                }
                i8++;
            }
            if (i8 == -1) {
                return 0;
            }
        } else if (this.f43356G == null) {
            UUID uuid = this.f43359m;
            if (m16213h(c4701n, uuid, true).isEmpty()) {
                if (c4701n.f18405p == 1 && c4701n.f18402m[0].m7778a(AbstractC4687g.f18335b)) {
                    AbstractC5622e.m9364k("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = c4701n.f18404o;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return mo8971Q;
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: S */
    public final void mo8972S(Looper looper, C7557r c7557r) {
        synchronized (this) {
            try {
                Looper looper2 = this.f43354E;
                if (looper2 == null) {
                    this.f43354E = looper;
                    this.f43355F = new Handler(looper);
                } else {
                    AbstractC3489c.m6426F(looper2 == looper);
                    this.f43355F.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f43357H = c7557r;
    }

    @Override // p335m2.InterfaceC10135p, p335m2.InterfaceC10140u
    /* renamed from: a */
    public final void mo8975a() {
        m16218j(true);
        int i8 = this.f43350A - 1;
        this.f43350A = i8;
        if (i8 != 0) {
            return;
        }
        if (this.f43369w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f43370x);
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((C10121b) arrayList.get(i9)).mo16198e(null);
            }
        }
        AbstractC8303B0 it = AbstractC8323W.m13942p(this.f43371y).iterator();
        while (it.hasNext()) {
            ((C10125f) it.next()).mo15226a();
        }
        m16217i();
    }

    /* renamed from: b */
    public final InterfaceC10129j m16214b(Looper looper, C10132m c10132m, C4711s c4711s, boolean z8) {
        ArrayList arrayList;
        if (this.f43358I == null) {
            this.f43358I = new HandlerC6053q(this, looper, 5);
        }
        C4701n c4701n = c4711s.f18568r;
        int i8 = 0;
        C10121b c10121b = null;
        if (c4701n == null) {
            int m7734i = AbstractC4668T.m7734i(c4711s.f18564n);
            InterfaceC10140u interfaceC10140u = this.f43351B;
            interfaceC10140u.getClass();
            if (interfaceC10140u.mo8971Q() != 2 || !C10141v.f43393c) {
                int[] iArr = this.f43364r;
                while (true) {
                    if (i8 >= iArr.length) {
                        i8 = -1;
                        break;
                    }
                    if (iArr[i8] == m7734i) {
                        break;
                    }
                    i8++;
                }
                if (i8 != -1 && interfaceC10140u.mo8971Q() != 1) {
                    C10121b c10121b2 = this.f43352C;
                    if (c10121b2 == null) {
                        C8316O c8316o = AbstractC8318Q.f35904n;
                        C10121b m16216f = m16216f(C8354n0.f35980q, true, null, z8);
                        this.f43370x.add(m16216f);
                        this.f43352C = m16216f;
                    } else {
                        c10121b2.mo16194a(null);
                    }
                    return this.f43352C;
                }
            }
            return null;
        }
        if (this.f43356G == null) {
            arrayList = m16213h(c4701n, this.f43359m, false);
            if (arrayList.isEmpty()) {
                C10123d c10123d = new C10123d("Media does not support uuid: " + this.f43359m);
                AbstractC5622e.m9358e("DefaultDrmSessionMgr", "DRM error", c10123d);
                if (c10132m != null) {
                    c10132m.m16251d(c10123d);
                }
                return new C10137r(new C10128i(6003, c10123d));
            }
        } else {
            arrayList = null;
        }
        if (this.f43363q) {
            ArrayList arrayList2 = this.f43370x;
            int size = arrayList2.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    break;
                }
                Object obj = arrayList2.get(i9);
                i9++;
                C10121b c10121b3 = (C10121b) obj;
                if (Objects.equals(c10121b3.f43319a, arrayList)) {
                    c10121b = c10121b3;
                    break;
                }
            }
        } else {
            c10121b = this.f43353D;
        }
        if (c10121b != null) {
            c10121b.mo16194a(c10132m);
            return c10121b;
        }
        C10121b m16216f2 = m16216f(arrayList, false, c10132m, z8);
        if (!this.f43363q) {
            this.f43353D = m16216f2;
        }
        this.f43370x.add(m16216f2);
        return m16216f2;
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: c */
    public final void mo8978c() {
        InterfaceC10140u c5429g;
        m16218j(true);
        int i8 = this.f43350A;
        this.f43350A = i8 + 1;
        if (i8 != 0) {
            return;
        }
        if (this.f43351B == null) {
            UUID uuid = this.f43359m;
            this.f43360n.getClass();
            try {
                try {
                    c5429g = new C10143x(uuid);
                } catch (C10119A unused) {
                    AbstractC5622e.m9357d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    c5429g = new C5429g(28);
                }
                this.f43351B = c5429g;
                c5429g.mo8997w(new C10122c(this));
                return;
            } catch (UnsupportedSchemeException e3) {
                throw new C10119A(e3);
            } catch (Exception e8) {
                throw new C10119A(e8);
            }
        }
        if (this.f43369w == -9223372036854775807L) {
            return;
        }
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f43370x;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((C10121b) arrayList.get(i9)).mo16194a(null);
            i9++;
        }
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: d0 */
    public final InterfaceC10129j mo8981d0(C10132m c10132m, C4711s c4711s) {
        m16218j(false);
        AbstractC3489c.m6426F(this.f43350A > 0);
        AbstractC3489c.m6427G(this.f43354E);
        return m16214b(this.f43354E, c10132m, c4711s, true);
    }

    /* renamed from: e */
    public final C10121b m16215e(List list, boolean z8, C10132m c10132m) {
        this.f43351B.getClass();
        boolean z9 = this.f43365s | z8;
        InterfaceC10140u interfaceC10140u = this.f43351B;
        byte[] bArr = this.f43356G;
        Looper looper = this.f43354E;
        looper.getClass();
        C7557r c7557r = this.f43357H;
        c7557r.getClass();
        C10121b c10121b = new C10121b(this.f43359m, interfaceC10140u, this.f43366t, this.f43368v, list, z9, z8, bArr, this.f43362p, this.f43361o, looper, this.f43367u, c7557r);
        c10121b.mo16194a(c10132m);
        if (this.f43369w != -9223372036854775807L) {
            c10121b.mo16194a(null);
        }
        return c10121b;
    }

    /* renamed from: f */
    public final C10121b m16216f(List list, boolean z8, C10132m c10132m, boolean z9) {
        C10121b m16215e = m16215e(list, z8, c10132m);
        boolean m16212d = m16212d(m16215e);
        long j8 = this.f43369w;
        Set set = this.f43372z;
        if (m16212d && !set.isEmpty()) {
            AbstractC8303B0 it = AbstractC8323W.m13942p(set).iterator();
            while (it.hasNext()) {
                ((InterfaceC10129j) it.next()).mo16198e(null);
            }
            m16215e.mo16198e(c10132m);
            if (j8 != -9223372036854775807L) {
                m16215e.mo16198e(null);
            }
            m16215e = m16215e(list, z8, c10132m);
        }
        if (m16212d(m16215e) && z9) {
            Set set2 = this.f43371y;
            if (!set2.isEmpty()) {
                AbstractC8303B0 it2 = AbstractC8323W.m13942p(set2).iterator();
                while (it2.hasNext()) {
                    ((C10125f) it2.next()).mo15226a();
                }
                if (!set.isEmpty()) {
                    AbstractC8303B0 it3 = AbstractC8323W.m13942p(set).iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC10129j) it3.next()).mo16198e(null);
                    }
                }
                m16215e.mo16198e(c10132m);
                if (j8 != -9223372036854775807L) {
                    m16215e.mo16198e(null);
                }
                return m16215e(list, z8, c10132m);
            }
        }
        return m16215e;
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: g */
    public final InterfaceC10134o mo8984g(C10132m c10132m, C4711s c4711s) {
        AbstractC3489c.m6426F(this.f43350A > 0);
        AbstractC3489c.m6427G(this.f43354E);
        C10125f c10125f = new C10125f(this, c10132m);
        Handler handler = this.f43355F;
        handler.getClass();
        handler.post(new RunnableC7125f0(c10125f, 14, c4711s));
        return c10125f;
    }

    /* renamed from: i */
    public final void m16217i() {
        if (this.f43351B != null && this.f43350A == 0 && this.f43370x.isEmpty() && this.f43371y.isEmpty()) {
            InterfaceC10140u interfaceC10140u = this.f43351B;
            interfaceC10140u.getClass();
            interfaceC10140u.mo8975a();
            this.f43351B = null;
        }
    }

    /* renamed from: j */
    public final void m16218j(boolean z8) {
        if (z8 && this.f43354E == null) {
            AbstractC5622e.m9365l("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f43354E;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            AbstractC5622e.m9365l("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f43354E.getThread().getName(), new IllegalStateException());
        }
    }
}
