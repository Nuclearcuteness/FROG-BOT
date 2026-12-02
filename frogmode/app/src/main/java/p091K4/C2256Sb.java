package p091K4;

import java.util.List;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.Sb */
/* loaded from: classes.dex */
public final class C2256Sb {
    public static final C2242Rb Companion = new C2242Rb();

    /* renamed from: b */
    public static final InterfaceC0908g[] f8188b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0863y(24))};

    /* renamed from: a */
    public final List f8189a;

    public /* synthetic */ C2256Sb(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f8189a = C1157z.f3959m;
        } else {
            this.f8189a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2256Sb) && AbstractC5444k.m9023c(this.f8189a, ((C2256Sb) obj).f8189a);
    }

    public final int hashCode() {
        return this.f8189a.hashCode();
    }

    public final String toString() {
        return "TmdbEpisodeGroupList(results=" + this.f8189a + ")";
    }
}
