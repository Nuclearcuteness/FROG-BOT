package p320k5;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;

/* renamed from: k5.Z4 */
/* loaded from: classes3.dex */
public final class C9223Z4 {

    /* renamed from: a */
    public final C9132P2 f38871a;

    /* renamed from: b */
    public final int f38872b;

    /* renamed from: c */
    public final String f38873c;

    /* renamed from: d */
    public final Object f38874d;

    /* renamed from: e */
    public final List f38875e;

    public C9223Z4(C9132P2 c9132p2, int i8, String str, List list, List list2) {
        this.f38871a = c9132p2;
        this.f38872b = i8;
        this.f38873c = str;
        this.f38874d = list;
        this.f38875e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9223Z4)) {
            return false;
        }
        C9223Z4 c9223z4 = (C9223Z4) obj;
        return this.f38871a.equals(c9223z4.f38871a) && this.f38872b == c9223z4.f38872b && this.f38873c.equals(c9223z4.f38873c) && this.f38874d.equals(c9223z4.f38874d) && this.f38875e.equals(c9223z4.f38875e);
    }

    public final int hashCode() {
        return this.f38875e.hashCode() + ((this.f38874d.hashCode() + AbstractC0203L.m503d(((this.f38871a.hashCode() * 31) + this.f38872b) * 31, 31, this.f38873c)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Details(item=");
        sb.append(this.f38871a);
        sb.append(", tmdbId=");
        sb.append(this.f38872b);
        sb.append(", imdbId=");
        sb.append(this.f38873c);
        sb.append(", seasons=");
        sb.append(this.f38874d);
        sb.append(", cast=");
        return AbstractC0165m.m379B(sb, this.f38875e, ")");
    }
}
