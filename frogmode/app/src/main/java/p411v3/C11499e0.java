package p411v3;

import android.graphics.Bitmap;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4679c;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5614D;
import p199X1.C5626i;
import p244c1.AbstractC6453h;
import p270f2.AbstractC7128h;
import p301i6.AbstractC8321U;
import p301i6.C8315N;
import p301i6.C8354n0;
import p317k2.C8991t;
import p335m2.RunnableC10124e;
import p396t3.RunnableC11039R0;

/* renamed from: v3.e0 */
/* loaded from: classes3.dex */
public final class C11499e0 implements InterfaceC11496d, InterfaceC11494c {

    /* renamed from: L */
    public static final C4711s f48844L;

    /* renamed from: A */
    public boolean f48845A;

    /* renamed from: B */
    public boolean f48846B;

    /* renamed from: C */
    public int f48847C;

    /* renamed from: D */
    public int f48848D;

    /* renamed from: E */
    public C4711s f48849E;

    /* renamed from: F */
    public C4711s f48850F;

    /* renamed from: G */
    public volatile boolean f48851G;

    /* renamed from: H */
    public volatile long f48852H;

    /* renamed from: I */
    public volatile long f48853I;

    /* renamed from: J */
    public volatile boolean f48854J;

    /* renamed from: K */
    public volatile boolean f48855K;

    /* renamed from: m */
    public final C8354n0 f48856m;

    /* renamed from: n */
    public final C8991t f48857n;

    /* renamed from: o */
    public final C11490a f48858o;

    /* renamed from: p */
    public final C11513l0 f48859p;

    /* renamed from: q */
    public final C5614D f48860q;

    /* renamed from: r */
    public final HashMap f48861r;

    /* renamed from: s */
    public final HashMap f48862s;

    /* renamed from: t */
    public final C8315N f48863t;

    /* renamed from: u */
    public final AtomicInteger f48864u;

    /* renamed from: v */
    public final AtomicInteger f48865v;

    /* renamed from: w */
    public boolean f48866w;

    /* renamed from: x */
    public int f48867x;

    /* renamed from: y */
    public InterfaceC11496d f48868y;

    /* renamed from: z */
    public boolean f48869z;

    static {
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("audio/mp4a-latm");
        c4709r.f18459F = 44100;
        c4709r.f18458E = 2;
        new C4711s(c4709r);
        C4709r c4709r2 = new C4709r();
        c4709r2.f18487t = 1;
        c4709r2.f18488u = 1;
        c4709r2.f18480m = AbstractC4668T.m7742q("image/raw");
        c4709r2.f18456C = C4689h.f18340i;
        f48844L = new C4711s(c4709r2);
    }

    public C11499e0(C11465A c11465a, InterfaceC11492b interfaceC11492b, C11490a c11490a, C11513l0 c11513l0, C5612B c5612b, Looper looper) {
        C8354n0 c8354n0 = c11465a.f48698a;
        this.f48856m = c8354n0;
        C8991t c8991t = new C8991t(this, false, interfaceC11492b, 13);
        this.f48857n = c8991t;
        this.f48858o = c11490a;
        this.f48859p = c11513l0;
        this.f48860q = c5612b.m9237a(looper, null);
        this.f48861r = new HashMap();
        this.f48862s = new HashMap();
        this.f48863t = new C8315N(4);
        this.f48864u = new AtomicInteger();
        this.f48865v = new AtomicInteger();
        this.f48866w = true;
        this.f48868y = c8991t.mo322u((C11534z) c8354n0.get(0), looper, this, c11490a);
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: a */
    public final void mo4582a() {
        this.f48868y.mo4582a();
        this.f48851G = true;
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: b */
    public final boolean mo10091b(int i8, C4711s c4711s) {
        boolean z8 = AbstractC6453h.m11102v(c4711s.f18564n) == 1;
        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
        }
        if (z8) {
            this.f48849E = c4711s;
        } else {
            this.f48850F = c4711s;
        }
        if (!this.f48866w) {
            boolean z9 = z8 ? this.f48845A : this.f48846B;
            if (z9) {
                return z9;
            }
            AbstractC3489c.m6489z((i8 & 1) != 0);
            return z9;
        }
        this.f48864u.get();
        if (!this.f48869z) {
            this.f48859p.mo10096g(this.f48864u.get());
            this.f48869z = true;
        }
        boolean mo10091b = this.f48859p.mo10091b(i8, c4711s);
        if (z8) {
            this.f48845A = mo10091b;
            return mo10091b;
        }
        this.f48846B = mo10091b;
        return mo10091b;
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: d */
    public final AbstractC8321U mo4585d() {
        return this.f48868y.mo4585d();
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: e */
    public final int mo4586e(C4679c c4679c) {
        int mo4586e = this.f48868y.mo4586e(c4679c);
        int i8 = this.f48856m.f35982p;
        if (i8 == 1 || mo4586e == 0) {
            return mo4586e;
        }
        int m9283a0 = AbstractC5617G.m9283a0(this.f48867x, i8);
        if (mo4586e == 2) {
            m9283a0 += c4679c.f18300a / i8;
        }
        c4679c.f18300a = m9283a0;
        return 2;
    }

    /* renamed from: f */
    public final void m18748f() {
        int i8 = this.f48847C;
        C8354n0 c8354n0 = this.f48856m;
        int i9 = c8354n0.f35982p * i8;
        int i10 = this.f48867x;
        if (i9 + i10 >= this.f48848D) {
            AbstractC8321U mo4585d = this.f48868y.mo4585d();
            this.f48863t.m13904a(new C11479O(this.f48852H, this.f48849E, this.f48850F, (String) mo4585d.get(1), (String) mo4585d.get(2)));
            this.f48848D++;
        }
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: g */
    public final void mo10096g(int i8) {
        this.f48864u.set(i8);
        this.f48865v.set(i8);
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: h */
    public final void mo10098h(long j8) {
        AbstractC3489c.m6488y("Could not retrieve required duration for EditedMediaItem " + this.f48867x, j8 != -9223372036854775807L || m18750k());
        this.f48853I = ((C11534z) this.f48856m.get(this.f48867x)).m18811b(j8);
        this.f48852H = j8;
        int i8 = this.f48856m.f35982p;
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: i */
    public final void mo10100i(C11478N c11478n) {
        this.f48859p.mo10100i(c11478n);
    }

    /* renamed from: j */
    public final void m18749j(Bitmap bitmap) {
        C11497d0 c11497d0 = (C11497d0) this.f48861r.get(2);
        c11497d0.getClass();
        if (c11497d0.f48839a.mo18699b(bitmap, new C5626i(30.0f, 0, this.f48852H).m9378a()) == 1) {
            c11497d0.mo18705h();
            return;
        }
        C5614D c5614d = this.f48860q;
        c5614d.f22438a.postDelayed(new RunnableC11039R0(this, 5, bitmap), 10L);
    }

    /* renamed from: k */
    public final boolean m18750k() {
        return this.f48867x == this.f48856m.f35982p - 1;
    }

    /* renamed from: l */
    public final void m18751l(int i8, C4711s c4711s) {
        InterfaceC11488Y interfaceC11488Y = (InterfaceC11488Y) this.f48862s.get(Integer.valueOf(i8));
        if (interfaceC11488Y == null) {
            return;
        }
        C11534z c11534z = (C11534z) this.f48856m.get(this.f48867x);
        long j8 = this.f48852H;
        if (C11534z.m18809c(c11534z.f49111a) && i8 == 1) {
            c4711s = null;
        }
        interfaceC11488Y.mo18702e(c11534z, j8, c4711s, m18750k());
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final C11497d0 mo10092c(C4711s c4711s) {
        C11497d0 c11497d0;
        int m11102v = AbstractC6453h.m11102v(c4711s.f18564n);
        AbstractC5617G.m9266K(m11102v);
        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
        }
        if (this.f48866w) {
            if (m11102v == 2) {
                this.f48855K = true;
            } else {
                this.f48854J = true;
            }
            InterfaceC11489Z mo10092c = this.f48859p.mo10092c(c4711s);
            if (mo10092c == null) {
                return null;
            }
            c11497d0 = new C11497d0(this, mo10092c, m11102v);
            this.f48861r.put(Integer.valueOf(m11102v), c11497d0);
            this.f48864u.get();
        } else {
            String str = m11102v == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            c11497d0 = (C11497d0) this.f48861r.get(Integer.valueOf(m11102v));
            AbstractC3489c.m6428H(c11497d0, str);
        }
        m18751l(m11102v, c4711s);
        if (this.f48864u.get() == 1 && this.f48861r.size() == 2) {
            if (m11102v == 1) {
                m18751l(2, f48844L);
                this.f48865v.incrementAndGet();
                this.f48860q.m9245f(new RunnableC10124e(10, this));
                return c11497d0;
            }
            m18751l(1, null);
        }
        return c11497d0;
    }

    @Override // p411v3.InterfaceC11496d
    public final void start() {
        this.f48868y.start();
        int i8 = this.f48856m.f35982p;
    }
}
