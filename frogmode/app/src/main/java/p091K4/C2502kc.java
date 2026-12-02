package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.kc */
/* loaded from: classes3.dex */
public final class C2502kc {
    public static final C2488jc Companion = new C2488jc();

    /* renamed from: b */
    public static final InterfaceC0908g[] f9040b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(6))};

    /* renamed from: a */
    public final List f9041a;

    public /* synthetic */ C2502kc(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f9041a = C1157z.f3959m;
        } else {
            this.f9041a = list;
        }
    }

    /* renamed from: a */
    public final List m4736a() {
        return this.f9041a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2502kc) && AbstractC5444k.m9023c(this.f9041a, ((C2502kc) obj).f9041a);
    }

    public final int hashCode() {
        return this.f9041a.hashCode();
    }

    public final String toString() {
        return "TmdbMovieSearchResponse(results=" + this.f9041a + ")";
    }
}
