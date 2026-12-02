package p069I;

import p244c1.InterfaceC6447b;
import p350o0.C10336f;

/* renamed from: I.e */
/* loaded from: classes.dex */
public final class C1521e implements InterfaceC1518b {

    /* renamed from: a */
    public final float f5358a;

    public C1521e(float f8) {
        this.f5358a = f8;
        if (f8 < 0.0f || f8 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p069I.InterfaceC1518b
    /* renamed from: a */
    public final float mo3264a(long j8, InterfaceC6447b interfaceC6447b) {
        return (this.f5358a / 100.0f) * C10336f.m16554d(j8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1521e) && Float.compare(this.f5358a, ((C1521e) obj).f5358a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f5358a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f5358a + "%)";
    }
}
