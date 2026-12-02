package p228a5;

import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: a5.r */
/* loaded from: classes3.dex */
public final class C6006r {

    /* renamed from: a */
    public final String f23861a;

    /* renamed from: b */
    public final int f23862b;

    /* renamed from: c */
    public final boolean f23863c;

    public C6006r(int i8, String str, boolean z8) {
        AbstractC5444k.m9028h(str, "name");
        this.f23861a = str;
        this.f23862b = i8;
        this.f23863c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6006r)) {
            return false;
        }
        C6006r c6006r = (C6006r) obj;
        return AbstractC5444k.m9023c(this.f23861a, c6006r.f23861a) && this.f23862b == c6006r.f23862b && this.f23863c == c6006r.f23863c;
    }

    public final int hashCode() {
        return (((this.f23861a.hashCode() * 31) + this.f23862b) * 31) + (this.f23863c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomListChip(name=");
        sb.append(this.f23861a);
        sb.append(", count=");
        sb.append(this.f23862b);
        sb.append(", selected=");
        return AbstractC7166j.m12520n(")", sb, this.f23863c);
    }
}
