package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.Pb */
/* loaded from: classes3.dex */
public final class C2215Pb {
    public static final C2201Ob Companion = new C2201Ob();

    /* renamed from: b */
    public static final InterfaceC0908g[] f8056b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(3))};

    /* renamed from: a */
    public final List f8057a;

    public /* synthetic */ C2215Pb(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f8057a = C1157z.f3959m;
        } else {
            this.f8057a = list;
        }
    }

    /* renamed from: a */
    public final List m4378a() {
        return this.f8057a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2215Pb) && AbstractC5444k.m9023c(this.f8057a, ((C2215Pb) obj).f8057a);
    }

    public final int hashCode() {
        return this.f8057a.hashCode();
    }

    public final String toString() {
        return "TmdbEpisodeGroupDetail(groups=" + this.f8057a + ")";
    }
}
