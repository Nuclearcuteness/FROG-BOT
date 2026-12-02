package p125O4;

import java.util.LinkedHashMap;
import p195W6.AbstractC5444k;

/* renamed from: O4.R1 */
/* loaded from: classes3.dex */
public final class C3319R1 {

    /* renamed from: a */
    public final String f11934a;

    /* renamed from: b */
    public final LinkedHashMap f11935b;

    public C3319R1(String str, LinkedHashMap linkedHashMap) {
        AbstractC5444k.m9028h(str, "url");
        this.f11934a = str;
        this.f11935b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3319R1)) {
            return false;
        }
        C3319R1 c3319r1 = (C3319R1) obj;
        return AbstractC5444k.m9023c(this.f11934a, c3319r1.f11934a) && this.f11935b.equals(c3319r1.f11935b);
    }

    public final int hashCode() {
        return this.f11935b.hashCode() + (this.f11934a.hashCode() * 31);
    }

    public final String toString() {
        return "Entry(url=" + this.f11934a + ", headers=" + this.f11935b + ")";
    }
}
