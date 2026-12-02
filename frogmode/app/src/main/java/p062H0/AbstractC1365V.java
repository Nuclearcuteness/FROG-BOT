package p062H0;

import java.util.LinkedHashMap;
import p041E6.C0900B;
import p044F0.C0995H;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC1041r;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p244c1.C6454i;
import p244c1.EnumC6458m;

/* renamed from: H0.V */
/* loaded from: classes.dex */
public abstract class AbstractC1365V extends AbstractC1364U implements InterfaceC0996I {

    /* renamed from: B */
    public InterfaceC0998K f4774B;

    /* renamed from: x */
    public final AbstractC1383g0 f4776x;

    /* renamed from: z */
    public LinkedHashMap f4778z;

    /* renamed from: y */
    public long f4777y = 0;

    /* renamed from: A */
    public final C0995H f4773A = new C0995H(this);

    /* renamed from: C */
    public final LinkedHashMap f4775C = new LinkedHashMap();

    public AbstractC1365V(AbstractC1383g0 abstractC1383g0) {
        this.f4776x = abstractC1383g0;
    }

    /* renamed from: y0 */
    public static final void m2951y0(AbstractC1365V abstractC1365V, InterfaceC0998K interfaceC0998K) {
        C0900B c0900b;
        LinkedHashMap linkedHashMap;
        if (interfaceC0998K != null) {
            abstractC1365V.m2121h0(AbstractC3487a.m6332g(interfaceC0998K.mo970k(), interfaceC0998K.mo969d()));
            c0900b = C0900B.f3255a;
        } else {
            c0900b = null;
        }
        if (c0900b == null) {
            abstractC1365V.m2121h0(0L);
        }
        if (!AbstractC5444k.m9023c(abstractC1365V.f4774B, interfaceC0998K) && interfaceC0998K != null && ((((linkedHashMap = abstractC1365V.f4778z) != null && !linkedHashMap.isEmpty()) || !interfaceC0998K.mo971l().isEmpty()) && !AbstractC5444k.m9023c(interfaceC0998K.mo971l(), abstractC1365V.f4778z))) {
            C1357M c1357m = abstractC1365V.f4776x.f4874x.f4652K.f4758s;
            AbstractC5444k.m9025e(c1357m);
            c1357m.f4691D.m2976g();
            LinkedHashMap linkedHashMap2 = abstractC1365V.f4778z;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                abstractC1365V.f4778z = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC0998K.mo971l());
        }
        abstractC1365V.f4774B = interfaceC0998K;
    }

    /* renamed from: A0 */
    public final void m2952A0(long j8) {
        if (!C6454i.m11108b(this.f4777y, j8)) {
            this.f4777y = j8;
            AbstractC1383g0 abstractC1383g0 = this.f4776x;
            C1357M c1357m = abstractC1383g0.f4874x.f4652K.f4758s;
            if (c1357m != null) {
                c1357m.m2917p0();
            }
            AbstractC1364U.m2941w0(abstractC1383g0);
        }
        if (this.f4769t) {
            return;
        }
        m2942o0(new C1403q0(mo2947t0(), this));
    }

    /* renamed from: B0 */
    public final long m2953B0(AbstractC1365V abstractC1365V, boolean z8) {
        long j8 = 0;
        AbstractC1365V abstractC1365V2 = this;
        while (!abstractC1365V2.equals(abstractC1365V)) {
            if (!abstractC1365V2.f4767r || !z8) {
                j8 = C6454i.m11110d(j8, abstractC1365V2.f4777y);
            }
            AbstractC1383g0 abstractC1383g0 = abstractC1365V2.f4776x.f4876z;
            AbstractC5444k.m9025e(abstractC1383g0);
            abstractC1365V2 = abstractC1383g0.mo2824I0();
            AbstractC5444k.m9025e(abstractC1365V2);
        }
        return j8;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f4776x.mo615b();
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: e0 */
    public final void mo2119e0(long j8, float f8, InterfaceC5042c interfaceC5042c) {
        m2952A0(j8);
        if (this.f4768s) {
            return;
        }
        mo2954z0();
    }

    @Override // p044F0.InterfaceC1038o
    public final EnumC6458m getLayoutDirection() {
        return this.f4776x.f4874x.f4647F;
    }

    @Override // p044F0.AbstractC1007U, p044F0.InterfaceC0996I
    /* renamed from: h */
    public final Object mo2102h() {
        return this.f4776x.mo2102h();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f4776x.mo625p();
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: p0 */
    public final AbstractC1364U mo2943p0() {
        AbstractC1383g0 abstractC1383g0 = this.f4776x.f4875y;
        if (abstractC1383g0 != null) {
            return abstractC1383g0.mo2824I0();
        }
        return null;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: q0 */
    public final InterfaceC1041r mo2944q0() {
        return this.f4773A;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: r0 */
    public final boolean mo2945r0() {
        return this.f4774B != null;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: s0 */
    public final C1351G mo2946s0() {
        return this.f4776x.f4874x;
    }

    @Override // p062H0.AbstractC1364U, p044F0.InterfaceC1038o
    /* renamed from: t */
    public final boolean mo1535t() {
        return true;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: t0 */
    public final InterfaceC0998K mo2947t0() {
        InterfaceC0998K interfaceC0998K = this.f4774B;
        if (interfaceC0998K != null) {
            return interfaceC0998K;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: u0 */
    public final AbstractC1364U mo2948u0() {
        AbstractC1383g0 abstractC1383g0 = this.f4776x.f4876z;
        if (abstractC1383g0 != null) {
            return abstractC1383g0.mo2824I0();
        }
        return null;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: v0 */
    public final long mo2949v0() {
        return this.f4777y;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: x0 */
    public final void mo2950x0() {
        mo2119e0(this.f4777y, 0.0f, null);
    }

    /* renamed from: z0 */
    public void mo2954z0() {
        mo2947t0().mo972m();
    }
}
