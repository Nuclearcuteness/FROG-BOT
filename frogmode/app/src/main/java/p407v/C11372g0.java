package p407v;

import p195W6.AbstractC5444k;

/* renamed from: v.g0 */
/* loaded from: classes3.dex */
public final class C11372g0 implements InterfaceC11332E0 {

    /* renamed from: m */
    public final InterfaceC11332E0 f48263m;

    /* renamed from: n */
    public final long f48264n;

    public C11372g0(InterfaceC11332E0 interfaceC11332E0, long j8) {
        this.f48263m = interfaceC11332E0;
        this.f48264n = j8;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: B */
    public final AbstractC11393r mo711B(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return mo716H(mo746y(abstractC11393r, abstractC11393r2, abstractC11393r3), abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: H */
    public final AbstractC11393r mo716H(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        long j9 = this.f48264n;
        return j8 < j9 ? abstractC11393r3 : this.f48263m.mo716H(j8 - j9, abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: b */
    public final boolean mo726b() {
        return this.f48263m.mo726b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11372g0)) {
            return false;
        }
        C11372g0 c11372g0 = (C11372g0) obj;
        return c11372g0.f48264n == this.f48264n && AbstractC5444k.m9023c(c11372g0.f48263m, this.f48263m);
    }

    public final int hashCode() {
        int hashCode = this.f48263m.hashCode() * 31;
        long j8 = this.f48264n;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: n */
    public final AbstractC11393r mo736n(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        long j9 = this.f48264n;
        return j8 < j9 ? abstractC11393r : this.f48263m.mo736n(j8 - j9, abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: y */
    public final long mo746y(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return this.f48263m.mo746y(abstractC11393r, abstractC11393r2, abstractC11393r3) + this.f48264n;
    }
}
