package p109M4;

import p195W6.AbstractC5444k;

/* renamed from: M4.r */
/* loaded from: classes.dex */
public final class C3064r implements InterfaceC3066s {

    /* renamed from: a */
    public final C3052l f11045a;

    public C3064r(C3052l c3052l) {
        this.f11045a = c3052l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3064r) && AbstractC5444k.m9023c(this.f11045a, ((C3064r) obj).f11045a);
    }

    public final int hashCode() {
        return this.f11045a.hashCode();
    }

    public final String toString() {
        return "WriteEvent(event=" + this.f11045a + ")";
    }
}
