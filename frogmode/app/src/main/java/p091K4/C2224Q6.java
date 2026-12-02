package p091K4;

import java.util.List;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: K4.Q6 */
/* loaded from: classes3.dex */
public final class C2224Q6 {
    public static final C2210P6 Companion = new C2210P6();

    /* renamed from: g */
    public static final InterfaceC0908g[] f8080g = {null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(22)), null, null};

    /* renamed from: a */
    public final String f8081a;

    /* renamed from: b */
    public final String f8082b;

    /* renamed from: c */
    public final Integer f8083c;

    /* renamed from: d */
    public final List f8084d;

    /* renamed from: e */
    public final String f8085e;

    /* renamed from: f */
    public final String f8086f;

    public /* synthetic */ C2224Q6(int i8, String str, String str2, Integer num, List list, String str3, String str4) {
        if ((i8 & 1) == 0) {
            this.f8081a = "";
        } else {
            this.f8081a = str;
        }
        if ((i8 & 2) == 0) {
            this.f8082b = "";
        } else {
            this.f8082b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f8083c = null;
        } else {
            this.f8083c = num;
        }
        if ((i8 & 8) == 0) {
            this.f8084d = C1157z.f3959m;
        } else {
            this.f8084d = list;
        }
        if ((i8 & 16) == 0) {
            this.f8085e = null;
        } else {
            this.f8085e = str3;
        }
        if ((i8 & 32) == 0) {
            this.f8086f = null;
        } else {
            this.f8086f = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2224Q6)) {
            return false;
        }
        C2224Q6 c2224q6 = (C2224Q6) obj;
        return AbstractC5444k.m9023c(this.f8081a, c2224q6.f8081a) && AbstractC5444k.m9023c(this.f8082b, c2224q6.f8082b) && AbstractC5444k.m9023c(this.f8083c, c2224q6.f8083c) && AbstractC5444k.m9023c(this.f8084d, c2224q6.f8084d) && AbstractC5444k.m9023c(this.f8085e, c2224q6.f8085e) && AbstractC5444k.m9023c(this.f8086f, c2224q6.f8086f);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f8081a.hashCode() * 31, 31, this.f8082b);
        Integer num = this.f8083c;
        int m16462p = AbstractC10303E.m16462p((m503d + (num == null ? 0 : num.hashCode())) * 31, 31, this.f8084d);
        String str = this.f8085e;
        int hashCode = (m16462p + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8086f;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Show(_id=");
        sb.append(this.f8081a);
        sb.append(", title=");
        sb.append(this.f8082b);
        sb.append(", startYear=");
        sb.append(this.f8083c);
        sb.append(", seasons=");
        sb.append(this.f8084d);
        sb.append(", category=");
        sb.append(this.f8085e);
        sb.append(", type=");
        return AbstractC5147m.m8448s(sb, this.f8086f, ")");
    }
}
