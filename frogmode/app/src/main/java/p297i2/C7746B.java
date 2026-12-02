package p297i2;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.LoudnessCodecController;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p055G2.RunnableC1207N;
import p055G2.RunnableC1218c;
import p055G2.RunnableC1237v;
import p070I0.AbstractC1558M;
import p072I2.AbstractC1730b;
import p125O4.C3273F2;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4668T;
import p172U1.C4673Y;
import p172U1.C4681d;
import p172U1.C4683e;
import p172U1.C4709r;
import p172U1.C4711s;
import p181V1.AbstractC4881d;
import p181V1.C4890m;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5623f;
import p199X1.C5612B;
import p199X1.C5640w;
import p262e2.C6939f;
import p270f2.C7103O;
import p270f2.RunnableC7125f0;
import p271f3.AbstractC7166j;
import p279g2.C7405G;
import p279g2.C7436g;
import p279g2.C7438h;
import p279g2.C7469w0;
import p279g2.InterfaceC7416S;
import p288h2.C7541b;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p335m2.C10127h;
import p335m2.InterfaceC10129j;
import p379r2.AbstractC10766r;
import p379r2.AbstractC10773y;
import p379r2.C10757i;
import p379r2.C10762n;
import p379r2.C10768t;
import p379r2.InterfaceC10758j;
import p379r2.InterfaceC10759k;
import p403u3.C11272S;

/* renamed from: i2.B */
/* loaded from: classes3.dex */
public final class C7746B extends AbstractC10766r implements InterfaceC7416S {

    /* renamed from: T0 */
    public final Context f31654T0;

    /* renamed from: U0 */
    public final C7541b f31655U0;

    /* renamed from: V0 */
    public final C7776z f31656V0;

    /* renamed from: W0 */
    public final C10127h f31657W0;

    /* renamed from: X0 */
    public int f31658X0;

    /* renamed from: Y0 */
    public boolean f31659Y0;

    /* renamed from: Z0 */
    public boolean f31660Z0;

    /* renamed from: a1 */
    public C4711s f31661a1;

    /* renamed from: b1 */
    public C4711s f31662b1;

    /* renamed from: c1 */
    public long f31663c1;

    /* renamed from: d1 */
    public boolean f31664d1;

    /* renamed from: e1 */
    public boolean f31665e1;

    /* renamed from: f1 */
    public boolean f31666f1;

    /* renamed from: g1 */
    public int f31667g1;

    /* renamed from: h1 */
    public boolean f31668h1;

    /* renamed from: i1 */
    public long f31669i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7746B(Context context, InterfaceC10758j interfaceC10758j, boolean z8, Handler handler, InterfaceC7760j interfaceC7760j, C7776z c7776z) {
        super(1, interfaceC10758j, z8, 44100.0f);
        C10127h c10127h = Build.VERSION.SDK_INT >= 35 ? new C10127h(9) : null;
        this.f31654T0 = context.getApplicationContext();
        this.f31656V0 = c7776z;
        this.f31657W0 = c10127h;
        this.f31667g1 = -1000;
        this.f31655U0 = new C7541b(handler, interfaceC7760j);
        this.f31669i1 = -9223372036854775807L;
        c7776z.f31871t = new C5179E(16, this);
    }

    @Override // p379r2.AbstractC10766r, p279g2.AbstractC7434f
    /* renamed from: H */
    public final void mo1086H() {
        C7541b c7541b = this.f31655U0;
        this.f31665e1 = true;
        this.f31661a1 = null;
        this.f31669i1 = -9223372036854775807L;
        try {
            this.f31656V0.m13431g();
            try {
                super.mo1086H();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo1086H();
                throw th;
            } finally {
            }
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: I */
    public final void mo2581I(boolean z8, boolean z9) {
        C7436g c7436g = new C7436g();
        this.f45793K0 = c7436g;
        C7541b c7541b = this.f31655U0;
        Handler handler = (Handler) c7541b.f31039m;
        if (handler != null) {
            handler.post(new RunnableC7759i(c7541b, c7436g, 0));
        }
        C7469w0 c7469w0 = this.f30584p;
        c7469w0.getClass();
        boolean z10 = c7469w0.f30768b;
        C7776z c7776z = this.f31656V0;
        if (z10) {
            AbstractC3489c.m6426F(c7776z.f31836Y);
            if (!c7776z.f31845d0) {
                c7776z.f31845d0 = true;
                c7776z.m13431g();
            }
        } else if (c7776z.f31845d0) {
            c7776z.f31845d0 = false;
            c7776z.m13431g();
        }
        C7557r c7557r = this.f30586r;
        c7557r.getClass();
        c7776z.f31870s = c7557r;
        C5612B c5612b = this.f30587s;
        c5612b.getClass();
        c7776z.f31852h.f31762I = c5612b;
    }

    @Override // p379r2.AbstractC10766r, p279g2.AbstractC7434f
    /* renamed from: J */
    public final void mo1087J(long j8, boolean z8) {
        super.mo1087J(j8, z8);
        this.f31656V0.m13431g();
        this.f31663c1 = j8;
        this.f31669i1 = -9223372036854775807L;
        this.f31666f1 = false;
        this.f31664d1 = true;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: J0 */
    public final boolean mo13364J0(C4711s c4711s) {
        C7469w0 c7469w0 = this.f30584p;
        c7469w0.getClass();
        if (c7469w0.f30767a != 0) {
            int m13365O0 = m13365O0(c4711s);
            if ((m13365O0 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
                C7469w0 c7469w02 = this.f30584p;
                c7469w02.getClass();
                if (c7469w02.f30767a == 2 || (m13365O0 & 1024) != 0 || (c4711s.f18543I == 0 && c4711s.f18544J == 0)) {
                    return true;
                }
            }
        }
        return this.f31656V0.m13433i(c4711s) != 0;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: K */
    public final void mo2583K() {
        C10127h c10127h;
        C7753c c7753c;
        C7103O c7103o = this.f31656V0.f31877z;
        if (c7103o != null && c7103o.f28567b) {
            c7103o.f28573h = null;
            int i8 = Build.VERSION.SDK_INT;
            Context context = c7103o.f28566a;
            if (i8 >= 23 && (c7753c = (C7753c) c7103o.f28570e) != null) {
                AbstractC4881d.m8115u(context).unregisterAudioDeviceCallback(c7753c);
            }
            context.unregisterReceiver((C5640w) c7103o.f28571f);
            C7754d c7754d = (C7754d) c7103o.f28572g;
            if (c7754d != null) {
                c7754d.f31707a.unregisterContentObserver(c7754d);
            }
            c7103o.f28567b = false;
        }
        if (Build.VERSION.SDK_INT < 35 || (c10127h = this.f31657W0) == null) {
            return;
        }
        ((HashSet) c10127h.f43374n).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) c10127h.f43376p;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if ((r5.isEmpty() ? null : (p379r2.C10762n) r5.get(0)) != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0109  */
    @Override // p379r2.AbstractC10766r
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo2584K0(C10757i c10757i, C4711s c4711s) {
        int i8;
        String str;
        C4709r c4709r;
        C8354n0 m17332f;
        C10762n c10762n;
        boolean z8;
        if (!AbstractC4668T.m7737l(c4711s.f18564n)) {
            return AbstractC7166j.m12515i(0, 0, 0, 0);
        }
        boolean z9 = true;
        int i9 = c4711s.f18549O;
        boolean z10 = i9 != 0;
        boolean z11 = i9 == 0 || i9 == 2;
        int i10 = 8;
        C7776z c7776z = this.f31656V0;
        if (z11) {
            if (z10) {
                List m17330d = AbstractC10773y.m17330d("audio/raw", false, false);
            }
            i8 = m13365O0(c4711s);
            if (c7776z.m13433i(c4711s) != 0) {
                return AbstractC7166j.m12515i(4, 8, 32, i8);
            }
            str = c4711s.f18564n;
            if (!"audio/raw".equals(str) && c7776z.m13433i(c4711s) == 0) {
                return AbstractC7166j.m12515i(1, 0, 0, 0);
            }
            c4709r = new C4709r();
            c4709r.m7807d("audio/raw");
            c4709r.m7805b(c4711s.f18540F);
            c4709r.m7808e(c4711s.f18541G);
            c4709r.m7806c(2);
            if (c7776z.m13433i(c4709r.m7804a()) != 0) {
                return AbstractC7166j.m12515i(1, 0, 0, 0);
            }
            if (str == null) {
                m17332f = C8354n0.f35980q;
            } else {
                if (c7776z.m13433i(c4711s) != 0) {
                    List m17330d2 = AbstractC10773y.m17330d("audio/raw", false, false);
                    C10762n c10762n2 = m17330d2.isEmpty() ? null : (C10762n) m17330d2.get(0);
                    if (c10762n2 != null) {
                        m17332f = AbstractC8318Q.m13924t(c10762n2);
                    }
                }
                m17332f = AbstractC10773y.m17332f(c10757i, c4711s, false, false);
            }
            if (m17332f.isEmpty()) {
                return AbstractC7166j.m12515i(1, 0, 0, 0);
            }
            if (!z11) {
                return AbstractC7166j.m12515i(2, 0, 0, 0);
            }
            C10762n c10762n3 = (C10762n) m17332f.get(0);
            boolean m17259e = c10762n3.m17259e(c4711s);
            if (!m17259e) {
                for (int i11 = 1; i11 < m17332f.f35982p; i11++) {
                    c10762n = (C10762n) m17332f.get(i11);
                    if (c10762n.m17259e(c4711s)) {
                        z8 = false;
                        break;
                    }
                }
            }
            c10762n = c10762n3;
            z9 = m17259e;
            z8 = true;
            int i12 = z9 ? 4 : 3;
            if (z9 && c10762n.m17260f(c4711s)) {
                i10 = 16;
            }
            return (c10762n.f45760g ? 64 : 0) | i12 | i10 | 32 | (z8 ? 128 : 0) | i8;
        }
        i8 = 0;
        str = c4711s.f18564n;
        if (!"audio/raw".equals(str)) {
        }
        c4709r = new C4709r();
        c4709r.m7807d("audio/raw");
        c4709r.m7805b(c4711s.f18540F);
        c4709r.m7808e(c4711s.f18541G);
        c4709r.m7806c(2);
        if (c7776z.m13433i(c4709r.m7804a()) != 0) {
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: L */
    public final void mo2585L() {
        C7776z c7776z = this.f31656V0;
        this.f31666f1 = false;
        this.f31669i1 = -9223372036854775807L;
        try {
            try {
                this.f45835t0 = false;
                m17278A0();
                m17298y0();
                InterfaceC10129j interfaceC10129j = this.f45808S;
                if (interfaceC10129j != null) {
                    interfaceC10129j.mo16198e(null);
                }
                this.f45808S = null;
            } catch (Throwable th) {
                InterfaceC10129j interfaceC10129j2 = this.f45808S;
                if (interfaceC10129j2 != null) {
                    interfaceC10129j2.mo16198e(null);
                }
                this.f45808S = null;
                throw th;
            }
        } finally {
            if (this.f31665e1) {
                this.f31665e1 = false;
                c7776z.m13444u();
            }
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: M */
    public final void mo2586M() {
        this.f31656V0.m13441r();
        this.f31668h1 = true;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: N */
    public final void mo2587N() {
        m13367Q0();
        this.f31668h1 = false;
        C7776z c7776z = this.f31656V0;
        c7776z.f31835X = false;
        if (c7776z.m13439o()) {
            C7768r c7768r = c7776z.f31852h;
            c7768r.m13386g();
            if (c7768r.f31788z == -9223372036854775807L) {
                C7767q c7767q = c7768r.f31767e;
                c7767q.getClass();
                c7767q.m13379a(0);
            }
            c7768r.f31755B = c7768r.m13381b();
            if (!c7776z.f31833V || C7776z.m13424p(c7776z.f31875x)) {
                c7776z.f31875x.pause();
            }
        }
    }

    /* renamed from: O0 */
    public final int m13365O0(C4711s c4711s) {
        C7755e m13432h = this.f31656V0.m13432h(c4711s);
        if (!m13432h.f31711a) {
            return 0;
        }
        int i8 = m13432h.f31712b ? 1536 : Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        return m13432h.f31713c ? i8 | 2048 : i8;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: P */
    public final long mo1742P() {
        if (this.f30588t == 2) {
            m13367Q0();
        }
        return this.f31663c1;
    }

    /* renamed from: P0 */
    public final int m13366P0(C10762n c10762n, C4711s c4711s) {
        int i8;
        if (!"OMX.google.raw.decoder".equals(c10762n.f45754a) || (i8 = Build.VERSION.SDK_INT) >= 24 || (i8 == 23 && AbstractC5617G.m9274S(this.f31654T0))) {
            return c4711s.f18565o;
        }
        return -1;
    }

    /* renamed from: Q0 */
    public final void m13367Q0() {
        long j8;
        ArrayDeque arrayDeque;
        long j9;
        mo1095f();
        C7776z c7776z = this.f31656V0;
        if (!c7776z.m13439o() || c7776z.f31826O) {
            j8 = Long.MIN_VALUE;
        } else {
            long min = Math.min(c7776z.f31852h.m13380a(), AbstractC5617G.m9289d0(c7776z.f31873v.f31795e, c7776z.m13435k()));
            while (true) {
                arrayDeque = c7776z.f31854i;
                if (arrayDeque.isEmpty() || min < ((C7773w) arrayDeque.getFirst()).f31805c) {
                    break;
                } else {
                    c7776z.f31815D = (C7773w) arrayDeque.remove();
                }
            }
            C7773w c7773w = c7776z.f31815D;
            long j10 = min - c7773w.f31805c;
            long m9260E = AbstractC5617G.m9260E(c7773w.f31803a.f18258a, j10);
            boolean isEmpty = arrayDeque.isEmpty();
            C6062z c6062z = c7776z.f31840b;
            if (isEmpty) {
                C4890m c4890m = (C4890m) c6062z.f24123p;
                if (c4890m.mo8132b()) {
                    if (c4890m.f19567p >= 1024) {
                        long j11 = c4890m.f19566o;
                        c4890m.f19562k.getClass();
                        long j12 = j11 - ((r12.f19540k * r12.f19531b) * 2);
                        int i8 = c4890m.f19560i.f19511a;
                        int i9 = c4890m.f19559h.f19511a;
                        j10 = i8 == i9 ? AbstractC5617G.m9293f0(j10, j12, c4890m.f19567p, RoundingMode.DOWN) : AbstractC5617G.m9293f0(j10, j12 * i8, c4890m.f19567p * i9, RoundingMode.DOWN);
                    } else {
                        j10 = (long) (c4890m.f19555d * j10);
                    }
                }
                C7773w c7773w2 = c7776z.f31815D;
                j9 = c7773w2.f31804b + j10;
                c7773w2.f31806d = j10 - m9260E;
            } else {
                C7773w c7773w3 = c7776z.f31815D;
                j9 = c7773w3.f31804b + m9260E + c7773w3.f31806d;
            }
            long j13 = ((C7748D) c6062z.f24122o).f31683q;
            j8 = AbstractC5617G.m9289d0(c7776z.f31873v.f31795e, j13) + j9;
            long j14 = c7776z.f31857j0;
            if (j13 > j14) {
                long m9289d0 = AbstractC5617G.m9289d0(c7776z.f31873v.f31795e, j13 - j14);
                c7776z.f31857j0 = j13;
                c7776z.f31859k0 += m9289d0;
                if (c7776z.f31861l0 == null) {
                    c7776z.f31861l0 = new Handler(Looper.myLooper());
                }
                c7776z.f31861l0.removeCallbacksAndMessages(null);
                c7776z.f31861l0.postDelayed(new RunnableC1218c(26, c7776z), 100L);
            }
        }
        if (j8 != Long.MIN_VALUE) {
            if (!this.f31664d1) {
                j8 = Math.max(this.f31663c1, j8);
            }
            this.f31663c1 = j8;
            this.f31664d1 = false;
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: S */
    public final C7438h mo2588S(C10762n c10762n, C4711s c4711s, C4711s c4711s2) {
        C7438h m17256b = c10762n.m17256b(c4711s, c4711s2);
        boolean z8 = this.f45808S == null && mo13364J0(c4711s2);
        int i8 = m17256b.f30624e;
        if (z8) {
            i8 |= 32768;
        }
        if (m13366P0(c10762n, c4711s2) > this.f31658X0) {
            i8 |= 64;
        }
        int i9 = i8;
        return new C7438h(c10762n.f45754a, c4711s, c4711s2, i9 != 0 ? 0 : m17256b.f30623d, i9);
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: c0 */
    public final float mo2602c0(float f8, C4711s c4711s, C4711s[] c4711sArr) {
        int i8 = -1;
        for (C4711s c4711s2 : c4711sArr) {
            int i9 = c4711s2.f18541G;
            if (i9 != -1) {
                i8 = Math.max(i8, i9);
            }
        }
        if (i8 == -1) {
            return -1.0f;
        }
        return i8 * f8;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: d0 */
    public final ArrayList mo2604d0(C10757i c10757i, C4711s c4711s, boolean z8) {
        C8354n0 m17332f;
        if (c4711s.f18564n == null) {
            m17332f = C8354n0.f35980q;
        } else {
            if (this.f31656V0.m13433i(c4711s) != 0) {
                List m17330d = AbstractC10773y.m17330d("audio/raw", false, false);
                C10762n c10762n = m17330d.isEmpty() ? null : (C10762n) m17330d.get(0);
                if (c10762n != null) {
                    m17332f = AbstractC8318Q.m13924t(c10762n);
                }
            }
            m17332f = AbstractC10773y.m17332f(c10757i, c4711s, z8, false);
        }
        HashMap hashMap = AbstractC10773y.f45847a;
        ArrayList arrayList = new ArrayList(m17332f);
        Collections.sort(arrayList, new C3273F2(2, new C10768t(1, c4711s)));
        return arrayList;
    }

    @Override // p379r2.AbstractC10766r, p279g2.InterfaceC7461s0
    /* renamed from: e */
    public final boolean mo1094e() {
        return this.f31656V0.m13437m() || super.mo1094e();
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: e0 */
    public final long mo13368e0(long j8, long j9) {
        long j10;
        long m9293f0;
        int bufferSizeInFrames;
        int bufferSizeInFrames2;
        boolean z8 = this.f31669i1 != -9223372036854775807L;
        if (this.f31668h1) {
            C7776z c7776z = this.f31656V0;
            if (!c7776z.m13439o()) {
                m9293f0 = -9223372036854775807L;
            } else if (Build.VERSION.SDK_INT >= 23) {
                AudioTrack audioTrack = c7776z.f31875x;
                C7772v c7772v = c7776z.f31873v;
                if (c7772v.f31793c == 0) {
                    bufferSizeInFrames2 = audioTrack.getBufferSizeInFrames();
                    m9293f0 = AbstractC5617G.m9289d0(c7772v.f31795e, bufferSizeInFrames2);
                } else {
                    bufferSizeInFrames = audioTrack.getBufferSizeInFrames();
                    long j11 = bufferSizeInFrames;
                    int m3801k = AbstractC1730b.m3801k(c7772v.f31797g);
                    AbstractC3489c.m6426F(m3801k != -2147483647);
                    m9293f0 = AbstractC5617G.m9293f0(j11, 1000000L, m3801k, RoundingMode.DOWN);
                }
            } else {
                C7772v c7772v2 = c7776z.f31873v;
                if (c7772v2.f31793c == 0) {
                    j10 = c7772v2.f31795e * c7772v2.f31794d;
                } else {
                    int m3801k2 = AbstractC1730b.m3801k(c7772v2.f31797g);
                    AbstractC3489c.m6426F(m3801k2 != -2147483647);
                    j10 = m3801k2;
                }
                m9293f0 = AbstractC5617G.m9293f0(c7776z.f31873v.f31798h, 1000000L, j10, RoundingMode.DOWN);
            }
            if (z8 && m9293f0 != -9223372036854775807L) {
                float min = Math.min(m9293f0, this.f31669i1 - j8);
                C4673Y c4673y = c7776z.f31816E;
                float f8 = c4673y != null ? c4673y.f18258a : 1.0f;
                this.f30587s.getClass();
                return Math.max(10000L, ((long) ((min / f8) / 2.0f)) - (AbstractC5617G.m9277V(SystemClock.elapsedRealtime()) - j9));
            }
        } else if (z8 || this.f45785G0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: f */
    public final boolean mo1095f() {
        if (!this.f45785G0) {
            return false;
        }
        C7776z c7776z = this.f31656V0;
        if (c7776z.m13439o()) {
            return c7776z.f31832U && !c7776z.m13437m();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d2, code lost:
    
        if ("AXON 7 mini".equals(r5) == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0146  */
    @Override // p379r2.AbstractC10766r
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3540c mo2606f0(C10762n c10762n, C4711s c4711s, MediaCrypto mediaCrypto, float f8) {
        boolean z8;
        String str;
        C4711s[] c4711sArr = this.f30590v;
        c4711sArr.getClass();
        int m13366P0 = m13366P0(c10762n, c4711s);
        if (c4711sArr.length != 1) {
            for (C4711s c4711s2 : c4711sArr) {
                if (c10762n.m17256b(c4711s, c4711s2).f30623d != 0) {
                    m13366P0 = Math.max(m13366P0, m13366P0(c10762n, c4711s2));
                }
            }
        }
        this.f31658X0 = m13366P0;
        int i8 = Build.VERSION.SDK_INT;
        String str2 = c10762n.f45754a;
        if (i8 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z8 = true;
                this.f31659Y0 = z8;
                this.f31660Z0 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                int i9 = this.f31658X0;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", c10762n.f45756c);
                mediaFormat.setInteger("channel-count", c4711s.f18540F);
                int i10 = c4711s.f18541G;
                mediaFormat.setInteger("sample-rate", i10);
                AbstractC5619b.m9327G(mediaFormat, c4711s.f18567q);
                AbstractC5619b.m9323C(mediaFormat, "max-input-size", i9);
                if (i8 >= 23) {
                    mediaFormat.setInteger("priority", 0);
                    if (f8 != -1.0f) {
                        if (i8 == 23) {
                            String str4 = Build.MODEL;
                            if (!"ZTE B2017G".equals(str4)) {
                            }
                        }
                        mediaFormat.setFloat("operating-rate", f8);
                    }
                }
                str = c4711s.f18564n;
                if ("audio/ac4".equals(str)) {
                    Pair m9368c = AbstractC5623f.m9368c(c4711s);
                    if (m9368c != null) {
                        AbstractC5619b.m9323C(mediaFormat, "profile", ((Integer) m9368c.first).intValue());
                        AbstractC5619b.m9323C(mediaFormat, "level", ((Integer) m9368c.second).intValue());
                    }
                    if (i8 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                if (i8 >= 24) {
                    C4709r c4709r = new C4709r();
                    c4709r.m7807d("audio/raw");
                    c4709r.m7805b(c4711s.f18540F);
                    c4709r.m7808e(i10);
                    c4709r.m7806c(4);
                    if (this.f31656V0.m13433i(c4709r.m7804a()) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i8 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i8 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.f31667g1));
                }
                this.f31662b1 = ("audio/raw".equals(c10762n.f45755b) || "audio/raw".equals(str)) ? null : c4711s;
                return new C3540c(c10762n, mediaFormat, c4711s, (Object) null, mediaCrypto, this.f31657W0);
            }
        }
        z8 = false;
        this.f31659Y0 = z8;
        this.f31660Z0 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        int i92 = this.f31658X0;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", c10762n.f45756c);
        mediaFormat2.setInteger("channel-count", c4711s.f18540F);
        int i102 = c4711s.f18541G;
        mediaFormat2.setInteger("sample-rate", i102);
        AbstractC5619b.m9327G(mediaFormat2, c4711s.f18567q);
        AbstractC5619b.m9323C(mediaFormat2, "max-input-size", i92);
        if (i8 >= 23) {
        }
        str = c4711s.f18564n;
        if ("audio/ac4".equals(str)) {
        }
        if (i8 >= 24) {
        }
        if (i8 >= 32) {
        }
        if (i8 >= 35) {
        }
        this.f31662b1 = ("audio/raw".equals(c10762n.f45755b) || "audio/raw".equals(str)) ? null : c4711s;
        return new C3540c(c10762n, mediaFormat2, c4711s, (Object) null, mediaCrypto, this.f31657W0);
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: g */
    public final void mo1756g(C4673Y c4673y) {
        C7776z c7776z = this.f31656V0;
        c7776z.getClass();
        c7776z.f31816E = new C4673Y(AbstractC5617G.m9296h(c4673y.f18258a, 0.1f, 8.0f), AbstractC5617G.m9296h(c4673y.f18259b, 0.1f, 8.0f));
        if (c7776z.m13447x()) {
            c7776z.m13445v();
            return;
        }
        C7773w c7773w = new C7773w(c4673y, -9223372036854775807L, -9223372036854775807L);
        if (c7776z.m13439o()) {
            c7776z.f31814C = c7773w;
        } else {
            c7776z.f31815D = c7773w;
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: g0 */
    public final void mo2607g0(C6939f c6939f) {
        C4711s c4711s;
        C7772v c7772v;
        if (Build.VERSION.SDK_INT < 29 || (c4711s = c6939f.f27784o) == null || !Objects.equals(c4711s.f18564n, "audio/opus") || !this.f45835t0) {
            return;
        }
        ByteBuffer byteBuffer = c6939f.f27789t;
        byteBuffer.getClass();
        C4711s c4711s2 = c6939f.f27784o;
        c4711s2.getClass();
        if (byteBuffer.remaining() == 8) {
            int i8 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            C7776z c7776z = this.f31656V0;
            AudioTrack audioTrack = c7776z.f31875x;
            if (audioTrack == null || !C7776z.m13424p(audioTrack) || (c7772v = c7776z.f31873v) == null || !c7772v.f31801k) {
                return;
            }
            c7776z.f31875x.setOffloadDelayPadding(c4711s2.f18543I, i8);
        }
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: k */
    public final C4673Y mo1758k() {
        return this.f31656V0.f31816E;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: m0 */
    public final void mo2609m0(Exception exc) {
        AbstractC5622e.m9358e("MediaCodecAudioRenderer", "Audio codec error", exc);
        C7541b c7541b = this.f31655U0;
        Handler handler = (Handler) c7541b.f31039m;
        if (handler != null) {
            handler.post(new RunnableC7756f(c7541b, exc, 0));
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: n0 */
    public final void mo2610n0(long j8, long j9, String str) {
        C7541b c7541b = this.f31655U0;
        Handler handler = (Handler) c7541b.f31039m;
        if (handler != null) {
            handler.post(new RunnableC1207N(c7541b, str, j8, j9, 1));
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: o0 */
    public final void mo2611o0(String str) {
        C7541b c7541b = this.f31655U0;
        Handler handler = (Handler) c7541b.f31039m;
        if (handler != null) {
            handler.post(new RunnableC7125f0(c7541b, 9, str));
        }
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: p */
    public final boolean mo1761p() {
        boolean z8 = this.f31666f1;
        this.f31666f1 = false;
        return z8;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: p0 */
    public final C7438h mo2612p0(C11272S c11272s) {
        C4711s c4711s = (C4711s) c11272s.f47927o;
        c4711s.getClass();
        this.f31661a1 = c4711s;
        C7438h mo2612p0 = super.mo2612p0(c11272s);
        C7541b c7541b = this.f31655U0;
        Handler handler = (Handler) c7541b.f31039m;
        if (handler != null) {
            handler.post(new RunnableC1237v(c7541b, c4711s, mo2612p0, 12));
        }
        return mo2612p0;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: q0 */
    public final void mo2613q0(C4711s c4711s, MediaFormat mediaFormat) {
        int i8;
        C4711s c4711s2 = this.f31662b1;
        boolean z8 = true;
        int[] iArr = null;
        if (c4711s2 != null) {
            c4711s = c4711s2;
        } else if (this.f45814Y != null) {
            mediaFormat.getClass();
            int m9262G = "audio/raw".equals(c4711s.f18564n) ? c4711s.f18542H : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? AbstractC5617G.m9262G(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            C4709r c4709r = new C4709r();
            c4709r.f18480m = AbstractC4668T.m7742q("audio/raw");
            c4709r.f18460G = m9262G;
            c4709r.f18461H = c4711s.f18543I;
            c4709r.f18462I = c4711s.f18544J;
            c4709r.f18478k = c4711s.f18562l;
            c4709r.f18468a = c4711s.f18551a;
            c4709r.f18469b = c4711s.f18552b;
            c4709r.f18470c = AbstractC8318Q.m13922p(c4711s.f18553c);
            c4709r.f18471d = c4711s.f18554d;
            c4709r.f18472e = c4711s.f18555e;
            c4709r.f18473f = c4711s.f18556f;
            c4709r.f18458E = mediaFormat.getInteger("channel-count");
            c4709r.f18459F = mediaFormat.getInteger("sample-rate");
            C4711s c4711s3 = new C4711s(c4709r);
            boolean z9 = this.f31659Y0;
            int i9 = c4711s3.f18540F;
            if (z9 && i9 == 6 && (i8 = c4711s.f18540F) < 6) {
                iArr = new int[i8];
                for (int i10 = 0; i10 < i8; i10++) {
                    iArr[i10] = i10;
                }
            } else if (this.f31660Z0) {
                if (i9 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i9 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i9 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i9 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i9 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            c4711s = c4711s3;
        }
        try {
            int i11 = Build.VERSION.SDK_INT;
            C7776z c7776z = this.f31656V0;
            if (i11 >= 29) {
                if (this.f45835t0) {
                    C7469w0 c7469w0 = this.f30584p;
                    c7469w0.getClass();
                    if (c7469w0.f30767a != 0) {
                        C7469w0 c7469w02 = this.f30584p;
                        c7469w02.getClass();
                        int i12 = c7469w02.f30767a;
                        c7776z.getClass();
                        if (i11 < 29) {
                            z8 = false;
                        }
                        AbstractC3489c.m6426F(z8);
                        c7776z.f31858k = i12;
                    }
                }
                c7776z.getClass();
                if (i11 < 29) {
                    z8 = false;
                }
                AbstractC3489c.m6426F(z8);
                c7776z.f31858k = 0;
            }
            c7776z.m13428d(c4711s, iArr);
        } catch (C7762l e3) {
            throw m12929G(e3, e3.f31732m, false, 5001);
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: r0 */
    public final void mo13369r0() {
        this.f31656V0.getClass();
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7455p0
    /* renamed from: s */
    public final void mo2614s(int i8, Object obj) {
        C5179E c5179e;
        C10127h c10127h;
        C7776z c7776z = this.f31656V0;
        if (i8 == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            if (c7776z.f31828Q != floatValue) {
                c7776z.f31828Q = floatValue;
                if (c7776z.m13439o()) {
                    c7776z.f31875x.setVolume(c7776z.f31828Q);
                    return;
                }
                return;
            }
            return;
        }
        if (i8 == 3) {
            C4681d c4681d = (C4681d) obj;
            c4681d.getClass();
            if (c7776z.f31813B.equals(c4681d)) {
                return;
            }
            c7776z.f31813B = c4681d;
            if (c7776z.f31845d0) {
                return;
            }
            C7103O c7103o = c7776z.f31877z;
            if (c7103o != null) {
                c7103o.f28575j = c4681d;
                c7103o.m12439a(C7752b.m13376b(c7103o.f28566a, c4681d, (C5179E) c7103o.f28574i));
            }
            c7776z.m13431g();
            return;
        }
        if (i8 == 6) {
            C4683e c4683e = (C4683e) obj;
            c4683e.getClass();
            if (c7776z.f31841b0.equals(c4683e)) {
                return;
            }
            if (c7776z.f31875x != null) {
                c7776z.f31841b0.getClass();
            }
            c7776z.f31841b0 = c4683e;
            return;
        }
        if (i8 == 12) {
            if (Build.VERSION.SDK_INT >= 23) {
                AudioDeviceInfo m3337e = AbstractC1558M.m3337e(obj);
                if (m3337e == null) {
                    c5179e = null;
                } else {
                    c7776z.getClass();
                    c5179e = new C5179E(14, m3337e);
                }
                c7776z.f31843c0 = c5179e;
                C7103O c7103o2 = c7776z.f31877z;
                if (c7103o2 != null) {
                    c7103o2.m12441c(m3337e);
                }
                AudioTrack audioTrack = c7776z.f31875x;
                if (audioTrack != null) {
                    C5179E c5179e2 = c7776z.f31843c0;
                    audioTrack.setPreferredDevice(c5179e2 != null ? (AudioDeviceInfo) c5179e2.f20878n : null);
                    return;
                }
                return;
            }
            return;
        }
        if (i8 == 16) {
            obj.getClass();
            this.f31667g1 = ((Integer) obj).intValue();
            InterfaceC10759k interfaceC10759k = this.f45814Y;
            if (interfaceC10759k != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f31667g1));
                interfaceC10759k.mo7303d(bundle);
                return;
            }
            return;
        }
        if (i8 == 9) {
            obj.getClass();
            c7776z.f31817F = ((Boolean) obj).booleanValue();
            C7773w c7773w = new C7773w(c7776z.m13447x() ? C4673Y.f18255d : c7776z.f31816E, -9223372036854775807L, -9223372036854775807L);
            if (c7776z.m13439o()) {
                c7776z.f31814C = c7773w;
                return;
            } else {
                c7776z.f31815D = c7773w;
                return;
            }
        }
        if (i8 != 10) {
            if (i8 == 11) {
                C7405G c7405g = (C7405G) obj;
                c7405g.getClass();
                this.f45809T = c7405g;
                return;
            }
            return;
        }
        obj.getClass();
        int intValue = ((Integer) obj).intValue();
        if (c7776z.f31839a0) {
            if (c7776z.f31837Z == intValue) {
                c7776z.f31839a0 = false;
            }
            if (Build.VERSION.SDK_INT >= 35 || (c10127h = this.f31657W0) == null) {
            }
            c10127h.m16225F(intValue);
            return;
        }
        if (c7776z.f31837Z != intValue) {
            c7776z.f31837Z = intValue;
            c7776z.f31836Y = intValue != 0;
            c7776z.m13431g();
        }
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: t0 */
    public final void mo2616t0() {
        this.f31656V0.f31825N = true;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: w0 */
    public final boolean mo2619w0(long j8, long j9, InterfaceC10759k interfaceC10759k, ByteBuffer byteBuffer, int i8, int i9, int i10, long j10, boolean z8, boolean z9, C4711s c4711s) {
        int i11;
        int i12;
        byteBuffer.getClass();
        this.f31669i1 = -9223372036854775807L;
        if (this.f31662b1 != null && (i9 & 2) != 0) {
            interfaceC10759k.getClass();
            interfaceC10759k.mo7306g(i8);
            return true;
        }
        C7776z c7776z = this.f31656V0;
        if (z8) {
            if (interfaceC10759k != null) {
                interfaceC10759k.mo7306g(i8);
            }
            this.f45793K0.f30612f += i10;
            c7776z.f31825N = true;
            return true;
        }
        try {
            if (!c7776z.m13436l(byteBuffer, j10, i10)) {
                this.f31669i1 = j10;
                return false;
            }
            if (interfaceC10759k != null) {
                interfaceC10759k.mo7306g(i8);
            }
            this.f45793K0.f30611e += i10;
            return true;
        } catch (C7763m e3) {
            C4711s c4711s2 = this.f31661a1;
            if (this.f45835t0) {
                C7469w0 c7469w0 = this.f30584p;
                c7469w0.getClass();
                if (c7469w0.f30767a != 0) {
                    i12 = 5004;
                    throw m12929G(e3, c4711s2, e3.f31734n, i12);
                }
            }
            i12 = 5001;
            throw m12929G(e3, c4711s2, e3.f31734n, i12);
        } catch (C7765o e8) {
            if (this.f45835t0) {
                C7469w0 c7469w02 = this.f30584p;
                c7469w02.getClass();
                if (c7469w02.f30767a != 0) {
                    i11 = 5003;
                    throw m12929G(e8, c4711s, e8.f31736n, i11);
                }
            }
            i11 = 5002;
            throw m12929G(e8, c4711s, e8.f31736n, i11);
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: z0 */
    public final void mo2620z0() {
        try {
            C7776z c7776z = this.f31656V0;
            if (!c7776z.f31832U && c7776z.m13439o() && c7776z.m13430f()) {
                c7776z.m13442s();
                c7776z.f31832U = true;
            }
            long j8 = this.f45781E0;
            if (j8 != -9223372036854775807L) {
                this.f31669i1 = j8;
            }
        } catch (C7765o e3) {
            throw m12929G(e3, e3.f31737o, e3.f31736n, this.f45835t0 ? 5003 : 5002);
        }
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: B */
    public final InterfaceC7416S mo5911B() {
        return this;
    }
}
