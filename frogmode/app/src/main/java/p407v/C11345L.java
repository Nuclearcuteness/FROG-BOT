package p407v;

import p195W6.AbstractC5444k;

/* renamed from: v.L */
/* loaded from: classes.dex */
public final class C11345L {

    /* renamed from: a */
    public final Float f48130a;

    /* renamed from: b */
    public InterfaceC11409z f48131b;

    public C11345L(Float f8, InterfaceC11409z interfaceC11409z) {
        this.f48130a = f8;
        this.f48131b = interfaceC11409z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11345L)) {
            return false;
        }
        C11345L c11345l = (C11345L) obj;
        return c11345l.f48130a.equals(this.f48130a) && AbstractC5444k.m9023c(c11345l.f48131b, this.f48131b);
    }

    public final int hashCode() {
        return this.f48131b.hashCode() + (this.f48130a.hashCode() * 961);
    }
}
