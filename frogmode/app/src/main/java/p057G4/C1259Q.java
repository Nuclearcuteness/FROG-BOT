package p057G4;

import p117N4.C3172c;
import p195W6.AbstractC5444k;

/* renamed from: G4.Q */
/* loaded from: classes3.dex */
public final class C1259Q {

    /* renamed from: a */
    public final C3172c f4357a;

    public C1259Q(C3172c c3172c) {
        this.f4357a = c3172c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1259Q) && AbstractC5444k.m9023c(this.f4357a, ((C1259Q) obj).f4357a);
    }

    public final int hashCode() {
        return this.f4357a.hashCode();
    }

    public final String toString() {
        return "PairingFailureAdvice(failure=" + this.f4357a + ")";
    }
}
