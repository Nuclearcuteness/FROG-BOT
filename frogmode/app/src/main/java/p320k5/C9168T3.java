package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.T3 */
/* loaded from: classes3.dex */
public final class C9168T3 {

    /* renamed from: a */
    public final String f38559a;

    /* renamed from: b */
    public final String f38560b;

    /* renamed from: c */
    public final String f38561c;

    /* renamed from: d */
    public final String f38562d;

    public C9168T3(String str, String str2, String str3, String str4) {
        AbstractC5444k.m9028h(str, "name");
        this.f38559a = str;
        this.f38560b = str2;
        this.f38561c = str3;
        this.f38562d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9168T3)) {
            return false;
        }
        C9168T3 c9168t3 = (C9168T3) obj;
        return AbstractC5444k.m9023c(this.f38559a, c9168t3.f38559a) && AbstractC5444k.m9023c(this.f38560b, c9168t3.f38560b) && AbstractC5444k.m9023c(this.f38561c, c9168t3.f38561c) && AbstractC5444k.m9023c(this.f38562d, c9168t3.f38562d);
    }

    public final int hashCode() {
        return this.f38562d.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38559a.hashCode() * 31, 31, this.f38560b), 31, this.f38561c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("M3uMetadata(name=");
        sb.append(this.f38559a);
        sb.append(", logo=");
        sb.append(this.f38560b);
        sb.append(", guideId=");
        sb.append(this.f38561c);
        sb.append(", group=");
        return AbstractC5147m.m8448s(sb, this.f38562d, ")");
    }
}
