package p219Z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Z4.o */
/* loaded from: classes3.dex */
public final class C5831o implements InterfaceC5833q {

    /* renamed from: a */
    public final String f23011a;

    /* renamed from: b */
    public final String f23012b;

    public C5831o(String str, String str2) {
        AbstractC5444k.m9028h(str, "tvName");
        AbstractC5444k.m9028h(str2, "serviceLabel");
        this.f23011a = str;
        this.f23012b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5831o)) {
            return false;
        }
        C5831o c5831o = (C5831o) obj;
        return AbstractC5444k.m9023c(this.f23011a, c5831o.f23011a) && AbstractC5444k.m9023c(this.f23012b, c5831o.f23012b);
    }

    public final int hashCode() {
        return this.f23012b.hashCode() + (this.f23011a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Linked(tvName=");
        sb.append(this.f23011a);
        sb.append(", serviceLabel=");
        return AbstractC5147m.m8448s(sb, this.f23012b, ")");
    }
}
