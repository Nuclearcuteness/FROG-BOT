package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.H6 */
/* loaded from: classes3.dex */
public final class C2098H6 {
    public static final C2084G6 Companion = new C2084G6();

    /* renamed from: b */
    public static final InterfaceC0908g[] f7612b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(21))};

    /* renamed from: a */
    public final List f7613a;

    public /* synthetic */ C2098H6(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f7613a = C1157z.f3959m;
        } else {
            this.f7613a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2098H6) && AbstractC5444k.m9023c(this.f7613a, ((C2098H6) obj).f7613a);
    }

    public final int hashCode() {
        return this.f7613a.hashCode();
    }

    public final String toString() {
        return "SearchResponse(data=" + this.f7613a + ")";
    }
}
