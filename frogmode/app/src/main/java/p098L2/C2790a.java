package p098L2;

import java.util.List;
import p072I2.C1720E;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: L2.a */
/* loaded from: classes3.dex */
public final class C2790a implements InterfaceC1743o {

    /* renamed from: a */
    public final /* synthetic */ int f9845a;

    /* renamed from: b */
    public final C5642y f9846b;

    /* renamed from: c */
    public final C1720E f9847c;

    public C2790a(int i8) {
        this.f9845a = i8;
        switch (i8) {
            case 1:
                this.f9846b = new C5642y(4);
                this.f9847c = new C1720E(-1, -1, "image/heif");
                break;
            case 2:
                this.f9846b = new C5642y(4);
                this.f9847c = new C1720E(-1, -1, "image/webp");
                break;
            default:
                this.f9846b = new C5642y(4);
                this.f9847c = new C1720E(-1, -1, "image/avif");
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
        int i8 = this.f9845a;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        switch (this.f9845a) {
            case 0:
                this.f9847c.mo328b(j8, j9);
                break;
            case 1:
                this.f9847c.mo328b(j8, j9);
                break;
            default:
                this.f9847c.mo328b(j8, j9);
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        int i8 = this.f9845a;
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        switch (this.f9845a) {
            case 0:
                C8316O c8316o = AbstractC8318Q.f35904n;
                break;
            case 1:
                C8316O c8316o2 = AbstractC8318Q.f35904n;
                break;
            default:
                C8316O c8316o3 = AbstractC8318Q.f35904n;
                break;
        }
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        switch (this.f9845a) {
            case 0:
                C1740l c1740l = (C1740l) interfaceC1744p;
                c1740l.m3819a(4, false);
                C5642y c5642y = this.f9846b;
                c5642y.m9405K(4);
                c1740l.mo1735F(c5642y.f22535a, 0, 4, false);
                if (c5642y.m9398D() == 1718909296) {
                    c5642y.m9405K(4);
                    c1740l.mo1735F(c5642y.f22535a, 0, 4, false);
                    if (c5642y.m9398D() == 1635150182) {
                    }
                }
                break;
            case 1:
                C1740l c1740l2 = (C1740l) interfaceC1744p;
                c1740l2.m3819a(4, false);
                C5642y c5642y2 = this.f9846b;
                c5642y2.m9405K(4);
                c1740l2.mo1735F(c5642y2.f22535a, 0, 4, false);
                if (c5642y2.m9398D() == 1718909296) {
                    c5642y2.m9405K(4);
                    c1740l2.mo1735F(c5642y2.f22535a, 0, 4, false);
                    if (c5642y2.m9398D() == 1751476579) {
                    }
                }
                break;
            default:
                C5642y c5642y3 = this.f9846b;
                c5642y3.m9405K(4);
                C1740l c1740l3 = (C1740l) interfaceC1744p;
                c1740l3.mo1735F(c5642y3.f22535a, 0, 4, false);
                if (c5642y3.m9398D() == 1380533830) {
                    c1740l3.m3819a(4, false);
                    c5642y3.m9405K(4);
                    c1740l3.mo1735F(c5642y3.f22535a, 0, 4, false);
                    if (c5642y3.m9398D() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        switch (this.f9845a) {
            case 0:
                this.f9847c.mo332i(interfaceC1745q);
                break;
            case 1:
                this.f9847c.mo332i(interfaceC1745q);
                break;
            default:
                this.f9847c.mo332i(interfaceC1745q);
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        switch (this.f9845a) {
        }
        return this.f9847c.mo333m(interfaceC1744p, c1747s);
    }

    /* renamed from: c */
    private final void m5094c() {
    }

    /* renamed from: e */
    private final void m5095e() {
    }

    /* renamed from: g */
    private final void m5096g() {
    }
}
