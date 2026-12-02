package p297i2;

import java.nio.ByteBuffer;
import p181V1.AbstractC4886i;
import p181V1.C4883f;
import p181V1.C4884g;
import p199X1.AbstractC5617G;

/* renamed from: i2.F */
/* loaded from: classes3.dex */
public final class C7750F extends AbstractC4886i {

    /* renamed from: i */
    public int f31690i;

    /* renamed from: j */
    public int f31691j;

    /* renamed from: k */
    public boolean f31692k;

    /* renamed from: l */
    public int f31693l;

    /* renamed from: m */
    public byte[] f31694m;

    /* renamed from: n */
    public int f31695n;

    /* renamed from: o */
    public long f31696o;

    @Override // p181V1.AbstractC4886i
    /* renamed from: a */
    public final C4883f mo8140a(C4883f c4883f) {
        if (!AbstractC5617G.m9270O(c4883f.f19513c)) {
            throw new C4884g(c4883f);
        }
        this.f31692k = true;
        return (this.f31690i == 0 && this.f31691j == 0) ? C4883f.f19510e : c4883f;
    }

    @Override // p181V1.AbstractC4886i, p181V1.InterfaceC4885h
    /* renamed from: d */
    public final ByteBuffer mo8134d() {
        int i8;
        if (super.mo8136f() && (i8 = this.f31695n) > 0) {
            m8144m(i8).put(this.f31694m, 0, this.f31695n).flip();
            this.f31695n = 0;
        }
        return super.mo8134d();
    }

    @Override // p181V1.AbstractC4886i, p181V1.InterfaceC4885h
    /* renamed from: f */
    public final boolean mo8136f() {
        return super.mo8136f() && this.f31695n == 0;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: h */
    public final void mo8138h(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i8 = limit - position;
        if (i8 == 0) {
            return;
        }
        int min = Math.min(i8, this.f31693l);
        this.f31696o += min / this.f19517b.f19514d;
        this.f31693l -= min;
        byteBuffer.position(position + min);
        if (this.f31693l > 0) {
            return;
        }
        int i9 = i8 - min;
        int length = (this.f31695n + i9) - this.f31694m.length;
        ByteBuffer m8144m = m8144m(length);
        int m9298i = AbstractC5617G.m9298i(length, 0, this.f31695n);
        m8144m.put(this.f31694m, 0, m9298i);
        int m9298i2 = AbstractC5617G.m9298i(length - m9298i, 0, i9);
        byteBuffer.limit(byteBuffer.position() + m9298i2);
        m8144m.put(byteBuffer);
        byteBuffer.limit(limit);
        int i10 = i9 - m9298i2;
        int i11 = this.f31695n - m9298i;
        this.f31695n = i11;
        byte[] bArr = this.f31694m;
        System.arraycopy(bArr, m9298i, bArr, 0, i11);
        byteBuffer.get(this.f31694m, this.f31695n, i10);
        this.f31695n += i10;
        m8144m.flip();
    }

    @Override // p181V1.AbstractC4886i, p181V1.InterfaceC4885h
    /* renamed from: i */
    public final long mo8139i(long j8) {
        return j8 - AbstractC5617G.m9289d0(this.f19517b.f19511a, this.f31691j + this.f31690i);
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: j */
    public final void mo8141j() {
        if (this.f31692k) {
            this.f31692k = false;
            int i8 = this.f31691j;
            int i9 = this.f19517b.f19514d;
            this.f31694m = new byte[i8 * i9];
            this.f31693l = this.f31690i * i9;
        }
        this.f31695n = 0;
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: k */
    public final void mo8142k() {
        if (this.f31692k) {
            if (this.f31695n > 0) {
                this.f31696o += r0 / this.f19517b.f19514d;
            }
            this.f31695n = 0;
        }
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: l */
    public final void mo8143l() {
        this.f31694m = AbstractC5617G.f22446b;
    }
}
