package p202X4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: X4.d */
/* loaded from: classes3.dex */
public final class C5658d implements InterfaceC5659e {

    /* renamed from: a */
    public final String f22569a;

    public C5658d(String str) {
        AbstractC5444k.m9028h(str, "why");
        this.f22569a = str;
    }

    /* renamed from: a */
    public final String m9456a() {
        return this.f22569a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5658d) && AbstractC5444k.m9023c(this.f22569a, ((C5658d) obj).f22569a);
    }

    public final int hashCode() {
        return this.f22569a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Refused(why="), this.f22569a, ")");
    }
}
