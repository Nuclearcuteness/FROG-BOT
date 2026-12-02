package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.E7 */
/* loaded from: classes3.dex */
public final class C9038E7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final int f37817a;

    /* renamed from: b */
    public final String f37818b;

    /* renamed from: c */
    public final String f37819c;

    public C9038E7(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "name");
        this.f37817a = i8;
        this.f37818b = str;
        this.f37819c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9038E7)) {
            return false;
        }
        C9038E7 c9038e7 = (C9038E7) obj;
        return this.f37817a == c9038e7.f37817a && AbstractC5444k.m9023c(this.f37818b, c9038e7.f37818b) && AbstractC5444k.m9023c(this.f37819c, c9038e7.f37819c);
    }

    public final int hashCode() {
        return this.f37819c.hashCode() + AbstractC0203L.m503d(this.f37817a * 31, 31, this.f37818b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Person(id=");
        sb.append(this.f37817a);
        sb.append(", name=");
        sb.append(this.f37818b);
        sb.append(", portrait=");
        return AbstractC5147m.m8448s(sb, this.f37819c, ")");
    }
}
