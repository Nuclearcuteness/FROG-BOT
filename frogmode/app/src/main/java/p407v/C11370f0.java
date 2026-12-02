package p407v;

import p195W6.AbstractC5444k;

/* renamed from: v.f0 */
/* loaded from: classes3.dex */
public final class C11370f0 implements InterfaceC11381l {

    /* renamed from: a */
    public final InterfaceC11325B f48259a;

    /* renamed from: b */
    public final long f48260b;

    public C11370f0(InterfaceC11325B interfaceC11325B, long j8) {
        this.f48259a = interfaceC11325B;
        this.f48260b = j8;
    }

    @Override // p407v.InterfaceC11381l
    /* renamed from: a */
    public final InterfaceC11332E0 mo18541a(C11328C0 c11328c0) {
        return new C11372g0(this.f48259a.mo18541a(c11328c0), this.f48260b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11370f0)) {
            return false;
        }
        C11370f0 c11370f0 = (C11370f0) obj;
        return c11370f0.f48260b == this.f48260b && AbstractC5444k.m9023c(c11370f0.f48259a, this.f48259a);
    }

    public final int hashCode() {
        int hashCode = this.f48259a.hashCode() * 31;
        long j8 = this.f48260b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }
}
