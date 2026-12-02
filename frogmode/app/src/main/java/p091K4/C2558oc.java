package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.oc */
/* loaded from: classes3.dex */
public final class C2558oc {
    public static final C2544nc Companion = new C2544nc();

    /* renamed from: b */
    public static final InterfaceC0908g[] f9219b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(7))};

    /* renamed from: a */
    public final List f9220a;

    public /* synthetic */ C2558oc(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f9220a = C1157z.f3959m;
        } else {
            this.f9220a = list;
        }
    }

    /* renamed from: a */
    public final List m4785a() {
        return this.f9220a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2558oc) && AbstractC5444k.m9023c(this.f9220a, ((C2558oc) obj).f9220a);
    }

    public final int hashCode() {
        return this.f9220a.hashCode();
    }

    public final String toString() {
        return "TmdbSearchResponse(results=" + this.f9220a + ")";
    }
}
