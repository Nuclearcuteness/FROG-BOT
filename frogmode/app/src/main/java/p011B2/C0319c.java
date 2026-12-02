package p011B2;

import p005A4.AbstractC0165m;
import p072I2.C1723H;
import p072I2.C1742n;
import p072I2.InterfaceC1724I;
import p172U1.C4711s;
import p172U1.InterfaceC4691i;
import p199X1.AbstractC5617G;
import p199X1.C5642y;

/* renamed from: B2.c */
/* loaded from: classes3.dex */
public final class C0319c implements InterfaceC1724I {

    /* renamed from: a */
    public final int f1015a;

    /* renamed from: b */
    public final C4711s f1016b;

    /* renamed from: c */
    public final C1742n f1017c = new C1742n();

    /* renamed from: d */
    public C4711s f1018d;

    /* renamed from: e */
    public InterfaceC1724I f1019e;

    /* renamed from: f */
    public long f1020f;

    public C0319c(int i8, int i9, C4711s c4711s) {
        this.f1015a = i9;
        this.f1016b = c4711s;
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: a */
    public final int mo293a(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        return mo297e(interfaceC4691i, i8, z8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: b */
    public final void mo294b(long j8, int i8, int i9, int i10, C1723H c1723h) {
        long j9 = this.f1020f;
        if (j9 != -9223372036854775807L && j8 >= j9) {
            this.f1019e = this.f1017c;
        }
        InterfaceC1724I interfaceC1724I = this.f1019e;
        String str = AbstractC5617G.f22445a;
        interfaceC1724I.mo294b(j8, i8, i9, i10, c1723h);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: c */
    public final void mo295c(C5642y c5642y, int i8, int i9) {
        InterfaceC1724I interfaceC1724I = this.f1019e;
        String str = AbstractC5617G.f22445a;
        interfaceC1724I.mo296d(i8, c5642y);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: d */
    public final /* synthetic */ void mo296d(int i8, C5642y c5642y) {
        AbstractC0165m.m403o(this, c5642y, i8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: e */
    public final int mo297e(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        InterfaceC1724I interfaceC1724I = this.f1019e;
        String str = AbstractC5617G.f22445a;
        return interfaceC1724I.mo293a(interfaceC4691i, i8, z8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: f */
    public final void mo298f(C4711s c4711s) {
        C4711s c4711s2 = this.f1016b;
        if (c4711s2 != null) {
            c4711s = c4711s.m7813e(c4711s2);
        }
        this.f1018d = c4711s;
        InterfaceC1724I interfaceC1724I = this.f1019e;
        String str = AbstractC5617G.f22445a;
        interfaceC1724I.mo298f(c4711s);
    }
}
