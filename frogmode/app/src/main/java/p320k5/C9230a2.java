package p320k5;

import com.anilili.data.model.StreamItem;
import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.a2 */
/* loaded from: classes3.dex */
public final class C9230a2 {

    /* renamed from: a */
    public final StreamItem f38902a;

    /* renamed from: b */
    public final List f38903b;

    public C9230a2(StreamItem streamItem, List list) {
        AbstractC5444k.m9028h(list, "subtitles");
        this.f38902a = streamItem;
        this.f38903b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9230a2)) {
            return false;
        }
        C9230a2 c9230a2 = (C9230a2) obj;
        return AbstractC5444k.m9023c(this.f38902a, c9230a2.f38902a) && AbstractC5444k.m9023c(this.f38903b, c9230a2.f38903b);
    }

    public final int hashCode() {
        return this.f38903b.hashCode() + (this.f38902a.hashCode() * 31);
    }

    public final String toString() {
        return "CatalogueFile(stream=" + this.f38902a + ", subtitles=" + this.f38903b + ")";
    }
}
