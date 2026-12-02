package p066H4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: H4.i */
/* loaded from: classes3.dex */
public final class C1456i implements InterfaceC1459l {

    /* renamed from: a */
    public final String f5092a;

    public C1456i(String str) {
        this.f5092a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1456i) && AbstractC5444k.m9023c(this.f5092a, ((C1456i) obj).f5092a);
    }

    public final int hashCode() {
        return this.f5092a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Received(url="), this.f5092a, ")");
    }
}
