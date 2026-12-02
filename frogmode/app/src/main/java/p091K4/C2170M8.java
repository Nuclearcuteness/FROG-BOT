package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.M8 */
/* loaded from: classes3.dex */
public final class C2170M8 {

    /* renamed from: a */
    public final int f7892a;

    /* renamed from: b */
    public final String f7893b;

    /* renamed from: c */
    public final Integer f7894c;

    /* renamed from: d */
    public final String f7895d;

    /* renamed from: e */
    public final int f7896e;

    /* renamed from: f */
    public final double f7897f;

    /* renamed from: g */
    public final long f7898g;

    /* renamed from: h */
    public final List f7899h;

    public C2170M8(int i8, String str, Integer num, String str2, int i9, double d8, long j8, List list) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(list, "tags");
        this.f7892a = i8;
        this.f7893b = str;
        this.f7894c = num;
        this.f7895d = str2;
        this.f7896e = i9;
        this.f7897f = d8;
        this.f7898g = j8;
        this.f7899h = list;
    }

    /* renamed from: a */
    public final int m4315a() {
        return this.f7892a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2170M8)) {
            return false;
        }
        C2170M8 c2170m8 = (C2170M8) obj;
        return this.f7892a == c2170m8.f7892a && AbstractC5444k.m9023c(this.f7893b, c2170m8.f7893b) && AbstractC5444k.m9023c(this.f7894c, c2170m8.f7894c) && AbstractC5444k.m9023c(this.f7895d, c2170m8.f7895d) && this.f7896e == c2170m8.f7896e && Double.compare(this.f7897f, c2170m8.f7897f) == 0 && this.f7898g == c2170m8.f7898g && AbstractC5444k.m9023c(this.f7899h, c2170m8.f7899h);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f7892a * 31, 31, this.f7893b);
        Integer num = this.f7894c;
        int m503d2 = (AbstractC0203L.m503d((m503d + (num == null ? 0 : num.hashCode())) * 31, 31, this.f7895d) + this.f7896e) * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f7897f);
        int i8 = (m503d2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31;
        long j8 = this.f7898g;
        return this.f7899h.hashCode() + ((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalListEntry(malId=");
        sb.append(this.f7892a);
        sb.append(", title=");
        sb.append(this.f7893b);
        sb.append(", totalEpisodes=");
        sb.append(this.f7894c);
        sb.append(", status=");
        sb.append(this.f7895d);
        sb.append(", progress=");
        sb.append(this.f7896e);
        sb.append(", score=");
        sb.append(this.f7897f);
        sb.append(", updatedAt=");
        sb.append(this.f7898g);
        sb.append(", tags=");
        return AbstractC0165m.m379B(sb, this.f7899h, ")");
    }
}
