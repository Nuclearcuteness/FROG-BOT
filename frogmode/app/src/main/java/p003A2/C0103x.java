package p003A2;

import android.net.Uri;
import java.util.Map;
import p072I2.InterfaceC1724I;
import p129P.AbstractC3489c;
import p199X1.C5642y;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5884h;

/* renamed from: A2.x */
/* loaded from: classes3.dex */
public final class C0103x implements InterfaceC5884h {

    /* renamed from: m */
    public final InterfaceC5884h f392m;

    /* renamed from: n */
    public final int f393n;

    /* renamed from: o */
    public final C0058a0 f394o;

    /* renamed from: p */
    public final byte[] f395p;

    /* renamed from: q */
    public int f396q;

    public C0103x(InterfaceC5884h interfaceC5884h, int i8, C0058a0 c0058a0) {
        AbstractC3489c.m6489z(i8 > 0);
        this.f392m = interfaceC5884h;
        this.f393n = i8;
        this.f394o = c0058a0;
        this.f395p = new byte[1];
        this.f396q = i8;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f392m.mo342D();
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        int i10 = this.f396q;
        InterfaceC5884h interfaceC5884h = this.f392m;
        if (i10 == 0) {
            byte[] bArr2 = this.f395p;
            int i11 = 0;
            if (interfaceC5884h.mo343N(bArr2, 0, 1) != -1) {
                int i12 = (bArr2[0] & 255) << 4;
                if (i12 != 0) {
                    byte[] bArr3 = new byte[i12];
                    int i13 = i12;
                    while (i13 > 0) {
                        int mo343N = interfaceC5884h.mo343N(bArr3, i11, i13);
                        if (mo343N != -1) {
                            i11 += mo343N;
                            i13 -= mo343N;
                        }
                    }
                    while (i12 > 0 && bArr3[i12 - 1] == 0) {
                        i12--;
                    }
                    if (i12 > 0) {
                        C5642y c5642y = new C5642y(i12, bArr3);
                        C0058a0 c0058a0 = this.f394o;
                        long max = !c0058a0.f152x ? c0058a0.f149u : Math.max(c0058a0.f153y.m247v(true), c0058a0.f149u);
                        int m9410a = c5642y.m9410a();
                        InterfaceC1724I interfaceC1724I = c0058a0.f151w;
                        interfaceC1724I.getClass();
                        interfaceC1724I.mo296d(m9410a, c5642y);
                        interfaceC1724I.mo294b(max, 1, m9410a, 0, null);
                        c0058a0.f152x = true;
                    }
                }
                this.f396q = this.f393n;
            }
            return -1;
        }
        int mo343N2 = interfaceC5884h.mo343N(bArr, i8, Math.min(this.f396q, i9));
        if (mo343N2 != -1) {
            this.f396q -= mo343N2;
        }
        return mo343N2;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return this.f392m.mo344r();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        this.f392m.mo345s(interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        throw new UnsupportedOperationException();
    }
}
