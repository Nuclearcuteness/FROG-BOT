package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.U3 */
/* loaded from: classes3.dex */
public final class C9177U3 {

    /* renamed from: a */
    public final String f38601a;

    /* renamed from: b */
    public final String f38602b;

    /* renamed from: c */
    public final String f38603c;

    /* renamed from: d */
    public final String f38604d;

    /* renamed from: e */
    public final String f38605e;

    /* renamed from: f */
    public final String f38606f;

    /* renamed from: g */
    public final C9186V3 f38607g;

    /* renamed from: h */
    public final String f38608h;

    public C9177U3(String str, String str2, String str3, String str4, String str5, String str6, C9186V3 c9186v3, String str7) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "name");
        AbstractC5444k.m9028h(str5, "country");
        AbstractC5444k.m9028h(str7, "languages");
        this.f38601a = str;
        this.f38602b = str2;
        this.f38603c = str3;
        this.f38604d = str4;
        this.f38605e = str5;
        this.f38606f = str6;
        this.f38607g = c9186v3;
        this.f38608h = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9177U3)) {
            return false;
        }
        C9177U3 c9177u3 = (C9177U3) obj;
        return AbstractC5444k.m9023c(this.f38601a, c9177u3.f38601a) && AbstractC5444k.m9023c(this.f38602b, c9177u3.f38602b) && AbstractC5444k.m9023c(this.f38603c, c9177u3.f38603c) && AbstractC5444k.m9023c(this.f38604d, c9177u3.f38604d) && AbstractC5444k.m9023c(this.f38605e, c9177u3.f38605e) && AbstractC5444k.m9023c(this.f38606f, c9177u3.f38606f) && AbstractC5444k.m9023c(this.f38607g, c9177u3.f38607g) && AbstractC5444k.m9023c(this.f38608h, c9177u3.f38608h);
    }

    public final int hashCode() {
        return this.f38608h.hashCode() + ((this.f38607g.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38601a.hashCode() * 31, 31, this.f38602b), 31, this.f38603c), 31, this.f38604d), 31, this.f38605e), 31, this.f38606f)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RawChannel(key=");
        sb.append(this.f38601a);
        sb.append(", name=");
        sb.append(this.f38602b);
        sb.append(", logo=");
        sb.append(this.f38603c);
        sb.append(", category=");
        sb.append(this.f38604d);
        sb.append(", country=");
        sb.append(this.f38605e);
        sb.append(", guideId=");
        sb.append(this.f38606f);
        sb.append(", variant=");
        sb.append(this.f38607g);
        sb.append(", languages=");
        return AbstractC5147m.m8448s(sb, this.f38608h, ")");
    }
}
