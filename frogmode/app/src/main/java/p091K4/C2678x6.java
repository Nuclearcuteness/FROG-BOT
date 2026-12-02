package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.x6 */
/* loaded from: classes3.dex */
public final class C2678x6 {
    public static final C2664w6 Companion = new C2664w6();

    /* renamed from: b */
    public static final InterfaceC0908g[] f9585b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(20))};

    /* renamed from: a */
    public final List f9586a;

    public /* synthetic */ C2678x6(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f9586a = C1157z.f3959m;
        } else {
            this.f9586a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2678x6) && AbstractC5444k.m9023c(this.f9586a, ((C2678x6) obj).f9586a);
    }

    public final int hashCode() {
        return this.f9586a.hashCode();
    }

    public final String toString() {
        return "Links(links=" + this.f9586a + ")";
    }
}
