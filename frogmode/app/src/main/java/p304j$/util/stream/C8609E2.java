package p304j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.E2 */
/* loaded from: classes2.dex */
public final class C8609E2 extends AbstractC8809s2 {

    /* renamed from: c */
    public double[] f36608c;

    /* renamed from: d */
    public int f36609d;

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36608c = new double[(int) j8];
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = 0;
        Arrays.sort(this.f36608c, 0, this.f36609d);
        long j8 = this.f36609d;
        InterfaceC8754h2 interfaceC8754h2 = this.f36805a;
        interfaceC8754h2.mo14467m(j8);
        if (!this.f36942b) {
            while (i8 < this.f36609d) {
                interfaceC8754h2.accept(this.f36608c[i8]);
                i8++;
            }
        } else {
            while (i8 < this.f36609d && !interfaceC8754h2.mo14468o()) {
                interfaceC8754h2.accept(this.f36608c[i8]);
                i8++;
            }
        }
        interfaceC8754h2.mo14466l();
        this.f36608c = null;
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        double[] dArr = this.f36608c;
        int i8 = this.f36609d;
        this.f36609d = i8 + 1;
        dArr[i8] = d8;
    }
}
