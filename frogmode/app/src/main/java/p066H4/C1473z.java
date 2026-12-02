package p066H4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: H4.z */
/* loaded from: classes3.dex */
public final class C1473z implements InterfaceC1439A {

    /* renamed from: a */
    public final String f5147a;

    public C1473z(String str) {
        this.f5147a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1473z) && AbstractC5444k.m9023c(this.f5147a, ((C1473z) obj).f5147a);
    }

    public final int hashCode() {
        return this.f5147a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Saved(url="), this.f5147a, ")");
    }
}
