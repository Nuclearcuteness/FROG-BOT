package p304j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.w2 */
/* loaded from: classes2.dex */
public final class C8829w2 extends AbstractC8809s2 {

    /* renamed from: c */
    public C8639K2 f36966c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.K2, j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.Q2] */
    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        ?? r02;
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j8 <= 0) {
            r02 = new AbstractC8669Q2();
        } else {
            r02 = new C8639K2((int) j8);
        }
        this.f36966c = r02;
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        double[] dArr = (double[]) this.f36966c.mo14486e();
        Arrays.sort(dArr);
        long length = dArr.length;
        InterfaceC8754h2 interfaceC8754h2 = this.f36805a;
        interfaceC8754h2.mo14467m(length);
        int i8 = 0;
        if (!this.f36942b) {
            int length2 = dArr.length;
            while (i8 < length2) {
                interfaceC8754h2.accept(dArr[i8]);
                i8++;
            }
        } else {
            int length3 = dArr.length;
            while (i8 < length3) {
                double d8 = dArr[i8];
                if (interfaceC8754h2.mo14468o()) {
                    break;
                }
                interfaceC8754h2.accept(d8);
                i8++;
            }
        }
        interfaceC8754h2.mo14466l();
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.f36966c.accept(d8);
    }
}
