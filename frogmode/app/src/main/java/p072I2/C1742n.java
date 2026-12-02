package p072I2;

import java.io.EOFException;
import p005A4.AbstractC0165m;
import p172U1.C4711s;
import p172U1.InterfaceC4691i;
import p199X1.C5642y;

/* renamed from: I2.n */
/* loaded from: classes3.dex */
public final class C1742n implements InterfaceC1724I {

    /* renamed from: a */
    public final byte[] f6235a = new byte[4096];

    @Override // p072I2.InterfaceC1724I
    /* renamed from: a */
    public final int mo293a(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        return mo297e(interfaceC4691i, i8, z8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: c */
    public final void mo295c(C5642y c5642y, int i8, int i9) {
        c5642y.m9409O(i8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: d */
    public final /* synthetic */ void mo296d(int i8, C5642y c5642y) {
        AbstractC0165m.m403o(this, c5642y, i8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: e */
    public final int mo297e(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        byte[] bArr = this.f6235a;
        int mo343N = interfaceC4691i.mo343N(bArr, 0, Math.min(bArr.length, i8));
        if (mo343N != -1) {
            return mo343N;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: f */
    public final void mo298f(C4711s c4711s) {
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: b */
    public final void mo294b(long j8, int i8, int i9, int i10, C1723H c1723h) {
    }
}
