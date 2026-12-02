package p125O4;

import java.util.LinkedHashMap;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: O4.n1 */
/* loaded from: classes3.dex */
public final class C3420n1 {

    /* renamed from: a */
    public final String f12356a;

    /* renamed from: b */
    public final String f12357b;

    /* renamed from: c */
    public final String f12358c;

    /* renamed from: d */
    public final long f12359d;

    /* renamed from: e */
    public final LinkedHashMap f12360e;

    /* renamed from: f */
    public final List f12361f;

    public C3420n1(String str, String str2, String str3, long j8, LinkedHashMap linkedHashMap, List list) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "title");
        AbstractC5444k.m9028h(str3, "streamType");
        AbstractC5444k.m9028h(list, "subtitles");
        this.f12356a = str;
        this.f12357b = str2;
        this.f12358c = str3;
        this.f12359d = j8;
        this.f12360e = linkedHashMap;
        this.f12361f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3420n1)) {
            return false;
        }
        C3420n1 c3420n1 = (C3420n1) obj;
        return AbstractC5444k.m9023c(this.f12356a, c3420n1.f12356a) && AbstractC5444k.m9023c(this.f12357b, c3420n1.f12357b) && AbstractC5444k.m9023c(this.f12358c, c3420n1.f12358c) && this.f12359d == c3420n1.f12359d && this.f12360e.equals(c3420n1.f12360e) && AbstractC5444k.m9023c(this.f12361f, c3420n1.f12361f);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f12356a.hashCode() * 31, 31, this.f12357b), 31, this.f12358c);
        long j8 = this.f12359d;
        return this.f12361f.hashCode() + ((this.f12360e.hashCode() + ((m503d + ((int) (j8 ^ (j8 >>> 32)))) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExternalPlaybackRequest(url=");
        sb.append(this.f12356a);
        sb.append(", title=");
        sb.append(this.f12357b);
        sb.append(", streamType=");
        sb.append(this.f12358c);
        sb.append(", resumePositionMs=");
        sb.append(this.f12359d);
        sb.append(", headers=");
        sb.append(this.f12360e);
        sb.append(", subtitles=");
        return AbstractC0165m.m379B(sb, this.f12361f, ")");
    }
}
