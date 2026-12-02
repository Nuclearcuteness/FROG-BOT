package p219Z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Z4.m */
/* loaded from: classes3.dex */
public final class C5829m implements InterfaceC5833q {

    /* renamed from: a */
    public final String f23009a;

    public C5829m(String str) {
        AbstractC5444k.m9028h(str, "tvName");
        this.f23009a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5829m) && AbstractC5444k.m9023c(this.f23009a, ((C5829m) obj).f23009a);
    }

    public final int hashCode() {
        return this.f23009a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Connecting(tvName="), this.f23009a, ")");
    }
}
