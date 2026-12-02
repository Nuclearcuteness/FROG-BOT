package p446z4;

import p117N4.C3172c;
import p195W6.AbstractC5444k;

/* renamed from: z4.X */
/* loaded from: classes3.dex */
public final class C12427X implements InterfaceC12431a0 {

    /* renamed from: a */
    public final C3172c f52417a;

    public C12427X(C3172c c3172c) {
        this.f52417a = c3172c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12427X) && AbstractC5444k.m9023c(this.f52417a, ((C12427X) obj).f52417a);
    }

    public final int hashCode() {
        return this.f52417a.hashCode();
    }

    public final String toString() {
        return "Failed(failure=" + this.f52417a + ")";
    }
}
