package p437y4;

import p195W6.AbstractC5444k;

/* renamed from: y4.T1 */
/* loaded from: classes3.dex */
public final class C12173T1 {

    /* renamed from: a */
    public final int f51359a;

    /* renamed from: b */
    public final String f51360b;

    public C12173T1(int i8, String str) {
        AbstractC5444k.m9028h(str, "title");
        this.f51359a = i8;
        this.f51360b = str;
    }

    /* renamed from: a */
    public final int m19380a() {
        return this.f51359a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12173T1)) {
            return false;
        }
        C12173T1 c12173t1 = (C12173T1) obj;
        return this.f51359a == c12173t1.f51359a && AbstractC5444k.m9023c(this.f51360b, c12173t1.f51360b);
    }

    public final int hashCode() {
        return this.f51360b.hashCode() + (this.f51359a * 31);
    }

    public final String toString() {
        return "TitleSuggestion(id=" + this.f51359a + ", title=" + this.f51360b + ")";
    }
}
