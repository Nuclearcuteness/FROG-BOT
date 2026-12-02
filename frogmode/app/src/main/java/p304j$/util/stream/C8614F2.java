package p304j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.F2 */
/* loaded from: classes2.dex */
public final class C8614F2 extends AbstractC8814t2 {

    /* renamed from: c */
    public int[] f36619c;

    /* renamed from: d */
    public int f36620d;

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36619c = new int[(int) j8];
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = 0;
        Arrays.sort(this.f36619c, 0, this.f36620d);
        long j8 = this.f36620d;
        InterfaceC8754h2 interfaceC8754h2 = this.f36811a;
        interfaceC8754h2.mo14467m(j8);
        if (!this.f36947b) {
            while (i8 < this.f36620d) {
                interfaceC8754h2.accept(this.f36619c[i8]);
                i8++;
            }
        } else {
            while (i8 < this.f36620d && !interfaceC8754h2.mo14468o()) {
                interfaceC8754h2.accept(this.f36619c[i8]);
                i8++;
            }
        }
        interfaceC8754h2.mo14466l();
        this.f36619c = null;
    }

    @Override // p304j$.util.stream.InterfaceC8744f2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        int[] iArr = this.f36619c;
        int i9 = this.f36620d;
        this.f36620d = i9 + 1;
        iArr[i9] = i8;
    }
}
