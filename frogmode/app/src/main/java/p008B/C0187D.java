package p008B;

import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p295i0.C7728g;

/* renamed from: B.D */
/* loaded from: classes3.dex */
public final class C0187D extends AbstractC4759u {

    /* renamed from: n */
    public final C7728g f655n;

    public C0187D(C7728g c7728g) {
        this.f655n = c7728g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0187D) && AbstractC5444k.m9023c(this.f655n, ((C0187D) obj).f655n);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f655n.f31615a);
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: s */
    public final int mo486s(int i8, EnumC6458m enumC6458m) {
        return this.f655n.mo13354a(0, i8, enumC6458m);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f655n + ')';
    }
}
