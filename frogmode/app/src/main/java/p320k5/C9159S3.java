package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.S3 */
/* loaded from: classes3.dex */
public final class C9159S3 {

    /* renamed from: a */
    public final String f38505a;

    /* renamed from: b */
    public final String f38506b;

    public C9159S3(String str, String str2) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "name");
        this.f38505a = str;
        this.f38506b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9159S3)) {
            return false;
        }
        C9159S3 c9159s3 = (C9159S3) obj;
        return AbstractC5444k.m9023c(this.f38505a, c9159s3.f38505a) && AbstractC5444k.m9023c(this.f38506b, c9159s3.f38506b);
    }

    public final int hashCode() {
        return this.f38506b.hashCode() + (this.f38505a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventChannel(id=");
        sb.append(this.f38505a);
        sb.append(", name=");
        return AbstractC5147m.m8448s(sb, this.f38506b, ")");
    }
}
