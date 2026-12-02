package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.Oc */
/* loaded from: classes3.dex */
public final class C2202Oc {

    /* renamed from: a */
    public final int f8008a;

    /* renamed from: b */
    public final int f8009b;

    /* renamed from: c */
    public final String f8010c;

    public C2202Oc(int i8, int i9, String str) {
        this.f8008a = i8;
        this.f8009b = i9;
        this.f8010c = str;
    }

    /* renamed from: a */
    public final int m4342a() {
        return this.f8008a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2202Oc)) {
            return false;
        }
        C2202Oc c2202Oc = (C2202Oc) obj;
        return this.f8008a == c2202Oc.f8008a && this.f8009b == c2202Oc.f8009b && AbstractC5444k.m9023c(this.f8010c, c2202Oc.f8010c);
    }

    public final int hashCode() {
        return this.f8010c.hashCode() + (((this.f8008a * 31) + this.f8009b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(number=");
        sb.append(this.f8008a);
        sb.append(", channel=");
        sb.append(this.f8009b);
        sb.append(", watchPath=");
        return AbstractC5147m.m8448s(sb, this.f8010c, ")");
    }
}
