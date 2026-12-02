package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.w3 */
/* loaded from: classes3.dex */
public final class C9441w3 {

    /* renamed from: a */
    public final String f39866a;

    /* renamed from: b */
    public final String f39867b;

    public C9441w3(String str, String str2) {
        this.f39866a = str;
        this.f39867b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9441w3)) {
            return false;
        }
        C9441w3 c9441w3 = (C9441w3) obj;
        return AbstractC5444k.m9023c(this.f39866a, c9441w3.f39866a) && AbstractC5444k.m9023c(this.f39867b, c9441w3.f39867b);
    }

    public final int hashCode() {
        return this.f39867b.hashCode() + (this.f39866a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Document(text=");
        sb.append(this.f39866a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f39867b, ")");
    }
}
