package p219Z4;

import p117N4.C3172c;
import p195W6.AbstractC5444k;

/* renamed from: Z4.E */
/* loaded from: classes3.dex */
public final class C5801E implements InterfaceC5806J {

    /* renamed from: a */
    public final C3172c f22926a;

    public C5801E(C3172c c3172c) {
        this.f22926a = c3172c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5801E) && AbstractC5444k.m9023c(this.f22926a, ((C5801E) obj).f22926a);
    }

    public final int hashCode() {
        return this.f22926a.hashCode();
    }

    public final String toString() {
        return "Failed(failure=" + this.f22926a + ")";
    }
}
