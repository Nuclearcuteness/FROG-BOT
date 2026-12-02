package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.q0 */
/* loaded from: classes3.dex */
public final class C9384q0 {

    /* renamed from: a */
    public final String f39606a;

    /* renamed from: b */
    public final Integer f39607b;

    /* renamed from: c */
    public final String f39608c;

    /* renamed from: d */
    public final String f39609d;

    public C9384q0(String str, Integer num, String str2, String str3) {
        this.f39606a = str;
        this.f39607b = num;
        this.f39608c = str2;
        this.f39609d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9384q0)) {
            return false;
        }
        C9384q0 c9384q0 = (C9384q0) obj;
        return AbstractC5444k.m9023c(this.f39606a, c9384q0.f39606a) && AbstractC5444k.m9023c(this.f39607b, c9384q0.f39607b) && AbstractC5444k.m9023c(this.f39608c, c9384q0.f39608c) && AbstractC5444k.m9023c(this.f39609d, c9384q0.f39609d);
    }

    public final int hashCode() {
        int hashCode = this.f39606a.hashCode() * 31;
        Integer num = this.f39607b;
        return this.f39609d.hashCode() + AbstractC0203L.m503d((hashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.f39608c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppRelease(version=");
        sb.append(this.f39606a);
        sb.append(", versionCode=");
        sb.append(this.f39607b);
        sb.append(", downloadUrl=");
        sb.append(this.f39608c);
        sb.append(", sha256=");
        return AbstractC5147m.m8448s(sb, this.f39609d, ")");
    }
}
