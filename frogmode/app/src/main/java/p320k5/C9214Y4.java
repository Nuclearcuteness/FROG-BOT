package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.Y4 */
/* loaded from: classes3.dex */
public final class C9214Y4 {

    /* renamed from: a */
    public final int f38837a;

    /* renamed from: b */
    public final String f38838b;

    /* renamed from: c */
    public final String f38839c;

    /* renamed from: d */
    public final String f38840d;

    public C9214Y4(int i8, String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "name");
        this.f38837a = i8;
        this.f38838b = str;
        this.f38839c = str2;
        this.f38840d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9214Y4)) {
            return false;
        }
        C9214Y4 c9214y4 = (C9214Y4) obj;
        return this.f38837a == c9214y4.f38837a && AbstractC5444k.m9023c(this.f38838b, c9214y4.f38838b) && AbstractC5444k.m9023c(this.f38839c, c9214y4.f38839c) && AbstractC5444k.m9023c(this.f38840d, c9214y4.f38840d);
    }

    public final int hashCode() {
        return this.f38840d.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38837a * 31, 31, this.f38838b), 31, this.f38839c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CastMember(id=");
        sb.append(this.f38837a);
        sb.append(", name=");
        sb.append(this.f38838b);
        sb.append(", character=");
        sb.append(this.f38839c);
        sb.append(", portrait=");
        return AbstractC5147m.m8448s(sb, this.f38840d, ")");
    }
}
