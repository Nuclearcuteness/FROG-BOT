package p026D;

import java.util.ArrayList;
import p181V1.AbstractC4881d;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;

/* renamed from: D.b */
/* loaded from: classes3.dex */
public final class C0494b implements InterfaceC0497e {

    /* renamed from: a */
    public final float f1759a;

    public C0494b(float f8) {
        this.f1759a = f8;
        if (Float.compare(f8, 0) > 0) {
            return;
        }
        throw new IllegalArgumentException(("Provided min size " + ((Object) C6450e.m11068c(f8)) + " should be larger than zero.").toString());
    }

    @Override // p026D.InterfaceC0497e
    /* renamed from: a */
    public final ArrayList mo1267a(InterfaceC6447b interfaceC6447b, int i8, int i9) {
        return AbstractC4881d.m8099d(i8, Math.max((i8 + i9) / (interfaceC6447b.mo611N(this.f1759a) + i9), 1), i9);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0494b) {
            return C6450e.m11067b(this.f1759a, ((C0494b) obj).f1759a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f1759a);
    }
}
