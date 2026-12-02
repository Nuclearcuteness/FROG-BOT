package p188W;

import p195W6.AbstractC5444k;

/* renamed from: W.W0 */
/* loaded from: classes.dex */
public final class C5117W0 implements InterfaceC5119X0 {

    /* renamed from: a */
    public final Object f20653a;

    public C5117W0(Object obj) {
        this.f20653a = obj;
    }

    @Override // p188W.InterfaceC5119X0
    /* renamed from: a */
    public final Object mo8311a(InterfaceC5142j0 interfaceC5142j0) {
        return this.f20653a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5117W0) && AbstractC5444k.m9023c(this.f20653a, ((C5117W0) obj).f20653a);
    }

    public final int hashCode() {
        Object obj = this.f20653a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f20653a + ')';
    }
}
