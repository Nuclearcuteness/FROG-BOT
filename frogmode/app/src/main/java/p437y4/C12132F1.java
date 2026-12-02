package p437y4;

import java.util.Map;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p329l5.C9649G6;
import p442z0.AbstractC12295c;

/* renamed from: y4.F1 */
/* loaded from: classes3.dex */
public final class C12132F1 {
    public static final C12129E1 Companion = new C12129E1();

    /* renamed from: c */
    public static final InterfaceC0908g[] f51184c = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C9649G6(6)), null};

    /* renamed from: a */
    public final Map f51185a;

    /* renamed from: b */
    public final long f51186b;

    public /* synthetic */ C12132F1(int i8, Map map, long j8) {
        this.f51185a = (i8 & 1) == 0 ? C1119A.f3913m : map;
        if ((i8 & 2) == 0) {
            this.f51186b = 0L;
        } else {
            this.f51186b = j8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12132F1)) {
            return false;
        }
        C12132F1 c12132f1 = (C12132F1) obj;
        return AbstractC5444k.m9023c(this.f51185a, c12132f1.f51185a) && this.f51186b == c12132f1.f51186b;
    }

    public final int hashCode() {
        int hashCode = this.f51185a.hashCode() * 31;
        long j8 = this.f51186b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "NetworkRecord(providers=" + this.f51185a + ", lastUsedMs=" + this.f51186b + ")";
    }

    public C12132F1(long j8, Map map) {
        AbstractC5444k.m9028h(map, "providers");
        this.f51185a = map;
        this.f51186b = j8;
    }
}
