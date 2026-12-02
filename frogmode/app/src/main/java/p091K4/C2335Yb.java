package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.Yb */
/* loaded from: classes3.dex */
public final class C2335Yb {
    public static final C2322Xb Companion = new C2322Xb();

    /* renamed from: d */
    public static final InterfaceC0908g[] f8420d = {null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(4))};

    /* renamed from: a */
    public final String f8421a;

    /* renamed from: b */
    public final int f8422b;

    /* renamed from: c */
    public final List f8423c;

    public /* synthetic */ C2335Yb(int i8, String str, int i9, List list) {
        this.f8421a = (i8 & 1) == 0 ? null : str;
        if ((i8 & 2) == 0) {
            this.f8422b = 0;
        } else {
            this.f8422b = i9;
        }
        if ((i8 & 4) == 0) {
            this.f8423c = C1157z.f3959m;
        } else {
            this.f8423c = list;
        }
    }

    /* renamed from: a */
    public final List m4480a() {
        return this.f8423c;
    }

    /* renamed from: b */
    public final String m4481b() {
        return this.f8421a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2335Yb)) {
            return false;
        }
        C2335Yb c2335Yb = (C2335Yb) obj;
        return AbstractC5444k.m9023c(this.f8421a, c2335Yb.f8421a) && this.f8422b == c2335Yb.f8422b && AbstractC5444k.m9023c(this.f8423c, c2335Yb.f8423c);
    }

    public final int hashCode() {
        String str = this.f8421a;
        return this.f8423c.hashCode() + ((((str == null ? 0 : str.hashCode()) * 31) + this.f8422b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbGroup(name=");
        sb.append(this.f8421a);
        sb.append(", order=");
        sb.append(this.f8422b);
        sb.append(", episodes=");
        return AbstractC0165m.m379B(sb, this.f8423c, ")");
    }
}
