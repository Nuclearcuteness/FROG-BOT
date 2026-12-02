package p297i2;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.Method;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p270f2.RunnableC7093E;
import p288h2.C7541b;

/* renamed from: i2.r */
/* loaded from: classes3.dex */
public final class C7768r {

    /* renamed from: A */
    public long f31754A;

    /* renamed from: B */
    public long f31755B;

    /* renamed from: C */
    public long f31756C;

    /* renamed from: D */
    public boolean f31757D;

    /* renamed from: E */
    public long f31758E;

    /* renamed from: F */
    public long f31759F;

    /* renamed from: G */
    public boolean f31760G;

    /* renamed from: H */
    public long f31761H;

    /* renamed from: I */
    public C5612B f31762I;

    /* renamed from: a */
    public final C5179E f31763a;

    /* renamed from: b */
    public final long[] f31764b;

    /* renamed from: c */
    public AudioTrack f31765c;

    /* renamed from: d */
    public int f31766d;

    /* renamed from: e */
    public C7767q f31767e;

    /* renamed from: f */
    public int f31768f;

    /* renamed from: g */
    public boolean f31769g;

    /* renamed from: h */
    public long f31770h;

    /* renamed from: i */
    public float f31771i;

    /* renamed from: j */
    public boolean f31772j;

    /* renamed from: k */
    public long f31773k;

    /* renamed from: l */
    public int f31774l;

    /* renamed from: m */
    public long f31775m;

    /* renamed from: n */
    public long f31776n;

    /* renamed from: o */
    public Method f31777o;

    /* renamed from: p */
    public long f31778p;

    /* renamed from: q */
    public boolean f31779q;

    /* renamed from: r */
    public boolean f31780r;

    /* renamed from: s */
    public long f31781s;

    /* renamed from: t */
    public long f31782t;

    /* renamed from: u */
    public long f31783u;

    /* renamed from: v */
    public long f31784v;

    /* renamed from: w */
    public long f31785w;

    /* renamed from: x */
    public int f31786x;

    /* renamed from: y */
    public int f31787y;

    /* renamed from: z */
    public long f31788z;

    public C7768r(C5179E c5179e) {
        this.f31763a = c5179e;
        try {
            this.f31777o = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f31764b = new long[10];
        this.f31759F = -9223372036854775807L;
        this.f31758E = -9223372036854775807L;
        this.f31762I = C5612B.f22435a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0103  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m13380a() {
        AudioTrack audioTrack;
        C5179E c5179e;
        long j8;
        long j9;
        boolean z8;
        long m13382c;
        int playState;
        int i8;
        C5179E c5179e2;
        long j10;
        C7767q c7767q;
        long j11;
        AudioTimestamp audioTimestamp;
        C7767q c7767q2;
        AudioTimestamp audioTimestamp2;
        boolean z9;
        Method method;
        Method method2;
        long intValue;
        AudioTrack audioTrack2 = this.f31765c;
        audioTrack2.getClass();
        int playState2 = audioTrack2.getPlayState();
        C5179E c5179e3 = this.f31763a;
        if (playState2 == 3) {
            this.f31762I.getClass();
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.f31776n >= 30000) {
                long m9289d0 = AbstractC5617G.m9289d0(this.f31768f, m13381b());
                if (m9289d0 != 0) {
                    int i9 = this.f31786x;
                    j8 = 1000;
                    long m9263H = AbstractC5617G.m9263H(this.f31771i, m9289d0) - nanoTime;
                    long[] jArr = this.f31764b;
                    jArr[i9] = m9263H;
                    this.f31786x = (this.f31786x + 1) % 10;
                    int i10 = this.f31787y;
                    if (i10 < 10) {
                        this.f31787y = i10 + 1;
                    }
                    this.f31776n = nanoTime;
                    this.f31775m = 0L;
                    int i11 = 0;
                    while (true) {
                        int i12 = this.f31787y;
                        if (i11 >= i12) {
                            break;
                        }
                        this.f31775m = (jArr[i11] / i12) + this.f31775m;
                        i11++;
                    }
                } else {
                    audioTrack = audioTrack2;
                    c5179e = c5179e3;
                    j8 = 1000;
                    j9 = 0;
                }
            } else {
                j8 = 1000;
            }
            if (this.f31769g) {
                audioTrack = audioTrack2;
                c5179e = c5179e3;
                j9 = 0;
            } else {
                if (!this.f31780r || (method = this.f31777o) == null) {
                    c5179e2 = c5179e3;
                    j10 = 5000000;
                } else {
                    j10 = 5000000;
                    if (nanoTime - this.f31781s >= 500000) {
                        try {
                            AudioTrack audioTrack3 = this.f31765c;
                            audioTrack3.getClass();
                            Integer num = (Integer) method.invoke(audioTrack3, null);
                            String str = AbstractC5617G.f22445a;
                            intValue = num.intValue() * j8;
                            c5179e2 = c5179e3;
                        } catch (Exception unused) {
                            c5179e2 = c5179e3;
                            method2 = null;
                        }
                        try {
                            long j12 = intValue - this.f31770h;
                            this.f31778p = j12;
                            long max = Math.max(j12, 0L);
                            this.f31778p = max;
                            if (max > 5000000) {
                                AbstractC5622e.m9364k("DefaultAudioSink", "Ignoring impossibly large audio latency: " + max);
                                this.f31778p = 0L;
                            }
                        } catch (Exception unused2) {
                            method2 = null;
                            this.f31777o = method2;
                            this.f31781s = nanoTime;
                            c7767q = this.f31767e;
                            c7767q.getClass();
                            float f8 = this.f31771i;
                            long m13382c2 = m13382c(nanoTime);
                            j9 = 0;
                            if (nanoTime - c7767q.f31751g < c7767q.f31750f) {
                            }
                            this.f31762I.getClass();
                            long nanoTime2 = System.nanoTime() / j8;
                            C7767q c7767q3 = this.f31767e;
                            c7767q3.getClass();
                            if (c7767q3.f31748d == 2) {
                            }
                            if (z8) {
                            }
                            playState = audioTrack.getPlayState();
                            if (playState == 3) {
                            }
                            return m13382c;
                        }
                        this.f31781s = nanoTime;
                    } else {
                        c5179e2 = c5179e3;
                    }
                }
                c7767q = this.f31767e;
                c7767q.getClass();
                float f82 = this.f31771i;
                long m13382c22 = m13382c(nanoTime);
                j9 = 0;
                if (nanoTime - c7767q.f31751g < c7767q.f31750f) {
                    c7767q.f31751g = nanoTime;
                    C7766p c7766p = c7767q.f31745a;
                    AudioTrack audioTrack4 = c7766p.f31738a;
                    AudioTimestamp audioTimestamp3 = c7766p.f31739b;
                    boolean timestamp = audioTrack4.getTimestamp(audioTimestamp3);
                    if (timestamp) {
                        j11 = m13382c22;
                        long j13 = audioTimestamp3.framePosition;
                        audioTimestamp = audioTimestamp3;
                        long j14 = c7766p.f31741d;
                        if (j14 > j13) {
                            if (c7766p.f31743f) {
                                c7766p.f31744g += j14;
                                c7766p.f31743f = false;
                            } else {
                                c7766p.f31740c++;
                            }
                        }
                        c7766p.f31741d = j13;
                        c7766p.f31742e = j13 + c7766p.f31744g + (c7766p.f31740c << 32);
                    } else {
                        j11 = m13382c22;
                        audioTimestamp = audioTimestamp3;
                    }
                    int i13 = c7767q.f31746b;
                    if (timestamp) {
                        long j15 = audioTimestamp.nanoTime / j8;
                        z9 = timestamp;
                        c5179e = c5179e2;
                        long m9260E = AbstractC5617G.m9260E(f82, nanoTime - (c7766p.f31739b.nanoTime / j8)) + AbstractC5617G.m9289d0(i13, c7766p.f31742e);
                        long abs = Math.abs(j15 - nanoTime);
                        C5179E c5179e4 = c7767q.f31747c;
                        if (abs > j10) {
                            long j16 = c7766p.f31742e;
                            c5179e4.getClass();
                            audioTrack = audioTrack2;
                            StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                            sb.append(j16);
                            sb.append(", ");
                            sb.append(j15);
                            sb.append(", ");
                            sb.append(nanoTime);
                            sb.append(", ");
                            sb.append(j11);
                            sb.append(", ");
                            C7776z c7776z = (C7776z) c5179e4.f20878n;
                            sb.append(c7776z.m13434j());
                            sb.append(", ");
                            sb.append(c7776z.m13435k());
                            AbstractC5622e.m9364k("DefaultAudioSink", sb.toString());
                            c7767q.m13379a(4);
                            c7767q2 = c7767q;
                            audioTimestamp2 = audioTimestamp;
                        } else {
                            audioTrack = audioTrack2;
                            long j17 = j11;
                            if (Math.abs(m9260E - j17) > j10) {
                                long j18 = c7766p.f31742e;
                                c5179e4.getClass();
                                audioTimestamp2 = audioTimestamp;
                                StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                                sb2.append(j18);
                                sb2.append(", ");
                                sb2.append(j15);
                                sb2.append(", ");
                                sb2.append(nanoTime);
                                sb2.append(", ");
                                sb2.append(j17);
                                sb2.append(", ");
                                C7776z c7776z2 = (C7776z) c5179e4.f20878n;
                                sb2.append(c7776z2.m13434j());
                                sb2.append(", ");
                                sb2.append(c7776z2.m13435k());
                                AbstractC5622e.m9364k("DefaultAudioSink", sb2.toString());
                                c7767q2 = c7767q;
                                c7767q2.m13379a(4);
                            } else {
                                c7767q2 = c7767q;
                                audioTimestamp2 = audioTimestamp;
                                if (c7767q2.f31748d == 4) {
                                    c7767q2.m13379a(0);
                                }
                            }
                        }
                    } else {
                        c5179e = c5179e2;
                        audioTrack = audioTrack2;
                        c7767q2 = c7767q;
                        audioTimestamp2 = audioTimestamp;
                        z9 = timestamp;
                    }
                    int i14 = c7767q2.f31748d;
                    if (i14 == 0) {
                        AudioTimestamp audioTimestamp4 = audioTimestamp2;
                        if (z9) {
                            long j19 = audioTimestamp4.nanoTime;
                            if (j19 / j8 >= c7767q2.f31749e) {
                                c7767q2.f31752h = c7766p.f31742e;
                                c7767q2.f31753i = j19 / j8;
                                c7767q2.m13379a(1);
                            }
                        } else if (nanoTime - c7767q2.f31749e > 500000) {
                            c7767q2.m13379a(3);
                        }
                    } else if (i14 != 1) {
                        if (i14 != 2) {
                            if (i14 != 3) {
                                if (i14 != 4) {
                                    throw new IllegalStateException();
                                }
                            } else if (z9) {
                                c7767q2.m13379a(0);
                            }
                        } else if (!z9) {
                            c7767q2.m13379a(0);
                        }
                    } else if (z9) {
                        long j20 = c7766p.f31742e;
                        long j21 = c7767q2.f31752h;
                        if (j20 > j21) {
                            if (Math.abs((AbstractC5617G.m9260E(f82, nanoTime - (c7766p.f31739b.nanoTime / j8)) + AbstractC5617G.m9289d0(i13, c7766p.f31742e)) - (AbstractC5617G.m9260E(f82, nanoTime - c7767q2.f31753i) + AbstractC5617G.m9289d0(i13, j21))) < j8) {
                                c7767q2.m13379a(2);
                            }
                        }
                        if (nanoTime - c7767q2.f31749e > 2000000) {
                            c7767q2.m13379a(3);
                        } else {
                            c7767q2.f31752h = c7766p.f31742e;
                            c7767q2.f31753i = audioTimestamp2.nanoTime / j8;
                        }
                    } else {
                        c7767q2.m13379a(0);
                    }
                    this.f31762I.getClass();
                    long nanoTime22 = System.nanoTime() / j8;
                    C7767q c7767q32 = this.f31767e;
                    c7767q32.getClass();
                    z8 = c7767q32.f31748d == 2;
                    if (z8) {
                        float f9 = this.f31771i;
                        C7766p c7766p2 = c7767q32.f31745a;
                        m13382c = AbstractC5617G.m9260E(f9, nanoTime22 - (c7766p2.f31739b.nanoTime / j8)) + AbstractC5617G.m9289d0(c7767q32.f31746b, c7766p2.f31742e);
                    } else {
                        m13382c = m13382c(nanoTime22);
                    }
                    playState = audioTrack.getPlayState();
                    if (playState == 3) {
                        if (z8 || ((i8 = c7767q32.f31748d) != 0 && i8 != 1)) {
                            m13385f(m13382c);
                        }
                        long j22 = this.f31759F;
                        if (j22 != -9223372036854775807L) {
                            long j23 = m13382c - this.f31758E;
                            long m9260E2 = AbstractC5617G.m9260E(this.f31771i, nanoTime22 - j22);
                            long j24 = this.f31758E + m9260E2;
                            long abs2 = Math.abs(j24 - m13382c);
                            if (j23 != j9 && abs2 < 1000000) {
                                long j25 = (10 * m9260E2) / 100;
                                m13382c = AbstractC5617G.m9300j(m13382c, j24 - j25, j24 + j25);
                            }
                        }
                        if (!this.f31757D && !this.f31772j) {
                            long j26 = this.f31758E;
                            if (j26 != -9223372036854775807L && m13382c > j26) {
                                this.f31772j = true;
                                long m9263H2 = AbstractC5617G.m9263H(this.f31771i, AbstractC5617G.m9307m0(m13382c - j26));
                                this.f31762I.getClass();
                                long currentTimeMillis = System.currentTimeMillis() - AbstractC5617G.m9307m0(m9263H2);
                                C5179E c5179e5 = ((C7776z) c5179e.f20878n).f31871t;
                                if (c5179e5 != null) {
                                    C7541b c7541b = ((C7746B) c5179e5.f20878n).f31655U0;
                                    Handler handler = (Handler) c7541b.f31039m;
                                    if (handler != null) {
                                        handler.post(new RunnableC7093E(c7541b, currentTimeMillis, 2));
                                    }
                                }
                            }
                        }
                        this.f31759F = nanoTime22;
                        this.f31758E = m13382c;
                    } else if (playState == 1) {
                        m13385f(m13382c);
                    }
                    return m13382c;
                }
                c5179e = c5179e2;
                audioTrack = audioTrack2;
            }
        } else {
            audioTrack = audioTrack2;
            c5179e = c5179e3;
            j8 = 1000;
            j9 = 0;
        }
        this.f31762I.getClass();
        long nanoTime222 = System.nanoTime() / j8;
        C7767q c7767q322 = this.f31767e;
        c7767q322.getClass();
        if (c7767q322.f31748d == 2) {
        }
        if (z8) {
        }
        playState = audioTrack.getPlayState();
        if (playState == 3) {
        }
        return m13382c;
    }

    /* renamed from: b */
    public final long m13381b() {
        if (this.f31788z != -9223372036854775807L) {
            return Math.min(this.f31756C, m13383d());
        }
        this.f31762I.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.f31782t >= 5) {
            AudioTrack audioTrack = this.f31765c;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
                if (this.f31769g) {
                    if (playState == 2 && playbackHeadPosition == 0) {
                        this.f31785w = this.f31783u;
                    }
                    playbackHeadPosition += this.f31785w;
                }
                if (Build.VERSION.SDK_INT <= 29) {
                    if (playbackHeadPosition != 0 || this.f31783u <= 0 || playState != 3) {
                        this.f31754A = -9223372036854775807L;
                    } else if (this.f31754A == -9223372036854775807L) {
                        this.f31754A = elapsedRealtime;
                    }
                }
                long j8 = this.f31783u;
                if (j8 > playbackHeadPosition) {
                    if (this.f31760G) {
                        this.f31761H += j8;
                        this.f31760G = false;
                    } else {
                        this.f31784v++;
                    }
                }
                this.f31783u = playbackHeadPosition;
            }
            this.f31782t = elapsedRealtime;
        }
        return this.f31783u + this.f31761H + (this.f31784v << 32);
    }

    /* renamed from: c */
    public final long m13382c(long j8) {
        long m9260E;
        if (this.f31787y != 0) {
            m9260E = AbstractC5617G.m9260E(this.f31771i, j8 + this.f31775m);
        } else if (this.f31788z != -9223372036854775807L) {
            m9260E = AbstractC5617G.m9289d0(this.f31768f, m13383d());
        } else {
            m9260E = AbstractC5617G.m9289d0(this.f31768f, m13381b());
        }
        long max = Math.max(0L, m9260E - this.f31778p);
        if (this.f31788z == -9223372036854775807L) {
            return max;
        }
        return Math.min(AbstractC5617G.m9289d0(this.f31768f, this.f31756C), max);
    }

    /* renamed from: d */
    public final long m13383d() {
        AudioTrack audioTrack = this.f31765c;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.f31755B;
        }
        this.f31762I.getClass();
        return this.f31755B + AbstractC5617G.m9310p(this.f31768f, AbstractC5617G.m9260E(this.f31771i, AbstractC5617G.m9277V(SystemClock.elapsedRealtime()) - this.f31788z));
    }

    /* renamed from: e */
    public final boolean m13384e(long j8) {
        if (j8 > AbstractC5617G.m9310p(this.f31768f, m13380a())) {
            return true;
        }
        if (!this.f31769g) {
            return false;
        }
        AudioTrack audioTrack = this.f31765c;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 2 && m13381b() == 0;
    }

    /* renamed from: f */
    public final void m13385f(long j8) {
        if (this.f31757D) {
            long j9 = this.f31773k;
            if (j9 == -9223372036854775807L || j8 < j9) {
                return;
            }
            long m9263H = AbstractC5617G.m9263H(this.f31771i, j8 - j9);
            this.f31762I.getClass();
            long currentTimeMillis = System.currentTimeMillis() - AbstractC5617G.m9307m0(m9263H);
            this.f31773k = -9223372036854775807L;
            C5179E c5179e = ((C7776z) this.f31763a.f20878n).f31871t;
            if (c5179e != null) {
                C7541b c7541b = ((C7746B) c5179e.f20878n).f31655U0;
                Handler handler = (Handler) c7541b.f31039m;
                if (handler != null) {
                    handler.post(new RunnableC7093E(c7541b, currentTimeMillis, 2));
                }
            }
        }
    }

    /* renamed from: g */
    public final void m13386g() {
        this.f31775m = 0L;
        this.f31787y = 0;
        this.f31786x = 0;
        this.f31776n = 0L;
        this.f31758E = -9223372036854775807L;
        this.f31759F = -9223372036854775807L;
        this.f31772j = false;
    }
}
