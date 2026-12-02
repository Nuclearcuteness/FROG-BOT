package p379r2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.chromium.net.C10375b;
import p003A2.C0039H;
import p003A2.InterfaceC0088p0;
import p064H2.C1426f;
import p072I2.AbstractC1730b;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4687g;
import p172U1.C4709r;
import p172U1.C4711s;
import p181V1.InterfaceC4885h;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p244c1.AbstractC6456k;
import p262e2.C6935b;
import p262e2.C6938e;
import p262e2.C6939f;
import p262e2.InterfaceC6934a;
import p279g2.AbstractC7434f;
import p279g2.C7405G;
import p279g2.C7436g;
import p279g2.C7438h;
import p279g2.C7452o;
import p279g2.C7469w0;
import p288h2.C7557r;
import p297i2.C7747C;
import p304j$.util.Objects;
import p335m2.C10128i;
import p335m2.C10141v;
import p335m2.InterfaceC10129j;
import p403u3.C11272S;

/* renamed from: r2.r */
/* loaded from: classes3.dex */
public abstract class AbstractC10766r extends AbstractC7434f {

    /* renamed from: S0 */
    public static final byte[] f45775S0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A0 */
    public boolean f45776A0;

    /* renamed from: B0 */
    public boolean f45777B0;

    /* renamed from: C0 */
    public boolean f45778C0;

    /* renamed from: D0 */
    public long f45779D0;

    /* renamed from: E */
    public final InterfaceC10758j f45780E;

    /* renamed from: E0 */
    public long f45781E0;

    /* renamed from: F */
    public final C10757i f45782F;

    /* renamed from: F0 */
    public boolean f45783F0;

    /* renamed from: G */
    public final boolean f45784G;

    /* renamed from: G0 */
    public boolean f45785G0;

    /* renamed from: H */
    public final float f45786H;

    /* renamed from: H0 */
    public boolean f45787H0;

    /* renamed from: I */
    public final C6939f f45788I;

    /* renamed from: I0 */
    public boolean f45789I0;

    /* renamed from: J */
    public final C6939f f45790J;

    /* renamed from: J0 */
    public C7452o f45791J0;

    /* renamed from: K */
    public final C6939f f45792K;

    /* renamed from: K0 */
    public C7436g f45793K0;

    /* renamed from: L */
    public final C10755g f45794L;

    /* renamed from: L0 */
    public C10765q f45795L0;

    /* renamed from: M */
    public final MediaCodec.BufferInfo f45796M;

    /* renamed from: M0 */
    public long f45797M0;

    /* renamed from: N */
    public final ArrayDeque f45798N;

    /* renamed from: N0 */
    public boolean f45799N0;

    /* renamed from: O */
    public final C7747C f45800O;

    /* renamed from: O0 */
    public boolean f45801O0;

    /* renamed from: P */
    public C4711s f45802P;

    /* renamed from: P0 */
    public boolean f45803P0;

    /* renamed from: Q */
    public C4711s f45804Q;

    /* renamed from: Q0 */
    public long f45805Q0;

    /* renamed from: R */
    public InterfaceC10129j f45806R;

    /* renamed from: R0 */
    public long f45807R0;

    /* renamed from: S */
    public InterfaceC10129j f45808S;

    /* renamed from: T */
    public C7405G f45809T;

    /* renamed from: U */
    public MediaCrypto f45810U;

    /* renamed from: V */
    public final long f45811V;

    /* renamed from: W */
    public float f45812W;

    /* renamed from: X */
    public float f45813X;

    /* renamed from: Y */
    public InterfaceC10759k f45814Y;

    /* renamed from: Z */
    public C4711s f45815Z;

    /* renamed from: a0 */
    public MediaFormat f45816a0;

    /* renamed from: b0 */
    public boolean f45817b0;

    /* renamed from: c0 */
    public float f45818c0;

    /* renamed from: d0 */
    public ArrayDeque f45819d0;

    /* renamed from: e0 */
    public C10764p f45820e0;

    /* renamed from: f0 */
    public C10762n f45821f0;

    /* renamed from: g0 */
    public int f45822g0;

    /* renamed from: h0 */
    public boolean f45823h0;

    /* renamed from: i0 */
    public boolean f45824i0;

    /* renamed from: j0 */
    public boolean f45825j0;

    /* renamed from: k0 */
    public boolean f45826k0;

    /* renamed from: l0 */
    public boolean f45827l0;

    /* renamed from: m0 */
    public long f45828m0;

    /* renamed from: n0 */
    public long f45829n0;

    /* renamed from: o0 */
    public int f45830o0;

    /* renamed from: p0 */
    public int f45831p0;

    /* renamed from: q0 */
    public ByteBuffer f45832q0;

    /* renamed from: r0 */
    public boolean f45833r0;

    /* renamed from: s0 */
    public boolean f45834s0;

    /* renamed from: t0 */
    public boolean f45835t0;

    /* renamed from: u0 */
    public boolean f45836u0;

    /* renamed from: v0 */
    public boolean f45837v0;

    /* renamed from: w0 */
    public boolean f45838w0;

    /* renamed from: x0 */
    public int f45839x0;

    /* renamed from: y0 */
    public int f45840y0;

    /* renamed from: z0 */
    public int f45841z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10766r(int i8, InterfaceC10758j interfaceC10758j, boolean z8, float f8) {
        super(i8);
        C10757i c10757i = C10757i.f45752b;
        this.f45780E = interfaceC10758j;
        this.f45782F = c10757i;
        this.f45784G = z8;
        this.f45786H = f8;
        this.f45788I = new C6939f(0);
        this.f45790J = new C6939f(0);
        this.f45792K = new C6939f(2);
        C10755g c10755g = new C10755g(2);
        c10755g.f45749x = 32;
        this.f45794L = c10755g;
        this.f45796M = new MediaCodec.BufferInfo();
        this.f45812W = 1.0f;
        this.f45813X = 1.0f;
        this.f45811V = -9223372036854775807L;
        this.f45798N = new ArrayDeque();
        this.f45795L0 = C10765q.f45770e;
        c10755g.m12236h(0);
        c10755g.f27786q.order(ByteOrder.nativeOrder());
        C7747C c7747c = new C7747C();
        c7747c.f31672a = InterfaceC4885h.f19516a;
        c7747c.f31674c = 0;
        c7747c.f31673b = 2;
        this.f45800O = c7747c;
        this.f45818c0 = -1.0f;
        this.f45822g0 = 0;
        this.f45839x0 = 0;
        this.f45830o0 = -1;
        this.f45831p0 = -1;
        this.f45829n0 = -9223372036854775807L;
        this.f45779D0 = -9223372036854775807L;
        this.f45781E0 = -9223372036854775807L;
        this.f45797M0 = -9223372036854775807L;
        this.f45828m0 = -9223372036854775807L;
        this.f45840y0 = 0;
        this.f45841z0 = 0;
        this.f45793K0 = new C7436g();
        this.f45805Q0 = -9223372036854775807L;
        this.f45807R0 = -9223372036854775807L;
    }

    /* renamed from: A0 */
    public final void m17278A0() {
        this.f45779D0 = -9223372036854775807L;
        this.f45781E0 = -9223372036854775807L;
        this.f45797M0 = -9223372036854775807L;
        this.f45837v0 = false;
        this.f45794L.mo12234f();
        this.f45792K.mo12234f();
        this.f45836u0 = false;
        C7747C c7747c = this.f45800O;
        c7747c.getClass();
        c7747c.f31672a = InterfaceC4885h.f19516a;
        c7747c.f31674c = 0;
        c7747c.f31673b = 2;
    }

    /* renamed from: B0 */
    public void mo2576B0() {
        this.f45830o0 = -1;
        this.f45790J.f27786q = null;
        this.f45831p0 = -1;
        this.f45832q0 = null;
        this.f45779D0 = -9223372036854775807L;
        this.f45781E0 = -9223372036854775807L;
        this.f45797M0 = -9223372036854775807L;
        this.f45829n0 = -9223372036854775807L;
        this.f45777B0 = false;
        this.f45828m0 = -9223372036854775807L;
        this.f45776A0 = false;
        this.f45825j0 = false;
        this.f45826k0 = false;
        this.f45833r0 = false;
        this.f45834s0 = false;
        this.f45840y0 = 0;
        this.f45841z0 = 0;
        this.f45839x0 = this.f45838w0 ? 1 : 0;
        this.f45803P0 = false;
        this.f45805Q0 = -9223372036854775807L;
        this.f45807R0 = -9223372036854775807L;
    }

    /* renamed from: C0 */
    public final void m17279C0() {
        mo2576B0();
        this.f45791J0 = null;
        this.f45819d0 = null;
        this.f45821f0 = null;
        this.f45815Z = null;
        this.f45816a0 = null;
        this.f45817b0 = false;
        this.f45778C0 = false;
        this.f45818c0 = -1.0f;
        this.f45822g0 = 0;
        this.f45823h0 = false;
        this.f45824i0 = false;
        this.f45827l0 = false;
        this.f45838w0 = false;
        this.f45839x0 = 0;
    }

    /* renamed from: D0 */
    public final void m17280D0(InterfaceC10129j interfaceC10129j) {
        InterfaceC10129j interfaceC10129j2 = this.f45806R;
        if (interfaceC10129j2 != interfaceC10129j) {
            if (interfaceC10129j != null) {
                interfaceC10129j.mo16194a(null);
            }
            if (interfaceC10129j2 != null) {
                interfaceC10129j2.mo16198e(null);
            }
        }
        this.f45806R = interfaceC10129j;
    }

    /* renamed from: E0 */
    public final void m17281E0(C10765q c10765q) {
        this.f45795L0 = c10765q;
        if (c10765q.f45773c != -9223372036854775807L) {
            this.f45799N0 = true;
            mo13369r0();
        }
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: F */
    public void mo2577F(float f8, float f9) {
        this.f45812W = f8;
        this.f45813X = f9;
        m17282L0(this.f45815Z);
    }

    /* renamed from: F0 */
    public boolean mo2578F0(C6939f c6939f) {
        return false;
    }

    /* renamed from: G0 */
    public boolean mo2579G0() {
        return true;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: H */
    public void mo1086H() {
        this.f45802P = null;
        m17281E0(C10765q.f45770e);
        this.f45798N.clear();
        if (!this.f45835t0) {
            m17290Y();
        } else {
            this.f45835t0 = false;
            m17278A0();
        }
    }

    /* renamed from: H0 */
    public boolean mo2580H0(C10762n c10762n) {
        return true;
    }

    /* renamed from: I0 */
    public boolean mo2582I0() {
        int i8 = this.f45841z0;
        if (i8 == 3 || ((this.f45823h0 && !this.f45778C0) || (this.f45824i0 && this.f45777B0))) {
            return true;
        }
        if (i8 == 2) {
            int i9 = Build.VERSION.SDK_INT;
            AbstractC3489c.m6426F(i9 >= 23);
            if (i9 >= 23) {
                try {
                    m17283M0();
                    return false;
                } catch (C7452o e3) {
                    AbstractC5622e.m9365l("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e3);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: J */
    public void mo1087J(long j8, boolean z8) {
        this.f45783F0 = false;
        this.f45785G0 = false;
        this.f45789I0 = false;
        if (this.f45835t0) {
            m17278A0();
        } else if (m17290Y()) {
            m17294j0();
        }
        if (this.f45795L0.f45774d.m3130w() > 0) {
            this.f45787H0 = true;
        }
        this.f45795L0.f45774d.m3114f();
        this.f45798N.clear();
    }

    /* renamed from: J0 */
    public boolean mo13364J0(C4711s c4711s) {
        return false;
    }

    /* renamed from: K0 */
    public abstract int mo2584K0(C10757i c10757i, C4711s c4711s);

    /* renamed from: L0 */
    public final boolean m17282L0(C4711s c4711s) {
        if (Build.VERSION.SDK_INT >= 23 && this.f45814Y != null && this.f45841z0 != 3 && this.f30588t != 0) {
            float f8 = this.f45813X;
            c4711s.getClass();
            C4711s[] c4711sArr = this.f30590v;
            c4711sArr.getClass();
            float mo2602c0 = mo2602c0(f8, c4711s, c4711sArr);
            float f9 = this.f45818c0;
            if (f9 != mo2602c0) {
                if (mo2602c0 == -1.0f) {
                    if (this.f45776A0) {
                        this.f45840y0 = 1;
                        this.f45841z0 = 3;
                        return false;
                    }
                    m17298y0();
                    m17294j0();
                    return false;
                }
                if (f9 != -1.0f || mo2602c0 > this.f45786H) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", mo2602c0);
                    InterfaceC10759k interfaceC10759k = this.f45814Y;
                    interfaceC10759k.getClass();
                    interfaceC10759k.mo7303d(bundle);
                    this.f45818c0 = mo2602c0;
                }
            }
        }
        return true;
    }

    /* renamed from: M0 */
    public final void m17283M0() {
        InterfaceC10129j interfaceC10129j = this.f45808S;
        interfaceC10129j.getClass();
        InterfaceC6934a mo16201h = interfaceC10129j.mo16201h();
        if (mo16201h instanceof C10141v) {
            try {
                MediaCrypto mediaCrypto = this.f45810U;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((C10141v) mo16201h).f43395b);
            } catch (MediaCryptoException e3) {
                throw m12929G(e3, this.f45802P, false, 6006);
            }
        }
        m17280D0(this.f45808S);
        this.f45840y0 = 0;
        this.f45841z0 = 0;
    }

    /* renamed from: N0 */
    public final void m17284N0(long j8) {
        C4711s c4711s = (C4711s) this.f45795L0.f45774d.m3125r(j8);
        if (c4711s == null && this.f45799N0 && this.f45816a0 != null) {
            c4711s = (C4711s) this.f45795L0.f45774d.m3124q();
        }
        if (c4711s != null) {
            this.f45804Q = c4711s;
        } else if (!this.f45817b0 || this.f45804Q == null) {
            return;
        }
        C4711s c4711s2 = this.f45804Q;
        c4711s2.getClass();
        mo2613q0(c4711s2, this.f45816a0);
        this.f45817b0 = false;
        this.f45799N0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // p279g2.AbstractC7434f
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1088O(C4711s[] c4711sArr, long j8, long j9, C0039H c0039h) {
        if (this.f45795L0.f45773c == -9223372036854775807L) {
            m17281E0(new C10765q(-9223372036854775807L, j8, j9));
            if (this.f45801O0) {
                mo2616t0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.f45798N;
        if (arrayDeque.isEmpty()) {
            long j10 = this.f45779D0;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f45797M0;
                if (j11 != -9223372036854775807L) {
                }
            }
            m17281E0(new C10765q(-9223372036854775807L, j8, j9));
            if (this.f45795L0.f45773c != -9223372036854775807L) {
                mo2616t0();
                return;
            }
            return;
        }
        arrayDeque.add(new C10765q(this.f45779D0, j8, j9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* renamed from: R */
    public final boolean m17285R(long j8, long j9) {
        C10755g c10755g;
        int i8;
        int i9;
        int i10;
        AbstractC3489c.m6426F(!this.f45785G0);
        C10755g c10755g2 = this.f45794L;
        if (c10755g2.m17252k()) {
            ByteBuffer byteBuffer = c10755g2.f27786q;
            int i11 = this.f45831p0;
            int i12 = c10755g2.f45748w;
            long j10 = c10755g2.f27788s;
            boolean m17293i0 = m17293i0(this.f30592x, c10755g2.f45747v);
            boolean m9532d = c10755g2.m9532d(4);
            C4711s c4711s = this.f45804Q;
            c4711s.getClass();
            c10755g = c10755g2;
            if (mo2619w0(j8, j9, null, byteBuffer, i11, 0, i12, j10, m17293i0, m9532d, c4711s)) {
                mo2615s0(c10755g.f45747v);
                c10755g.mo12234f();
            }
        }
        c10755g = c10755g2;
        if (this.f45783F0) {
            this.f45785G0 = true;
            return false;
        }
        ?? r22 = 0;
        boolean z8 = this.f45836u0;
        C6939f c6939f = this.f45792K;
        if (z8) {
            AbstractC3489c.m6426F(c10755g.m17251j(c6939f));
            this.f45836u0 = false;
        }
        if (this.f45837v0) {
            if (c10755g.m17252k()) {
                return true;
            }
            this.f45835t0 = false;
            m17278A0();
            this.f45837v0 = false;
            m17294j0();
            if (!this.f45835t0) {
                return false;
            }
        }
        AbstractC3489c.m6426F(!this.f45783F0);
        C11272S c11272s = this.f30583o;
        c11272s.m18497B();
        c6939f.mo12234f();
        while (true) {
            c6939f.mo12234f();
            int m12930Q = m12930Q(c11272s, c6939f, r22);
            if (m12930Q == -5) {
                mo2612p0(c11272s);
                break;
            }
            if (m12930Q != -4) {
                if (m12930Q != -3) {
                    throw new IllegalStateException();
                }
                if (mo5920n()) {
                    this.f45781E0 = this.f45779D0;
                }
            } else {
                if (c6939f.m9532d(4)) {
                    this.f45783F0 = true;
                    this.f45781E0 = this.f45779D0;
                    break;
                }
                this.f45779D0 = Math.max(this.f45779D0, c6939f.f27788s);
                if (mo5920n() || this.f45790J.m9532d(536870912)) {
                    this.f45781E0 = this.f45779D0;
                }
                byte[] bArr = null;
                if (this.f45787H0) {
                    C4711s c4711s2 = this.f45802P;
                    c4711s2.getClass();
                    this.f45804Q = c4711s2;
                    if (Objects.equals(c4711s2.f18564n, "audio/opus") && !this.f45804Q.f18567q.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.f45804Q.f18567q.get(r22);
                        int i13 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        C4709r m7810a = this.f45804Q.m7810a();
                        m7810a.f18461H = i13;
                        this.f45804Q = new C4711s(m7810a);
                    }
                    mo2613q0(this.f45804Q, null);
                    this.f45787H0 = r22;
                }
                c6939f.m12237i();
                C4711s c4711s3 = this.f45804Q;
                if (c4711s3 != null && Objects.equals(c4711s3.f18564n, "audio/opus")) {
                    if (c6939f.m9532d(268435456)) {
                        c6939f.f27784o = this.f45804Q;
                        mo2607g0(c6939f);
                    }
                    if (this.f30592x - c6939f.f27788s <= 80000) {
                        List list = this.f45804Q.f18567q;
                        C7747C c7747c = this.f45800O;
                        c7747c.getClass();
                        c6939f.f27786q.getClass();
                        if (c6939f.f27786q.limit() - c6939f.f27786q.position() != 0) {
                            if (c7747c.f31673b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r22);
                            }
                            ByteBuffer byteBuffer2 = c6939f.f27786q;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i14 = limit - position;
                            int i15 = (i14 + 255) / 255;
                            int i16 = i15 + 27 + i14;
                            if (c7747c.f31673b == 2) {
                                i8 = bArr != null ? bArr.length + 28 : 47;
                                i16 = i8 + 44 + i16;
                            } else {
                                i8 = 0;
                            }
                            if (c7747c.f31672a.capacity() < i16) {
                                c7747c.f31672a = ByteBuffer.allocate(i16).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                c7747c.f31672a.clear();
                            }
                            ByteBuffer byteBuffer3 = c7747c.f31672a;
                            if (c7747c.f31673b == 2) {
                                if (bArr != null) {
                                    C7747C.m13370a(byteBuffer3, 0L, 0, 1, true);
                                    i10 = limit;
                                    byteBuffer3.put(AbstractC6456k.m11127j(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i9 = i8;
                                    byteBuffer3.putInt(22, AbstractC5617G.m9306m(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i9 = i8;
                                    i10 = limit;
                                    byteBuffer3.put(C7747C.f31670d);
                                }
                                byteBuffer3.put(C7747C.f31671e);
                            } else {
                                i9 = i8;
                                i10 = limit;
                            }
                            int m3803m = c7747c.f31674c + ((int) ((AbstractC1730b.m3803m(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            c7747c.f31674c = m3803m;
                            C7747C.m13370a(byteBuffer3, m3803m, c7747c.f31673b, i15, false);
                            for (int i17 = 0; i17 < i15; i17++) {
                                if (i14 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i14 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i14);
                                    i14 = 0;
                                }
                            }
                            int i18 = i10;
                            while (position < i18) {
                                byteBuffer3.put(byteBuffer2.get(position));
                                position++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (c7747c.f31673b == 2) {
                                byteBuffer3.putInt(i9 + 66, AbstractC5617G.m9306m(byteBuffer3.arrayOffset() + i9 + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, AbstractC5617G.m9306m(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            c7747c.f31673b++;
                            c7747c.f31672a = byteBuffer3;
                            c6939f.mo12234f();
                            c6939f.m12236h(c7747c.f31672a.remaining());
                            c6939f.f27786q.put(c7747c.f31672a);
                            c6939f.m12237i();
                        }
                    }
                }
                if (c10755g.m17252k()) {
                    long j11 = this.f30592x;
                    if (m17293i0(j11, c10755g.f45747v) != m17293i0(j11, c6939f.f27788s)) {
                        break;
                    }
                }
                if (!c10755g.m17251j(c6939f)) {
                    break;
                }
                r22 = 0;
            }
        }
        this.f45836u0 = true;
        if (c10755g.m17252k()) {
            c10755g.m12237i();
        }
        return c10755g.m17252k() || this.f45783F0 || this.f45837v0;
    }

    /* renamed from: S */
    public abstract C7438h mo2588S(C10762n c10762n, C4711s c4711s, C4711s c4711s2);

    /* renamed from: T */
    public C10761m mo2590T(IllegalStateException illegalStateException, C10762n c10762n) {
        return new C10761m(illegalStateException, c10762n);
    }

    /* renamed from: U */
    public final boolean m17286U() {
        if (!this.f45776A0) {
            m17283M0();
            return true;
        }
        this.f45840y0 = 1;
        if (this.f45824i0) {
            this.f45841z0 = 3;
            return false;
        }
        this.f45841z0 = 2;
        return true;
    }

    /* renamed from: V */
    public final boolean m17287V(long j8, long j9) {
        InterfaceC10759k interfaceC10759k = this.f45814Y;
        interfaceC10759k.getClass();
        boolean z8 = this.f45831p0 >= 0;
        MediaCodec.BufferInfo bufferInfo = this.f45796M;
        if (!z8) {
            int mo7305f = interfaceC10759k.mo7305f(bufferInfo);
            if (mo7305f < 0) {
                if (mo7305f == -2) {
                    this.f45778C0 = true;
                    InterfaceC10759k interfaceC10759k2 = this.f45814Y;
                    interfaceC10759k2.getClass();
                    MediaFormat mo7309k = interfaceC10759k2.mo7309k();
                    if (this.f45822g0 != 0 && mo7309k.getInteger("width") == 32 && mo7309k.getInteger("height") == 32) {
                        this.f45826k0 = true;
                        return true;
                    }
                    this.f45816a0 = mo7309k;
                    this.f45817b0 = true;
                    return true;
                }
                if (this.f45827l0 && (this.f45783F0 || this.f45840y0 == 2)) {
                    m17296v0();
                }
                long j10 = this.f45828m0;
                if (j10 != -9223372036854775807L) {
                    long j11 = j10 + 100;
                    this.f30587s.getClass();
                    if (j11 < System.currentTimeMillis()) {
                        m17296v0();
                        return false;
                    }
                }
                return false;
            }
            if (this.f45826k0) {
                this.f45826k0 = false;
                interfaceC10759k.mo7306g(mo7305f);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m17296v0();
                return false;
            }
            this.f45831p0 = mo7305f;
            ByteBuffer mo7317t = interfaceC10759k.mo7317t(mo7305f);
            this.f45832q0 = mo7317t;
            if (mo7317t != null) {
                mo7317t.position(bufferInfo.offset);
                this.f45832q0.limit(bufferInfo.offset + bufferInfo.size);
            }
            m17284N0(bufferInfo.presentationTimeUs);
        }
        long j12 = bufferInfo.presentationTimeUs;
        this.f45833r0 = j12 < this.f30592x;
        long j13 = this.f45781E0;
        this.f45834s0 = j13 != -9223372036854775807L && j13 <= j12;
        if (this.f45803P0) {
            long j14 = this.f45805Q0;
            if (j14 == -9223372036854775807L || j12 > j14) {
                this.f45805Q0 = j12;
                this.f45833r0 = true;
                this.f45834s0 = false;
            } else {
                this.f45803P0 = false;
                this.f45805Q0 = -9223372036854775807L;
            }
        }
        ByteBuffer byteBuffer = this.f45832q0;
        int i8 = this.f45831p0;
        int i9 = bufferInfo.flags;
        boolean z9 = this.f45833r0;
        boolean z10 = this.f45834s0;
        C4711s c4711s = this.f45804Q;
        c4711s.getClass();
        if (!mo2619w0(j8, j9, interfaceC10759k, byteBuffer, i8, i9, 1, j12, z9, z10, c4711s)) {
            return false;
        }
        mo2615s0(bufferInfo.presentationTimeUs);
        boolean z11 = (bufferInfo.flags & 4) != 0;
        if (!z11 && this.f45777B0 && this.f45834s0) {
            this.f30587s.getClass();
            this.f45828m0 = System.currentTimeMillis();
        }
        this.f45831p0 = -1;
        this.f45832q0 = null;
        if (!z11) {
            return true;
        }
        m17296v0();
        return false;
    }

    /* renamed from: W */
    public final boolean m17288W() {
        InterfaceC10759k interfaceC10759k = this.f45814Y;
        if (interfaceC10759k == null || this.f45840y0 == 2 || this.f45783F0) {
            return false;
        }
        int i8 = this.f45830o0;
        C6939f c6939f = this.f45790J;
        if (i8 < 0) {
            int mo7320x = interfaceC10759k.mo7320x();
            this.f45830o0 = mo7320x;
            if (mo7320x < 0) {
                return false;
            }
            c6939f.f27786q = interfaceC10759k.mo7313o(mo7320x);
            c6939f.mo12234f();
        }
        if (this.f45840y0 == 1) {
            if (!this.f45827l0) {
                this.f45777B0 = true;
                interfaceC10759k.mo7302b(this.f45830o0, 0, 4, 0L);
                this.f45830o0 = -1;
                c6939f.f27786q = null;
            }
            this.f45840y0 = 2;
            return false;
        }
        if (this.f45825j0) {
            this.f45825j0 = false;
            ByteBuffer byteBuffer = c6939f.f27786q;
            byteBuffer.getClass();
            byteBuffer.put(f45775S0);
            interfaceC10759k.mo7302b(this.f45830o0, 38, 0, 0L);
            this.f45830o0 = -1;
            c6939f.f27786q = null;
            this.f45776A0 = true;
            return true;
        }
        if (this.f45839x0 == 1) {
            int i9 = 0;
            while (true) {
                C4711s c4711s = this.f45815Z;
                c4711s.getClass();
                if (i9 >= c4711s.f18567q.size()) {
                    break;
                }
                byte[] bArr = (byte[]) this.f45815Z.f18567q.get(i9);
                ByteBuffer byteBuffer2 = c6939f.f27786q;
                byteBuffer2.getClass();
                byteBuffer2.put(bArr);
                i9++;
            }
            this.f45839x0 = 2;
        }
        ByteBuffer byteBuffer3 = c6939f.f27786q;
        byteBuffer3.getClass();
        int position = byteBuffer3.position();
        C11272S c11272s = this.f30583o;
        c11272s.m18497B();
        try {
            int m12930Q = m12930Q(c11272s, c6939f, 0);
            if (m12930Q == -3) {
                if (!mo5920n()) {
                    return false;
                }
                this.f45781E0 = this.f45779D0;
                return false;
            }
            if (m12930Q == -5) {
                if (this.f45839x0 == 2) {
                    c6939f.mo12234f();
                    this.f45839x0 = 1;
                }
                mo2612p0(c11272s);
                return true;
            }
            if (c6939f.m9532d(4)) {
                this.f45781E0 = this.f45779D0;
                if (this.f45839x0 == 2) {
                    c6939f.mo12234f();
                    this.f45839x0 = 1;
                }
                this.f45783F0 = true;
                if (!this.f45776A0) {
                    m17296v0();
                    return false;
                }
                if (this.f45827l0) {
                    return false;
                }
                this.f45777B0 = true;
                interfaceC10759k.mo7302b(this.f45830o0, 0, 4, 0L);
                this.f45830o0 = -1;
                c6939f.f27786q = null;
                return false;
            }
            if (!this.f45776A0 && !c6939f.m9532d(1)) {
                c6939f.mo12234f();
                if (this.f45839x0 == 2) {
                    this.f45839x0 = 1;
                    return true;
                }
            } else if (!mo2578F0(c6939f)) {
                boolean m9532d = c6939f.m9532d(1073741824);
                if (m9532d) {
                    C6935b c6935b = c6939f.f27785p;
                    if (position == 0) {
                        c6935b.getClass();
                    } else {
                        if (c6935b.f27777d == null) {
                            int[] iArr = new int[1];
                            c6935b.f27777d = iArr;
                            c6935b.f27782i.numBytesOfClearData = iArr;
                        }
                        int[] iArr2 = c6935b.f27777d;
                        iArr2[0] = iArr2[0] + position;
                    }
                }
                long j8 = c6939f.f27788s;
                if (this.f45787H0) {
                    ArrayDeque arrayDeque = this.f45798N;
                    if (arrayDeque.isEmpty()) {
                        C1426f c1426f = this.f45795L0.f45774d;
                        C4711s c4711s2 = this.f45802P;
                        c4711s2.getClass();
                        c1426f.m3109a(j8, c4711s2);
                    } else {
                        C1426f c1426f2 = ((C10765q) arrayDeque.peekLast()).f45774d;
                        C4711s c4711s3 = this.f45802P;
                        c4711s3.getClass();
                        c1426f2.m3109a(j8, c4711s3);
                    }
                    this.f45787H0 = false;
                }
                this.f45779D0 = Math.max(this.f45779D0, j8);
                if (mo5920n() || c6939f.m9532d(536870912)) {
                    this.f45781E0 = this.f45779D0;
                }
                c6939f.m12237i();
                if (c6939f.m9532d(268435456)) {
                    mo2607g0(c6939f);
                }
                mo2618u0(c6939f);
                int mo2598a0 = mo2598a0(c6939f);
                if (Build.VERSION.SDK_INT < 34 || (mo2598a0 & 32) == 0) {
                    C7469w0 c7469w0 = this.f30584p;
                    c7469w0.getClass();
                    if (!c7469w0.f30768b) {
                        this.f45807R0 = Math.max(this.f45807R0, c6939f.f27788s);
                    }
                }
                if (m9532d) {
                    interfaceC10759k.mo7304e(this.f45830o0, c6939f.f27785p, j8, mo2598a0);
                } else {
                    int i10 = this.f45830o0;
                    ByteBuffer byteBuffer4 = c6939f.f27786q;
                    byteBuffer4.getClass();
                    interfaceC10759k.mo7302b(i10, byteBuffer4.limit(), mo2598a0, j8);
                }
                this.f45830o0 = -1;
                c6939f.f27786q = null;
                this.f45776A0 = true;
                this.f45839x0 = 0;
                this.f45793K0.f30609c++;
                return true;
            }
            return true;
        } catch (C6938e e3) {
            mo2609m0(e3);
            m17297x0(0);
            m17289X();
            return true;
        }
    }

    /* renamed from: X */
    public final void m17289X() {
        try {
            InterfaceC10759k interfaceC10759k = this.f45814Y;
            AbstractC3489c.m6427G(interfaceC10759k);
            interfaceC10759k.flush();
        } finally {
            mo2576B0();
        }
    }

    /* renamed from: Y */
    public final boolean m17290Y() {
        if (this.f45814Y != null) {
            if (mo2582I0()) {
                m17298y0();
                return true;
            }
            if (mo2579G0()) {
                m17289X();
                return false;
            }
            long j8 = this.f45807R0;
            if (j8 != -9223372036854775807L && this.f30592x <= j8 && this.f45797M0 < j8) {
                this.f45803P0 = true;
                this.f45807R0 = -9223372036854775807L;
            }
        }
        return false;
    }

    /* renamed from: Z */
    public final List m17291Z(boolean z8) {
        C4711s c4711s = this.f45802P;
        c4711s.getClass();
        C10757i c10757i = this.f45782F;
        ArrayList mo2604d0 = mo2604d0(c10757i, c4711s, z8);
        if (!mo2604d0.isEmpty() || !z8) {
            return mo2604d0;
        }
        ArrayList mo2604d02 = mo2604d0(c10757i, c4711s, false);
        if (!mo2604d02.isEmpty()) {
            AbstractC5622e.m9364k("MediaCodecRenderer", "Drm session requires secure decoder for " + c4711s.f18564n + ", but no secure decoder available. Trying to proceed with " + mo2604d02 + ".");
        }
        return mo2604d02;
    }

    /* renamed from: a0 */
    public int mo2598a0(C6939f c6939f) {
        return 0;
    }

    /* renamed from: b0 */
    public boolean mo2600b0() {
        return false;
    }

    /* renamed from: c0 */
    public abstract float mo2602c0(float f8, C4711s c4711s, C4711s[] c4711sArr);

    /* renamed from: d0 */
    public abstract ArrayList mo2604d0(C10757i c10757i, C4711s c4711s, boolean z8);

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: e */
    public boolean mo1094e() {
        boolean mo178e;
        if (this.f45802P != null) {
            if (mo5920n()) {
                mo178e = this.f30594z;
            } else {
                InterfaceC0088p0 interfaceC0088p0 = this.f30589u;
                interfaceC0088p0.getClass();
                mo178e = interfaceC0088p0.mo178e();
            }
            if (!mo178e) {
                if (!(this.f45831p0 >= 0)) {
                    if (this.f45829n0 != -9223372036854775807L) {
                        this.f30587s.getClass();
                        if (SystemClock.elapsedRealtime() < this.f45829n0) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: e0 */
    public long mo13368e0(long j8, long j9) {
        return super.mo5921o(j8, j9);
    }

    /* renamed from: f0 */
    public abstract C3540c mo2606f0(C10762n c10762n, C4711s c4711s, MediaCrypto mediaCrypto, float f8);

    /* renamed from: g0 */
    public abstract void mo2607g0(C6939f c6939f);

    /* JADX WARN: Removed duplicated region for block: B:42:0x0078 A[LOOP:1: B:33:0x0053->B:42:0x0078, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079 A[EDGE_INSN: B:43:0x0079->B:44:? BREAK  A[LOOP:1: B:33:0x0053->B:42:0x0078], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099 A[LOOP:2: B:45:0x0079->B:54:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a A[EDGE_INSN: B:55:0x009a->B:56:0x009a BREAK  A[LOOP:2: B:45:0x0079->B:54:0x0099], SYNTHETIC] */
    @Override // p279g2.InterfaceC7461s0
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1096h(long j8, long j9) {
        boolean z8;
        boolean z9;
        boolean z10 = false;
        if (this.f45789I0) {
            this.f45789I0 = false;
            m17296v0();
        }
        C7452o c7452o = this.f45791J0;
        if (c7452o != null) {
            this.f45791J0 = null;
            throw c7452o;
        }
        try {
            if (this.f45785G0) {
                mo2620z0();
                return;
            }
            if (this.f45802P != null || m17297x0(2)) {
                m17294j0();
                if (this.f45835t0) {
                    Trace.beginSection("bypassRender");
                    while (m17285R(j8, j9)) {
                    }
                    Trace.endSection();
                } else if (this.f45814Y != null) {
                    this.f30587s.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (m17287V(j8, j9)) {
                        long j10 = this.f45811V;
                        if (j10 != -9223372036854775807L) {
                            this.f30587s.getClass();
                            if (SystemClock.elapsedRealtime() - elapsedRealtime >= j10) {
                                z9 = false;
                                if (z9) {
                                    break;
                                }
                            }
                        }
                        z9 = true;
                        if (z9) {
                        }
                    }
                    while (m17288W()) {
                        long j11 = this.f45811V;
                        if (j11 != -9223372036854775807L) {
                            this.f30587s.getClass();
                            if (SystemClock.elapsedRealtime() - elapsedRealtime >= j11) {
                                z8 = false;
                                if (z8) {
                                    break;
                                }
                            }
                        }
                        z8 = true;
                        if (z8) {
                        }
                    }
                    Trace.endSection();
                } else {
                    C7436g c7436g = this.f45793K0;
                    int i8 = c7436g.f30610d;
                    InterfaceC0088p0 interfaceC0088p0 = this.f30589u;
                    interfaceC0088p0.getClass();
                    c7436g.f30610d = i8 + interfaceC0088p0.mo180w(j8 - this.f30591w);
                    m17297x0(1);
                }
                synchronized (this.f45793K0) {
                }
            }
        } catch (MediaCodec.CryptoException e3) {
            throw m12929G(e3, this.f45802P, false, AbstractC5617G.m9257B(e3.getErrorCode()));
        } catch (IllegalStateException e8) {
            boolean z11 = e8 instanceof MediaCodec.CodecException;
            if (!z11) {
                StackTraceElement[] stackTrace = e8.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e8;
                }
            }
            mo2609m0(e8);
            if (z11 && ((MediaCodec.CodecException) e8).isRecoverable()) {
                z10 = true;
            }
            if (z10) {
                m17298y0();
            }
            C10761m mo2590T = mo2590T(e8, this.f45821f0);
            throw m12929G(mo2590T, this.f45802P, z10, mo2590T.f45753m == 1101 ? 4006 : 4003);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019f  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17292h0(C10762n c10762n, MediaCrypto mediaCrypto) {
        float mo2602c0;
        int i8;
        boolean equals;
        String stringId;
        LogSessionId unused;
        this.f45821f0 = c10762n;
        C4711s c4711s = this.f45802P;
        c4711s.getClass();
        String str = c10762n.f45754a;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 23) {
            mo2602c0 = -1.0f;
        } else {
            float f8 = this.f45813X;
            C4711s[] c4711sArr = this.f30590v;
            c4711sArr.getClass();
            mo2602c0 = mo2602c0(f8, c4711s, c4711sArr);
        }
        float f9 = mo2602c0 > this.f45786H ? mo2602c0 : -1.0f;
        this.f30587s.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C3540c mo2606f0 = mo2606f0(c10762n, c4711s, mediaCrypto, f9);
        if (i9 >= 31) {
            C7557r c7557r = this.f30586r;
            c7557r.getClass();
            LogSessionId m13164a = c7557r.m13164a();
            unused = LogSessionId.LOG_SESSION_ID_NONE;
            equals = m13164a.equals(LogSessionId.LOG_SESSION_ID_NONE);
            if (!equals) {
                MediaFormat mediaFormat = (MediaFormat) mo2606f0.f12844n;
                stringId = m13164a.getStringId();
                mediaFormat.setString("log-session-id", stringId);
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            InterfaceC10759k mo7958d = this.f45780E.mo7958d(mo2606f0);
            this.f45814Y = mo7958d;
            mo7958d.mo7316s(new C10375b(8, this));
            Trace.endSection();
            this.f30587s.getClass();
            float f10 = f9;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!c10762n.m17259e(c4711s)) {
                String m7809d = C4711s.m7809d(c4711s);
                Locale locale = Locale.US;
                AbstractC5622e.m9364k("MediaCodecRenderer", AbstractC5147m.m8445p("Format exceeds selected codec's capabilities [", m7809d, ", ", str, "]"));
            }
            this.f45818c0 = f10;
            this.f45815Z = c4711s;
            if (i9 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i8 = 2;
                    this.f45822g0 = i8;
                    this.f45823h0 = i9 != 29 && "c2.android.aac.decoder".equals(str);
                    this.f45824i0 = i9 > 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = c10762n.f45754a;
                    this.f45827l0 = (i9 <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || (i9 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || (("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && c10762n.f45759f) || mo2600b0());
                    this.f45814Y.getClass();
                    if (this.f30588t == 2) {
                        this.f30587s.getClass();
                        this.f45829n0 = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.f45793K0.f30607a++;
                    mo2610n0(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
                }
            }
            if (i9 < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                String str4 = Build.DEVICE;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    i8 = 1;
                    this.f45822g0 = i8;
                    this.f45823h0 = i9 != 29 && "c2.android.aac.decoder".equals(str);
                    this.f45824i0 = i9 > 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str32 = c10762n.f45754a;
                    if (i9 <= 25) {
                        this.f45827l0 = (i9 <= 25 && "OMX.rk.video_decoder.avc".equals(str32)) || (i9 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str32) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str32) || "OMX.bcm.vdec.avc.tunnel".equals(str32) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str32) || "OMX.bcm.vdec.hevc.tunnel".equals(str32) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str32))) || (("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && c10762n.f45759f) || mo2600b0());
                        this.f45814Y.getClass();
                        if (this.f30588t == 2) {
                        }
                        this.f45793K0.f30607a++;
                        mo2610n0(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
                    }
                    this.f45827l0 = (i9 <= 25 && "OMX.rk.video_decoder.avc".equals(str32)) || (i9 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str32) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str32) || "OMX.bcm.vdec.avc.tunnel".equals(str32) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str32) || "OMX.bcm.vdec.hevc.tunnel".equals(str32) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str32))) || (("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && c10762n.f45759f) || mo2600b0());
                    this.f45814Y.getClass();
                    if (this.f30588t == 2) {
                    }
                    this.f45793K0.f30607a++;
                    mo2610n0(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
                }
            }
            i8 = 0;
            this.f45822g0 = i8;
            this.f45823h0 = i9 != 29 && "c2.android.aac.decoder".equals(str);
            this.f45824i0 = i9 > 23 && "OMX.google.vorbis.decoder".equals(str);
            String str322 = c10762n.f45754a;
            this.f45827l0 = (i9 <= 25 && "OMX.rk.video_decoder.avc".equals(str322)) || (i9 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str322) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str322) || "OMX.bcm.vdec.avc.tunnel".equals(str322) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str322) || "OMX.bcm.vdec.hevc.tunnel".equals(str322) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str322))) || (("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && c10762n.f45759f) || mo2600b0());
            this.f45814Y.getClass();
            if (this.f30588t == 2) {
            }
            this.f45793K0.f30607a++;
            mo2610n0(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* renamed from: i0 */
    public final boolean m17293i0(long j8, long j9) {
        if (j9 >= j8) {
            return false;
        }
        C4711s c4711s = this.f45804Q;
        return c4711s == null || !Objects.equals(c4711s.f18564n, "audio/opus") || j8 - j9 > 80000;
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: j */
    public final int mo1097j(C4711s c4711s) {
        try {
            return mo2584K0(this.f45782F, c4711s);
        } catch (C10770v e3) {
            throw m12929G(e3, c4711s, false, 4002);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r7 != 4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
    
        if (r1.mo16200g() != null) goto L78;
     */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17294j0() {
        C4711s c4711s;
        MediaCrypto mediaCrypto;
        if (this.f45814Y != null || this.f45835t0 || (c4711s = this.f45802P) == null) {
            return;
        }
        boolean z8 = true;
        boolean z9 = this.f45808S == null && mo13364J0(c4711s);
        String str = c4711s.f18564n;
        if (z9) {
            this.f45835t0 = false;
            m17278A0();
            boolean equals = "audio/mp4a-latm".equals(str);
            C10755g c10755g = this.f45794L;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                c10755g.getClass();
                c10755g.f45749x = 32;
            } else {
                c10755g.getClass();
                c10755g.f45749x = 1;
            }
            this.f45835t0 = true;
            return;
        }
        m17280D0(this.f45808S);
        if (this.f45806R != null) {
            AbstractC3489c.m6426F(this.f45810U == null);
            InterfaceC10129j interfaceC10129j = this.f45806R;
            InterfaceC6934a mo16201h = interfaceC10129j.mo16201h();
            if (C10141v.f43393c && (mo16201h instanceof C10141v)) {
                int mo16197d = interfaceC10129j.mo16197d();
                if (mo16197d == 1) {
                    C10128i mo16200g = interfaceC10129j.mo16200g();
                    mo16200g.getClass();
                    throw m12929G(mo16200g, this.f45802P, false, mo16200g.f43377m);
                }
            }
            if (mo16201h != null) {
                if (mo16201h instanceof C10141v) {
                    C10141v c10141v = (C10141v) mo16201h;
                    try {
                        this.f45810U = new MediaCrypto(c10141v.f43394a, c10141v.f43395b);
                    } catch (MediaCryptoException e3) {
                        throw m12929G(e3, this.f45802P, false, 6006);
                    }
                }
            }
        }
        try {
            InterfaceC10129j interfaceC10129j2 = this.f45806R;
            if (interfaceC10129j2 != null) {
                if (interfaceC10129j2.mo16197d() != 3) {
                    if (this.f45806R.mo16197d() == 4) {
                    }
                }
                InterfaceC10129j interfaceC10129j3 = this.f45806R;
                AbstractC3489c.m6427G(str);
                if (interfaceC10129j3.mo16199f(str)) {
                    m17295k0(this.f45810U, z8);
                    mediaCrypto = this.f45810U;
                    if (mediaCrypto == null && this.f45814Y == null) {
                        mediaCrypto.release();
                        this.f45810U = null;
                        return;
                    }
                }
            }
            z8 = false;
            m17295k0(this.f45810U, z8);
            mediaCrypto = this.f45810U;
            if (mediaCrypto == null) {
            }
        } catch (C10764p e8) {
            throw m12929G(e8, c4711s, false, 4001);
        }
    }

    /* renamed from: k0 */
    public final void m17295k0(MediaCrypto mediaCrypto, boolean z8) {
        C4711s c4711s = this.f45802P;
        c4711s.getClass();
        if (this.f45819d0 == null) {
            try {
                List m17291Z = m17291Z(z8);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f45819d0 = arrayDeque;
                if (this.f45784G) {
                    arrayDeque.addAll(m17291Z);
                } else {
                    ArrayList arrayList = (ArrayList) m17291Z;
                    if (!arrayList.isEmpty()) {
                        this.f45819d0.add((C10762n) arrayList.get(0));
                    }
                }
                this.f45820e0 = null;
            } catch (C10770v e3) {
                throw new C10764p(c4711s, e3, z8, -49998);
            }
        }
        if (this.f45819d0.isEmpty()) {
            throw new C10764p(c4711s, null, z8, -49999);
        }
        ArrayDeque arrayDeque2 = this.f45819d0;
        arrayDeque2.getClass();
        while (this.f45814Y == null) {
            C10762n c10762n = (C10762n) arrayDeque2.peekFirst();
            c10762n.getClass();
            if (!mo2608l0(c4711s) || !mo2580H0(c10762n)) {
                return;
            }
            try {
                m17292h0(c10762n, mediaCrypto);
            } catch (Exception e8) {
                AbstractC5622e.m9365l("MediaCodecRenderer", "Failed to initialize decoder: " + c10762n, e8);
                arrayDeque2.removeFirst();
                C10764p c10764p = new C10764p("Decoder init failed: " + c10762n.f45754a + ", " + c4711s, e8, c4711s.f18564n, z8, c10762n, e8 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e8).getDiagnosticInfo() : null);
                mo2609m0(c10764p);
                C10764p c10764p2 = this.f45820e0;
                if (c10764p2 == null) {
                    this.f45820e0 = c10764p;
                } else {
                    this.f45820e0 = new C10764p(c10764p2.getMessage(), c10764p2.getCause(), c10764p2.f45766m, c10764p2.f45767n, c10764p2.f45768o, c10764p2.f45769p);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f45820e0;
                }
            }
        }
        this.f45819d0 = null;
    }

    /* renamed from: l0 */
    public boolean mo2608l0(C4711s c4711s) {
        return true;
    }

    /* renamed from: m0 */
    public abstract void mo2609m0(Exception exc);

    /* renamed from: n0 */
    public abstract void mo2610n0(long j8, long j9, String str);

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: o */
    public final long mo5921o(long j8, long j9) {
        return mo13368e0(j8, j9);
    }

    /* renamed from: o0 */
    public abstract void mo2611o0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:104:0x015b, code lost:
    
        if (m17286U() == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x016d, code lost:
    
        if (m17286U() == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00eb, code lost:
    
        if (r4.mo16199f(r3) != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0127, code lost:
    
        if (m17286U() == false) goto L89;
     */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7438h mo2612p0(C11272S c11272s) {
        C4711s c4711s;
        int i8;
        InterfaceC6934a mo16201h;
        InterfaceC6934a mo16201h2;
        boolean z8 = true;
        this.f45787H0 = true;
        C4711s c4711s2 = (C4711s) c11272s.f47927o;
        c4711s2.getClass();
        String str = c4711s2.f18564n;
        if (str == null) {
            throw m12929G(new IllegalArgumentException("Sample MIME type is null."), c4711s2, false, 4005);
        }
        if ((str.equals("video/av01") || str.equals("video/x-vnd.on2.vp9")) && !c4711s2.f18567q.isEmpty()) {
            C4709r m7810a = c4711s2.m7810a();
            m7810a.f18483p = null;
            c4711s = new C4711s(m7810a);
        } else {
            c4711s = c4711s2;
        }
        InterfaceC10129j interfaceC10129j = (InterfaceC10129j) c11272s.f47926n;
        InterfaceC10129j interfaceC10129j2 = this.f45808S;
        if (interfaceC10129j2 != interfaceC10129j) {
            if (interfaceC10129j != null) {
                interfaceC10129j.mo16194a(null);
            }
            if (interfaceC10129j2 != null) {
                interfaceC10129j2.mo16198e(null);
            }
        }
        this.f45808S = interfaceC10129j;
        this.f45802P = c4711s;
        if (this.f45835t0) {
            this.f45837v0 = true;
            return null;
        }
        InterfaceC10759k interfaceC10759k = this.f45814Y;
        if (interfaceC10759k == null) {
            this.f45819d0 = null;
            m17294j0();
            return null;
        }
        C10762n c10762n = this.f45821f0;
        c10762n.getClass();
        C4711s c4711s3 = this.f45815Z;
        c4711s3.getClass();
        InterfaceC10129j interfaceC10129j3 = this.f45806R;
        InterfaceC10129j interfaceC10129j4 = this.f45808S;
        if (interfaceC10129j3 != interfaceC10129j4) {
            if (interfaceC10129j4 != null && interfaceC10129j3 != null && (mo16201h = interfaceC10129j4.mo16201h()) != null && (mo16201h2 = interfaceC10129j3.mo16201h()) != null && mo16201h.getClass().equals(mo16201h2.getClass())) {
                if (mo16201h instanceof C10141v) {
                    if (interfaceC10129j4.mo16196c().equals(interfaceC10129j3.mo16196c()) && Build.VERSION.SDK_INT >= 23) {
                        UUID uuid = AbstractC4687g.f18338e;
                        if (!uuid.equals(interfaceC10129j3.mo16196c()) && !uuid.equals(interfaceC10129j4.mo16196c())) {
                            if (!c10762n.f45759f) {
                                if (interfaceC10129j4.mo16197d() != 2) {
                                    if (interfaceC10129j4.mo16197d() == 3 || interfaceC10129j4.mo16197d() == 4) {
                                        String str2 = c4711s.f18564n;
                                        str2.getClass();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (this.f45776A0) {
                this.f45840y0 = 1;
                this.f45841z0 = 3;
            } else {
                m17298y0();
                m17294j0();
            }
            return new C7438h(c10762n.f45754a, c4711s3, c4711s, 0, 128);
        }
        boolean z9 = this.f45808S != this.f45806R;
        AbstractC3489c.m6426F(!z9 || Build.VERSION.SDK_INT >= 23);
        C7438h mo2588S = mo2588S(c10762n, c4711s3, c4711s);
        int i9 = mo2588S.f30623d;
        if (i9 != 0) {
            if (i9 == 1) {
                if (m17282L0(c4711s)) {
                    this.f45815Z = c4711s;
                    if (!z9) {
                        if (this.f45776A0) {
                            this.f45840y0 = 1;
                            if (this.f45824i0) {
                                this.f45841z0 = 3;
                                i8 = 2;
                            } else {
                                this.f45841z0 = 1;
                            }
                        }
                    }
                }
                i8 = 16;
            } else if (i9 == 2) {
                if (m17282L0(c4711s)) {
                    this.f45838w0 = true;
                    this.f45839x0 = 1;
                    int i10 = this.f45822g0;
                    if (i10 != 2 && (i10 != 1 || c4711s.f18571u != c4711s3.f18571u || c4711s.f18572v != c4711s3.f18572v)) {
                        z8 = false;
                    }
                    this.f45825j0 = z8;
                    this.f45815Z = c4711s;
                    if (z9) {
                    }
                }
                i8 = 16;
            } else {
                if (i9 != 3) {
                    throw new IllegalStateException();
                }
                if (m17282L0(c4711s)) {
                    this.f45815Z = c4711s;
                    if (z9) {
                    }
                }
                i8 = 16;
            }
            return (i9 != 0 || (this.f45814Y == interfaceC10759k && this.f45841z0 != 3)) ? mo2588S : new C7438h(c10762n.f45754a, c4711s3, c4711s, 0, i8);
        }
        if (this.f45776A0) {
            this.f45840y0 = 1;
            this.f45841z0 = 3;
        } else {
            m17298y0();
            m17294j0();
        }
        i8 = 0;
        if (i9 != 0) {
        }
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7465u0
    /* renamed from: q */
    public final int mo5970q() {
        return 8;
    }

    /* renamed from: q0 */
    public abstract void mo2613q0(C4711s c4711s, MediaFormat mediaFormat);

    /* renamed from: s0 */
    public void mo2615s0(long j8) {
        this.f45797M0 = j8;
        while (true) {
            ArrayDeque arrayDeque = this.f45798N;
            if (arrayDeque.isEmpty() || j8 < ((C10765q) arrayDeque.peek()).f45771a) {
                return;
            }
            C10765q c10765q = (C10765q) arrayDeque.poll();
            c10765q.getClass();
            m17281E0(c10765q);
            mo2616t0();
        }
    }

    /* renamed from: t0 */
    public abstract void mo2616t0();

    /* renamed from: v0 */
    public final void m17296v0() {
        int i8 = this.f45841z0;
        if (i8 == 1) {
            m17289X();
            return;
        }
        if (i8 == 2) {
            m17289X();
            m17283M0();
        } else if (i8 != 3) {
            this.f45785G0 = true;
            mo2620z0();
        } else {
            m17298y0();
            m17294j0();
        }
    }

    /* renamed from: w0 */
    public abstract boolean mo2619w0(long j8, long j9, InterfaceC10759k interfaceC10759k, ByteBuffer byteBuffer, int i8, int i9, int i10, long j10, boolean z8, boolean z9, C4711s c4711s);

    /* renamed from: x0 */
    public final boolean m17297x0(int i8) {
        C11272S c11272s = this.f30583o;
        c11272s.m18497B();
        C6939f c6939f = this.f45788I;
        c6939f.mo12234f();
        int m12930Q = m12930Q(c11272s, c6939f, i8 | 4);
        if (m12930Q == -5) {
            mo2612p0(c11272s);
            return true;
        }
        if (m12930Q != -4 || !c6939f.m9532d(4)) {
            return false;
        }
        this.f45783F0 = true;
        m17296v0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y0 */
    public final void m17298y0() {
        try {
            InterfaceC10759k interfaceC10759k = this.f45814Y;
            if (interfaceC10759k != null) {
                interfaceC10759k.mo7301a();
                this.f45793K0.f30608b++;
                C10762n c10762n = this.f45821f0;
                c10762n.getClass();
                mo2611o0(c10762n.f45754a);
            }
            this.f45814Y = null;
            try {
                MediaCrypto mediaCrypto = this.f45810U;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f45814Y = null;
            try {
                MediaCrypto mediaCrypto2 = this.f45810U;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: z0 */
    public abstract void mo2620z0();

    /* renamed from: r0 */
    public void mo13369r0() {
    }

    /* renamed from: u0 */
    public void mo2618u0(C6939f c6939f) {
    }
}
