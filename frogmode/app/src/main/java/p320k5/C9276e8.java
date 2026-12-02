package p320k5;

import java.util.LinkedHashSet;
import p008B.AbstractC0203L;

/* renamed from: k5.e8 */
/* loaded from: classes3.dex */
public final class C9276e8 {

    /* renamed from: a */
    public final String f39102a;

    /* renamed from: b */
    public final String f39103b;

    /* renamed from: c */
    public final LinkedHashSet f39104c;

    /* renamed from: d */
    public final LinkedHashSet f39105d;

    public C9276e8(String str, String str2, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        this.f39102a = str;
        this.f39103b = str2;
        this.f39104c = linkedHashSet;
        this.f39105d = linkedHashSet2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9276e8)) {
            return false;
        }
        C9276e8 c9276e8 = (C9276e8) obj;
        return this.f39102a.equals(c9276e8.f39102a) && this.f39103b.equals(c9276e8.f39103b) && this.f39104c.equals(c9276e8.f39104c) && this.f39105d.equals(c9276e8.f39105d);
    }

    public final int hashCode() {
        return this.f39105d.hashCode() + ((this.f39104c.hashCode() + AbstractC0203L.m503d(this.f39102a.hashCode() * 31, 31, this.f39103b)) * 31);
    }

    public final String toString() {
        return "StremioAddon(name=" + this.f39102a + ", manifestUrl=" + this.f39103b + ", modes=" + this.f39104c + ", subtitleModes=" + this.f39105d + ")";
    }
}
