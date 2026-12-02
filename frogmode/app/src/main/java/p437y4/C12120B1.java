package p437y4;

import com.anilili.data.model.SourceVariant;
import p195W6.AbstractC5444k;

/* renamed from: y4.B1 */
/* loaded from: classes3.dex */
public final class C12120B1 {

    /* renamed from: a */
    public final String f51141a;

    /* renamed from: b */
    public final SourceVariant f51142b;

    public C12120B1(String str, SourceVariant sourceVariant) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f51141a = str;
        this.f51142b = sourceVariant;
    }

    /* renamed from: a */
    public final String m19357a() {
        return this.f51141a;
    }

    /* renamed from: b */
    public final SourceVariant m19358b() {
        return this.f51142b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12120B1)) {
            return false;
        }
        C12120B1 c12120b1 = (C12120B1) obj;
        return AbstractC5444k.m9023c(this.f51141a, c12120b1.f51141a) && this.f51142b == c12120b1.f51142b;
    }

    public final int hashCode() {
        return this.f51142b.hashCode() + (this.f51141a.hashCode() * 31);
    }

    public final String toString() {
        return "ProviderSourceIdentity(provider=" + this.f51141a + ", variant=" + this.f51142b + ")";
    }
}
