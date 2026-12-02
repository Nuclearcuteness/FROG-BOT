package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.B7 */
/* loaded from: classes3.dex */
public final class C9011B7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final String f37729a;

    public C9011B7(String str) {
        AbstractC5444k.m9028h(str, "url");
        this.f37729a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9011B7) && AbstractC5444k.m9023c(this.f37729a, ((C9011B7) obj).f37729a);
    }

    public final int hashCode() {
        return this.f37729a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("DirectMedia(url="), this.f37729a, ")");
    }
}
