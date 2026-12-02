package p320k5;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: k5.y3 */
/* loaded from: classes3.dex */
public final class C9459y3 {

    /* renamed from: a */
    public final String f39937a;

    /* renamed from: b */
    public final long f39938b;

    public C9459y3(long j8, String str) {
        AbstractC5444k.m9028h(str, "identity");
        this.f39937a = str;
        this.f39938b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9459y3)) {
            return false;
        }
        C9459y3 c9459y3 = (C9459y3) obj;
        return AbstractC5444k.m9023c(this.f39937a, c9459y3.f39937a) && this.f39938b == c9459y3.f39938b;
    }

    public final int hashCode() {
        int hashCode = this.f39937a.hashCode() * 31;
        long j8 = this.f39938b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LiveEdge(identity=");
        sb.append(this.f39937a);
        sb.append(", targetDurationMs=");
        return AbstractC4069E1.m7230p(this.f39938b, ")", sb);
    }
}
