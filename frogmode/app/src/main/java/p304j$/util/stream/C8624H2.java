package p304j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.H2 */
/* loaded from: classes2.dex */
public final class C8624H2 extends AbstractC8824v2 {

    /* renamed from: d */
    public Object[] f36641d;

    /* renamed from: e */
    public int f36642e;

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36641d = new Object[(int) j8];
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = 0;
        Arrays.sort(this.f36641d, 0, this.f36642e, this.f36959b);
        long j8 = this.f36642e;
        InterfaceC8754h2 interfaceC8754h2 = this.f36831a;
        interfaceC8754h2.mo14467m(j8);
        if (!this.f36960c) {
            while (i8 < this.f36642e) {
                interfaceC8754h2.accept((InterfaceC8754h2) this.f36641d[i8]);
                i8++;
            }
        } else {
            while (i8 < this.f36642e && !interfaceC8754h2.mo14468o()) {
                interfaceC8754h2.accept((InterfaceC8754h2) this.f36641d[i8]);
                i8++;
            }
        }
        interfaceC8754h2.mo14466l();
        this.f36641d = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.f36641d;
        int i8 = this.f36642e;
        this.f36642e = i8 + 1;
        objArr[i8] = obj;
    }
}
