package p304j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.x2 */
/* loaded from: classes2.dex */
public final class C8834x2 extends AbstractC8814t2 {

    /* renamed from: c */
    public C8649M2 f36973c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.M2, j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.Q2] */
    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        ?? r02;
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j8 <= 0) {
            r02 = new AbstractC8669Q2();
        } else {
            r02 = new C8649M2((int) j8);
        }
        this.f36973c = r02;
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int[] iArr = (int[]) this.f36973c.mo14486e();
        Arrays.sort(iArr);
        long length = iArr.length;
        InterfaceC8754h2 interfaceC8754h2 = this.f36811a;
        interfaceC8754h2.mo14467m(length);
        int i8 = 0;
        if (!this.f36947b) {
            int length2 = iArr.length;
            while (i8 < length2) {
                interfaceC8754h2.accept(iArr[i8]);
                i8++;
            }
        } else {
            int length3 = iArr.length;
            while (i8 < length3) {
                int i9 = iArr[i8];
                if (interfaceC8754h2.mo14468o()) {
                    break;
                }
                interfaceC8754h2.accept(i9);
                i8++;
            }
        }
        interfaceC8754h2.mo14466l();
    }

    @Override // p304j$.util.stream.InterfaceC8744f2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        this.f36973c.accept(i8);
    }
}
