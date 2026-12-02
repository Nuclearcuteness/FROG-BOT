package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.I7 */
/* loaded from: classes3.dex */
public final class C9074I7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final String f38035a;

    public C9074I7(String str) {
        AbstractC5444k.m9028h(str, "key");
        this.f38035a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9074I7) && AbstractC5444k.m9023c(this.f38035a, ((C9074I7) obj).f38035a);
    }

    public final int hashCode() {
        return this.f38035a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("SavedMedia(key="), this.f38035a, ")");
    }
}
