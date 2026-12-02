package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.o */
/* loaded from: classes3.dex */
public final class C2545o {

    /* renamed from: a */
    public final String f9185a;

    /* renamed from: b */
    public final String f9186b;

    /* renamed from: c */
    public final String f9187c;

    /* renamed from: d */
    public final String f9188d;

    /* renamed from: e */
    public final double f9189e;

    /* renamed from: f */
    public final String f9190f;

    public C2545o(String str, String str2, String str3, String str4, double d8, String str5) {
        this.f9185a = str;
        this.f9186b = str2;
        this.f9187c = str3;
        this.f9188d = str4;
        this.f9189e = d8;
        this.f9190f = str5;
    }

    /* renamed from: a */
    public final String m4774a() {
        return this.f9190f;
    }

    /* renamed from: b */
    public final String m4775b() {
        return this.f9185a;
    }

    /* renamed from: c */
    public final String m4776c() {
        return this.f9188d;
    }

    /* renamed from: d */
    public final String m4777d() {
        return this.f9187c;
    }

    /* renamed from: e */
    public final String m4778e() {
        return this.f9186b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2545o)) {
            return false;
        }
        C2545o c2545o = (C2545o) obj;
        return AbstractC5444k.m9023c(this.f9185a, c2545o.f9185a) && AbstractC5444k.m9023c(this.f9186b, c2545o.f9186b) && AbstractC5444k.m9023c(this.f9187c, c2545o.f9187c) && AbstractC5444k.m9023c(this.f9188d, c2545o.f9188d) && Double.compare(this.f9189e, c2545o.f9189e) == 0 && AbstractC5444k.m9023c(this.f9190f, c2545o.f9190f);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f9185a.hashCode() * 31, 31, this.f9186b), 31, this.f9187c);
        String str = this.f9188d;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f9189e);
        int i8 = (hashCode + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31;
        String str2 = this.f9190f;
        return i8 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Source(name=");
        sb.append(this.f9185a);
        sb.append(", url=");
        sb.append(this.f9186b);
        sb.append(", type=");
        sb.append(this.f9187c);
        sb.append(", quality=");
        sb.append(this.f9188d);
        sb.append(", priority=");
        sb.append(this.f9189e);
        sb.append(", fileExtension=");
        return AbstractC5147m.m8448s(sb, this.f9190f, ")");
    }
}
