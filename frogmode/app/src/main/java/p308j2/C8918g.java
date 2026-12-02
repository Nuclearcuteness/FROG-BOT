package p308j2;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p003A2.AbstractC0057a;
import p003A2.C0039H;
import p003A2.C0047P;
import p003A2.C0052V;
import p003A2.C0059b;
import p003A2.C0064d0;
import p003A2.C0105y;
import p003A2.InterfaceC0037F;
import p011B2.C0324h;
import p020C2.C0445e;
import p037E2.C0723e;
import p037E2.C0734p;
import p037E2.C0737s;
import p037E2.InterfaceC0735q;
import p037E2.InterfaceC0736r;
import p046F2.AbstractC1061b;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4663N;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p288h2.C7557r;
import p304j$.util.Objects;
import p317k2.AbstractC8984m;
import p317k2.C8972a;
import p317k2.C8974c;
import p317k2.C8978g;
import p317k2.C8979h;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;

/* renamed from: j2.g */
/* loaded from: classes3.dex */
public final class C8918g extends AbstractC0057a {

    /* renamed from: A */
    public final long f37310A;

    /* renamed from: B */
    public final long f37311B;

    /* renamed from: C */
    public final C0047P f37312C;

    /* renamed from: D */
    public final InterfaceC0736r f37313D;

    /* renamed from: E */
    public final C8915d f37314E;

    /* renamed from: F */
    public final Object f37315F;

    /* renamed from: G */
    public final SparseArray f37316G;

    /* renamed from: H */
    public final RunnableC8914c f37317H;

    /* renamed from: I */
    public final RunnableC8914c f37318I;

    /* renamed from: J */
    public final C8915d f37319J;

    /* renamed from: K */
    public final InterfaceC0735q f37320K;

    /* renamed from: L */
    public InterfaceC5884h f37321L;

    /* renamed from: M */
    public C0734p f37322M;

    /* renamed from: N */
    public InterfaceC5874I f37323N;

    /* renamed from: O */
    public C0052V f37324O;

    /* renamed from: P */
    public Handler f37325P;

    /* renamed from: Q */
    public C4654G f37326Q;

    /* renamed from: R */
    public Uri f37327R;

    /* renamed from: S */
    public final Uri f37328S;

    /* renamed from: T */
    public C8974c f37329T;

    /* renamed from: U */
    public boolean f37330U;

    /* renamed from: V */
    public long f37331V;

    /* renamed from: W */
    public long f37332W;

    /* renamed from: X */
    public long f37333X;

    /* renamed from: Y */
    public int f37334Y;

    /* renamed from: Z */
    public long f37335Z;

    /* renamed from: a0 */
    public int f37336a0;

    /* renamed from: b0 */
    public C4662M f37337b0;

    /* renamed from: t */
    public final boolean f37338t;

    /* renamed from: u */
    public final InterfaceC5883g f37339u;

    /* renamed from: v */
    public final C0047P f37340v;

    /* renamed from: w */
    public final C2967i f37341w;

    /* renamed from: x */
    public final InterfaceC10135p f37342x;

    /* renamed from: y */
    public final C2967i f37343y;

    /* renamed from: z */
    public final C0064d0 f37344z;

    static {
        AbstractC4663N.m7716a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [j2.c] */
    /* JADX WARN: Type inference failed for: r2v12, types: [j2.c] */
    public C8918g(C4662M c4662m, InterfaceC5883g interfaceC5883g, InterfaceC0736r interfaceC0736r, C0047P c0047p, C2967i c2967i, InterfaceC10135p interfaceC10135p, C2967i c2967i2, long j8, long j9) {
        this.f37337b0 = c4662m;
        this.f37326Q = c4662m.f18122c;
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        Uri uri = c4656h.f18070a;
        this.f37327R = uri;
        this.f37328S = uri;
        this.f37329T = null;
        this.f37339u = interfaceC5883g;
        this.f37313D = interfaceC0736r;
        this.f37340v = c0047p;
        this.f37342x = interfaceC10135p;
        this.f37343y = c2967i2;
        this.f37310A = j8;
        this.f37311B = j9;
        this.f37341w = c2967i;
        this.f37344z = new C0064d0(4);
        this.f37338t = false;
        this.f37312C = m164b(null);
        this.f37315F = new Object();
        this.f37316G = new SparseArray();
        this.f37319J = new C8915d(this, 1);
        this.f37335Z = -9223372036854775807L;
        this.f37333X = -9223372036854775807L;
        this.f37314E = new C8915d(this, 2);
        this.f37320K = new C8915d(this, 3);
        final int i8 = 0;
        this.f37317H = new Runnable(this) { // from class: j2.c

            /* renamed from: n */
            public final /* synthetic */ C8918g f37296n;

            {
                this.f37296n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i8) {
                    case 0:
                        this.f37296n.m14871D();
                        break;
                    default:
                        this.f37296n.m14870C(false);
                        break;
                }
            }
        };
        final int i9 = 1;
        this.f37318I = new Runnable(this) { // from class: j2.c

            /* renamed from: n */
            public final /* synthetic */ C8918g f37296n;

            {
                this.f37296n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i9) {
                    case 0:
                        this.f37296n.m14871D();
                        break;
                    default:
                        this.f37296n.m14870C(false);
                        break;
                }
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        return true;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m14867x(C8979h c8979h) {
        int i8 = 0;
        while (true) {
            List list = c8979h.f37601c;
            if (i8 >= list.size()) {
                return false;
            }
            int i9 = ((C8972a) list.get(i8)).f37558b;
            if (i9 == 1 || i9 == 2) {
                break;
            }
            i8++;
        }
    }

    /* renamed from: A */
    public final void m14868A(C0737s c0737s, long j8) {
        long j9 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j8, c5872g.f23124n);
        this.f37343y.getClass();
        this.f37312C.m116n(c0105y, c0737s.f2574o, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* renamed from: B */
    public final void m14869B(IOException iOException) {
        AbstractC5622e.m9358e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f37333X = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        m14870C(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0380, code lost:
    
        if (r4.f18046a == (-9223372036854775807L)) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0172, code lost:
    
        r11 = r19;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01d9 A[SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14870C(boolean z8) {
        long j8;
        long j9;
        List list;
        long j10;
        boolean z9;
        C8974c c8974c;
        boolean z10;
        long j11;
        long j12;
        long j13;
        InterfaceC8919h mo15075b;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        float f8;
        float f9;
        long m9277V;
        long min;
        boolean z11;
        InterfaceC8919h mo15075b2;
        boolean z12 = false;
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = this.f37316G;
            if (i8 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i8);
            if (keyAt >= this.f37336a0) {
                C8913b c8913b = (C8913b) sparseArray.valueAt(i8);
                C8974c c8974c2 = this.f37329T;
                int i9 = keyAt - this.f37336a0;
                c8913b.f37276G = c8974c2;
                c8913b.f37277H = i9;
                C8926o c8926o = c8913b.f37293y;
                c8926o.f37389t = z12;
                c8926o.f37387r = c8974c2;
                Iterator it = c8926o.f37386q.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < c8926o.f37387r.f37574h) {
                        it.remove();
                    }
                }
                C0324h[] c0324hArr = c8913b.f37273D;
                if (c0324hArr != null) {
                    for (C0324h c0324h : c0324hArr) {
                        C8922k c8922k = (C8922k) c0324h.f1063q;
                        C8920i[] c8920iArr = c8922k.f37361i;
                        try {
                            c8922k.f37363k = c8974c2;
                            c8922k.f37364l = i9;
                            long m15052d = c8974c2.m15052d(i9);
                            ArrayList m14880i = c8922k.m14880i();
                            for (int i10 = 0; i10 < c8920iArr.length; i10++) {
                                try {
                                    c8920iArr[i10] = c8920iArr[i10].m14873a(m15052d, (AbstractC8984m) m14880i.get(c8922k.f37362j.mo140g(i10)));
                                } catch (C0059b e3) {
                                    e = e3;
                                    c8922k.f37365m = e;
                                }
                            }
                        } catch (C0059b e8) {
                            e = e8;
                        }
                    }
                    c8913b.f37272C.mo161v(c8913b);
                }
                c8913b.f37278I = c8974c2.m15050b(i9).f37602d;
                for (C8923l c8923l : c8913b.f37274E) {
                    Iterator it2 = c8913b.f37278I.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            C8978g c8978g = (C8978g) it2.next();
                            if (c8978g.m15072a().equals(c8923l.f37371q.m15072a())) {
                                c8923l.m14882a(c8978g, c8974c2.f37570d && i9 == c8974c2.f37579m.size() + (-1));
                            }
                        }
                    }
                }
            }
            i8++;
            z12 = false;
        }
        C8979h m15050b = this.f37329T.m15050b(0);
        int size = this.f37329T.f37579m.size() - 1;
        C8979h m15050b2 = this.f37329T.m15050b(size);
        long m15052d2 = this.f37329T.m15052d(size);
        long m9277V2 = AbstractC5617G.m9277V(AbstractC5617G.m9261F(this.f37333X));
        long m15052d3 = this.f37329T.m15052d(0);
        long m9277V3 = AbstractC5617G.m9277V(m15050b.f37600b);
        boolean m14867x = m14867x(m15050b);
        long j19 = m9277V3;
        int i11 = 0;
        while (true) {
            List list2 = m15050b.f37601c;
            boolean z13 = m14867x;
            long j20 = m9277V3;
            if (i11 >= list2.size()) {
                j8 = 0;
                j9 = j19;
                break;
            }
            C8972a c8972a = (C8972a) list2.get(i11);
            List list3 = c8972a.f37559c;
            int i12 = c8972a.f37558b;
            j8 = 0;
            boolean z14 = (i12 == 1 || i12 == 2) ? false : true;
            if ((!z13 || !z14) && !list3.isEmpty()) {
                InterfaceC8919h mo15075b3 = ((AbstractC8984m) list3.get(0)).mo15075b();
                if (mo15075b3 != null && mo15075b3.mo1736G(m15052d3, m9277V2) != 0) {
                    j19 = Math.max(j19, mo15075b3.mo1754c(mo15075b3.mo1762q(m15052d3, m9277V2)) + j20);
                }
            }
            i11++;
            m14867x = z13;
            m9277V3 = j20;
        }
        long m9277V4 = AbstractC5617G.m9277V(m15050b2.f37600b);
        boolean m14867x2 = m14867x(m15050b2);
        long j21 = Long.MAX_VALUE;
        int i13 = 0;
        while (true) {
            list = m15050b2.f37601c;
            boolean z15 = m14867x2;
            if (i13 >= list.size()) {
                j10 = j21;
                break;
            }
            C8972a c8972a2 = (C8972a) list.get(i13);
            C8979h c8979h = m15050b2;
            List list4 = c8972a2.f37559c;
            int i14 = c8972a2.f37558b;
            long j22 = m9277V4;
            if (i14 != 1 && i14 != 2) {
                z11 = true;
                if ((z15 || !z11) && !list4.isEmpty()) {
                    mo15075b2 = ((AbstractC8984m) list4.get(0)).mo15075b();
                    if (mo15075b2 != null) {
                        j10 = j22 + m15052d2;
                        break;
                    }
                    long mo1736G = mo15075b2.mo1736G(m15052d2, m9277V2);
                    if (mo1736G == j8) {
                        j10 = j22;
                        break;
                    } else {
                        long mo1762q = (mo15075b2.mo1762q(m15052d2, m9277V2) + mo1736G) - 1;
                        j21 = Math.min(j21, mo15075b2.mo1757j(mo1762q, m15052d2) + mo15075b2.mo1754c(mo1762q) + j22);
                    }
                }
                i13++;
                m14867x2 = z15;
                m15050b2 = c8979h;
                m9277V4 = j22;
            }
            z11 = false;
            if (z15) {
            }
            mo15075b2 = ((AbstractC8984m) list4.get(0)).mo15075b();
            if (mo15075b2 != null) {
            }
        }
        if (this.f37329T.f37570d) {
            for (int i15 = 0; i15 < list.size(); i15++) {
                InterfaceC8919h mo15075b4 = ((AbstractC8984m) ((C8972a) list.get(i15)).f37559c.get(0)).mo15075b();
                if (mo15075b4 != null && !mo15075b4.mo1767z()) {
                }
            }
            z9 = true;
            if (z9) {
                long j23 = this.f37329T.f37572f;
                if (j23 != -9223372036854775807L) {
                    j9 = Math.max(j9, j10 - AbstractC5617G.m9277V(j23));
                }
            }
            long j24 = j10 - j9;
            c8974c = this.f37329T;
            if (c8974c.f37570d) {
                z10 = z9;
                j11 = -9223372036854775807L;
                j12 = -9223372036854775807L;
                j13 = j8;
            } else {
                AbstractC3489c.m6426F(c8974c.f37567a != -9223372036854775807L);
                long m9277V5 = (m9277V2 - AbstractC5617G.m9277V(this.f37329T.f37567a)) - j9;
                C4654G c4654g = mo63i().f18122c;
                long m9307m0 = AbstractC5617G.m9307m0(m9277V5);
                long j25 = c4654g.f18059c;
                if (j25 != -9223372036854775807L) {
                    j14 = Math.min(m9307m0, j25);
                } else {
                    C4652F c4652f = this.f37329T.f37576j;
                    if (c4652f != null) {
                        long j26 = c4652f.f18048c;
                        if (j26 != -9223372036854775807L) {
                            j14 = Math.min(m9307m0, j26);
                        }
                    }
                    j14 = m9307m0;
                }
                long m9307m02 = AbstractC5617G.m9307m0(m9277V5 - j24);
                if (m9307m02 < j8 && j14 > j8) {
                    m9307m02 = j8;
                }
                j11 = -9223372036854775807L;
                long j27 = this.f37329T.f37569c;
                if (j27 != -9223372036854775807L) {
                    m9307m02 = Math.min(m9307m02 + j27, m9307m0);
                }
                long j28 = m9307m02;
                long j29 = c4654g.f18058b;
                if (j29 != -9223372036854775807L) {
                    j28 = AbstractC5617G.m9300j(j29, j28, m9307m0);
                } else {
                    C4652F c4652f2 = this.f37329T.f37576j;
                    if (c4652f2 != null) {
                        long j30 = c4652f2.f18047b;
                        if (j30 != -9223372036854775807L) {
                            j28 = AbstractC5617G.m9300j(j30, j28, m9307m0);
                        }
                    }
                }
                long j31 = j28;
                long j32 = j31 > j14 ? j31 : j14;
                long j33 = this.f37326Q.f18057a;
                if (j33 == -9223372036854775807L) {
                    C8974c c8974c3 = this.f37329T;
                    C4652F c4652f3 = c8974c3.f37576j;
                    if (c4652f3 != null) {
                        long j34 = c4652f3.f18046a;
                        if (j34 != -9223372036854775807L) {
                            j33 = j34;
                        }
                    }
                    j33 = c8974c3.f37573g;
                    if (j33 == -9223372036854775807L) {
                        j33 = this.f37310A;
                    }
                }
                if (j33 < j31) {
                    j33 = j31;
                }
                long j35 = this.f37311B;
                if (j33 > j32) {
                    j15 = 2;
                    j16 = j31;
                    j17 = m9277V5;
                    j18 = AbstractC5617G.m9300j(AbstractC5617G.m9307m0(m9277V5 - Math.min(j35, j24 / 2)), j31, j32);
                } else {
                    j15 = 2;
                    j16 = j31;
                    j17 = m9277V5;
                    j18 = j33;
                }
                z10 = z9;
                long j36 = j32;
                float f10 = c4654g.f18060d;
                if (f10 == -3.4028235E38f) {
                    C4652F c4652f4 = this.f37329T.f37576j;
                    f10 = c4652f4 != null ? c4652f4.f18049d : -3.4028235E38f;
                }
                float f11 = c4654g.f18061e;
                if (f11 == -3.4028235E38f) {
                    C4652F c4652f5 = this.f37329T.f37576j;
                    f11 = c4652f5 != null ? c4652f5.f18050e : -3.4028235E38f;
                }
                if (f10 == -3.4028235E38f && f11 == -3.4028235E38f) {
                    C4652F c4652f6 = this.f37329T.f37576j;
                    if (c4652f6 != null) {
                        f8 = f11;
                    }
                    f10 = 1.0f;
                    f9 = 1.0f;
                    C4652F c4652f7 = new C4652F();
                    c4652f7.f18046a = j18;
                    c4652f7.f18047b = j16;
                    c4652f7.f18048c = j36;
                    c4652f7.f18049d = f10;
                    c4652f7.f18050e = f9;
                    this.f37326Q = new C4654G(c4652f7);
                    long m9307m03 = AbstractC5617G.m9307m0(j9) + this.f37329T.f37567a;
                    m9277V = j17 - AbstractC5617G.m9277V(this.f37326Q.f18057a);
                    min = Math.min(j35, j24 / j15);
                    if (m9277V >= min) {
                        j13 = min;
                        j12 = m9307m03;
                    } else {
                        j12 = m9307m03;
                        j13 = m9277V;
                    }
                } else {
                    f8 = f11;
                }
                f9 = f8;
                C4652F c4652f72 = new C4652F();
                c4652f72.f18046a = j18;
                c4652f72.f18047b = j16;
                c4652f72.f18048c = j36;
                c4652f72.f18049d = f10;
                c4652f72.f18050e = f9;
                this.f37326Q = new C4654G(c4652f72);
                long m9307m032 = AbstractC5617G.m9307m0(j9) + this.f37329T.f37567a;
                m9277V = j17 - AbstractC5617G.m9277V(this.f37326Q.f18057a);
                min = Math.min(j35, j24 / j15);
                if (m9277V >= min) {
                }
            }
            long m9277V6 = j9 - AbstractC5617G.m9277V(m15050b.f37600b);
            C8974c c8974c4 = this.f37329T;
            m170p(new C8916e(c8974c4.f37567a, j12, this.f37333X, this.f37336a0, m9277V6, j24, j13, c8974c4, mo63i(), !this.f37329T.f37570d ? this.f37326Q : null));
            if (this.f37338t) {
                Handler handler = this.f37325P;
                RunnableC8914c runnableC8914c = this.f37318I;
                handler.removeCallbacks(runnableC8914c);
                if (z10) {
                    Handler handler2 = this.f37325P;
                    C8974c c8974c5 = this.f37329T;
                    long m9261F = AbstractC5617G.m9261F(this.f37333X);
                    int size2 = c8974c5.f37579m.size() - 1;
                    C8979h m15050b3 = c8974c5.m15050b(size2);
                    long m9277V7 = AbstractC5617G.m9277V(m15050b3.f37600b);
                    long m15052d4 = c8974c5.m15052d(size2);
                    long m9277V8 = AbstractC5617G.m9277V(m9261F);
                    long m9277V9 = AbstractC5617G.m9277V(c8974c5.f37567a);
                    long m9277V10 = AbstractC5617G.m9277V(c8974c5.f37571e);
                    if (m9277V10 == j11 || m9277V10 >= 5000000) {
                        m9277V10 = 5000000;
                    }
                    int i16 = 0;
                    while (true) {
                        List list5 = m15050b3.f37601c;
                        C8979h c8979h2 = m15050b3;
                        if (i16 >= list5.size()) {
                            break;
                        }
                        List list6 = ((C8972a) list5.get(i16)).f37559c;
                        if (!list6.isEmpty() && (mo15075b = ((AbstractC8984m) list6.get(0)).mo15075b()) != null) {
                            long mo1763t = (mo15075b.mo1763t(m15052d4, m9277V8) + (m9277V9 + m9277V7)) - m9277V8;
                            if (mo1763t > j8 && (mo1763t < m9277V10 - 100000 || (mo1763t > m9277V10 && mo1763t < m9277V10 + 100000))) {
                                m9277V10 = mo1763t;
                            }
                        }
                        i16++;
                        m15050b3 = c8979h2;
                    }
                    handler2.postDelayed(runnableC8914c, AbstractC6581D.m11791p(m9277V10, 1000L, RoundingMode.CEILING));
                }
                if (this.f37330U) {
                    m14871D();
                    return;
                }
                if (z8) {
                    C8974c c8974c6 = this.f37329T;
                    if (c8974c6.f37570d) {
                        long j37 = c8974c6.f37571e;
                        if (j37 != j11) {
                            if (j37 == j8) {
                                j37 = 5000;
                            }
                            this.f37325P.postDelayed(this.f37317H, Math.max(j8, (this.f37331V + j37) - SystemClock.elapsedRealtime()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        z9 = false;
        if (z9) {
        }
        long j242 = j10 - j9;
        c8974c = this.f37329T;
        if (c8974c.f37570d) {
        }
        long m9277V62 = j9 - AbstractC5617G.m9277V(m15050b.f37600b);
        C8974c c8974c42 = this.f37329T;
        m170p(new C8916e(c8974c42.f37567a, j12, this.f37333X, this.f37336a0, m9277V62, j242, j13, c8974c42, mo63i(), !this.f37329T.f37570d ? this.f37326Q : null));
        if (this.f37338t) {
        }
    }

    /* renamed from: D */
    public final void m14871D() {
        Uri uri;
        this.f37325P.removeCallbacks(this.f37317H);
        if (this.f37322M.m1595b()) {
            return;
        }
        if (this.f37322M.m1597d()) {
            this.f37330U = true;
            return;
        }
        synchronized (this.f37315F) {
            uri = this.f37327R;
        }
        this.f37330U = false;
        Map map = Collections.EMPTY_MAP;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
        C0737s c0737s = new C0737s(this.f37321L, new C5889m(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, this.f37313D);
        C8915d c8915d = this.f37314E;
        this.f37343y.getClass();
        this.f37322M.m1599f(c0737s, c8915d, 3);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        C4662M mo63i = mo63i();
        C4656H c4656h = mo63i.f18121b;
        c4656h.getClass();
        C4656H c4656h2 = c4662m.f18121b;
        return c4656h2 != null && c4656h2.f18070a.equals(c4656h.f18070a) && c4656h2.f18074e.equals(c4656h.f18074e) && Objects.equals(c4656h2.f18072c, c4656h.f18072c) && mo63i.f18122c.equals(c4662m.f18122c);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        int intValue = ((Integer) c0039h.f77a).intValue() - this.f37336a0;
        C0047P m164b = m164b(c0039h);
        C10132m c10132m = new C10132m(this.f137p.f43385c, 0, c0039h);
        int i8 = this.f37336a0 + intValue;
        C8974c c8974c = this.f37329T;
        InterfaceC5874I interfaceC5874I = this.f37323N;
        long j9 = this.f37333X;
        C7557r c7557r = this.f140s;
        AbstractC3489c.m6427G(c7557r);
        C8913b c8913b = new C8913b(i8, c8974c, this.f37344z, intValue, this.f37340v, interfaceC5874I, this.f37342x, c10132m, this.f37343y, m164b, j9, this.f37320K, c0723e, this.f37341w, this.f37319J, c7557r);
        this.f37316G.put(i8, c8913b);
        return c8913b;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final synchronized C4662M mo63i() {
        return this.f37337b0;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
        this.f37320K.mo1596c();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        this.f37323N = interfaceC5874I;
        Looper myLooper = Looper.myLooper();
        C7557r c7557r = this.f140s;
        AbstractC3489c.m6427G(c7557r);
        InterfaceC10135p interfaceC10135p = this.f37342x;
        interfaceC10135p.mo8972S(myLooper, c7557r);
        interfaceC10135p.mo8978c();
        if (this.f37338t) {
            m14870C(false);
            return;
        }
        this.f37321L = this.f37339u.mo254d();
        this.f37322M = new C0734p("DashMediaSource");
        this.f37325P = AbstractC5617G.m9308n(null);
        m14871D();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        C8913b c8913b = (C8913b) interfaceC0037F;
        C8926o c8926o = c8913b.f37293y;
        c8926o.f37390u = true;
        c8926o.f37385p.removeCallbacksAndMessages(null);
        for (C0324h c0324h : c8913b.f37273D) {
            c0324h.m823D(c8913b);
        }
        c8913b.f37272C = null;
        this.f37316G.remove(c8913b.f37281m);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
        this.f37330U = false;
        this.f37321L = null;
        C0734p c0734p = this.f37322M;
        if (c0734p != null) {
            c0734p.m1598e(null);
            this.f37322M = null;
        }
        this.f37331V = 0L;
        this.f37332W = 0L;
        this.f37327R = this.f37328S;
        this.f37324O = null;
        Handler handler = this.f37325P;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f37325P = null;
        }
        this.f37333X = -9223372036854775807L;
        this.f37334Y = 0;
        this.f37335Z = -9223372036854775807L;
        this.f37316G.clear();
        C0064d0 c0064d0 = this.f37344z;
        ((HashMap) c0064d0.f163n).clear();
        ((HashMap) c0064d0.f164o).clear();
        ((HashMap) c0064d0.f165p).clear();
        this.f37342x.mo8975a();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: w */
    public final synchronized void mo54w(C4662M c4662m) {
        this.f37337b0 = c4662m;
    }

    /* renamed from: z */
    public final void m14872z() {
        boolean z8;
        C0734p c0734p = this.f37322M;
        C8915d c8915d = new C8915d(this, 0);
        synchronized (AbstractC1061b.f3742b) {
            z8 = AbstractC1061b.f3743c;
        }
        if (z8) {
            c8915d.m14866a();
            return;
        }
        if (c0734p == null) {
            c0734p = new C0734p("SntpClient");
        }
        c0734p.m1599f(new C2967i(12), new C0445e(7, c8915d), 1);
    }
}
