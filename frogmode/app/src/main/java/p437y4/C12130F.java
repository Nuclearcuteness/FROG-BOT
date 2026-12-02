package p437y4;

import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: y4.F */
/* loaded from: classes3.dex */
public final class C12130F {

    /* renamed from: a */
    public final SourcesResult f51169a;

    /* renamed from: b */
    public final String f51170b;

    /* renamed from: c */
    public final SourceVariant f51171c;

    public C12130F(SourceVariant sourceVariant, SourcesResult sourcesResult, String str) {
        AbstractC5444k.m9028h(sourcesResult, "sources");
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f51169a = sourcesResult;
        this.f51170b = str;
        this.f51171c = sourceVariant;
    }

    /* renamed from: a */
    public final String m19363a() {
        return this.f51170b;
    }

    /* renamed from: b */
    public final SourcesResult m19364b() {
        return this.f51169a;
    }

    /* renamed from: c */
    public final SourceVariant m19365c() {
        return this.f51171c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12130F)) {
            return false;
        }
        C12130F c12130f = (C12130F) obj;
        return AbstractC5444k.m9023c(this.f51169a, c12130f.f51169a) && AbstractC5444k.m9023c(this.f51170b, c12130f.f51170b) && this.f51171c == c12130f.f51171c;
    }

    public final int hashCode() {
        return this.f51171c.hashCode() + AbstractC0203L.m503d(this.f51169a.hashCode() * 31, 31, this.f51170b);
    }

    public final String toString() {
        return "ResolvedSources(sources=" + this.f51169a + ", provider=" + this.f51170b + ", variant=" + this.f51171c + ")";
    }
}
