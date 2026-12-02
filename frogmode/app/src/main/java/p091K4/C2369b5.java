package p091K4;

import java.util.Map;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.b5 */
/* loaded from: classes3.dex */
public final class C2369b5 {
    public static final C2355a5 Companion = new C2355a5();

    /* renamed from: c */
    public static final InterfaceC0908g[] f8537c = {null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(15))};

    /* renamed from: a */
    public final int f8538a;

    /* renamed from: b */
    public final Map f8539b;

    public /* synthetic */ C2369b5(int i8, int i9, Map map) {
        this.f8538a = (i8 & 1) == 0 ? 1 : i9;
        if ((i8 & 2) == 0) {
            this.f8539b = C1119A.f3913m;
        } else {
            this.f8539b = map;
        }
    }

    /* renamed from: a */
    public final Map m4498a() {
        return this.f8539b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2369b5)) {
            return false;
        }
        C2369b5 c2369b5 = (C2369b5) obj;
        return this.f8538a == c2369b5.f8538a && AbstractC5444k.m9023c(this.f8539b, c2369b5.f8539b);
    }

    public final int hashCode() {
        return this.f8539b.hashCode() + (this.f8538a * 31);
    }

    public final String toString() {
        return "FillerIndex(v=" + this.f8538a + ", titles=" + this.f8539b + ")";
    }

    public C2369b5() {
        C1119A c1119a = C1119A.f3913m;
        this.f8538a = 1;
        this.f8539b = c1119a;
    }
}
