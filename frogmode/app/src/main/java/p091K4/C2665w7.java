package p091K4;

import java.util.List;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: K4.w7 */
/* loaded from: classes.dex */
public final class C2665w7 {
    public static final C2651v7 Companion = new C2651v7();

    /* renamed from: f */
    public static final InterfaceC0908g[] f9534f = {null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0863y(18)), null};

    /* renamed from: a */
    public final Integer f9535a;

    /* renamed from: b */
    public final String f9536b;

    /* renamed from: c */
    public final String f9537c;

    /* renamed from: d */
    public final List f9538d;

    /* renamed from: e */
    public final String f9539e;

    public /* synthetic */ C2665w7(int i8, Integer num, String str, String str2, List list, String str3) {
        if ((i8 & 1) == 0) {
            this.f9535a = null;
        } else {
            this.f9535a = num;
        }
        if ((i8 & 2) == 0) {
            this.f9536b = null;
        } else {
            this.f9536b = str;
        }
        if ((i8 & 4) == 0) {
            this.f9537c = null;
        } else {
            this.f9537c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f9538d = C1157z.f3959m;
        } else {
            this.f9538d = list;
        }
        if ((i8 & 16) == 0) {
            this.f9539e = null;
        } else {
            this.f9539e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2665w7)) {
            return false;
        }
        C2665w7 c2665w7 = (C2665w7) obj;
        return AbstractC5444k.m9023c(this.f9535a, c2665w7.f9535a) && AbstractC5444k.m9023c(this.f9536b, c2665w7.f9536b) && AbstractC5444k.m9023c(this.f9537c, c2665w7.f9537c) && AbstractC5444k.m9023c(this.f9538d, c2665w7.f9538d) && AbstractC5444k.m9023c(this.f9539e, c2665w7.f9539e);
    }

    public final int hashCode() {
        Integer num = this.f9535a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f9536b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9537c;
        int m16462p = AbstractC10303E.m16462p((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f9538d);
        String str3 = this.f9539e;
        return m16462p + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KonohaBangumi(id=");
        sb.append(this.f9535a);
        sb.append(", name=");
        sb.append(this.f9536b);
        sb.append(", name_cn=");
        sb.append(this.f9537c);
        sb.append(", search_names=");
        sb.append(this.f9538d);
        sb.append(", confidence=");
        return AbstractC5147m.m8448s(sb, this.f9539e, ")");
    }
}
