package p133P4;

import p117N4.C3172c;
import p195W6.AbstractC5444k;

/* renamed from: P4.t */
/* loaded from: classes.dex */
public final class C3529t implements InterfaceC3532w {

    /* renamed from: a */
    public final C3172c f12818a;

    public C3529t(C3172c c3172c) {
        this.f12818a = c3172c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3529t) && AbstractC5444k.m9023c(this.f12818a, ((C3529t) obj).f12818a);
    }

    public final int hashCode() {
        return this.f12818a.hashCode();
    }

    public final String toString() {
        return "Error(failure=" + this.f12818a + ")";
    }
}
