package p304j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.G2 */
/* loaded from: classes2.dex */
public final class C8619G2 extends AbstractC8819u2 {

    /* renamed from: c */
    public long[] f36632c;

    /* renamed from: d */
    public int f36633d;

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36632c = new long[(int) j8];
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = 0;
        Arrays.sort(this.f36632c, 0, this.f36633d);
        long j8 = this.f36633d;
        InterfaceC8754h2 interfaceC8754h2 = this.f36820a;
        interfaceC8754h2.mo14467m(j8);
        if (!this.f36955b) {
            while (i8 < this.f36633d) {
                interfaceC8754h2.accept(this.f36632c[i8]);
                i8++;
            }
        } else {
            while (i8 < this.f36633d && !interfaceC8754h2.mo14468o()) {
                interfaceC8754h2.accept(this.f36632c[i8]);
                i8++;
            }
        }
        interfaceC8754h2.mo14466l();
        this.f36632c = null;
    }

    @Override // p304j$.util.stream.InterfaceC8749g2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        long[] jArr = this.f36632c;
        int i8 = this.f36633d;
        this.f36633d = i8 + 1;
        jArr[i8] = j8;
    }
}
