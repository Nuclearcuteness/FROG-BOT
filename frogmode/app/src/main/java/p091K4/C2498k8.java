package p091K4;

import java.util.Map;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.k8 */
/* loaded from: classes3.dex */
public final class C2498k8 {
    public static final C2484j8 Companion = new C2484j8();

    /* renamed from: e */
    public static final InterfaceC0908g[] f9023e = {null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(25))};

    /* renamed from: a */
    public final int f9024a;

    /* renamed from: b */
    public final Integer f9025b;

    /* renamed from: c */
    public final int f9026c;

    /* renamed from: d */
    public final Map f9027d;

    public /* synthetic */ C2498k8(int i8, int i9, Integer num, int i10, Map map) {
        this.f9024a = (i8 & 1) == 0 ? 1 : i9;
        if ((i8 & 2) == 0) {
            this.f9025b = null;
        } else {
            this.f9025b = num;
        }
        if ((i8 & 4) == 0) {
            this.f9026c = 0;
        } else {
            this.f9026c = i10;
        }
        if ((i8 & 8) == 0) {
            this.f9027d = C1119A.f3913m;
        } else {
            this.f9027d = map;
        }
    }

    /* renamed from: a */
    public final Map m4718a() {
        return this.f9027d;
    }

    /* renamed from: b */
    public final Integer m4719b() {
        return this.f9025b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2498k8)) {
            return false;
        }
        C2498k8 c2498k8 = (C2498k8) obj;
        return this.f9024a == c2498k8.f9024a && AbstractC5444k.m9023c(this.f9025b, c2498k8.f9025b) && this.f9026c == c2498k8.f9026c && AbstractC5444k.m9023c(this.f9027d, c2498k8.f9027d);
    }

    public final int hashCode() {
        int i8 = this.f9024a * 31;
        Integer num = this.f9025b;
        return this.f9027d.hashCode() + ((((i8 + (num == null ? 0 : num.hashCode())) * 31) + this.f9026c) * 31);
    }

    public final String toString() {
        return "KonohaSkipFile(v=" + this.f9024a + ", mal=" + this.f9025b + ", checked=" + this.f9026c + ", episodes=" + this.f9027d + ")";
    }
}
