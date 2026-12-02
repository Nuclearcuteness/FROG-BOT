package p407v;

import p195W6.AbstractC5444k;

/* renamed from: v.I0 */
/* loaded from: classes.dex */
public final class C11340I0 {

    /* renamed from: a */
    public final AbstractC11393r f48106a;

    /* renamed from: b */
    public final InterfaceC11409z f48107b;

    public C11340I0(AbstractC11393r abstractC11393r, InterfaceC11409z interfaceC11409z) {
        this.f48106a = abstractC11393r;
        this.f48107b = interfaceC11409z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11340I0)) {
            return false;
        }
        C11340I0 c11340i0 = (C11340I0) obj;
        return AbstractC5444k.m9023c(this.f48106a, c11340i0.f48106a) && AbstractC5444k.m9023c(this.f48107b, c11340i0.f48107b);
    }

    public final int hashCode() {
        return (this.f48107b.hashCode() + (this.f48106a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f48106a + ", easing=" + this.f48107b + ", arcMode=ArcMode(value=0))";
    }
}
