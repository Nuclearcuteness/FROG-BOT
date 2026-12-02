package p320k5;

import p041E6.C0914m;
import p195W6.AbstractC5444k;

/* renamed from: k5.A5 */
/* loaded from: classes3.dex */
public final class C9000A5 {

    /* renamed from: a */
    public final C9263d5 f37682a;

    /* renamed from: b */
    public final Object f37683b;

    public C9000A5(C9263d5 c9263d5, Object obj) {
        this.f37682a = c9263d5;
        this.f37683b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9000A5)) {
            return false;
        }
        C9000A5 c9000a5 = (C9000A5) obj;
        return AbstractC5444k.m9023c(this.f37682a, c9000a5.f37682a) && AbstractC5444k.m9023c(this.f37683b, c9000a5.f37683b);
    }

    public final int hashCode() {
        int hashCode = this.f37682a.hashCode() * 31;
        Object obj = this.f37683b;
        return (obj == null ? 0 : obj.hashCode()) + hashCode;
    }

    public final String toString() {
        return "MovieTvSourceAttempt(source=" + this.f37682a + ", result=" + C0914m.m1989b(this.f37683b) + ")";
    }
}
