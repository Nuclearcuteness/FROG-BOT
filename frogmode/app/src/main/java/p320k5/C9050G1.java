package p320k5;

import java.io.File;
import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.G1 */
/* loaded from: classes3.dex */
public final class C9050G1 {

    /* renamed from: a */
    public final Object f37883a;

    /* renamed from: b */
    public final File f37884b;

    public C9050G1(List list, File file) {
        this.f37883a = list;
        this.f37884b = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9050G1)) {
            return false;
        }
        C9050G1 c9050g1 = (C9050G1) obj;
        return this.f37883a.equals(c9050g1.f37883a) && AbstractC5444k.m9023c(this.f37884b, c9050g1.f37884b);
    }

    public final int hashCode() {
        int hashCode = this.f37883a.hashCode() * 31;
        File file = this.f37884b;
        return hashCode + (file == null ? 0 : file.hashCode());
    }

    public final String toString() {
        return "AdultCacheSnapshot(items=" + this.f37883a + ", file=" + this.f37884b + ")";
    }
}
