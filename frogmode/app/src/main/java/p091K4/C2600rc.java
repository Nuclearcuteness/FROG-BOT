package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.rc */
/* loaded from: classes3.dex */
public final class C2600rc {
    public static final C2586qc Companion = new C2586qc();

    /* renamed from: b */
    public static final InterfaceC0908g[] f9347b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(8))};

    /* renamed from: a */
    public final List f9348a;

    public /* synthetic */ C2600rc(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f9348a = C1157z.f3959m;
        } else {
            this.f9348a = list;
        }
    }

    /* renamed from: a */
    public final List m4848a() {
        return this.f9348a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2600rc) && AbstractC5444k.m9023c(this.f9348a, ((C2600rc) obj).f9348a);
    }

    public final int hashCode() {
        return this.f9348a.hashCode();
    }

    public final String toString() {
        return "TmdbSeason(episodes=" + this.f9348a + ")";
    }
}
