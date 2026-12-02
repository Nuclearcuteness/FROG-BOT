package p320k5;

import p172U1.C4662M;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: k5.g3 */
/* loaded from: classes3.dex */
public final class C9291g3 {

    /* renamed from: a */
    public final int f39167a;

    /* renamed from: b */
    public final C4662M f39168b;

    /* renamed from: c */
    public final boolean f39169c;

    public C9291g3(int i8, C4662M c4662m, boolean z8) {
        this.f39167a = i8;
        this.f39168b = c4662m;
        this.f39169c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9291g3)) {
            return false;
        }
        C9291g3 c9291g3 = (C9291g3) obj;
        return this.f39167a == c9291g3.f39167a && AbstractC5444k.m9023c(this.f39168b, c9291g3.f39168b) && this.f39169c == c9291g3.f39169c;
    }

    public final int hashCode() {
        return ((this.f39168b.hashCode() + (this.f39167a * 31)) * 31) + (this.f39169c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueueRow(index=");
        sb.append(this.f39167a);
        sb.append(", item=");
        sb.append(this.f39168b);
        sb.append(", current=");
        return AbstractC7166j.m12520n(")", sb, this.f39169c);
    }
}
