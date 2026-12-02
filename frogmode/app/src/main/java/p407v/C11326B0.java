package p407v;

import p068H7.C1486B;
import p195W6.AbstractC5444k;

/* renamed from: v.B0 */
/* loaded from: classes.dex */
public final class C11326B0 implements InterfaceC11407y {

    /* renamed from: a */
    public final int f48063a;

    /* renamed from: b */
    public final int f48064b;

    /* renamed from: c */
    public final InterfaceC11409z f48065c;

    public C11326B0(int i8, InterfaceC11409z interfaceC11409z, int i9) {
        this((i9 & 1) != 0 ? 300 : i8, 0, (i9 & 4) != 0 ? AbstractC11323A.f48058a : interfaceC11409z);
    }

    @Override // p407v.InterfaceC11381l
    /* renamed from: a */
    public final InterfaceC11332E0 mo18541a(C11328C0 c11328c0) {
        return new C1486B(this.f48063a, this.f48064b, this.f48065c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11326B0) {
            C11326B0 c11326b0 = (C11326B0) obj;
            if (c11326b0.f48063a == this.f48063a && c11326b0.f48064b == this.f48064b && AbstractC5444k.m9023c(c11326b0.f48065c, this.f48065c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f48065c.hashCode() + (this.f48063a * 31)) * 31) + this.f48064b;
    }

    @Override // p407v.InterfaceC11407y, p407v.InterfaceC11381l
    /* renamed from: a */
    public final InterfaceC11334F0 mo18541a(C11328C0 c11328c0) {
        return new C1486B(this.f48063a, this.f48064b, this.f48065c);
    }

    public C11326B0(int i8, int i9, InterfaceC11409z interfaceC11409z) {
        this.f48063a = i8;
        this.f48064b = i9;
        this.f48065c = interfaceC11409z;
    }
}
