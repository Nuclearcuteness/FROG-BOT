package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: K4.Qc */
/* loaded from: classes3.dex */
public final class C2230Qc {

    /* renamed from: a */
    public final String f8093a;

    /* renamed from: b */
    public final List f8094b;

    public C2230Qc(String str, List list) {
        this.f8093a = str;
        this.f8094b = list;
    }

    /* renamed from: a */
    public final List m4388a() {
        return this.f8094b;
    }

    /* renamed from: b */
    public final String m4389b() {
        return this.f8093a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2230Qc)) {
            return false;
        }
        C2230Qc c2230Qc = (C2230Qc) obj;
        return AbstractC5444k.m9023c(this.f8093a, c2230Qc.f8093a) && AbstractC5444k.m9023c(this.f8094b, c2230Qc.f8094b);
    }

    public final int hashCode() {
        return this.f8094b.hashCode() + (this.f8093a.hashCode() * 31);
    }

    public final String toString() {
        return "Catalog(subjectPath=" + this.f8093a + ", episodes=" + this.f8094b + ")";
    }
}
