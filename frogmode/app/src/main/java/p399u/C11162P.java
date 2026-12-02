package p399u;

import p195W6.AbstractC5444k;
import p407v.InterfaceC11325B;

/* renamed from: u.P */
/* loaded from: classes.dex */
public final class C11162P {

    /* renamed from: a */
    public final InterfaceC11325B f47505a;

    public C11162P(InterfaceC11325B interfaceC11325B) {
        this.f47505a = interfaceC11325B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11162P)) {
            return false;
        }
        C11162P c11162p = (C11162P) obj;
        c11162p.getClass();
        return Float.compare(0.0f, 0.0f) == 0 && AbstractC5444k.m9023c(this.f47505a, c11162p.f47505a);
    }

    public final int hashCode() {
        return this.f47505a.hashCode() + (Float.floatToIntBits(0.0f) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f47505a + ')';
    }
}
