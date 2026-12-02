package p150R4;

import java.util.Set;
import p195W6.AbstractC5444k;

/* renamed from: R4.r2 */
/* loaded from: classes.dex */
public final class C3945r2 {

    /* renamed from: a */
    public final Set f14456a;

    public /* synthetic */ C3945r2(Set set) {
        this.f14456a = set;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3945r2) {
            return AbstractC5444k.m9023c(this.f14456a, ((C3945r2) obj).f14456a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14456a.hashCode();
    }

    public final String toString() {
        return "PosterElementVisibility(hidden=" + this.f14456a + ")";
    }
}
