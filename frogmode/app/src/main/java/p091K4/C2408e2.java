package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.e2 */
/* loaded from: classes3.dex */
public final class C2408e2 {

    /* renamed from: a */
    public final String f8719a;

    /* renamed from: b */
    public final String f8720b;

    public C2408e2(String str, String str2) {
        this.f8719a = str;
        this.f8720b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2408e2)) {
            return false;
        }
        C2408e2 c2408e2 = (C2408e2) obj;
        return AbstractC5444k.m9023c(this.f8719a, c2408e2.f8719a) && AbstractC5444k.m9023c(this.f8720b, c2408e2.f8720b);
    }

    public final int hashCode() {
        return this.f8720b.hashCode() + (this.f8719a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mirror(label=");
        sb.append(this.f8719a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f8720b, ")");
    }
}
