package p297i2;

import java.nio.ByteBuffer;
import p129P.AbstractC3489c;
import p181V1.AbstractC4886i;
import p181V1.C4883f;
import p181V1.C4884g;
import p199X1.AbstractC5617G;

/* renamed from: i2.D */
/* loaded from: classes3.dex */
public final class C7748D extends AbstractC4886i {

    /* renamed from: n */
    public int f31680n;

    /* renamed from: o */
    public boolean f31681o;

    /* renamed from: p */
    public int f31682p;

    /* renamed from: q */
    public long f31683q;

    /* renamed from: s */
    public byte[] f31685s;

    /* renamed from: v */
    public byte[] f31688v;

    /* renamed from: r */
    public int f31684r = 0;

    /* renamed from: t */
    public int f31686t = 0;

    /* renamed from: u */
    public int f31687u = 0;

    /* renamed from: l */
    public final long f31678l = 100000;

    /* renamed from: i */
    public final float f31675i = 0.2f;

    /* renamed from: m */
    public final long f31679m = 2000000;

    /* renamed from: k */
    public final int f31677k = 10;

    /* renamed from: j */
    public final short f31676j = 1024;

    public C7748D() {
        byte[] bArr = AbstractC5617G.f22446b;
        this.f31685s = bArr;
        this.f31688v = bArr;
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: a */
    public final C4883f mo8140a(C4883f c4883f) {
        if (c4883f.f19513c == 2) {
            return c4883f.f19511a == -1 ? C4883f.f19510e : c4883f;
        }
        throw new C4884g(c4883f);
    }

    @Override // p181V1.AbstractC4886i, p181V1.InterfaceC4885h
    /* renamed from: b */
    public final boolean mo8132b() {
        return super.mo8132b() && this.f31681o;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: h */
    public final void mo8138h(ByteBuffer byteBuffer) {
        int limit;
        int position;
        while (byteBuffer.hasRemaining() && !this.f19522g.hasRemaining()) {
            int i8 = this.f31682p;
            short s7 = this.f31676j;
            if (i8 == 0) {
                int limit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit2, byteBuffer.position() + this.f31685s.length));
                int limit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit3 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit3) << 8) | (byteBuffer.get(limit3 - 1) & 255)) > s7) {
                        int i9 = this.f31680n;
                        position = ((limit3 / i9) * i9) + i9;
                        break;
                    }
                    limit3 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.f31682p = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    m8144m(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit2);
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException();
                }
                AbstractC3489c.m6426F(this.f31686t < this.f31685s.length);
                int limit4 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & 255)) > s7) {
                        int i10 = this.f31680n;
                        limit = (position2 / i10) * i10;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i11 = this.f31686t;
                int i12 = this.f31687u;
                int i13 = i11 + i12;
                byte[] bArr = this.f31685s;
                if (i13 < bArr.length) {
                    i11 = bArr.length;
                } else {
                    i13 = i12 - (bArr.length - i11);
                }
                int i14 = i11 - i13;
                boolean z8 = limit < limit4;
                int min = Math.min(position3, i14);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.f31685s, i13, min);
                int i15 = this.f31687u + min;
                this.f31687u = i15;
                AbstractC3489c.m6426F(i15 <= this.f31685s.length);
                boolean z9 = z8 && position3 < i14;
                m13372o(z9);
                if (z9) {
                    this.f31682p = 0;
                    this.f31684r = 0;
                }
                byteBuffer.limit(limit4);
            }
        }
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: j */
    public final void mo8141j() {
        if (mo8132b()) {
            int i8 = this.f19517b.f19512b * 2;
            this.f31680n = i8;
            int i9 = ((((int) ((this.f31678l * r0.f19511a) / 1000000)) / 2) / i8) * i8 * 2;
            if (this.f31685s.length != i9) {
                this.f31685s = new byte[i9];
                this.f31688v = new byte[i9];
            }
        }
        this.f31682p = 0;
        this.f31683q = 0L;
        this.f31684r = 0;
        this.f31686t = 0;
        this.f31687u = 0;
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: k */
    public final void mo8142k() {
        if (this.f31687u > 0) {
            m13372o(true);
            this.f31684r = 0;
        }
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: l */
    public final void mo8143l() {
        this.f31681o = false;
        byte[] bArr = AbstractC5617G.f22446b;
        this.f31685s = bArr;
        this.f31688v = bArr;
    }

    /* renamed from: n */
    public final int m13371n(int i8) {
        int length = ((((int) ((this.f31679m * this.f19517b.f19511a) / 1000000)) - this.f31684r) * this.f31680n) - (this.f31685s.length / 2);
        AbstractC3489c.m6426F(length >= 0);
        int min = (int) Math.min((i8 * this.f31675i) + 0.5f, length);
        int i9 = this.f31680n;
        return (min / i9) * i9;
    }

    /* renamed from: o */
    public final void m13372o(boolean z8) {
        int length;
        int m13371n;
        int i8 = this.f31687u;
        byte[] bArr = this.f31685s;
        if (i8 == bArr.length || z8) {
            if (this.f31684r == 0) {
                if (z8) {
                    m13373p(i8, 3);
                    length = i8;
                } else {
                    AbstractC3489c.m6426F(i8 >= bArr.length / 2);
                    length = this.f31685s.length / 2;
                    m13373p(length, 0);
                }
                m13371n = length;
            } else if (z8) {
                int length2 = i8 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int m13371n2 = m13371n(length2) + (this.f31685s.length / 2);
                m13373p(m13371n2, 2);
                m13371n = m13371n2;
                length = length3;
            } else {
                length = i8 - (bArr.length / 2);
                m13371n = m13371n(length);
                m13373p(m13371n, 1);
            }
            AbstractC3489c.m6425E("bytesConsumed is not aligned to frame size: %s" + length, length % this.f31680n == 0);
            AbstractC3489c.m6426F(i8 >= m13371n);
            this.f31687u -= length;
            int i9 = this.f31686t + length;
            this.f31686t = i9;
            this.f31686t = i9 % this.f31685s.length;
            this.f31684r = (m13371n / this.f31680n) + this.f31684r;
            this.f31683q += (length - m13371n) / r2;
        }
    }

    /* renamed from: p */
    public final void m13373p(int i8, int i9) {
        if (i8 == 0) {
            return;
        }
        AbstractC3489c.m6489z(this.f31687u >= i8);
        if (i9 == 2) {
            int i10 = this.f31686t;
            int i11 = this.f31687u;
            int i12 = i10 + i11;
            byte[] bArr = this.f31685s;
            if (i12 <= bArr.length) {
                System.arraycopy(bArr, i12 - i8, this.f31688v, 0, i8);
            } else {
                int length = i11 - (bArr.length - i10);
                if (length >= i8) {
                    System.arraycopy(bArr, length - i8, this.f31688v, 0, i8);
                } else {
                    int i13 = i8 - length;
                    System.arraycopy(bArr, bArr.length - i13, this.f31688v, 0, i13);
                    System.arraycopy(this.f31685s, 0, this.f31688v, i13, length);
                }
            }
        } else {
            int i14 = this.f31686t;
            int i15 = i14 + i8;
            byte[] bArr2 = this.f31685s;
            if (i15 <= bArr2.length) {
                System.arraycopy(bArr2, i14, this.f31688v, 0, i8);
            } else {
                int length2 = bArr2.length - i14;
                System.arraycopy(bArr2, i14, this.f31688v, 0, length2);
                System.arraycopy(this.f31685s, 0, this.f31688v, length2, i8 - length2);
            }
        }
        AbstractC3489c.m6488y("sizeToOutput is not aligned to frame size: " + i8, i8 % this.f31680n == 0);
        AbstractC3489c.m6426F(this.f31686t < this.f31685s.length);
        byte[] bArr3 = this.f31688v;
        AbstractC3489c.m6488y("byteOutput size is not aligned to frame size " + i8, i8 % this.f31680n == 0);
        if (i9 != 3) {
            for (int i16 = 0; i16 < i8; i16 += 2) {
                int i17 = i16 + 1;
                int i18 = (bArr3[i17] << 8) | (bArr3[i16] & 255);
                int i19 = this.f31677k;
                if (i9 == 0) {
                    i19 = ((((i16 * 1000) / (i8 - 1)) * (i19 - 100)) / 1000) + 100;
                } else if (i9 == 2) {
                    i19 += (((i16 * 1000) * (100 - i19)) / (i8 - 1)) / 1000;
                }
                int i20 = (i18 * i19) / 100;
                if (i20 >= 32767) {
                    bArr3[i16] = -1;
                    bArr3[i17] = Byte.MAX_VALUE;
                } else if (i20 <= -32768) {
                    bArr3[i16] = 0;
                    bArr3[i17] = Byte.MIN_VALUE;
                } else {
                    bArr3[i16] = (byte) (i20 & 255);
                    bArr3[i17] = (byte) (i20 >> 8);
                }
            }
        }
        m8144m(i8).put(bArr3, 0, i8).flip();
    }
}
