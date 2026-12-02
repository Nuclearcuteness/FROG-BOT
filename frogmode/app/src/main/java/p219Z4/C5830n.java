package p219Z4;

import p117N4.C3172c;
import p195W6.AbstractC5444k;

/* renamed from: Z4.n */
/* loaded from: classes3.dex */
public final class C5830n implements InterfaceC5833q {

    /* renamed from: a */
    public final C3172c f23010a;

    public C5830n(C3172c c3172c) {
        this.f23010a = c3172c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5830n) && AbstractC5444k.m9023c(this.f23010a, ((C5830n) obj).f23010a);
    }

    public final int hashCode() {
        return this.f23010a.hashCode();
    }

    public final String toString() {
        return "Failed(failure=" + this.f23010a + ")";
    }
}
