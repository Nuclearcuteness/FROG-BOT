package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: K4.Oa */
/* loaded from: classes3.dex */
public final class C2200Oa {

    /* renamed from: a */
    public final String f8006a;

    /* renamed from: b */
    public final List f8007b;

    public C2200Oa(String str, List list) {
        AbstractC5444k.m9028h(str, "label");
        this.f8006a = str;
        this.f8007b = list;
    }

    /* renamed from: a */
    public final List m4340a() {
        return this.f8007b;
    }

    /* renamed from: b */
    public final String m4341b() {
        return this.f8006a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2200Oa)) {
            return false;
        }
        C2200Oa c2200Oa = (C2200Oa) obj;
        return AbstractC5444k.m9023c(this.f8006a, c2200Oa.f8006a) && AbstractC5444k.m9023c(this.f8007b, c2200Oa.f8007b);
    }

    public final int hashCode() {
        return this.f8007b.hashCode() + (this.f8006a.hashCode() * 31);
    }

    public final String toString() {
        return "Catalog(label=" + this.f8006a + ", episodes=" + this.f8007b + ")";
    }
}
