package p219Z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Z4.F */
/* loaded from: classes3.dex */
public final class C5802F implements InterfaceC5806J {

    /* renamed from: a */
    public final String f22927a;

    public C5802F(String str) {
        AbstractC5444k.m9028h(str, "serviceLabel");
        this.f22927a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5802F) && AbstractC5444k.m9023c(this.f22927a, ((C5802F) obj).f22927a);
    }

    public final int hashCode() {
        return this.f22927a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Linked(serviceLabel="), this.f22927a, ")");
    }
}
