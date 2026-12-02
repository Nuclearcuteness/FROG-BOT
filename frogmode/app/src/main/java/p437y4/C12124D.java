package p437y4;

import com.anilili.data.model.SourcesResult;
import p195W6.AbstractC5444k;

/* renamed from: y4.D */
/* loaded from: classes3.dex */
public final class C12124D {

    /* renamed from: a */
    public final SourcesResult f51155a;

    /* renamed from: b */
    public final long f51156b;

    public C12124D(SourcesResult sourcesResult, long j8) {
        this.f51155a = sourcesResult;
        this.f51156b = j8;
    }

    /* renamed from: a */
    public final long m19362a() {
        return this.f51156b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12124D)) {
            return false;
        }
        C12124D c12124d = (C12124D) obj;
        return AbstractC5444k.m9023c(this.f51155a, c12124d.f51155a) && this.f51156b == c12124d.f51156b;
    }

    public final int hashCode() {
        int hashCode = this.f51155a.hashCode() * 31;
        long j8 = this.f51156b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "PreheatEntry(sources=" + this.f51155a + ", storedAtMs=" + this.f51156b + ")";
    }
}
