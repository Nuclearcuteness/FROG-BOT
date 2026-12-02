package p039E4;

import java.util.List;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;

/* renamed from: E4.d0 */
/* loaded from: classes3.dex */
public final class C0830d0 {

    /* renamed from: a */
    public final int f2978a;

    /* renamed from: b */
    public final List f2979b;

    /* renamed from: c */
    public final boolean f2980c;

    public C0830d0(int i8, List list, boolean z8) {
        AbstractC5444k.m9028h(list, "lists");
        this.f2978a = i8;
        this.f2979b = list;
        this.f2980c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0830d0)) {
            return false;
        }
        C0830d0 c0830d0 = (C0830d0) obj;
        return this.f2978a == c0830d0.f2978a && AbstractC5444k.m9023c(this.f2979b, c0830d0.f2979b) && this.f2980c == c0830d0.f2980c;
    }

    public final int hashCode() {
        return AbstractC10303E.m16462p(this.f2978a * 31, 31, this.f2979b) + (this.f2980c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteMembership(entryId=");
        sb.append(this.f2978a);
        sb.append(", lists=");
        sb.append(this.f2979b);
        sb.append(", hidden=");
        return AbstractC7166j.m12520n(")", sb, this.f2980c);
    }
}
