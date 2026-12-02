package p411v3;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.chromium.net.C10375b;
import p003A2.C0064d0;
import p055G2.RunnableC1237v;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4663N;
import p172U1.AbstractC4668T;
import p172U1.C4679c;
import p172U1.C4693j;
import p172U1.C4709r;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5614D;
import p199X1.C5625h;
import p199X1.C5633p;
import p262e2.C6939f;
import p270f2.AbstractC7128h;
import p270f2.C7154x;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p335m2.C10127h;
import p349o.AbstractC10303E;
import p362p3.C10592f;
import p379r2.AbstractC10773y;
import p388s3.C10878c;
import p396t3.RunnableC11039R0;
import p402u2.RunnableC11250v;

/* renamed from: v3.m0 */
/* loaded from: classes3.dex */
public final class C11515m0 {

    /* renamed from: A */
    public RuntimeException f48978A;

    /* renamed from: B */
    public int f48979B;

    /* renamed from: C */
    public int f48980C;

    /* renamed from: D */
    public boolean f48981D;

    /* renamed from: a */
    public final Context f48982a;

    /* renamed from: b */
    public final C11512l f48983b;

    /* renamed from: c */
    public final boolean f48984c;

    /* renamed from: d */
    public final C10127h f48985d;

    /* renamed from: e */
    public final C10375b f48986e;

    /* renamed from: f */
    public final C5614D f48987f;

    /* renamed from: g */
    public final C5612B f48988g;

    /* renamed from: h */
    public final long f48989h;

    /* renamed from: i */
    public final HandlerThread f48990i;

    /* renamed from: j */
    public final C5614D f48991j;

    /* renamed from: k */
    public final ArrayList f48992k;

    /* renamed from: l */
    public final Object f48993l;

    /* renamed from: m */
    public final C0064d0 f48994m;

    /* renamed from: n */
    public final ArrayList f48995n;

    /* renamed from: o */
    public final C11487X f48996o;

    /* renamed from: p */
    public final C5625h f48997p;

    /* renamed from: q */
    public final Object f48998q;

    /* renamed from: r */
    public final Object f48999r;

    /* renamed from: s */
    public final C4679c f49000s;

    /* renamed from: t */
    public final Object f49001t;

    /* renamed from: u */
    public final C8354n0 f49002u;

    /* renamed from: v */
    public final int f49003v;

    /* renamed from: w */
    public final boolean f49004w;

    /* renamed from: x */
    public boolean f49005x;

    /* renamed from: y */
    public long f49006y;

    /* renamed from: z */
    public int f49007z;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, v3.m0] */
    public C11515m0(Context context, C11512l c11512l, C11501f0 c11501f0, InterfaceC11492b interfaceC11492b, C11498e c11498e, C7154x c7154x, C11528t c11528t, C8354n0 c8354n0, int i8, C11487X c11487x, C10375b c10375b, C3540c c3540c, C5614D c5614d, C4693j c4693j, C5612B c5612b, long j8, LogSessionId logSessionId, boolean z8) {
        AbstractC8318Q abstractC8318Q;
        C11512l c11512l2 = c11512l;
        C5612B c5612b2 = c5612b;
        ?? obj = new Object();
        obj.f48982a = context;
        obj.f48983b = c11512l2;
        obj.f48985d = new C10127h(16, c11528t);
        obj.f49002u = c8354n0;
        obj.f49003v = i8;
        obj.f48986e = c10375b;
        obj.f48987f = c5614d;
        obj.f48988g = c5612b2;
        obj.f48989h = j8;
        obj.f48996o = c11487x;
        obj.f49004w = z8;
        StringBuilder m8452w = AbstractC5147m.m8452w("Init ", Integer.toHexString(System.identityHashCode(obj)), " [AndroidXMedia3/1.8.1] [");
        m8452w.append(AbstractC5617G.f22445a);
        m8452w.append("]");
        Log.i("TransformerInternal", m8452w.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        obj.f48990i = handlerThread;
        handlerThread.start();
        obj.f48992k = new ArrayList();
        Looper looper = handlerThread.getLooper();
        obj.f48993l = new Object();
        obj.f48994m = new C0064d0(c11512l2);
        int i9 = 0;
        C11515m0 c11515m0 = obj;
        while (true) {
            abstractC8318Q = c11512l2.f48961a;
            if (i9 >= abstractC8318Q.size()) {
                break;
            }
            C11515m0 c11515m02 = c11515m0;
            int i10 = i9;
            C11512l c11512l3 = c11512l2;
            C5612B c5612b3 = c5612b2;
            Looper looper2 = looper;
            c11515m02.f48992k.add(new C11499e0((C11465A) abstractC8318Q.get(i10), interfaceC11492b, new C11490a(c11501f0.f48875d, c11512l3.f48965e), new C11513l0(c11515m0, i9, c11512l2, c11501f0, c11498e, c7154x, c3540c, c4693j, logSessionId), c5612b3, looper2));
            c11515m02.f49007z++;
            i9 = i10 + 1;
            c5612b2 = c5612b3;
            looper = looper2;
            c11515m0 = c11515m02;
            c11512l2 = c11512l3;
        }
        C11515m0 c11515m03 = c11515m0;
        C5612B c5612b4 = c5612b2;
        Looper looper3 = looper;
        c11515m03.f48984c = c11515m03.f49007z != abstractC8318Q.size();
        c11515m03.f48998q = new Object();
        c11515m03.f48997p = new C5625h();
        c11515m03.f48999r = new Object();
        c11515m03.f49000s = new C4679c();
        c11515m03.f49001t = new Object();
        c11515m03.f48995n = new ArrayList();
        c11515m03.f48991j = c5612b4.m9237a(looper3, new C5633p(4, c11515m03));
    }

    /* renamed from: a */
    public final void m18776a() {
        synchronized (this.f49001t) {
            try {
                if (this.f48981D) {
                    return;
                }
                m18782g();
                this.f48991j.m9244d(null, 4, 1, 0).m9239b();
                this.f48988g.getClass();
                this.f48997p.m9373c();
                this.f48997p.m9375e();
                RuntimeException runtimeException = this.f48978A;
                if (runtimeException != null) {
                    throw runtimeException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0186 A[DONT_GENERATE] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18777b() {
        int i8;
        long j8;
        int i9;
        int i10 = 0;
        while (i10 < this.f48995n.size()) {
            while (true) {
                AbstractC11491a0 abstractC11491a0 = (AbstractC11491a0) this.f48995n.get(i10);
                if (!abstractC11491a0.f48828d) {
                    C4711s mo18708l = abstractC11491a0.mo18708l();
                    if (mo18708l != null) {
                        if (abstractC11491a0.f48827c != null) {
                            C4709r m7810a = mo18708l.m7810a();
                            m7810a.f18478k = abstractC11491a0.f48827c;
                            mo18708l = new C4711s(m7810a);
                        }
                        if (!abstractC11491a0.f48825a.m18742d(mo18708l.f18564n)) {
                            String m17328b = AbstractC10773y.m17328b(mo18708l);
                            if (abstractC11491a0.f48825a.m18742d(m17328b)) {
                                C4709r m7810a2 = mo18708l.m7810a();
                                m7810a2.f18480m = AbstractC4668T.m7742q(m17328b);
                                mo18708l = new C4711s(m7810a2);
                            }
                        }
                        try {
                            abstractC11491a0.f48825a.m18740a(mo18708l);
                            abstractC11491a0.f48828d = true;
                        } catch (C10878c e3) {
                            throw new C11478N(7001, "Muxer error", e3);
                        } catch (C11485V e8) {
                            throw new C11478N(7003, "Muxer error", e8);
                        }
                    }
                    i8 = i10;
                    if (abstractC11491a0.mo18709m() && abstractC11491a0.mo18745n()) {
                        i10 = i8;
                    }
                }
                if (abstractC11491a0.mo18709m()) {
                    C11487X c11487x = abstractC11491a0.f48825a;
                    int i11 = abstractC11491a0.f48826b;
                    if (c11487x.f48810g && AbstractC5617G.m9302k(c11487x.f48807d, i11)) {
                        C11486W c11486w = (C11486W) c11487x.f48807d.get(i11);
                        c11487x.f48814k = Math.max(0L, Math.min(c11487x.f48814k, c11486w.f48799c));
                        c11487x.f48815l = Math.max(c11487x.f48815l, c11486w.f48802f);
                        C10375b c10375b = c11487x.f48806c;
                        C4711s c4711s = c11486w.f48797a;
                        long j9 = c11486w.f48802f;
                        i8 = i10;
                        if (j9 > 0) {
                            long j10 = c11486w.f48800d;
                            j8 = 0;
                            if (j10 > 0) {
                                long j11 = c11486w.f48799c;
                                if (j9 != j11) {
                                    i9 = (int) AbstractC5617G.m9293f0(j10, 8000000L, j9 - j11, RoundingMode.DOWN);
                                    int i12 = c11486w.f48801e;
                                    C11507i0 c11507i0 = (C11507i0) c10375b.f44270n;
                                    if (i11 != 1) {
                                        C10592f c10592f = c11507i0.f48938r;
                                        c10592f.f45038g = c4711s.f18564n;
                                        AbstractC3489c.m6489z(i9 > 0 || i9 == -2147483647);
                                        c10592f.f45034c = i9;
                                        int i13 = c4711s.f18540F;
                                        if (i13 != -1) {
                                            C10592f c10592f2 = c11507i0.f48938r;
                                            c10592f2.getClass();
                                            AbstractC3489c.m6489z(i13 > 0 || i13 == -1);
                                            c10592f2.f45035d = i13;
                                        }
                                        int i14 = c4711s.f18541G;
                                        if (i14 != -1) {
                                            C10592f c10592f3 = c11507i0.f48938r;
                                            c10592f3.getClass();
                                            AbstractC3489c.m6489z(i14 > 0 || i14 == -2147483647);
                                            c10592f3.f45036e = i14;
                                        }
                                    } else if (i11 == 2) {
                                        C10592f c10592f4 = c11507i0.f48938r;
                                        c10592f4.f45047p = c4711s.f18564n;
                                        AbstractC3489c.m6489z(i9 > 0 || i9 == -2147483647);
                                        c10592f4.f45039h = i9;
                                        c10592f4.f45046o = c4711s.f18538D;
                                        AbstractC3489c.m6489z(i12 >= 0);
                                        c10592f4.f45042k = i12;
                                        int i15 = c4711s.f18572v;
                                        if (i15 != -1) {
                                            C10592f c10592f5 = c11507i0.f48938r;
                                            c10592f5.getClass();
                                            AbstractC3489c.m6489z(i15 > 0 || i15 == -1);
                                            c10592f5.f45040i = i15;
                                        }
                                        int i16 = c4711s.f18571u;
                                        if (i16 != -1) {
                                            C10592f c10592f6 = c11507i0.f48938r;
                                            c10592f6.getClass();
                                            AbstractC3489c.m6489z(i16 > 0 || i16 == -1);
                                            c10592f6.f45041j = i16;
                                        }
                                    }
                                    AbstractC5617G.m9266K(i11);
                                    LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
                                    synchronized (AbstractC7128h.class) {
                                    }
                                    if (c11487x.f48817n != 1) {
                                        c11487x.f48807d.delete(i11);
                                        if (c11487x.f48807d.size() == 0) {
                                            c11487x.f48811h = true;
                                            AbstractC7128h.m12463c();
                                        }
                                    } else if (i11 == 2) {
                                        c11487x.f48818o = true;
                                    } else if (i11 == 1) {
                                        c11487x.f48819p = true;
                                    }
                                    long m9307m0 = AbstractC5617G.m9307m0(c11487x.f48815l - c11487x.f48814k);
                                    if (c11487x.f48817n == 1 && c11487x.f48818o && (c11487x.f48819p || c11487x.f48822s == 1)) {
                                        C10375b c10375b2 = c11487x.f48806c;
                                        long length = new File(c11487x.f48804a).length();
                                        c10375b2.m16617L(m9307m0, length > j8 ? length : -1L);
                                    } else if (c11487x.f48811h) {
                                        C10375b c10375b3 = c11487x.f48806c;
                                        long length2 = new File(c11487x.f48804a).length();
                                        c10375b3.m16617L(m9307m0, length2 > j8 ? length2 : -1L);
                                    }
                                }
                            }
                        } else {
                            j8 = 0;
                        }
                        i9 = -2147483647;
                        int i122 = c11486w.f48801e;
                        C11507i0 c11507i02 = (C11507i0) c10375b.f44270n;
                        if (i11 != 1) {
                        }
                        AbstractC5617G.m9266K(i11);
                        LinkedHashMap linkedHashMap2 = AbstractC7128h.f28685a;
                        synchronized (AbstractC7128h.class) {
                        }
                    }
                    i8 = i10;
                } else {
                    i8 = i10;
                    C6939f mo18707k = abstractC11491a0.mo18707k();
                    if (mo18707k != null) {
                        try {
                            C11487X c11487x2 = abstractC11491a0.f48825a;
                            int i17 = abstractC11491a0.f48826b;
                            ByteBuffer byteBuffer = mo18707k.f27786q;
                            AbstractC3489c.m6427G(byteBuffer);
                            if (c11487x2.m18743e(i17, byteBuffer, mo18707k.m9532d(1), mo18707k.f27788s)) {
                                abstractC11491a0.mo18711p();
                                i10 = i8;
                            }
                        } catch (C10878c e9) {
                            throw new C11478N(7001, "Muxer error", e9);
                        }
                    }
                }
                if (abstractC11491a0.mo18709m()) {
                }
            }
            i10 = i8 + 1;
        }
        m18781f();
        C11487X c11487x3 = this.f48996o;
        if (c11487x3.f48811h) {
            return;
        }
        if (c11487x3.f48817n == 1 && c11487x3.f48818o && (c11487x3.f48819p || c11487x3.f48822s == 1)) {
            return;
        }
        this.f48991j.f22438a.sendEmptyMessageDelayed(3, 10);
    }

    /* renamed from: c */
    public final void m18778c(int i8, C11478N c11478n) {
        int i9;
        C8315N c8315n = new C8315N(4);
        for (int i10 = 0; i10 < this.f48992k.size(); i10++) {
            C11499e0 c11499e0 = (C11499e0) this.f48992k.get(i10);
            c11499e0.m18748f();
            c8315n.m13908e(c11499e0.f48863t.m13918i());
        }
        boolean z8 = i8 == 1;
        boolean z9 = this.f48981D;
        C11478N c11478n2 = null;
        if (!z9) {
            synchronized (this.f49001t) {
                this.f48981D = true;
            }
            Log.i("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.1] [" + AbstractC5617G.f22445a + "] [" + AbstractC4663N.m7717b() + "]");
            for (int i11 = 0; i11 < this.f48995n.size(); i11++) {
                try {
                    ((AbstractC11491a0) this.f48995n.get(i11)).mo18710o();
                } catch (RuntimeException e3) {
                    if (c11478n2 == null) {
                        c11478n2 = C11478N.m18735d(e3);
                        this.f48978A = e3;
                    }
                }
            }
            for (int i12 = 0; i12 < this.f48992k.size(); i12++) {
                try {
                    ((C11499e0) this.f48992k.get(i12)).mo4582a();
                } catch (RuntimeException e8) {
                    if (c11478n2 == null) {
                        c11478n2 = C11478N.m18735d(e8);
                        this.f48978A = e8;
                    }
                }
            }
            try {
                C11487X c11487x = this.f48996o;
                if (i8 == 0) {
                    i9 = 0;
                } else if (i8 == 1) {
                    i9 = 1;
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException(AbstractC10303E.m16467u(i8, "Unexpected end reason "));
                    }
                    i9 = 2;
                }
                c11487x.m18741b(i9);
            } catch (RuntimeException e9) {
                if (c11478n2 == null) {
                    C11478N m18735d = C11478N.m18735d(e9);
                    this.f48978A = e9;
                    c11478n2 = m18735d;
                }
            } catch (C10878c e10) {
                if (c11478n2 == null) {
                    c11478n2 = new C11478N(7001, "Muxer error", e10);
                }
            }
            C5614D c5614d = this.f48991j;
            HandlerThread handlerThread = this.f48990i;
            Objects.requireNonNull(handlerThread);
            c5614d.m9245f(new RunnableC11250v(handlerThread, 1));
        }
        if (z8) {
            this.f48997p.m9377g();
            return;
        }
        if (c11478n == null) {
            c11478n = c11478n2;
        }
        if (c11478n == null) {
            if (z9) {
                return;
            }
            AbstractC3489c.m6426F(this.f48987f.f22438a.post(new RunnableC11039R0(this, 6, c8315n)));
            return;
        }
        if (z9) {
            Log.w("TransformerInternal", "Export error after export ended", c11478n);
        } else {
            AbstractC3489c.m6426F(this.f48987f.f22438a.post(new RunnableC1237v(this, c8315n, c11478n, 19)));
        }
    }

    /* renamed from: d */
    public final void m18779d(C11478N c11478n) {
        synchronized (this.f49001t) {
            try {
                if (this.f48981D) {
                    Log.w("TransformerInternal", "Export error after export ended", c11478n);
                } else {
                    m18782g();
                    this.f48991j.m9244d(c11478n, 4, 2, 0).m9239b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m18780e() {
        m18782g();
        this.f48991j.m9247h(1);
        synchronized (this.f48999r) {
            this.f48979B = 1;
            this.f48980C = 0;
        }
        String str = AbstractC5617G.f22445a;
        AbstractC7128h.m12462b();
    }

    /* renamed from: f */
    public final void m18781f() {
        if (this.f48981D) {
            return;
        }
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < this.f48992k.size(); i10++) {
            ((C11465A) this.f48983b.f48961a.get(i10)).getClass();
            this.f49000s.f18300a = 0;
            int mo4586e = ((C11499e0) this.f48992k.get(i10)).mo4586e(this.f49000s);
            if (mo4586e != 2) {
                synchronized (this.f48999r) {
                    this.f48979B = mo4586e;
                    this.f48980C = 0;
                }
                return;
            }
            i8 += this.f49000s.f18300a;
            i9++;
        }
        synchronized (this.f48999r) {
            this.f48979B = 2;
            this.f48980C = i8 / i9;
        }
    }

    /* renamed from: g */
    public final void m18782g() {
        AbstractC3489c.m6425E("Internal thread is dead.", this.f48990i.isAlive());
    }
}
