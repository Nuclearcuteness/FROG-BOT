package p329l5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: l5.g7 */
/* loaded from: classes3.dex */
public final class C9887g7 {

    /* renamed from: a */
    public final String f42159a;

    /* renamed from: b */
    public final List f42160b;

    public C9887g7(String str, List list) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(list, "releases");
        this.f42159a = str;
        this.f42160b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9887g7)) {
            return false;
        }
        C9887g7 c9887g7 = (C9887g7) obj;
        return AbstractC5444k.m9023c(this.f42159a, c9887g7.f42159a) && AbstractC5444k.m9023c(this.f42160b, c9887g7.f42160b);
    }

    public final int hashCode() {
        return this.f42160b.hashCode() + (this.f42159a.hashCode() * 31);
    }

    public final String toString() {
        return "SportSection(name=" + this.f42159a + ", releases=" + this.f42160b + ")";
    }
}
