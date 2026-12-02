package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.ec */
/* loaded from: classes3.dex */
public final class C2418ec {
    public static final C2404dc Companion = new C2404dc();

    /* renamed from: b */
    public static final InterfaceC0908g[] f8761b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(5))};

    /* renamed from: a */
    public final List f8762a;

    public /* synthetic */ C2418ec(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f8762a = C1157z.f3959m;
        } else {
            this.f8762a = list;
        }
    }

    /* renamed from: a */
    public final List m4603a() {
        return this.f8762a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2418ec) && AbstractC5444k.m9023c(this.f8762a, ((C2418ec) obj).f8762a);
    }

    public final int hashCode() {
        return this.f8762a.hashCode();
    }

    public final String toString() {
        return "TmdbImages(backdrops=" + this.f8762a + ")";
    }
}
