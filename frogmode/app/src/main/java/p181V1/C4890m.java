package p181V1;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: V1.m */
/* loaded from: classes3.dex */
public final class C4890m implements InterfaceC4885h {

    /* renamed from: b */
    public final boolean f19553b;

    /* renamed from: c */
    public int f19554c;

    /* renamed from: d */
    public float f19555d = 1.0f;

    /* renamed from: e */
    public float f19556e = 1.0f;

    /* renamed from: f */
    public C4883f f19557f;

    /* renamed from: g */
    public C4883f f19558g;

    /* renamed from: h */
    public C4883f f19559h;

    /* renamed from: i */
    public C4883f f19560i;

    /* renamed from: j */
    public boolean f19561j;

    /* renamed from: k */
    public C4889l f19562k;

    /* renamed from: l */
    public ByteBuffer f19563l;

    /* renamed from: m */
    public ShortBuffer f19564m;

    /* renamed from: n */
    public ByteBuffer f19565n;

    /* renamed from: o */
    public long f19566o;

    /* renamed from: p */
    public long f19567p;

    /* renamed from: q */
    public boolean f19568q;

    public C4890m(boolean z8) {
        C4883f c4883f = C4883f.f19510e;
        this.f19557f = c4883f;
        this.f19558g = c4883f;
        this.f19559h = c4883f;
        this.f19560i = c4883f;
        ByteBuffer byteBuffer = InterfaceC4885h.f19516a;
        this.f19563l = byteBuffer;
        this.f19564m = byteBuffer.asShortBuffer();
        this.f19565n = byteBuffer;
        this.f19554c = -1;
        this.f19553b = z8;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: b */
    public final boolean mo8132b() {
        if (this.f19558g.f19511a != -1) {
            return this.f19553b || Math.abs(this.f19555d - 1.0f) >= 1.0E-4f || Math.abs(this.f19556e - 1.0f) >= 1.0E-4f || this.f19558g.f19511a != this.f19557f.f19511a;
        }
        return false;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: c */
    public final void mo8133c() {
        this.f19555d = 1.0f;
        this.f19556e = 1.0f;
        C4883f c4883f = C4883f.f19510e;
        this.f19557f = c4883f;
        this.f19558g = c4883f;
        this.f19559h = c4883f;
        this.f19560i = c4883f;
        ByteBuffer byteBuffer = InterfaceC4885h.f19516a;
        this.f19563l = byteBuffer;
        this.f19564m = byteBuffer.asShortBuffer();
        this.f19565n = byteBuffer;
        this.f19554c = -1;
        this.f19561j = false;
        this.f19562k = null;
        this.f19566o = 0L;
        this.f19567p = 0L;
        this.f19568q = false;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: d */
    public final ByteBuffer mo8134d() {
        C4889l c4889l = this.f19562k;
        if (c4889l != null) {
            AbstractC3489c.m6426F(c4889l.f19542m >= 0);
            int i8 = c4889l.f19542m;
            int i9 = c4889l.f19531b;
            int i10 = i8 * i9 * 2;
            if (i10 > 0) {
                if (this.f19563l.capacity() < i10) {
                    ByteBuffer order = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
                    this.f19563l = order;
                    this.f19564m = order.asShortBuffer();
                } else {
                    this.f19563l.clear();
                    this.f19564m.clear();
                }
                ShortBuffer shortBuffer = this.f19564m;
                AbstractC3489c.m6426F(c4889l.f19542m >= 0);
                int min = Math.min(shortBuffer.remaining() / i9, c4889l.f19542m);
                int i11 = min * i9;
                shortBuffer.put(c4889l.f19541l, 0, i11);
                int i12 = c4889l.f19542m - min;
                c4889l.f19542m = i12;
                short[] sArr = c4889l.f19541l;
                System.arraycopy(sArr, i11, sArr, 0, i12 * i9);
                this.f19567p += i10;
                this.f19563l.limit(i10);
                this.f19565n = this.f19563l;
            }
        }
        ByteBuffer byteBuffer = this.f19565n;
        this.f19565n = InterfaceC4885h.f19516a;
        return byteBuffer;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: e */
    public final void mo8135e() {
        C4889l c4889l = this.f19562k;
        if (c4889l != null) {
            int i8 = c4889l.f19540k;
            float f8 = c4889l.f19532c;
            float f9 = c4889l.f19533d;
            double d8 = f8 / f9;
            int i9 = c4889l.f19542m + ((int) (((((((i8 - r6) / d8) + c4889l.f19547r) + c4889l.f19552w) + c4889l.f19544o) / (c4889l.f19534e * f9)) + 0.5d));
            c4889l.f19552w = 0.0d;
            short[] sArr = c4889l.f19539j;
            int i10 = c4889l.f19537h * 2;
            c4889l.f19539j = c4889l.m8149c(sArr, i8, i10 + i8);
            int i11 = 0;
            while (true) {
                int i12 = c4889l.f19531b;
                if (i11 >= i10 * i12) {
                    break;
                }
                c4889l.f19539j[(i12 * i8) + i11] = 0;
                i11++;
            }
            c4889l.f19540k = i10 + c4889l.f19540k;
            c4889l.m8151f();
            if (c4889l.f19542m > i9) {
                c4889l.f19542m = Math.max(i9, 0);
            }
            c4889l.f19540k = 0;
            c4889l.f19547r = 0;
            c4889l.f19544o = 0;
        }
        this.f19568q = true;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: f */
    public final boolean mo8136f() {
        if (this.f19568q) {
            C4889l c4889l = this.f19562k;
            if (c4889l != null) {
                AbstractC3489c.m6426F(c4889l.f19542m >= 0);
                if (c4889l.f19542m * c4889l.f19531b * 2 == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p181V1.InterfaceC4885h
    public final void flush() {
        if (mo8132b()) {
            C4883f c4883f = this.f19557f;
            this.f19559h = c4883f;
            C4883f c4883f2 = this.f19558g;
            this.f19560i = c4883f2;
            if (this.f19561j) {
                int i8 = c4883f.f19511a;
                this.f19562k = new C4889l(this.f19555d, this.f19556e, i8, c4883f.f19512b, c4883f2.f19511a);
            } else {
                C4889l c4889l = this.f19562k;
                if (c4889l != null) {
                    c4889l.f19540k = 0;
                    c4889l.f19542m = 0;
                    c4889l.f19544o = 0;
                    c4889l.f19545p = 0;
                    c4889l.f19546q = 0;
                    c4889l.f19547r = 0;
                    c4889l.f19548s = 0;
                    c4889l.f19549t = 0;
                    c4889l.f19550u = 0;
                    c4889l.f19551v = 0;
                    c4889l.f19552w = 0.0d;
                }
            }
        }
        this.f19565n = InterfaceC4885h.f19516a;
        this.f19566o = 0L;
        this.f19567p = 0L;
        this.f19568q = false;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: g */
    public final C4883f mo8137g(C4883f c4883f) {
        if (c4883f.f19513c != 2) {
            throw new C4884g(c4883f);
        }
        int i8 = this.f19554c;
        if (i8 == -1) {
            i8 = c4883f.f19511a;
        }
        this.f19557f = c4883f;
        C4883f c4883f2 = new C4883f(i8, c4883f.f19512b, 2);
        this.f19558g = c4883f2;
        this.f19561j = true;
        return c4883f2;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: h */
    public final void mo8138h(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C4889l c4889l = this.f19562k;
            c4889l.getClass();
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f19566o += remaining;
            int remaining2 = asShortBuffer.remaining();
            int i8 = c4889l.f19531b;
            int i9 = remaining2 / i8;
            short[] m8149c = c4889l.m8149c(c4889l.f19539j, c4889l.f19540k, i9);
            c4889l.f19539j = m8149c;
            asShortBuffer.get(m8149c, c4889l.f19540k * i8, ((i9 * i8) * 2) / 2);
            c4889l.f19540k += i9;
            c4889l.m8151f();
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: i */
    public final long mo8139i(long j8) {
        if (this.f19567p < 1024) {
            return (long) (j8 / this.f19555d);
        }
        long j9 = this.f19566o;
        this.f19562k.getClass();
        long j10 = j9 - ((r2.f19540k * r2.f19531b) * 2);
        int i8 = this.f19560i.f19511a;
        int i9 = this.f19559h.f19511a;
        return i8 == i9 ? AbstractC5617G.m9293f0(j8, this.f19567p, j10, RoundingMode.DOWN) : AbstractC5617G.m9293f0(j8, this.f19567p * i9, j10 * i8, RoundingMode.DOWN);
    }
}
