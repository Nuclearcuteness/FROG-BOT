package p091K4;

import java.util.List;
import java.util.Map;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1119A;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: K4.q2 */
/* loaded from: classes3.dex */
public final class C2576q2 {
    public static final C2562p2 Companion = new C2562p2();

    /* renamed from: c */
    public static final InterfaceC0908g[] f9269c;

    /* renamed from: a */
    public final Map f9270a;

    /* renamed from: b */
    public final List f9271b;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f9269c = new InterfaceC0908g[]{AbstractC12295c.m19506A(enumC0909h, new C1084a(12)), AbstractC12295c.m19506A(enumC0909h, new C1084a(13))};
    }

    public /* synthetic */ C2576q2(int i8, Map map, List list) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C2548o2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9270a = map;
        if ((i8 & 2) == 0) {
            this.f9271b = C1157z.f3959m;
        } else {
            this.f9271b = list;
        }
    }

    /* renamed from: a */
    public final Map m4807a() {
        return this.f9270a;
    }

    /* renamed from: b */
    public final List m4808b() {
        return this.f9271b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2576q2)) {
            return false;
        }
        C2576q2 c2576q2 = (C2576q2) obj;
        return AbstractC5444k.m9023c(this.f9270a, c2576q2.f9270a) && AbstractC5444k.m9023c(this.f9271b, c2576q2.f9271b);
    }

    public final int hashCode() {
        return this.f9271b.hashCode() + (this.f9270a.hashCode() * 31);
    }

    public final String toString() {
        return "CachedTitleAvailability(providers=" + this.f9270a + ", slow=" + this.f9271b + ")";
    }

    public C2576q2(List list, Map map) {
        this.f9270a = map;
        this.f9271b = list;
    }

    public C2576q2() {
        C1119A c1119a = C1119A.f3913m;
        C1157z c1157z = C1157z.f3959m;
        this.f9270a = c1119a;
        this.f9271b = c1157z;
    }
}
