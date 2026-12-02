package p437y4;

import com.anilili.data.model.SourceVariant;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: y4.A1 */
/* loaded from: classes3.dex */
public final class C12117A1 {

    /* renamed from: a */
    public final String f51131a;

    /* renamed from: b */
    public final String f51132b;

    /* renamed from: c */
    public final SourceVariant f51133c;

    public C12117A1(String str, String str2, SourceVariant sourceVariant) {
        AbstractC5444k.m9028h(str2, "pipeId");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f51131a = str;
        this.f51132b = str2;
        this.f51133c = sourceVariant;
    }

    /* renamed from: a */
    public final String m19355a() {
        return this.f51131a;
    }

    /* renamed from: b */
    public final SourceVariant m19356b() {
        return this.f51133c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12117A1)) {
            return false;
        }
        C12117A1 c12117a1 = (C12117A1) obj;
        return AbstractC5444k.m9023c(this.f51131a, c12117a1.f51131a) && AbstractC5444k.m9023c(this.f51132b, c12117a1.f51132b) && this.f51133c == c12117a1.f51133c;
    }

    public final int hashCode() {
        return this.f51133c.hashCode() + AbstractC0203L.m503d(this.f51131a.hashCode() * 31, 31, this.f51132b);
    }

    public final String toString() {
        return "ProviderSourceCandidate(provider=" + this.f51131a + ", pipeId=" + this.f51132b + ", variant=" + this.f51133c + ")";
    }
}
