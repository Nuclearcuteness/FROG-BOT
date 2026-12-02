package p437y4;

import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: y4.C1 */
/* loaded from: classes3.dex */
public final class C12123C1 {

    /* renamed from: a */
    public final SourcesResult f51152a;

    /* renamed from: b */
    public final String f51153b;

    /* renamed from: c */
    public final SourceVariant f51154c;

    public C12123C1(SourceVariant sourceVariant, SourcesResult sourcesResult, String str) {
        AbstractC5444k.m9028h(sourcesResult, "sources");
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f51152a = sourcesResult;
        this.f51153b = str;
        this.f51154c = sourceVariant;
    }

    /* renamed from: a */
    public final String m19359a() {
        return this.f51153b;
    }

    /* renamed from: b */
    public final SourcesResult m19360b() {
        return this.f51152a;
    }

    /* renamed from: c */
    public final SourceVariant m19361c() {
        return this.f51154c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12123C1)) {
            return false;
        }
        C12123C1 c12123c1 = (C12123C1) obj;
        return AbstractC5444k.m9023c(this.f51152a, c12123c1.f51152a) && AbstractC5444k.m9023c(this.f51153b, c12123c1.f51153b) && this.f51154c == c12123c1.f51154c;
    }

    public final int hashCode() {
        return this.f51154c.hashCode() + AbstractC0203L.m503d(this.f51152a.hashCode() * 31, 31, this.f51153b);
    }

    public final String toString() {
        return "ProviderSourceResult(sources=" + this.f51152a + ", provider=" + this.f51153b + ", variant=" + this.f51154c + ")";
    }
}
