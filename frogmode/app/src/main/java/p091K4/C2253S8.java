package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.S8 */
/* loaded from: classes3.dex */
public final class C2253S8 {
    public static final C2239R8 Companion = new C2239R8();

    /* renamed from: c */
    public static final InterfaceC0908g[] f8178c = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(26)), null};

    /* renamed from: a */
    public final List f8179a;

    /* renamed from: b */
    public final C2332Y8 f8180b;

    public /* synthetic */ C2253S8(int i8, List list, C2332Y8 c2332y8) {
        this.f8179a = (i8 & 1) == 0 ? C1157z.f3959m : list;
        if ((i8 & 2) == 0) {
            this.f8180b = null;
        } else {
            this.f8180b = c2332y8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2253S8)) {
            return false;
        }
        C2253S8 c2253s8 = (C2253S8) obj;
        return AbstractC5444k.m9023c(this.f8179a, c2253s8.f8179a) && AbstractC5444k.m9023c(this.f8180b, c2253s8.f8180b);
    }

    public final int hashCode() {
        int hashCode = this.f8179a.hashCode() * 31;
        C2332Y8 c2332y8 = this.f8180b;
        return hashCode + (c2332y8 == null ? 0 : c2332y8.hashCode());
    }

    public final String toString() {
        return "MalListResponse(data=" + this.f8179a + ", paging=" + this.f8180b + ")";
    }
}
