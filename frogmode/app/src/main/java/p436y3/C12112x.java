package p436y3;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.session.C6057u;
import android.support.v4.media.session.C6062z;
import android.util.Log;
import com.google.android.gms.internal.cast.C6733p;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import p011B2.C0320d;
import p012B3.C0335e;
import p020C2.C0444d;
import p037E2.RunnableC0732n;
import p055G2.ExecutorC1233r;
import p129P.AbstractC3489c;
import p138Q1.AbstractC3651f;
import p159S4.AbstractC4069E1;
import p188W.AbstractC5147m;
import p189W0.C5197k;
import p279g2.C7400B0;
import p287h1.C7534h;
import p287h1.C7537k;
import p287h1.InterfaceC7535i;
import p304j$.util.Objects;
import p316k1.AbstractC8970b;
import p335m2.C10127h;
import p335m2.RunnableC10124e;
import p386s1.C10872b;

/* renamed from: y3.x */
/* loaded from: classes3.dex */
public final class C12112x {

    /* renamed from: A */
    public int f51074A;

    /* renamed from: B */
    public C6733p f51075B;

    /* renamed from: C */
    public C12113y f51076C;

    /* renamed from: D */
    public C10127h f51077D;

    /* renamed from: E */
    public C6062z f51078E;

    /* renamed from: F */
    public final C12108t f51079F;

    /* renamed from: a */
    public final Context f51080a;

    /* renamed from: b */
    public boolean f51081b;

    /* renamed from: c */
    public C12087W f51082c;

    /* renamed from: d */
    public C12082Q f51083d;

    /* renamed from: e */
    public boolean f51084e;

    /* renamed from: f */
    public C12095g f51085f;

    /* renamed from: g */
    public final ArrayList f51086g = new ArrayList();

    /* renamed from: h */
    public final ArrayList f51087h = new ArrayList();

    /* renamed from: i */
    public final HashMap f51088i = new HashMap();

    /* renamed from: j */
    public final ArrayList f51089j = new ArrayList();

    /* renamed from: k */
    public final ArrayList f51090k = new ArrayList();

    /* renamed from: l */
    public final C5197k f51091l;

    /* renamed from: m */
    public final C12108t f51092m;

    /* renamed from: n */
    public final HandlerC12109u f51093n;

    /* renamed from: o */
    public final boolean f51094o;

    /* renamed from: p */
    public C7400B0 f51095p;

    /* renamed from: q */
    public C12073H f51096q;

    /* renamed from: r */
    public C12066A f51097r;

    /* renamed from: s */
    public C12066A f51098s;

    /* renamed from: t */
    public C12066A f51099t;

    /* renamed from: u */
    public AbstractC12102n f51100u;

    /* renamed from: v */
    public C12066A f51101v;

    /* renamed from: w */
    public AbstractC12101m f51102w;

    /* renamed from: x */
    public final HashMap f51103x;

    /* renamed from: y */
    public C12098j f51104y;

    /* renamed from: z */
    public C12098j f51105z;

    public C12112x(Context context) {
        C5197k c5197k = new C5197k(4, (byte) 0);
        c5197k.f20936d = 0;
        c5197k.f20937e = 3;
        this.f51091l = c5197k;
        this.f51092m = new C12108t(this);
        this.f51093n = new HandlerC12109u(this);
        this.f51103x = new HashMap();
        this.f51079F = new C12108t(this);
        this.f51080a = context;
        this.f51094o = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
    }

    /* renamed from: a */
    public final void m19336a(AbstractC12103o abstractC12103o, boolean z8) {
        if (m19339d(abstractC12103o) == null) {
            C12114z c12114z = new C12114z(abstractC12103o, z8);
            this.f51089j.add(c12114z);
            C12112x c12112x = C12068C.f50929c;
            this.f51093n.m19335b(Secp256k1CFunctions.SECP256K1_CONTEXT_SIGN, c12114z);
            m19349n(c12114z, abstractC12103o.f51057s);
            C12068C.m19243b();
            abstractC12103o.f51054p = this.f51092m;
            abstractC12103o.m19328h(this.f51104y);
        }
    }

    /* renamed from: b */
    public final String m19337b(C12114z c12114z, String str) {
        String flattenToShortString = ((ComponentName) c12114z.f51119d.f49597n).flattenToShortString();
        boolean z8 = c12114z.f51118c;
        String m8428G = z8 ? str : AbstractC5147m.m8428G(flattenToShortString, ":", str);
        HashMap hashMap = this.f51088i;
        if (!z8) {
            ArrayList arrayList = this.f51087h;
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    i8 = -1;
                    break;
                }
                if (((C12066A) arrayList.get(i8)).f50909c.equals(m8428G)) {
                    break;
                }
                i8++;
            }
            if (i8 >= 0) {
                Log.w("MediaRouter", AbstractC5147m.m8445p("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i9 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String m7231q = AbstractC4069E1.m7231q(m8428G, i9, "_");
                    int size2 = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            i10 = -1;
                            break;
                        }
                        if (((C12066A) arrayList.get(i10)).f50909c.equals(m7231q)) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 < 0) {
                        hashMap.put(new C10872b(flattenToShortString, str), m7231q);
                        return m7231q;
                    }
                    i9++;
                }
            }
        }
        hashMap.put(new C10872b(flattenToShortString, str), m8428G);
        return m8428G;
    }

    /* renamed from: c */
    public final C12066A m19338c() {
        ArrayList arrayList = this.f51087h;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C12066A c12066a = (C12066A) obj;
            if (c12066a != this.f51097r && c12066a.m19226c() == this.f51082c && c12066a.m19236m("android.media.intent.category.LIVE_AUDIO") && !c12066a.m19236m("android.media.intent.category.LIVE_VIDEO") && c12066a.m19229f()) {
                return c12066a;
            }
        }
        return this.f51097r;
    }

    /* renamed from: d */
    public final C12114z m19339d(AbstractC12103o abstractC12103o) {
        ArrayList arrayList = this.f51089j;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C12114z) arrayList.get(i8)).f51116a == abstractC12103o) {
                return (C12114z) arrayList.get(i8);
            }
        }
        return null;
    }

    /* renamed from: e */
    public final C12066A m19340e() {
        C12066A c12066a = this.f51099t;
        if (c12066a != null) {
            return c12066a;
        }
        throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
    }

    /* renamed from: f */
    public final boolean m19341f() {
        if (!this.f51084e) {
            return false;
        }
        C12073H c12073h = this.f51096q;
        return c12073h == null || c12073h.f50934a;
    }

    /* renamed from: g */
    public final void m19342g() {
        if (this.f51099t.m19228e()) {
            List<C12066A> unmodifiableList = Collections.unmodifiableList(this.f51099t.f50927u);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((C12066A) it.next()).f50909c);
            }
            HashMap hashMap = this.f51103x;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    AbstractC12102n abstractC12102n = (AbstractC12102n) entry.getValue();
                    abstractC12102n.mo19269h(0);
                    abstractC12102n.mo19265d();
                    it2.remove();
                }
            }
            for (C12066A c12066a : unmodifiableList) {
                if (!hashMap.containsKey(c12066a.f50909c)) {
                    AbstractC12102n mo19278e = c12066a.m19226c().mo19278e(c12066a.f50908b, this.f51099t.f50908b);
                    mo19278e.mo19266e();
                    hashMap.put(c12066a.f50909c, mo19278e);
                }
            }
        }
    }

    /* renamed from: h */
    public final void m19343h(C12112x c12112x, C12066A c12066a, AbstractC12102n abstractC12102n, int i8, C12066A c12066a2, ArrayList arrayList) {
        final C6733p c6733p;
        C12113y c12113y = this.f51076C;
        if (c12113y != null) {
            c12113y.m19352a();
            this.f51076C = null;
        }
        C12113y c12113y2 = new C12113y(c12112x, c12066a, abstractC12102n, i8, c12066a2, arrayList);
        this.f51076C = c12113y2;
        if (c12113y2.f51107b != 3 || (c6733p = this.f51075B) == null) {
            c12113y2.m19353b();
            return;
        }
        final C12066A c12066a3 = this.f51099t;
        final C12066A c12066a4 = c12113y2.f51109d;
        C6733p.f27142c.m3977b("Prepare transfer from Route(%s) to Route(%s)", c12066a3, c12066a4);
        C7537k m6443W = AbstractC3489c.m6443W(new InterfaceC7535i() { // from class: com.google.android.gms.internal.cast.n
            @Override // p287h1.InterfaceC7535i
            /* renamed from: h */
            public final Object mo91h(C7534h c7534h) {
                C6733p c6733p2 = C6733p.this;
                c6733p2.getClass();
                return Boolean.valueOf(c6733p2.f27144b.post(new RunnableC6729o(c6733p2, c12066a3, c12066a4, c7534h)));
            }
        });
        C12113y c12113y3 = this.f51076C;
        C12112x c12112x2 = (C12112x) c12113y3.f51112g.get();
        if (c12112x2 == null || c12112x2.f51076C != c12113y3) {
            Log.w("MediaRouter", "Router is released. Cancel transfer");
            c12113y3.m19352a();
        } else {
            if (c12113y3.f51113h != null) {
                throw new IllegalStateException("future is already set");
            }
            c12113y3.f51113h = m6443W;
            RunnableC10124e runnableC10124e = new RunnableC10124e(19, c12113y3);
            HandlerC12109u handlerC12109u = c12112x2.f51093n;
            Objects.requireNonNull(handlerC12109u);
            m6443W.f31026n.mo11832c(runnableC10124e, new ExecutorC1233r(5, handlerC12109u));
        }
    }

    /* renamed from: i */
    public final void m19344i(AbstractC12103o abstractC12103o) {
        C12114z m19339d = m19339d(abstractC12103o);
        if (m19339d != null) {
            abstractC12103o.getClass();
            C12068C.m19243b();
            abstractC12103o.f51054p = null;
            abstractC12103o.m19328h(null);
            m19349n(m19339d, null);
            this.f51093n.m19335b(514, m19339d);
            this.f51089j.remove(m19339d);
        }
    }

    /* renamed from: j */
    public final void m19345j(C12066A c12066a, int i8) {
        if (!this.f51087h.contains(c12066a)) {
            Log.w("MediaRouter", "Ignoring attempt to select removed route: " + c12066a);
            return;
        }
        if (!c12066a.f50913g) {
            Log.w("MediaRouter", "Ignoring attempt to select disabled route: " + c12066a);
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            AbstractC12103o m19226c = c12066a.m19226c();
            C12095g c12095g = this.f51085f;
            if (m19226c == c12095g && this.f51099t != c12066a) {
                String str = c12066a.f50908b;
                MediaRoute2Info m19314i = c12095g.m19314i(str);
                if (m19314i != null) {
                    c12095g.f51023u.transferTo(m19314i);
                    return;
                }
                Log.w("MR2Provider", "transferTo: Specified route not found. routeId=" + str);
                return;
            }
        }
        m19346k(c12066a, i8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r0 == r11) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a8  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19346k(C12066A c12066a, int i8) {
        C0320d c0320d;
        if (C12068C.f50929c != null) {
            if (this.f51098s != null) {
                c12066a.getClass();
                C12068C.m19243b();
                C12066A c12066a2 = C12068C.m19244c().f51097r;
                if (c12066a2 == null) {
                    throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                }
            }
            if (this.f51099t != c12066a) {
                return;
            }
            if (this.f51101v != null) {
                this.f51101v = null;
                AbstractC12101m abstractC12101m = this.f51102w;
                if (abstractC12101m != null) {
                    abstractC12101m.mo19269h(3);
                    this.f51102w.mo19265d();
                    this.f51102w = null;
                }
            }
            if (m19341f() && (c0320d = c12066a.f50907a.f51120e) != null && c0320d.f1022n) {
                AbstractC12101m mo19276c = c12066a.m19226c().mo19276c(c12066a.f50908b);
                if (mo19276c != null) {
                    Executor m15039x = AbstractC8970b.m15039x(this.f51080a);
                    C12108t c12108t = this.f51079F;
                    synchronized (mo19276c.f51046a) {
                        try {
                            if (m15039x == null) {
                                throw new NullPointerException("Executor shouldn't be null");
                            }
                            if (c12108t == null) {
                                throw new NullPointerException("Listener shouldn't be null");
                            }
                            mo19276c.f51047b = m15039x;
                            mo19276c.f51048c = c12108t;
                            ArrayList arrayList = mo19276c.f51050e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                C12097i c12097i = mo19276c.f51049d;
                                ArrayList arrayList2 = mo19276c.f51050e;
                                mo19276c.f51049d = null;
                                mo19276c.f51050e = null;
                                mo19276c.f51047b.execute(new RunnableC12099k(mo19276c, c12108t, c12097i, arrayList2, 0));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    this.f51101v = c12066a;
                    this.f51102w = mo19276c;
                    mo19276c.mo19266e();
                    return;
                }
                Log.w("MediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + c12066a);
            }
            AbstractC12102n mo19277d = c12066a.m19226c().mo19277d(c12066a.f50908b);
            if (mo19277d != null) {
                mo19277d.mo19266e();
            }
            if (this.f51099t != null) {
                m19343h(this, c12066a, mo19277d, i8, null, null);
                return;
            }
            this.f51099t = c12066a;
            this.f51100u = mo19277d;
            Message obtainMessage = this.f51093n.obtainMessage(262, new C10872b(null, c12066a));
            obtainMessage.arg1 = i8;
            obtainMessage.sendToTarget();
            return;
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (int i9 = 3; i9 < stackTrace.length; i9++) {
            StackTraceElement stackTraceElement = stackTrace[i9];
            sb.append(stackTraceElement.getClassName());
            sb.append(".");
            sb.append(stackTraceElement.getMethodName());
            sb.append(":");
            sb.append(stackTraceElement.getLineNumber());
            sb.append("  ");
        }
        if (C12068C.f50929c == null) {
            Log.w("MediaRouter", "setSelectedRouteInternal is called while sGlobal is null: pkgName=" + this.f51080a.getPackageName() + ", callers=" + ((Object) sb));
        } else {
            Log.w("MediaRouter", "Default route is selected while a BT route is available: pkgName=" + this.f51080a.getPackageName() + ", callers=" + ((Object) sb));
        }
        if (this.f51099t != c12066a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x014f, code lost:
    
        if (r26.f51105z.m19325b() == r1) goto L82;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19347l() {
        long j8;
        C0444d c0444d;
        ArrayList arrayList;
        int i8 = 1;
        C0444d c0444d2 = new C0444d(7, (byte) 0);
        C7400B0 c7400b0 = this.f51095p;
        long j9 = 0;
        c7400b0.f30322m = 0L;
        c7400b0.f30324o = false;
        c7400b0.f30323n = SystemClock.elapsedRealtime();
        ((Handler) c7400b0.f30325p).removeCallbacks((RunnableC0732n) c7400b0.f30326q);
        ArrayList arrayList2 = this.f51086g;
        int size = arrayList2.size();
        int i9 = 0;
        boolean z8 = false;
        while (true) {
            size--;
            boolean z9 = this.f51094o;
            if (size < 0) {
                C0444d c0444d3 = c0444d2;
                long j10 = j9;
                C7400B0 c7400b02 = this.f51095p;
                if (c7400b02.f30324o) {
                    long j11 = c7400b02.f30322m;
                    if (j11 > j10) {
                        ((Handler) c7400b02.f30325p).postDelayed((RunnableC0732n) c7400b02.f30326q, j11);
                    }
                }
                boolean z10 = c7400b02.f30324o;
                this.f51074A = i9;
                C12104p m1053i = z8 ? c0444d3.m1053i() : C12104p.f51059c;
                C12104p m1053i2 = c0444d3.m1053i();
                if (m19341f()) {
                    C12098j c12098j = this.f51105z;
                    if (c12098j != null) {
                        c12098j.m19324a();
                        if (c12098j.f51035b.equals(m1053i2)) {
                        }
                    }
                    if (!m1053i2.m19332d() || z10) {
                        this.f51105z = new C12098j(m1053i2, z10);
                    } else if (this.f51105z != null) {
                        this.f51105z = null;
                    }
                    C12112x c12112x = C12068C.f50929c;
                    this.f51085f.m19328h(this.f51105z);
                }
                C12098j c12098j2 = this.f51104y;
                if (c12098j2 != null) {
                    c12098j2.m19324a();
                    if (c12098j2.f51035b.equals(m1053i) && this.f51104y.m19325b() == z10) {
                        return;
                    }
                }
                if (!m1053i.m19332d() || z10) {
                    this.f51104y = new C12098j(m1053i, z10);
                } else if (this.f51104y == null) {
                    return;
                } else {
                    this.f51104y = null;
                }
                C12112x c12112x2 = C12068C.f50929c;
                if (z8 && !z10 && z9) {
                    Log.i("MediaRouter", "Forcing passive route discovery on a low-RAM device, system performance may be affected.  Please consider using CALLBACK_FLAG_REQUEST_DISCOVERY instead of CALLBACK_FLAG_FORCE_DISCOVERY.");
                }
                ArrayList arrayList3 = this.f51089j;
                int size2 = arrayList3.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    AbstractC12103o abstractC12103o = ((C12114z) arrayList3.get(i10)).f51116a;
                    if (abstractC12103o != this.f51085f) {
                        abstractC12103o.m19328h(this.f51104y);
                    }
                }
                return;
            }
            C12068C c12068c = (C12068C) ((WeakReference) arrayList2.get(size)).get();
            if (c12068c == null) {
                arrayList2.remove(size);
            } else {
                ArrayList arrayList4 = c12068c.f50931b;
                int size3 = arrayList4.size();
                i9 += size3;
                int i11 = 0;
                while (i11 < size3) {
                    C12106r c12106r = (C12106r) arrayList4.get(i11);
                    C12104p c12104p = c12106r.f51064c;
                    if (c12104p == null) {
                        throw new IllegalArgumentException("selector must not be null");
                    }
                    ArrayList m19331c = c12104p.m19331c();
                    if (m19331c.isEmpty()) {
                        j8 = j9;
                    } else {
                        int size4 = m19331c.size();
                        j8 = j9;
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj = m19331c.get(i12);
                            i12 += i8;
                            String str = (String) obj;
                            if (str == null) {
                                throw new IllegalArgumentException("category must not be null");
                            }
                            if (c0444d2.f1551n == null) {
                                c0444d2.f1551n = new ArrayList();
                            }
                            if (!c0444d2.f1551n.contains(str)) {
                                c0444d2.f1551n.add(str);
                            }
                            i8 = 1;
                        }
                    }
                    boolean z11 = (c12106r.f51065d & 1) != 0;
                    C7400B0 c7400b03 = this.f51095p;
                    long j12 = c12106r.f51066e;
                    if (z11) {
                        c0444d = c0444d2;
                        arrayList = arrayList2;
                        long j13 = c7400b03.f30323n;
                        if (j13 - j12 < 30000) {
                            c7400b03.f30322m = Math.max(c7400b03.f30322m, (j12 + 30000) - j13);
                            c7400b03.f30324o = true;
                        }
                    } else {
                        c7400b03.getClass();
                        c0444d = c0444d2;
                        arrayList = arrayList2;
                    }
                    if (z11) {
                        z8 = true;
                    }
                    int i13 = c12106r.f51065d;
                    if ((i13 & 4) != 0 && !z9) {
                        z8 = true;
                    }
                    if ((i13 & 8) != 0) {
                        z8 = true;
                    }
                    i11++;
                    c0444d2 = c0444d;
                    j9 = j8;
                    arrayList2 = arrayList;
                    i8 = 1;
                }
            }
            c0444d2 = c0444d2;
            j9 = j9;
            arrayList2 = arrayList2;
            i8 = 1;
        }
    }

    /* renamed from: m */
    public final void m19348m() {
        MediaRouter2.RoutingController routingController;
        C12066A c12066a = this.f51099t;
        if (c12066a == null) {
            C10127h c10127h = this.f51077D;
            if (c10127h != null) {
                c10127h.m16239q();
                return;
            }
            return;
        }
        int i8 = c12066a.f50921o;
        C5197k c5197k = this.f51091l;
        c5197k.f20934b = i8;
        c5197k.f20935c = c12066a.f50922p;
        c5197k.f20936d = (!c12066a.m19228e() || C12068C.m19249h()) ? c12066a.f50920n : 0;
        c5197k.f20937e = this.f51099t.f50918l;
        if (m19341f() && this.f51099t.m19226c() == this.f51085f) {
            AbstractC12102n abstractC12102n = this.f51100u;
            int i9 = C12095g.f51019D;
            c5197k.f20938f = ((abstractC12102n instanceof C12090b) && (routingController = ((C12090b) abstractC12102n).f51004g) != null) ? routingController.getId() : null;
        } else {
            c5197k.f20938f = null;
        }
        ArrayList arrayList = this.f51090k;
        if (arrayList.size() > 0) {
            ((AbstractC12111w) arrayList.get(0)).getClass();
            throw null;
        }
        C10127h c10127h2 = this.f51077D;
        if (c10127h2 != null) {
            C12066A c12066a2 = this.f51099t;
            C12066A c12066a3 = this.f51097r;
            if (c12066a3 == null) {
                throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
            }
            if (c12066a2 == c12066a3 || c12066a2 == this.f51098s) {
                c10127h2.m16239q();
                return;
            }
            int i10 = c5197k.f20936d == 1 ? 2 : 0;
            int i11 = c5197k.f20935c;
            int i12 = c5197k.f20934b;
            String str = (String) c5197k.f20938f;
            C6062z c6062z = (C6062z) c10127h2.f43374n;
            if (c6062z != null) {
                C0335e c0335e = (C0335e) c10127h2.f43375o;
                if (c0335e != null && i10 == 0 && i11 == 0) {
                    c0335e.f1108c = i12;
                    AbstractC3651f.m6772a(c0335e.m848b(), i12);
                    return;
                }
                C0335e c0335e2 = new C0335e(c10127h2, i10, i11, i12, str);
                c10127h2.f43375o = c0335e2;
                C6057u c6057u = (C6057u) c6062z.f24121n;
                c6057u.getClass();
                c6057u.f24108a.setPlaybackToRemote(c0335e2.m848b());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r21 == r19.f51082c.f51057s) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017b A[LOOP:5: B:74:0x0179->B:75:0x017b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0196 A[LOOP:6: B:78:0x0194->B:79:0x0196, LOOP_END] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19349n(C12114z c12114z, C0320d c0320d) {
        boolean z8;
        int i8;
        int size;
        int size2;
        int i9;
        if (c12114z.f51120e != c0320d) {
            c12114z.f51120e = c0320d;
            ArrayList arrayList = this.f51087h;
            ArrayList arrayList2 = c12114z.f51117b;
            HandlerC12109u handlerC12109u = this.f51093n;
            if (c0320d != null) {
                List<C12097i> list = (List) c0320d.f1023o;
                int size3 = list.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    C12097i c12097i = (C12097i) list.get(i10);
                    if (c12097i != null && c12097i.m19323e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i11 = 0;
                boolean z9 = false;
                for (C12097i c12097i2 : list) {
                    if (c12097i2 == null || !c12097i2.m19323e()) {
                        Log.w("MediaRouter", "Ignoring invalid system route descriptor: " + c12097i2);
                    } else {
                        String m19322d = c12097i2.m19322d();
                        int size4 = arrayList2.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size4) {
                                i12 = -1;
                                break;
                            } else if (((C12066A) arrayList2.get(i12)).f50908b.equals(m19322d)) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                        if (i12 < 0) {
                            C12066A c12066a = new C12066A(c12114z, m19322d, m19337b(c12114z, m19322d));
                            i9 = i11 + 1;
                            arrayList2.add(i11, c12066a);
                            arrayList.add(c12066a);
                            if (c12097i2.m19321c().size() > 0) {
                                arrayList3.add(new C10872b(c12066a, c12097i2));
                            } else {
                                c12066a.m19232i(c12097i2);
                                C12112x c12112x = C12068C.f50929c;
                                handlerC12109u.m19335b(Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY, c12066a);
                            }
                        } else if (i12 < i11) {
                            Log.w("MediaRouter", "Ignoring route descriptor with duplicate id: " + c12097i2);
                        } else {
                            C12066A c12066a2 = (C12066A) arrayList2.get(i12);
                            i9 = i11 + 1;
                            Collections.swap(arrayList2, i12, i11);
                            if (c12097i2.m19321c().size() > 0) {
                                arrayList4.add(new C10872b(c12066a2, c12097i2));
                            } else if (m19350o(c12066a2, c12097i2) != 0 && c12066a2 == this.f51099t) {
                                i11 = i9;
                                z9 = true;
                            }
                        }
                        i11 = i9;
                    }
                }
                int size5 = arrayList3.size();
                int i13 = 0;
                while (i13 < size5) {
                    Object obj = arrayList3.get(i13);
                    i13++;
                    C10872b c10872b = (C10872b) obj;
                    C12066A c12066a3 = (C12066A) c10872b.f46268a;
                    c12066a3.m19232i((C12097i) c10872b.f46269b);
                    C12112x c12112x2 = C12068C.f50929c;
                    handlerC12109u.m19335b(Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY, c12066a3);
                }
                int size6 = arrayList4.size();
                boolean z10 = z9;
                int i14 = 0;
                while (i14 < size6) {
                    Object obj2 = arrayList4.get(i14);
                    i14++;
                    C10872b c10872b2 = (C10872b) obj2;
                    C12066A c12066a4 = (C12066A) c10872b2.f46268a;
                    if (m19350o(c12066a4, (C12097i) c10872b2.f46269b) != 0 && c12066a4 == this.f51099t) {
                        z10 = true;
                    }
                }
                z8 = z10;
                i8 = i11;
                for (size = arrayList2.size() - 1; size >= i8; size--) {
                    C12066A c12066a5 = (C12066A) arrayList2.get(size);
                    c12066a5.m19232i(null);
                    arrayList.remove(c12066a5);
                }
                m19351p(z8);
                for (size2 = arrayList2.size() - 1; size2 >= i8; size2--) {
                    C12066A c12066a6 = (C12066A) arrayList2.remove(size2);
                    C12112x c12112x3 = C12068C.f50929c;
                    handlerC12109u.m19335b(Secp256k1CFunctions.SECP256K1_EC_COMPRESSED, c12066a6);
                }
                C12112x c12112x4 = C12068C.f50929c;
                handlerC12109u.m19335b(515, c12114z);
            }
            Log.w("MediaRouter", "Ignoring invalid provider descriptor: " + c0320d);
            z8 = false;
            i8 = 0;
            while (size >= i8) {
            }
            m19351p(z8);
            while (size2 >= i8) {
            }
            C12112x c12112x42 = C12068C.f50929c;
            handlerC12109u.m19335b(515, c12114z);
        }
    }

    /* renamed from: o */
    public final int m19350o(C12066A c12066a, C12097i c12097i) {
        int m19232i = c12066a.m19232i(c12097i);
        if (m19232i != 0) {
            int i8 = m19232i & 1;
            HandlerC12109u handlerC12109u = this.f51093n;
            if (i8 != 0) {
                C12112x c12112x = C12068C.f50929c;
                handlerC12109u.m19335b(259, c12066a);
            }
            if ((m19232i & 2) != 0) {
                C12112x c12112x2 = C12068C.f50929c;
                handlerC12109u.m19335b(260, c12066a);
            }
            if ((m19232i & 4) != 0) {
                C12112x c12112x3 = C12068C.f50929c;
                handlerC12109u.m19335b(261, c12066a);
            }
        }
        return m19232i;
    }

    /* renamed from: p */
    public final void m19351p(boolean z8) {
        C12066A c12066a = this.f51097r;
        if (c12066a != null && !c12066a.m19229f()) {
            Log.i("MediaRouter", "Clearing the default route because it is no longer selectable: " + this.f51097r);
            this.f51097r = null;
        }
        C12066A c12066a2 = this.f51097r;
        ArrayList arrayList = this.f51087h;
        if (c12066a2 == null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    break;
                }
                Object obj = arrayList.get(i8);
                i8++;
                C12066A c12066a3 = (C12066A) obj;
                if (c12066a3.m19226c() == this.f51082c && c12066a3.f50908b.equals("DEFAULT_ROUTE") && c12066a3.m19229f()) {
                    this.f51097r = c12066a3;
                    Log.i("MediaRouter", "Found default route: " + this.f51097r);
                    break;
                }
            }
        }
        C12066A c12066a4 = this.f51098s;
        if (c12066a4 != null && !c12066a4.m19229f()) {
            Log.i("MediaRouter", "Clearing the bluetooth route because it is no longer selectable: " + this.f51098s);
            this.f51098s = null;
        }
        if (this.f51098s == null && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size2) {
                    break;
                }
                Object obj2 = arrayList.get(i9);
                i9++;
                C12066A c12066a5 = (C12066A) obj2;
                if (c12066a5.m19226c() == this.f51082c && c12066a5.m19236m("android.media.intent.category.LIVE_AUDIO") && !c12066a5.m19236m("android.media.intent.category.LIVE_VIDEO") && c12066a5.m19229f()) {
                    this.f51098s = c12066a5;
                    Log.i("MediaRouter", "Found bluetooth route: " + this.f51098s);
                    break;
                }
            }
        }
        C12066A c12066a6 = this.f51099t;
        if (c12066a6 == null || !c12066a6.f50913g) {
            Log.i("MediaRouter", "Unselecting the current route because it is no longer selectable: " + this.f51099t);
            m19346k(m19338c(), 0);
            return;
        }
        if (z8) {
            m19342g();
            m19348m();
        }
    }
}
