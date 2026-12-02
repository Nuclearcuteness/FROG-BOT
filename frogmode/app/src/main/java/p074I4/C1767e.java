package p074I4;

import com.anilili.data.model.Media;
import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: I4.e */
/* loaded from: classes3.dex */
public final class C1767e {

    /* renamed from: a */
    public final List f6308a;

    /* renamed from: b */
    public final Media f6309b;

    public C1767e(List list, Media media) {
        AbstractC5444k.m9028h(list, "items");
        this.f6308a = list;
        this.f6309b = media;
    }

    /* renamed from: a */
    public final Media m3845a() {
        return this.f6309b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1767e)) {
            return false;
        }
        C1767e c1767e = (C1767e) obj;
        return AbstractC5444k.m9023c(this.f6308a, c1767e.f6308a) && AbstractC5444k.m9023c(this.f6309b, c1767e.f6309b);
    }

    public final int hashCode() {
        int hashCode = this.f6308a.hashCode() * 31;
        Media media = this.f6309b;
        return hashCode + (media == null ? 0 : media.hashCode());
    }

    public final String toString() {
        return "RecommendationRow(items=" + this.f6308a + ", seed=" + this.f6309b + ")";
    }
}
