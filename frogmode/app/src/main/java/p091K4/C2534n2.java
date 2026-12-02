package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: K4.n2 */
/* loaded from: classes3.dex */
public final class C2534n2 {
    public static final C2520m2 Companion = new C2520m2();

    /* renamed from: c */
    public static final InterfaceC0908g[] f9135c;

    /* renamed from: a */
    public final List f9136a;

    /* renamed from: b */
    public final List f9137b;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f9135c = new InterfaceC0908g[]{AbstractC12295c.m19506A(enumC0909h, new C1084a(10)), AbstractC12295c.m19506A(enumC0909h, new C1084a(11))};
    }

    public /* synthetic */ C2534n2(int i8, List list, List list2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C2506l2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9136a = list;
        this.f9137b = list2;
    }

    /* renamed from: a */
    public final List m4756a() {
        return this.f9137b;
    }

    /* renamed from: b */
    public final List m4757b() {
        return this.f9136a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2534n2)) {
            return false;
        }
        C2534n2 c2534n2 = (C2534n2) obj;
        return AbstractC5444k.m9023c(this.f9136a, c2534n2.f9136a) && AbstractC5444k.m9023c(this.f9137b, c2534n2.f9137b);
    }

    public final int hashCode() {
        return this.f9137b.hashCode() + (this.f9136a.hashCode() * 31);
    }

    public final String toString() {
        return "CachedAvailability(sub=" + this.f9136a + ", dub=" + this.f9137b + ")";
    }

    public C2534n2(List list, List list2) {
        this.f9136a = list;
        this.f9137b = list2;
    }
}
