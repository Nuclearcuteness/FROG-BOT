package p396t3;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.chromium.net.UrlRequest;
import p003A2.C0087p;
import p011B2.C0320d;
import p037E2.C0727i;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p159S4.C4115U0;
import p164T1.C4474d;
import p164T1.C4475e;
import p164T1.C4476f;
import p164T1.C4478h;
import p172U1.AbstractC4706p0;
import p172U1.BinderC4685f;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4677b;
import p172U1.C4681d;
import p172U1.C4682d0;
import p172U1.C4695k;
import p172U1.C4700m0;
import p172U1.C4702n0;
import p172U1.C4704o0;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p172U1.C4723y;
import p172U1.InterfaceC4680c0;
import p190W1.C5215c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5611A;
import p199X1.C5612B;
import p199X1.C5637t;
import p199X1.InterfaceC5634q;
import p271f3.C7170n;
import p279g2.C7462t;
import p279g2.C7466v;
import p279g2.C7468w;
import p279g2.C7470x;
import p279g2.C7472y;
import p288h2.C7541b;
import p288h2.C7544e;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8323W;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p320k5.C9091K6;
import p335m2.RunnableC10124e;
import p339m6.InterfaceFutureC10167G;
import p384s.C10825e;
import p384s.C10826f;
import p442z0.AbstractC12295c;

/* renamed from: t3.V */
/* loaded from: classes3.dex */
public class C11046V implements InterfaceC11119v {

    /* renamed from: A */
    public SurfaceHolder f46936A;

    /* renamed from: B */
    public TextureView f46937B;

    /* renamed from: D */
    public InterfaceC11095n f46939D;

    /* renamed from: E */
    public MediaController f46940E;

    /* renamed from: F */
    public long f46941F;

    /* renamed from: G */
    public long f46942G;

    /* renamed from: H */
    public C11094m1 f46943H;

    /* renamed from: I */
    public Bundle f46944I;

    /* renamed from: a */
    public final C11122w f46945a;

    /* renamed from: b */
    public final C4115U0 f46946b;

    /* renamed from: c */
    public final BinderC11075g0 f46947c;

    /* renamed from: d */
    public final Context f46948d;

    /* renamed from: e */
    public final C11130y1 f46949e;

    /* renamed from: f */
    public final Bundle f46950f;

    /* renamed from: g */
    public final C11007B f46951g;

    /* renamed from: h */
    public final SurfaceHolderCallbackC11044U f46952h;

    /* renamed from: i */
    public final C5637t f46953i;

    /* renamed from: j */
    public final C7541b f46954j;

    /* renamed from: k */
    public final C10826f f46955k;

    /* renamed from: l */
    public final Handler f46956l;

    /* renamed from: m */
    public C11130y1 f46957m;

    /* renamed from: n */
    public ServiceConnectionC11040S f46958n;

    /* renamed from: o */
    public boolean f46959o;

    /* renamed from: q */
    public PendingIntent f46961q;

    /* renamed from: r */
    public AbstractC8318Q f46962r;

    /* renamed from: s */
    public AbstractC8318Q f46963s;

    /* renamed from: t */
    public C8354n0 f46964t;

    /* renamed from: u */
    public C8354n0 f46965u;

    /* renamed from: w */
    public C4676a0 f46967w;

    /* renamed from: x */
    public C4676a0 f46968x;

    /* renamed from: y */
    public C4676a0 f46969y;

    /* renamed from: z */
    public Surface f46970z;

    /* renamed from: p */
    public C11094m1 f46960p = C11094m1.f47167F;

    /* renamed from: C */
    public C5611A f46938C = C5611A.f22432c;

    /* renamed from: v */
    public C11115t1 f46966v = C11115t1.f47314b;

    /* JADX WARN: Type inference failed for: r5v4, types: [t3.B] */
    public C11046V(Context context, C11122w c11122w, C11130y1 c11130y1, Bundle bundle, Looper looper) {
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f46962r = c8354n0;
        this.f46963s = c8354n0;
        this.f46964t = c8354n0;
        this.f46965u = c8354n0;
        C4676a0 c4676a0 = C4676a0.f18285b;
        this.f46967w = c4676a0;
        this.f46968x = c4676a0;
        this.f46969y = m18041X0(c4676a0, c4676a0);
        this.f46953i = new C5637t(looper, C5612B.f22435a, new C11128y(this, 3));
        this.f46956l = new Handler(looper);
        this.f46945a = c11122w;
        AbstractC3489c.m6424D(context, "context must not be null");
        AbstractC3489c.m6424D(c11130y1, "token must not be null");
        this.f46948d = context;
        this.f46946b = new C4115U0();
        this.f46947c = new BinderC11075g0(this);
        this.f46955k = new C10826f(0);
        this.f46949e = c11130y1;
        this.f46950f = bundle;
        this.f46951g = new IBinder.DeathRecipient() { // from class: t3.B
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                C11122w c11122w2 = C11046V.this.f46945a;
                Objects.requireNonNull(c11122w2);
                c11122w2.m18388Z0(new RunnableC10124e(7, c11122w2));
            }
        };
        this.f46952h = new SurfaceHolderCallbackC11044U(this);
        this.f46944I = Bundle.EMPTY;
        this.f46958n = c11130y1.f47383a.getType() == 0 ? null : new ServiceConnectionC11040S(this, bundle);
        this.f46954j = new C7541b(this, looper);
        this.f46941F = -9223372036854775807L;
        this.f46942G = -9223372036854775807L;
    }

    /* renamed from: X0 */
    public static C4676a0 m18041X0(C4676a0 c4676a0, C4676a0 c4676a02) {
        C4676a0 m18295j = AbstractC11085j1.m18295j(c4676a0, c4676a02);
        if (m18295j.m7755a(32)) {
            return m18295j;
        }
        C0320d c0320d = new C0320d(5);
        c0320d.m813b(m18295j.f18287a);
        c0320d.m812a(32);
        return new C4676a0(c0320d.m815d());
    }

    /* renamed from: Y0 */
    public static C4702n0 m18042Y0(ArrayList arrayList, ArrayList arrayList2) {
        C8315N c8315n = new C8315N(4);
        c8315n.m13908e(arrayList);
        C8354n0 m13918i = c8315n.m13918i();
        C8315N c8315n2 = new C8315N(4);
        c8315n2.m13908e(arrayList2);
        C8354n0 m13918i2 = c8315n2.m13918i();
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = i8;
        }
        return new C4702n0(m13918i, m13918i2, iArr);
    }

    /* renamed from: c1 */
    public static int m18043c1(C11094m1 c11094m1) {
        int i8 = c11094m1.f47207c.f47341a.f18323b;
        if (i8 == -1) {
            return 0;
        }
        return i8;
    }

    /* renamed from: h1 */
    public static C11094m1 m18044h1(C11094m1 c11094m1, int i8, List list, long j8, long j9) {
        int size;
        AbstractC4706p0 abstractC4706p0 = c11094m1.f47214j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i9 = 0;
        for (int i10 = 0; i10 < abstractC4706p0.mo42o(); i10++) {
            arrayList.add(abstractC4706p0.mo40m(i10, new C4704o0(), 0L));
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            C4662M c4662m = (C4662M) list.get(i11);
            C4704o0 c4704o0 = new C4704o0();
            c4704o0.m7791b(0, c4662m, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
            arrayList.add(i11 + i8, c4704o0);
        }
        m18048p1(abstractC4706p0, arrayList, arrayList2);
        C4702n0 m18042Y0 = m18042Y0(arrayList, arrayList2);
        if (c11094m1.f47214j.m7797p()) {
            size = 0;
        } else {
            C11121v1 c11121v1 = c11094m1.f47207c;
            int i12 = c11121v1.f47341a.f18323b;
            i9 = i12 >= i8 ? list.size() + i12 : i12;
            int i13 = c11121v1.f47341a.f18326e;
            size = i13 >= i8 ? list.size() + i13 : i13;
        }
        return m18046j1(c11094m1, m18042Y0, i9, size, j8, j9, 5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0075, code lost:
    
        r8 = -1;
     */
    /* renamed from: i1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C11094m1 m18045i1(C11094m1 c11094m1, int i8, int i9, boolean z8, long j8, long j9) {
        int i10;
        int i11;
        boolean z9;
        C11094m1 m18046j1;
        AbstractC4706p0 abstractC4706p0 = c11094m1.f47214j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i12 = 0;
        for (int i13 = 0; i13 < abstractC4706p0.mo42o(); i13++) {
            if (i13 < i8 || i13 >= i9) {
                arrayList.add(abstractC4706p0.mo40m(i13, new C4704o0(), 0L));
            }
        }
        m18048p1(abstractC4706p0, arrayList, arrayList2);
        C4702n0 m18042Y0 = m18042Y0(arrayList, arrayList2);
        int m18043c1 = m18043c1(c11094m1);
        int i14 = c11094m1.f47207c.f47341a.f18326e;
        C4704o0 c4704o0 = new C4704o0();
        boolean z10 = m18043c1 >= i8 && m18043c1 < i9;
        if (m18042Y0.m7797p()) {
            i10 = -1;
        } else {
            if (z10) {
                int mo42o = abstractC4706p0.mo42o();
                i11 = m18043c1;
                while (true) {
                    z9 = c11094m1.f47213i;
                    if (i12 >= mo42o || (i11 = abstractC4706p0.mo340e(i11, c11094m1.f47212h, z9)) == -1) {
                        break;
                    }
                    if (i11 < i8 || i11 >= i9) {
                        break;
                    }
                    i12++;
                }
                if (i11 == -1) {
                    i11 = m18042Y0.mo338a(z9);
                } else if (i11 >= i9) {
                    i11 -= i9 - i8;
                }
                m18042Y0.mo40m(i11, c4704o0, 0L);
                i12 = c4704o0.f18439n;
            } else if (m18043c1 >= i9) {
                i11 = m18043c1 - (i9 - i8);
                if (i14 != -1) {
                    for (int i15 = i8; i15 < i9; i15++) {
                        C4704o0 c4704o02 = new C4704o0();
                        abstractC4706p0.m7796n(i15, c4704o02);
                        i14 -= (c4704o02.f18440o - c4704o02.f18439n) + 1;
                    }
                }
                i12 = i14;
            } else {
                i12 = i14;
                i10 = m18043c1;
            }
            i10 = i11;
        }
        if (!z10) {
            m18046j1 = m18046j1(c11094m1, m18042Y0, i10, i12, j8, j9, 4);
        } else if (i10 == -1) {
            m18046j1 = m18047k1(c11094m1, m18042Y0, C11121v1.f47329k, C11121v1.f47330l, 4);
        } else if (z8) {
            m18046j1 = m18046j1(c11094m1, m18042Y0, i10, i12, j8, j9, 4);
        } else {
            C4704o0 c4704o03 = new C4704o0();
            m18042Y0.mo40m(i10, c4704o03, 0L);
            long m9307m0 = AbstractC5617G.m9307m0(c4704o03.f18437l);
            long m9307m02 = AbstractC5617G.m9307m0(c4704o03.f18438m);
            C4682d0 c4682d0 = new C4682d0(null, i10, c4704o03.f18428c, null, i12, m9307m0, m9307m0, -1, -1);
            m18046j1 = m18047k1(c11094m1, m18042Y0, c4682d0, new C11121v1(c4682d0, false, SystemClock.elapsedRealtime(), m9307m02, m9307m0, AbstractC11085j1.m18291f(m9307m0, m9307m02), 0L, -9223372036854775807L, m9307m02, m9307m0), 4);
        }
        int i16 = m18046j1.f47229y;
        return (i16 == 1 || i16 == 4 || i8 >= i9 || i9 != abstractC4706p0.mo42o() || m18043c1 < i8) ? m18046j1 : m18046j1.m18305f(4, null);
    }

    /* renamed from: j1 */
    public static C11094m1 m18046j1(C11094m1 c11094m1, C4702n0 c4702n0, int i8, int i9, long j8, long j9, int i10) {
        C4704o0 c4704o0 = new C4704o0();
        c4702n0.mo40m(i8, c4704o0, 0L);
        C4662M c4662m = c4704o0.f18428c;
        C4682d0 c4682d0 = c11094m1.f47207c.f47341a;
        C4682d0 c4682d02 = new C4682d0(null, i8, c4662m, null, i9, j8, j9, c4682d0.f18329h, c4682d0.f18330i);
        C11121v1 c11121v1 = c11094m1.f47207c;
        return m18047k1(c11094m1, c4702n0, c4682d02, new C11121v1(c4682d02, c11121v1.f47342b, SystemClock.elapsedRealtime(), c11121v1.f47344d, c11121v1.f47345e, c11121v1.f47346f, c11121v1.f47347g, c11121v1.f47348h, c11121v1.f47349i, c11121v1.f47350j), i10);
    }

    /* renamed from: k1 */
    public static C11094m1 m18047k1(C11094m1 c11094m1, AbstractC4706p0 abstractC4706p0, C4682d0 c4682d0, C11121v1 c11121v1, int i8) {
        C4672X c4672x = c11094m1.f47205a;
        C4682d0 c4682d02 = c11094m1.f47207c.f47341a;
        AbstractC3489c.m6426F(abstractC4706p0.m7797p() || c11121v1.f47341a.f18323b < abstractC4706p0.mo42o());
        return new C11094m1(c4672x, c11094m1.f47206b, c11121v1, c4682d02, c4682d0, i8, c11094m1.f47211g, c11094m1.f47212h, c11094m1.f47213i, c11094m1.f47216l, abstractC4706p0, c11094m1.f47215k, c11094m1.f47217m, c11094m1.f47218n, c11094m1.f47219o, c11094m1.f47220p, c11094m1.f47221q, c11094m1.f47222r, c11094m1.f47223s, c11094m1.f47224t, c11094m1.f47225u, c11094m1.f47228x, c11094m1.f47229y, c11094m1.f47226v, c11094m1.f47227w, c11094m1.f47230z, c11094m1.f47200A, c11094m1.f47201B, c11094m1.f47202C, c11094m1.f47203D, c11094m1.f47204E);
    }

    /* renamed from: p1 */
    public static void m18048p1(AbstractC4706p0 abstractC4706p0, ArrayList arrayList, ArrayList arrayList2) {
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C4704o0 c4704o0 = (C4704o0) arrayList.get(i8);
            int i9 = c4704o0.f18439n;
            int i10 = c4704o0.f18440o;
            if (i9 == -1 || i10 == -1) {
                c4704o0.f18439n = arrayList2.size();
                c4704o0.f18440o = arrayList2.size();
                C4700m0 c4700m0 = new C4700m0();
                c4700m0.m7788j(null, null, i8, -9223372036854775807L, 0L, C4677b.f18288f, true);
                arrayList2.add(c4700m0);
            } else {
                c4704o0.f18439n = arrayList2.size();
                c4704o0.f18440o = (i10 - i9) + arrayList2.size();
                while (i9 <= i10) {
                    C4700m0 c4700m02 = new C4700m0();
                    abstractC4706p0.mo38f(i9, c4700m02, false);
                    c4700m02.f18397c = i8;
                    arrayList2.add(c4700m02);
                    i9++;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* renamed from: s1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8354n0 m18049s1(C8354n0 c8354n0, List list, Bundle bundle, C11115t1 c11115t1, C4676a0 c4676a0) {
        boolean z8;
        if (!list.isEmpty()) {
            return C11059b.m18187c(list, c11115t1, c4676a0);
        }
        boolean z9 = false;
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS")) {
            if (!c4676a0.f18287a.m7798a(6, 7)) {
                z8 = true;
                if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                    if (!c4676a0.f18287a.m7798a(8, 9)) {
                        z9 = true;
                    }
                }
                return C11059b.m18189e(c8354n0, z8, z9);
            }
        }
        z8 = false;
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
        }
        return C11059b.m18189e(c8354n0, z8, z9);
    }

    /* renamed from: t1 */
    public static C8354n0 m18050t1(List list, List list2, C11115t1 c11115t1, C4676a0 c4676a0, Bundle bundle) {
        if (list.isEmpty()) {
            list = C11059b.m18190f(list2, c4676a0, bundle);
        }
        return C11059b.m18187c(list, c11115t1, c4676a0);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: A */
    public final void mo18051A(int i8, List list) {
        if (m18120g1(20)) {
            AbstractC3489c.m6489z(i8 >= 0);
            m18103a1(new C7472y(this, i8, list, 2));
            m18092U0(i8, list);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: A0 */
    public final void mo18052A0(int i8, int i9) {
        if (m18120g1(20)) {
            AbstractC3489c.m6489z(i8 >= 0 && i9 >= i8);
            m18103a1(new C11015F(this, i8, i9, 0));
            m18145q1(i8, i9);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: B */
    public final C4676a0 mo18053B() {
        return this.f46969y;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: B0 */
    public final void mo18054B0(int i8) {
        if (m18120g1(25)) {
            m18103a1(new C11013E(this, i8, 9));
            C11094m1 c11094m1 = this.f46960p;
            C4695k c4695k = c11094m1.f47221q;
            if (c11094m1.f47222r == i8 || c4695k.f18377b > i8) {
                return;
            }
            int i9 = c4695k.f18378c;
            if (i9 == 0 || i8 <= i9) {
                this.f46960p = c11094m1.m18302c(i8, c11094m1.f47223s);
                C11013E c11013e = new C11013E(this, i8, 10);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11013e);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: C */
    public final long mo18055C() {
        return this.f46960p.f47207c.f47345e;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: C0 */
    public final void mo18056C0() {
        if (m18120g1(9)) {
            m18103a1(new C11128y(this, 14));
            AbstractC4706p0 abstractC4706p0 = this.f46960p.f47214j;
            if (abstractC4706p0.m7797p() || mo18146r()) {
                return;
            }
            if (mo18086R0()) {
                m18155u1(m18111d1(), -9223372036854775807L);
                return;
            }
            C4704o0 mo40m = abstractC4706p0.mo40m(m18043c1(this.f46960p), new C4704o0(), 0L);
            if (mo40m.f18434i && mo40m.m7790a()) {
                m18155u1(m18043c1(this.f46960p), -9223372036854775807L);
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: D */
    public final boolean mo18057D() {
        return this.f46960p.f47224t;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: D0 */
    public final void mo18058D0() {
        if (m18120g1(12)) {
            m18103a1(new C11128y(this, 20));
            m18158v1(this.f46960p.f47201B);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: E */
    public final void mo18059E() {
        if (m18120g1(20)) {
            m18103a1(new C11128y(this, 2));
            m18145q1(0, Integer.MAX_VALUE);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: E0 */
    public final void mo18060E0(InterfaceC4680c0 interfaceC4680c0) {
        this.f46953i.m9382a(interfaceC4680c0);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: F */
    public final void mo18061F(boolean z8) {
        if (m18120g1(14)) {
            m18103a1(new C11011D(this, z8, 2));
            C11094m1 c11094m1 = this.f46960p;
            if (c11094m1.f47213i != z8) {
                this.f46960p = c11094m1.m18310k(z8);
                C4478h c4478h = new C4478h(3, z8);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(9, c4478h);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: F0 */
    public final void mo18062F0(TextureView textureView) {
        if (m18120g1(27)) {
            if (textureView == null) {
                m18096W0();
                return;
            }
            if (this.f46937B == textureView) {
                return;
            }
            m18094V0();
            this.f46937B = textureView;
            textureView.setSurfaceTextureListener(this.f46952h);
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture == null) {
                m18106b1(new C11128y(this, 12));
                m18131l1(0, 0);
            } else {
                this.f46970z = new Surface(surfaceTexture);
                m18106b1(new C11128y(this, 13));
                m18131l1(textureView.getWidth(), textureView.getHeight());
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: G */
    public final void mo18063G() {
        if (m18120g1(8)) {
            m18103a1(new C11128y(this, 16));
            if (m18111d1() != -1) {
                m18155u1(m18111d1(), -9223372036854775807L);
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: G0 */
    public final void mo18064G0() {
        if (m18120g1(11)) {
            m18103a1(new C11128y(this, 4));
            m18158v1(-this.f46960p.f47200A);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: H */
    public final void mo18065H(int i8) {
        if (m18120g1(34)) {
            m18103a1(new C11013E(this, i8, 1));
            C11094m1 c11094m1 = this.f46960p;
            int i9 = c11094m1.f47222r - 1;
            if (i9 >= c11094m1.f47221q.f18377b) {
                this.f46960p = c11094m1.m18302c(i9, c11094m1.f47223s);
                C11013E c11013e = new C11013E(this, i9, 2);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11013e);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: H0 */
    public final void mo18066H0(float f8) {
        if (m18120g1(24)) {
            m18103a1(new C11021I(f8, 1, this));
            C11094m1 c11094m1 = this.f46960p;
            if (c11094m1.f47218n != f8) {
                this.f46960p = c11094m1.m18315p(f8);
                C4475e c4475e = new C4475e(2, f8);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(22, c4475e);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: I */
    public final C4722x0 mo18067I() {
        return this.f46960p.f47203D;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: I0 */
    public final C4665P mo18068I0() {
        return this.f46960p.f47230z;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: J */
    public final int mo18069J() {
        return this.f46960p.f47207c.f47346f;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: J0 */
    public final void mo18070J0(List list) {
        if (m18120g1(20)) {
            m18103a1(new C11131z(this, list, 1));
            m18161w1(-1, -9223372036854775807L, list, true);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: K */
    public final void mo18071K(int i8, C4662M c4662m) {
        if (m18120g1(20)) {
            AbstractC3489c.m6489z(i8 >= 0);
            m18103a1(new C7472y(this, i8, c4662m, 1));
            m18148r1(i8, i8 + 1, AbstractC8318Q.m13924t(c4662m));
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: K0 */
    public final void mo18072K0() {
        if (m18120g1(7)) {
            m18103a1(new C11128y(this, 1));
            AbstractC4706p0 abstractC4706p0 = this.f46960p.f47214j;
            if (abstractC4706p0.m7797p() || mo18146r()) {
                return;
            }
            boolean mo18088S0 = mo18088S0();
            C4704o0 mo40m = abstractC4706p0.mo40m(m18043c1(this.f46960p), new C4704o0(), 0L);
            if (mo40m.f18434i && mo40m.m7790a()) {
                if (mo18088S0) {
                    m18155u1(m18117f1(), -9223372036854775807L);
                }
            } else if (!mo18088S0 || mo18074L0() > this.f46960p.f47202C) {
                m18155u1(m18043c1(this.f46960p), 0L);
            } else {
                m18155u1(m18117f1(), -9223372036854775807L);
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: L */
    public final long mo18073L() {
        return this.f46960p.f47202C;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: L0 */
    public final long mo18074L0() {
        long m18293h = AbstractC11085j1.m18293h(this.f46960p, this.f46941F, this.f46942G, this.f46945a.f47356r);
        this.f46941F = m18293h;
        return m18293h;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: M */
    public final C4665P mo18075M() {
        return this.f46960p.f47217m;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: M0 */
    public final long mo18076M0() {
        return this.f46960p.f47200A;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: N */
    public final boolean mo18077N() {
        return this.f46960p.f47226v;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: N0 */
    public final InterfaceFutureC10167G mo18078N0(C11112s1 c11112s1) {
        InterfaceC11095n interfaceC11095n;
        Bundle bundle = Bundle.EMPTY;
        C0087p c0087p = new C0087p(this, c11112s1);
        AbstractC3489c.m6489z(c11112s1.f47302a == 0);
        C11115t1 c11115t1 = this.f46966v;
        c11115t1.getClass();
        if (c11115t1.f47316a.contains(c11112s1)) {
            interfaceC11095n = this.f46939D;
        } else {
            AbstractC5622e.m9364k("MCImplBase", "Controller isn't allowed to call custom session command:" + c11112s1.f47303b);
            interfaceC11095n = null;
        }
        return m18100Z0(interfaceC11095n, c0087p, false);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: O */
    public final void mo18079O(C4662M c4662m, long j8) {
        if (m18120g1(31)) {
            m18103a1(new C11035P(j8, this, c4662m));
            m18161w1(-1, j8, Collections.singletonList(c4662m), false);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: O0 */
    public final C11115t1 mo18080O0() {
        return this.f46966v;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: P */
    public final long mo18081P() {
        return this.f46960p.f47207c.f47349i;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: P0 */
    public final Bundle mo18082P0() {
        return this.f46950f;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Q */
    public final int mo18083Q() {
        return this.f46960p.f47207c.f47341a.f18326e;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Q0 */
    public final AbstractC8318Q mo18084Q0() {
        return this.f46964t;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: R */
    public final C5215c mo18085R() {
        return this.f46960p.f47220p;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: R0 */
    public final boolean mo18086R0() {
        return m18111d1() != -1;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: S */
    public final void mo18087S(TextureView textureView) {
        if (m18120g1(27) && textureView != null && this.f46937B == textureView) {
            m18096W0();
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: S0 */
    public final boolean mo18088S0() {
        return m18117f1() != -1;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: T */
    public final C4657H0 mo18089T() {
        return this.f46960p.f47216l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [t3.n] */
    @Override // p396t3.InterfaceC11119v
    /* renamed from: T0 */
    public final void mo18090T0() {
        C11092m c11092m;
        C11130y1 c11130y1 = this.f46949e;
        int type = c11130y1.f47383a.getType();
        InterfaceC11127x1 interfaceC11127x1 = c11130y1.f47383a;
        C11122w c11122w = this.f46945a;
        Context context = this.f46948d;
        Bundle bundle = this.f46950f;
        if (type == 0) {
            this.f46958n = null;
            Object mo17985d = interfaceC11127x1.mo17985d();
            AbstractC3489c.m6427G(mo17985d);
            IBinder iBinder = (IBinder) mo17985d;
            int i8 = BinderC11082i1.f47107j;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC11095n)) {
                C11092m c11092m2 = new C11092m();
                c11092m2.f47163e = iBinder;
                c11092m = c11092m2;
            } else {
                c11092m = (InterfaceC11095n) queryLocalInterface;
            }
            int m7318u = this.f46946b.m7318u();
            String packageName = context.getPackageName();
            int myPid = Process.myPid();
            c11122w.getClass();
            try {
                c11092m.mo18258b1(this.f46947c, m7318u, new C11077h(packageName, myPid, bundle).m18222b());
                return;
            } catch (RemoteException e3) {
                AbstractC5622e.m9365l("MCImplBase", "Failed to call connection request.", e3);
            }
        } else {
            this.f46958n = new ServiceConnectionC11040S(this, bundle);
            int i9 = Build.VERSION.SDK_INT >= 29 ? 4097 : 1;
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(interfaceC11127x1.mo17991s(), interfaceC11127x1.mo17986e());
            try {
                if (context.bindService(intent, this.f46958n, i9)) {
                    return;
                }
                AbstractC5622e.m9364k("MCImplBase", "bind to " + c11130y1 + " failed");
            } catch (SecurityException e8) {
                AbstractC5622e.m9365l("MCImplBase", "bind to " + c11130y1 + " not allowed", e8);
            }
        }
        Objects.requireNonNull(c11122w);
        c11122w.m18388Z0(new RunnableC10124e(7, c11122w));
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: U */
    public final void mo18091U() {
        if (m18120g1(6)) {
            m18103a1(new C11128y(this, 9));
            if (m18117f1() != -1) {
                m18155u1(m18117f1(), -9223372036854775807L);
            }
        }
    }

    /* renamed from: U0 */
    public final void m18092U0(int i8, List list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f46960p.f47214j.m7797p()) {
            m18161w1(-1, -9223372036854775807L, list, false);
        } else {
            m18167y1(m18044h1(this.f46960p, Math.min(i8, this.f46960p.f47214j.mo42o()), list, mo18074L0(), mo18162x()), 0, null, null, this.f46960p.f47214j.m7797p() ? 3 : null);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: V */
    public final float mo18093V() {
        return this.f46960p.f47218n;
    }

    /* renamed from: V0 */
    public final void m18094V0() {
        TextureView textureView = this.f46937B;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.f46937B = null;
        }
        SurfaceHolder surfaceHolder = this.f46936A;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f46952h);
            this.f46936A = null;
        }
        if (this.f46970z != null) {
            this.f46970z = null;
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: W */
    public final void mo18095W() {
        if (m18120g1(4)) {
            m18103a1(new C11128y(this, 11));
            m18155u1(m18043c1(this.f46960p), -9223372036854775807L);
        }
    }

    /* renamed from: W0 */
    public final void m18096W0() {
        if (m18120g1(27)) {
            m18094V0();
            m18106b1(new C11128y(this, 0));
            m18131l1(0, 0);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: X */
    public final C4681d mo18097X() {
        return this.f46960p.f47219o;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Y */
    public final void mo18098Y(C4681d c4681d, boolean z8) {
        if (m18120g1(35)) {
            m18103a1(new C11033O(this, c4681d, z8));
            if (this.f46960p.f47219o.equals(c4681d)) {
                return;
            }
            this.f46960p = this.f46960p.m18300a(c4681d);
            C7466v c7466v = new C7466v(c4681d, 1);
            C5637t c5637t = this.f46953i;
            c5637t.m9384c(20, c7466v);
            c5637t.m9383b();
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Z */
    public final int mo18099Z() {
        return this.f46960p.f47207c.f47341a.f18329h;
    }

    /* renamed from: Z0 */
    public final InterfaceFutureC10167G m18100Z0(InterfaceC11095n interfaceC11095n, InterfaceC11037Q interfaceC11037Q, boolean z8) {
        if (interfaceC11095n == null) {
            return AbstractC6577C.m11693F(new C11124w1(-4));
        }
        C11124w1 c11124w1 = new C11124w1(1);
        C4115U0 c4115u0 = this.f46946b;
        C11109r1 m7310l = c4115u0.m7310l(c11124w1);
        C10826f c10826f = this.f46955k;
        int i8 = m7310l.f47283t;
        if (z8) {
            if (c10826f.isEmpty()) {
                this.f46943H = this.f46960p;
            }
            c10826f.add(Integer.valueOf(i8));
        }
        try {
            interfaceC11037Q.mo320g(interfaceC11095n, i8);
            return m7310l;
        } catch (RemoteException e3) {
            AbstractC5622e.m9365l("MCImplBase", "Cannot connect to the service or the session is gone", e3);
            c10826f.remove(Integer.valueOf(i8));
            c4115u0.m7298B(i8, new C11124w1(-100));
            return m7310l;
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: a */
    public final void mo18101a() {
        InterfaceC11095n interfaceC11095n = this.f46939D;
        if (this.f46959o) {
            return;
        }
        this.f46959o = true;
        this.f46957m = null;
        this.f46956l.removeCallbacksAndMessages(null);
        C7541b c7541b = this.f46954j;
        Handler handler = (Handler) c7541b.f31039m;
        if (handler.hasMessages(1)) {
            try {
                C11046V c11046v = (C11046V) c7541b.f31040n;
                c11046v.f46939D.mo18233H(c11046v.f46947c);
            } catch (RemoteException unused) {
                AbstractC5622e.m9364k("MCImplBase", "Error in sending flushCommandQueue");
            }
        }
        handler.removeCallbacksAndMessages(null);
        this.f46939D = null;
        if (interfaceC11095n != null) {
            int m7318u = this.f46946b.m7318u();
            try {
                interfaceC11095n.asBinder().unlinkToDeath(this.f46951g, 0);
                interfaceC11095n.mo18280x1(this.f46947c, m7318u);
            } catch (RemoteException unused2) {
            }
        }
        this.f46953i.m9385d();
        C4115U0 c4115u0 = this.f46946b;
        RunnableC11023J runnableC11023J = new RunnableC11023J(this, 0);
        synchronized (c4115u0.f15184p) {
            try {
                Handler m9308n = AbstractC5617G.m9308n(null);
                c4115u0.f15187s = m9308n;
                c4115u0.f15186r = runnableC11023J;
                if (((C10825e) c4115u0.f15185q).isEmpty()) {
                    c4115u0.mo7301a();
                } else {
                    m9308n.postDelayed(new RunnableC10124e(9, c4115u0), 30000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: a0 */
    public final int mo18102a0() {
        return m18043c1(this.f46960p);
    }

    /* renamed from: a1 */
    public final void m18103a1(InterfaceC11037Q interfaceC11037Q) {
        C7541b c7541b = this.f46954j;
        if (((C11046V) c7541b.f31040n).f46939D != null) {
            Handler handler = (Handler) c7541b.f31039m;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        m18100Z0(this.f46939D, interfaceC11037Q, true);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: b */
    public final int mo18104b() {
        return this.f46960p.f47229y;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: b0 */
    public final void mo18105b0(final int i8, final boolean z8) {
        if (m18120g1(34)) {
            m18103a1(new InterfaceC11037Q() { // from class: t3.K
                @Override // p396t3.InterfaceC11037Q
                /* renamed from: g */
                public final void mo320g(InterfaceC11095n interfaceC11095n, int i9) {
                    interfaceC11095n.mo18273r1(C11046V.this.f46947c, i9, z8, i8);
                }
            });
            C11094m1 c11094m1 = this.f46960p;
            if (c11094m1.f47223s != z8) {
                this.f46960p = c11094m1.m18302c(c11094m1.f47222r, z8);
                C11011D c11011d = new C11011D(this, z8, 1);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11011d);
                c5637t.m9383b();
            }
        }
    }

    /* renamed from: b1 */
    public final void m18106b1(InterfaceC11037Q interfaceC11037Q) {
        C7541b c7541b = this.f46954j;
        if (((C11046V) c7541b.f31040n).f46939D != null) {
            Handler handler = (Handler) c7541b.f31039m;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        InterfaceFutureC10167G m18100Z0 = m18100Z0(this.f46939D, interfaceC11037Q, true);
        try {
            AbstractC11107r.m18360t(m18100Z0);
        } catch (ExecutionException e3) {
            throw new IllegalStateException(e3);
        } catch (TimeoutException e8) {
            if (m18100Z0 instanceof C11109r1) {
                int i8 = ((C11109r1) m18100Z0).f47283t;
                this.f46955k.remove(Integer.valueOf(i8));
                this.f46946b.m7298B(i8, new C11124w1(-1));
            }
            AbstractC5622e.m9365l("MCImplBase", "Synchronous command takes too long on the session side.", e8);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: c */
    public final void mo18107c() {
        if (m18120g1(2)) {
            m18103a1(new C11128y(this, 8));
            C11094m1 c11094m1 = this.f46960p;
            if (c11094m1.f47229y == 1) {
                m18167y1(c11094m1.m18305f(c11094m1.f47214j.m7797p() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: c0 */
    public final C4695k mo18108c0() {
        return this.f46960p.f47221q;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: d */
    public final int mo18109d() {
        return this.f46960p.f47212h;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: d0 */
    public final void mo18110d0() {
        if (m18120g1(26)) {
            m18103a1(new C11128y(this, 17));
            C11094m1 c11094m1 = this.f46960p;
            int i8 = c11094m1.f47222r - 1;
            if (i8 >= c11094m1.f47221q.f18377b) {
                this.f46960p = c11094m1.m18302c(i8, c11094m1.f47223s);
                C11013E c11013e = new C11013E(this, i8, 11);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11013e);
                c5637t.m9383b();
            }
        }
    }

    /* renamed from: d1 */
    public final int m18111d1() {
        if (this.f46960p.f47214j.m7797p()) {
            return -1;
        }
        C11094m1 c11094m1 = this.f46960p;
        AbstractC4706p0 abstractC4706p0 = c11094m1.f47214j;
        int m18043c1 = m18043c1(c11094m1);
        C11094m1 c11094m12 = this.f46960p;
        int i8 = c11094m12.f47212h;
        if (i8 == 1) {
            i8 = 0;
        }
        return abstractC4706p0.mo340e(m18043c1, i8, c11094m12.f47213i);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: e */
    public final void mo18112e(float f8) {
        if (m18120g1(13)) {
            m18103a1(new C11021I(f8, 0, this));
            C4673Y c4673y = this.f46960p.f47211g;
            if (c4673y.f18258a != f8) {
                C4673Y c4673y2 = new C4673Y(f8, c4673y.f18259b);
                this.f46960p = this.f46960p.m18304e(c4673y2);
                C4474d c4474d = new C4474d(c4673y2, 2);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(12, c4474d);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: e0 */
    public final void mo18113e0(int i8, int i9) {
        if (m18120g1(33)) {
            m18103a1(new C11015F(this, i8, i9, 1));
            C11094m1 c11094m1 = this.f46960p;
            C4695k c4695k = c11094m1.f47221q;
            if (c11094m1.f47222r == i8 || c4695k.f18377b > i8) {
                return;
            }
            int i10 = c4695k.f18378c;
            if (i10 == 0 || i8 <= i10) {
                this.f46960p = c11094m1.m18302c(i8, c11094m1.f47223s);
                C11013E c11013e = new C11013E(this, i8, 3);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11013e);
                c5637t.m9383b();
            }
        }
    }

    /* renamed from: e1 */
    public final C0727i m18114e1(AbstractC4706p0 abstractC4706p0, int i8, long j8) {
        if (abstractC4706p0.m7797p()) {
            return null;
        }
        C4704o0 c4704o0 = new C4704o0();
        C4700m0 c4700m0 = new C4700m0();
        if (i8 == -1 || i8 >= abstractC4706p0.mo42o()) {
            i8 = abstractC4706p0.mo338a(this.f46960p.f47213i);
            j8 = AbstractC5617G.m9307m0(abstractC4706p0.mo40m(i8, c4704o0, 0L).f18437l);
        }
        long m9277V = AbstractC5617G.m9277V(j8);
        AbstractC3489c.m6422B(i8, abstractC4706p0.mo42o());
        abstractC4706p0.m7796n(i8, c4704o0);
        if (m9277V == -9223372036854775807L) {
            m9277V = c4704o0.f18437l;
            if (m9277V == -9223372036854775807L) {
                return null;
            }
        }
        int i9 = c4704o0.f18439n;
        abstractC4706p0.mo38f(i9, c4700m0, false);
        while (i9 < c4704o0.f18440o && c4700m0.f18399e != m9277V) {
            int i10 = i9 + 1;
            if (abstractC4706p0.mo38f(i10, c4700m0, false).f18399e > m9277V) {
                break;
            }
            i9 = i10;
        }
        abstractC4706p0.mo38f(i9, c4700m0, false);
        return new C0727i(i9, m9277V - c4700m0.f18399e, false);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: f */
    public final boolean mo18115f() {
        return this.f46960p.f47227w;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: f0 */
    public final void mo18116f0(boolean z8) {
        if (m18120g1(26)) {
            m18103a1(new C11011D(this, z8, 3));
            C11094m1 c11094m1 = this.f46960p;
            if (c11094m1.f47223s != z8) {
                this.f46960p = c11094m1.m18302c(c11094m1.f47222r, z8);
                C11011D c11011d = new C11011D(this, z8, 4);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11011d);
                c5637t.m9383b();
            }
        }
    }

    /* renamed from: f1 */
    public final int m18117f1() {
        if (this.f46960p.f47214j.m7797p()) {
            return -1;
        }
        C11094m1 c11094m1 = this.f46960p;
        AbstractC4706p0 abstractC4706p0 = c11094m1.f47214j;
        int m18043c1 = m18043c1(c11094m1);
        C11094m1 c11094m12 = this.f46960p;
        int i8 = c11094m12.f47212h;
        if (i8 == 1) {
            i8 = 0;
        }
        return abstractC4706p0.mo341k(m18043c1, i8, c11094m12.f47213i);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: g */
    public final void mo18118g(C4673Y c4673y) {
        if (m18120g1(13)) {
            m18103a1(new C0087p(this, 15, c4673y));
            if (this.f46960p.f47211g.equals(c4673y)) {
                return;
            }
            this.f46960p = this.f46960p.m18304e(c4673y);
            C4474d c4474d = new C4474d(c4673y, 1);
            C5637t c5637t = this.f46953i;
            c5637t.m9384c(12, c4474d);
            c5637t.m9383b();
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: g0 */
    public final void mo18119g0(int i8) {
        if (m18120g1(34)) {
            m18103a1(new C11013E(this, i8, 6));
            C11094m1 c11094m1 = this.f46960p;
            int i9 = c11094m1.f47222r + 1;
            int i10 = c11094m1.f47221q.f18378c;
            if (i10 == 0 || i9 <= i10) {
                this.f46960p = c11094m1.m18302c(i9, c11094m1.f47223s);
                C11013E c11013e = new C11013E(this, i9, 7);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11013e);
                c5637t.m9383b();
            }
        }
    }

    /* renamed from: g1 */
    public final boolean m18120g1(int i8) {
        if (this.f46969y.m7755a(i8)) {
            return true;
        }
        AbstractC4069E1.m7235u("Controller isn't allowed to call command= ", i8, "MCImplBase");
        return false;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: h */
    public final void mo18121h() {
        MediaController mediaController;
        if (!m18120g1(1)) {
            AbstractC5622e.m9364k("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 && (mediaController = this.f46940E) != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        m18103a1(new C11128y(this, 6));
        m18164x1(true);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: h0 */
    public final int mo18122h0() {
        return this.f46960p.f47207c.f47341a.f18330i;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: i */
    public final void mo18123i(int i8) {
        if (m18120g1(15)) {
            m18103a1(new C11013E(this, i8, 8));
            C11094m1 c11094m1 = this.f46960p;
            if (c11094m1.f47212h != i8) {
                this.f46960p = c11094m1.m18308i(i8);
                C4476f c4476f = new C4476f(i8, 5);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(8, c4476f);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: i0 */
    public final void mo18124i0(SurfaceView surfaceView) {
        if (m18120g1(27)) {
            SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
            if (m18120g1(27)) {
                if (holder == null) {
                    m18096W0();
                    return;
                }
                if (this.f46936A == holder) {
                    return;
                }
                m18094V0();
                this.f46936A = holder;
                holder.addCallback(this.f46952h);
                Surface surface = holder.getSurface();
                if (surface == null || !surface.isValid()) {
                    this.f46970z = null;
                    m18106b1(new C11128y(this, 10));
                    m18131l1(0, 0);
                } else {
                    this.f46970z = surface;
                    m18106b1(new C11009C(this, surface, 0));
                    Rect surfaceFrame = holder.getSurfaceFrame();
                    m18131l1(surfaceFrame.width(), surfaceFrame.height());
                }
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: j */
    public final void mo18125j() {
        if (m18120g1(1)) {
            m18103a1(new C11128y(this, 5));
            m18164x1(false);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: j0 */
    public final void mo18126j0(SurfaceView surfaceView) {
        if (m18120g1(27)) {
            SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
            if (m18120g1(27) && holder != null && this.f46936A == holder) {
                m18096W0();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: k */
    public final C4673Y mo18127k() {
        return this.f46960p.f47211g;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: k0 */
    public final void mo18128k0(int i8, int i9) {
        if (m18120g1(20)) {
            AbstractC3489c.m6489z(i8 >= 0 && i9 >= 0);
            m18103a1(new C11015F(this, i8, i9, 2));
            m18134m1(i8, i8 + 1, i9);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: l */
    public final void mo18129l(long j8) {
        if (m18120g1(5)) {
            m18103a1(new C11031N(j8, this));
            m18155u1(m18043c1(this.f46960p), j8);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: l0 */
    public final void mo18130l0(final int i8, final int i9, final int i10) {
        if (m18120g1(20)) {
            AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9 && i10 >= 0);
            m18103a1(new InterfaceC11037Q() { // from class: t3.L
                @Override // p396t3.InterfaceC11037Q
                /* renamed from: g */
                public final void mo320g(InterfaceC11095n interfaceC11095n, int i11) {
                    interfaceC11095n.mo18227A0(C11046V.this.f46947c, i11, i8, i9, i10);
                }
            });
            m18134m1(i8, i9, i10);
        }
    }

    /* renamed from: l1 */
    public final void m18131l1(int i8, int i9) {
        C5611A c5611a = this.f46938C;
        if (c5611a.f22433a == i8 && c5611a.f22434b == i9) {
            return;
        }
        this.f46938C = new C5611A(i8, i9);
        this.f46953i.m9387f(24, new C7468w(i8, i9, 1));
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: m */
    public final void mo18132m(final List list, final int i8, final long j8) {
        if (m18120g1(20)) {
            m18103a1(new InterfaceC11037Q() { // from class: t3.M
                @Override // p396t3.InterfaceC11037Q
                /* renamed from: g */
                public final void mo320g(InterfaceC11095n interfaceC11095n, int i9) {
                    C11046V c11046v = C11046V.this;
                    c11046v.getClass();
                    C8316O c8316o = AbstractC8318Q.f35904n;
                    AbstractC8367u.m13979g(4, "initialCapacity");
                    Object[] objArr = new Object[4];
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        List list2 = list;
                        if (i10 >= list2.size()) {
                            interfaceC11095n.mo18274s1(c11046v.f46947c, i9, new BinderC4685f(AbstractC8318Q.m13920n(i11, objArr)), i8, j8);
                            return;
                        }
                        Bundle m7715c = ((C4662M) list2.get(i10)).m7715c(true);
                        int i12 = i11 + 1;
                        int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                        if (m13903g > objArr.length) {
                            objArr = Arrays.copyOf(objArr, m13903g);
                        }
                        objArr[i11] = m7715c;
                        i10++;
                        i11 = i12;
                    }
                }
            });
            m18161w1(i8, j8, list, false);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: m0 */
    public final int mo18133m0() {
        return this.f46960p.f47228x;
    }

    /* renamed from: m1 */
    public final void m18134m1(int i8, int i9, int i10) {
        int i11;
        int i12;
        AbstractC4706p0 abstractC4706p0 = this.f46960p.f47214j;
        int mo42o = abstractC4706p0.mo42o();
        int min = Math.min(i9, mo42o);
        int i13 = min - i8;
        int min2 = Math.min(i10, mo42o - i13);
        if (i8 >= mo42o || i8 == min || i8 == min2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i14 = 0; i14 < mo42o; i14++) {
            arrayList.add(abstractC4706p0.mo40m(i14, new C4704o0(), 0L));
        }
        AbstractC5617G.m9276U(arrayList, i8, min, min2);
        m18048p1(abstractC4706p0, arrayList, arrayList2);
        C4702n0 m18042Y0 = m18042Y0(arrayList, arrayList2);
        if (m18042Y0.m7797p()) {
            return;
        }
        int m18043c1 = m18043c1(this.f46960p);
        if (m18043c1 >= i8 && m18043c1 < min) {
            i12 = (m18043c1 - i8) + min2;
        } else if (min <= m18043c1 && min2 > m18043c1) {
            i12 = m18043c1 - i13;
        } else {
            if (min <= m18043c1 || min2 > m18043c1) {
                i11 = m18043c1;
                C4704o0 c4704o0 = new C4704o0();
                int i15 = this.f46960p.f47207c.f47341a.f18326e - abstractC4706p0.mo40m(m18043c1, c4704o0, 0L).f18439n;
                m18042Y0.mo40m(i11, c4704o0, 0L);
                m18167y1(m18046j1(this.f46960p, m18042Y0, i11, c4704o0.f18439n + i15, mo18074L0(), mo18162x(), 5), 0, null, null, null);
            }
            i12 = m18043c1 + i13;
        }
        i11 = i12;
        C4704o0 c4704o02 = new C4704o0();
        int i152 = this.f46960p.f47207c.f47341a.f18326e - abstractC4706p0.mo40m(m18043c1, c4704o02, 0L).f18439n;
        m18042Y0.mo40m(i11, c4704o02, 0L);
        m18167y1(m18046j1(this.f46960p, m18042Y0, i11, c4704o02.f18439n + i152, mo18074L0(), mo18162x(), 5), 0, null, null, null);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: n */
    public final C4672X mo18135n() {
        return this.f46960p.f47205a;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: n0 */
    public final void mo18136n0(final int i8, final int i9, final List list) {
        if (m18120g1(20)) {
            AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9);
            m18103a1(new InterfaceC11037Q() { // from class: t3.A
                @Override // p396t3.InterfaceC11037Q
                /* renamed from: g */
                public final void mo320g(InterfaceC11095n interfaceC11095n, int i10) {
                    C11046V c11046v = C11046V.this;
                    c11046v.getClass();
                    C8316O c8316o = AbstractC8318Q.f35904n;
                    AbstractC8367u.m13979g(4, "initialCapacity");
                    Object[] objArr = new Object[4];
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        List list2 = list;
                        if (i11 >= list2.size()) {
                            break;
                        }
                        Bundle m7715c = ((C4662M) list2.get(i11)).m7715c(true);
                        int i13 = i12 + 1;
                        int m13903g = AbstractC8312K.m13903g(objArr.length, i13);
                        if (m13903g > objArr.length) {
                            objArr = Arrays.copyOf(objArr, m13903g);
                        }
                        objArr[i12] = m7715c;
                        i11++;
                        i12 = i13;
                    }
                    BinderC4685f binderC4685f = new BinderC4685f(AbstractC8318Q.m13920n(i12, objArr));
                    C11130y1 c11130y1 = c11046v.f46957m;
                    c11130y1.getClass();
                    int mo17987f = c11130y1.f47383a.mo17987f();
                    int i14 = i8;
                    int i15 = i9;
                    if (mo17987f >= 2) {
                        interfaceC11095n.mo18272r0(c11046v.f46947c, i10, i14, i15, binderC4685f);
                        return;
                    }
                    BinderC11075g0 binderC11075g0 = c11046v.f46947c;
                    interfaceC11095n.mo18276v(binderC11075g0, i10, i15, binderC4685f);
                    interfaceC11095n.mo18261g1(binderC11075g0, i10, i14, i15);
                }
            });
            m18148r1(i8, i9, list);
        }
    }

    /* renamed from: n1 */
    public final void m18137n1(C11094m1 c11094m1, final C11094m1 c11094m12, final Integer num, final Integer num2, final Integer num3, Integer num4) {
        C5637t c5637t = this.f46953i;
        if (num != null) {
            final int i8 = 0;
            c5637t.m9384c(0, new InterfaceC5634q() { // from class: t3.G
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i8) {
                        case 0:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6226z(c11094m13.f47214j, num.intValue());
                            break;
                        case 1:
                            C11094m1 c11094m14 = c11094m12;
                            interfaceC4680c0.mo6191C(num.intValue(), c11094m14.f47208d, c11094m14.f47209e);
                            break;
                        default:
                            interfaceC4680c0.mo6195H(num.intValue(), c11094m12.f47224t);
                            break;
                    }
                }
            });
        }
        if (num3 != null) {
            final int i9 = 1;
            c5637t.m9384c(11, new InterfaceC5634q() { // from class: t3.G
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i9) {
                        case 0:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6226z(c11094m13.f47214j, num3.intValue());
                            break;
                        case 1:
                            C11094m1 c11094m14 = c11094m12;
                            interfaceC4680c0.mo6191C(num3.intValue(), c11094m14.f47208d, c11094m14.f47209e);
                            break;
                        default:
                            interfaceC4680c0.mo6195H(num3.intValue(), c11094m12.f47224t);
                            break;
                    }
                }
            });
        }
        C4662M m18317s = c11094m12.m18317s();
        if (num4 != null) {
            c5637t.m9384c(1, new C0087p(m18317s, 17, num4));
        }
        C4672X c4672x = c11094m1.f47205a;
        C4672X c4672x2 = c11094m12.f47205a;
        if (c4672x != c4672x2 && (c4672x == null || !c4672x.mo7748a(c4672x2))) {
            c5637t.m9384c(10, new C7544e(1, c4672x2));
            if (c4672x2 != null) {
                c5637t.m9384c(10, new C7544e(2, c4672x2));
            }
        }
        if (!c11094m1.f47203D.equals(c11094m12.f47203D)) {
            final int i10 = 17;
            c5637t.m9384c(2, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i10) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (!c11094m1.f47230z.equals(c11094m12.f47230z)) {
            final int i11 = 18;
            c5637t.m9384c(14, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i11) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47227w != c11094m12.f47227w) {
            final int i12 = 19;
            c5637t.m9384c(3, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i12) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47229y != c11094m12.f47229y) {
            final int i13 = 20;
            c5637t.m9384c(4, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i13) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (num2 != null) {
            final int i14 = 2;
            c5637t.m9384c(5, new InterfaceC5634q() { // from class: t3.G
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i14) {
                        case 0:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6226z(c11094m13.f47214j, num2.intValue());
                            break;
                        case 1:
                            C11094m1 c11094m14 = c11094m12;
                            interfaceC4680c0.mo6191C(num2.intValue(), c11094m14.f47208d, c11094m14.f47209e);
                            break;
                        default:
                            interfaceC4680c0.mo6195H(num2.intValue(), c11094m12.f47224t);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47228x != c11094m12.f47228x) {
            final int i15 = 0;
            c5637t.m9384c(6, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i15) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47226v != c11094m12.f47226v) {
            final int i16 = 1;
            c5637t.m9384c(7, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i16) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (!c11094m1.f47211g.equals(c11094m12.f47211g)) {
            final int i17 = 2;
            c5637t.m9384c(12, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i17) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47212h != c11094m12.f47212h) {
            final int i18 = 3;
            c5637t.m9384c(8, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i18) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47213i != c11094m12.f47213i) {
            final int i19 = 4;
            c5637t.m9384c(9, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i19) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (!c11094m1.f47217m.equals(c11094m12.f47217m)) {
            final int i20 = 5;
            c5637t.m9384c(15, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i20) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47218n != c11094m12.f47218n) {
            final int i21 = 6;
            c5637t.m9384c(22, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i21) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (!c11094m1.f47219o.equals(c11094m12.f47219o)) {
            final int i22 = 7;
            c5637t.m9384c(20, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i22) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        C8354n0 c8354n0 = c11094m1.f47220p.f21023a;
        C8354n0 c8354n02 = c11094m12.f47220p.f21023a;
        c8354n0.getClass();
        if (!AbstractC8367u.m13983l(c8354n0, c8354n02)) {
            final int i23 = 8;
            c5637t.m9384c(27, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i23) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
            final int i24 = 9;
            c5637t.m9384c(27, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i24) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (!c11094m1.f47221q.equals(c11094m12.f47221q)) {
            final int i25 = 10;
            c5637t.m9384c(29, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i25) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47222r != c11094m12.f47222r || c11094m1.f47223s != c11094m12.f47223s) {
            final int i26 = 11;
            c5637t.m9384c(30, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i26) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (!c11094m1.f47216l.equals(c11094m12.f47216l)) {
            final int i27 = 12;
            c5637t.m9384c(25, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i27) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47200A != c11094m12.f47200A) {
            final int i28 = 13;
            c5637t.m9384c(16, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i28) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47201B != c11094m12.f47201B) {
            final int i29 = 14;
            c5637t.m9384c(17, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i29) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (c11094m1.f47202C != c11094m12.f47202C) {
            final int i30 = 15;
            c5637t.m9384c(18, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i30) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        if (!c11094m1.f47204E.equals(c11094m12.f47204E)) {
            final int i31 = 16;
            c5637t.m9384c(19, new InterfaceC5634q() { // from class: t3.H
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i31) {
                        case 0:
                            interfaceC4680c0.mo6217p(c11094m12.f47228x);
                            break;
                        case 1:
                            interfaceC4680c0.mo6207V(c11094m12.f47226v);
                            break;
                        case 2:
                            interfaceC4680c0.mo6200O(c11094m12.f47211g);
                            break;
                        case 3:
                            interfaceC4680c0.mo6212k(c11094m12.f47212h);
                            break;
                        case 4:
                            interfaceC4680c0.mo6199N(c11094m12.f47213i);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(c11094m12.f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6196I(c11094m12.f47218n);
                            break;
                        case 7:
                            interfaceC4680c0.mo6203R(c11094m12.f47219o);
                            break;
                        case 8:
                            interfaceC4680c0.mo6211d(c11094m12.f47220p.f21023a);
                            break;
                        case 9:
                            interfaceC4680c0.mo6210c(c11094m12.f47220p);
                            break;
                        case 10:
                            interfaceC4680c0.mo6193F(c11094m12.f47221q);
                            break;
                        case 11:
                            C11094m1 c11094m13 = c11094m12;
                            interfaceC4680c0.mo6206U(c11094m13.f47222r, c11094m13.f47223s);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            interfaceC4680c0.mo6209b(c11094m12.f47216l);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            interfaceC4680c0.mo6218q(c11094m12.f47200A);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            interfaceC4680c0.mo6223v(c11094m12.f47201B);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            interfaceC4680c0.mo6198L(c11094m12.f47202C);
                            break;
                        case 16:
                            interfaceC4680c0.mo6224x(c11094m12.f47204E);
                            break;
                        case 17:
                            interfaceC4680c0.mo6192D(c11094m12.f47203D);
                            break;
                        case 18:
                            interfaceC4680c0.mo6219r(c11094m12.f47230z);
                            break;
                        case 19:
                            interfaceC4680c0.mo6189A(c11094m12.f47227w);
                            break;
                        default:
                            interfaceC4680c0.mo6197K(c11094m12.f47229y);
                            break;
                    }
                }
            });
        }
        c5637t.m9383b();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: o */
    public final int mo18138o() {
        return this.f46960p.f47222r;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: o0 */
    public final void mo18139o0(List list) {
        if (m18120g1(20)) {
            m18103a1(new C11131z(this, list, 0));
            m18092U0(this.f46960p.f47214j.mo42o(), list);
        }
    }

    /* renamed from: o1 */
    public final void m18140o1(C11094m1 c11094m1, C11088k1 c11088k1) {
        if (mo18156v()) {
            C11094m1 c11094m12 = this.f46943H;
            if (c11094m12 != null) {
                this.f46943H = AbstractC11085j1.m18296k(c11094m12, c11094m1, c11088k1, this.f46969y);
                if (!this.f46955k.isEmpty()) {
                    return;
                }
                c11094m1 = this.f46943H;
                c11088k1 = C11088k1.f47154c;
                this.f46943H = null;
            }
            C11094m1 c11094m13 = this.f46960p;
            C11094m1 m18296k = AbstractC11085j1.m18296k(c11094m13, c11094m1, c11088k1, this.f46969y);
            this.f46960p = m18296k;
            Integer valueOf = (c11094m13.f47208d.equals(c11094m1.f47208d) && c11094m13.f47209e.equals(c11094m1.f47209e)) ? null : Integer.valueOf(m18296k.f47210f);
            Integer valueOf2 = !Objects.equals(c11094m13.m18317s(), m18296k.m18317s()) ? Integer.valueOf(m18296k.f47206b) : null;
            Integer valueOf3 = !c11094m13.f47214j.equals(m18296k.f47214j) ? Integer.valueOf(m18296k.f47215k) : null;
            int i8 = c11094m13.f47225u;
            int i9 = m18296k.f47225u;
            m18137n1(c11094m13, m18296k, valueOf3, (i8 == i9 && c11094m13.f47224t == m18296k.f47224t) ? null : Integer.valueOf(i9), valueOf, valueOf2);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: p */
    public final void mo18141p(boolean z8) {
        if (m18120g1(1)) {
            m18103a1(new C11011D(this, z8, 0));
            m18164x1(z8);
        } else if (z8) {
            AbstractC5622e.m9364k("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: p0 */
    public final void mo18142p0(C4718v0 c4718v0) {
        if (m18120g1(29)) {
            m18103a1(new C0087p(this, 18, c4718v0));
            C11094m1 c11094m1 = this.f46960p;
            if (c4718v0 != c11094m1.f47204E) {
                this.f46960p = c11094m1.m18314o(c4718v0);
                C7470x c7470x = new C7470x(1, c4718v0);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(19, c7470x);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: q */
    public final void mo18143q(Surface surface) {
        if (m18120g1(27)) {
            m18094V0();
            this.f46970z = surface;
            m18106b1(new C11009C(this, surface, 1));
            int i8 = surface == null ? 0 : -1;
            m18131l1(i8, i8);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: q0 */
    public final long mo18144q0() {
        return this.f46960p.f47207c.f47344d;
    }

    /* renamed from: q1 */
    public final void m18145q1(int i8, int i9) {
        int mo42o = this.f46960p.f47214j.mo42o();
        int min = Math.min(i9, mo42o);
        if (i8 >= mo42o || i8 == min || mo42o == 0) {
            return;
        }
        boolean z8 = m18043c1(this.f46960p) >= i8 && m18043c1(this.f46960p) < min;
        C11094m1 m18045i1 = m18045i1(this.f46960p, i8, min, false, mo18074L0(), mo18162x());
        int i10 = this.f46960p.f47207c.f47341a.f18323b;
        m18167y1(m18045i1, 0, null, z8 ? 4 : null, i10 >= i8 && i10 < min ? 3 : null);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: r */
    public final boolean mo18146r() {
        return this.f46960p.f47207c.f47342b;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: r0 */
    public final AbstractC4706p0 mo18147r0() {
        return this.f46960p.f47214j;
    }

    /* renamed from: r1 */
    public final void m18148r1(int i8, int i9, List list) {
        int mo42o = this.f46960p.f47214j.mo42o();
        if (i8 > mo42o) {
            return;
        }
        if (this.f46960p.f47214j.m7797p()) {
            m18161w1(-1, -9223372036854775807L, list, false);
            return;
        }
        int min = Math.min(i9, mo42o);
        C11094m1 m18045i1 = m18045i1(m18044h1(this.f46960p, min, list, mo18074L0(), mo18162x()), i8, min, true, mo18074L0(), mo18162x());
        int i10 = this.f46960p.f47207c.f47341a.f18323b;
        boolean z8 = i10 >= i8 && i10 < min;
        m18167y1(m18045i1, 0, null, z8 ? 4 : null, z8 ? 3 : null);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: s */
    public final void mo18149s(int i8) {
        if (m18120g1(10)) {
            AbstractC3489c.m6489z(i8 >= 0);
            m18103a1(new C11013E(this, i8, 0));
            m18155u1(i8, -9223372036854775807L);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: s0 */
    public final boolean mo18150s0() {
        return this.f46960p.f47223s;
    }

    @Override // p396t3.InterfaceC11119v
    public final void stop() {
        if (m18120g1(3)) {
            m18103a1(new C11128y(this, 7));
            C11094m1 c11094m1 = this.f46960p;
            C11121v1 c11121v1 = this.f46960p.f47207c;
            C4682d0 c4682d0 = c11121v1.f47341a;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            C11121v1 c11121v12 = this.f46960p.f47207c;
            long j8 = c11121v12.f47344d;
            long j9 = c11121v12.f47341a.f18327f;
            int m18291f = AbstractC11085j1.m18291f(j9, j8);
            C11121v1 c11121v13 = this.f46960p.f47207c;
            C11094m1 m18309j = c11094m1.m18309j(new C11121v1(c4682d0, c11121v1.f47342b, elapsedRealtime, j8, j9, m18291f, 0L, c11121v13.f47348h, c11121v13.f47349i, c11121v13.f47341a.f18327f));
            this.f46960p = m18309j;
            if (m18309j.f47229y != 1) {
                this.f46960p = m18309j.m18305f(1, m18309j.f47205a);
                C9091K6 c9091k6 = new C9091K6(11);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(4, c9091k6);
                c5637t.m9383b();
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: t */
    public final long mo18151t() {
        return this.f46960p.f47201B;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: t0 */
    public final void mo18152t0(C4665P c4665p) {
        if (m18120g1(19)) {
            m18103a1(new C0087p(this, 16, c4665p));
            if (this.f46960p.f47217m.equals(c4665p)) {
                return;
            }
            this.f46960p = this.f46960p.m18306g(c4665p);
            C7462t c7462t = new C7462t(c4665p, 1);
            C5637t c5637t = this.f46953i;
            c5637t.m9384c(15, c7462t);
            c5637t.m9383b();
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: u */
    public final void mo18153u(InterfaceC4680c0 interfaceC4680c0) {
        this.f46953i.m9386e(interfaceC4680c0);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: u0 */
    public final void mo18154u0(int i8) {
        if (m18120g1(20)) {
            AbstractC3489c.m6489z(i8 >= 0);
            m18103a1(new C11013E(this, i8, 4));
            m18145q1(i8, i8 + 1);
        }
    }

    /* renamed from: u1 */
    public final void m18155u1(int i8, long j8) {
        int i9;
        int i10;
        C11094m1 c11094m1;
        AbstractC4706p0 abstractC4706p0 = this.f46960p.f47214j;
        if ((abstractC4706p0.m7797p() || i8 < abstractC4706p0.mo42o()) && !mo18146r()) {
            C11094m1 c11094m12 = this.f46960p;
            C11094m1 m18305f = c11094m12.m18305f(c11094m12.f47229y == 1 ? 1 : 2, c11094m12.f47205a);
            C0727i m18114e1 = m18114e1(abstractC4706p0, i8, j8);
            if (m18114e1 == null) {
                long j9 = 0;
                long j10 = j8 != -9223372036854775807L ? j8 : 0L;
                if (j8 != -9223372036854775807L) {
                    j9 = j8;
                }
                i9 = 1;
                i10 = 2;
                C4682d0 c4682d0 = new C4682d0(null, i8, null, null, i8, j10, j9, -1, -1);
                C11094m1 c11094m13 = this.f46960p;
                AbstractC4706p0 abstractC4706p02 = c11094m13.f47214j;
                boolean z8 = this.f46960p.f47207c.f47342b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C11121v1 c11121v1 = this.f46960p.f47207c;
                c11094m1 = m18047k1(c11094m13, abstractC4706p02, c4682d0, new C11121v1(c4682d0, z8, elapsedRealtime, c11121v1.f47344d, j8 == -9223372036854775807L ? 0L : j8, 0, 0L, c11121v1.f47348h, c11121v1.f47349i, j8 == -9223372036854775807L ? 0L : j8), 1);
            } else {
                i9 = 1;
                i10 = 2;
                C11121v1 c11121v12 = m18305f.f47207c;
                int i11 = c11121v12.f47341a.f18326e;
                C4700m0 c4700m0 = new C4700m0();
                abstractC4706p0.mo38f(i11, c4700m0, false);
                C4700m0 c4700m02 = new C4700m0();
                int i12 = m18114e1.f2552a;
                abstractC4706p0.mo38f(i12, c4700m02, false);
                boolean z9 = i11 != i12;
                long m9277V = AbstractC5617G.m9277V(mo18074L0()) - c4700m0.f18399e;
                long j11 = m18114e1.f2553b;
                if (z9 || j11 != m9277V) {
                    C4682d0 c4682d02 = c11121v12.f47341a;
                    AbstractC3489c.m6426F(c4682d02.f18329h == -1);
                    C4682d0 c4682d03 = new C4682d0(null, c4700m0.f18397c, c4682d02.f18324c, null, i11, AbstractC5617G.m9307m0(c4700m0.f18399e + m9277V), AbstractC5617G.m9307m0(c4700m0.f18399e + m9277V), -1, -1);
                    abstractC4706p0.mo38f(i12, c4700m02, false);
                    C4704o0 c4704o0 = new C4704o0();
                    abstractC4706p0.m7796n(c4700m02.f18397c, c4704o0);
                    long m9307m0 = AbstractC5617G.m9307m0(c4700m02.f18399e + j11);
                    C4682d0 c4682d04 = new C4682d0(null, c4700m02.f18397c, c4704o0.f18428c, null, i12, m9307m0, m9307m0, -1, -1);
                    C11094m1 m18307h = m18305f.m18307h(1, c4682d03, c4682d04);
                    if (z9 || j11 < m9277V) {
                        m18305f = m18307h.m18309j(new C11121v1(c4682d04, false, SystemClock.elapsedRealtime(), AbstractC5617G.m9307m0(c4704o0.f18438m), m9307m0, AbstractC11085j1.m18291f(m9307m0, AbstractC5617G.m9307m0(c4704o0.f18438m)), 0L, -9223372036854775807L, -9223372036854775807L, m9307m0));
                    } else {
                        long max = Math.max(0L, AbstractC5617G.m9277V(m18307h.f47207c.f47347g) - (j11 - m9277V));
                        long m9307m02 = AbstractC5617G.m9307m0(c4700m02.f18399e + j11 + max);
                        m18305f = m18307h.m18309j(new C11121v1(c4682d04, false, SystemClock.elapsedRealtime(), AbstractC5617G.m9307m0(c4704o0.f18438m), m9307m02, AbstractC11085j1.m18291f(m9307m02, AbstractC5617G.m9307m0(c4704o0.f18438m)), AbstractC5617G.m9307m0(max), -9223372036854775807L, -9223372036854775807L, m9307m02));
                    }
                }
                c11094m1 = m18305f;
            }
            boolean m7797p = this.f46960p.f47214j.m7797p();
            C11121v1 c11121v13 = c11094m1.f47207c;
            boolean z10 = (m7797p || c11121v13.f47341a.f18323b == this.f46960p.f47207c.f47341a.f18323b) ? false : true;
            if (z10 || c11121v13.f47341a.f18327f != this.f46960p.f47207c.f47341a.f18327f) {
                m18167y1(c11094m1, null, null, Integer.valueOf(i9), z10 ? Integer.valueOf(i10) : null);
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: v */
    public final boolean mo18156v() {
        return this.f46939D != null;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: v0 */
    public final void mo18157v0(C4662M c4662m) {
        if (m18120g1(31)) {
            m18103a1(new C0087p(this, 13, c4662m));
            m18161w1(-1, -9223372036854775807L, Collections.singletonList(c4662m), true);
        }
    }

    /* renamed from: v1 */
    public final void m18158v1(long j8) {
        long mo18074L0 = mo18074L0() + j8;
        long mo18144q0 = mo18144q0();
        if (mo18144q0 != -9223372036854775807L) {
            mo18074L0 = Math.min(mo18074L0, mo18144q0);
        }
        m18155u1(m18043c1(this.f46960p), Math.max(mo18074L0, 0L));
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: w */
    public final long mo18159w() {
        return this.f46960p.f47207c.f47348h;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: w0 */
    public final void mo18160w0() {
        if (m18120g1(26)) {
            m18103a1(new C11128y(this, 15));
            C11094m1 c11094m1 = this.f46960p;
            int i8 = c11094m1.f47222r + 1;
            int i9 = c11094m1.f47221q.f18378c;
            if (i9 == 0 || i8 <= i9) {
                this.f46960p = c11094m1.m18302c(i8, c11094m1.f47223s);
                C11013E c11013e = new C11013E(this, i8, 5);
                C5637t c5637t = this.f46953i;
                c5637t.m9384c(30, c11013e);
                c5637t.m9383b();
            }
        }
    }

    /* renamed from: w1 */
    public final void m18161w1(int i8, long j8, List list, boolean z8) {
        long j9;
        C4682d0 c4682d0;
        C11121v1 c11121v1;
        int i9 = i8;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z9 = false;
        int i10 = 0;
        while (i10 < list.size()) {
            C4662M c4662m = (C4662M) list.get(i10);
            AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
            C4704o0 c4704o0 = new C4704o0();
            int i11 = i10;
            c4704o0.m7791b(0, c4662m, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, i11, i11, 0L);
            arrayList.add(c4704o0);
            C4700m0 c4700m0 = new C4700m0();
            c4700m0.m7788j(null, null, i11, -9223372036854775807L, 0L, C4677b.f18288f, true);
            arrayList2.add(c4700m0);
            i10 = i11 + 1;
        }
        C4702n0 m18042Y0 = m18042Y0(arrayList, arrayList2);
        boolean m7797p = m18042Y0.m7797p();
        C8354n0 c8354n0 = m18042Y0.f18406e;
        if (!m7797p && i9 >= c8354n0.f35982p) {
            throw new C4723y();
        }
        if (z8) {
            i9 = m18042Y0.mo338a(this.f46960p.f47213i);
            j9 = -9223372036854775807L;
        } else if (i9 == -1) {
            C4682d0 c4682d02 = this.f46960p.f47207c.f47341a;
            int i12 = c4682d02.f18323b;
            if (m18042Y0.m7797p() || i12 < c8354n0.f35982p) {
                j9 = c4682d02.f18327f;
                i9 = i12;
            } else {
                i9 = m18042Y0.mo338a(this.f46960p.f47213i);
                j9 = -9223372036854775807L;
                z9 = true;
            }
        } else {
            j9 = j8;
        }
        C0727i m18114e1 = m18114e1(m18042Y0, i9, j9);
        if (m18114e1 == null) {
            C4682d0 c4682d03 = new C4682d0(null, i9, null, null, i9, j9 == -9223372036854775807L ? 0L : j9, j9 == -9223372036854775807L ? 0L : j9, -1, -1);
            c11121v1 = new C11121v1(c4682d03, false, SystemClock.elapsedRealtime(), -9223372036854775807L, j9 == -9223372036854775807L ? 0L : j9, 0, 0L, -9223372036854775807L, -9223372036854775807L, j9 == -9223372036854775807L ? 0L : j9);
            c4682d0 = c4682d03;
        } else {
            C4662M c4662m2 = (C4662M) list.get(i9);
            long j10 = m18114e1.f2553b;
            c4682d0 = new C4682d0(null, i9, c4662m2, null, m18114e1.f2552a, AbstractC5617G.m9307m0(j10), AbstractC5617G.m9307m0(j10), -1, -1);
            c11121v1 = new C11121v1(c4682d0, false, SystemClock.elapsedRealtime(), -9223372036854775807L, AbstractC5617G.m9307m0(j10), 0, 0L, -9223372036854775807L, -9223372036854775807L, AbstractC5617G.m9307m0(j10));
        }
        C11094m1 m18047k1 = m18047k1(this.f46960p, m18042Y0, c4682d0, c11121v1, 4);
        int i13 = m18047k1.f47229y;
        if (i9 != -1 && i13 != 1) {
            i13 = (m18042Y0.m7797p() || z9) ? 4 : 2;
        }
        C11094m1 m18305f = m18047k1.m18305f(i13, this.f46960p.f47205a);
        m18167y1(m18305f, 0, null, !this.f46960p.f47214j.m7797p() ? 4 : null, (this.f46960p.f47214j.m7797p() && m18305f.f47214j.m7797p()) ? null : 3);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: x */
    public final long mo18162x() {
        C11121v1 c11121v1 = this.f46960p.f47207c;
        return !c11121v1.f47342b ? mo18074L0() : c11121v1.f47341a.f18328g;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: x0 */
    public final boolean mo18163x0() {
        return this.f46960p.f47213i;
    }

    /* renamed from: x1 */
    public final void m18164x1(boolean z8) {
        C11094m1 c11094m1 = this.f46960p;
        int i8 = c11094m1.f47228x;
        int i9 = i8 == 1 ? 0 : i8;
        if (c11094m1.f47224t == z8 && i8 == i9) {
            return;
        }
        this.f46941F = AbstractC11085j1.m18293h(c11094m1, this.f46941F, this.f46942G, this.f46945a.f47356r);
        this.f46942G = SystemClock.elapsedRealtime();
        m18167y1(this.f46960p.m18303d(1, i9, z8), null, 1, null, null);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: y */
    public final long mo18165y() {
        return this.f46960p.f47207c.f47347g;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: y0 */
    public final C4718v0 mo18166y0() {
        return this.f46960p.f47204E;
    }

    /* renamed from: y1 */
    public final void m18167y1(C11094m1 c11094m1, Integer num, Integer num2, Integer num3, Integer num4) {
        C11094m1 c11094m12 = this.f46960p;
        this.f46960p = c11094m1;
        m18137n1(c11094m12, c11094m1, num, num2, num3, num4);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: z */
    public final void mo18168z(int i8, long j8) {
        if (m18120g1(10)) {
            AbstractC3489c.m6489z(i8 >= 0);
            m18103a1(new C7170n(j8, this, i8));
            m18155u1(i8, j8);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: z0 */
    public final long mo18169z0() {
        return this.f46960p.f47207c.f47350j;
    }
}
