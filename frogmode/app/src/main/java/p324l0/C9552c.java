package p324l0;

import p004A3.C0139m;
import p062H0.AbstractC1382g;
import p062H0.InterfaceC1396n;
import p062H0.InterfaceC1415w0;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p295i0.AbstractC7737p;

/* renamed from: l0.c */
/* loaded from: classes.dex */
public final class C9552c extends AbstractC7737p implements InterfaceC1415w0, InterfaceC1396n {

    /* renamed from: z */
    public C9552c f40266z;

    /* renamed from: A0 */
    public final void m15827A0(C5179E c5179e) {
        C9552c c9552c = this.f40266z;
        if (c9552c != null) {
            c9552c.m15827A0(c5179e);
        }
        this.f40266z = null;
    }

    /* renamed from: B0 */
    public final void m15828B0(C5179E c5179e) {
        InterfaceC1415w0 interfaceC1415w0;
        C9552c c9552c;
        C9552c c9552c2 = this.f40266z;
        if (c9552c2 == null || !AbstractC6463r.m11199s(c9552c2, AbstractC6513v.m11398C(c5179e))) {
            if (this.f31625m.f31637y) {
                C5457x c5457x = new C5457x();
                AbstractC1382g.m3020u(this, new C0139m(c5457x, this, c5179e, 10));
                interfaceC1415w0 = (InterfaceC1415w0) c5457x.f22113m;
            } else {
                interfaceC1415w0 = null;
            }
            c9552c = (C9552c) interfaceC1415w0;
        } else {
            c9552c = c9552c2;
        }
        if (c9552c != null && c9552c2 == null) {
            AbstractC6463r.m11200t(c9552c, c5179e);
        } else if (c9552c == null && c9552c2 != null) {
            c9552c2.m15827A0(c5179e);
        } else if (!AbstractC5444k.m9023c(c9552c, c9552c2)) {
            if (c9552c != null) {
                AbstractC6463r.m11200t(c9552c, c5179e);
            }
            if (c9552c2 != null) {
                c9552c2.m15827A0(c5179e);
            }
        } else if (c9552c != null) {
            c9552c.m15828B0(c5179e);
        }
        this.f40266z = c9552c;
    }

    /* renamed from: C0 */
    public final void m15829C0(C5179E c5179e) {
        C9552c c9552c = this.f40266z;
        if (c9552c != null) {
            c9552c.m15829C0(c5179e);
        }
    }

    @Override // p062H0.InterfaceC1415w0
    /* renamed from: q */
    public final Object mo19q() {
        return C9551b.f40265a;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        this.f40266z = null;
    }

    /* renamed from: y0 */
    public final boolean m15830y0(C5179E c5179e) {
        C9552c c9552c = this.f40266z;
        if (c9552c == null) {
            return false;
        }
        return c9552c.m15830y0(c5179e);
    }

    /* renamed from: z0 */
    public final void m15831z0(C5179E c5179e) {
        C9552c c9552c = this.f40266z;
        if (c9552c != null) {
            c9552c.m15831z0(c5179e);
        }
    }
}
