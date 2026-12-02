package p072I2;

import java.util.List;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p199X1.C5642y;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: I2.E */
/* loaded from: classes3.dex */
public final class C1720E implements InterfaceC1743o {

    /* renamed from: a */
    public final int f6117a;

    /* renamed from: b */
    public final int f6118b;

    /* renamed from: c */
    public final String f6119c;

    /* renamed from: d */
    public int f6120d;

    /* renamed from: e */
    public int f6121e;

    /* renamed from: f */
    public InterfaceC1745q f6122f;

    /* renamed from: g */
    public InterfaceC1724I f6123g;

    public C1720E(int i8, int i9, String str) {
        this.f6117a = i8;
        this.f6118b = i9;
        this.f6119c = str;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        if (j8 == 0 || this.f6121e == 1) {
            this.f6121e = 1;
            this.f6120d = 0;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        int i8 = this.f6118b;
        int i9 = this.f6117a;
        AbstractC3489c.m6426F((i9 == -1 || i8 == -1) ? false : true);
        C5642y c5642y = new C5642y(i8);
        ((C1740l) interfaceC1744p).mo1735F(c5642y.f22535a, 0, i8, false);
        return c5642y.m9402H() == i9;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f6122f = interfaceC1745q;
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(1024, 4);
        this.f6123g = mo233B;
        C4709r c4709r = new C4709r();
        String str = this.f6119c;
        c4709r.f18479l = AbstractC4668T.m7742q(str);
        c4709r.f18480m = AbstractC4668T.m7742q(str);
        AbstractC7166j.m12523q(c4709r, mo233B);
        this.f6122f.mo243i();
        this.f6122f.mo239K(new C1721F());
        this.f6121e = 1;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        int i8 = this.f6121e;
        if (i8 != 1) {
            if (i8 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        InterfaceC1724I interfaceC1724I = this.f6123g;
        interfaceC1724I.getClass();
        int mo293a = interfaceC1724I.mo293a(interfaceC1744p, 1024, true);
        if (mo293a != -1) {
            this.f6120d += mo293a;
            return 0;
        }
        this.f6121e = 2;
        this.f6123g.mo294b(0L, 1, this.f6120d, 0, null);
        this.f6120d = 0;
        return 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
