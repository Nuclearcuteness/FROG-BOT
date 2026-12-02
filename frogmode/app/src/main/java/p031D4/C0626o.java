package p031D4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: D4.o */
/* loaded from: classes3.dex */
public final class C0626o implements InterfaceC0627p {

    /* renamed from: a */
    public final String f2228a;

    public C0626o(String str) {
        this.f2228a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0626o) && AbstractC5444k.m9023c(this.f2228a, ((C0626o) obj).f2228a);
    }

    public final int hashCode() {
        return this.f2228a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Text(text="), this.f2228a, ")");
    }
}
