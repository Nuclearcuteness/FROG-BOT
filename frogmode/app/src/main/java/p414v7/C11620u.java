package p414v7;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.C0916o;
import p041E6.C0919r;
import p050F6.AbstractC1147p;
import p159S4.C4140d0;
import p195W6.AbstractC5444k;
import p259d7.C6906q;
import p316k1.AbstractC8970b;
import p398t7.C11144h;
import p442z0.AbstractC12295c;

/* renamed from: v7.u */
/* loaded from: classes3.dex */
public final class C11620u extends C11574S {

    /* renamed from: l */
    public final C11144h f49277l;

    /* renamed from: m */
    public final C0916o f49278m;

    public C11620u(String str, int i8) {
        super(str, null, i8);
        this.f49277l = C11144h.f47444f;
        this.f49278m = AbstractC12295c.m19507B(new C4140d0(i8, str, this));
    }

    @Override // p414v7.C11574S, kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public final AbstractC8970b mo15776c() {
        return this.f49277l;
    }

    @Override // p414v7.C11574S
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        if (serialDescriptor.mo15776c() != C11144h.f47444f) {
            return false;
        }
        return this.f49196a.equals(serialDescriptor.mo15775b()) && AbstractC5444k.m9023c(AbstractC11572P.m18851b(this), AbstractC11572P.m18851b(serialDescriptor));
    }

    @Override // p414v7.C11574S
    public final int hashCode() {
        int hashCode = this.f49196a.hashCode();
        C0919r c0919r = new C0919r(this);
        int i8 = 1;
        while (c0919r.hasNext()) {
            int i9 = i8 * 31;
            String str = (String) c0919r.next();
            i8 = i9 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i8;
    }

    @Override // p414v7.C11574S, kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public final SerialDescriptor mo15783k(int i8) {
        return ((SerialDescriptor[]) this.f49278m.getValue())[i8];
    }

    @Override // p414v7.C11574S
    public final String toString() {
        return AbstractC1147p.m2306R0(new C6906q(1, this), ", ", this.f49196a.concat("("), ")", 0, null, null, 56);
    }
}
