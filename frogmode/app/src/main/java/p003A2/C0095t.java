package p003A2;

import java.util.List;
import p072I2.C1720E;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p139Q2.C3652a;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: A2.t */
/* loaded from: classes3.dex */
public final class C0095t implements InterfaceC1743o {

    /* renamed from: a */
    public final /* synthetic */ int f346a = 1;

    /* renamed from: b */
    public final Object f347b;

    public C0095t(int i8) {
        if ((i8 & 1) != 0) {
            this.f347b = new C1720E(65496, 2, "image/jpeg");
        } else {
            this.f347b = new C3652a();
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
        switch (this.f346a) {
            case 0:
                break;
            default:
                ((InterfaceC1743o) this.f347b).mo327a();
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        switch (this.f346a) {
            case 0:
                break;
            default:
                ((InterfaceC1743o) this.f347b).mo328b(j8, j9);
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        int i8 = this.f346a;
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        switch (this.f346a) {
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
        switch (this.f346a) {
            case 0:
                return true;
            default:
                return ((InterfaceC1743o) this.f347b).mo331h(interfaceC1744p);
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        switch (this.f346a) {
            case 0:
                InterfaceC1724I mo233B = interfaceC1745q.mo233B(0, 3);
                interfaceC1745q.mo239K(new C1748t(-9223372036854775807L));
                interfaceC1745q.mo243i();
                C4711s c4711s = (C4711s) this.f347b;
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18480m = AbstractC4668T.m7742q("text/x-unknown");
                m7810a.f18477j = c4711s.f18564n;
                AbstractC7166j.m12523q(m7810a, mo233B);
                break;
            default:
                ((InterfaceC1743o) this.f347b).mo332i(interfaceC1745q);
                break;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        switch (this.f346a) {
            case 0:
                return ((C1740l) interfaceC1744p).m3823e(Integer.MAX_VALUE) == -1 ? -1 : 0;
            default:
                return ((InterfaceC1743o) this.f347b).mo333m(interfaceC1744p, c1747s);
        }
    }

    public C0095t(C4711s c4711s) {
        this.f347b = c4711s;
    }

    /* renamed from: c */
    private final void m325c() {
    }

    /* renamed from: e */
    private final void m326e(long j8, long j9) {
    }
}
