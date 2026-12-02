package p125O4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O4.q0 */
/* loaded from: classes3.dex */
public final class C3434q0 {

    /* renamed from: a */
    public final String f12412a;

    /* renamed from: b */
    public final String f12413b;

    public C3434q0(String str, String str2) {
        this.f12412a = str;
        this.f12413b = str2;
    }

    /* renamed from: a */
    public final String m6113a() {
        return this.f12413b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3434q0)) {
            return false;
        }
        C3434q0 c3434q0 = (C3434q0) obj;
        return AbstractC5444k.m9023c(this.f12412a, c3434q0.f12412a) && AbstractC5444k.m9023c(this.f12413b, c3434q0.f12413b);
    }

    public final int hashCode() {
        return this.f12413b.hashCode() + (this.f12412a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DirectFileFormat(extension=");
        sb.append(this.f12412a);
        sb.append(", mimeType=");
        return AbstractC5147m.m8448s(sb, this.f12413b, ")");
    }
}
