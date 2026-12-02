package p446z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: z4.W */
/* loaded from: classes3.dex */
public final class C12426W implements InterfaceC12431a0 {

    /* renamed from: a */
    public final String f52416a;

    public C12426W(String str) {
        this.f52416a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12426W) && AbstractC5444k.m9023c(this.f52416a, ((C12426W) obj).f52416a);
    }

    public final int hashCode() {
        String str = this.f52416a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Connected(username="), this.f52416a, ")");
    }
}
