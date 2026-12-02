package p437y4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: y4.S1 */
/* loaded from: classes3.dex */
public final class C12170S1 {

    /* renamed from: a */
    public final String f51346a;

    /* renamed from: b */
    public final Object f51347b;

    public C12170S1(String str, List list) {
        AbstractC5444k.m9028h(str, "text");
        this.f51346a = str;
        this.f51347b = list;
    }

    /* renamed from: a */
    public final String m19378a() {
        return this.f51346a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    public final List m19379b() {
        return this.f51347b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12170S1)) {
            return false;
        }
        C12170S1 c12170s1 = (C12170S1) obj;
        return AbstractC5444k.m9023c(this.f51346a, c12170s1.f51346a) && this.f51347b.equals(c12170s1.f51347b);
    }

    public final int hashCode() {
        return this.f51347b.hashCode() + (this.f51346a.hashCode() * 31);
    }

    public final String toString() {
        return "TitleSpelling(text=" + this.f51346a + ", titles=" + this.f51347b + ")";
    }
}
