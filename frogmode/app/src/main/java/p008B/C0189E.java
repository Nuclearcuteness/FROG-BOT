package p008B;

import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p295i0.C7729h;

/* renamed from: B.E */
/* loaded from: classes3.dex */
public final class C0189E extends AbstractC4759u {

    /* renamed from: n */
    public final C7729h f658n;

    public C0189E(C7729h c7729h) {
        this.f658n = c7729h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0189E) && AbstractC5444k.m9023c(this.f658n, ((C0189E) obj).f658n);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f658n.f31616a);
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: s */
    public final int mo486s(int i8, EnumC6458m enumC6458m) {
        return this.f658n.m13356a(0, i8);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.f658n + ')';
    }
}
