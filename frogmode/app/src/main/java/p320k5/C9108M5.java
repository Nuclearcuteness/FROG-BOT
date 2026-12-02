package p320k5;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.M5 */
/* loaded from: classes3.dex */
public final class C9108M5 {

    /* renamed from: a */
    public final String f38230a;

    /* renamed from: b */
    public final String f38231b;

    /* renamed from: c */
    public final List f38232c;

    public C9108M5(String str, String str2, List list) {
        this.f38230a = str;
        this.f38231b = str2;
        this.f38232c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9108M5)) {
            return false;
        }
        C9108M5 c9108m5 = (C9108M5) obj;
        return AbstractC5444k.m9023c(this.f38230a, c9108m5.f38230a) && AbstractC5444k.m9023c(this.f38231b, c9108m5.f38231b) && AbstractC5444k.m9023c(this.f38232c, c9108m5.f38232c);
    }

    public final int hashCode() {
        return this.f38232c.hashCode() + AbstractC0203L.m503d(this.f38230a.hashCode() * 31, 31, this.f38231b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DirectorySite(host=");
        sb.append(this.f38230a);
        sb.append(", detail=");
        sb.append(this.f38231b);
        sb.append(", adapters=");
        return AbstractC0165m.m379B(sb, this.f38232c, ")");
    }
}
