package p437y4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: y4.v */
/* loaded from: classes3.dex */
public final class C12249v {

    /* renamed from: a */
    public final String f51756a;

    /* renamed from: b */
    public final String f51757b;

    public C12249v(String str, String str2) {
        this.f51756a = str;
        this.f51757b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12249v)) {
            return false;
        }
        C12249v c12249v = (C12249v) obj;
        return AbstractC5444k.m9023c(this.f51756a, c12249v.f51756a) && AbstractC5444k.m9023c(this.f51757b, c12249v.f51757b);
    }

    public final int hashCode() {
        return this.f51757b.hashCode() + (this.f51756a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Download(asset=");
        sb.append(this.f51756a);
        sb.append(", label=");
        return AbstractC5147m.m8448s(sb, this.f51757b, ")");
    }
}
