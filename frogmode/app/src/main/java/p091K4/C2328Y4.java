package p091K4;

import java.util.Set;
import p195W6.AbstractC5444k;

/* renamed from: K4.Y4 */
/* loaded from: classes3.dex */
public final class C2328Y4 {

    /* renamed from: c */
    public static final C2315X4 f8403c = new C2315X4();

    /* renamed from: a */
    public final Set f8404a;

    /* renamed from: b */
    public final Set f8405b;

    public C2328Y4(Set set, Set set2) {
        AbstractC5444k.m9028h(set, "sub");
        AbstractC5444k.m9028h(set2, "dub");
        this.f8404a = set;
        this.f8405b = set2;
    }

    /* renamed from: a */
    public static C2328Y4 m4469a(C2328Y4 c2328y4, Set set) {
        Set set2 = c2328y4.f8404a;
        AbstractC5444k.m9028h(set2, "sub");
        return new C2328Y4(set2, set);
    }

    /* renamed from: b */
    public final Set m4470b() {
        return this.f8405b;
    }

    /* renamed from: c */
    public final Set m4471c() {
        return this.f8404a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2328Y4)) {
            return false;
        }
        C2328Y4 c2328y4 = (C2328Y4) obj;
        return AbstractC5444k.m9023c(this.f8404a, c2328y4.f8404a) && AbstractC5444k.m9023c(this.f8405b, c2328y4.f8405b);
    }

    public final int hashCode() {
        return this.f8405b.hashCode() + (this.f8404a.hashCode() * 31);
    }

    public final String toString() {
        return "EpisodeAvailability(sub=" + this.f8404a + ", dub=" + this.f8405b + ")";
    }
}
