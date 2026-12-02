package p091K4;

import java.util.Map;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.k6 */
/* loaded from: classes3.dex */
public final class C2496k6 {
    public static final C2482j6 Companion = new C2482j6();

    /* renamed from: c */
    public static final InterfaceC0908g[] f9019c = {null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(18))};

    /* renamed from: a */
    public final int f9020a;

    /* renamed from: b */
    public final Map f9021b;

    public /* synthetic */ C2496k6(int i8, int i9, Map map) {
        this.f9020a = (i8 & 1) == 0 ? 1 : i9;
        if ((i8 & 2) == 0) {
            this.f9021b = C1119A.f3913m;
        } else {
            this.f9021b = map;
        }
    }

    /* renamed from: a */
    public final Map m4717a() {
        return this.f9021b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2496k6)) {
            return false;
        }
        C2496k6 c2496k6 = (C2496k6) obj;
        return this.f9020a == c2496k6.f9020a && AbstractC5444k.m9023c(this.f9021b, c2496k6.f9021b);
    }

    public final int hashCode() {
        return this.f9021b.hashCode() + (this.f9020a * 31);
    }

    public final String toString() {
        return "HeroBackdropIndex(v=" + this.f9020a + ", titles=" + this.f9021b + ")";
    }

    public C2496k6() {
        C1119A c1119a = C1119A.f3913m;
        this.f9020a = 1;
        this.f9021b = c1119a;
    }
}
