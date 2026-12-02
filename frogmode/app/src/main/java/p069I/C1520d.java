package p069I;

import p244c1.C6450e;
import p244c1.InterfaceC6447b;

/* renamed from: I.d */
/* loaded from: classes.dex */
public final class C1520d implements InterfaceC1518b {

    /* renamed from: a */
    public final float f5357a;

    public C1520d(float f8) {
        this.f5357a = f8;
    }

    @Override // p069I.InterfaceC1518b
    /* renamed from: a */
    public final float mo3264a(long j8, InterfaceC6447b interfaceC6447b) {
        return interfaceC6447b.mo627y(this.f5357a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1520d) && C6450e.m11067b(this.f5357a, ((C1520d) obj).f5357a);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f5357a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f5357a + ".dp)";
    }
}
