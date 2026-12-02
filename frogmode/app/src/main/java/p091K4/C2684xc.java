package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.xc */
/* loaded from: classes.dex */
public final class C2684xc {
    public static final C2670wc Companion = new C2670wc();

    /* renamed from: f */
    public static final InterfaceC0908g[] f9608f = {null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0863y(25))};

    /* renamed from: a */
    public final int f9609a;

    /* renamed from: b */
    public final String f9610b;

    /* renamed from: c */
    public final String f9611c;

    /* renamed from: d */
    public final String f9612d;

    /* renamed from: e */
    public final List f9613e;

    public /* synthetic */ C2684xc(int i8, int i9, String str, String str2, String str3, List list) {
        this.f9609a = (i8 & 1) == 0 ? 0 : i9;
        if ((i8 & 2) == 0) {
            this.f9610b = null;
        } else {
            this.f9610b = str;
        }
        if ((i8 & 4) == 0) {
            this.f9611c = null;
        } else {
            this.f9611c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f9612d = null;
        } else {
            this.f9612d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f9613e = C1157z.f3959m;
        } else {
            this.f9613e = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2684xc)) {
            return false;
        }
        C2684xc c2684xc = (C2684xc) obj;
        return this.f9609a == c2684xc.f9609a && AbstractC5444k.m9023c(this.f9610b, c2684xc.f9610b) && AbstractC5444k.m9023c(this.f9611c, c2684xc.f9611c) && AbstractC5444k.m9023c(this.f9612d, c2684xc.f9612d) && AbstractC5444k.m9023c(this.f9613e, c2684xc.f9613e);
    }

    public final int hashCode() {
        int i8 = this.f9609a * 31;
        String str = this.f9610b;
        int hashCode = (i8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9611c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9612d;
        return this.f9613e.hashCode() + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbSeries(id=");
        sb.append(this.f9609a);
        sb.append(", name=");
        sb.append(this.f9610b);
        sb.append(", original_name=");
        sb.append(this.f9611c);
        sb.append(", first_air_date=");
        sb.append(this.f9612d);
        sb.append(", seasons=");
        return AbstractC0165m.m379B(sb, this.f9613e, ")");
    }
}
