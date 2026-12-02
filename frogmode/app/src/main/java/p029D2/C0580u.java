package p029D2;

import android.content.Context;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import p003A2.C0031B0;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.C4681d;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4711s;
import p172U1.C4714t0;
import p172U1.C4718v0;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p279g2.InterfaceC7461s0;
import p279g2.InterfaceC7463t0;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8350l0;
import p301i6.C8354n0;
import p301i6.C8377z;

/* renamed from: D2.u */
/* loaded from: classes3.dex */
public final class C0580u extends AbstractC0555A implements InterfaceC7463t0 {

    /* renamed from: k */
    public static final AbstractC8350l0 f2083k = new C8377z(new C0562c(1));

    /* renamed from: c */
    public final Object f2084c;

    /* renamed from: d */
    public final Context f2085d;

    /* renamed from: e */
    public final InterfaceC0582w f2086e;

    /* renamed from: f */
    public C0572m f2087f;

    /* renamed from: g */
    public Thread f2088g;

    /* renamed from: h */
    public C0575p f2089h;

    /* renamed from: i */
    public C4681d f2090i;

    /* renamed from: j */
    public Boolean f2091j;

    public C0580u(C0572m c0572m, InterfaceC0582w interfaceC0582w, Context context) {
        this.f2084c = new Object();
        this.f2085d = context != null ? context.getApplicationContext() : null;
        this.f2086e = interfaceC0582w;
        if (AbstractC5147m.m8426E(c0572m)) {
            this.f2087f = c0572m;
        } else {
            C0572m c0572m2 = C0572m.f2035x0;
            c0572m2.getClass();
            C0571l c0571l = new C0571l(c0572m2);
            c0571l.m7815f(c0572m);
            this.f2087f = new C0572m(c0571l);
        }
        this.f2090i = C4681d.f18301h;
        if (this.f2087f.f2042s0 && context == null) {
            AbstractC5622e.m9364k("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* renamed from: j */
    public static void m1422j(C0031B0 c0031b0, C0572m c0572m, HashMap hashMap) {
        for (int i8 = 0; i8 < c0031b0.f58a; i8++) {
            C4710r0 c4710r0 = (C4710r0) c0572m.f18660D.get(c0031b0.m43a(i8));
            if (c4710r0 != null) {
                C4708q0 c4708q0 = c4710r0.f18496a;
                C4710r0 c4710r02 = (C4710r0) hashMap.get(Integer.valueOf(c4708q0.f18451c));
                if (c4710r02 == null || (c4710r02.f18497b.isEmpty() && !c4710r0.f18497b.isEmpty())) {
                    hashMap.put(Integer.valueOf(c4708q0.f18451c), c4710r0);
                }
            }
        }
    }

    /* renamed from: k */
    public static int m1423k(C4711s c4711s, String str, boolean z8) {
        if (!TextUtils.isEmpty(str) && str.equals(c4711s.f18554d)) {
            return 4;
        }
        String m1424n = m1424n(str);
        String m1424n2 = m1424n(c4711s.f18554d);
        if (m1424n2 == null || m1424n == null) {
            return (z8 && m1424n2 == null) ? 1 : 0;
        }
        if (m1424n2.startsWith(m1424n) || m1424n.startsWith(m1424n2)) {
            return 3;
        }
        String str2 = AbstractC5617G.f22445a;
        return m1424n2.split("-", 2)[0].equals(m1424n.split("-", 2)[0]) ? 2 : 0;
    }

    /* renamed from: n */
    public static String m1424n(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* renamed from: p */
    public static boolean m1425p(C0572m c0572m, int i8, C4711s c4711s) {
        if ((i8 & 3584) == 0) {
            return false;
        }
        C4714t0 c4714t0 = c0572m.f18682u;
        if (c4714t0.f18588c && (i8 & 2048) == 0) {
            return false;
        }
        if (c4714t0.f18587b) {
            boolean z8 = (c4711s.f18543I == 0 && c4711s.f18544J == 0) ? false : true;
            boolean z9 = (i8 & 1024) != 0;
            if (z8 && !z9) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public static Pair m1426q(int i8, C0585z c0585z, int[][][] iArr, InterfaceC0577r interfaceC0577r, Comparator comparator) {
        RandomAccess randomAccess;
        C0585z c0585z2 = c0585z;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (i9 < c0585z2.f2095a) {
            if (i8 == ((int[]) c0585z2.f2096b)[i9]) {
                C0031B0 c0031b0 = ((C0031B0[]) c0585z2.f2098d)[i9];
                for (int i10 = 0; i10 < c0031b0.f58a; i10++) {
                    C4708q0 m43a = c0031b0.m43a(i10);
                    C8354n0 mo90d = interfaceC0577r.mo90d(i9, m43a, iArr[i9][i10]);
                    int i11 = m43a.f18449a;
                    boolean[] zArr = new boolean[i11];
                    for (int i12 = 0; i12 < i11; i12++) {
                        AbstractC0578s abstractC0578s = (AbstractC0578s) mo90d.get(i12);
                        int mo1387a = abstractC0578s.mo1387a();
                        if (!zArr[i12] && mo1387a != 0) {
                            if (mo1387a == 1) {
                                randomAccess = AbstractC8318Q.m13924t(abstractC0578s);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(abstractC0578s);
                                for (int i13 = i12 + 1; i13 < i11; i13++) {
                                    AbstractC0578s abstractC0578s2 = (AbstractC0578s) mo90d.get(i13);
                                    if (abstractC0578s2.mo1387a() == 2 && abstractC0578s.mo1388b(abstractC0578s2)) {
                                        arrayList2.add(abstractC0578s2);
                                        zArr[i13] = true;
                                    }
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                    }
                }
            }
            i9++;
            c0585z2 = c0585z;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i14 = 0; i14 < list.size(); i14++) {
            iArr2[i14] = ((AbstractC0578s) list.get(i14)).f2063o;
        }
        AbstractC0578s abstractC0578s3 = (AbstractC0578s) list.get(0);
        return Pair.create(new C0581v(abstractC0578s3.f2062n, iArr2), Integer.valueOf(abstractC0578s3.f2061m));
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: f */
    public final void mo1378f() {
        C0575p c0575p;
        C0574o c0574o;
        Handler handler;
        synchronized (this.f2084c) {
            try {
                Thread thread = this.f2088g;
                if (thread != null) {
                    AbstractC3489c.m6425E("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (c0575p = this.f2089h) != null) {
            Spatializer spatializer = (Spatializer) c0575p.f2049n;
            if (spatializer != null && (c0574o = (C0574o) c0575p.f2051p) != null && (handler = (Handler) c0575p.f2050o) != null) {
                spatializer.removeOnSpatializerStateChangedListener(c0574o);
                handler.removeCallbacksAndMessages(null);
            }
            this.f2089h = null;
        }
        this.f1943a = null;
        this.f1944b = null;
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: h */
    public final void mo1379h(C4681d c4681d) {
        if (this.f2090i.equals(c4681d)) {
            return;
        }
        this.f2090i = c4681d;
        m1428m();
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: i */
    public final void mo1380i(C4718v0 c4718v0) {
        if (c4718v0 instanceof C0572m) {
            m1430r((C0572m) c4718v0);
        }
        C0571l c0571l = new C0571l(mo1374a());
        c0571l.m7815f(c4718v0);
        m1430r(new C0572m(c0571l));
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final C0572m mo1374a() {
        C0572m c0572m;
        synchronized (this.f2084c) {
            c0572m = this.f2087f;
        }
        return c0572m;
    }

    /* renamed from: m */
    public final void m1428m() {
        boolean z8;
        InterfaceC0557C interfaceC0557C;
        C0575p c0575p;
        synchronized (this.f2084c) {
            try {
                z8 = this.f2087f.f2042s0 && Build.VERSION.SDK_INT >= 32 && (c0575p = this.f2089h) != null && c0575p.f2048m;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z8 || (interfaceC0557C = this.f1943a) == null) {
            return;
        }
        interfaceC0557C.mo1373d();
    }

    /* renamed from: o */
    public final void m1429o(InterfaceC7461s0 interfaceC7461s0) {
        synchronized (this.f2084c) {
            this.f2087f.getClass();
        }
    }

    /* renamed from: r */
    public final void m1430r(C0572m c0572m) {
        boolean equals;
        c0572m.getClass();
        synchronized (this.f2084c) {
            equals = this.f2087f.equals(c0572m);
            this.f2087f = c0572m;
        }
        if (equals) {
            return;
        }
        if (c0572m.f2042s0 && this.f2085d == null) {
            AbstractC5622e.m9364k("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        InterfaceC0557C interfaceC0557C = this.f1943a;
        if (interfaceC0557C != null) {
            interfaceC0557C.mo1373d();
        }
    }

    public C0580u(Context context) {
        this(C0572m.f2035x0, new C2967i(7), context);
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: b */
    public final C0580u mo1375b() {
        return this;
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: d */
    public final void mo1377d() {
    }
}
