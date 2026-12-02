package p109M4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: M4.t */
/* loaded from: classes3.dex */
public final class C3068t {

    /* renamed from: a */
    public final String f11052a;

    /* renamed from: b */
    public final int f11053b;

    /* renamed from: c */
    public final String f11054c;

    public C3068t(String str, int i8, String str2) {
        this.f11052a = str;
        this.f11053b = i8;
        this.f11054c = str2;
    }

    /* renamed from: a */
    public final String m5422a() {
        return this.f11054c;
    }

    /* renamed from: b */
    public final int m5423b() {
        return this.f11053b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3068t)) {
            return false;
        }
        C3068t c3068t = (C3068t) obj;
        return AbstractC5444k.m9023c(this.f11052a, c3068t.f11052a) && this.f11053b == c3068t.f11053b && AbstractC5444k.m9023c(this.f11054c, c3068t.f11054c);
    }

    public final int hashCode() {
        return this.f11054c.hashCode() + (((this.f11052a.hashCode() * 31) + this.f11053b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineCursor(timestamp=");
        sb.append(this.f11052a);
        sb.append(", sourceIndex=");
        sb.append(this.f11053b);
        sb.append(", line=");
        return AbstractC5147m.m8448s(sb, this.f11054c, ")");
    }
}
