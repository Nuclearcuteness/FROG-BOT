package p411v3;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.chromium.net.C10375b;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p208Y1.AbstractC5735p;
import p270f2.AbstractC7128h;
import p304j$.util.Objects;
import p335m2.RunnableC10124e;
import p362p3.C10608v;
import p388s3.C10878c;
import p388s3.InterfaceC10876a;
import p388s3.InterfaceC10877b;

/* renamed from: v3.X */
/* loaded from: classes3.dex */
public final class C11487X {

    /* renamed from: t */
    public static final long f48803t = AbstractC5617G.m9277V(500);

    /* renamed from: a */
    public final String f48804a;

    /* renamed from: b */
    public final InterfaceC10876a f48805b;

    /* renamed from: c */
    public final C10375b f48806c;

    /* renamed from: d */
    public final SparseArray f48807d;

    /* renamed from: e */
    public final C4711s f48808e;

    /* renamed from: f */
    public final boolean f48809f;

    /* renamed from: g */
    public boolean f48810g;

    /* renamed from: h */
    public boolean f48811h;

    /* renamed from: i */
    public int f48812i;

    /* renamed from: j */
    public long f48813j;

    /* renamed from: k */
    public long f48814k;

    /* renamed from: l */
    public long f48815l;

    /* renamed from: m */
    public InterfaceC10877b f48816m;

    /* renamed from: n */
    public int f48817n;

    /* renamed from: o */
    public boolean f48818o;

    /* renamed from: p */
    public boolean f48819p;

    /* renamed from: q */
    public long f48820q;

    /* renamed from: r */
    public volatile int f48821r;

    /* renamed from: s */
    public volatile int f48822s;

    public C11487X(String str, InterfaceC10876a interfaceC10876a, C10375b c10375b, int i8, C4711s c4711s, boolean z8) {
        this.f48804a = str;
        this.f48805b = interfaceC10876a;
        this.f48806c = c10375b;
        boolean z9 = false;
        AbstractC3489c.m6489z(i8 == 0 || i8 == 1);
        this.f48817n = i8;
        this.f48809f = z8;
        if ((i8 == 0 && c4711s == null) || (i8 == 1 && c4711s != null)) {
            z9 = true;
        }
        AbstractC3489c.m6488y("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z9);
        this.f48808e = c4711s;
        this.f48807d = new SparseArray();
        this.f48812i = -2;
        this.f48820q = -9223372036854775807L;
        this.f48814k = Long.MAX_VALUE;
    }

    /* renamed from: c */
    public static C11486W m18739c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        C11486W c11486w = (C11486W) sparseArray.valueAt(0);
        for (int i8 = 1; i8 < sparseArray.size(); i8++) {
            C11486W c11486w2 = (C11486W) sparseArray.valueAt(i8);
            if (c11486w2.f48802f < c11486w.f48802f) {
                c11486w = c11486w2;
            }
        }
        return c11486w;
    }

    /* renamed from: a */
    public final void m18740a(C4711s c4711s) {
        String str = c4711s.f18564n;
        int m7734i = AbstractC4668T.m7734i(str);
        int i8 = 0;
        AbstractC3489c.m6488y("Unsupported track format: " + str, m7734i == 1 || m7734i == 2);
        if (m7734i == 2) {
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18492y = (c4711s.f18576z + this.f48821r) % 360;
            c4711s = new C4711s(m7810a);
            if (this.f48817n == 1) {
                C4711s c4711s2 = this.f48808e;
                c4711s2.getClass();
                boolean m7812c = c4711s.m7812c(c4711s2);
                List list = c4711s.f18567q;
                if (!m7812c) {
                    if (Objects.equals(c4711s2.f18564n, "video/avc") && Objects.equals(c4711s.f18564n, "video/avc")) {
                        List list2 = c4711s2.f18567q;
                        if (list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                            byte[] bArr = (byte[]) list2.get(0);
                            byte[] bArr2 = (byte[]) list.get(0);
                            if (7 < bArr.length && bArr.length == bArr2.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= bArr.length) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 < 4) {
                                                if (bArr[i10] != AbstractC5735p.f22740a[i10]) {
                                                    break;
                                                } else {
                                                    i10++;
                                                }
                                            } else if ((bArr[4] & 31) == 7 && bArr[5] != 0) {
                                                if (bArr2[7] < bArr[7]) {
                                                    list = list2;
                                                }
                                            }
                                        }
                                    } else if (i9 != 7 && bArr[i9] != bArr2[i9]) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                    }
                    list = null;
                }
                if (list == null) {
                    throw new C11485V("Switching to MUXER_MODE_APPEND will fail.");
                }
                C4709r m7810a2 = c4711s.m7810a();
                m7810a2.f18483p = list;
                c4711s = new C4711s(m7810a2);
            }
        }
        if (this.f48817n != 2) {
            int i11 = this.f48822s;
            AbstractC3489c.m6425E("The track count should be set before the formats are added.", i11 > 0);
            AbstractC3489c.m6425E("All track formats have already been added.", this.f48807d.size() < i11);
            AbstractC3489c.m6425E("There is already a track of type " + m7734i, !AbstractC5617G.m9302k(this.f48807d, m7734i));
            if (this.f48816m == null) {
                this.f48816m = this.f48805b.mo5048e(this.f48804a);
            }
            this.f48807d.put(m7734i, new C11486W(this.f48816m.mo5935w(c4711s), c4711s));
            AbstractC5617G.m9266K(m7734i);
            LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
            synchronized (AbstractC7128h.class) {
            }
            if (c4711s.f18562l != null) {
                while (true) {
                    InterfaceC4666Q[] interfaceC4666QArr = c4711s.f18562l.f18235a;
                    if (i8 >= interfaceC4666QArr.length) {
                        break;
                    }
                    this.f48816m.mo5936y(interfaceC4666QArr[i8]);
                    i8++;
                }
            }
            if (this.f48807d.size() == i11) {
                this.f48810g = true;
                return;
            }
            return;
        }
        if (m7734i != 2) {
            if (m7734i == 1) {
                AbstractC3489c.m6426F(AbstractC5617G.m9302k(this.f48807d, 1));
                C4711s c4711s3 = ((C11486W) this.f48807d.get(1)).f48797a;
                if (!Objects.equals(c4711s3.f18564n, c4711s.f18564n)) {
                    throw new C11485V("Audio format mismatch - sampleMimeType: " + c4711s3.f18564n + " != " + c4711s.f18564n);
                }
                if (c4711s3.f18540F != c4711s.f18540F) {
                    throw new C11485V("Audio format mismatch - channelCount: " + c4711s3.f18540F + " != " + c4711s.f18540F);
                }
                if (c4711s3.f18541G == c4711s.f18541G) {
                    if (!c4711s3.m7812c(c4711s)) {
                        throw new C11485V("Audio format mismatch - initializationData.");
                    }
                    return;
                } else {
                    throw new C11485V("Audio format mismatch - sampleRate: " + c4711s3.f18541G + " != " + c4711s.f18541G);
                }
            }
            return;
        }
        AbstractC3489c.m6426F(AbstractC5617G.m9302k(this.f48807d, 2));
        C4711s c4711s4 = ((C11486W) this.f48807d.get(2)).f48797a;
        if (!Objects.equals(c4711s4.f18564n, c4711s.f18564n)) {
            throw new C11485V("Video format mismatch - sampleMimeType: " + c4711s4.f18564n + " != " + c4711s.f18564n);
        }
        if (c4711s4.f18571u != c4711s.f18571u) {
            throw new C11485V("Video format mismatch - width: " + c4711s4.f18571u + " != " + c4711s.f18571u);
        }
        if (c4711s4.f18572v != c4711s.f18572v) {
            throw new C11485V("Video format mismatch - height: " + c4711s4.f18572v + " != " + c4711s.f18572v);
        }
        if (c4711s4.f18576z == c4711s.f18576z) {
            C4711s c4711s5 = this.f48808e;
            c4711s5.getClass();
            if (!c4711s.m7812c(c4711s5)) {
                throw new C11485V("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new C11485V("Video format mismatch - rotationDegrees: " + c4711s4.f18576z + " != " + c4711s.f18576z);
    }

    /* renamed from: b */
    public final void m18741b(int i8) {
        if (i8 == 0 && this.f48817n == 1) {
            return;
        }
        this.f48810g = false;
        InterfaceC10877b interfaceC10877b = this.f48816m;
        if (interfaceC10877b != null) {
            try {
                interfaceC10877b.close();
            } catch (C10878c e3) {
                if (i8 == 1) {
                    String message = e3.getMessage();
                    message.getClass();
                    if (message.equals("Failed to stop the MediaMuxer")) {
                        return;
                    }
                }
                throw e3;
            }
        }
    }

    /* renamed from: d */
    public final boolean m18742d(String str) {
        return this.f48805b.mo5046b(AbstractC4668T.m7734i(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0042, code lost:
    
        if (p172U1.AbstractC4668T.m7734i(r2.f48797a.f18564n) == r11) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x005a, code lost:
    
        if ((r14 - r10.f48813j) <= r7) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0065 A[DONT_GENERATE] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m18743e(int i8, ByteBuffer byteBuffer, boolean z8, long j8) {
        boolean z9;
        AbstractC3489c.m6489z(AbstractC5617G.m9302k(this.f48807d, i8));
        C11486W c11486w = (C11486W) this.f48807d.get(i8);
        SparseArray sparseArray = this.f48807d;
        if (this.f48810g) {
            if (sparseArray.size() != 1) {
                long j9 = j8 - ((C11486W) sparseArray.get(i8)).f48802f;
                long j10 = f48803t;
                if (j9 > j10) {
                    C11486W m18739c = m18739c(sparseArray);
                    m18739c.getClass();
                }
                if (i8 != this.f48812i) {
                    C11486W m18739c2 = m18739c(sparseArray);
                    m18739c2.getClass();
                    this.f48813j = m18739c2.f48802f;
                }
            }
            z9 = true;
            AbstractC5617G.m9266K(i8);
            LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
            synchronized (AbstractC7128h.class) {
            }
            if (i8 == 2 && this.f48820q == -9223372036854775807L) {
                this.f48820q = j8;
            }
            if (!z9) {
                return false;
            }
            if (c11486w.f48801e == 0) {
                if (i8 == 2 && AbstractC5617G.m9302k(this.f48807d, 1) && (!this.f48809f || j8 > 0)) {
                    AbstractC3489c.m6426F(this.f48820q != -9223372036854775807L);
                    AbstractC5622e.m9364k("MuxerWrapper", "Applying workarounds for edit list: shifting only the first video timestamp to zero.");
                    j8 = 0;
                }
                c11486w.f48799c = j8;
            }
            c11486w.f48801e++;
            c11486w.f48800d += byteBuffer.remaining();
            c11486w.f48802f = Math.max(c11486w.f48802f, j8);
            C11507i0 c11507i0 = (C11507i0) this.f48806c.f44270n;
            C11527s0 c11527s0 = c11507i0.f48946z;
            if (c11527s0 != null) {
                ScheduledFuture scheduledFuture = c11527s0.f49094d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                c11527s0.f49094d = c11527s0.f49093c.schedule(new RunnableC10124e(13, c11527s0.f49092b), c11527s0.f49091a, TimeUnit.MILLISECONDS);
            } else {
                AbstractC3489c.m6426F(c11507i0.f48925e == -9223372036854775807L);
            }
            AbstractC3489c.m6427G(this.f48816m);
            int remaining = byteBuffer.remaining();
            C10608v c10608v = new C10608v();
            c10608v.f45239a = j8;
            c10608v.f45240b = remaining;
            c10608v.f45241c = z8 ? 1 : 0;
            this.f48816m.mo5934f(c11486w.f48798b, byteBuffer, c10608v);
            AbstractC5617G.m9266K(i8);
            AbstractC7128h.m12462b();
            this.f48812i = i8;
            return true;
        }
        z9 = false;
        AbstractC5617G.m9266K(i8);
        LinkedHashMap linkedHashMap2 = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
        }
    }
}
