package p062H0;

import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7737p;
import p384s.C10843w;

/* renamed from: H0.o */
/* loaded from: classes.dex */
public abstract class AbstractC1398o extends AbstractC7737p {

    /* renamed from: A */
    public AbstractC7737p f4900A;

    /* renamed from: z */
    public final int f4901z = AbstractC1385h0.m3065f(this);

    /* renamed from: A0 */
    public final void m3085A0(int i8, boolean z8) {
        AbstractC7737p abstractC7737p;
        int i9 = this.f31627o;
        this.f31627o = i8;
        if (i9 != i8) {
            AbstractC7737p abstractC7737p2 = this.f31625m;
            if (abstractC7737p2 == this) {
                this.f31628p = i8;
            }
            if (this.f31637y) {
                AbstractC7737p abstractC7737p3 = this;
                while (abstractC7737p3 != null) {
                    i8 |= abstractC7737p3.f31627o;
                    abstractC7737p3.f31627o = i8;
                    if (abstractC7737p3 == abstractC7737p2) {
                        break;
                    } else {
                        abstractC7737p3 = abstractC7737p3.f31629q;
                    }
                }
                if (z8 && abstractC7737p3 == abstractC7737p2) {
                    i8 = AbstractC1385h0.m3066g(abstractC7737p2);
                    abstractC7737p2.f31627o = i8;
                }
                int i10 = i8 | ((abstractC7737p3 == null || (abstractC7737p = abstractC7737p3.f31630r) == null) ? 0 : abstractC7737p.f31628p);
                while (abstractC7737p3 != null) {
                    i10 |= abstractC7737p3.f31627o;
                    abstractC7737p3.f31628p = i10;
                    abstractC7737p3 = abstractC7737p3.f31629q;
                }
            }
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: o0 */
    public final void mo3086o0() {
        super.mo3086o0();
        for (AbstractC7737p abstractC7737p = this.f4900A; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            abstractC7737p.mo3092x0(this.f31632t);
            if (!abstractC7737p.f31637y) {
                abstractC7737p.mo3086o0();
            }
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: p0 */
    public final void mo3087p0() {
        for (AbstractC7737p abstractC7737p = this.f4900A; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            abstractC7737p.mo3087p0();
        }
        super.mo3087p0();
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: t0 */
    public final void mo3088t0() {
        super.mo3088t0();
        for (AbstractC7737p abstractC7737p = this.f4900A; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            abstractC7737p.mo3088t0();
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: u0 */
    public final void mo3089u0() {
        for (AbstractC7737p abstractC7737p = this.f4900A; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            abstractC7737p.mo3089u0();
        }
        super.mo3089u0();
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: v0 */
    public final void mo3090v0() {
        super.mo3090v0();
        for (AbstractC7737p abstractC7737p = this.f4900A; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            abstractC7737p.mo3090v0();
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: w0 */
    public final void mo3091w0(AbstractC7737p abstractC7737p) {
        this.f31625m = abstractC7737p;
        for (AbstractC7737p abstractC7737p2 = this.f4900A; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31630r) {
            abstractC7737p2.mo3091w0(abstractC7737p);
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: x0 */
    public final void mo3092x0(AbstractC1383g0 abstractC1383g0) {
        this.f31632t = abstractC1383g0;
        for (AbstractC7737p abstractC7737p = this.f4900A; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            abstractC7737p.mo3092x0(abstractC1383g0);
        }
    }

    /* renamed from: y0 */
    public final void m3093y0(InterfaceC1396n interfaceC1396n) {
        AbstractC7737p abstractC7737p = ((AbstractC7737p) interfaceC1396n).f31625m;
        if (abstractC7737p != interfaceC1396n) {
            AbstractC7737p abstractC7737p2 = interfaceC1396n instanceof AbstractC7737p ? (AbstractC7737p) interfaceC1396n : null;
            AbstractC7737p abstractC7737p3 = abstractC7737p2 != null ? abstractC7737p2.f31629q : null;
            if (abstractC7737p != this.f31625m || !AbstractC5444k.m9023c(abstractC7737p3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (abstractC7737p.f31637y) {
            AbstractC5779a.m9577U("Cannot delegate to an already attached node");
            throw null;
        }
        abstractC7737p.mo3091w0(this.f31625m);
        int i8 = this.f31627o;
        int m3066g = AbstractC1385h0.m3066g(abstractC7737p);
        abstractC7737p.f31627o = m3066g;
        int i9 = this.f31627o;
        int i10 = m3066g & 2;
        if (i10 != 0 && (i9 & 2) != 0 && !(this instanceof InterfaceC1418y)) {
            AbstractC5779a.m9577U("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + abstractC7737p);
            throw null;
        }
        abstractC7737p.f31630r = this.f4900A;
        this.f4900A = abstractC7737p;
        abstractC7737p.f31629q = this;
        m3085A0(m3066g | i9, false);
        if (this.f31637y) {
            if (i10 == 0 || (i8 & 2) != 0) {
                mo3092x0(this.f31632t);
            } else {
                C1373b0 c1373b0 = AbstractC1382g.m3016q(this).f4651J;
                this.f31625m.mo3092x0(null);
                c1373b0.m2991k();
            }
            abstractC7737p.mo3086o0();
            abstractC7737p.mo3089u0();
            AbstractC1385h0.m3060a(abstractC7737p);
        }
    }

    /* renamed from: z0 */
    public final void m3094z0(InterfaceC1396n interfaceC1396n) {
        AbstractC7737p abstractC7737p = null;
        for (AbstractC7737p abstractC7737p2 = this.f4900A; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31630r) {
            if (abstractC7737p2 == interfaceC1396n) {
                boolean z8 = abstractC7737p2.f31637y;
                if (z8) {
                    C10843w c10843w = AbstractC1385h0.f4879a;
                    if (!z8) {
                        AbstractC5779a.m9577U("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    AbstractC1385h0.m3061b(abstractC7737p2, -1, 2);
                    abstractC7737p2.mo3090v0();
                    abstractC7737p2.mo3087p0();
                }
                abstractC7737p2.mo3091w0(abstractC7737p2);
                abstractC7737p2.f31628p = 0;
                if (abstractC7737p == null) {
                    this.f4900A = abstractC7737p2.f31630r;
                } else {
                    abstractC7737p.f31630r = abstractC7737p2.f31630r;
                }
                abstractC7737p2.f31630r = null;
                abstractC7737p2.f31629q = null;
                int i8 = this.f31627o;
                int m3066g = AbstractC1385h0.m3066g(this);
                m3085A0(m3066g, true);
                if (this.f31637y && (i8 & 2) != 0 && (m3066g & 2) == 0) {
                    C1373b0 c1373b0 = AbstractC1382g.m3016q(this).f4651J;
                    this.f31625m.mo3092x0(null);
                    c1373b0.m2991k();
                    return;
                }
                return;
            }
            abstractC7737p = abstractC7737p2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC1396n).toString());
    }
}
