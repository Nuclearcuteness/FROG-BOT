package p304j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.y2 */
/* loaded from: classes2.dex */
public final class C8839y2 extends AbstractC8819u2 {

    /* renamed from: c */
    public C8659O2 f36983c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.O2, j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.Q2] */
    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        ?? r02;
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j8 <= 0) {
            r02 = new AbstractC8669Q2();
        } else {
            r02 = new C8659O2((int) j8);
        }
        this.f36983c = r02;
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        long[] jArr = (long[]) this.f36983c.mo14486e();
        Arrays.sort(jArr);
        long length = jArr.length;
        InterfaceC8754h2 interfaceC8754h2 = this.f36820a;
        interfaceC8754h2.mo14467m(length);
        int i8 = 0;
        if (!this.f36955b) {
            int length2 = jArr.length;
            while (i8 < length2) {
                interfaceC8754h2.accept(jArr[i8]);
                i8++;
            }
        } else {
            int length3 = jArr.length;
            while (i8 < length3) {
                long j8 = jArr[i8];
                if (interfaceC8754h2.mo14468o()) {
                    break;
                }
                interfaceC8754h2.accept(j8);
                i8++;
            }
        }
        interfaceC8754h2.mo14466l();
    }

    @Override // p304j$.util.stream.InterfaceC8749g2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        this.f36983c.accept(j8);
    }
}
