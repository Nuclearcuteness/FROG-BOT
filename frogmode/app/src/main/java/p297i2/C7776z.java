package p297i2;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.C6062z;
import android.util.Pair;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UrlRequest;
import p003A2.C0070g0;
import p003A2.C0093s;
import p037E2.RunnableC0720b;
import p055G2.ExecutorC1233r;
import p070I0.AbstractC1558M;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p095L.RunnableC2755h;
import p125O4.C3345Y;
import p129P.AbstractC3489c;
import p133P4.RunnableC3522m;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4673Y;
import p172U1.C4681d;
import p172U1.C4683e;
import p172U1.C4711s;
import p181V1.AbstractC4881d;
import p181V1.C4882e;
import p181V1.C4883f;
import p181V1.C4884g;
import p181V1.C4890m;
import p181V1.C4891n;
import p181V1.InterfaceC4885h;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5640w;
import p199X1.ThreadFactoryC5616F;
import p241b7.AbstractC6437i;
import p246c3.C6473c;
import p270f2.C7103O;
import p279g2.C7405G;
import p288h2.C7541b;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p321k6.AbstractC9476d;
import p335m2.C10127h;
import p349o.AbstractC10303E;
import p403u3.C11272S;
import p442z0.AbstractC12295c;

/* renamed from: i2.z */
/* loaded from: classes3.dex */
public final class C7776z {

    /* renamed from: o0 */
    public static final Object f31809o0 = new Object();

    /* renamed from: p0 */
    public static ScheduledExecutorService f31810p0;

    /* renamed from: q0 */
    public static int f31811q0;

    /* renamed from: A */
    public C6062z f31812A;

    /* renamed from: B */
    public C4681d f31813B;

    /* renamed from: C */
    public C7773w f31814C;

    /* renamed from: D */
    public C7773w f31815D;

    /* renamed from: E */
    public C4673Y f31816E;

    /* renamed from: F */
    public boolean f31817F;

    /* renamed from: G */
    public ByteBuffer f31818G;

    /* renamed from: H */
    public int f31819H;

    /* renamed from: I */
    public long f31820I;

    /* renamed from: J */
    public long f31821J;

    /* renamed from: K */
    public long f31822K;

    /* renamed from: L */
    public long f31823L;

    /* renamed from: M */
    public int f31824M;

    /* renamed from: N */
    public boolean f31825N;

    /* renamed from: O */
    public boolean f31826O;

    /* renamed from: P */
    public long f31827P;

    /* renamed from: Q */
    public float f31828Q;

    /* renamed from: R */
    public ByteBuffer f31829R;

    /* renamed from: S */
    public int f31830S;

    /* renamed from: T */
    public ByteBuffer f31831T;

    /* renamed from: U */
    public boolean f31832U;

    /* renamed from: V */
    public boolean f31833V;

    /* renamed from: W */
    public boolean f31834W;

    /* renamed from: X */
    public boolean f31835X;

    /* renamed from: Y */
    public boolean f31836Y;

    /* renamed from: Z */
    public int f31837Z;

    /* renamed from: a */
    public final Context f31838a;

    /* renamed from: a0 */
    public boolean f31839a0;

    /* renamed from: b */
    public final C6062z f31840b;

    /* renamed from: b0 */
    public C4683e f31841b0;

    /* renamed from: c */
    public final C7769s f31842c;

    /* renamed from: c0 */
    public C5179E f31843c0;

    /* renamed from: d */
    public final C7750F f31844d;

    /* renamed from: d0 */
    public boolean f31845d0;

    /* renamed from: e */
    public final C4891n f31846e;

    /* renamed from: e0 */
    public long f31847e0;

    /* renamed from: f */
    public final C7749E f31848f;

    /* renamed from: f0 */
    public long f31849f0;

    /* renamed from: g */
    public final C8354n0 f31850g;

    /* renamed from: g0 */
    public boolean f31851g0;

    /* renamed from: h */
    public final C7768r f31852h;

    /* renamed from: h0 */
    public boolean f31853h0;

    /* renamed from: i */
    public final ArrayDeque f31854i;

    /* renamed from: i0 */
    public Looper f31855i0;

    /* renamed from: j */
    public final boolean f31856j;

    /* renamed from: j0 */
    public long f31857j0;

    /* renamed from: k */
    public int f31858k;

    /* renamed from: k0 */
    public long f31859k0;

    /* renamed from: l */
    public C6062z f31860l;

    /* renamed from: l0 */
    public Handler f31861l0;

    /* renamed from: m */
    public final C3345Y f31862m;

    /* renamed from: m0 */
    public Context f31863m0;

    /* renamed from: n */
    public final C3345Y f31864n;

    /* renamed from: n0 */
    public final boolean f31865n0;

    /* renamed from: o */
    public final C7745A f31866o;

    /* renamed from: p */
    public final C11272S f31867p;

    /* renamed from: q */
    public final C7745A f31868q;

    /* renamed from: r */
    public final int f31869r;

    /* renamed from: s */
    public C7557r f31870s;

    /* renamed from: t */
    public C5179E f31871t;

    /* renamed from: u */
    public C7772v f31872u;

    /* renamed from: v */
    public C7772v f31873v;

    /* renamed from: w */
    public C4882e f31874w;

    /* renamed from: x */
    public AudioTrack f31875x;

    /* renamed from: y */
    public C7752b f31876y;

    /* renamed from: z */
    public C7103O f31877z;

    /* JADX WARN: Code restructure failed: missing block: B:6:0x00a9, code lost:
    
        r11 = r0.getDeviceId();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7776z(C0093s c0093s) {
        int deviceId;
        Context context = (Context) c0093s.f337b;
        Context applicationContext = context.getApplicationContext();
        this.f31838a = applicationContext;
        this.f31813B = C4681d.f18301h;
        this.f31876y = applicationContext != null ? null : (C7752b) c0093s.f338c;
        this.f31840b = (C6062z) c0093s.f339d;
        int i8 = Build.VERSION.SDK_INT;
        this.f31856j = false;
        this.f31858k = 0;
        this.f31866o = (C7745A) c0093s.f340e;
        C11272S c11272s = (C11272S) c0093s.f342g;
        c11272s.getClass();
        this.f31867p = c11272s;
        this.f31852h = new C7768r(new C5179E(15, this));
        C7769s c7769s = new C7769s();
        this.f31842c = c7769s;
        C7750F c7750f = new C7750F();
        c7750f.f31694m = AbstractC5617G.f22446b;
        this.f31844d = c7750f;
        this.f31846e = new C4891n();
        this.f31848f = new C7749E();
        this.f31850g = AbstractC8318Q.m13925u(c7750f, c7769s);
        this.f31828Q = 1.0f;
        this.f31837Z = 0;
        this.f31841b0 = new C4683e();
        C4673Y c4673y = C4673Y.f18255d;
        this.f31815D = new C7773w(c4673y, 0L, 0L);
        this.f31816E = c4673y;
        this.f31817F = false;
        this.f31854i = new ArrayDeque();
        this.f31862m = new C3345Y();
        this.f31864n = new C3345Y();
        this.f31868q = (C7745A) c0093s.f341f;
        int i9 = -1;
        if (i8 >= 34 && deviceId != 0 && deviceId != -1) {
            i9 = deviceId;
        }
        this.f31869r = i9;
        this.f31865n0 = true;
    }

    /* renamed from: p */
    public static boolean m13424p(AudioTrack audioTrack) {
        boolean isOffloadedPlayback;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        isOffloadedPlayback = audioTrack.isOffloadedPlayback();
        return isOffloadedPlayback;
    }

    /* renamed from: a */
    public final void m13425a(long j8) {
        C4673Y c4673y;
        boolean m13447x = m13447x();
        boolean z8 = false;
        C6062z c6062z = this.f31840b;
        if (m13447x) {
            c4673y = C4673Y.f18255d;
        } else {
            if (!this.f31845d0) {
                C7772v c7772v = this.f31873v;
                if (c7772v.f31793c == 0) {
                    int i8 = c7772v.f31791a.f18542H;
                    c4673y = this.f31816E;
                    c6062z.getClass();
                    float f8 = c4673y.f18258a;
                    C4890m c4890m = (C4890m) c6062z.f24123p;
                    c4890m.getClass();
                    AbstractC3489c.m6489z(f8 > 0.0f);
                    if (c4890m.f19555d != f8) {
                        c4890m.f19555d = f8;
                        c4890m.f19561j = true;
                    }
                    float f9 = c4673y.f18259b;
                    AbstractC3489c.m6489z(f9 > 0.0f);
                    if (c4890m.f19556e != f9) {
                        c4890m.f19556e = f9;
                        c4890m.f19561j = true;
                    }
                    this.f31816E = c4673y;
                }
            }
            c4673y = C4673Y.f18255d;
            this.f31816E = c4673y;
        }
        C4673Y c4673y2 = c4673y;
        if (!this.f31845d0) {
            C7772v c7772v2 = this.f31873v;
            if (c7772v2.f31793c == 0) {
                int i9 = c7772v2.f31791a.f18542H;
                z8 = this.f31817F;
                ((C7748D) c6062z.f24122o).f31681o = z8;
            }
        }
        this.f31817F = z8;
        this.f31854i.add(new C7773w(c4673y2, Math.max(0L, j8), AbstractC5617G.m9289d0(this.f31873v.f31795e, m13435k())));
        C4882e c4882e = this.f31873v.f31799i;
        this.f31874w = c4882e;
        c4882e.m8123b();
        C5179E c5179e = this.f31871t;
        if (c5179e != null) {
            boolean z9 = this.f31817F;
            C7541b c7541b = ((C7746B) c5179e.f20878n).f31655U0;
            Handler handler = (Handler) c7541b.f31039m;
            if (handler != null) {
                handler.post(new RunnableC7757g(c7541b, z9));
            }
        }
    }

    /* renamed from: b */
    public final AudioTrack m13426b(C7761k c7761k, C4681d c4681d, int i8, C4711s c4711s, Context context) {
        try {
            try {
                AudioTrack m13363a = this.f31868q.m13363a(c7761k, c4681d, i8, context);
                int state = m13363a.getState();
                if (state == 1) {
                    return m13363a;
                }
                try {
                    m13363a.release();
                } catch (Exception unused) {
                }
                throw new C7763m(state, c7761k.f31727b, c7761k.f31728c, c7761k.f31726a, c7761k.f31731f, c4711s, c7761k.f31730e, null);
            } catch (IllegalArgumentException e3) {
                e = e3;
                RuntimeException runtimeException = e;
                throw new C7763m(0, c7761k.f31727b, c7761k.f31728c, c7761k.f31726a, c7761k.f31731f, c4711s, c7761k.f31730e, runtimeException);
            } catch (UnsupportedOperationException e8) {
                e = e8;
                RuntimeException runtimeException2 = e;
                throw new C7763m(0, c7761k.f31727b, c7761k.f31728c, c7761k.f31726a, c7761k.f31731f, c4711s, c7761k.f31730e, runtimeException2);
            }
        } catch (IllegalArgumentException e9) {
            e = e9;
        } catch (UnsupportedOperationException e10) {
            e = e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AudioTrack m13427c(C7772v c7772v) {
        C7776z c7776z;
        C7763m c7763m;
        C5179E c5179e;
        int i8;
        int i9;
        Context context;
        int i10;
        Context createDeviceContext;
        try {
            i8 = this.f31837Z;
            i9 = this.f31869r;
        } catch (C7763m e3) {
            e = e3;
            c7776z = this;
        }
        try {
            if (i9 != -1) {
                try {
                    Context context2 = this.f31838a;
                    if (context2 != null && Build.VERSION.SDK_INT >= 34) {
                        if (this.f31863m0 == null) {
                            createDeviceContext = context2.createDeviceContext(i9);
                            this.f31863m0 = createDeviceContext;
                        }
                        context = this.f31863m0;
                        i10 = 0;
                        c7776z = this;
                        return c7776z.m13426b(c7772v.m13423a(), this.f31813B, i10, c7772v.f31791a, context);
                    }
                } catch (C7763m e8) {
                    c7763m = e8;
                    c7776z = this;
                    c5179e = c7776z.f31871t;
                    if (c5179e != null) {
                        throw c7763m;
                    }
                    c5179e.m8667s(c7763m);
                    throw c7763m;
                }
            }
            return c7776z.m13426b(c7772v.m13423a(), this.f31813B, i10, c7772v.f31791a, context);
        } catch (C7763m e9) {
            e = e9;
            c7763m = e;
            c5179e = c7776z.f31871t;
            if (c5179e != null) {
            }
        }
        i10 = i8;
        context = null;
        c7776z = this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0179, code lost:
    
        if (r7 > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x017c, code lost:
    
        if (r9 > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x017f, code lost:
    
        if (r9 < 0) goto L71;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13428d(C4711s c4711s, int[] iArr) {
        C4882e c4882e;
        int intValue;
        int intValue2;
        int i8;
        boolean z8;
        int i9;
        int i10;
        boolean z9;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int m9298i;
        int m3801k;
        m13440q();
        boolean equals = "audio/raw".equals(c4711s.f18564n);
        boolean z10 = this.f31856j;
        C7745A c7745a = this.f31868q;
        String str = c4711s.f18564n;
        int i16 = c4711s.f18540F;
        if (equals) {
            int i17 = c4711s.f18542H;
            AbstractC3489c.m6489z(AbstractC5617G.m9270O(i17));
            int m9316v = AbstractC5617G.m9316v(i17) * i16;
            C8315N c8315n = new C8315N(4);
            c8315n.m13908e(this.f31850g);
            c8315n.m13904a(this.f31846e);
            c8315n.m13905b((InterfaceC4885h[]) this.f31840b.f24121n);
            c4882e = new C4882e(c8315n.m13918i());
            if (c4882e.equals(this.f31874w)) {
                c4882e = this.f31874w;
            }
            int i18 = c4711s.f18543I;
            C7750F c7750f = this.f31844d;
            c7750f.f31690i = i18;
            c7750f.f31691j = c4711s.f18544J;
            this.f31842c.f31789i = iArr;
            try {
                C4883f m8122a = c4882e.m8122a(new C4883f(c4711s));
                c7745a.getClass();
                int i19 = m8122a.f19512b;
                int m9314t = AbstractC5617G.m9314t(i19);
                int i20 = m8122a.f19513c;
                i9 = AbstractC5617G.m9316v(i20) * i19;
                i8 = m8122a.f19511a;
                i11 = m9316v;
                intValue2 = m9314t;
                z9 = z10;
                intValue = i20;
                z8 = false;
                i10 = 0;
            } catch (C4884g e3) {
                throw new C7762l(e3, c4711s);
            }
        } else {
            c4882e = new C4882e(C8354n0.f35980q);
            C7755e m13432h = this.f31858k != 0 ? m13432h(c4711s) : C7755e.f31710d;
            int i21 = this.f31858k;
            int i22 = c4711s.f18541G;
            if (i21 == 0 || !m13432h.f31711a) {
                Pair m13378d = this.f31876y.m13378d(c4711s, this.f31813B);
                if (m13378d == null) {
                    throw new C7762l(c4711s, "Unable to configure passthrough for: " + c4711s);
                }
                intValue = ((Integer) m13378d.first).intValue();
                intValue2 = ((Integer) m13378d.second).intValue();
                i8 = i22;
                z8 = false;
                i9 = -1;
                i10 = 2;
                z9 = z10;
                i11 = -1;
            } else {
                str.getClass();
                int m7729d = AbstractC4668T.m7729d(str, c4711s.f18561k);
                c7745a.getClass();
                int m9314t2 = AbstractC5617G.m9314t(i16);
                intValue = m7729d;
                i8 = i22;
                i11 = -1;
                i9 = -1;
                i10 = 1;
                z8 = m13432h.f31712b;
                intValue2 = m9314t2;
                z9 = true;
            }
        }
        if (intValue == 0) {
            throw new C7762l(c4711s, "Invalid output encoding (mode=" + i10 + ") for: " + c4711s);
        }
        if (intValue2 == 0) {
            throw new C7762l(c4711s, "Invalid output channel config (mode=" + i10 + ") for: " + c4711s);
        }
        boolean equals2 = "audio/vnd.dts.hd;profile=lbr".equals(str);
        int i23 = c4711s.f18560j;
        if (equals2 && i23 == -1) {
            i23 = 768000;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i8, intValue2, intValue);
        AbstractC3489c.m6426F(minBufferSize != -2);
        int i24 = i9 != -1 ? i9 : 1;
        double d8 = z9 ? 8.0d : 1.0d;
        this.f31866o.getClass();
        if (i10 != 0) {
            if (i10 == 1) {
                i12 = i11;
                int m3801k2 = AbstractC1730b.m3801k(intValue);
                AbstractC3489c.m6426F(m3801k2 != -2147483647);
                m9298i = AbstractC6437i.m11050z((50000000 * m3801k2) / 1000000);
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException();
                }
                int i25 = intValue == 5 ? 500000 : intValue == 8 ? 1000000 : 250000;
                if (i23 != -1) {
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    roundingMode.getClass();
                    int i26 = i23 / 8;
                    int i27 = i23 - (8 * i26);
                    if (i27 != 0) {
                        int i28 = ((i23 ^ 8) >> 31) | 1;
                        switch (AbstractC9476d.f40001a[roundingMode.ordinal()]) {
                            case 1:
                                if (i27 != 0) {
                                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                                }
                                break;
                            case 2:
                                break;
                            case 3:
                                break;
                            case 4:
                                i26 += i28;
                                break;
                            case 5:
                                break;
                            case 6:
                            case 7:
                            case 8:
                                int abs = Math.abs(i27);
                                int abs2 = abs - (Math.abs(8) - abs);
                                if (abs2 == 0) {
                                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                                    break;
                                }
                                break;
                            default:
                                throw new AssertionError();
                        }
                    }
                    m3801k = i26;
                } else {
                    m3801k = AbstractC1730b.m3801k(intValue);
                    AbstractC3489c.m6426F(m3801k != -2147483647);
                }
                i12 = i11;
                m9298i = AbstractC6437i.m11050z((i25 * m3801k) / 1000000);
            }
            i14 = intValue2;
            i15 = i24;
            i13 = i8;
        } else {
            i12 = i11;
            long j8 = i8;
            i13 = i8;
            long j9 = i24;
            i14 = intValue2;
            i15 = i24;
            m9298i = AbstractC5617G.m9298i(minBufferSize * 4, AbstractC6437i.m11050z(((250000 * j8) * j9) / 1000000), AbstractC6437i.m11050z(((750000 * j8) * j9) / 1000000));
        }
        this.f31851g0 = false;
        C7772v c7772v = new C7772v(c4711s, i12, i10, i9, i13, i14, intValue, (((Math.max(minBufferSize, (int) (m9298i * d8)) + i15) - 1) / i15) * i15, c4882e, z9, z8, this.f31845d0);
        if (m13439o()) {
            this.f31872u = c7772v;
        } else {
            this.f31873v = c7772v;
        }
    }

    /* renamed from: e */
    public final void m13429e(long j8) {
        int write;
        C5179E c5179e;
        C7405G c7405g;
        boolean z8;
        if (this.f31831T == null) {
            return;
        }
        C3345Y c3345y = this.f31864n;
        if (((Exception) c3345y.f12038c) != null) {
            synchronized (f31809o0) {
                z8 = f31811q0 > 0;
            }
            if (z8 || SystemClock.elapsedRealtime() < c3345y.f12037b) {
                return;
            }
        }
        int remaining = this.f31831T.remaining();
        if (this.f31845d0) {
            AbstractC3489c.m6426F(j8 != -9223372036854775807L);
            if (j8 == Long.MIN_VALUE) {
                j8 = this.f31847e0;
            } else {
                this.f31847e0 = j8;
            }
            AudioTrack audioTrack = this.f31875x;
            ByteBuffer byteBuffer = this.f31831T;
            if (Build.VERSION.SDK_INT >= 26) {
                write = audioTrack.write(byteBuffer, remaining, 1, j8 * 1000);
            } else {
                if (this.f31818G == null) {
                    ByteBuffer allocate = ByteBuffer.allocate(16);
                    this.f31818G = allocate;
                    allocate.order(ByteOrder.BIG_ENDIAN);
                    this.f31818G.putInt(1431633921);
                }
                if (this.f31819H == 0) {
                    this.f31818G.putInt(4, remaining);
                    this.f31818G.putLong(8, j8 * 1000);
                    this.f31818G.position(0);
                    this.f31819H = remaining;
                }
                int remaining2 = this.f31818G.remaining();
                if (remaining2 > 0) {
                    int write2 = audioTrack.write(this.f31818G, remaining2, 1);
                    if (write2 < 0) {
                        this.f31819H = 0;
                        write = write2;
                    } else if (write2 < remaining2) {
                        write = 0;
                    }
                }
                write = audioTrack.write(byteBuffer, remaining, 1);
                if (write < 0) {
                    this.f31819H = 0;
                } else {
                    this.f31819H -= write;
                }
            }
        } else {
            write = this.f31875x.write(this.f31831T, remaining, 1);
        }
        this.f31849f0 = SystemClock.elapsedRealtime();
        if (write < 0) {
            if ((Build.VERSION.SDK_INT >= 24 && write == -6) || write == -32) {
                if (m13435k() <= 0) {
                    if (m13424p(this.f31875x)) {
                        if (this.f31873v.f31793c == 1) {
                            this.f31851g0 = true;
                        }
                    }
                }
                r2 = true;
            }
            C7765o c7765o = new C7765o(write, this.f31873v.f31791a, r2);
            C5179E c5179e2 = this.f31871t;
            if (c5179e2 != null) {
                c5179e2.m8667s(c7765o);
            }
            if (!c7765o.f31736n || this.f31838a == null) {
                c3345y.m5933a(c7765o);
                return;
            }
            C7752b c7752b = C7752b.f31701c;
            this.f31876y = c7752b;
            this.f31877z.m12439a(c7752b);
            throw c7765o;
        }
        c3345y.f12038c = null;
        c3345y.f12036a = -9223372036854775807L;
        c3345y.f12037b = -9223372036854775807L;
        if (m13424p(this.f31875x)) {
            if (this.f31823L > 0) {
                this.f31853h0 = false;
            }
            if (this.f31835X && (c5179e = this.f31871t) != null && write < remaining && !this.f31853h0 && (c7405g = ((C7746B) c5179e.f20878n).f45809T) != null) {
                c7405g.f30400a.f30448d0 = true;
            }
        }
        int i8 = this.f31873v.f31793c;
        if (i8 == 0) {
            this.f31822K += write;
        }
        if (write == remaining) {
            if (i8 != 0) {
                AbstractC3489c.m6426F(this.f31831T == this.f31829R);
                this.f31823L = (this.f31824M * this.f31830S) + this.f31823L;
            }
            this.f31831T = null;
        }
    }

    /* renamed from: f */
    public final boolean m13430f() {
        ByteBuffer byteBuffer;
        if (!this.f31874w.m8127f()) {
            m13429e(Long.MIN_VALUE);
            return this.f31831T == null;
        }
        this.f31874w.m8129h();
        m13443t(Long.MIN_VALUE);
        return this.f31874w.m8126e() && ((byteBuffer = this.f31831T) == null || !byteBuffer.hasRemaining());
    }

    /* renamed from: g */
    public final void m13431g() {
        C6062z c6062z;
        if (m13439o()) {
            this.f31820I = 0L;
            this.f31821J = 0L;
            this.f31822K = 0L;
            this.f31823L = 0L;
            this.f31853h0 = false;
            this.f31824M = 0;
            this.f31815D = new C7773w(this.f31816E, 0L, 0L);
            this.f31827P = 0L;
            this.f31814C = null;
            this.f31854i.clear();
            this.f31829R = null;
            this.f31830S = 0;
            this.f31831T = null;
            this.f31833V = false;
            this.f31832U = false;
            this.f31834W = false;
            this.f31818G = null;
            this.f31819H = 0;
            this.f31844d.f31696o = 0L;
            C4882e c4882e = this.f31873v.f31799i;
            this.f31874w = c4882e;
            c4882e.m8123b();
            AudioTrack audioTrack = this.f31852h.f31765c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f31875x.pause();
            }
            if (m13424p(this.f31875x)) {
                C6062z c6062z2 = this.f31860l;
                c6062z2.getClass();
                this.f31875x.unregisterStreamEventCallback((C7775y) c6062z2.f24122o);
                ((Handler) c6062z2.f24121n).removeCallbacksAndMessages(null);
            }
            C7761k m13423a = this.f31873v.m13423a();
            C7772v c7772v = this.f31872u;
            if (c7772v != null) {
                this.f31873v = c7772v;
                this.f31872u = null;
            }
            C7768r c7768r = this.f31852h;
            c7768r.m13386g();
            c7768r.f31765c = null;
            c7768r.f31767e = null;
            if (Build.VERSION.SDK_INT >= 24 && (c6062z = this.f31812A) != null) {
                C7774x c7774x = (C7774x) c6062z.f24123p;
                c7774x.getClass();
                ((AudioTrack) c6062z.f24121n).removeOnRoutingChangedListener(c7774x);
                c6062z.f24123p = null;
                this.f31812A = null;
            }
            AudioTrack audioTrack2 = this.f31875x;
            C5179E c5179e = this.f31871t;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (f31809o0) {
                try {
                    if (f31810p0 == null) {
                        String str = AbstractC5617G.f22445a;
                        f31810p0 = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC5616F("ExoPlayer:AudioTrackReleaseThread", 0));
                    }
                    f31811q0++;
                    f31810p0.schedule(new RunnableC3522m(audioTrack2, c5179e, handler, m13423a, 1), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f31875x = null;
        }
        C3345Y c3345y = this.f31864n;
        c3345y.f12038c = null;
        c3345y.f12036a = -9223372036854775807L;
        c3345y.f12037b = -9223372036854775807L;
        C3345Y c3345y2 = this.f31862m;
        c3345y2.f12038c = null;
        c3345y2.f12036a = -9223372036854775807L;
        c3345y2.f12037b = -9223372036854775807L;
        this.f31857j0 = 0L;
        this.f31859k0 = 0L;
        Handler handler2 = this.f31861l0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: h */
    public final C7755e m13432h(C4711s c4711s) {
        int i8;
        boolean booleanValue;
        boolean isOffloadedPlaybackSupported;
        int playbackOffloadSupport;
        if (this.f31851g0) {
            return C7755e.f31710d;
        }
        C4681d c4681d = this.f31813B;
        C11272S c11272s = this.f31867p;
        c11272s.getClass();
        c4711s.getClass();
        c4681d.getClass();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 29 || (i8 = c4711s.f18541G) == -1) {
            return C7755e.f31710d;
        }
        Boolean bool = (Boolean) c11272s.f47927o;
        boolean z8 = false;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            Context context = (Context) c11272s.f47926n;
            if (context != null) {
                String parameters = AbstractC4881d.m8115u(context).getParameters("offloadVariableRateSupported");
                c11272s.f47927o = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                c11272s.f47927o = Boolean.FALSE;
            }
            booleanValue = ((Boolean) c11272s.f47927o).booleanValue();
        }
        String str = c4711s.f18564n;
        str.getClass();
        int m7729d = AbstractC4668T.m7729d(str, c4711s.f18561k);
        if (m7729d == 0 || i9 < AbstractC5617G.m9312r(m7729d)) {
            return C7755e.f31710d;
        }
        int m9314t = AbstractC5617G.m9314t(c4711s.f18540F);
        if (m9314t == 0) {
            return C7755e.f31710d;
        }
        try {
            AudioFormat m9313s = AbstractC5617G.m9313s(i8, m9314t, m7729d);
            if (i9 < 31) {
                isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(m9313s, (AudioAttributes) c4681d.m7761b().f18262a);
                if (!isOffloadedPlaybackSupported) {
                    return C7755e.f31710d;
                }
                C6473c c6473c = new C6473c();
                c6473c.f26050a = true;
                c6473c.f26052c = booleanValue;
                return c6473c.m11214a();
            }
            playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(m9313s, (AudioAttributes) c4681d.m7761b().f18262a);
            if (playbackOffloadSupport == 0) {
                return C7755e.f31710d;
            }
            C6473c c6473c2 = new C6473c();
            if (i9 > 32 && playbackOffloadSupport == 2) {
                z8 = true;
            }
            c6473c2.f26050a = true;
            c6473c2.f26051b = z8;
            c6473c2.f26052c = booleanValue;
            return c6473c2.m11214a();
        } catch (IllegalArgumentException unused) {
            return C7755e.f31710d;
        }
    }

    /* renamed from: i */
    public final int m13433i(C4711s c4711s) {
        m13440q();
        if ("audio/raw".equals(c4711s.f18564n)) {
            int i8 = c4711s.f18542H;
            if (!AbstractC5617G.m9270O(i8)) {
                AbstractC4069E1.m7235u("Invalid PCM encoding: ", i8, "DefaultAudioSink");
                return 0;
            }
            if (i8 != 2) {
                return 1;
            }
        } else if (this.f31876y.m13378d(c4711s, this.f31813B) == null) {
            return 0;
        }
        return 2;
    }

    /* renamed from: j */
    public final long m13434j() {
        return this.f31873v.f31793c == 0 ? this.f31820I / r0.f31792b : this.f31821J;
    }

    /* renamed from: k */
    public final long m13435k() {
        C7772v c7772v = this.f31873v;
        if (c7772v.f31793c != 0) {
            return this.f31823L;
        }
        long j8 = this.f31822K;
        long j9 = c7772v.f31794d;
        String str = AbstractC5617G.f22445a;
        return ((j8 + j9) - 1) / j9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0115, code lost:
    
        if (r12.m13381b() == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x03d6, code lost:
    
        if (r5 == 0) goto L227;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0181  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m13436l(ByteBuffer byteBuffer, long j8, int i8) {
        boolean z8;
        int underrunCount;
        boolean z9;
        boolean z10;
        int i9;
        int m3803m;
        int i10;
        byte b8;
        int i11;
        byte b9;
        int i12;
        int i13;
        int i14;
        int i15;
        ByteBuffer byteBuffer2 = this.f31829R;
        boolean z11 = false;
        AbstractC3489c.m6489z(byteBuffer2 == null || byteBuffer == byteBuffer2);
        C7772v c7772v = this.f31872u;
        C7768r c7768r = this.f31852h;
        if (c7772v != null) {
            if (!m13430f()) {
                return false;
            }
            C7772v c7772v2 = this.f31872u;
            C7772v c7772v3 = this.f31873v;
            c7772v2.getClass();
            if (c7772v3.f31793c == c7772v2.f31793c && c7772v3.f31797g == c7772v2.f31797g && c7772v3.f31795e == c7772v2.f31795e && c7772v3.f31796f == c7772v2.f31796f && c7772v3.f31794d == c7772v2.f31794d && c7772v3.f31800j == c7772v2.f31800j && c7772v3.f31801k == c7772v2.f31801k) {
                this.f31873v = this.f31872u;
                this.f31872u = null;
                AudioTrack audioTrack = this.f31875x;
                if (audioTrack != null && m13424p(audioTrack) && this.f31873v.f31801k) {
                    if (this.f31875x.getPlayState() == 3) {
                        this.f31875x.setOffloadEndOfStream();
                        c7768r.f31760G = true;
                        C7767q c7767q = c7768r.f31767e;
                        if (c7767q != null) {
                            c7767q.f31745a.f31743f = true;
                        }
                    }
                    AudioTrack audioTrack2 = this.f31875x;
                    C4711s c4711s = this.f31873v.f31791a;
                    audioTrack2.setOffloadDelayPadding(c4711s.f18543I, c4711s.f18544J);
                    this.f31853h0 = true;
                }
            } else {
                m13442s();
                if (m13437m()) {
                    return false;
                }
                m13431g();
            }
            m13425a(j8);
        }
        boolean m13439o = m13439o();
        C3345Y c3345y = this.f31862m;
        if (!m13439o) {
            try {
                if (!m13438n()) {
                    return false;
                }
            } catch (C7763m e3) {
                if (e3.f31734n) {
                    throw e3;
                }
                c3345y.m5933a(e3);
                return false;
            }
        }
        c3345y.f12038c = null;
        c3345y.f12036a = -9223372036854775807L;
        c3345y.f12037b = -9223372036854775807L;
        if (this.f31826O) {
            this.f31827P = Math.max(0L, j8);
            this.f31825N = false;
            this.f31826O = false;
            if (m13447x()) {
                m13445v();
            }
            m13425a(j8);
            if (this.f31835X) {
                m13441r();
            }
        }
        long m13435k = m13435k();
        AudioTrack audioTrack3 = c7768r.f31765c;
        audioTrack3.getClass();
        int playState = audioTrack3.getPlayState();
        if (c7768r.f31769g) {
            if (playState == 2) {
                c7768r.f31779q = false;
            } else if (playState == 1) {
            }
            if (z11) {
                return false;
            }
            if (this.f31829R == null) {
                AbstractC3489c.m6489z(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
                if (byteBuffer.hasRemaining()) {
                    C7772v c7772v4 = this.f31873v;
                    if (c7772v4.f31793c != 0 && this.f31824M == 0) {
                        int i16 = c7772v4.f31797g;
                        if (i16 != 20) {
                            if (i16 != 30) {
                                switch (i16) {
                                    case 5:
                                    case 6:
                                        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                            i12 = AbstractC1730b.f6149c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                            m3803m = i12;
                                            break;
                                        } else {
                                            m3803m = 1536;
                                            break;
                                        }
                                    case 7:
                                    case 8:
                                        break;
                                    case 9:
                                        int position = byteBuffer.position();
                                        String str = AbstractC5617G.f22445a;
                                        int i17 = byteBuffer.getInt(position);
                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                            i17 = Integer.reverseBytes(i17);
                                        }
                                        if (((i17 & (-2097152)) == -2097152) && (i13 = (i17 >>> 19) & 3) != 1 && (i14 = (i17 >>> 17) & 3) != 0) {
                                            int i18 = (i17 >>> 12) & 15;
                                            int i19 = (i17 >>> 10) & 3;
                                            if (i18 != 0 && i18 != 15 && i19 != 3) {
                                                int i20 = 1152;
                                                if (i14 != 1) {
                                                    if (i14 != 2) {
                                                        if (i14 != 3) {
                                                            throw new IllegalArgumentException();
                                                        }
                                                        i20 = 384;
                                                    }
                                                } else if (i13 != 3) {
                                                    i20 = 576;
                                                }
                                                i12 = i20;
                                                if (i12 == -1) {
                                                    throw new IllegalArgumentException();
                                                }
                                                m3803m = i12;
                                                break;
                                            }
                                        }
                                        i12 = -1;
                                        if (i12 == -1) {
                                        }
                                        m3803m = i12;
                                        break;
                                    case 10:
                                        m3803m = 1024;
                                        break;
                                    case 11:
                                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                        m3803m = 2048;
                                        break;
                                    default:
                                        switch (i16) {
                                            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                                int position2 = byteBuffer.position();
                                                int limit = byteBuffer.limit() - 10;
                                                int i21 = position2;
                                                while (true) {
                                                    if (i21 <= limit) {
                                                        String str2 = AbstractC5617G.f22445a;
                                                        int i22 = byteBuffer.getInt(i21 + 4);
                                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                            i22 = Integer.reverseBytes(i22);
                                                        }
                                                        if ((i22 & (-2)) == -126718022) {
                                                            i15 = i21 - position2;
                                                        } else {
                                                            i21++;
                                                        }
                                                    } else {
                                                        i15 = -1;
                                                    }
                                                }
                                                if (i15 == -1) {
                                                    m3803m = 0;
                                                    break;
                                                } else {
                                                    i12 = (40 << ((byteBuffer.get((byteBuffer.position() + i15) + ((byteBuffer.get((byteBuffer.position() + i15) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                                                    m3803m = i12;
                                                    break;
                                                }
                                            case AbstractC12295c.f51960e /* 15 */:
                                                m3803m = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                                                break;
                                            case 16:
                                                break;
                                            case 17:
                                                byte[] bArr = new byte[16];
                                                int position3 = byteBuffer.position();
                                                byteBuffer.get(bArr);
                                                byteBuffer.position(position3);
                                                m3803m = AbstractC1730b.m3807q(new C1726K(16, bArr)).f4218c;
                                                break;
                                            case 18:
                                                break;
                                            default:
                                                throw new IllegalStateException(AbstractC10303E.m16467u(i16, "Unexpected audio encoding: "));
                                        }
                                }
                            }
                            if (byteBuffer.getInt(0) != -233094848 && byteBuffer.getInt(0) != -398277519) {
                                if (byteBuffer.getInt(0) == 622876772) {
                                    m3803m = 4096;
                                } else {
                                    int position4 = byteBuffer.position();
                                    byte b10 = byteBuffer.get(position4);
                                    if (b10 != -2) {
                                        if (b10 == -1) {
                                            i10 = (byteBuffer.get(position4 + 4) & 7) << 4;
                                            b9 = byteBuffer.get(position4 + 7);
                                        } else if (b10 != 31) {
                                            i10 = (byteBuffer.get(position4 + 4) & 1) << 6;
                                            b8 = byteBuffer.get(position4 + 5);
                                        } else {
                                            i10 = (byteBuffer.get(position4 + 5) & 7) << 4;
                                            b9 = byteBuffer.get(position4 + 6);
                                        }
                                        i11 = b9 & 60;
                                        m3803m = (((i11 >> 2) | i10) + 1) * 32;
                                    } else {
                                        i10 = (byteBuffer.get(position4 + 5) & 1) << 6;
                                        b8 = byteBuffer.get(position4 + 4);
                                    }
                                    i11 = b8 & 252;
                                    m3803m = (((i11 >> 2) | i10) + 1) * 32;
                                }
                            }
                            m3803m = 1024;
                        } else {
                            if ((byteBuffer.get(5) & 2) == 0) {
                                i9 = 0;
                            } else {
                                byte b11 = byteBuffer.get(26);
                                int i23 = 28;
                                int i24 = 28;
                                for (int i25 = 0; i25 < b11; i25++) {
                                    i24 += byteBuffer.get(i25 + 27);
                                }
                                byte b12 = byteBuffer.get(i24 + 26);
                                for (int i26 = 0; i26 < b12; i26++) {
                                    i23 += byteBuffer.get(i24 + 27 + i26);
                                }
                                i9 = i24 + i23;
                            }
                            int i27 = byteBuffer.get(i9 + 26) + 27 + i9;
                            m3803m = (int) ((AbstractC1730b.m3803m(byteBuffer.get(i27), byteBuffer.limit() - i27 > 1 ? byteBuffer.get(i27 + 1) : (byte) 0) * 48000) / 1000000);
                        }
                        this.f31824M = m3803m;
                    }
                    if (this.f31814C != null) {
                        if (!m13430f()) {
                            return false;
                        }
                        m13425a(j8);
                        this.f31814C = null;
                    }
                    long m9289d0 = AbstractC5617G.m9289d0(this.f31873v.f31791a.f18541G, m13434j() - this.f31844d.f31696o) + this.f31827P;
                    if (!this.f31825N && Math.abs(m9289d0 - j8) > 200000) {
                        C5179E c5179e = this.f31871t;
                        if (c5179e != null) {
                            StringBuilder m8449t = AbstractC5147m.m8449t(m9289d0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                            m8449t.append(j8);
                            c5179e.m8667s(new C7764n(m8449t.toString()));
                        }
                        this.f31825N = true;
                    }
                    if (this.f31825N) {
                        if (!m13430f()) {
                            return false;
                        }
                        long j9 = j8 - m9289d0;
                        this.f31827P += j9;
                        this.f31825N = false;
                        m13425a(j8);
                        C5179E c5179e2 = this.f31871t;
                        if (c5179e2 != null && j9 != 0) {
                            ((C7746B) c5179e2.f20878n).f31664d1 = true;
                        }
                    }
                    if (this.f31873v.f31793c == 0) {
                        this.f31820I += byteBuffer.remaining();
                        z9 = true;
                    } else {
                        z9 = true;
                        this.f31821J = (this.f31824M * i8) + this.f31821J;
                    }
                    this.f31829R = byteBuffer;
                    this.f31830S = i8;
                }
                return true;
            }
            z9 = true;
            m13443t(j8);
            if (!this.f31829R.hasRemaining()) {
                this.f31829R = null;
                this.f31830S = 0;
                return z9;
            }
            long m13435k2 = m13435k();
            if (c7768r.f31754A != -9223372036854775807L && m13435k2 > 0) {
                c7768r.f31762I.getClass();
                if (SystemClock.elapsedRealtime() - c7768r.f31754A >= 200) {
                    z10 = true;
                    if (z10) {
                        return false;
                    }
                    AbstractC5622e.m9364k("DefaultAudioSink", "Resetting stalled audio track");
                    m13431g();
                    return z9;
                }
            }
            z10 = false;
            if (z10) {
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            AudioTrack audioTrack4 = c7768r.f31765c;
            audioTrack4.getClass();
            underrunCount = audioTrack4.getUnderrunCount();
            z8 = underrunCount > c7768r.f31774l;
            c7768r.f31774l = underrunCount;
        } else {
            boolean z12 = c7768r.f31779q;
            boolean m13384e = c7768r.m13384e(m13435k);
            c7768r.f31779q = m13384e;
            z8 = (!z12 || m13384e || playState == 1) ? false : true;
        }
        if (z8) {
            int i28 = c7768r.f31766d;
            long m9307m0 = AbstractC5617G.m9307m0(c7768r.f31770h);
            C7776z c7776z = (C7776z) c7768r.f31763a.f20878n;
            if (c7776z.f31871t != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - c7776z.f31849f0;
                C7541b c7541b = ((C7746B) c7776z.f31871t.f20878n).f31655U0;
                Handler handler = (Handler) c7541b.f31039m;
                if (handler != null) {
                    handler.post(new RunnableC0720b(c7541b, i28, m9307m0, elapsedRealtime, 1));
                }
            }
        }
        z11 = true;
        if (z11) {
        }
    }

    /* renamed from: m */
    public final boolean m13437m() {
        boolean isOffloadedPlayback;
        if (!m13439o()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            isOffloadedPlayback = this.f31875x.isOffloadedPlayback();
            if (isOffloadedPlayback && this.f31834W) {
                return false;
            }
        }
        return this.f31852h.m13384e(m13435k());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m13438n() {
        boolean z8;
        AudioTrack m13427c;
        C10127h c10127h;
        C7103O c7103o;
        C7557r c7557r;
        boolean equals;
        boolean z9;
        LogSessionId unused;
        C3345Y c3345y = this.f31862m;
        if (((Exception) c3345y.f12038c) != null) {
            synchronized (f31809o0) {
                z9 = f31811q0 > 0;
            }
            if (z9 || SystemClock.elapsedRealtime() < c3345y.f12037b) {
                z8 = true;
                if (!z8) {
                    return false;
                }
                try {
                    C7772v c7772v = this.f31873v;
                    c7772v.getClass();
                    m13427c = m13427c(c7772v);
                } catch (C7763m e3) {
                    C7772v c7772v2 = this.f31873v;
                    if (c7772v2.f31798h > 1000000) {
                        C7772v c7772v3 = new C7772v(c7772v2.f31791a, c7772v2.f31792b, c7772v2.f31793c, c7772v2.f31794d, c7772v2.f31795e, c7772v2.f31796f, c7772v2.f31797g, 1000000, c7772v2.f31799i, c7772v2.f31800j, c7772v2.f31801k, c7772v2.f31802l);
                        try {
                            m13427c = m13427c(c7772v3);
                            this.f31873v = c7772v3;
                        } catch (C7763m e8) {
                            e3.addSuppressed(e8);
                            if (this.f31873v.f31793c == 1) {
                            }
                        }
                    }
                    if (this.f31873v.f31793c == 1) {
                        throw e3;
                    }
                    this.f31851g0 = true;
                    throw e3;
                }
                this.f31875x = m13427c;
                if (m13424p(m13427c)) {
                    AudioTrack audioTrack = this.f31875x;
                    if (this.f31860l == null) {
                        this.f31860l = new C6062z(this);
                    }
                    C6062z c6062z = this.f31860l;
                    Handler handler = (Handler) c6062z.f24121n;
                    Objects.requireNonNull(handler);
                    audioTrack.registerStreamEventCallback(new ExecutorC1233r(1, handler), (C7775y) c6062z.f24122o);
                    C7772v c7772v4 = this.f31873v;
                    if (c7772v4.f31801k) {
                        AudioTrack audioTrack2 = this.f31875x;
                        C4711s c4711s = c7772v4.f31791a;
                        audioTrack2.setOffloadDelayPadding(c4711s.f18543I, c4711s.f18544J);
                    }
                }
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 31 && (c7557r = this.f31870s) != null) {
                    AudioTrack audioTrack3 = this.f31875x;
                    LogSessionId m13164a = c7557r.m13164a();
                    unused = LogSessionId.LOG_SESSION_ID_NONE;
                    equals = m13164a.equals(LogSessionId.LOG_SESSION_ID_NONE);
                    if (!equals) {
                        audioTrack3.setLogSessionId(m13164a);
                    }
                }
                AudioTrack audioTrack4 = this.f31875x;
                C7772v c7772v5 = this.f31873v;
                boolean z10 = c7772v5.f31793c == 2;
                int i9 = c7772v5.f31797g;
                int i10 = c7772v5.f31794d;
                int i11 = c7772v5.f31798h;
                C7768r c7768r = this.f31852h;
                c7768r.f31765c = audioTrack4;
                c7768r.f31766d = i11;
                c7768r.f31767e = new C7767q(audioTrack4, c7768r.f31763a);
                c7768r.f31768f = audioTrack4.getSampleRate();
                c7768r.f31769g = z10 && i8 < 23 && (i9 == 5 || i9 == 6);
                boolean m9270O = AbstractC5617G.m9270O(i9);
                c7768r.f31780r = m9270O;
                c7768r.f31770h = m9270O ? AbstractC5617G.m9289d0(c7768r.f31768f, i11 / i10) : -9223372036854775807L;
                c7768r.f31783u = 0L;
                c7768r.f31784v = 0L;
                c7768r.f31760G = false;
                c7768r.f31761H = 0L;
                c7768r.f31785w = 0L;
                c7768r.f31779q = false;
                c7768r.f31788z = -9223372036854775807L;
                c7768r.f31754A = -9223372036854775807L;
                c7768r.f31781s = 0L;
                c7768r.f31778p = 0L;
                c7768r.f31771i = 1.0f;
                c7768r.f31774l = 0;
                c7768r.f31773k = -9223372036854775807L;
                c7768r.f31757D = this.f31865n0;
                if (m13439o()) {
                    this.f31875x.setVolume(this.f31828Q);
                }
                this.f31841b0.getClass();
                C5179E c5179e = this.f31843c0;
                if (c5179e != null && i8 >= 23) {
                    this.f31875x.setPreferredDevice((AudioDeviceInfo) c5179e.f20878n);
                    C7103O c7103o2 = this.f31877z;
                    if (c7103o2 != null) {
                        c7103o2.m12441c((AudioDeviceInfo) this.f31843c0.f20878n);
                    }
                }
                if (i8 >= 24 && (c7103o = this.f31877z) != null) {
                    this.f31812A = new C6062z(this.f31875x, c7103o);
                }
                this.f31826O = true;
                int audioSessionId = this.f31875x.getAudioSessionId();
                boolean z11 = audioSessionId != this.f31837Z;
                this.f31837Z = audioSessionId;
                C5179E c5179e2 = this.f31871t;
                if (c5179e2 != null) {
                    C7761k m13423a = this.f31873v.m13423a();
                    C7541b c7541b = ((C7746B) c5179e2.f20878n).f31655U0;
                    Handler handler2 = (Handler) c7541b.f31039m;
                    if (handler2 != null) {
                        handler2.post(new RunnableC7758h(c7541b, m13423a, 0));
                    }
                    if (z11) {
                        this.f31839a0 = true;
                        C5179E c5179e3 = this.f31871t;
                        int i12 = this.f31837Z;
                        C7746B c7746b = (C7746B) c5179e3.f20878n;
                        if (i8 >= 35 && (c10127h = c7746b.f31657W0) != null) {
                            c10127h.m16225F(i12);
                        }
                        C7541b c7541b2 = c7746b.f31655U0;
                        Handler handler3 = (Handler) c7541b2.f31039m;
                        if (handler3 != null) {
                            handler3.post(new RunnableC2755h(c7541b2, i12, 3));
                        }
                    }
                }
                return true;
            }
        }
        z8 = false;
        if (!z8) {
        }
    }

    /* renamed from: o */
    public final boolean m13439o() {
        return this.f31875x != null;
    }

    /* renamed from: q */
    public final void m13440q() {
        Context context;
        C7752b c7752b;
        C7753c c7753c;
        Looper myLooper = Looper.myLooper();
        boolean z8 = this.f31877z == null || this.f31855i0 == myLooper;
        StringBuilder sb = new StringBuilder("DefaultAudioSink accessed on multiple threads: ");
        Looper looper = this.f31855i0;
        sb.append(looper == null ? "null" : looper.getThread().getName());
        sb.append(" and ");
        sb.append(myLooper != null ? myLooper.getThread().getName() : "null");
        AbstractC3489c.m6425E(sb.toString(), z8);
        if (this.f31877z == null && (context = this.f31838a) != null) {
            this.f31855i0 = myLooper;
            C7103O c7103o = new C7103O(context, new C0070g0(19, this), this.f31813B, this.f31843c0);
            this.f31877z = c7103o;
            if (c7103o.f28567b) {
                c7752b = (C7752b) c7103o.f28573h;
                c7752b.getClass();
            } else {
                c7103o.f28567b = true;
                C7754d c7754d = (C7754d) c7103o.f28572g;
                if (c7754d != null) {
                    c7754d.f31707a.registerContentObserver(c7754d.f31708b, false, c7754d);
                }
                int i8 = Build.VERSION.SDK_INT;
                Handler handler = (Handler) c7103o.f28569d;
                Context context2 = c7103o.f28566a;
                if (i8 >= 23 && (c7753c = (C7753c) c7103o.f28570e) != null) {
                    AbstractC4881d.m8115u(context2).registerAudioDeviceCallback(c7753c, handler);
                }
                C7752b m13377c = C7752b.m13377c(context2, context2.registerReceiver((C5640w) c7103o.f28571f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (C4681d) c7103o.f28575j, (C5179E) c7103o.f28574i);
                c7103o.f28573h = m13377c;
                c7752b = m13377c;
            }
            this.f31876y = c7752b;
        }
        this.f31876y.getClass();
    }

    /* renamed from: r */
    public final void m13441r() {
        this.f31835X = true;
        if (m13439o()) {
            C7768r c7768r = this.f31852h;
            if (c7768r.f31788z != -9223372036854775807L) {
                c7768r.f31762I.getClass();
                c7768r.f31788z = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
            }
            c7768r.f31773k = AbstractC5617G.m9289d0(c7768r.f31768f, c7768r.m13381b());
            C7767q c7767q = c7768r.f31767e;
            c7767q.getClass();
            c7767q.m13379a(0);
            if (!this.f31833V || m13424p(this.f31875x)) {
                this.f31875x.play();
            }
        }
    }

    /* renamed from: s */
    public final void m13442s() {
        if (this.f31833V) {
            return;
        }
        this.f31833V = true;
        long m13435k = m13435k();
        C7768r c7768r = this.f31852h;
        c7768r.f31755B = c7768r.m13381b();
        c7768r.f31762I.getClass();
        c7768r.f31788z = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
        c7768r.f31756C = m13435k;
        if (m13424p(this.f31875x)) {
            this.f31834W = false;
        }
        this.f31875x.stop();
        this.f31819H = 0;
    }

    /* renamed from: t */
    public final void m13443t(long j8) {
        m13429e(j8);
        if (this.f31831T != null) {
            return;
        }
        if (!this.f31874w.m8127f()) {
            ByteBuffer byteBuffer = this.f31829R;
            if (byteBuffer != null) {
                m13446w(byteBuffer);
                m13429e(j8);
                return;
            }
            return;
        }
        while (!this.f31874w.m8126e()) {
            do {
                ByteBuffer m8125d = this.f31874w.m8125d();
                if (m8125d.hasRemaining()) {
                    m13446w(m8125d);
                    m13429e(j8);
                } else {
                    ByteBuffer byteBuffer2 = this.f31829R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f31874w.m8130i(this.f31829R);
                    }
                }
            } while (this.f31831T == null);
            return;
        }
    }

    /* renamed from: u */
    public final void m13444u() {
        m13431g();
        C8316O listIterator = this.f31850g.listIterator(0);
        while (listIterator.hasNext()) {
            ((InterfaceC4885h) listIterator.next()).mo8133c();
        }
        this.f31846e.mo8133c();
        this.f31848f.mo8133c();
        C4882e c4882e = this.f31874w;
        if (c4882e != null) {
            c4882e.m8131j();
        }
        this.f31835X = false;
        this.f31851g0 = false;
    }

    /* renamed from: v */
    public final void m13445v() {
        PlaybackParams allowDefaults;
        PlaybackParams speed;
        PlaybackParams pitch;
        PlaybackParams audioFallbackMode;
        PlaybackParams playbackParams;
        float speed2;
        PlaybackParams playbackParams2;
        float pitch2;
        if (m13439o()) {
            allowDefaults = AbstractC1558M.m3338f().allowDefaults();
            speed = allowDefaults.setSpeed(this.f31816E.f18258a);
            pitch = speed.setPitch(this.f31816E.f18259b);
            audioFallbackMode = pitch.setAudioFallbackMode(2);
            try {
                this.f31875x.setPlaybackParams(audioFallbackMode);
            } catch (IllegalArgumentException e3) {
                AbstractC5622e.m9365l("DefaultAudioSink", "Failed to set playback params", e3);
            }
            playbackParams = this.f31875x.getPlaybackParams();
            speed2 = playbackParams.getSpeed();
            playbackParams2 = this.f31875x.getPlaybackParams();
            pitch2 = playbackParams2.getPitch();
            C4673Y c4673y = new C4673Y(speed2, pitch2);
            this.f31816E = c4673y;
            float f8 = c4673y.f18258a;
            C7768r c7768r = this.f31852h;
            c7768r.f31771i = f8;
            C7767q c7767q = c7768r.f31767e;
            if (c7767q != null) {
                c7767q.m13379a(0);
            }
            c7768r.m13386g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d2  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13446w(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i8;
        byte b8;
        int i9;
        int i10;
        AbstractC3489c.m6426F(this.f31831T == null);
        if (byteBuffer.hasRemaining()) {
            if (this.f31873v.f31793c == 0) {
                int m9310p = (int) AbstractC5617G.m9310p(this.f31873v.f31795e, AbstractC5617G.m9277V(20L));
                long m13435k = m13435k();
                long j8 = m9310p;
                if (m13435k < j8) {
                    C7772v c7772v = this.f31873v;
                    int i11 = c7772v.f31797g;
                    int i12 = (int) m13435k;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i12 < m9310p) {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                i10 = (byteBuffer.get() & 255) << 24;
                            } else if (i11 == 4) {
                                float m9296h = AbstractC5617G.m9296h(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i10 = (int) (m9296h < 0.0f ? (-m9296h) * (-2.1474836E9f) : m9296h * 2.1474836E9f);
                            } else if (i11 == 21) {
                                i8 = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b8 = byteBuffer.get();
                            } else if (i11 != 22) {
                                if (i11 == 268435456) {
                                    i8 = (byteBuffer.get() & 255) << 24;
                                    i9 = (byteBuffer.get() & 255) << 16;
                                } else if (i11 == 1342177280) {
                                    i8 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i9 = (byteBuffer.get() & 255) << 8;
                                } else {
                                    if (i11 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    i8 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i9 = byteBuffer.get() & 255;
                                }
                                i10 = i8 | i9;
                            } else {
                                i8 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b8 = byteBuffer.get();
                            }
                            int i13 = (int) ((i10 * i12) / j8);
                            if (i11 != 2) {
                                byteBuffer2.put((byte) (i13 >> 16));
                                byteBuffer2.put((byte) (i13 >> 24));
                            } else if (i11 == 3) {
                                byteBuffer2.put((byte) (i13 >> 24));
                            } else if (i11 != 4) {
                                if (i11 == 21) {
                                    byteBuffer2.put((byte) (i13 >> 8));
                                    byteBuffer2.put((byte) (i13 >> 16));
                                    byteBuffer2.put((byte) (i13 >> 24));
                                } else if (i11 == 22) {
                                    byteBuffer2.put((byte) i13);
                                    byteBuffer2.put((byte) (i13 >> 8));
                                    byteBuffer2.put((byte) (i13 >> 16));
                                    byteBuffer2.put((byte) (i13 >> 24));
                                } else if (i11 == 268435456) {
                                    byteBuffer2.put((byte) (i13 >> 24));
                                    byteBuffer2.put((byte) (i13 >> 16));
                                } else if (i11 == 1342177280) {
                                    byteBuffer2.put((byte) (i13 >> 24));
                                    byteBuffer2.put((byte) (i13 >> 16));
                                    byteBuffer2.put((byte) (i13 >> 8));
                                } else {
                                    if (i11 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    byteBuffer2.put((byte) (i13 >> 24));
                                    byteBuffer2.put((byte) (i13 >> 16));
                                    byteBuffer2.put((byte) (i13 >> 8));
                                    byteBuffer2.put((byte) i13);
                                }
                            } else if (i13 < 0) {
                                byteBuffer2.putFloat((-i13) / (-2.1474836E9f));
                            } else {
                                byteBuffer2.putFloat(i13 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != c7772v.f31794d + position) {
                                i12++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i8 = (byteBuffer.get() & 255) << 16;
                            b8 = byteBuffer.get();
                        }
                        i9 = (b8 & 255) << 24;
                        i10 = i8 | i9;
                        int i132 = (int) ((i10 * i12) / j8);
                        if (i11 != 2) {
                        }
                        if (byteBuffer.position() != c7772v.f31794d + position) {
                        }
                    }
                    byteBuffer2.put(byteBuffer);
                    byteBuffer2.flip();
                    this.f31831T = byteBuffer2;
                }
            }
            byteBuffer2 = byteBuffer;
            this.f31831T = byteBuffer2;
        }
    }

    /* renamed from: x */
    public final boolean m13447x() {
        C7772v c7772v = this.f31873v;
        return c7772v != null && c7772v.f31800j && Build.VERSION.SDK_INT >= 23;
    }
}
