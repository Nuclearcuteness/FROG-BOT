package p091K4;

import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: K4.a7 */
/* loaded from: classes3.dex */
public final class C2357a7 {

    /* renamed from: a */
    public final Map f8484a;

    /* renamed from: b */
    public final long f8485b;

    public C2357a7(long j8, Map map) {
        this.f8484a = map;
        this.f8485b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2357a7)) {
            return false;
        }
        C2357a7 c2357a7 = (C2357a7) obj;
        return AbstractC5444k.m9023c(this.f8484a, c2357a7.f8484a) && this.f8485b == c2357a7.f8485b;
    }

    public final int hashCode() {
        int hashCode = this.f8484a.hashCode() * 31;
        long j8 = this.f8485b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "Catalog(episodeIds=" + this.f8484a + ", builtAt=" + this.f8485b + ")";
    }
}
