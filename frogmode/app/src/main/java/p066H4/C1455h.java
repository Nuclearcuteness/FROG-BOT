package p066H4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: H4.h */
/* loaded from: classes3.dex */
public final class C1455h implements InterfaceC1459l {

    /* renamed from: a */
    public final String f5091a;

    public C1455h(String str) {
        AbstractC5444k.m9028h(str, "message");
        this.f5091a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1455h) && AbstractC5444k.m9023c(this.f5091a, ((C1455h) obj).f5091a);
    }

    public final int hashCode() {
        return this.f5091a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Failed(message="), this.f5091a, ")");
    }
}
