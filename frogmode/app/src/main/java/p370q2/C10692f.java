package p370q2;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p003A2.C0039H;
import p003A2.C0080l0;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p176U5.C4803b;
import p262e2.C6939f;
import p271f3.AbstractC7166j;
import p279g2.AbstractC7434f;
import p403u3.C11272S;

/* renamed from: q2.f */
/* loaded from: classes3.dex */
public final class C10692f extends AbstractC7434f {

    /* renamed from: E */
    public final C4803b f45524E;

    /* renamed from: F */
    public final C6939f f45525F;

    /* renamed from: G */
    public final ArrayDeque f45526G;

    /* renamed from: H */
    public boolean f45527H;

    /* renamed from: I */
    public boolean f45528I;

    /* renamed from: J */
    public C10691e f45529J;

    /* renamed from: K */
    public long f45530K;

    /* renamed from: L */
    public long f45531L;

    /* renamed from: M */
    public int f45532M;

    /* renamed from: N */
    public int f45533N;

    /* renamed from: O */
    public C4711s f45534O;

    /* renamed from: P */
    public C10688b f45535P;

    /* renamed from: Q */
    public C6939f f45536Q;

    /* renamed from: R */
    public ImageOutput f45537R;

    /* renamed from: S */
    public Bitmap f45538S;

    /* renamed from: T */
    public boolean f45539T;

    /* renamed from: U */
    public C0080l0 f45540U;

    /* renamed from: V */
    public C0080l0 f45541V;

    /* renamed from: W */
    public int f45542W;

    /* renamed from: X */
    public boolean f45543X;

    public C10692f(C4803b c4803b) {
        super(4);
        this.f45524E = c4803b;
        this.f45537R = ImageOutput.f24935a;
        this.f45525F = new C6939f(0);
        this.f45529J = C10691e.f45521c;
        this.f45526G = new ArrayDeque();
        this.f45531L = -9223372036854775807L;
        this.f45530K = -9223372036854775807L;
        this.f45532M = 0;
        this.f45533N = 1;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: H */
    public final void mo1086H() {
        this.f45534O = null;
        this.f45529J = C10691e.f45521c;
        this.f45526G.clear();
        m17179U();
        this.f45537R.mo10607a();
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: I */
    public final void mo2581I(boolean z8, boolean z9) {
        this.f45533N = z9 ? 1 : 0;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: J */
    public final void mo1087J(long j8, boolean z8) {
        this.f45533N = Math.min(this.f45533N, 1);
        this.f45528I = false;
        this.f45527H = false;
        this.f45538S = null;
        this.f45540U = null;
        this.f45541V = null;
        this.f45539T = false;
        this.f45536Q = null;
        C10688b c10688b = this.f45535P;
        if (c10688b != null) {
            c10688b.flush();
        }
        this.f45526G.clear();
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: K */
    public final void mo2583K() {
        m17179U();
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: L */
    public final void mo2585L() {
        m17179U();
        this.f45533N = Math.min(this.f45533N, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // p279g2.AbstractC7434f
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo1088O(C4711s[] c4711sArr, long j8, long j9, C0039H c0039h) {
        if (this.f45529J.f45523b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.f45526G;
            if (arrayDeque.isEmpty()) {
                long j10 = this.f45531L;
                if (j10 != -9223372036854775807L) {
                    long j11 = this.f45530K;
                    if (j11 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new C10691e(this.f45531L, j9));
            return;
        }
        this.f45529J = new C10691e(-9223372036854775807L, j9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0149, code lost:
    
        if (r14.f283a == ((r0.f18548N * r1.f18547M) - 1)) goto L79;
     */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17176R(long j8) {
        boolean z8;
        Bitmap bitmap;
        Bitmap bitmap2 = this.f45538S;
        if ((bitmap2 == null || this.f45540U != null) && (this.f45533N != 0 || this.f30588t == 2)) {
            ArrayDeque arrayDeque = this.f45526G;
            if (bitmap2 == null) {
                AbstractC3489c.m6427G(this.f45535P);
                C10687a c10687a = (C10687a) this.f45535P.mo12232e();
                if (c10687a != null) {
                    if (!c10687a.m9532d(4)) {
                        AbstractC3489c.m6428H(c10687a.f45517q, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.f45538S = c10687a.f45517q;
                        c10687a.mo12239g();
                    } else {
                        if (this.f45532M == 3) {
                            m17179U();
                            AbstractC3489c.m6427G(this.f45534O);
                            m17178T();
                            return false;
                        }
                        c10687a.mo12239g();
                        if (arrayDeque.isEmpty()) {
                            this.f45528I = true;
                            return false;
                        }
                    }
                }
            }
            if (this.f45539T && this.f45538S != null && this.f45540U != null) {
                AbstractC3489c.m6427G(this.f45534O);
                C4711s c4711s = this.f45534O;
                int i8 = c4711s.f18547M;
                int i9 = c4711s.f18548N;
                boolean z9 = ((i8 == 1 && i9 == 1) || i8 == -1 || i9 == -1) ? false : true;
                C0080l0 c0080l0 = this.f45540U;
                if (((Bitmap) c0080l0.f285c) == null) {
                    if (z9) {
                        AbstractC3489c.m6427G(this.f45538S);
                        int width = this.f45538S.getWidth();
                        C4711s c4711s2 = this.f45534O;
                        AbstractC3489c.m6427G(c4711s2);
                        int i10 = width / c4711s2.f18547M;
                        int height = this.f45538S.getHeight();
                        C4711s c4711s3 = this.f45534O;
                        AbstractC3489c.m6427G(c4711s3);
                        int i11 = height / c4711s3.f18548N;
                        int i12 = this.f45534O.f18547M;
                        int i13 = c0080l0.f283a;
                        bitmap = Bitmap.createBitmap(this.f45538S, (i13 % i12) * i10, (i13 / i12) * i11, i10, i11);
                    } else {
                        bitmap = this.f45538S;
                        AbstractC3489c.m6427G(bitmap);
                    }
                    c0080l0.f285c = bitmap;
                }
                Bitmap bitmap3 = (Bitmap) this.f45540U.f285c;
                AbstractC3489c.m6427G(bitmap3);
                long j9 = this.f45540U.f284b;
                long j10 = j9 - j8;
                boolean z10 = this.f30588t == 2;
                int i14 = this.f45533N;
                if (i14 != 0) {
                    if (i14 == 1) {
                        z10 = true;
                    } else {
                        if (i14 != 3) {
                            throw new IllegalStateException();
                        }
                        z10 = false;
                    }
                }
                if (z10 || j10 < 30000) {
                    this.f45537R.onImageAvailable(j9 - this.f45529J.f45523b, bitmap3);
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    C0080l0 c0080l02 = this.f45540U;
                    AbstractC3489c.m6427G(c0080l02);
                    long j11 = c0080l02.f284b;
                    this.f45530K = j11;
                    while (!arrayDeque.isEmpty() && j11 >= ((C10691e) arrayDeque.peek()).f45522a) {
                        this.f45529J = (C10691e) arrayDeque.removeFirst();
                    }
                    this.f45533N = 3;
                    if (z9) {
                        C0080l0 c0080l03 = this.f45540U;
                        AbstractC3489c.m6427G(c0080l03);
                        C4711s c4711s4 = this.f45534O;
                        AbstractC3489c.m6427G(c4711s4);
                        C4711s c4711s5 = this.f45534O;
                        AbstractC3489c.m6427G(c4711s5);
                    }
                    this.f45538S = null;
                    this.f45540U = this.f45541V;
                    this.f45541V = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r2 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010f, code lost:
    
        if (r2 == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17177S(long j8) {
        boolean z8;
        C6939f c6939f;
        C4711s c4711s;
        int i8;
        C6939f c6939f2;
        if (!this.f45539T || this.f45540U == null) {
            C11272S c11272s = this.f30583o;
            c11272s.m18497B();
            C10688b c10688b = this.f45535P;
            if (c10688b != null && this.f45532M != 3 && !this.f45527H) {
                if (this.f45536Q == null) {
                    C6939f c6939f3 = (C6939f) c10688b.mo12233f();
                    this.f45536Q = c6939f3;
                }
                if (this.f45532M == 2) {
                    AbstractC3489c.m6427G(this.f45536Q);
                    this.f45536Q.f22682n = 4;
                    C10688b c10688b2 = this.f45535P;
                    AbstractC3489c.m6427G(c10688b2);
                    c10688b2.mo12230b(this.f45536Q);
                    this.f45536Q = null;
                    this.f45532M = 3;
                    return false;
                }
                int m12930Q = m12930Q(c11272s, this.f45536Q, 0);
                if (m12930Q == -5) {
                    C4711s c4711s2 = (C4711s) c11272s.f47927o;
                    AbstractC3489c.m6427G(c4711s2);
                    this.f45534O = c4711s2;
                    this.f45543X = true;
                    this.f45532M = 2;
                    return true;
                }
                if (m12930Q == -4) {
                    this.f45536Q.m12237i();
                    ByteBuffer byteBuffer = this.f45536Q.f27786q;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        C6939f c6939f4 = this.f45536Q;
                        AbstractC3489c.m6427G(c6939f4);
                        if (!c6939f4.m9532d(4)) {
                            z8 = false;
                            if (z8) {
                                C6939f c6939f5 = this.f45536Q;
                                AbstractC3489c.m6427G(c6939f5);
                                c6939f5.f27784o = this.f45534O;
                                C10688b c10688b3 = this.f45535P;
                                AbstractC3489c.m6427G(c10688b3);
                                C6939f c6939f6 = this.f45536Q;
                                AbstractC3489c.m6427G(c6939f6);
                                c10688b3.mo12230b(c6939f6);
                                this.f45542W = 0;
                            }
                            c6939f = this.f45536Q;
                            AbstractC3489c.m6427G(c6939f);
                            if (c6939f.m9532d(4)) {
                                int i9 = this.f45542W;
                                long j9 = c6939f.f27788s;
                                C0080l0 c0080l0 = new C0080l0();
                                c0080l0.f283a = i9;
                                c0080l0.f284b = j9;
                                this.f45541V = c0080l0;
                                this.f45542W = i9 + 1;
                                if (!this.f45539T) {
                                    boolean z9 = j9 - 30000 <= j8 && j8 <= 30000 + j9;
                                    C0080l0 c0080l02 = this.f45540U;
                                    boolean z10 = c0080l02 != null && c0080l02.f284b <= j8 && j8 < j9;
                                    C4711s c4711s3 = this.f45534O;
                                    AbstractC3489c.m6427G(c4711s3);
                                    this.f45539T = z9 || z10 || (c4711s3.f18547M == -1 || (i8 = (c4711s = this.f45534O).f18548N) == -1 || i9 == (i8 * c4711s.f18547M) - 1);
                                    if (z10) {
                                    }
                                }
                                this.f45540U = this.f45541V;
                                this.f45541V = null;
                            } else {
                                this.f45539T = true;
                            }
                            c6939f2 = this.f45536Q;
                            AbstractC3489c.m6427G(c6939f2);
                            if (!c6939f2.m9532d(4)) {
                                this.f45527H = true;
                                this.f45536Q = null;
                                return false;
                            }
                            long j10 = this.f45531L;
                            C6939f c6939f7 = this.f45536Q;
                            AbstractC3489c.m6427G(c6939f7);
                            this.f45531L = Math.max(j10, c6939f7.f27788s);
                            if (z8) {
                                this.f45536Q = null;
                            } else {
                                C6939f c6939f8 = this.f45536Q;
                                AbstractC3489c.m6427G(c6939f8);
                                c6939f8.mo12234f();
                            }
                            return !this.f45539T;
                        }
                    }
                    z8 = true;
                    if (z8) {
                    }
                    c6939f = this.f45536Q;
                    AbstractC3489c.m6427G(c6939f);
                    if (c6939f.m9532d(4)) {
                    }
                    c6939f2 = this.f45536Q;
                    AbstractC3489c.m6427G(c6939f2);
                    if (!c6939f2.m9532d(4)) {
                    }
                } else if (m12930Q != -3) {
                    throw new IllegalStateException();
                }
            }
        }
        return false;
    }

    /* renamed from: T */
    public final void m17178T() {
        if (this.f45543X) {
            C4711s c4711s = this.f45534O;
            c4711s.getClass();
            C4803b c4803b = this.f45524E;
            c4803b.getClass();
            int m7956b = C4803b.m7956b(c4711s);
            if (m7956b != AbstractC7166j.m12515i(4, 0, 0, 0) && m7956b != AbstractC7166j.m12515i(3, 0, 0, 0)) {
                throw m12929G(new C10689c("Provided decoder factory can't create decoder for format."), this.f45534O, false, 4005);
            }
            C10688b c10688b = this.f45535P;
            if (c10688b != null) {
                c10688b.mo12229a();
            }
            this.f45535P = new C10688b(c4803b.f19059m);
            this.f45543X = false;
        }
    }

    /* renamed from: U */
    public final void m17179U() {
        this.f45536Q = null;
        this.f45532M = 0;
        this.f45531L = -9223372036854775807L;
        C10688b c10688b = this.f45535P;
        if (c10688b != null) {
            c10688b.mo12229a();
            this.f45535P = null;
        }
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: e */
    public final boolean mo1094e() {
        int i8 = this.f45533N;
        if (i8 != 3) {
            return i8 == 0 && this.f45539T;
        }
        return true;
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: f */
    public final boolean mo1095f() {
        return this.f45528I;
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "ImageRenderer";
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: h */
    public final void mo1096h(long j8, long j9) {
        if (this.f45528I) {
            return;
        }
        if (this.f45534O == null) {
            C11272S c11272s = this.f30583o;
            c11272s.m18497B();
            C6939f c6939f = this.f45525F;
            c6939f.mo12234f();
            int m12930Q = m12930Q(c11272s, c6939f, 2);
            if (m12930Q != -5) {
                if (m12930Q == -4) {
                    AbstractC3489c.m6426F(c6939f.m9532d(4));
                    this.f45527H = true;
                    this.f45528I = true;
                    return;
                }
                return;
            }
            C4711s c4711s = (C4711s) c11272s.f47927o;
            AbstractC3489c.m6427G(c4711s);
            this.f45534O = c4711s;
            this.f45543X = true;
        }
        if (this.f45535P == null) {
            m17178T();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (m17176R(j8)) {
            }
            while (m17177S(j8)) {
            }
            Trace.endSection();
        } catch (C10689c e3) {
            throw m12929G(e3, null, false, 4003);
        }
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: j */
    public final int mo1097j(C4711s c4711s) {
        this.f45524E.getClass();
        return C4803b.m7956b(c4711s);
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7455p0
    /* renamed from: s */
    public final void mo2614s(int i8, Object obj) {
        if (i8 != 15) {
            return;
        }
        ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
        if (imageOutput == null) {
            imageOutput = ImageOutput.f24935a;
        }
        this.f45537R = imageOutput;
    }
}
