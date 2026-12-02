package p159S4;

import com.anilili.data.model.Media;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: S4.U1 */
/* loaded from: classes3.dex */
public final class C4116U1 {

    /* renamed from: a */
    public final Media f15188a;

    /* renamed from: b */
    public final String f15189b;

    /* renamed from: c */
    public final String f15190c;

    /* renamed from: d */
    public final String f15191d;

    public C4116U1(Media media, String str, String str2, String str3) {
        AbstractC5444k.m9028h(media, "media");
        AbstractC5444k.m9028h(str, "shelf");
        AbstractC5444k.m9028h(str3, "details");
        this.f15188a = media;
        this.f15189b = str;
        this.f15190c = str2;
        this.f15191d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4116U1)) {
            return false;
        }
        C4116U1 c4116u1 = (C4116U1) obj;
        return AbstractC5444k.m9023c(this.f15188a, c4116u1.f15188a) && AbstractC5444k.m9023c(this.f15189b, c4116u1.f15189b) && AbstractC5444k.m9023c(this.f15190c, c4116u1.f15190c) && AbstractC5444k.m9023c(this.f15191d, c4116u1.f15191d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f15188a.hashCode() * 31, 31, this.f15189b);
        String str = this.f15190c;
        return this.f15191d.hashCode() + ((m503d + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TvRelatedCard(media=");
        sb.append(this.f15188a);
        sb.append(", shelf=");
        sb.append(this.f15189b);
        sb.append(", kind=");
        sb.append(this.f15190c);
        sb.append(", details=");
        return AbstractC5147m.m8448s(sb, this.f15191d, ")");
    }
}
