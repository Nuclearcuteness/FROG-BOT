package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.n0 */
/* loaded from: classes3.dex */
public final class C9357n0 {

    /* renamed from: a */
    public final String f39453a;

    /* renamed from: b */
    public final String f39454b;

    /* renamed from: c */
    public final EnumC9348m0 f39455c;

    /* renamed from: d */
    public final String f39456d;

    public C9357n0(String str, String str2, EnumC9348m0 enumC9348m0, String str3) {
        this.f39453a = str;
        this.f39454b = str2;
        this.f39455c = enumC9348m0;
        this.f39456d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9357n0)) {
            return false;
        }
        C9357n0 c9357n0 = (C9357n0) obj;
        return AbstractC5444k.m9023c(this.f39453a, c9357n0.f39453a) && AbstractC5444k.m9023c(this.f39454b, c9357n0.f39454b) && this.f39455c == c9357n0.f39455c && AbstractC5444k.m9023c(this.f39456d, c9357n0.f39456d);
    }

    public final int hashCode() {
        return this.f39456d.hashCode() + ((this.f39455c.hashCode() + AbstractC0203L.m503d(this.f39453a.hashCode() * 31, 31, this.f39454b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Definition(id=");
        sb.append(this.f39453a);
        sb.append(", name=");
        sb.append(this.f39454b);
        sb.append(", section=");
        sb.append(this.f39455c);
        sb.append(", description=");
        return AbstractC5147m.m8448s(sb, this.f39456d, ")");
    }
}
