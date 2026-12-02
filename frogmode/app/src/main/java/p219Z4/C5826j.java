package p219Z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Z4.j */
/* loaded from: classes3.dex */
public final class C5826j implements InterfaceC5833q {

    /* renamed from: a */
    public final String f23004a;

    /* renamed from: b */
    public final String f23005b;

    public C5826j(String str, String str2) {
        AbstractC5444k.m9028h(str2, "service");
        this.f23004a = str;
        this.f23005b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5826j)) {
            return false;
        }
        C5826j c5826j = (C5826j) obj;
        return AbstractC5444k.m9023c(this.f23004a, c5826j.f23004a) && AbstractC5444k.m9023c(this.f23005b, c5826j.f23005b);
    }

    public final int hashCode() {
        return this.f23005b.hashCode() + (this.f23004a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Authorizing(authorizeUrl=");
        sb.append(this.f23004a);
        sb.append(", service=");
        return AbstractC5147m.m8448s(sb, this.f23005b, ")");
    }
}
