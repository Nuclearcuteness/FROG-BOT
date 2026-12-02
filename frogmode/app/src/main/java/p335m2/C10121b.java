package p335m2;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.HandlerC6042f;
import android.support.v4.media.session.HandlerC6053q;
import android.util.Pair;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p003A2.C0105y;
import p029D2.C0575p;
import p070I0.AbstractC1558M;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4687g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5628k;
import p262e2.InterfaceC6934a;
import p288h2.C7541b;
import p288h2.C7557r;
import p320k5.C9091K6;

/* renamed from: m2.b */
/* loaded from: classes3.dex */
public final class C10121b implements InterfaceC10129j {

    /* renamed from: a */
    public final List f43319a;

    /* renamed from: b */
    public final InterfaceC10140u f43320b;

    /* renamed from: c */
    public final C7541b f43321c;

    /* renamed from: d */
    public final C10122c f43322d;

    /* renamed from: e */
    public final boolean f43323e;

    /* renamed from: f */
    public final boolean f43324f;

    /* renamed from: g */
    public final HashMap f43325g;

    /* renamed from: h */
    public final C5628k f43326h;

    /* renamed from: i */
    public final C2967i f43327i;

    /* renamed from: j */
    public final C7557r f43328j;

    /* renamed from: k */
    public final C0575p f43329k;

    /* renamed from: l */
    public final UUID f43330l;

    /* renamed from: m */
    public final Looper f43331m;

    /* renamed from: n */
    public final HandlerC6053q f43332n;

    /* renamed from: o */
    public int f43333o;

    /* renamed from: p */
    public int f43334p;

    /* renamed from: q */
    public HandlerThread f43335q;

    /* renamed from: r */
    public HandlerC6042f f43336r;

    /* renamed from: s */
    public InterfaceC6934a f43337s;

    /* renamed from: t */
    public C10128i f43338t;

    /* renamed from: u */
    public byte[] f43339u;

    /* renamed from: v */
    public byte[] f43340v;

    /* renamed from: w */
    public C10138s f43341w;

    /* renamed from: x */
    public C10139t f43342x;

    public C10121b(UUID uuid, InterfaceC10140u interfaceC10140u, C7541b c7541b, C10122c c10122c, List list, boolean z8, boolean z9, byte[] bArr, HashMap hashMap, C0575p c0575p, Looper looper, C2967i c2967i, C7557r c7557r) {
        this.f43330l = uuid;
        this.f43321c = c7541b;
        this.f43322d = c10122c;
        this.f43320b = interfaceC10140u;
        this.f43323e = z8;
        this.f43324f = z9;
        if (bArr != null) {
            this.f43340v = bArr;
            this.f43319a = null;
        } else {
            list.getClass();
            this.f43319a = Collections.unmodifiableList(list);
        }
        this.f43325g = hashMap;
        this.f43329k = c0575p;
        this.f43326h = new C5628k();
        this.f43327i = c2967i;
        this.f43328j = c7557r;
        this.f43333o = 2;
        this.f43331m = looper;
        this.f43332n = new HandlerC6053q(this, looper, 4);
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: a */
    public final void mo16194a(C10132m c10132m) {
        m16209p();
        if (this.f43334p < 0) {
            AbstractC5622e.m9357d("DefaultDrmSession", "Session reference count less than zero: " + this.f43334p);
            this.f43334p = 0;
        }
        if (c10132m != null) {
            C5628k c5628k = this.f43326h;
            synchronized (c5628k.f22484m) {
                try {
                    ArrayList arrayList = new ArrayList(c5628k.f22487p);
                    arrayList.add(c10132m);
                    c5628k.f22487p = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) c5628k.f22485n.get(c10132m);
                    if (num == null) {
                        HashSet hashSet = new HashSet(c5628k.f22486o);
                        hashSet.add(c10132m);
                        c5628k.f22486o = Collections.unmodifiableSet(hashSet);
                    }
                    c5628k.f22485n.put(c10132m, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } finally {
                }
            }
        }
        int i8 = this.f43334p + 1;
        this.f43334p = i8;
        if (i8 == 1) {
            AbstractC3489c.m6426F(this.f43333o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f43335q = handlerThread;
            handlerThread.start();
            this.f43336r = new HandlerC6042f(this, this.f43335q.getLooper());
            if (m16207n()) {
                m16203j(true);
            }
        } else if (c10132m != null && m16204k() && this.f43326h.m9380a(c10132m) == 1) {
            c10132m.m16250c(this.f43333o);
        }
        C10126g c10126g = this.f43322d.f43343a;
        if (c10126g.f43369w != -9223372036854775807L) {
            c10126g.f43372z.remove(this);
            Handler handler = c10126g.f43355F;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: b */
    public final boolean mo16195b() {
        m16209p();
        return this.f43323e;
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: c */
    public final UUID mo16196c() {
        m16209p();
        return this.f43330l;
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: d */
    public final int mo16197d() {
        m16209p();
        return this.f43333o;
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: e */
    public final void mo16198e(C10132m c10132m) {
        m16209p();
        int i8 = this.f43334p;
        if (i8 <= 0) {
            AbstractC5622e.m9357d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i9 = i8 - 1;
        this.f43334p = i9;
        if (i9 == 0) {
            this.f43333o = 0;
            HandlerC6053q handlerC6053q = this.f43332n;
            String str = AbstractC5617G.f22445a;
            handlerC6053q.removeCallbacksAndMessages(null);
            HandlerC6042f handlerC6042f = this.f43336r;
            synchronized (handlerC6042f) {
                handlerC6042f.removeCallbacksAndMessages(null);
                handlerC6042f.f24087b = true;
            }
            this.f43336r = null;
            this.f43335q.quit();
            this.f43335q = null;
            this.f43337s = null;
            this.f43338t = null;
            this.f43341w = null;
            this.f43342x = null;
            byte[] bArr = this.f43339u;
            if (bArr != null) {
                this.f43320b.mo8993o(bArr);
                this.f43339u = null;
            }
        }
        if (c10132m != null) {
            this.f43326h.m9381b(c10132m);
            if (this.f43326h.m9380a(c10132m) == 0) {
                c10132m.m16252e();
            }
        }
        C10122c c10122c = this.f43322d;
        int i10 = this.f43334p;
        C10126g c10126g = c10122c.f43343a;
        if (i10 == 1 && c10126g.f43350A > 0 && c10126g.f43369w != -9223372036854775807L) {
            c10126g.f43372z.add(this);
            Handler handler = c10126g.f43355F;
            handler.getClass();
            handler.postAtTime(new RunnableC10124e(1, this), this, SystemClock.uptimeMillis() + c10126g.f43369w);
        } else if (i10 == 0) {
            c10126g.f43370x.remove(this);
            if (c10126g.f43352C == this) {
                c10126g.f43352C = null;
            }
            if (c10126g.f43353D == this) {
                c10126g.f43353D = null;
            }
            C7541b c7541b = c10126g.f43366t;
            HashSet hashSet = (HashSet) c7541b.f31039m;
            hashSet.remove(this);
            if (((C10121b) c7541b.f31040n) == this) {
                c7541b.f31040n = null;
                if (!hashSet.isEmpty()) {
                    C10121b c10121b = (C10121b) hashSet.iterator().next();
                    c7541b.f31040n = c10121b;
                    C10139t mo8965I = c10121b.f43320b.mo8965I();
                    c10121b.f43342x = mo8965I;
                    HandlerC6042f handlerC6042f2 = c10121b.f43336r;
                    String str2 = AbstractC5617G.f22445a;
                    mo8965I.getClass();
                    handlerC6042f2.getClass();
                    handlerC6042f2.obtainMessage(1, new C10120a(C0105y.f406d.getAndIncrement(), true, SystemClock.elapsedRealtime(), mo8965I)).sendToTarget();
                }
            }
            if (c10126g.f43369w != -9223372036854775807L) {
                Handler handler2 = c10126g.f43355F;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                c10126g.f43372z.remove(this);
            }
        }
        c10126g.m16217i();
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: f */
    public final boolean mo16199f(String str) {
        m16209p();
        byte[] bArr = this.f43339u;
        AbstractC3489c.m6427G(bArr);
        return this.f43320b.mo8976a0(str, bArr);
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: g */
    public final C10128i mo16200g() {
        m16209p();
        if (this.f43333o == 1) {
            return this.f43338t;
        }
        return null;
    }

    @Override // p335m2.InterfaceC10129j
    /* renamed from: h */
    public final InterfaceC6934a mo16201h() {
        m16209p();
        return this.f43337s;
    }

    /* renamed from: i */
    public final void m16202i(C9091K6 c9091k6) {
        Set set;
        C5628k c5628k = this.f43326h;
        synchronized (c5628k.f22484m) {
            set = c5628k.f22486o;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C10132m) it.next()).m16248a();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:40|(2:41|42)|(6:44|45|46|47|(1:49)|51)|54|45|46|47|(0)|51) */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0073 A[Catch: NumberFormatException -> 0x0077, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0077, blocks: (B:47:0x006b, B:49:0x0073), top: B:46:0x006b }] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m16203j(boolean z8) {
        long min;
        long j8;
        String str;
        String str2;
        Set set;
        boolean z9 = true;
        if (this.f43324f) {
            return;
        }
        byte[] bArr = this.f43339u;
        String str3 = AbstractC5617G.f22445a;
        if (this.f43340v == null) {
            m16208o(1, z8, bArr);
            return;
        }
        if (this.f43333o != 4) {
            try {
                this.f43320b.mo8987i(this.f43339u, this.f43340v);
            } catch (Exception | NoSuchMethodError e3) {
                m16205l(1, e3);
                z9 = false;
            }
            if (!z9) {
                return;
            }
        }
        if (AbstractC4687g.f18337d.equals(this.f43330l)) {
            m16209p();
            byte[] bArr2 = this.f43339u;
            Pair pair = null;
            Map mo8989k = bArr2 == null ? null : this.f43320b.mo8989k(bArr2);
            if (mo8989k != null) {
                long j9 = -9223372036854775807L;
                try {
                    str2 = (String) mo8989k.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j8 = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j8);
                    str = (String) mo8989k.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j9 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j9));
                }
                j8 = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j8);
                str = (String) mo8989k.get("PlaybackDurationRemaining");
                if (str != null) {
                }
                pair = new Pair(valueOf2, Long.valueOf(j9));
            }
            pair.getClass();
            min = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            min = Long.MAX_VALUE;
        }
        if (min <= 60) {
            AbstractC5622e.m9355b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            m16208o(2, z8, bArr);
            return;
        }
        if (min <= 0) {
            m16205l(2, new C10144y());
            return;
        }
        this.f43333o = 4;
        C5628k c5628k = this.f43326h;
        synchronized (c5628k.f22484m) {
            set = c5628k.f22486o;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C10132m) it.next()).m16249b();
        }
    }

    /* renamed from: k */
    public final boolean m16204k() {
        int i8 = this.f43333o;
        return i8 == 3 || i8 == 4;
    }

    /* renamed from: l */
    public final void m16205l(int i8, Throwable th) {
        int i9;
        Set set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i9 = AbstractC5617G.m9257B(AbstractC5617G.m9258C(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (Build.VERSION.SDK_INT < 23 || !AbstractC1558M.m3358z(th)) {
                if (!(th instanceof NotProvisionedException) && !AbstractC6689e.m11948Q(th)) {
                    if (th instanceof DeniedByServerException) {
                        i9 = 6007;
                    } else if (th instanceof C10119A) {
                        i9 = 6001;
                    } else if (th instanceof C10123d) {
                        i9 = 6003;
                    } else if (th instanceof C10144y) {
                        i9 = 6008;
                    } else if (i8 != 1) {
                        if (i8 == 2) {
                            i9 = 6004;
                        } else if (i8 != 3) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
                i9 = 6002;
            }
            i9 = 6006;
        }
        this.f43338t = new C10128i(i9, th);
        AbstractC5622e.m9358e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            C5628k c5628k = this.f43326h;
            synchronized (c5628k.f22484m) {
                set = c5628k.f22486o;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((C10132m) it.next()).m16251d((Exception) th);
            }
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!AbstractC6689e.m11949R(th) && !AbstractC6689e.m11948Q(th)) {
                throw ((Error) th);
            }
        }
        if (this.f43333o != 4) {
            this.f43333o = 1;
        }
    }

    /* renamed from: m */
    public final void m16206m(Throwable th, boolean z8) {
        if ((th instanceof NotProvisionedException) || AbstractC6689e.m11948Q(th)) {
            this.f43321c.m13065r(this);
        } else {
            m16205l(z8 ? 1 : 2, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m16207n() {
        Set set;
        if (m16204k()) {
            return true;
        }
        try {
            byte[] mo8977b0 = this.f43320b.mo8977b0();
            this.f43339u = mo8977b0;
            this.f43320b.mo8992n(mo8977b0, this.f43328j);
            this.f43337s = this.f43320b.mo8974W(this.f43339u);
            this.f43333o = 3;
            C5628k c5628k = this.f43326h;
            synchronized (c5628k.f22484m) {
                set = c5628k.f22486o;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((C10132m) it.next()).m16250c(3);
            }
            this.f43339u.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.f43321c.m13065r(this);
            return false;
        } catch (Exception e3) {
            e = e3;
            if (AbstractC6689e.m11948Q(e)) {
                m16205l(1, e);
                return false;
            }
            this.f43321c.m13065r(this);
            return false;
        } catch (NoSuchMethodError e8) {
            e = e8;
            if (AbstractC6689e.m11948Q(e)) {
            }
        }
    }

    /* renamed from: o */
    public final void m16208o(int i8, boolean z8, byte[] bArr) {
        try {
            C10138s mo8968M = this.f43320b.mo8968M(bArr, this.f43319a, i8, this.f43325g);
            this.f43341w = mo8968M;
            HandlerC6042f handlerC6042f = this.f43336r;
            String str = AbstractC5617G.f22445a;
            mo8968M.getClass();
            handlerC6042f.getClass();
            handlerC6042f.obtainMessage(2, new C10120a(C0105y.f406d.getAndIncrement(), z8, SystemClock.elapsedRealtime(), mo8968M)).sendToTarget();
        } catch (Exception | NoSuchMethodError e3) {
            m16206m(e3, true);
        }
    }

    /* renamed from: p */
    public final void m16209p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f43331m;
        if (currentThread != looper.getThread()) {
            AbstractC5622e.m9365l("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
