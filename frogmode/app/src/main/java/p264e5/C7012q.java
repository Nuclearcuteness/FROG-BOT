package p264e5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: e5.q */
/* loaded from: classes3.dex */
public final class C7012q {

    /* renamed from: a */
    public final String f28252a;

    /* renamed from: b */
    public final String f28253b;

    /* renamed from: c */
    public final boolean f28254c;

    public C7012q(String str, String str2, boolean z8) {
        AbstractC5444k.m9028h(str, "typed");
        AbstractC5444k.m9028h(str2, "suggested");
        this.f28252a = str;
        this.f28253b = str2;
        this.f28254c = z8;
    }

    /* renamed from: a */
    public final boolean m12287a() {
        return this.f28254c;
    }

    /* renamed from: b */
    public final String m12288b() {
        return this.f28253b;
    }

    /* renamed from: c */
    public final String m12289c() {
        return this.f28252a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7012q)) {
            return false;
        }
        C7012q c7012q = (C7012q) obj;
        return AbstractC5444k.m9023c(this.f28252a, c7012q.f28252a) && AbstractC5444k.m9023c(this.f28253b, c7012q.f28253b) && this.f28254c == c7012q.f28254c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f28252a.hashCode() * 31, 31, this.f28253b) + (this.f28254c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchCorrection(typed=");
        sb.append(this.f28252a);
        sb.append(", suggested=");
        sb.append(this.f28253b);
        sb.append(", applied=");
        return AbstractC7166j.m12520n(")", sb, this.f28254c);
    }
}
