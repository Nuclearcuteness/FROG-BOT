package p091K4;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.s1 */
/* loaded from: classes3.dex */
public final class C2603s1 {
    public static final C2589r1 Companion = new C2589r1();

    /* renamed from: b */
    public static final InterfaceC0908g[] f9354b = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(9))};

    /* renamed from: a */
    public final List f9355a;

    public /* synthetic */ C2603s1(int i8, List list) {
        if ((i8 & 1) == 0) {
            this.f9355a = C1157z.f3959m;
        } else {
            this.f9355a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2603s1) && AbstractC5444k.m9023c(this.f9355a, ((C2603s1) obj).f9355a);
    }

    public final int hashCode() {
        return this.f9355a.hashCode();
    }

    public final String toString() {
        return "AniZipMappings(images=" + this.f9355a + ")";
    }
}
