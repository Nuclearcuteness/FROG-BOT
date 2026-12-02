package p210Y3;

import p188W.AbstractC5147m;

/* renamed from: Y3.b */
/* loaded from: classes3.dex */
public final class C5745b extends AbstractC5746c {

    /* renamed from: a */
    public final int f22755a;

    public C5745b(int i8) {
        this.f22755a = i8;
    }

    /* renamed from: a */
    public final int m9547a() {
        return this.f22755a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5745b) && this.f22755a == ((C5745b) obj).f22755a;
    }

    public final int hashCode() {
        return this.f22755a;
    }

    public final String toString() {
        return AbstractC5147m.m8446q(new StringBuilder("ConstraintsNotMet(reason="), this.f22755a, ')');
    }
}
