package p125O4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: O4.s1 */
/* loaded from: classes3.dex */
public final class C3444s1 {

    /* renamed from: a */
    public final String f12438a;

    /* renamed from: b */
    public final String f12439b;

    /* renamed from: c */
    public final boolean f12440c;

    public C3444s1(String str, String str2, boolean z8) {
        this.f12438a = str;
        this.f12439b = str2;
        this.f12440c = z8;
    }

    /* renamed from: a */
    public final String m6239a() {
        return this.f12438a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3444s1)) {
            return false;
        }
        C3444s1 c3444s1 = (C3444s1) obj;
        return AbstractC5444k.m9023c(this.f12438a, c3444s1.f12438a) && AbstractC5444k.m9023c(this.f12439b, c3444s1.f12439b) && this.f12440c == c3444s1.f12440c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f12438a.hashCode() * 31, 31, this.f12439b) + (this.f12440c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExternalPlayerTarget(packageName=");
        sb.append(this.f12438a);
        sb.append(", label=");
        sb.append(this.f12439b);
        sb.append(", builtForTv=");
        return AbstractC7166j.m12520n(")", sb, this.f12440c);
    }
}
