package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.Q2 */
/* loaded from: classes3.dex */
public final class C9141Q2 {

    /* renamed from: a */
    public final String f38400a;

    /* renamed from: b */
    public final String f38401b;

    /* renamed from: c */
    public final String f38402c;

    /* renamed from: d */
    public final boolean f38403d;

    /* renamed from: e */
    public final String f38404e;

    /* renamed from: f */
    public final String f38405f;

    /* renamed from: g */
    public final String f38406g;

    public C9141Q2(String str, String str2, String str3, boolean z8, String str4, String str5, String str6) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str4, "media");
        AbstractC5444k.m9028h(str5, "cover");
        this.f38400a = str;
        this.f38401b = str2;
        this.f38402c = str3;
        this.f38403d = z8;
        this.f38404e = str4;
        this.f38405f = str5;
        this.f38406g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9141Q2)) {
            return false;
        }
        C9141Q2 c9141q2 = (C9141Q2) obj;
        return AbstractC5444k.m9023c(this.f38400a, c9141q2.f38400a) && AbstractC5444k.m9023c(this.f38401b, c9141q2.f38401b) && AbstractC5444k.m9023c(this.f38402c, c9141q2.f38402c) && this.f38403d == c9141q2.f38403d && AbstractC5444k.m9023c(this.f38404e, c9141q2.f38404e) && AbstractC5444k.m9023c(this.f38405f, c9141q2.f38405f) && AbstractC5444k.m9023c(this.f38406g, c9141q2.f38406g);
    }

    public final int hashCode() {
        return this.f38406g.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d((AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38400a.hashCode() * 31, 31, this.f38401b), 31, this.f38402c) + (this.f38403d ? 1231 : 1237)) * 31, 31, this.f38404e), 31, this.f38405f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryEntry(id=");
        sb.append(this.f38400a);
        sb.append(", title=");
        sb.append(this.f38401b);
        sb.append(", artist=");
        sb.append(this.f38402c);
        sb.append(", folder=");
        sb.append(this.f38403d);
        sb.append(", media=");
        sb.append(this.f38404e);
        sb.append(", cover=");
        sb.append(this.f38405f);
        sb.append(", type=");
        return AbstractC5147m.m8448s(sb, this.f38406g, ")");
    }
}
