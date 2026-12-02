package p273f5;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: f5.n1 */
/* loaded from: classes3.dex */
public final class C7283n1 {

    /* renamed from: a */
    public final String f29685a;

    /* renamed from: b */
    public final String f29686b;

    /* renamed from: c */
    public final String f29687c;

    /* renamed from: d */
    public final List f29688d;

    public C7283n1(String str, String str2, String str3, List list) {
        AbstractC5444k.m9028h(str3, "title");
        AbstractC5444k.m9028h(list, "keywords");
        this.f29685a = str;
        this.f29686b = str2;
        this.f29687c = str3;
        this.f29688d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7283n1)) {
            return false;
        }
        C7283n1 c7283n1 = (C7283n1) obj;
        return AbstractC5444k.m9023c(this.f29685a, c7283n1.f29685a) && AbstractC5444k.m9023c(this.f29686b, c7283n1.f29686b) && AbstractC5444k.m9023c(this.f29687c, c7283n1.f29687c) && AbstractC5444k.m9023c(this.f29688d, c7283n1.f29688d);
    }

    public final int hashCode() {
        return this.f29688d.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(this.f29685a.hashCode() * 31, 31, this.f29686b), 31, this.f29687c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SettingsSearchEntry(sectionId=");
        sb.append(this.f29685a);
        sb.append(", sectionTitle=");
        sb.append(this.f29686b);
        sb.append(", title=");
        sb.append(this.f29687c);
        sb.append(", keywords=");
        return AbstractC0165m.m379B(sb, this.f29688d, ")");
    }
}
