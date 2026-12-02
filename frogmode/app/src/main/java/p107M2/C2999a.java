package p107M2;

import java.util.List;
import p072I2.C1720E;
import p072I2.C1747s;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: M2.a */
/* loaded from: classes3.dex */
public final class C2999a implements InterfaceC1743o {

    /* renamed from: a */
    public final /* synthetic */ int f10827a;

    /* renamed from: b */
    public final C1720E f10828b;

    public C2999a(int i8) {
        this.f10827a = i8;
        switch (i8) {
            case 1:
                this.f10828b = new C1720E(35152, 2, "image/png");
                break;
            default:
                this.f10828b = new C1720E(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
        int i8 = this.f10827a;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        switch (this.f10827a) {
            case 0:
                this.f10828b.mo328b(j8, j9);
                break;
            default:
                this.f10828b.mo328b(j8, j9);
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        int i8 = this.f10827a;
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        switch (this.f10827a) {
            case 0:
                C8316O c8316o = AbstractC8318Q.f35904n;
                break;
            default:
                C8316O c8316o2 = AbstractC8318Q.f35904n;
                break;
        }
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        switch (this.f10827a) {
        }
        return this.f10828b.mo331h(interfaceC1744p);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        switch (this.f10827a) {
            case 0:
                this.f10828b.mo332i(interfaceC1745q);
                break;
            default:
                this.f10828b.mo332i(interfaceC1745q);
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        switch (this.f10827a) {
        }
        return this.f10828b.mo333m(interfaceC1744p, c1747s);
    }

    /* renamed from: c */
    private final void m5290c() {
    }

    /* renamed from: e */
    private final void m5291e() {
    }
}
