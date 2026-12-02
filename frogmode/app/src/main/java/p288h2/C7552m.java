package p288h2;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.Executor;
import p003A2.C0034D;
import p003A2.C0039H;
import p003A2.C0047P;
import p003A2.C0105y;
import p015B6.AbstractC0382t;
import p038E3.C0743D;
import p070I0.AbstractC1558M;
import p172U1.AbstractC4687g;
import p172U1.AbstractC4706p0;
import p172U1.C4656H;
import p172U1.C4657H0;
import p172U1.C4670V;
import p172U1.C4672X;
import p172U1.C4682d0;
import p172U1.C4700m0;
import p172U1.C4701n;
import p172U1.C4704o0;
import p172U1.C4707q;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.C5641x;
import p225a2.AbstractC5900x;
import p225a2.C5875J;
import p225a2.C5895s;
import p225a2.C5899w;
import p225a2.C5901y;
import p270f2.RunnableC7125f0;
import p279g2.C7402D;
import p279g2.C7436g;
import p279g2.C7452o;
import p297i2.C7761k;
import p297i2.C7763m;
import p297i2.C7765o;
import p301i6.C8316O;
import p304j$.util.Objects;
import p335m2.C10119A;
import p335m2.C10123d;
import p335m2.C10128i;
import p379r2.C10761m;
import p379r2.C10764p;

/* renamed from: h2.m */
/* loaded from: classes3.dex */
public final class C7552m implements InterfaceC7542c, InterfaceC7553n {

    /* renamed from: A */
    public int f31077A;

    /* renamed from: B */
    public boolean f31078B;

    /* renamed from: a */
    public final Context f31079a;

    /* renamed from: c */
    public final C7549j f31081c;

    /* renamed from: d */
    public final PlaybackSession f31082d;

    /* renamed from: j */
    public String f31088j;

    /* renamed from: k */
    public PlaybackMetrics.Builder f31089k;

    /* renamed from: l */
    public int f31090l;

    /* renamed from: o */
    public C4672X f31093o;

    /* renamed from: p */
    public C0047P f31094p;

    /* renamed from: q */
    public C0047P f31095q;

    /* renamed from: r */
    public C0047P f31096r;

    /* renamed from: s */
    public C4711s f31097s;

    /* renamed from: t */
    public C4711s f31098t;

    /* renamed from: u */
    public C4711s f31099u;

    /* renamed from: v */
    public boolean f31100v;

    /* renamed from: w */
    public int f31101w;

    /* renamed from: x */
    public boolean f31102x;

    /* renamed from: y */
    public int f31103y;

    /* renamed from: z */
    public int f31104z;

    /* renamed from: b */
    public final Executor f31080b = AbstractC5619b.m9344q();

    /* renamed from: f */
    public final C4704o0 f31084f = new C4704o0();

    /* renamed from: g */
    public final C4700m0 f31085g = new C4700m0();

    /* renamed from: i */
    public final HashMap f31087i = new HashMap();

    /* renamed from: h */
    public final HashMap f31086h = new HashMap();

    /* renamed from: e */
    public final long f31083e = SystemClock.elapsedRealtime();

    /* renamed from: m */
    public int f31091m = 0;

    /* renamed from: n */
    public int f31092n = 0;

    public C7552m(Context context, PlaybackSession playbackSession) {
        this.f31079a = context.getApplicationContext();
        this.f31082d = playbackSession;
        C7549j c7549j = new C7549j();
        this.f31081c = c7549j;
        c7549j.f31073d = this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03d6  */
    /* JADX WARN: Type inference failed for: r10v10, types: [A2.P] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // p288h2.InterfaceC7542c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo6041a(C7402D c7402d, C7541b c7541b) {
        C7549j c7549j;
        int i8;
        boolean z8;
        C0743D c0743d;
        PlaybackErrorEvent.Builder timeSinceCreatedMillis;
        PlaybackErrorEvent.Builder errorCode;
        PlaybackErrorEvent.Builder subErrorCode;
        PlaybackErrorEvent.Builder exception;
        PlaybackErrorEvent build;
        Executor executor;
        int i9;
        Executor executor2;
        ?? r10;
        int i10;
        int i11;
        boolean z9;
        PlaybackStateEvent.Builder state;
        PlaybackStateEvent.Builder timeSinceCreatedMillis2;
        PlaybackStateEvent build2;
        NetworkEvent.Builder networkType;
        NetworkEvent.Builder timeSinceCreatedMillis3;
        NetworkEvent build3;
        C4711s c4711s;
        C4701n c4701n;
        int i12;
        int i13 = 5;
        C4707q c4707q = (C4707q) c7541b.f31039m;
        if (c4707q.f18446a.size() == 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            int size = c4707q.f18446a.size();
            c7549j = this.f31081c;
            if (i14 >= size) {
                break;
            }
            int m7799b = c4707q.m7799b(i14);
            C7540a m13058j = c7541b.m13058j(m7799b);
            if (m7799b == 0) {
                c7549j.m13087i(m13058j);
            } else if (m7799b == 11) {
                c7549j.m13086h(this.f31090l, m13058j);
            } else {
                c7549j.m13085g(m13058j);
            }
            i14++;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (c7541b.m13054e(0)) {
            C7540a m13058j2 = c7541b.m13058j(0);
            if (this.f31089k != null) {
                m13154v(m13058j2.f31030b, m13058j2.f31032d);
            }
        }
        if (c7541b.m13054e(2) && this.f31089k != null) {
            C8316O listIterator = c7402d.mo5663I().f18708a.listIterator(0);
            loop1: while (true) {
                if (!listIterator.hasNext()) {
                    c4701n = null;
                    break;
                }
                C4720w0 c4720w0 = (C4720w0) listIterator.next();
                for (int i15 = 0; i15 < c4720w0.f18697a; i15++) {
                    if (c4720w0.f18701e[i15] && (c4701n = c4720w0.m7818a(i15).f18568r) != null) {
                        break loop1;
                    }
                }
            }
            if (c4701n != null) {
                PlaybackMetrics.Builder builder = this.f31089k;
                String str = AbstractC5617G.f22445a;
                PlaybackMetrics.Builder m13102k = AbstractC7550k.m13102k(builder);
                int i16 = 0;
                while (true) {
                    if (i16 >= c4701n.f18405p) {
                        i12 = 1;
                        break;
                    }
                    UUID uuid = c4701n.f18402m[i16].f18386n;
                    if (uuid.equals(AbstractC4687g.f18337d)) {
                        i12 = 3;
                        break;
                    } else if (uuid.equals(AbstractC4687g.f18338e)) {
                        i12 = 2;
                        break;
                    } else {
                        if (uuid.equals(AbstractC4687g.f18336c)) {
                            i12 = 6;
                            break;
                        }
                        i16++;
                    }
                }
                m13102k.setDrmType(i12);
            }
        }
        if (c7541b.m13054e(1011)) {
            this.f31077A++;
        }
        C4672X c4672x = this.f31093o;
        Context context = this.f31079a;
        Executor executor3 = this.f31080b;
        long j8 = this.f31083e;
        if (c4672x == null) {
            executor = executor3;
            i9 = 1;
        } else {
            boolean z10 = this.f31101w == 4;
            int i17 = c4672x.f18252m;
            if (i17 == 1001) {
                c0743d = new C0743D(20, 0);
            } else {
                if (c4672x instanceof C7452o) {
                    C7452o c7452o = (C7452o) c4672x;
                    z8 = c7452o.f30705v == 1;
                    i8 = c7452o.f30709z;
                } else {
                    i8 = 0;
                    z8 = false;
                }
                Throwable cause = c4672x.getCause();
                cause.getClass();
                int i18 = 27;
                if (!(cause instanceof IOException)) {
                    int i19 = 24;
                    if (z8 && (i8 == 0 || i8 == 1)) {
                        c0743d = new C0743D(35, 0);
                    } else if (z8 && i8 == 3) {
                        c0743d = new C0743D(15, 0);
                    } else if (z8 && i8 == 2) {
                        c0743d = new C0743D(23, 0);
                    } else {
                        if (cause instanceof C10764p) {
                            c0743d = new C0743D(13, AbstractC5617G.m9258C(((C10764p) cause).f45769p));
                        } else if (cause instanceof C10761m) {
                            c0743d = new C0743D(14, ((C10761m) cause).f45753m);
                        } else if (cause instanceof OutOfMemoryError) {
                            c0743d = new C0743D(14, 0);
                        } else if (cause instanceof C7763m) {
                            c0743d = new C0743D(17, ((C7763m) cause).f31733m);
                        } else if (cause instanceof C7765o) {
                            c0743d = new C0743D(18, ((C7765o) cause).f31735m);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode2 = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (AbstractC5617G.m9257B(errorCode2)) {
                                case 6002:
                                    break;
                                case 6003:
                                    i19 = 28;
                                    break;
                                case 6004:
                                    i19 = 25;
                                    break;
                                case 6005:
                                    i19 = 26;
                                    break;
                                default:
                                    i19 = 27;
                                    break;
                            }
                            c0743d = new C0743D(i19, errorCode2);
                        } else {
                            c0743d = new C0743D(22, 0);
                        }
                        timeSinceCreatedMillis = AbstractC7551l.m13127f().setTimeSinceCreatedMillis(elapsedRealtime - j8);
                        errorCode = timeSinceCreatedMillis.setErrorCode(c0743d.f2589a);
                        subErrorCode = errorCode.setSubErrorCode(c0743d.f2590b);
                        exception = subErrorCode.setException(c4672x);
                        build = exception.build();
                        RunnableC7125f0 runnableC7125f0 = new RunnableC7125f0(this, 6, build);
                        executor = executor3;
                        executor.execute(runnableC7125f0);
                        i9 = 1;
                        this.f31078B = true;
                        this.f31093o = null;
                    }
                    timeSinceCreatedMillis = AbstractC7551l.m13127f().setTimeSinceCreatedMillis(elapsedRealtime - j8);
                    errorCode = timeSinceCreatedMillis.setErrorCode(c0743d.f2589a);
                    subErrorCode = errorCode.setSubErrorCode(c0743d.f2590b);
                    exception = subErrorCode.setException(c4672x);
                    build = exception.build();
                    RunnableC7125f0 runnableC7125f02 = new RunnableC7125f0(this, 6, build);
                    executor = executor3;
                    executor.execute(runnableC7125f02);
                    i9 = 1;
                    this.f31078B = true;
                    this.f31093o = null;
                } else if (cause instanceof C5901y) {
                    c0743d = new C0743D(5, ((C5901y) cause).f23223q);
                } else if ((cause instanceof AbstractC5900x) || (cause instanceof C4670V)) {
                    c0743d = new C0743D(z10 ? 10 : 11, 0);
                } else {
                    boolean z11 = cause instanceof C5899w;
                    if (z11 || (cause instanceof C5875J)) {
                        if (C5641x.m9389a(context).m9390b() == 1) {
                            c0743d = new C0743D(3, 0);
                        } else {
                            Throwable cause2 = cause.getCause();
                            c0743d = cause2 instanceof UnknownHostException ? new C0743D(6, 0) : cause2 instanceof SocketTimeoutException ? new C0743D(7, 0) : (z11 && ((C5899w) cause).f23222p == 1) ? new C0743D(4, 0) : new C0743D(8, 0);
                        }
                    } else if (i17 == 1002) {
                        c0743d = new C0743D(21, 0);
                    } else if (cause instanceof C10128i) {
                        Throwable cause3 = cause.getCause();
                        cause3.getClass();
                        if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                            int m9258C = AbstractC5617G.m9258C(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                            switch (AbstractC5617G.m9257B(m9258C)) {
                                case 6002:
                                    i18 = 24;
                                    break;
                                case 6003:
                                    i18 = 28;
                                    break;
                                case 6004:
                                    i18 = 25;
                                    break;
                                case 6005:
                                    i18 = 26;
                                    break;
                            }
                            c0743d = new C0743D(i18, m9258C);
                        } else {
                            c0743d = AbstractC1558M.m3358z(cause3) ? new C0743D(27, 0) : cause3 instanceof NotProvisionedException ? new C0743D(24, 0) : cause3 instanceof DeniedByServerException ? new C0743D(29, 0) : cause3 instanceof C10119A ? new C0743D(23, 0) : cause3 instanceof C10123d ? new C0743D(28, 0) : new C0743D(30, 0);
                        }
                    } else if ((cause instanceof C5895s) && (cause.getCause() instanceof FileNotFoundException)) {
                        Throwable cause4 = cause.getCause();
                        cause4.getClass();
                        Throwable cause5 = cause4.getCause();
                        c0743d = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new C0743D(32, 0) : new C0743D(31, 0);
                    } else {
                        c0743d = new C0743D(9, 0);
                    }
                }
            }
            timeSinceCreatedMillis = AbstractC7551l.m13127f().setTimeSinceCreatedMillis(elapsedRealtime - j8);
            errorCode = timeSinceCreatedMillis.setErrorCode(c0743d.f2589a);
            subErrorCode = errorCode.setSubErrorCode(c0743d.f2590b);
            exception = subErrorCode.setException(c4672x);
            build = exception.build();
            RunnableC7125f0 runnableC7125f022 = new RunnableC7125f0(this, 6, build);
            executor = executor3;
            executor.execute(runnableC7125f022);
            i9 = 1;
            this.f31078B = true;
            this.f31093o = null;
        }
        if (c7541b.m13054e(2)) {
            C4722x0 mo5663I = c7402d.mo5663I();
            boolean m7822a = mo5663I.m7822a(2);
            boolean m7822a2 = mo5663I.m7822a(i9);
            boolean m7822a3 = mo5663I.m7822a(3);
            if (m7822a || m7822a2 || m7822a3) {
                if (m7822a) {
                    executor2 = executor;
                    c4711s = null;
                } else {
                    if (!Objects.equals(this.f31097s, null)) {
                        int i20 = this.f31097s == null ? 1 : 0;
                        this.f31097s = null;
                        int i21 = i20;
                        c4711s = null;
                        executor2 = executor;
                        i10 = 4;
                        m13155w(1, elapsedRealtime, null, i21);
                        if (!m7822a2 && !Objects.equals(this.f31098t, c4711s)) {
                            int i22 = this.f31098t != null ? 1 : 0;
                            this.f31098t = c4711s;
                            m13155w(0, elapsedRealtime, c4711s, i22);
                        }
                        if (!m7822a3 && !Objects.equals(this.f31099u, c4711s)) {
                            int i23 = this.f31099u != null ? 1 : 0;
                            this.f31099u = c4711s;
                            m13155w(2, elapsedRealtime, c4711s, i23);
                        }
                        r10 = c4711s;
                        if (m13152t(this.f31094p)) {
                            C0047P c0047p = this.f31094p;
                            C4711s c4711s2 = (C4711s) c0047p.f106o;
                            if (c4711s2.f18572v != -1) {
                                if (!Objects.equals(this.f31097s, c4711s2)) {
                                    C4711s c4711s3 = this.f31097s;
                                    int i24 = c0047p.f105n;
                                    int i25 = (c4711s3 == null && i24 == 0) ? 1 : i24;
                                    this.f31097s = c4711s2;
                                    m13155w(1, elapsedRealtime, c4711s2, i25);
                                }
                                this.f31094p = r10;
                            }
                        }
                        if (m13152t(this.f31095q)) {
                            C0047P c0047p2 = this.f31095q;
                            C4711s c4711s4 = (C4711s) c0047p2.f106o;
                            if (!Objects.equals(this.f31098t, c4711s4)) {
                                C4711s c4711s5 = this.f31098t;
                                int i26 = c0047p2.f105n;
                                int i27 = (c4711s5 == null && i26 == 0) ? 1 : i26;
                                this.f31098t = c4711s4;
                                m13155w(0, elapsedRealtime, c4711s4, i27);
                            }
                            this.f31095q = r10;
                        }
                        if (m13152t(this.f31096r)) {
                            C0047P c0047p3 = this.f31096r;
                            C4711s c4711s6 = (C4711s) c0047p3.f106o;
                            if (!Objects.equals(this.f31099u, c4711s6)) {
                                C4711s c4711s7 = this.f31099u;
                                int i28 = c0047p3.f105n;
                                int i29 = (c4711s7 == null && i28 == 0) ? 1 : i28;
                                this.f31099u = c4711s6;
                                m13155w(2, elapsedRealtime, c4711s6, i29);
                            }
                            this.f31096r = r10;
                        }
                        switch (C5641x.m9389a(context).m9390b()) {
                            case 0:
                                i11 = 0;
                                break;
                            case 1:
                                i11 = 9;
                                break;
                            case 2:
                                i11 = 2;
                                break;
                            case 3:
                                i11 = 4;
                                break;
                            case 4:
                                i11 = 5;
                                break;
                            case 5:
                                i11 = 6;
                                break;
                            case 6:
                            case 8:
                            default:
                                i11 = 1;
                                break;
                            case 7:
                                i11 = 3;
                                break;
                            case 9:
                                i11 = 8;
                                break;
                            case 10:
                                i11 = 7;
                                break;
                        }
                        if (i11 != this.f31092n) {
                            this.f31092n = i11;
                            networkType = AbstractC7551l.m13126e().setNetworkType(i11);
                            timeSinceCreatedMillis3 = networkType.setTimeSinceCreatedMillis(elapsedRealtime - j8);
                            build3 = timeSinceCreatedMillis3.build();
                            executor2.execute(new RunnableC7125f0(this, 5, build3));
                        }
                        if (c7402d.mo5700b() != 2) {
                            this.f31100v = false;
                        }
                        if (c7402d.mo5724n() == null) {
                            this.f31102x = false;
                        } else if (c7541b.m13054e(10)) {
                            this.f31102x = true;
                        }
                        int mo5700b = c7402d.mo5700b();
                        if (this.f31100v) {
                            z9 = true;
                        } else if (this.f31102x) {
                            z9 = true;
                            i13 = 13;
                        } else if (mo5700b == i10) {
                            z9 = true;
                            i13 = 11;
                        } else {
                            i13 = 12;
                            if (mo5700b == 2) {
                                int i30 = this.f31091m;
                                if (i30 == 0 || i30 == 2 || i30 == 12) {
                                    z9 = true;
                                    i13 = 2;
                                } else if (c7402d.mo5653D()) {
                                    z9 = true;
                                    i13 = c7402d.mo5723m0() != 0 ? 10 : 6;
                                } else {
                                    z9 = true;
                                    i13 = 7;
                                }
                            } else if (mo5700b != 3) {
                                z9 = true;
                                if (mo5700b != 1 || this.f31091m == 0) {
                                    i13 = this.f31091m;
                                }
                            } else if (c7402d.mo5653D()) {
                                z9 = true;
                                i13 = c7402d.mo5723m0() != 0 ? 9 : 3;
                            } else {
                                z9 = true;
                                i13 = 4;
                            }
                        }
                        if (this.f31091m != i13) {
                            this.f31091m = i13;
                            this.f31078B = z9;
                            state = AbstractC7550k.m13105n().setState(this.f31091m);
                            timeSinceCreatedMillis2 = state.setTimeSinceCreatedMillis(elapsedRealtime - j8);
                            build2 = timeSinceCreatedMillis2.build();
                            executor2.execute(new RunnableC7125f0(this, 8, build2));
                        }
                        if (c7541b.m13054e(1028)) {
                            c7549j.m13081c(c7541b.m13058j(1028));
                            return;
                        }
                        return;
                    }
                    executor2 = executor;
                    c4711s = null;
                }
                i10 = 4;
                if (!m7822a2) {
                    if (this.f31098t != null) {
                    }
                    this.f31098t = c4711s;
                    m13155w(0, elapsedRealtime, c4711s, i22);
                }
                if (!m7822a3) {
                    if (this.f31099u != null) {
                    }
                    this.f31099u = c4711s;
                    m13155w(2, elapsedRealtime, c4711s, i23);
                }
                r10 = c4711s;
                if (m13152t(this.f31094p)) {
                }
                if (m13152t(this.f31095q)) {
                }
                if (m13152t(this.f31096r)) {
                }
                switch (C5641x.m9389a(context).m9390b()) {
                }
                if (i11 != this.f31092n) {
                }
                if (c7402d.mo5700b() != 2) {
                }
                if (c7402d.mo5724n() == null) {
                }
                int mo5700b2 = c7402d.mo5700b();
                if (this.f31100v) {
                }
                if (this.f31091m != i13) {
                }
                if (c7541b.m13054e(1028)) {
                }
            }
        }
        executor2 = executor;
        r10 = 0;
        i10 = 4;
        if (m13152t(this.f31094p)) {
        }
        if (m13152t(this.f31095q)) {
        }
        if (m13152t(this.f31096r)) {
        }
        switch (C5641x.m9389a(context).m9390b()) {
        }
        if (i11 != this.f31092n) {
        }
        if (c7402d.mo5700b() != 2) {
        }
        if (c7402d.mo5724n() == null) {
        }
        int mo5700b22 = c7402d.mo5700b();
        if (this.f31100v) {
        }
        if (this.f31091m != i13) {
        }
        if (c7541b.m13054e(1028)) {
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: b */
    public final void mo6042b(C7540a c7540a, C0034D c0034d) {
        C0039H c0039h = c7540a.f31032d;
        if (c0039h == null) {
            return;
        }
        C4711s c4711s = (C4711s) c0034d.f74r;
        c4711s.getClass();
        c0039h.getClass();
        C0047P c0047p = new C0047P(c4711s, c0034d.f73q, this.f31081c.m13083e(c7540a.f31030b, c0039h));
        int i8 = c0034d.f71o;
        if (i8 != 0) {
            if (i8 == 1) {
                this.f31095q = c0047p;
                return;
            } else if (i8 != 2) {
                if (i8 != 3) {
                    return;
                }
                this.f31096r = c0047p;
                return;
            }
        }
        this.f31094p = c0047p;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: c */
    public final /* synthetic */ void mo6043c(int i8, long j8, C7540a c7540a) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: d */
    public final void mo6044d(int i8, long j8, C7540a c7540a) {
        C0039H c0039h = c7540a.f31032d;
        if (c0039h != null) {
            String m13083e = this.f31081c.m13083e(c7540a.f31030b, c0039h);
            HashMap hashMap = this.f31087i;
            Long l8 = (Long) hashMap.get(m13083e);
            HashMap hashMap2 = this.f31086h;
            Long l9 = (Long) hashMap2.get(m13083e);
            hashMap.put(m13083e, Long.valueOf((l8 == null ? 0L : l8.longValue()) + j8));
            hashMap2.put(m13083e, Long.valueOf((l9 != null ? l9.longValue() : 0L) + i8));
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: e */
    public final void mo6045e(C7436g c7436g) {
        this.f31103y += c7436g.f30613g;
        this.f31104z += c7436g.f30611e;
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: f */
    public final void mo13148f(C7540a c7540a, String str, boolean z8) {
        C0039H c0039h = c7540a.f31032d;
        if ((c0039h == null || !c0039h.m85b()) && str.equals(this.f31088j)) {
            m13153u();
        }
        this.f31086h.remove(str);
        this.f31087i.remove(str);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: g */
    public final /* synthetic */ void mo6046g(C7540a c7540a, C7436g c7436g) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: h */
    public final /* synthetic */ void mo6047h(C7540a c7540a, String str, long j8) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: i */
    public final void mo6048i(C7540a c7540a, C4657H0 c4657h0) {
        C0047P c0047p = this.f31094p;
        if (c0047p != null) {
            C4711s c4711s = (C4711s) c0047p.f106o;
            if (c4711s.f18572v == -1) {
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18487t = c4657h0.f18082a;
                m7810a.f18488u = c4657h0.f18083b;
                this.f31094p = new C0047P(new C4711s(m7810a), c0047p.f105n, (String) c0047p.f107p);
            }
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: j */
    public final /* synthetic */ void mo6049j(C7540a c7540a, String str, long j8) {
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: l */
    public final void mo13150l(C7540a c7540a, String str) {
        PlaybackMetrics.Builder playerName;
        PlaybackMetrics.Builder playerVersion;
        C0039H c0039h = c7540a.f31032d;
        if (c0039h == null || !c0039h.m85b()) {
            m13153u();
            this.f31088j = str;
            playerName = AbstractC0382t.m905i().setPlayerName("AndroidXMedia3");
            playerVersion = playerName.setPlayerVersion("1.8.1");
            this.f31089k = playerVersion;
            m13154v(c7540a.f31030b, c0039h);
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: m */
    public final /* synthetic */ void mo6050m(C7540a c7540a, C4711s c4711s) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: n */
    public final void mo6051n(C4672X c4672x) {
        this.f31093o = c4672x;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: p */
    public final /* synthetic */ void mo6052p(C7540a c7540a, C7761k c7761k) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: q */
    public final /* synthetic */ void mo6053q(Exception exc) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: r */
    public final void mo6054r(C7540a c7540a, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        this.f31101w = c0034d.f69m;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: s */
    public final void mo6055s(C4682d0 c4682d0, int i8) {
        if (i8 == 1) {
            this.f31100v = true;
        }
        this.f31090l = i8;
    }

    /* renamed from: t */
    public final boolean m13152t(C0047P c0047p) {
        String str;
        if (c0047p == null) {
            return false;
        }
        C7549j c7549j = this.f31081c;
        synchronized (c7549j) {
            str = c7549j.f31075f;
        }
        return ((String) c0047p.f107p).equals(str);
    }

    /* renamed from: u */
    public final void m13153u() {
        PlaybackMetrics build;
        PlaybackMetrics.Builder builder = this.f31089k;
        if (builder != null && this.f31078B) {
            builder.setAudioUnderrunCount(this.f31077A);
            this.f31089k.setVideoFramesDropped(this.f31103y);
            this.f31089k.setVideoFramesPlayed(this.f31104z);
            Long l8 = (Long) this.f31086h.get(this.f31088j);
            this.f31089k.setNetworkTransferDurationMillis(l8 == null ? 0L : l8.longValue());
            Long l9 = (Long) this.f31087i.get(this.f31088j);
            this.f31089k.setNetworkBytesRead(l9 == null ? 0L : l9.longValue());
            this.f31089k.setStreamSource((l9 == null || l9.longValue() <= 0) ? 0 : 1);
            build = this.f31089k.build();
            this.f31080b.execute(new RunnableC7125f0(this, 7, build));
        }
        this.f31089k = null;
        this.f31088j = null;
        this.f31077A = 0;
        this.f31103y = 0;
        this.f31104z = 0;
        this.f31097s = null;
        this.f31098t = null;
        this.f31099u = null;
        this.f31078B = false;
    }

    /* renamed from: v */
    public final void m13154v(AbstractC4706p0 abstractC4706p0, C0039H c0039h) {
        int mo37b;
        PlaybackMetrics.Builder builder = this.f31089k;
        if (c0039h == null || (mo37b = abstractC4706p0.mo37b(c0039h.f77a)) == -1) {
            return;
        }
        C4700m0 c4700m0 = this.f31085g;
        int i8 = 0;
        abstractC4706p0.mo38f(mo37b, c4700m0, false);
        int i9 = c4700m0.f18397c;
        C4704o0 c4704o0 = this.f31084f;
        abstractC4706p0.m7796n(i9, c4704o0);
        C4656H c4656h = c4704o0.f18428c.f18121b;
        if (c4656h != null) {
            int m9268M = AbstractC5617G.m9268M(c4656h.f18070a, c4656h.f18071b);
            i8 = m9268M != 0 ? m9268M != 1 ? m9268M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i8);
        if (c4704o0.f18438m != -9223372036854775807L && !c4704o0.f18436k && !c4704o0.f18434i && !c4704o0.m7790a()) {
            builder.setMediaDurationMillis(AbstractC5617G.m9307m0(c4704o0.f18438m));
        }
        builder.setPlaybackType(c4704o0.m7790a() ? 2 : 1);
        this.f31078B = true;
    }

    /* renamed from: w */
    public final void m13155w(int i8, long j8, C4711s c4711s, int i9) {
        TrackChangeEvent.Builder timeSinceCreatedMillis;
        TrackChangeEvent build;
        int i10;
        timeSinceCreatedMillis = AbstractC7551l.m13128g(i8).setTimeSinceCreatedMillis(j8 - this.f31083e);
        if (c4711s != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i9 != 1) {
                i10 = 3;
                if (i9 != 2) {
                    i10 = i9 != 3 ? 1 : 4;
                }
            } else {
                i10 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i10);
            String str = c4711s.f18563m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c4711s.f18564n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c4711s.f18561k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i11 = c4711s.f18560j;
            if (i11 != -1) {
                timeSinceCreatedMillis.setBitrate(i11);
            }
            int i12 = c4711s.f18571u;
            if (i12 != -1) {
                timeSinceCreatedMillis.setWidth(i12);
            }
            int i13 = c4711s.f18572v;
            if (i13 != -1) {
                timeSinceCreatedMillis.setHeight(i13);
            }
            int i14 = c4711s.f18540F;
            if (i14 != -1) {
                timeSinceCreatedMillis.setChannelCount(i14);
            }
            int i15 = c4711s.f18541G;
            if (i15 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i15);
            }
            String str4 = c4711s.f18554d;
            if (str4 != null) {
                String str5 = AbstractC5617G.f22445a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f8 = c4711s.f18575y;
            if (f8 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f8);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f31078B = true;
        build = timeSinceCreatedMillis.build();
        this.f31080b.execute(new RunnableC7125f0(this, 4, build));
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: k */
    public final void mo13149k(String str) {
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: o */
    public final void mo13151o(C7540a c7540a, String str) {
    }
}
