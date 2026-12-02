package p219Z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Z4.l */
/* loaded from: classes3.dex */
public final class C5828l implements InterfaceC5833q {

    /* renamed from: a */
    public final String f23007a;

    /* renamed from: b */
    public final String f23008b;

    public C5828l(String str, String str2) {
        AbstractC5444k.m9028h(str, "code");
        AbstractC5444k.m9028h(str2, "tvName");
        this.f23007a = str;
        this.f23008b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5828l)) {
            return false;
        }
        C5828l c5828l = (C5828l) obj;
        return AbstractC5444k.m9023c(this.f23007a, c5828l.f23007a) && AbstractC5444k.m9023c(this.f23008b, c5828l.f23008b);
    }

    public final int hashCode() {
        return this.f23008b.hashCode() + (this.f23007a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Confirm(code=");
        sb.append(this.f23007a);
        sb.append(", tvName=");
        return AbstractC5147m.m8448s(sb, this.f23008b, ")");
    }
}
