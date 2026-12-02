package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.p */
/* loaded from: classes3.dex */
public final class C9374p {

    /* renamed from: a */
    public final String f39559a;

    /* renamed from: b */
    public final String f39560b;

    public C9374p(String str, String str2) {
        this.f39559a = str;
        this.f39560b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9374p)) {
            return false;
        }
        C9374p c9374p = (C9374p) obj;
        return AbstractC5444k.m9023c(this.f39559a, c9374p.f39559a) && AbstractC5444k.m9023c(this.f39560b, c9374p.f39560b);
    }

    public final int hashCode() {
        return this.f39560b.hashCode() + (this.f39559a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoPage(html=");
        sb.append(this.f39559a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f39560b, ")");
    }
}
